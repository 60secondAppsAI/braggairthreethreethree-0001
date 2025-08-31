import http from "../http-common"; 

class PriceModulationService {
  getAllPriceModulations(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/priceModulation/priceModulations`, searchDTO);
  }
 

  get(priceModulationId) {
    return this.getRequest(`/priceModulation/${priceModulationId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/priceModulation?field=${matchData}`, null);
  }

  addPriceModulation(data) {
    return http.post("/priceModulation/addPriceModulation", data);
  }

  update(data) {
  	return http.post("/priceModulation/updatePriceModulation", data);
  }
  
  uploadImage(data,priceModulationId) {
  	return http.postForm("/priceModulation/uploadImage/"+priceModulationId, data);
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

export default new PriceModulationService();
