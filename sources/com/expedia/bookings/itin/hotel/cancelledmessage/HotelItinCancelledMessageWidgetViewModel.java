package com.expedia.bookings.itin.hotel.cancelledmessage;

import com.expedia.bookings.itin.common.cancelledmessage.CancelledMessageWidgetViewModel;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: HotelItinCancelledMessageWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/hotel/cancelledmessage/HotelItinCancelledMessageWidgetViewModel;", "Lcom/expedia/bookings/itin/common/cancelledmessage/CancelledMessageWidgetViewModel;", "Lvt3/a;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinSubject", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "tripsFeatureEligibilityChecker", "<init>", "(Lvt3/a;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;)V", "Lvt3/b;", "", "showCancelledMessageVisibilitySubject", "Lvt3/b;", "getShowCancelledMessageVisibilitySubject", "()Lvt3/b;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HotelItinCancelledMessageWidgetViewModel implements CancelledMessageWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Boolean> showCancelledMessageVisibilitySubject;

    public HotelItinCancelledMessageWidgetViewModel(@NotNull C78331a<Itin> itinSubject, @NotNull final ItinIdentifier identifier, @NotNull final TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker) {
        Intrinsics.checkNotNullParameter(itinSubject, "itinSubject");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(tripsFeatureEligibilityChecker, "tripsFeatureEligibilityChecker");
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.showCancelledMessageVisibilitySubject = c78332bM246056c;
        itinSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.cancelledmessage.HotelItinCancelledMessageWidgetViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Itin itin) {
                Intrinsics.m123812g(itin);
                ItinHotel hotelMatchingUniqueIdOrFirstHotelIfPresent = TripExtensionsKt.getHotelMatchingUniqueIdOrFirstHotelIfPresent(itin, identifier.getUniqueId());
                if (hotelMatchingUniqueIdOrFirstHotelIfPresent != null) {
                    this.getShowCancelledMessageVisibilitySubject().onNext(Boolean.valueOf(hotelMatchingUniqueIdOrFirstHotelIfPresent.getBookingStatus() == BookingStatus.CANCELLED && !tripsFeatureEligibilityChecker.isCouponIssuedForCancelledHotel(itin, hotelMatchingUniqueIdOrFirstHotelIfPresent)));
                }
            }
        });
    }

    @Override // com.expedia.bookings.itin.common.cancelledmessage.CancelledMessageWidgetViewModel
    @NotNull
    public C78332b<Boolean> getShowCancelledMessageVisibilitySubject() {
        return this.showCancelledMessageVisibilitySubject;
    }
}
