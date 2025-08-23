package com.expedia.bookings.tripplanning.carousel;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.extensions.TextViewExtensionsKt;
import com.expedia.bookings.shared.p088vm.CarouselItemViewModel;
import com.expedia.bookings.utils.SpaceDecoration;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningCarouselViewHolder.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/carousel/TripPlanningCarouselViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", LocalState.JSON_PROPERTY_PARENT, "Landroid/widget/TextView;", "header", "Lcom/expedia/bookings/tripplanning/carousel/TripPlanningCarouselAdapter;", "tripPlanningCarouselAdapter", "<init>", "(Landroid/view/View;Landroid/widget/TextView;Lcom/expedia/bookings/tripplanning/carousel/TripPlanningCarouselAdapter;)V", "", "", "Lcom/expedia/bookings/shared/vm/CarouselItemViewModel;", "carouselItems", "", "bind", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "Landroid/widget/TextView;", "Lcom/expedia/bookings/tripplanning/carousel/TripPlanningCarouselAdapter;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripPlanningCarouselViewHolder extends RecyclerView.AbstractC4667e0 {

    @NotNull
    private final TextView header;

    @NotNull
    private final TripPlanningCarouselAdapter tripPlanningCarouselAdapter;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TripPlanningCarouselViewHolder.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/carousel/TripPlanningCarouselViewHolder$Companion;", "", "<init>", "()V", "create", "Lcom/expedia/bookings/tripplanning/carousel/TripPlanningCarouselViewHolder;", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/ViewGroup;", "tripPlanningCarouselAdapter", "Lcom/expedia/bookings/tripplanning/carousel/TripPlanningCarouselAdapter;", "inflater", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TripPlanningCarouselViewHolder create(@NotNull ViewGroup parent, @NotNull TripPlanningCarouselAdapter tripPlanningCarouselAdapter, @NotNull EGLayoutInflater inflater) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(tripPlanningCarouselAdapter, "tripPlanningCarouselAdapter");
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            View viewInflate$default = EGLayoutInflater.DefaultImpls.inflate$default(inflater, C9869R.layout.trip_planning_carousel, parent, false, 4, null);
            View viewFindViewById = viewInflate$default.findViewById(C9869R.id.trip_planning_carousel_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            View viewFindViewById2 = viewInflate$default.findViewById(C9869R.id.carousel_recycler_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
            recyclerView.setAdapter(tripPlanningCarouselAdapter);
            int dimensionPixelSize = parent.getContext().getResources().getDimensionPixelSize(C18515R.dimen.sizing__3x);
            recyclerView.addItemDecoration(new SpaceDecoration(dimensionPixelSize, 0, 0, 0, dimensionPixelSize, 0, dimensionPixelSize, 0, 174, null));
            return new TripPlanningCarouselViewHolder(viewInflate$default, (TextView) viewFindViewById, tripPlanningCarouselAdapter);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripPlanningCarouselViewHolder(@NotNull View parent, @NotNull TextView header, @NotNull TripPlanningCarouselAdapter tripPlanningCarouselAdapter) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(tripPlanningCarouselAdapter, "tripPlanningCarouselAdapter");
        this.header = header;
        this.tripPlanningCarouselAdapter = tripPlanningCarouselAdapter;
    }

    public final void bind(CharSequence header, @NotNull List<? extends CarouselItemViewModel> carouselItems) {
        Intrinsics.checkNotNullParameter(carouselItems, "carouselItems");
        TextViewExtensionsKt.setTextAndVisibility(this.header, header);
        this.tripPlanningCarouselAdapter.submitList(carouselItems);
    }
}
