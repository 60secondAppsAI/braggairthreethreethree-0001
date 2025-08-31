<template> 


    <div>
        <div class="row card-container">
            <div class="col insurance-card" v-for="insurance in insurances" :key="insurance.insuranceId">
                <div class="insurance-info">
                
                         <div class="insurance-image">
                            <img :src="require('@/assets/a01.png')" alt="Insurance image" class="insurance-img" />
                        </div>

        		<div class="insurance-name"><a :href="'#insurance/' +  insurance.insuranceId"  target="_blank" class="insurance-link">{{ insurance.provider }}</a></div>
		  	        		<div class="insurance-detail">{{ insurance.coverageAmount }}</div>
	  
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
        insurances: Array,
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

.insurance-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.insurance-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.insurance-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.insurance-info {
    margin-top: 0px;
}

.insurance-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.insurance-details p {
    margin-top: 0px;
    text-align: left;
}

.insurance-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.insurance-image {
	height: 200px;

}

.insurance-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
