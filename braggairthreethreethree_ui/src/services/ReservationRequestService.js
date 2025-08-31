import http from "../http-common"; 

class ReservationRequestService {
  getAllReservationRequests(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/reservationRequest/reservationRequests`, searchDTO);
  }
 

  get(reservationRequestId) {
    return this.getRequest(`/reservationRequest/${reservationRequestId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/reservationRequest?field=${matchData}`, null);
  }

  addReservationRequest(data) {
    return http.post("/reservationRequest/addReservationRequest", data);
  }

  update(data) {
  	return http.post("/reservationRequest/updateReservationRequest", data);
  }
  
  uploadImage(data,reservationRequestId) {
  	return http.postForm("/reservationRequest/uploadImage/"+reservationRequestId, data);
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

export default new ReservationRequestService();
