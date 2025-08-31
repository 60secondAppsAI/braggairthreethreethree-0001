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
            <paymentInfo-table
            v-if="paymentInfos && paymentInfos.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:paymentInfos="paymentInfos"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-payment-infos="getAllPaymentInfos"
             >

            </paymentInfo-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import PaymentInfoTable from "@/components/PaymentInfoTable";
import PaymentInfoService from "../services/PaymentInfoService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    PaymentInfoTable,
  },
  data() {
    return {
      paymentInfos: [],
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
    async getAllPaymentInfos(sortBy='paymentInfoId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await PaymentInfoService.getAllPaymentInfos(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.paymentInfos.length) {
					this.paymentInfos = response.data.paymentInfos;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching paymentInfos:", error);
        }
        
      } catch (error) {
        console.error("Error fetching paymentInfo details:", error);
      }
    },
  },
  mounted() {
    this.getAllPaymentInfos();
  },
  created() {
    this.$root.$on('searchQueryForPaymentInfosChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllPaymentInfos();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllPaymentInfos('paymentInfoId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
