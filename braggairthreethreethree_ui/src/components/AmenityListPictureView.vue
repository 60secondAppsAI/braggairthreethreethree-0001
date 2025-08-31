<template> 


    <div>
        <div class="row card-container">
            <div class="col amenityList-card" v-for="amenityList in amenityLists" :key="amenityList.amenityListId">
                <div class="amenityList-info">
                
                         <div class="amenityList-image">
                            <img :src="require('@/assets/a01.png')" alt="AmenityList image" class="amenityList-img" />
                        </div>

        		<div class="amenityList-name"><a :href="'#amenityList/' +  amenityList.amenityListId"  target="_blank" class="amenityList-link">{{ amenityList.amenityName }}</a></div>
		  	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        amenityLists: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.amenityList-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.amenityList-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.amenityList-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.amenityList-info {
    margin-top: 0px;
}

.amenityList-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.amenityList-details p {
    margin-top: 0px;
    text-align: left;
}

.amenityList-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.amenityList-image {
	height: 200px;

}

.amenityList-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
