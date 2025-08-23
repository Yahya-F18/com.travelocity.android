package com.expedia.bookings.tripplanning.searchcard;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningSearchCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "view", "Landroid/widget/TextView;", "titleTextView", "subtitleTextView", "<init>", "(Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;)V", "Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardViewModel;", "viewModel", "", "bind", "(Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardViewModel;)V", "Landroid/view/View;", "Landroid/widget/TextView;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripPlanningSearchCardViewHolder extends RecyclerView.AbstractC4667e0 {

    @NotNull
    private final TextView subtitleTextView;

    @NotNull
    private final TextView titleTextView;

    @NotNull
    private final View view;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TripPlanningSearchCardViewHolder.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardViewHolder$Companion;", "", "<init>", "()V", "create", "Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardViewHolder;", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/ViewGroup;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TripPlanningSearchCardViewHolder create(@NotNull ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = C10637Ui.inflate(C9869R.layout.trip_planning_generic_search_card_view, parent, false);
            Intrinsics.m123812g(viewInflate);
            View viewFindViewById = viewInflate.findViewById(C9869R.id.search_card_title_text_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            View viewFindViewById2 = viewInflate.findViewById(C9869R.id.search_card_subtitle_text_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            return new TripPlanningSearchCardViewHolder(viewInflate, (TextView) viewFindViewById, (TextView) viewFindViewById2);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripPlanningSearchCardViewHolder(@NotNull View view, @NotNull TextView titleTextView, @NotNull TextView subtitleTextView) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(titleTextView, "titleTextView");
        Intrinsics.checkNotNullParameter(subtitleTextView, "subtitleTextView");
        this.view = view;
        this.titleTextView = titleTextView;
        this.subtitleTextView = subtitleTextView;
    }

    public final void bind(@NotNull TripPlanningSearchCardViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.titleTextView.setText(viewModel.getTitle());
        this.subtitleTextView.setText(viewModel.getSubtitle());
        this.view.setOnClickListener(viewModel);
        this.view.setContentDescription(viewModel.getContentDescription());
    }
}
