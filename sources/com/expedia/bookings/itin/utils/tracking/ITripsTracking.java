package com.expedia.bookings.itin.utils.tracking;

import com.expedia.bookings.data.ShareConsent;
import com.expedia.bookings.data.p075lx.LxCategoryType;
import com.expedia.bookings.itin.tripstore.data.DelayType;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.data.TripFolderLOB;
import com.expedia.bookings.itin.tripstore.data.TripFolderProduct;
import com.expedia.bookings.itin.tripstore.data.TripProducts;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ITripsTracking.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b_\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001f\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH&J.\u0010\n\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\u001e\u0010\u000e\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0006H&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\b\u0010 \u001a\u00020\u0003H&J\b\u0010!\u001a\u00020\u0003H&J\b\u0010\"\u001a\u00020\u0003H&J\b\u0010#\u001a\u00020\u0003H&J\b\u0010$\u001a\u00020\u0003H&J\u001e\u0010%\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H&J\b\u0010&\u001a\u00020\u0003H&J\b\u0010'\u001a\u00020\u0003H&J\b\u0010(\u001a\u00020\u0003H&J\b\u0010)\u001a\u00020\u0003H&J\b\u0010*\u001a\u00020\u0003H&J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0006H&J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0006H&J\b\u0010.\u001a\u00020\u0003H&J\b\u0010/\u001a\u00020\u0003H&J\b\u00100\u001a\u00020\u0003H&J\b\u00101\u001a\u00020\u0003H&J\b\u00102\u001a\u00020\u0003H&J\b\u00103\u001a\u00020\u0003H&J\b\u00104\u001a\u00020\u0003H&J\b\u00105\u001a\u00020\u0003H&J\b\u00106\u001a\u00020\u0003H&J\b\u00107\u001a\u00020\u0003H&J\b\u00108\u001a\u00020\u0003H&J\b\u00109\u001a\u00020\u0003H&J\b\u0010:\u001a\u00020\u0003H&J\u001e\u0010;\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H&J\u001e\u0010<\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H&J\b\u0010=\u001a\u00020\u0003H&J\b\u0010>\u001a\u00020\u0003H&J\u0010\u0010?\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u0006H&J\u0010\u0010A\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u0006H&J\u0010\u0010B\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u0006H&J\u0010\u0010C\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u0006H&J\u0010\u0010D\u001a\u00020\u00032\u0006\u0010E\u001a\u00020FH&J\b\u0010G\u001a\u00020\u0003H&J&\u0010H\u001a\u00020\u00032\b\u0010E\u001a\u0004\u0018\u00010F2\b\u0010I\u001a\u0004\u0018\u00010J2\b\u0010K\u001a\u0004\u0018\u00010LH&J&\u0010M\u001a\u00020\u00032\b\u0010E\u001a\u0004\u0018\u00010F2\b\u0010I\u001a\u0004\u0018\u00010J2\b\u0010K\u001a\u0004\u0018\u00010LH&J\u001e\u0010N\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H&J\u001e\u0010O\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H&J\u0010\u0010P\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0006H&J\u0010\u0010Q\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0006H&J\b\u0010R\u001a\u00020\u0003H&J\b\u0010S\u001a\u00020\u0003H&J\b\u0010T\u001a\u00020\u0003H&J\b\u0010U\u001a\u00020\u0003H&J\u0010\u0010V\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0006H&J\u0010\u0010W\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0006H&J\u0010\u0010X\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0006H&J\b\u0010Y\u001a\u00020\u0003H&J \u0010Z\u001a\u00020\u00032\f\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\2\b\u0010^\u001a\u0004\u0018\u00010\u0006H&J \u0010_\u001a\u00020\u00032\f\u0010`\u001a\b\u0012\u0004\u0012\u00020]0\\2\b\u0010^\u001a\u0004\u0018\u00010\u0006H&J \u0010a\u001a\u00020\u00032\f\u0010b\u001a\b\u0012\u0004\u0012\u00020c0\\2\b\u0010^\u001a\u0004\u0018\u00010\u0006H&J\b\u0010d\u001a\u00020\u0003H&J\u0010\u0010e\u001a\u00020\u00032\u0006\u0010f\u001a\u00020\tH&J\b\u0010g\u001a\u00020\u0003H&J\b\u0010h\u001a\u00020\u0003H&J\b\u0010i\u001a\u00020\u0003H&J\b\u0010j\u001a\u00020\u0003H&J\b\u0010k\u001a\u00020\u0003H&J\b\u0010l\u001a\u00020\u0003H&J\b\u0010m\u001a\u00020\u0003H&J\b\u0010n\u001a\u00020\u0003H&J\b\u0010o\u001a\u00020\u0003H&J\b\u0010p\u001a\u00020\u0003H&J\b\u0010q\u001a\u00020\u0003H&J\b\u0010r\u001a\u00020\u0003H&J\b\u0010s\u001a\u00020\u0003H&J\b\u0010t\u001a\u00020\u0003H&J\b\u0010u\u001a\u00020\u0003H&J\b\u0010v\u001a\u00020\u0003H&J\b\u0010w\u001a\u00020\u0003H&J\b\u0010x\u001a\u00020\u0003H&J\b\u0010y\u001a\u00020\u0003H&J\b\u0010z\u001a\u00020\u0003H&J\b\u0010{\u001a\u00020\u0003H&J\b\u0010|\u001a\u00020\u0003H&J\u001e\u0010}\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H&J(\u0010~\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\b\u0010^\u001a\u0004\u0018\u00010\u0006H&J\u001e\u0010\u007f\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H&J\u001f\u0010\u0080\u0001\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H&J\t\u0010\u0081\u0001\u001a\u00020\u0003H&J\t\u0010\u0082\u0001\u001a\u00020\u0003H&J\u0012\u0010\u0083\u0001\u001a\u00020\u00032\u0007\u0010\u0084\u0001\u001a\u00020\u0006H&J\t\u0010\u0085\u0001\u001a\u00020\u0003H&J\t\u0010\u0086\u0001\u001a\u00020\u0003H&J\t\u0010\u0087\u0001\u001a\u00020\u0003H&J\t\u0010\u0088\u0001\u001a\u00020\u0003H&J\t\u0010\u0089\u0001\u001a\u00020\u0003H&J\t\u0010\u008a\u0001\u001a\u00020\u0003H&J\t\u0010\u008b\u0001\u001a\u00020\u0003H&J\t\u0010\u008c\u0001\u001a\u00020\u0003H&J\u001b\u0010\u008d\u0001\u001a\u00020\u00032\u0007\u0010\u008e\u0001\u001a\u00020\u00062\u0007\u0010\u008f\u0001\u001a\u00020\u0006H&J\u001a\u0010\u0090\u0001\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00062\u0007\u0010\u008f\u0001\u001a\u00020\u0006H&J\t\u0010\u0091\u0001\u001a\u00020\u0003H&J\t\u0010\u0092\u0001\u001a\u00020\u0003H&J\t\u0010\u0093\u0001\u001a\u00020\u0003H&J\t\u0010\u0094\u0001\u001a\u00020\u0003H&J\t\u0010\u0095\u0001\u001a\u00020\u0003H&J\t\u0010\u0096\u0001\u001a\u00020\u0003H&J\u0012\u0010\u0097\u0001\u001a\u00020\u00032\u0007\u0010\u0098\u0001\u001a\u00020\u0006H&J\u0012\u0010\u0099\u0001\u001a\u00020\u00032\u0007\u0010\u009a\u0001\u001a\u00020\u0006H&J\t\u0010\u009b\u0001\u001a\u00020\u0003H&J\t\u0010\u009c\u0001\u001a\u00020\u0003H&J\t\u0010\u009d\u0001\u001a\u00020\u0003H&J\t\u0010\u009e\u0001\u001a\u00020\u0003H&J\u001f\u0010\u009f\u0001\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H&J\t\u0010 \u0001\u001a\u00020\u0003H&J\t\u0010¡\u0001\u001a\u00020\u0003H&J\t\u0010¢\u0001\u001a\u00020\u0003H&J\t\u0010£\u0001\u001a\u00020\u0003H&J\t\u0010¤\u0001\u001a\u00020\u0003H&J\t\u0010¥\u0001\u001a\u00020\u0003H&J\u0011\u0010¦\u0001\u001a\u00020\u00032\u0006\u0010K\u001a\u00020\u0006H&J\u0011\u0010§\u0001\u001a\u00020\u00032\u0006\u0010K\u001a\u00020\u0006H&J\u0012\u0010¨\u0001\u001a\u00020\u00032\u0007\u0010©\u0001\u001a\u00020\u0006H&J\u001b\u0010ª\u0001\u001a\u00020\u00032\u0007\u0010«\u0001\u001a\u00020\u00062\u0007\u0010¬\u0001\u001a\u00020\u0006H&J\u0011\u0010\u00ad\u0001\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0006H&J\t\u0010®\u0001\u001a\u00020\u0003H&J\t\u0010¯\u0001\u001a\u00020\u0003H&J\t\u0010°\u0001\u001a\u00020\u0003H&J\u0012\u0010±\u0001\u001a\u00020\u00032\u0007\u0010²\u0001\u001a\u00020\u0006H&J\u0012\u0010³\u0001\u001a\u00020\u00032\u0007\u0010\u009a\u0001\u001a\u00020\u0006H&J\u0012\u0010´\u0001\u001a\u00020\u00032\u0007\u0010µ\u0001\u001a\u00020\u0017H&J\u0018\u0010¶\u0001\u001a\u00020\u00032\r\u0010·\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\\H&J\t\u0010¸\u0001\u001a\u00020\u0003H&J\t\u0010¹\u0001\u001a\u00020\u0003H&J\t\u0010º\u0001\u001a\u00020\u0003H&J\t\u0010»\u0001\u001a\u00020\u0003H&J\t\u0010¼\u0001\u001a\u00020\u0003H&J\t\u0010½\u0001\u001a\u00020\u0003H&J\t\u0010¾\u0001\u001a\u00020\u0003H&J\t\u0010¿\u0001\u001a\u00020\u0003H&J\t\u0010À\u0001\u001a\u00020\u0003H&J\t\u0010Á\u0001\u001a\u00020\u0003H&J\u0012\u0010Â\u0001\u001a\u00020\u00032\u0007\u0010\u000b\u001a\u00030Ã\u0001H&J\t\u0010Ä\u0001\u001a\u00020\u0003H&J\t\u0010Å\u0001\u001a\u00020\u0003H&J\u001b\u0010Æ\u0001\u001a\u00020\u00032\u0007\u0010Ç\u0001\u001a\u00020\u00172\u0007\u0010È\u0001\u001a\u00020\u0006H&J\t\u0010É\u0001\u001a\u00020\u0003H&J\t\u0010Ê\u0001\u001a\u00020\u0003H&J\t\u0010Ë\u0001\u001a\u00020\u0003H&J\u0012\u0010Ì\u0001\u001a\u00020\u00032\u0007\u0010,\u001a\u00030Í\u0001H&J\u0012\u0010Î\u0001\u001a\u00020\u00032\u0007\u0010,\u001a\u00030Í\u0001H&J\u0012\u0010Ï\u0001\u001a\u00020\u00032\u0007\u0010,\u001a\u00030Í\u0001H&J\t\u0010Ð\u0001\u001a\u00020\u0003H&J\t\u0010Ñ\u0001\u001a\u00020\u0003H&J\u0012\u0010Ò\u0001\u001a\u00020\u00032\u0007\u0010,\u001a\u00030Í\u0001H&J\u0012\u0010Ó\u0001\u001a\u00020\u00032\u0007\u0010,\u001a\u00030Í\u0001H&J\u0012\u0010Ô\u0001\u001a\u00020\u00032\u0007\u0010,\u001a\u00030Í\u0001H&J\u0012\u0010Õ\u0001\u001a\u00020\u00032\u0007\u0010,\u001a\u00030Í\u0001H&J\u0012\u0010Ö\u0001\u001a\u00020\u00032\u0007\u0010,\u001a\u00030Í\u0001H&J\u0012\u0010×\u0001\u001a\u00020\u00032\u0007\u0010,\u001a\u00030Í\u0001H&J\u0012\u0010Ø\u0001\u001a\u00020\u00032\u0007\u0010,\u001a\u00030Í\u0001H&J\u0012\u0010Ù\u0001\u001a\u00020\u00032\u0007\u0010Ú\u0001\u001a\u00020\u0006H&J\u0012\u0010Û\u0001\u001a\u00020\u00032\u0007\u0010Ú\u0001\u001a\u00020\u0006H&J\t\u0010Ü\u0001\u001a\u00020\u0003H&J\u0012\u0010Ý\u0001\u001a\u00020\u00032\u0007\u0010Þ\u0001\u001a\u00020\tH&J\t\u0010ß\u0001\u001a\u00020\u0003H&J\t\u0010à\u0001\u001a\u00020\u0003H&J\t\u0010á\u0001\u001a\u00020\u0003H&J\t\u0010â\u0001\u001a\u00020\u0003H&J?\u0010ã\u0001\u001a\u00020\u00032\u0007\u0010ä\u0001\u001a\u00020\t2\u0007\u0010å\u0001\u001a\u00020\t2\u0007\u0010æ\u0001\u001a\u00020\t2\u0007\u0010ç\u0001\u001a\u00020\t2\u0007\u0010è\u0001\u001a\u00020\t2\u0007\u0010é\u0001\u001a\u00020\tH&J\t\u0010ê\u0001\u001a\u00020\u0003H&J\t\u0010ë\u0001\u001a\u00020\u0003H&¨\u0006ì\u0001"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "", "trackItinHotel", "", UrlParamsAndKeys.tripParam, "", "", "uniqueId", "isEligibleForOnlineCheckIn", "", "trackItinPricingRewardsPageLoad", "type", "trackHotelItinPricingRewardsClick", "trackHotelItinManageBookingClicked", "trackItinLx", "trackHideLxAttach", "trackHideAllLxAttach", "trackTripsTabClick", "trackTripListUpcomingTabVisit", "trackTripListPastTabVisit", "trackTripListCancelledTabVisit", "trackTripCancelledProductItemClick", "folderIndex", "", "trackItinHotelViewReceipt", "trackHotelItinCheckInPoliciesDialogClick", "trackHotelTaxiCardClick", "trackItinCarDetailsDirections", "trackItinCarDetailsMap", "trackItinViewRewards", "trackItinHotelExpandMap", "trackItinHotelDirections", "trackItinLxDetailsMap", "trackItinLxDetailsDirections", "trackItinLxRedeemVoucher", "trackItinLxCallSupplierClicked", "trackItinLxMoreHelpClicked", "trackItinLxMoreHelpPageLoad", "trackItinLxDetailsCallClicked", "trackItinExpandedMapZoomIn", "trackItinExpandedMapZoomOut", "trackItinExpandedMapZoomPan", "trackItinMapDirectionsButton", "trackItinCallExpediaSupportClicked", "lob", "trackItinCustomerServiceLinkClicked", "trackHotelItinChatBotLinkClick", "trackItinCarChangeBookingDialogCancelClicked", "trackItinCarChangeLearnMoreClicked", "trackItinCarMoreHelpClicked", "trackItinCarManageBookingClicked", "trackItinCarCallVendorClicked", "trackItinCarShareIconClicked", "trackItinCarBackButtonClicked", "trackItinCarPricingRewardsBackButtonClicked", "trackItinCarHoursOfOperationClicked", "trackItinCarDetailsCallClicked", "trackItinCarPickUpInstructionsDialogClicked", "trackItinLxShareIconClicked", "trackItinCarDetailsPageLoad", "trackItinCarMoreHelpPageLoad", "trackItinCruiseShareIconClicked", "trackItinHotelShareIconClicked", "trackTripAssistanceConsentOptIn", "itinType", "trackTripAssistanceConsentImpression", "trackTripAssistanceConsentAlreadySeen", "trackTripAssistanceConsentOptOut", "trackTripAssistanceSevereDelay", "userConsent", "Lcom/expedia/bookings/data/ShareConsent;", "trackTripAssistanceSevereDelayClick", "trackTripAssistanceDelayBannerShown", "delayType", "Lcom/expedia/bookings/itin/tripstore/data/DelayType;", "product", "Lcom/expedia/bookings/itin/tripstore/data/TripProducts;", "trackTripAssistanceDelayBannerLinkClicked", "trackItinCruiseDetailsPageLoad", "trackItinCruiseMoreHelpPageLoad", "trackItinLobPriceSummaryButtonClick", "trackItinLobAdditionalInfoButtonClick", "trackExploreButtonClick", "trackTripFolderReviewSubmission", "trackTripFolderViewReceipt", "trackTripFolderBookAgain", "trackItinPricingAdditionalInfoClick", "trackItinPricingPendingPointsClick", "trackTripProductListClick", "trackTripFolderOverviewExploreDestinationClick", "trackTripListUpcomingTabPageLoad", "upcomingFolders", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "loadTime", "trackTripListPastTabPageLoad", "pastFolders", "trackTripListCancelledTabPageLoad", "cancelledProducts", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderProduct;", "trackNewItinHotelCall", "trackItinHotelMessage", "isManageBooking", "trackItinHotelManageCallHotel", "trackHotelItinCancelHotel", "trackHotelItinChangeHotel", "trackItinHotelCancelLearnMore", "trackItinHotelChangeLearnMore", "trackItinFlightBaggageInfoClicked", "trackItinFlightBaggageInfoAirlineSupportClicked", "trackItinFlightShareIconClicked", "trackItinFlightConfirmationCopyPNR", "trackItinFlightOpenMap", "trackItinFlightCancelLearnMoreClick", "trackItinFlightCancelButtonClick", "trackItinFlightChangeButtonClick", "trackItinFlightChangeLearnMoreClick", "trackItinFlightOpenTerminalMaps", "trackItinFlightOpenDirections", "trackFlightItinAirlineSupportWebsiteClick", "trackItinFlightManageBooking", "trackItinFlightTravelerInfo", "trackTripFoldersItinGuestAdd", "trackHotelInfoSiteImageClick", "trackHotelInfoSiteNameClick", "trackItinFlightTravelerInfoPageLoad", "trackItinFlightDetailsPageLoad", "trackItinFlightManageBookingPageload", "trackFlightItinCheckInAvailableClick", "trackFlightItinAlreadyCheckedInClick", "trackFlightItinAirlineRulesRestrictionsClick", "trackFlightItinCheckInCopyPNR", "productString", "trackFlightPricingRewardsViewReceipt", "trackRefundTrackerClicked", "trackItinChangePOS", "trackItinRefresh", "trackItinSignIn", "trackItinHotelCallSupport", "trackItinFlightCallSupport", "trackHotelItinChangeAndCancelRulesDialogClick", "trackShareItinFromApp", "tripType", "appPackageName", "trackShareItinConfirmationSuccessButton", "trackItinHotelDirectionsFromContentGenerator", "trackItinHotelCall", "trackWeatherTileSwipe", "trackWeatherSeeMoreClick", "trackTemperatureToggleFahrenheitClick", "trackTemperatureToggleCelsiusClick", "trackTripFolderOverviewAttachCardClick", "attachCardClickName", "trackTripFolderOverviewCardClick", "trackingName", "trackItinCarCancelBookingButtonClicked", "trackItinCarChangeBookingButtonClicked", "trackItinCarCancellationDialogYesCancelClicked", "trackItinCarManageBookingBackButtonClicked", "trackItinCarManageBookingPageLoad", "trackItinCarManageBookingCallVendorCounter", "trackItinCarManageBookingCallVendorBooking", "trackItinCarManageBookingCustomerSupportPhoneNumberClicked", "trackItinCarManageBookingCustomerServiceLinkClicked", "trackItinCarManageBookingSeePolicyDetailsClick", "trackItinCarManageBookingCancelCollisionDamagePlanClick", "trackItinInsuranceBenefitsClicked", "trackItinInsuranceBenefitsShown", "trackItinInsuranceWidgetClick", "nameValue", "trackItinInsuranceDialogClick", "buttonName", "lobName", "trackTripAssistanceConsentDismiss", "trackRequestVIPAmenityButtonClick", "trackWeatherWidgetImpression", "trackTripTabs", "trackCardImpression", "impression", "trackCardAction", "trackTripTabsClick", "tabSelected", "trackFolderOverviewPillListImpression", "impressions", "trackTripMapPageLoad", "trackHotelCancelWithChatBotImpression", "trackItinFlightCleaningAndSafetyImpression", "trackItinFlightSeeAllCleaningAndSafetyClick", "trackItinHotelHygieneDisplay", "trackItinHotelHygieneSeeAll", "trackItinLXCleaningAndSafetyImpression", "trackItinLXSeeAllCleaningAndSafetyClick", "trackCancelHotelWithChatBotClick", "trackDestinationGuideImpression", "trackTripFolderOverviewLXCategoriesDisplayed", "Lcom/expedia/bookings/data/lx/LxCategoryType;", "trackTripFolderOverviewLXCategoriesEmpty", "trackTripFolderOverviewLXCategoriesFailed", "trackTripOverviewLxWeatherRecommendationImpression", "tab", "activityType", "trackItinCarCompleteCheckInClick", "trackItinCarCheckInDisplay", "trackItinCarDialogCompleteCheckInClick", "trackManageTripButtonClickFromStandAlone", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderLOB;", "trackManageTripButtonImpressionFromStandAlone", "trackManageTripChatNow", "trackManageTripCancelTrip", "trackManageTripCancelTripImpression", "trackManageTripChangeOrCancel", "trackManageTripViewDetails", "trackManageTripSearchSelect", "trackManageTripChatNowImpression", "trackManageTripChangeOrCancelImpression", "trackManageTripViewDetailsImpression", "trackManageTripSearchSelectImpression", "trackTravelAlertsClick", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "trackTravelAlertsImpression", "trackTripsFindLegacyItineraryClick", "trackHotelOnlineCheckInDisplay", "isCheckInAvailable", "trackHotelStartCheckInCTA", "trackHotelOnlineCheckInBrowserCTA", "trackHotelOnlineCheckInSurveyImpression", "trackHotelOnlineCheckInSurveyClosed", "trackHotelOnlineCheckInSurveySubmittedWithOptions", "isYesClicked", "isNoClicked", "isLinkError", "isConfirmationNumberError", "isHotelAppError", "isOther", "trackTripFolderOverviewHotelOnlineCheckInSelect", "trackTripFolderOverviewHotelOnlineCheckInDisplay", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ITripsTracking {
    void trackCancelHotelWithChatBotClick();

    void trackCardAction(@NotNull String trackingName);

    void trackCardImpression(@NotNull String impression);

    void trackDestinationGuideImpression();

    void trackExploreButtonClick();

    void trackFlightItinAirlineRulesRestrictionsClick();

    void trackFlightItinAirlineSupportWebsiteClick();

    void trackFlightItinAlreadyCheckedInClick();

    void trackFlightItinCheckInAvailableClick(@NotNull Map<String, String> trip);

    void trackFlightItinCheckInCopyPNR(@NotNull String productString);

    void trackFlightPricingRewardsViewReceipt();

    void trackFolderOverviewPillListImpression(@NotNull List<String> impressions);

    void trackHideAllLxAttach();

    void trackHideLxAttach();

    void trackHotelCancelWithChatBotImpression();

    void trackHotelInfoSiteImageClick();

    void trackHotelInfoSiteNameClick();

    void trackHotelItinCancelHotel();

    void trackHotelItinChangeAndCancelRulesDialogClick();

    void trackHotelItinChangeHotel();

    void trackHotelItinChatBotLinkClick();

    void trackHotelItinCheckInPoliciesDialogClick();

    void trackHotelItinManageBookingClicked();

    void trackHotelItinPricingRewardsClick();

    void trackHotelOnlineCheckInBrowserCTA();

    void trackHotelOnlineCheckInDisplay(boolean isCheckInAvailable);

    void trackHotelOnlineCheckInSurveyClosed();

    void trackHotelOnlineCheckInSurveyImpression();

    void trackHotelOnlineCheckInSurveySubmittedWithOptions(boolean isYesClicked, boolean isNoClicked, boolean isLinkError, boolean isConfirmationNumberError, boolean isHotelAppError, boolean isOther);

    void trackHotelStartCheckInCTA();

    void trackHotelTaxiCardClick();

    void trackItinCallExpediaSupportClicked(@NotNull String lob);

    void trackItinCarBackButtonClicked();

    void trackItinCarCallVendorClicked();

    void trackItinCarCancelBookingButtonClicked();

    void trackItinCarCancellationDialogYesCancelClicked();

    void trackItinCarChangeBookingButtonClicked();

    void trackItinCarChangeBookingDialogCancelClicked();

    void trackItinCarChangeLearnMoreClicked();

    void trackItinCarCheckInDisplay();

    void trackItinCarCompleteCheckInClick();

    void trackItinCarDetailsCallClicked();

    void trackItinCarDetailsDirections();

    void trackItinCarDetailsMap();

    void trackItinCarDetailsPageLoad(@NotNull Map<String, String> trip);

    void trackItinCarDialogCompleteCheckInClick();

    void trackItinCarHoursOfOperationClicked();

    void trackItinCarManageBookingBackButtonClicked();

    void trackItinCarManageBookingCallVendorBooking();

    void trackItinCarManageBookingCallVendorCounter();

    void trackItinCarManageBookingCancelCollisionDamagePlanClick();

    void trackItinCarManageBookingClicked();

    void trackItinCarManageBookingCustomerServiceLinkClicked();

    void trackItinCarManageBookingCustomerSupportPhoneNumberClicked();

    void trackItinCarManageBookingPageLoad(@NotNull Map<String, String> trip);

    void trackItinCarManageBookingSeePolicyDetailsClick();

    void trackItinCarMoreHelpClicked();

    void trackItinCarMoreHelpPageLoad(@NotNull Map<String, String> trip);

    void trackItinCarPickUpInstructionsDialogClicked();

    void trackItinCarPricingRewardsBackButtonClicked();

    void trackItinCarShareIconClicked();

    void trackItinChangePOS();

    void trackItinCruiseDetailsPageLoad(@NotNull Map<String, String> trip);

    void trackItinCruiseMoreHelpPageLoad(@NotNull Map<String, String> trip);

    void trackItinCruiseShareIconClicked();

    void trackItinCustomerServiceLinkClicked(@NotNull String lob);

    void trackItinExpandedMapZoomIn();

    void trackItinExpandedMapZoomOut();

    void trackItinExpandedMapZoomPan();

    void trackItinFlightBaggageInfoAirlineSupportClicked();

    void trackItinFlightBaggageInfoClicked();

    void trackItinFlightCallSupport();

    void trackItinFlightCancelButtonClick();

    void trackItinFlightCancelLearnMoreClick();

    void trackItinFlightChangeButtonClick();

    void trackItinFlightChangeLearnMoreClick();

    void trackItinFlightCleaningAndSafetyImpression();

    void trackItinFlightConfirmationCopyPNR();

    void trackItinFlightDetailsPageLoad(@NotNull Map<String, String> trip, String loadTime);

    void trackItinFlightManageBooking();

    void trackItinFlightManageBookingPageload(@NotNull Map<String, String> trip);

    void trackItinFlightOpenDirections();

    void trackItinFlightOpenMap();

    void trackItinFlightOpenTerminalMaps();

    void trackItinFlightSeeAllCleaningAndSafetyClick();

    void trackItinFlightShareIconClicked();

    void trackItinFlightTravelerInfo();

    void trackItinFlightTravelerInfoPageLoad(@NotNull Map<String, String> trip);

    void trackItinHotel(@NotNull Map<String, String> trip, @NotNull String uniqueId, boolean isEligibleForOnlineCheckIn);

    void trackItinHotelCall();

    void trackItinHotelCallSupport();

    void trackItinHotelCancelLearnMore();

    void trackItinHotelChangeLearnMore();

    void trackItinHotelDirections();

    void trackItinHotelDirectionsFromContentGenerator();

    void trackItinHotelExpandMap();

    void trackItinHotelHygieneDisplay();

    void trackItinHotelHygieneSeeAll();

    void trackItinHotelManageCallHotel();

    void trackItinHotelMessage(boolean isManageBooking);

    void trackItinHotelShareIconClicked();

    void trackItinHotelViewReceipt();

    void trackItinInsuranceBenefitsClicked(@NotNull String product);

    void trackItinInsuranceBenefitsShown(@NotNull String product);

    void trackItinInsuranceDialogClick(@NotNull String buttonName, @NotNull String lobName);

    void trackItinInsuranceWidgetClick(@NotNull String nameValue);

    void trackItinLXCleaningAndSafetyImpression();

    void trackItinLXSeeAllCleaningAndSafetyClick();

    void trackItinLobAdditionalInfoButtonClick(@NotNull String lob);

    void trackItinLobPriceSummaryButtonClick(@NotNull String lob);

    void trackItinLx(@NotNull Map<String, String> trip);

    void trackItinLxCallSupplierClicked();

    void trackItinLxDetailsCallClicked();

    void trackItinLxDetailsDirections();

    void trackItinLxDetailsMap();

    void trackItinLxMoreHelpClicked();

    void trackItinLxMoreHelpPageLoad(@NotNull Map<String, String> trip);

    void trackItinLxRedeemVoucher();

    void trackItinLxShareIconClicked();

    void trackItinMapDirectionsButton();

    void trackItinPricingAdditionalInfoClick(@NotNull String lob);

    void trackItinPricingPendingPointsClick(@NotNull String type);

    void trackItinPricingRewardsPageLoad(@NotNull Map<String, String> trip, @NotNull String type, @NotNull String uniqueId);

    void trackItinRefresh();

    void trackItinSignIn();

    void trackItinViewRewards(@NotNull String type);

    void trackManageTripButtonClickFromStandAlone(@NotNull TripFolderLOB lob);

    void trackManageTripButtonImpressionFromStandAlone(@NotNull TripFolderLOB lob);

    void trackManageTripCancelTrip();

    void trackManageTripCancelTripImpression();

    void trackManageTripChangeOrCancel(@NotNull TripFolderLOB lob);

    void trackManageTripChangeOrCancelImpression(@NotNull TripFolderLOB lob);

    void trackManageTripChatNow(@NotNull TripFolderLOB lob);

    void trackManageTripChatNowImpression(@NotNull TripFolderLOB lob);

    void trackManageTripSearchSelect(@NotNull TripFolderLOB lob);

    void trackManageTripSearchSelectImpression(@NotNull TripFolderLOB lob);

    void trackManageTripViewDetails(@NotNull TripFolderLOB lob);

    void trackManageTripViewDetailsImpression(@NotNull TripFolderLOB lob);

    void trackNewItinHotelCall();

    void trackRefundTrackerClicked();

    void trackRequestVIPAmenityButtonClick();

    void trackShareItinConfirmationSuccessButton(@NotNull String lob, @NotNull String appPackageName);

    void trackShareItinFromApp(@NotNull String tripType, @NotNull String appPackageName);

    void trackTemperatureToggleCelsiusClick();

    void trackTemperatureToggleFahrenheitClick();

    void trackTravelAlertsClick(@NotNull String referrerId);

    void trackTravelAlertsImpression(@NotNull String referrerId);

    void trackTripAssistanceConsentAlreadySeen(@NotNull String itinType);

    void trackTripAssistanceConsentDismiss(@NotNull String type);

    void trackTripAssistanceConsentImpression(@NotNull String itinType);

    void trackTripAssistanceConsentOptIn(@NotNull String itinType);

    void trackTripAssistanceConsentOptOut(@NotNull String itinType);

    void trackTripAssistanceDelayBannerLinkClicked(ShareConsent userConsent, DelayType delayType, TripProducts product);

    void trackTripAssistanceDelayBannerShown(ShareConsent userConsent, DelayType delayType, TripProducts product);

    void trackTripAssistanceSevereDelay(@NotNull ShareConsent userConsent);

    void trackTripAssistanceSevereDelayClick();

    void trackTripCancelledProductItemClick(int folderIndex);

    void trackTripFolderBookAgain();

    void trackTripFolderOverviewAttachCardClick(@NotNull String attachCardClickName);

    void trackTripFolderOverviewCardClick(@NotNull String trackingName);

    void trackTripFolderOverviewExploreDestinationClick();

    void trackTripFolderOverviewHotelOnlineCheckInDisplay();

    void trackTripFolderOverviewHotelOnlineCheckInSelect();

    void trackTripFolderOverviewLXCategoriesDisplayed(@NotNull LxCategoryType type);

    void trackTripFolderOverviewLXCategoriesEmpty();

    void trackTripFolderOverviewLXCategoriesFailed();

    void trackTripFolderReviewSubmission();

    void trackTripFolderViewReceipt();

    void trackTripFoldersItinGuestAdd();

    void trackTripListCancelledTabPageLoad(@NotNull List<TripFolderProduct> cancelledProducts, String loadTime);

    void trackTripListCancelledTabVisit();

    void trackTripListPastTabPageLoad(@NotNull List<TripFolder> pastFolders, String loadTime);

    void trackTripListPastTabVisit();

    void trackTripListUpcomingTabPageLoad(@NotNull List<TripFolder> upcomingFolders, String loadTime);

    void trackTripListUpcomingTabVisit();

    void trackTripMapPageLoad();

    void trackTripOverviewLxWeatherRecommendationImpression(int tab, @NotNull String activityType);

    void trackTripProductListClick(@NotNull String lob);

    void trackTripTabs();

    void trackTripTabsClick(int tabSelected);

    void trackTripsFindLegacyItineraryClick();

    void trackTripsTabClick();

    void trackWeatherSeeMoreClick();

    void trackWeatherTileSwipe();

    void trackWeatherWidgetImpression();
}
