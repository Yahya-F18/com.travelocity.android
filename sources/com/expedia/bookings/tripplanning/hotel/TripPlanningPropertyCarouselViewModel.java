package com.expedia.bookings.tripplanning.hotel;

import android.content.Context;
import android.view.View;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.shared.data.CarouselDataItem;
import com.expedia.bookings.shared.p088vm.CarouselItemViewModel;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningPropertyCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0013\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096\u0002J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÂ\u0003J\t\u0010#\u001a\u00020\u0007HÂ\u0003J\t\u0010$\u001a\u00020\tHÂ\u0003J1\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\t\u0010&\u001a\u00020\u000fHÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/hotel/TripPlanningPropertyCarouselViewModel;", "Lcom/expedia/bookings/shared/vm/CarouselItemViewModel;", "carouselDataItem", "Lcom/expedia/bookings/shared/data/CarouselDataItem;", "isRecentlyViewed", "", "hotelLauncher", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "tripPlanningFoldersTracking", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "<init>", "(Lcom/expedia/bookings/shared/data/CarouselDataItem;ZLcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;)V", "getCarouselDataItem", "()Lcom/expedia/bookings/shared/data/CarouselDataItem;", "position", "", "getPosition", "()I", "setPosition", "(I)V", "searchParams", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "getSearchParams", "()Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "setSearchParams", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "equals", "other", "", "component1", "component2", "component3", "component4", "copy", "hashCode", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripPlanningPropertyCarouselViewModel extends CarouselItemViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CarouselDataItem carouselDataItem;

    @NotNull
    private final HotelLauncher hotelLauncher;
    private final boolean isRecentlyViewed;
    private int position;
    public HotelSearchParams searchParams;

    @NotNull
    private final TripPlanningFoldersTracking tripPlanningFoldersTracking;

    public TripPlanningPropertyCarouselViewModel(@NotNull CarouselDataItem carouselDataItem, boolean z14, @NotNull HotelLauncher hotelLauncher, @NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking) {
        Intrinsics.checkNotNullParameter(carouselDataItem, "carouselDataItem");
        Intrinsics.checkNotNullParameter(hotelLauncher, "hotelLauncher");
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        this.carouselDataItem = carouselDataItem;
        this.isRecentlyViewed = z14;
        this.hotelLauncher = hotelLauncher;
        this.tripPlanningFoldersTracking = tripPlanningFoldersTracking;
    }

    /* renamed from: component2, reason: from getter */
    private final boolean getIsRecentlyViewed() {
        return this.isRecentlyViewed;
    }

    /* renamed from: component3, reason: from getter */
    private final HotelLauncher getHotelLauncher() {
        return this.hotelLauncher;
    }

    /* renamed from: component4, reason: from getter */
    private final TripPlanningFoldersTracking getTripPlanningFoldersTracking() {
        return this.tripPlanningFoldersTracking;
    }

    public static /* synthetic */ TripPlanningPropertyCarouselViewModel copy$default(TripPlanningPropertyCarouselViewModel tripPlanningPropertyCarouselViewModel, CarouselDataItem carouselDataItem, boolean z14, HotelLauncher hotelLauncher, TripPlanningFoldersTracking tripPlanningFoldersTracking, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            carouselDataItem = tripPlanningPropertyCarouselViewModel.carouselDataItem;
        }
        if ((i14 & 2) != 0) {
            z14 = tripPlanningPropertyCarouselViewModel.isRecentlyViewed;
        }
        if ((i14 & 4) != 0) {
            hotelLauncher = tripPlanningPropertyCarouselViewModel.hotelLauncher;
        }
        if ((i14 & 8) != 0) {
            tripPlanningFoldersTracking = tripPlanningPropertyCarouselViewModel.tripPlanningFoldersTracking;
        }
        return tripPlanningPropertyCarouselViewModel.copy(carouselDataItem, z14, hotelLauncher, tripPlanningFoldersTracking);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CarouselDataItem getCarouselDataItem() {
        return this.carouselDataItem;
    }

    @NotNull
    public final TripPlanningPropertyCarouselViewModel copy(@NotNull CarouselDataItem carouselDataItem, boolean isRecentlyViewed, @NotNull HotelLauncher hotelLauncher, @NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking) {
        Intrinsics.checkNotNullParameter(carouselDataItem, "carouselDataItem");
        Intrinsics.checkNotNullParameter(hotelLauncher, "hotelLauncher");
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        return new TripPlanningPropertyCarouselViewModel(carouselDataItem, isRecentlyViewed, hotelLauncher, tripPlanningFoldersTracking);
    }

    public boolean equals(Object other) {
        if (!(other instanceof TripPlanningPropertyCarouselViewModel)) {
            return false;
        }
        TripPlanningPropertyCarouselViewModel tripPlanningPropertyCarouselViewModel = (TripPlanningPropertyCarouselViewModel) other;
        return Intrinsics.m123810e(getCarouselDataItem(), tripPlanningPropertyCarouselViewModel.getCarouselDataItem()) && this.isRecentlyViewed == tripPlanningPropertyCarouselViewModel.isRecentlyViewed;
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
        return (((((this.carouselDataItem.hashCode() * 31) + Boolean.hashCode(this.isRecentlyViewed)) * 31) + this.hotelLauncher.hashCode()) * 31) + this.tripPlanningFoldersTracking.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        this.tripPlanningFoldersTracking.trackPropertyCarouselItemClicked(getPosition(), this.isRecentlyViewed, false);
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
        return "TripPlanningPropertyCarouselViewModel(carouselDataItem=" + this.carouselDataItem + ", isRecentlyViewed=" + this.isRecentlyViewed + ", hotelLauncher=" + this.hotelLauncher + ", tripPlanningFoldersTracking=" + this.tripPlanningFoldersTracking + ")";
    }
}
