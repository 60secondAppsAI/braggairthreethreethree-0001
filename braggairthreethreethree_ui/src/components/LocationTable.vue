
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Locations</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalLocations = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalLocations">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Location</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="LocationId" type="text" placeholder="Enter LocationId" v-model="locationToAdd.locationId"></base-input>
  <base-input label="City" type="text" placeholder="Enter City" v-model="locationToAdd.city"></base-input>
  <base-input label="Country" type="text" placeholder="Enter Country" v-model="locationToAdd.country"></base-input>
  <base-input label="Address" type="text" placeholder="Enter Address" v-model="locationToAdd.address"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Locations</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="locations" :row-key="record => record.LocationId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="locationId" slot-scope="dataIndex">
	              	<router-link  :to="`/location/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <LocationPictureView :locations="locations" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import LocationService from "../services/LocationService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import LocationPictureView from './LocationPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const locationsColumns = [
  "locationId",
  "locationId"
]

export default {
  props: {
    locations: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    LocationPictureView
  },

  data() {
    return {
      modalLocations: false,
        isTableView: false,

      columns: [
        {
          title: 'Location Id',
		dataIndex: 'locationId',
          visible: true,
          scopedSlots: { customRender: 'locationId' },
          sorter: true
          //sorter: (a, b) => a.locationId - b.locationId,
          //sorter: (a, b) => a.locationId.localeCompare(b.locationId),
        },
        {
          title: 'City',
		dataIndex: 'city',
          visible: true,
          scopedSlots: { customRender: 'city' },
          sorter: true
          //sorter: (a, b) => a.city - b.city,
          //sorter: (a, b) => a.city.localeCompare(b.city),
        },
        {
          title: 'Country',
		dataIndex: 'country',
          visible: true,
          scopedSlots: { customRender: 'country' },
          sorter: true
          //sorter: (a, b) => a.country - b.country,
          //sorter: (a, b) => a.country.localeCompare(b.country),
        },
        {
          title: 'Address',
		dataIndex: 'address',
          visible: true,
          scopedSlots: { customRender: 'address' },
          sorter: true
          //sorter: (a, b) => a.address - b.address,
          //sorter: (a, b) => a.address.localeCompare(b.address),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} locations`,
			},

			locations: [],
			locationToAdd: {},

			locationsTable: {
				columns: [...locationsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'locationId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForLocationsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderLocationsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let locationsTableData = [];
			for (let i = 0; i < this.locations.length; i++) {
				locationsTableData.push({
					id: i,
					locationId: this.locations[i].locationId,
					locationId: this.locations[i].locationId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-locations', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToPropertyDetail(id) {
	      this.$router.push({ name: 'PropertyDetail', params: { propertyId: id.toString() }})
	    },
	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToBookingDetail(id) {
	      this.$router.push({ name: 'BookingDetail', params: { bookingId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToLocationDetail(id) {
	      this.$router.push({ name: 'LocationDetail', params: { locationId: id.toString() }})
	    },
	    routingToAmenityListDetail(id) {
	      this.$router.push({ name: 'AmenityListDetail', params: { amenityListId: id.toString() }})
	    },
	    routingToHostDetail(id) {
	      this.$router.push({ name: 'HostDetail', params: { hostId: id.toString() }})
	    },
	    routingToPaymentInfoDetail(id) {
	      this.$router.push({ name: 'PaymentInfoDetail', params: { paymentInfoId: id.toString() }})
	    },
	    routingToFeatureDetail(id) {
	      this.$router.push({ name: 'FeatureDetail', params: { featureId: id.toString() }})
	    },
	    routingToFavoriteDetail(id) {
	      this.$router.push({ name: 'FavoriteDetail', params: { favoriteId: id.toString() }})
	    },
	    routingToReservationRequestDetail(id) {
	      this.$router.push({ name: 'ReservationRequestDetail', params: { reservationRequestId: id.toString() }})
	    },
	    routingToCancellationPolicyDetail(id) {
	      this.$router.push({ name: 'CancellationPolicyDetail', params: { cancellationPolicyId: id.toString() }})
	    },
	    routingToPriceModulationDetail(id) {
	      this.$router.push({ name: 'PriceModulationDetail', params: { priceModulationId: id.toString() }})
	    },
	    routingToVerificationDetail(id) {
	      this.$router.push({ name: 'VerificationDetail', params: { verificationId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToSecurityDepositDetail(id) {
	      this.$router.push({ name: 'SecurityDepositDetail', params: { securityDepositId: id.toString() }})
	    },
	    routingToDiscountDetail(id) {
	      this.$router.push({ name: 'DiscountDetail', params: { discountId: id.toString() }})
	    },
	    routingToSupportTicketDetail(id) {
	      this.$router.push({ name: 'SupportTicketDetail', params: { supportTicketId: id.toString() }})
	    },
	    routingToPayoutDetail(id) {
	      this.$router.push({ name: 'PayoutDetail', params: { payoutId: id.toString() }})
	    },
	    routingToInsuranceDetail(id) {
	      this.$router.push({ name: 'InsuranceDetail', params: { insuranceId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalLocations = false;
	
	      const currentDate = new Date().getTime();
	      this.locationToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.locationToAdd);
	      console.log(jsonData);
	      
	      const res = await LocationService.addLocation(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderLocationsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.location-link {
	color: #11ba81;
}

</style>
