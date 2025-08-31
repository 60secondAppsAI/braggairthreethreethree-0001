import http from "../http-common"; 

class PaymentInfoService {
  getAllPaymentInfos(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/paymentInfo/paymentInfos`, searchDTO);
  }
 

  get(paymentInfoId) {
    return this.getRequest(`/paymentInfo/${paymentInfoId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/paymentInfo?field=${matchData}`, null);
  }

  addPaymentInfo(data) {
    return http.post("/paymentInfo/addPaymentInfo", data);
  }

  update(data) {
  	return http.post("/paymentInfo/updatePaymentInfo", data);
  }
  
  uploadImage(data,paymentInfoId) {
  	return http.postForm("/paymentInfo/uploadImage/"+paymentInfoId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new PaymentInfoService();
