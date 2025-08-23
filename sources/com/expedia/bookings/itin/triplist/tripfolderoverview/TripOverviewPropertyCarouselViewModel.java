package com.expedia.bookings.itin.triplist.tripfolderoverview;

import android.content.Context;
import android.view.View;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.shared.data.CarouselDataItem;
import com.expedia.bookings.shared.p088vm.CarouselItemViewModel;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripOverviewPropertyCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u000bHÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/itin/triplist/tripfolderoverview/TripOverviewPropertyCarouselViewModel;", "Lcom/expedia/bookings/shared/vm/CarouselItemViewModel;", "carouselDataItem", "Lcom/expedia/bookings/shared/data/CarouselDataItem;", "hotelLauncher", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "<init>", "(Lcom/expedia/bookings/shared/data/CarouselDataItem;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;)V", "getCarouselDataItem", "()Lcom/expedia/bookings/shared/data/CarouselDataItem;", "position", "", "getPosition", "()I", "setPosition", "(I)V", "searchParams", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "getSearchParams", "()Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "setSearchParams", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TripOverviewPropertyCarouselViewModel extends CarouselItemViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CarouselDataItem carouselDataItem;

    @NotNull
    private final HotelLauncher hotelLauncher;
    private int position;
    public HotelSearchParams searchParams;

    public TripOverviewPropertyCarouselViewModel(@NotNull CarouselDataItem carouselDataItem, @NotNull HotelLauncher hotelLauncher) {
        Intrinsics.checkNotNullParameter(carouselDataItem, "carouselDataItem");
        Intrinsics.checkNotNullParameter(hotelLauncher, "hotelLauncher");
        this.carouselDataItem = carouselDataItem;
        this.hotelLauncher = hotelLauncher;
    }

    /* renamed from: component2, reason: from getter */
    private final HotelLauncher getHotelLauncher() {
        return this.hotelLauncher;
    }

    public static /* synthetic */ TripOverviewPropertyCarouselViewModel copy$default(TripOverviewPropertyCarouselViewModel tripOverviewPropertyCarouselViewModel, CarouselDataItem carouselDataItem, HotelLauncher hotelLauncher, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            carouselDataItem = tripOverviewPropertyCarouselViewModel.carouselDataItem;
        }
        if ((i14 & 2) != 0) {
            hotelLauncher = tripOverviewPropertyCarouselViewModel.hotelLauncher;
        }
        return tripOverviewPropertyCarouselViewModel.copy(carouselDataItem, hotelLauncher);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CarouselDataItem getCarouselDataItem() {
        return this.carouselDataItem;
    }

    @NotNull
    public final TripOverviewPropertyCarouselViewModel copy(@NotNull CarouselDataItem carouselDataItem, @NotNull HotelLauncher hotelLauncher) {
        Intrinsics.checkNotNullParameter(carouselDataItem, "carouselDataItem");
        Intrinsics.checkNotNullParameter(hotelLauncher, "hotelLauncher");
        return new TripOverviewPropertyCarouselViewModel(carouselDataItem, hotelLauncher);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripOverviewPropertyCarouselViewModel)) {
            return false;
        }
        TripOverviewPropertyCarouselViewModel tripOverviewPropertyCarouselViewModel = (TripOverviewPropertyCarouselViewModel) other;
        return Intrinsics.m123810e(this.carouselDataItem, tripOverviewPropertyCarouselViewModel.carouselDataItem) && Intrinsics.m123810e(this.hotelLauncher, tripOverviewPropertyCarouselViewModel.hotelLauncher);
    }

    @Override // com.expedia.bookings.shared.p088vm.CarouselItemViewModel
    @NotNull
    public CarouselDataItem getCarouselDataItem() {
        return this.carouselDataItem;
    }

    @Override // com.expedia.bookings.shared.p088vm.CarouselItemViewModel
    public int getPosition() {
        return this.position;
    }

    @NotNull
    public final HotelSearchParams getSearchParams() {
        HotelSearchParams hotelSearchParams = this.searchParams;
        if (hotelSearchParams != null) {
            return hotelSearchParams;
        }
        Intrinsics.m123828w("searchParams");
        return null;
    }

    public int hashCode() {
        return (this.carouselDataItem.hashCode() * 31) + this.hotelLauncher.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        HotelLauncher hotelLauncher = this.hotelLauncher;
        Context context = v14.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        hotelLauncher.startHotelSearch(context, getSearchParams());
    }

    @Override // com.expedia.bookings.shared.p088vm.CarouselItemViewModel
    public void setPosition(int i14) {
        this.position = i14;
    }

    public final void setSearchParams(@NotNull HotelSearchParams hotelSearchParams) {
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<set-?>");
        this.searchParams = hotelSearchParams;
    }

    @NotNull
    public String toString() {
        return "TripOverviewPropertyCarouselViewModel(carouselDataItem=" + this.carouselDataItem + ", hotelLauncher=" + this.hotelLauncher + ")";
    }
}
