package h72;

import b21.Event;
import b21.Experience;
import b21.HelpCenterTripBookingIntentSelected;
import b21.WorkFlowList;
import b21.WorkFlowListItem;
import c21.HelpCenterTripSelected;
import c21.Trip;
import c21.TripDetailListItem;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: HelpCenterTripClickStreamEvents.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a1\u0010\u000b\u001a\u00020\u0005*\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Ltz2/v;", "", "numberOfBookings", "", "header", "", "b", "(Ltz2/v;Ljava/lang/Integer;Ljava/lang/String;)V", CancelUrlParams.intent, "productLine", "orderLineId", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h72.c */
/* loaded from: classes19.dex */
public final class C31486c {
    /* renamed from: a */
    public static final void m93687a(@NotNull InterfaceC74590v interfaceC74590v, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        InterfaceC74590v.a.m234668b(interfaceC74590v, new HelpCenterTripBookingIntentSelected(new Event(null, ClickstreamConstants.SEARCH_CATEGORY, null, null, EnumC31484a.f118065h.getAction(), null, null, null, 237, null), new Experience("help_center_booking_details", null, 2, null), new WorkFlowList(new WorkFlowListItem[]{new WorkFlowListItem(str, str3, str2)})), null, 2, null);
    }

    /* renamed from: b */
    public static final void m93688b(@NotNull InterfaceC74590v interfaceC74590v, Integer num, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        InterfaceC74590v.a.m234668b(interfaceC74590v, new HelpCenterTripSelected(new c21.Event(null, ClickstreamConstants.SEARCH_CATEGORY, null, null, EnumC31484a.f118064g.getAction(), null, null, null, 237, null), new c21.Experience("help_center_booking_details", null, 2, null), new Trip(new TripDetailListItem[]{new TripDetailListItem(str, Integer.valueOf(num != null ? num.intValue() : 0))})), null, 2, null);
    }
}
