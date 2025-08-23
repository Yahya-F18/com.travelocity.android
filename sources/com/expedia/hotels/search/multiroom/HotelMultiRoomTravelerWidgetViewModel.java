package com.expedia.hotels.search.multiroom;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.TravelerParams;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.utils.StrUtils;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidgetViewModel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88525o;

/* compiled from: HotelMultiRoomTravelerWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0011\u001a\u00020\u0012H\u0014J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0014J\b\u0010\u0018\u001a\u00020\u0014H\u0016J\u000e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/hotels/search/multiroom/HotelMultiRoomTravelerWidgetViewModel;", "Lcom/expedia/hotels/search/multiroom/base/BaseMultiRoomTravelerWidgetViewModel;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "hotelTracking", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/hotels/reviews/tracking/IHotelTracking;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "getHotelTracking", "()Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "stringProvider", "getStringProvider", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "resetTravelerStreams", "", "getRoomsAndTravelerText", "", ShareLogConstants.ROOMS, "", "travelers", "getTitle", "trackHotelRoomAddOrRemove", "isRoomAdded", "", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelMultiRoomTravelerWidgetViewModel extends BaseMultiRoomTravelerWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final IHotelTracking hotelTracking;

    @NotNull
    private final StringSource stringProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelMultiRoomTravelerWidgetViewModel(@NotNull StringSource stringSource, @NotNull ABTestEvaluator abTestEvaluator, @NotNull IHotelTracking hotelTracking, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        super(stringSource, abTestEvaluator, productFlavourFeatureConfig);
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        this.hotelTracking = hotelTracking;
        this.stringProvider = stringSource;
    }

    @NotNull
    public final IHotelTracking getHotelTracking() {
        return this.hotelTracking;
    }

    @Override // com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidgetViewModel
    @NotNull
    public String getRoomsAndTravelerText(int rooms, int travelers) {
        return getProductFlavourFeatureConfig().shouldRemoveRoomsTexts() ? StrUtils.formatGuestString(getStringSource(), travelers) : StrUtils.INSTANCE.formatRoomsAndGuestsString(getStringSource(), rooms, travelers);
    }

    @NotNull
    public final StringSource getStringProvider() {
        return this.stringProvider;
    }

    @Override // com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidgetViewModel
    @NotNull
    public String getTitle() {
        return getStringSource().fetch(C15181R.string.guests);
    }

    @Override // com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidgetViewModel
    public void resetTravelerStreams() {
        InterfaceC83962c disposable = getDisposable();
        if (disposable != null) {
            disposable.dispose();
        }
        setDisposable(AbstractC80849q.combineLatest(getTravelerCountListObservables(), new InterfaceC88525o() { // from class: com.expedia.hotels.search.multiroom.HotelMultiRoomTravelerWidgetViewModel.resetTravelerStreams.1
            @Override // zs3.InterfaceC88525o
            public /* bridge */ /* synthetic */ Object apply(Object obj) {
                apply((Object[]) obj);
                return Unit.f159932a;
            }

            public final void apply(Object[] roomTravelers) {
                Intrinsics.checkNotNullParameter(roomTravelers, "roomTravelers");
                HotelMultiRoomTravelerWidgetViewModel.this.getAdultsInRooms().clear();
                HotelMultiRoomTravelerWidgetViewModel.this.getChildrenInRooms().clear();
                HotelMultiRoomTravelerWidgetViewModel hotelMultiRoomTravelerWidgetViewModel = HotelMultiRoomTravelerWidgetViewModel.this;
                int i14 = 0;
                for (Object obj : roomTravelers) {
                    i14++;
                    Intrinsics.m123813h(obj, "null cannot be cast to non-null type com.expedia.bookings.data.TravelerParams");
                    TravelerParams travelerParams = (TravelerParams) obj;
                    hotelMultiRoomTravelerWidgetViewModel.getAdultsInRooms().put(Integer.valueOf(i14), Integer.valueOf(travelerParams.getNumberOfAdults()));
                    hotelMultiRoomTravelerWidgetViewModel.getChildrenInRooms().put(Integer.valueOf(i14), travelerParams.getChildrenAges());
                }
                HotelMultiRoomTravelerWidgetViewModel hotelMultiRoomTravelerWidgetViewModel2 = HotelMultiRoomTravelerWidgetViewModel.this;
                boolean zIsChildCountIncreasesInLastRoom = hotelMultiRoomTravelerWidgetViewModel2.isChildCountIncreasesInLastRoom(hotelMultiRoomTravelerWidgetViewModel2.getChildrenInRooms());
                HotelMultiRoomTravelerWidgetViewModel.this.getAdultTravelersPerRoom().onNext(HotelMultiRoomTravelerWidgetViewModel.this.getAdultsInRooms());
                HotelMultiRoomTravelerWidgetViewModel.this.getChildTravelerAgesPerRoom().onNext(HotelMultiRoomTravelerWidgetViewModel.this.getChildrenInRooms());
                int iH1 = CollectionsKt.m123334h1(HotelMultiRoomTravelerWidgetViewModel.this.getAdultsInRooms().values()) + C41064g.m123538A(HotelMultiRoomTravelerWidgetViewModel.this.getChildrenInRooms().values()).size();
                HotelMultiRoomTravelerWidgetViewModel hotelMultiRoomTravelerWidgetViewModel3 = HotelMultiRoomTravelerWidgetViewModel.this;
                ArrayList arrayList = new ArrayList(roomTravelers.length);
                for (Object obj2 : roomTravelers) {
                    Intrinsics.m123813h(obj2, "null cannot be cast to non-null type com.expedia.bookings.data.TravelerParams");
                    arrayList.add((TravelerParams) obj2);
                }
                hotelMultiRoomTravelerWidgetViewModel3.setCurrentTravelerParams(arrayList);
                HotelMultiRoomTravelerWidgetViewModel.this.getTravelerAndRoomsCount().onNext(new Pair<>(Integer.valueOf(iH1), Integer.valueOf(HotelMultiRoomTravelerWidgetViewModel.this.getAdultsInRooms().size())));
                HotelMultiRoomTravelerWidgetViewModel.this.getChildrenCountIncreases().onNext(Boolean.valueOf(zIsChildCountIncreasesInLastRoom));
            }
        }).subscribe());
    }

    public final void trackHotelRoomAddOrRemove(boolean isRoomAdded) {
        this.hotelTracking.trackHotelRoomAddOrRemove(isRoomAdded);
    }
}
