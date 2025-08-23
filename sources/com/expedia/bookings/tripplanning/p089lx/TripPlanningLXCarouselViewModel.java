package com.expedia.bookings.tripplanning.p089lx;

import android.content.Context;
import android.view.View;
import com.expedia.bookings.shared.data.CarouselDataItem;
import com.expedia.bookings.shared.p088vm.CarouselItemViewModel;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningLXCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÂ\u0003J\t\u0010 \u001a\u00020\u0007HÂ\u0003J\t\u0010!\u001a\u00020\tHÂ\u0003J1\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010#\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u000fHÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/lx/TripPlanningLXCarouselViewModel;", "Lcom/expedia/bookings/shared/vm/CarouselItemViewModel;", "carouselDataItem", "Lcom/expedia/bookings/shared/data/CarouselDataItem;", "isRecentlyViewed", "", "lxNavigator", "Lcom/expedia/lx/common/LXNavigator;", "tripPlanningTracking", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "<init>", "(Lcom/expedia/bookings/shared/data/CarouselDataItem;ZLcom/expedia/lx/common/LXNavigator;Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;)V", "getCarouselDataItem", "()Lcom/expedia/bookings/shared/data/CarouselDataItem;", "position", "", "getPosition", "()I", "setPosition", "(I)V", "searchParams", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "getSearchParams", "()Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "setSearchParams", "(Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;)V", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripPlanningLXCarouselViewModel extends CarouselItemViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CarouselDataItem carouselDataItem;
    private final boolean isRecentlyViewed;

    @NotNull
    private final LXNavigator lxNavigator;
    private int position;
    public LXInfositeParcelableParams searchParams;

    @NotNull
    private final TripPlanningFoldersTracking tripPlanningTracking;

    public TripPlanningLXCarouselViewModel(@NotNull CarouselDataItem carouselDataItem, boolean z14, @NotNull LXNavigator lxNavigator, @NotNull TripPlanningFoldersTracking tripPlanningTracking) {
        Intrinsics.checkNotNullParameter(carouselDataItem, "carouselDataItem");
        Intrinsics.checkNotNullParameter(lxNavigator, "lxNavigator");
        Intrinsics.checkNotNullParameter(tripPlanningTracking, "tripPlanningTracking");
        this.carouselDataItem = carouselDataItem;
        this.isRecentlyViewed = z14;
        this.lxNavigator = lxNavigator;
        this.tripPlanningTracking = tripPlanningTracking;
    }

    /* renamed from: component2, reason: from getter */
    private final boolean getIsRecentlyViewed() {
        return this.isRecentlyViewed;
    }

    /* renamed from: component3, reason: from getter */
    private final LXNavigator getLxNavigator() {
        return this.lxNavigator;
    }

    /* renamed from: component4, reason: from getter */
    private final TripPlanningFoldersTracking getTripPlanningTracking() {
        return this.tripPlanningTracking;
    }

    public static /* synthetic */ TripPlanningLXCarouselViewModel copy$default(TripPlanningLXCarouselViewModel tripPlanningLXCarouselViewModel, CarouselDataItem carouselDataItem, boolean z14, LXNavigator lXNavigator, TripPlanningFoldersTracking tripPlanningFoldersTracking, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            carouselDataItem = tripPlanningLXCarouselViewModel.carouselDataItem;
        }
        if ((i14 & 2) != 0) {
            z14 = tripPlanningLXCarouselViewModel.isRecentlyViewed;
        }
        if ((i14 & 4) != 0) {
            lXNavigator = tripPlanningLXCarouselViewModel.lxNavigator;
        }
        if ((i14 & 8) != 0) {
            tripPlanningFoldersTracking = tripPlanningLXCarouselViewModel.tripPlanningTracking;
        }
        return tripPlanningLXCarouselViewModel.copy(carouselDataItem, z14, lXNavigator, tripPlanningFoldersTracking);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CarouselDataItem getCarouselDataItem() {
        return this.carouselDataItem;
    }

    @NotNull
    public final TripPlanningLXCarouselViewModel copy(@NotNull CarouselDataItem carouselDataItem, boolean isRecentlyViewed, @NotNull LXNavigator lxNavigator, @NotNull TripPlanningFoldersTracking tripPlanningTracking) {
        Intrinsics.checkNotNullParameter(carouselDataItem, "carouselDataItem");
        Intrinsics.checkNotNullParameter(lxNavigator, "lxNavigator");
        Intrinsics.checkNotNullParameter(tripPlanningTracking, "tripPlanningTracking");
        return new TripPlanningLXCarouselViewModel(carouselDataItem, isRecentlyViewed, lxNavigator, tripPlanningTracking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripPlanningLXCarouselViewModel)) {
            return false;
        }
        TripPlanningLXCarouselViewModel tripPlanningLXCarouselViewModel = (TripPlanningLXCarouselViewModel) other;
        return Intrinsics.m123810e(this.carouselDataItem, tripPlanningLXCarouselViewModel.carouselDataItem) && this.isRecentlyViewed == tripPlanningLXCarouselViewModel.isRecentlyViewed && Intrinsics.m123810e(this.lxNavigator, tripPlanningLXCarouselViewModel.lxNavigator) && Intrinsics.m123810e(this.tripPlanningTracking, tripPlanningLXCarouselViewModel.tripPlanningTracking);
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
    public final LXInfositeParcelableParams getSearchParams() {
        LXInfositeParcelableParams lXInfositeParcelableParams = this.searchParams;
        if (lXInfositeParcelableParams != null) {
            return lXInfositeParcelableParams;
        }
        Intrinsics.m123828w("searchParams");
        return null;
    }

    public int hashCode() {
        return (((((this.carouselDataItem.hashCode() * 31) + Boolean.hashCode(this.isRecentlyViewed)) * 31) + this.lxNavigator.hashCode()) * 31) + this.tripPlanningTracking.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        this.tripPlanningTracking.trackLXCarouselItemClicked(getPosition(), this.isRecentlyViewed);
        LXNavigator lXNavigator = this.lxNavigator;
        Context context = v14.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LXNavigator.DefaultImpls.goToLXInfosite$default(lXNavigator, context, getSearchParams(), false, 4, null);
    }

    @Override // com.expedia.bookings.shared.p088vm.CarouselItemViewModel
    public void setPosition(int i14) {
        this.position = i14;
    }

    public final void setSearchParams(@NotNull LXInfositeParcelableParams lXInfositeParcelableParams) {
        Intrinsics.checkNotNullParameter(lXInfositeParcelableParams, "<set-?>");
        this.searchParams = lXInfositeParcelableParams;
    }

    @NotNull
    public String toString() {
        return "TripPlanningLXCarouselViewModel(carouselDataItem=" + this.carouselDataItem + ", isRecentlyViewed=" + this.isRecentlyViewed + ", lxNavigator=" + this.lxNavigator + ", tripPlanningTracking=" + this.tripPlanningTracking + ")";
    }
}
