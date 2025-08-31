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
            <amenityList-table
            v-if="amenityLists && amenityLists.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:amenityLists="amenityLists"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-amenity-lists="getAllAmenityLists"
             >

            </amenityList-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import AmenityListTable from "@/components/AmenityListTable";
import AmenityListService from "../services/AmenityListService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    AmenityListTable,
  },
  data() {
    return {
      amenityLists: [],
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
    async getAllAmenityLists(sortBy='amenityListId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await AmenityListService.getAllAmenityLists(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.amenityLists.length) {
					this.amenityLists = response.data.amenityLists;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching amenityLists:", error);
        }
        
      } catch (error) {
        console.error("Error fetching amenityList details:", error);
      }
    },
  },
  mounted() {
    this.getAllAmenityLists();
  },
  created() {
    this.$root.$on('searchQueryForAmenityListsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllAmenityLists();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllAmenityLists('amenityListId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
