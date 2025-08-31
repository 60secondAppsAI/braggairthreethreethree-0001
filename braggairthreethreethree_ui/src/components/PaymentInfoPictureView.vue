<template> 


    <div>
        <div class="row card-container">
            <div class="col paymentInfo-card" v-for="paymentInfo in paymentInfos" :key="paymentInfo.paymentInfoId">
                <div class="paymentInfo-info">
                
                         <div class="paymentInfo-image">
                            <img :src="require('@/assets/a01.png')" alt="PaymentInfo image" class="paymentInfo-img" />
                        </div>

        		<div class="paymentInfo-name"><a :href="'#paymentInfo/' +  paymentInfo.paymentInfoId"  target="_blank" class="paymentInfo-link">{{ paymentInfo.cardNumber }}</a></div>
		  	        		<div class="paymentInfo-detail">{{ paymentInfo.expiryDate }}</div>
	  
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
        paymentInfos: Array,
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

.paymentInfo-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.paymentInfo-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.paymentInfo-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.paymentInfo-info {
    margin-top: 0px;
}

.paymentInfo-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.paymentInfo-details p {
    margin-top: 0px;
    text-align: left;
}

.paymentInfo-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.paymentInfo-image {
	height: 200px;

}

.paymentInfo-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
