package com.expedia.bookings.shoppingpath;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.search.utils.PreSearchFormHelper;
import com.expedia.search.utils.SearchFormHelper;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.LodgingSRPParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import xv3.C84086k;

/* compiled from: ShoppingPathViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/shoppingpath/ShoppingPathViewModel;", "Landroidx/lifecycle/d1;", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookings/shoppingpath/HotelLaunchKeyComponents;", "hotelLaunchKeyComponents", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/PreSearchFormHelper;", "preSearchFormHelper", "<init>", "(Ltj0/c0;Lcom/expedia/bookings/shoppingpath/HotelLaunchKeyComponents;Lcom/expedia/search/utils/SearchFormHelper;Lcom/expedia/search/utils/PreSearchFormHelper;)V", "", "clearPreSearchFlags", "()V", "startHotelPerformanceTracker", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", "lodgingSRPParams", "onPreSearchParamsChanged", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;)V", "Ltj0/c0;", "Lcom/expedia/bookings/shoppingpath/HotelLaunchKeyComponents;", "Lcom/expedia/search/utils/SearchFormHelper;", "Lcom/expedia/search/utils/PreSearchFormHelper;", "Law3/d0;", "Lcom/expedia/bookings/shoppingpath/ShoppingPathActivityEvents;", "_onEvents", "Law3/d0;", "Law3/i0;", "getOnEvents", "()Law3/i0;", "onEvents", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ShoppingPathViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<ShoppingPathActivityEvents> _onEvents;

    @NotNull
    private final HotelLaunchKeyComponents hotelLaunchKeyComponents;

    @NotNull
    private final PreSearchFormHelper preSearchFormHelper;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    public ShoppingPathViewModel(@NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull HotelLaunchKeyComponents hotelLaunchKeyComponents, @NotNull SearchFormHelper searchFormHelper, @NotNull PreSearchFormHelper preSearchFormHelper) {
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(hotelLaunchKeyComponents, "hotelLaunchKeyComponents");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        Intrinsics.checkNotNullParameter(preSearchFormHelper, "preSearchFormHelper");
        this.rumTrackerProvider = rumTrackerProvider;
        this.hotelLaunchKeyComponents = hotelLaunchKeyComponents;
        this.searchFormHelper = searchFormHelper;
        this.preSearchFormHelper = preSearchFormHelper;
        this._onEvents = C5609k0.m25715b(0, 0, null, 7, null);
    }

    public final void clearPreSearchFlags() {
        this.preSearchFormHelper.clearPreSearchFlags();
    }

    @NotNull
    public final InterfaceC5605i0<ShoppingPathActivityEvents> getOnEvents() {
        return this._onEvents;
    }

    public final void onPreSearchParamsChanged(@NotNull LodgingSRPParams lodgingSRPParams) {
        PropertySearchCriteriaInput propertySearchCriteriaInputOnPreSearchParamsChanged;
        Intrinsics.checkNotNullParameter(lodgingSRPParams, "lodgingSRPParams");
        if (!this.searchFormHelper.isPreSearchEnabled() || (propertySearchCriteriaInputOnPreSearchParamsChanged = this.preSearchFormHelper.onPreSearchParamsChanged(lodgingSRPParams)) == null) {
            return;
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new ShoppingPathViewModel$onPreSearchParamsChanged$1$1(this, propertySearchCriteriaInputOnPreSearchParamsChanged, null), 3, null);
    }

    public final void startHotelPerformanceTracker() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.HOTEL_LAUNCH;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), this.hotelLaunchKeyComponents.getKeyComponentsIds(), null, 8, null));
    }
}
