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
            <priceModulation-table
            v-if="priceModulations && priceModulations.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:priceModulations="priceModulations"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-price-modulations="getAllPriceModulations"
             >

            </priceModulation-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import PriceModulationTable from "@/components/PriceModulationTable";
import PriceModulationService from "../services/PriceModulationService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    PriceModulationTable,
  },
  data() {
    return {
      priceModulations: [],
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
    async getAllPriceModulations(sortBy='priceModulationId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await PriceModulationService.getAllPriceModulations(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.priceModulations.length) {
					this.priceModulations = response.data.priceModulations;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching priceModulations:", error);
        }
        
      } catch (error) {
        console.error("Error fetching priceModulation details:", error);
      }
    },
  },
  mounted() {
    this.getAllPriceModulations();
  },
  created() {
    this.$root.$on('searchQueryForPriceModulationsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllPriceModulations();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllPriceModulations('priceModulationId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
