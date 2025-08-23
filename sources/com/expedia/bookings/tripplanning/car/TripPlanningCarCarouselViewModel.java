package com.expedia.bookings.tripplanning.car;

import android.content.Context;
import android.view.View;
import com.expedia.bookings.shared.data.CarouselDataItem;
import com.expedia.bookings.shared.p088vm.CarouselItemViewModel;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expedia.bookings.utils.navigation.CarRouter;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningCarCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096\u0002J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÂ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÂ\u0003J\t\u0010\u001f\u001a\u00020\tHÂ\u0003J1\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\t\u0010!\u001a\u00020\u000fHÖ\u0001J\t\u0010\"\u001a\u00020\u0007HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/car/TripPlanningCarCarouselViewModel;", "Lcom/expedia/bookings/shared/vm/CarouselItemViewModel;", "carouselDataItem", "Lcom/expedia/bookings/shared/data/CarouselDataItem;", "router", "Lcom/expedia/bookings/utils/navigation/CarRouter;", "url", "", "tripPlanningFoldersTracking", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "<init>", "(Lcom/expedia/bookings/shared/data/CarouselDataItem;Lcom/expedia/bookings/utils/navigation/CarRouter;Ljava/lang/String;Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;)V", "getCarouselDataItem", "()Lcom/expedia/bookings/shared/data/CarouselDataItem;", "position", "", "getPosition", "()I", "setPosition", "(I)V", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "equals", "", "other", "", "component1", "component2", "component3", "component4", "copy", "hashCode", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripPlanningCarCarouselViewModel extends CarouselItemViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CarouselDataItem carouselDataItem;
    private int position;

    @NotNull
    private final CarRouter router;

    @NotNull
    private final TripPlanningFoldersTracking tripPlanningFoldersTracking;

    @NotNull
    private final String url;

    public TripPlanningCarCarouselViewModel(@NotNull CarouselDataItem carouselDataItem, @NotNull CarRouter router, @NotNull String url, @NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking) {
        Intrinsics.checkNotNullParameter(carouselDataItem, "carouselDataItem");
        Intrinsics.checkNotNullParameter(router, "router");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        this.carouselDataItem = carouselDataItem;
        this.router = router;
        this.url = url;
        this.tripPlanningFoldersTracking = tripPlanningFoldersTracking;
    }

    /* renamed from: component2, reason: from getter */
    private final CarRouter getRouter() {
        return this.router;
    }

    /* renamed from: component3, reason: from getter */
    private final String getUrl() {
        return this.url;
    }

    /* renamed from: component4, reason: from getter */
    private final TripPlanningFoldersTracking getTripPlanningFoldersTracking() {
        return this.tripPlanningFoldersTracking;
    }

    public static /* synthetic */ TripPlanningCarCarouselViewModel copy$default(TripPlanningCarCarouselViewModel tripPlanningCarCarouselViewModel, CarouselDataItem carouselDataItem, CarRouter carRouter, String str, TripPlanningFoldersTracking tripPlanningFoldersTracking, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            carouselDataItem = tripPlanningCarCarouselViewModel.carouselDataItem;
        }
        if ((i14 & 2) != 0) {
            carRouter = tripPlanningCarCarouselViewModel.router;
        }
        if ((i14 & 4) != 0) {
            str = tripPlanningCarCarouselViewModel.url;
        }
        if ((i14 & 8) != 0) {
            tripPlanningFoldersTracking = tripPlanningCarCarouselViewModel.tripPlanningFoldersTracking;
        }
        return tripPlanningCarCarouselViewModel.copy(carouselDataItem, carRouter, str, tripPlanningFoldersTracking);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CarouselDataItem getCarouselDataItem() {
        return this.carouselDataItem;
    }

    @NotNull
    public final TripPlanningCarCarouselViewModel copy(@NotNull CarouselDataItem carouselDataItem, @NotNull CarRouter router, @NotNull String url, @NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking) {
        Intrinsics.checkNotNullParameter(carouselDataItem, "carouselDataItem");
        Intrinsics.checkNotNullParameter(router, "router");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        return new TripPlanningCarCarouselViewModel(carouselDataItem, router, url, tripPlanningFoldersTracking);
    }

    public boolean equals(Object other) {
        if (!(other instanceof TripPlanningCarCarouselViewModel)) {
            return false;
        }
        TripPlanningCarCarouselViewModel tripPlanningCarCarouselViewModel = (TripPlanningCarCarouselViewModel) other;
        return Intrinsics.m123810e(getCarouselDataItem(), tripPlanningCarCarouselViewModel.getCarouselDataItem()) && Intrinsics.m123810e(this.url, tripPlanningCarCarouselViewModel.url);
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

    public int hashCode() {
        return (((((this.carouselDataItem.hashCode() * 31) + this.router.hashCode()) * 31) + this.url.hashCode()) * 31) + this.tripPlanningFoldersTracking.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        this.tripPlanningFoldersTracking.trackCarRecentlyViewedCarouselItemClicked(getPosition());
        CarRouter carRouter = this.router;
        Context context = v14.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CarRouter.DefaultImpls.goToCarsSearch$default(carRouter, context, this.url, 0, 4, null);
    }

    @Override // com.expedia.bookings.shared.p088vm.CarouselItemViewModel
    public void setPosition(int i14) {
        this.position = i14;
    }

    @NotNull
    public String toString() {
        return "TripPlanningCarCarouselViewModel(carouselDataItem=" + this.carouselDataItem + ", router=" + this.router + ", url=" + this.url + ", tripPlanningFoldersTracking=" + this.tripPlanningFoldersTracking + ")";
    }
}
