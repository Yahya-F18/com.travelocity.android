package com.expedia.bookings.itin.hotel.details.viewreceipt;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptViewModel;
import com.expedia.bookings.itin.helpers.GuestAndSharedHelper;
import com.expedia.bookings.itin.tripstore.data.HotelPropertyInfo;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import ws3.AbstractC80849q;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88527q;

/* compiled from: HotelItinViewReceiptViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!\"\u0004\b$\u0010%R \u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/itin/hotel/details/viewreceipt/HotelItinViewReceiptViewModel;", "Lcom/expedia/bookings/itin/common/viewreceipt/ItinViewReceiptViewModel;", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "webViewLauncher", "Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "tripsTracking", "Lcom/expedia/bookings/itin/helpers/GuestAndSharedHelper;", "guestAndSharedHelper", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "strings", "Lvt3/a;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinSubject", "<init>", "(Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;Lcom/expedia/bookings/itin/helpers/GuestAndSharedHelper;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lvt3/a;)V", "itin", "", "checkIfHotelNameExists", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)Z", "isItinPartOfBundle", "shouldShowViewReceipt", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "Lcom/expedia/bookings/itin/helpers/GuestAndSharedHelper;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lvt3/b;", "", "viewReceiptClickSubject", "Lvt3/b;", "getViewReceiptClickSubject", "()Lvt3/b;", "showReceiptSubject", "getShowReceiptSubject", "setShowReceiptSubject", "(Lvt3/b;)V", "viewReceiptLaunchParamsSubject", "Lvt3/a;", "getViewReceiptLaunchParamsSubject", "()Lvt3/a;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HotelItinViewReceiptViewModel implements ItinViewReceiptViewModel {
    public static final int $stable = 8;

    @NotNull
    private final GuestAndSharedHelper guestAndSharedHelper;

    @NotNull
    private final ItinIdentifier identifier;

    @NotNull
    private C78332b<Unit> showReceiptSubject;

    @NotNull
    private final StringSource strings;

    @NotNull
    private final ITripsTracking tripsTracking;

    @NotNull
    private final C78332b<Unit> viewReceiptClickSubject;

    @NotNull
    private final C78331a<Itin> viewReceiptLaunchParamsSubject;

    @NotNull
    private final WebViewLauncher webViewLauncher;

    public HotelItinViewReceiptViewModel(@NotNull ItinIdentifier identifier, @NotNull WebViewLauncher webViewLauncher, @NotNull ITripsTracking tripsTracking, @NotNull GuestAndSharedHelper guestAndSharedHelper, @NotNull StringSource strings, @NotNull C78331a<Itin> itinSubject) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(tripsTracking, "tripsTracking");
        Intrinsics.checkNotNullParameter(guestAndSharedHelper, "guestAndSharedHelper");
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(itinSubject, "itinSubject");
        this.identifier = identifier;
        this.webViewLauncher = webViewLauncher;
        this.tripsTracking = tripsTracking;
        this.guestAndSharedHelper = guestAndSharedHelper;
        this.strings = strings;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.viewReceiptClickSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.showReceiptSubject = c78332bM246056c2;
        C78331a<Itin> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.viewReceiptLaunchParamsSubject = c78331aM246046c;
        AbstractC80849q<Itin> abstractC80849qFilter = itinSubject.filter(new InterfaceC88527q() { // from class: com.expedia.bookings.itin.hotel.details.viewreceipt.HotelItinViewReceiptViewModel.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Itin itin) {
                return HotelItinViewReceiptViewModel.this.shouldShowViewReceipt(itin);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qFilter, "filter(...)");
        ObservableExtensionsKt.safeSubscribe(abstractC80849qFilter, new Function1() { // from class: com.expedia.bookings.itin.hotel.details.viewreceipt.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelItinViewReceiptViewModel._init_$lambda$0(this.f48563d, (Itin) obj);
            }
        });
        getViewReceiptClickSubject().withLatestFrom(getViewReceiptLaunchParamsSubject(), new InterfaceC88513c() { // from class: com.expedia.bookings.itin.hotel.details.viewreceipt.HotelItinViewReceiptViewModel.3
            @Override // zs3.InterfaceC88513c
            public /* bridge */ /* synthetic */ Object apply(Object obj, Object obj2) {
                apply((Unit) obj, (Itin) obj2);
                return Unit.f159932a;
            }

            public final void apply(Unit unit, Itin itin) {
                HotelPropertyInfo hotelPropertyInfo;
                String itineraryReceiptURL = itin.getItineraryReceiptURL();
                Intrinsics.m123812g(itin);
                ItinHotel hotelMatchingUniqueIdOrFirstHotelIfPresent = TripExtensionsKt.getHotelMatchingUniqueIdOrFirstHotelIfPresent(itin, HotelItinViewReceiptViewModel.this.identifier.getUniqueId());
                String name = (hotelMatchingUniqueIdOrFirstHotelIfPresent == null || (hotelPropertyInfo = hotelMatchingUniqueIdOrFirstHotelIfPresent.getHotelPropertyInfo()) == null) ? null : hotelPropertyInfo.getName();
                if (itineraryReceiptURL == null || StringsKt.m130339n0(itineraryReceiptURL) || name == null || StringsKt.m130339n0(name)) {
                    return;
                }
                WebViewLauncher.DefaultImpls.launchWebViewSharableActivity$default(HotelItinViewReceiptViewModel.this.webViewLauncher, HotelItinViewReceiptViewModel.this.strings.fetchWithPhrase(C9867R.string.itin_view_receipt_title_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a(UrlParamsAndKeys.tripParam, name))), itineraryReceiptURL, null, HotelItinViewReceiptViewModel.this.guestAndSharedHelper.isProductGuestOrShared(HotelItinViewReceiptViewModel.this.identifier), false, 16, null);
                HotelItinViewReceiptViewModel.this.tripsTracking.trackItinHotelViewReceipt();
            }
        }).subscribe();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(HotelItinViewReceiptViewModel hotelItinViewReceiptViewModel, Itin itin) {
        String itineraryReceiptURL = itin.getItineraryReceiptURL();
        if (itineraryReceiptURL != null && !StringsKt.m130339n0(itineraryReceiptURL)) {
            Intrinsics.m123812g(itin);
            if (hotelItinViewReceiptViewModel.checkIfHotelNameExists(itin)) {
                hotelItinViewReceiptViewModel.getShowReceiptSubject().onNext(Unit.f159932a);
            }
        }
        hotelItinViewReceiptViewModel.getViewReceiptLaunchParamsSubject().onNext(itin);
        return Unit.f159932a;
    }

    private final boolean checkIfHotelNameExists(Itin itin) {
        HotelPropertyInfo hotelPropertyInfo;
        ItinHotel hotelMatchingUniqueIdOrFirstHotelIfPresent = TripExtensionsKt.getHotelMatchingUniqueIdOrFirstHotelIfPresent(itin, this.identifier.getUniqueId());
        String name = (hotelMatchingUniqueIdOrFirstHotelIfPresent == null || (hotelPropertyInfo = hotelMatchingUniqueIdOrFirstHotelIfPresent.getHotelPropertyInfo()) == null) ? null : hotelPropertyInfo.getName();
        return !(name == null || StringsKt.m130339n0(name));
    }

    private final boolean isItinPartOfBundle(Itin itin) {
        return TripExtensionsKt.isPackage(itin) || TripExtensionsKt.isMultiItemCheckout(itin);
    }

    @Override // com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptViewModel
    @NotNull
    public C78332b<Unit> getShowReceiptSubject() {
        return this.showReceiptSubject;
    }

    @Override // com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptViewModel
    @NotNull
    public C78332b<Unit> getViewReceiptClickSubject() {
        return this.viewReceiptClickSubject;
    }

    @Override // com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptViewModel
    @NotNull
    public C78331a<Itin> getViewReceiptLaunchParamsSubject() {
        return this.viewReceiptLaunchParamsSubject;
    }

    public void setShowReceiptSubject(@NotNull C78332b<Unit> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.showReceiptSubject = c78332b;
    }

    public final boolean shouldShowViewReceipt(Itin itin) {
        return (itin == null || isItinPartOfBundle(itin)) ? false : true;
    }
}
