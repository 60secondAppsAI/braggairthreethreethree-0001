import Vue from "vue";
import VueRouter from "vue-router";
import DefaultLayout from "@/layouts/DefaultLayout.vue";
import MyDashboard from  '@/pages/MyDashboard.vue';
import Propertys from  '@/pages/Propertys.vue';
import PropertyDetail from  '@/pages/PropertyDetail.vue';
import Users from  '@/pages/Users.vue';
import UserDetail from  '@/pages/UserDetail.vue';
import Bookings from  '@/pages/Bookings.vue';
import BookingDetail from  '@/pages/BookingDetail.vue';
import Reviews from  '@/pages/Reviews.vue';
import ReviewDetail from  '@/pages/ReviewDetail.vue';
import Locations from  '@/pages/Locations.vue';
import LocationDetail from  '@/pages/LocationDetail.vue';
import AmenityLists from  '@/pages/AmenityLists.vue';
import AmenityListDetail from  '@/pages/AmenityListDetail.vue';
import Hosts from  '@/pages/Hosts.vue';
import HostDetail from  '@/pages/HostDetail.vue';
import PaymentInfos from  '@/pages/PaymentInfos.vue';
import PaymentInfoDetail from  '@/pages/PaymentInfoDetail.vue';
import Features from  '@/pages/Features.vue';
import FeatureDetail from  '@/pages/FeatureDetail.vue';
import Favorites from  '@/pages/Favorites.vue';
import FavoriteDetail from  '@/pages/FavoriteDetail.vue';
import ReservationRequests from  '@/pages/ReservationRequests.vue';
import ReservationRequestDetail from  '@/pages/ReservationRequestDetail.vue';
import CancellationPolicys from  '@/pages/CancellationPolicys.vue';
import CancellationPolicyDetail from  '@/pages/CancellationPolicyDetail.vue';
import PriceModulations from  '@/pages/PriceModulations.vue';
import PriceModulationDetail from  '@/pages/PriceModulationDetail.vue';
import Verifications from  '@/pages/Verifications.vue';
import VerificationDetail from  '@/pages/VerificationDetail.vue';
import Messages from  '@/pages/Messages.vue';
import MessageDetail from  '@/pages/MessageDetail.vue';
import SecurityDeposits from  '@/pages/SecurityDeposits.vue';
import SecurityDepositDetail from  '@/pages/SecurityDepositDetail.vue';
import Discounts from  '@/pages/Discounts.vue';
import DiscountDetail from  '@/pages/DiscountDetail.vue';
import SupportTickets from  '@/pages/SupportTickets.vue';
import SupportTicketDetail from  '@/pages/SupportTicketDetail.vue';
import Payouts from  '@/pages/Payouts.vue';
import PayoutDetail from  '@/pages/PayoutDetail.vue';
import Insurances from  '@/pages/Insurances.vue';
import InsuranceDetail from  '@/pages/InsuranceDetail.vue';

Vue.use(VueRouter);

const routes = [
  {
    path: "/",
    name: "home",
    component: () => import("../views/HomeView.vue"),
			redirect: '/propertys',
																				  },
  
  {
    path: '/mydashboard',
    name: 'MyDashboard',
    layout: DefaultLayout,
    component: MyDashboard,
    meta: { hideHeader: false },
  },
 

	{
		path: '/propertys',
		name: 'Propertys',
		layout: DefaultLayout,
		component: Propertys,
	},
	{
	    path: '/property/:propertyId', 
	    name: 'PropertyDetail',
		layout: DefaultLayout,
	    component: PropertyDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/users',
		name: 'Users',
		layout: DefaultLayout,
		component: Users,
	},
	{
	    path: '/user/:userId', 
	    name: 'UserDetail',
		layout: DefaultLayout,
	    component: UserDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/bookings',
		name: 'Bookings',
		layout: DefaultLayout,
		component: Bookings,
	},
	{
	    path: '/booking/:bookingId', 
	    name: 'BookingDetail',
		layout: DefaultLayout,
	    component: BookingDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/reviews',
		name: 'Reviews',
		layout: DefaultLayout,
		component: Reviews,
	},
	{
	    path: '/review/:reviewId', 
	    name: 'ReviewDetail',
		layout: DefaultLayout,
	    component: ReviewDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/locations',
		name: 'Locations',
		layout: DefaultLayout,
		component: Locations,
	},
	{
	    path: '/location/:locationId', 
	    name: 'LocationDetail',
		layout: DefaultLayout,
	    component: LocationDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/amenityLists',
		name: 'AmenityLists',
		layout: DefaultLayout,
		component: AmenityLists,
	},
	{
	    path: '/amenityList/:amenityListId', 
	    name: 'AmenityListDetail',
		layout: DefaultLayout,
	    component: AmenityListDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/hosts',
		name: 'Hosts',
		layout: DefaultLayout,
		component: Hosts,
	},
	{
	    path: '/host/:hostId', 
	    name: 'HostDetail',
		layout: DefaultLayout,
	    component: HostDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/paymentInfos',
		name: 'PaymentInfos',
		layout: DefaultLayout,
		component: PaymentInfos,
	},
	{
	    path: '/paymentInfo/:paymentInfoId', 
	    name: 'PaymentInfoDetail',
		layout: DefaultLayout,
	    component: PaymentInfoDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/features',
		name: 'Features',
		layout: DefaultLayout,
		component: Features,
	},
	{
	    path: '/feature/:featureId', 
	    name: 'FeatureDetail',
		layout: DefaultLayout,
	    component: FeatureDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/favorites',
		name: 'Favorites',
		layout: DefaultLayout,
		component: Favorites,
	},
	{
	    path: '/favorite/:favoriteId', 
	    name: 'FavoriteDetail',
		layout: DefaultLayout,
	    component: FavoriteDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/reservationRequests',
		name: 'ReservationRequests',
		layout: DefaultLayout,
		component: ReservationRequests,
	},
	{
	    path: '/reservationRequest/:reservationRequestId', 
	    name: 'ReservationRequestDetail',
		layout: DefaultLayout,
	    component: ReservationRequestDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/cancellationPolicys',
		name: 'CancellationPolicys',
		layout: DefaultLayout,
		component: CancellationPolicys,
	},
	{
	    path: '/cancellationPolicy/:cancellationPolicyId', 
	    name: 'CancellationPolicyDetail',
		layout: DefaultLayout,
	    component: CancellationPolicyDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/priceModulations',
		name: 'PriceModulations',
		layout: DefaultLayout,
		component: PriceModulations,
	},
	{
	    path: '/priceModulation/:priceModulationId', 
	    name: 'PriceModulationDetail',
		layout: DefaultLayout,
	    component: PriceModulationDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/verifications',
		name: 'Verifications',
		layout: DefaultLayout,
		component: Verifications,
	},
	{
	    path: '/verification/:verificationId', 
	    name: 'VerificationDetail',
		layout: DefaultLayout,
	    component: VerificationDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/messages',
		name: 'Messages',
		layout: DefaultLayout,
		component: Messages,
	},
	{
	    path: '/message/:messageId', 
	    name: 'MessageDetail',
		layout: DefaultLayout,
	    component: MessageDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/securityDeposits',
		name: 'SecurityDeposits',
		layout: DefaultLayout,
		component: SecurityDeposits,
	},
	{
	    path: '/securityDeposit/:securityDepositId', 
	    name: 'SecurityDepositDetail',
		layout: DefaultLayout,
	    component: SecurityDepositDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/discounts',
		name: 'Discounts',
		layout: DefaultLayout,
		component: Discounts,
	},
	{
	    path: '/discount/:discountId', 
	    name: 'DiscountDetail',
		layout: DefaultLayout,
	    component: DiscountDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/supportTickets',
		name: 'SupportTickets',
		layout: DefaultLayout,
		component: SupportTickets,
	},
	{
	    path: '/supportTicket/:supportTicketId', 
	    name: 'SupportTicketDetail',
		layout: DefaultLayout,
	    component: SupportTicketDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/payouts',
		name: 'Payouts',
		layout: DefaultLayout,
		component: Payouts,
	},
	{
	    path: '/payout/:payoutId', 
	    name: 'PayoutDetail',
		layout: DefaultLayout,
	    component: PayoutDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/insurances',
		name: 'Insurances',
		layout: DefaultLayout,
		component: Insurances,
	},
	{
	    path: '/insurance/:insuranceId', 
	    name: 'InsuranceDetail',
		layout: DefaultLayout,
	    component: InsuranceDetail,
	    props: true // Pass route params as props to the component
  	},
];

const router = new VueRouter({
  mode: "hash",
  base: process.env.BASE_URL,
  routes,
});

export default router;
