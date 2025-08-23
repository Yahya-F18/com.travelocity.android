package com.expedia.search.utils;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.HotelSearchResponse;
import com.expedia.hotels.deeplink.HotelExtras;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84107p0;

/* compiled from: SearchFormParamsManager.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00158F¢\u0006\f\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00158F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0019\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00158F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/search/utils/SearchFormParamsManager;", "", "Lxv3/k0;", "ioDispatcher", "<init>", "(Lxv3/k0;)V", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "newHotelSearchParams", "", "updateHotelSearchParams", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "updateSrpPlaybackHotelSearchParams", "Lcom/expedia/bookings/data/hotels/HotelSearchResponse;", "hotelSearchResponse", "updateDates", "(Lcom/expedia/bookings/data/hotels/HotelSearchResponse;)V", "Lxv3/k0;", "Law3/e0;", "_hotelSearchParams", "Law3/e0;", "_srpPlaybackHotelSearchParams", "Law3/s0;", "getHotelSearchParamsWithDelay", "()Law3/s0;", "getHotelSearchParamsWithDelay$annotations", "()V", "hotelSearchParamsWithDelay", "getHotelSearchParams", HotelExtras.EXTRA_HOTEL_SEARCH_PARAMS, "getSrpPlaybackHotelSearchParams", "srpPlaybackHotelSearchParams", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SearchFormParamsManager {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<HotelSearchParams> _hotelSearchParams;

    @NotNull
    private final InterfaceC5597e0<HotelSearchParams> _srpPlaybackHotelSearchParams;

    @NotNull
    private final AbstractC84087k0 ioDispatcher;

    public SearchFormParamsManager(@NotNull AbstractC84087k0 ioDispatcher) {
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.ioDispatcher = ioDispatcher;
        this._hotelSearchParams = C5629u0.m25784a(null);
        this._srpPlaybackHotelSearchParams = C5629u0.m25784a(null);
    }

    @NotNull
    public final InterfaceC5625s0<HotelSearchParams> getHotelSearchParams() {
        return C5608k.m25678b(this._hotelSearchParams);
    }

    @NotNull
    public final InterfaceC5625s0<HotelSearchParams> getHotelSearchParamsWithDelay() {
        return C5608k.m25683d0(C5608k.m25705r(this._hotelSearchParams, 1000L), C84107p0.m264714a(this.ioDispatcher), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 0L, 0L, 3, null), this._hotelSearchParams.getValue());
    }

    @NotNull
    public final InterfaceC5625s0<HotelSearchParams> getSrpPlaybackHotelSearchParams() {
        return C5608k.m25678b(this._srpPlaybackHotelSearchParams);
    }

    public final void updateDates(@NotNull HotelSearchResponse hotelSearchResponse) {
        HotelSearchParams hotelSearchParamsCopy$default;
        Intrinsics.checkNotNullParameter(hotelSearchResponse, "hotelSearchResponse");
        HotelSearchParams value = this._srpPlaybackHotelSearchParams.getValue();
        InterfaceC5597e0<HotelSearchParams> interfaceC5597e0 = this._srpPlaybackHotelSearchParams;
        if (value != null) {
            hotelSearchParamsCopy$default = HotelSearchParams.copy$default(value, null, hotelSearchResponse.getHotelResolvedCheckInDate(), hotelSearchResponse.getHotelResolvedCheckOutDate(), null, 0, null, false, null, null, null, false, false, null, false, false, null, null, hotelSearchResponse.getHotelFlexibleSearchData(), 0, null, 917497, null);
        } else {
            hotelSearchParamsCopy$default = null;
        }
        interfaceC5597e0.setValue(hotelSearchParamsCopy$default);
    }

    public final void updateHotelSearchParams(HotelSearchParams newHotelSearchParams) {
        if (Intrinsics.m123810e(SearchFormParamsManagerKt.toPropertyCriteriaInput(this._hotelSearchParams.getValue()), SearchFormParamsManagerKt.toPropertyCriteriaInput(newHotelSearchParams))) {
            return;
        }
        this._hotelSearchParams.setValue(newHotelSearchParams);
    }

    public final void updateSrpPlaybackHotelSearchParams(HotelSearchParams newHotelSearchParams) {
        if (Intrinsics.m123810e(SearchFormParamsManagerKt.toPropertyCriteriaInput(this._srpPlaybackHotelSearchParams.getValue()), SearchFormParamsManagerKt.toPropertyCriteriaInput(newHotelSearchParams))) {
            return;
        }
        this._srpPlaybackHotelSearchParams.setValue(newHotelSearchParams);
    }

    public static /* synthetic */ void getHotelSearchParamsWithDelay$annotations() {
    }
}
