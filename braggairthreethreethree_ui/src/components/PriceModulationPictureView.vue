<template> 


    <div>
        <div class="row card-container">
            <div class="col priceModulation-card" v-for="priceModulation in priceModulations" :key="priceModulation.priceModulationId">
                <div class="priceModulation-info">
                
                         <div class="priceModulation-image">
                            <img :src="require('@/assets/a01.png')" alt="PriceModulation image" class="priceModulation-img" />
                        </div>

        		<div class="priceModulation-name"><a :href="'#priceModulation/' +  priceModulation.priceModulationId"  target="_blank" class="priceModulation-link">{{ priceModulation.dateStart }}</a></div>
		  	        		<div class="priceModulation-detail">{{ priceModulation.dateEnd }}</div>
	        		<div class="priceModulation-detail">{{ priceModulation.ratePercentage }}</div>
	  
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
        priceModulations: Array,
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

.priceModulation-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.priceModulation-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.priceModulation-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.priceModulation-info {
    margin-top: 0px;
}

.priceModulation-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.priceModulation-details p {
    margin-top: 0px;
    text-align: left;
}

.priceModulation-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.priceModulation-image {
	height: 200px;

}

.priceModulation-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
