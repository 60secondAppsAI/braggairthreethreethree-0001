<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <reservationRequest-table
            v-if="reservationRequests && reservationRequests.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:reservationRequests="reservationRequests"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-reservation-requests="getAllReservationRequests"
             >

            </reservationRequest-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ReservationRequestTable from "@/components/ReservationRequestTable";
import ReservationRequestService from "../services/ReservationRequestService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ReservationRequestTable,
  },
  data() {
    return {
      reservationRequests: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllReservationRequests(sortBy='reservationRequestId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ReservationRequestService.getAllReservationRequests(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.reservationRequests.length) {
					this.reservationRequests = response.data.reservationRequests;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching reservationRequests:", error);
        }
        
      } catch (error) {
        console.error("Error fetching reservationRequest details:", error);
      }
    },
  },
  mounted() {
    this.getAllReservationRequests();
  },
  created() {
    this.$root.$on('searchQueryForReservationRequestsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllReservationRequests();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllReservationRequests('reservationRequestId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
