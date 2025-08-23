package com.expedia.bookings.tripplanning.carousel;

import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.shared.p088vm.CarouselItemViewModel;
import com.expedia.bookings.tripplanning.TripPlanningFoldersDataKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J6\u0010\u0016\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0013R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/carousel/TripPlanningCarouselViewModel;", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "", "id", "", "header", "", "Lcom/expedia/bookings/shared/vm/CarouselItemViewModel;", "carouselItems", "<init>", "(ILjava/lang/CharSequence;Ljava/util/List;)V", "Landroidx/recyclerview/widget/RecyclerView$e0;", "viewHolder", "", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$e0;)V", "component1", "()I", "component2", "()Ljava/lang/CharSequence;", "component3", "()Ljava/util/List;", "copy", "(ILjava/lang/CharSequence;Ljava/util/List;)Lcom/expedia/bookings/tripplanning/carousel/TripPlanningCarouselViewModel;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "Ljava/lang/CharSequence;", "getHeader", "Ljava/util/List;", "getCarouselItems", "setCarouselItems", "(Ljava/util/List;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripPlanningCarouselViewModel extends LaunchDataItem {
    public static final int $stable = 8;

    @NotNull
    private List<? extends CarouselItemViewModel> carouselItems;
    private final CharSequence header;
    private final int id;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripPlanningCarouselViewModel(@CarouselId int i14, CharSequence charSequence, @NotNull List<? extends CarouselItemViewModel> carouselItems) {
        super(TripPlanningFoldersDataKeys.CAROUSEL.getKey());
        Intrinsics.checkNotNullParameter(carouselItems, "carouselItems");
        this.id = i14;
        this.header = charSequence;
        this.carouselItems = carouselItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripPlanningCarouselViewModel copy$default(TripPlanningCarouselViewModel tripPlanningCarouselViewModel, int i14, CharSequence charSequence, List list, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = tripPlanningCarouselViewModel.id;
        }
        if ((i15 & 2) != 0) {
            charSequence = tripPlanningCarouselViewModel.header;
        }
        if ((i15 & 4) != 0) {
            list = tripPlanningCarouselViewModel.carouselItems;
        }
        return tripPlanningCarouselViewModel.copy(i14, charSequence, list);
    }

    @Override // com.expedia.bookings.androidcommon.utils.LaunchDataItem
    public void bindData(@NotNull RecyclerView.AbstractC4667e0 viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ((TripPlanningCarouselViewHolder) viewHolder).bind(this.header, this.carouselItems);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final CharSequence getHeader() {
        return this.header;
    }

    @NotNull
    public final List<CarouselItemViewModel> component3() {
        return this.carouselItems;
    }

    @NotNull
    public final TripPlanningCarouselViewModel copy(@CarouselId int id4, CharSequence header, @NotNull List<? extends CarouselItemViewModel> carouselItems) {
        Intrinsics.checkNotNullParameter(carouselItems, "carouselItems");
        return new TripPlanningCarouselViewModel(id4, header, carouselItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripPlanningCarouselViewModel)) {
            return false;
        }
        TripPlanningCarouselViewModel tripPlanningCarouselViewModel = (TripPlanningCarouselViewModel) other;
        return this.id == tripPlanningCarouselViewModel.id && Intrinsics.m123810e(this.header, tripPlanningCarouselViewModel.header) && Intrinsics.m123810e(this.carouselItems, tripPlanningCarouselViewModel.carouselItems);
    }

    @NotNull
    public final List<CarouselItemViewModel> getCarouselItems() {
        return this.carouselItems;
    }

    public final CharSequence getHeader() {
        return this.header;
    }

    public final int getId() {
        return this.id;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        CharSequence charSequence = this.header;
        return ((iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + this.carouselItems.hashCode();
    }

    public final void setCarouselItems(@NotNull List<? extends CarouselItemViewModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.carouselItems = list;
    }

    @NotNull
    public String toString() {
        int i14 = this.id;
        CharSequence charSequence = this.header;
        return "TripPlanningCarouselViewModel(id=" + i14 + ", header=" + ((Object) charSequence) + ", carouselItems=" + this.carouselItems + ")";
    }
}
