
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Insurances</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalInsurances = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalInsurances">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Insurance</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="InsuranceId" type="text" placeholder="Enter InsuranceId" v-model="insuranceToAdd.insuranceId"></base-input>
  <base-input label="Provider" type="text" placeholder="Enter Provider" v-model="insuranceToAdd.provider"></base-input>
  <base-input label="CoverageAmount" type="text" placeholder="Enter CoverageAmount" v-model="insuranceToAdd.coverageAmount"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Insurances</span>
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
            <a-table :columns="columnsBound" :data-source="insurances" :row-key="record => record.InsuranceId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="insuranceId" slot-scope="dataIndex">
	              	<router-link  :to="`/insurance/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <InsurancePictureView :insurances="insurances" />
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
import InsuranceService from "../services/InsuranceService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import InsurancePictureView from './InsurancePictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const insurancesColumns = [
  "insuranceId",
  "insuranceId"
]

export default {
  props: {
    insurances: {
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
    InsurancePictureView
  },

  data() {
    return {
      modalInsurances: false,
        isTableView: false,

      columns: [
        {
          title: 'Insurance Id',
		dataIndex: 'insuranceId',
          visible: true,
          scopedSlots: { customRender: 'insuranceId' },
          sorter: true
          //sorter: (a, b) => a.insuranceId - b.insuranceId,
          //sorter: (a, b) => a.insuranceId.localeCompare(b.insuranceId),
        },
        {
          title: 'Provider',
		dataIndex: 'provider',
          visible: true,
          scopedSlots: { customRender: 'provider' },
          sorter: true
          //sorter: (a, b) => a.provider - b.provider,
          //sorter: (a, b) => a.provider.localeCompare(b.provider),
        },
        {
          title: 'Coverage Amount',
		dataIndex: 'coverageAmount',
          visible: true,
          scopedSlots: { customRender: 'coverageAmount' },
          sorter: true
          //sorter: (a, b) => a.coverageAmount - b.coverageAmount,
          //sorter: (a, b) => a.coverageAmount.localeCompare(b.coverageAmount),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} insurances`,
			},

			insurances: [],
			insuranceToAdd: {},

			insurancesTable: {
				columns: [...insurancesColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'insuranceId',           // Column to sort by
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
			this.$root.$emit('searchQueryForInsurancesChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderInsurancesTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let insurancesTableData = [];
			for (let i = 0; i < this.insurances.length; i++) {
				insurancesTableData.push({
					id: i,
					insuranceId: this.insurances[i].insuranceId,
					insuranceId: this.insurances[i].insuranceId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-insurances', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalInsurances = false;
	
	      const currentDate = new Date().getTime();
	      this.insuranceToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.insuranceToAdd);
	      console.log(jsonData);
	      
	      const res = await InsuranceService.addInsurance(jsonData);
	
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
	    this.renderInsurancesTable();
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

.insurance-link {
	color: #11ba81;
}

</style>
