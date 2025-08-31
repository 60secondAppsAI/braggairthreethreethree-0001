<template> 


    <div>
        <div class="row card-container">
            <div class="col reservationRequest-card" v-for="reservationRequest in reservationRequests" :key="reservationRequest.reservationRequestId">
                <div class="reservationRequest-info">
                
                         <div class="reservationRequest-image">
                            <img :src="require('@/assets/a01.png')" alt="ReservationRequest image" class="reservationRequest-img" />
                        </div>

        		<div class="reservationRequest-name"><a :href="'#reservationRequest/' +  reservationRequest.reservationRequestId"  target="_blank" class="reservationRequest-link">{{ reservationRequest.message }}</a></div>
		  	        		<div class="reservationRequest-detail">{{ reservationRequest.status }}</div>
	  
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
        reservationRequests: Array,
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

.reservationRequest-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.reservationRequest-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.reservationRequest-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.reservationRequest-info {
    margin-top: 0px;
}

.reservationRequest-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.reservationRequest-details p {
    margin-top: 0px;
    text-align: left;
}

.reservationRequest-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.reservationRequest-image {
	height: 200px;

}

.reservationRequest-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
