import http from "../http-common"; 

class AmenityListService {
  getAllAmenityLists(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/amenityList/amenityLists`, searchDTO);
  }
 

  get(amenityListId) {
    return this.getRequest(`/amenityList/${amenityListId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/amenityList?field=${matchData}`, null);
  }

  addAmenityList(data) {
    return http.post("/amenityList/addAmenityList", data);
  }

  update(data) {
  	return http.post("/amenityList/updateAmenityList", data);
  }
  
  uploadImage(data,amenityListId) {
  	return http.postForm("/amenityList/uploadImage/"+amenityListId, data);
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

export default new AmenityListService();
