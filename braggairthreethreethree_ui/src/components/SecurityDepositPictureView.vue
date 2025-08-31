<template> 


    <div>
        <div class="row card-container">
            <div class="col securityDeposit-card" v-for="securityDeposit in securityDeposits" :key="securityDeposit.securityDepositId">
                <div class="securityDeposit-info">
                
                         <div class="securityDeposit-image">
                            <img :src="require('@/assets/a01.png')" alt="SecurityDeposit image" class="securityDeposit-img" />
                        </div>

        		<div class="securityDeposit-name"><a :href="'#securityDeposit/' +  securityDeposit.securityDepositId"  target="_blank" class="securityDeposit-link">{{ securityDeposit.amount }}</a></div>
		  	  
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
        securityDeposits: Array,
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

.securityDeposit-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.securityDeposit-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.securityDeposit-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.securityDeposit-info {
    margin-top: 0px;
}

.securityDeposit-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.securityDeposit-details p {
    margin-top: 0px;
    text-align: left;
}

.securityDeposit-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.securityDeposit-image {
	height: 200px;

}

.securityDeposit-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
