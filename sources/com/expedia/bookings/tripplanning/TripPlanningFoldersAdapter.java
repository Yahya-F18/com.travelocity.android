package com.expedia.bookings.tripplanning;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC4708n;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSMessagingCard;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader;
import com.expedia.bookings.launch.coupon.CouponCardViewHolder;
import com.expedia.bookings.launch.pullrefresh.PullRefreshMessageViewHolder;
import com.expedia.bookings.tripplanning.carousel.TripPlanningCarouselAdapter;
import com.expedia.bookings.tripplanning.carousel.TripPlanningCarouselViewHolder;
import com.expedia.bookings.tripplanning.crosssell.TripPlanningHotelXSellViewHolder;
import com.expedia.bookings.tripplanning.directword.TripPlanningDirectWordViewHolder;
import com.expedia.bookings.tripplanning.explore.TravelGuideViewHolder;
import com.expedia.bookings.tripplanning.flight.TripPlanningFlightDetailViewHolder;
import com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardViewHolder;
import com.expedia.bookings.utils.AnimatorSource;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expedia.bookings.widget.shared.TextViewHolder;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qt3.C63079a;
import xs3.C83961b;

/* compiled from: TripPlanningFoldersAdapter.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0017\u0010#\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/TripPlanningFoldersAdapter;", "Landroidx/recyclerview/widget/n;", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "imageLoader", "Lcom/expedia/bookings/utils/AnimatorSource;", "animatorSource", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "layoutInflater", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;Lcom/expedia/bookings/utils/AnimatorSource;Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;)V", "", "resId", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/View;", "createView", "(ILandroid/view/ViewGroup;)Landroid/view/View;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$e0;I)V", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$e0;", "getItemViewType", "(I)I", "onDestroy", "()V", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "Lcom/expedia/bookings/utils/AnimatorSource;", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripPlanningFoldersAdapter extends AbstractC4708n<LaunchDataItem, RecyclerView.AbstractC4667e0> {
    public static final int $stable = 8;

    @NotNull
    private final AnimatorSource animatorSource;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final ImageLoader imageLoader;

    @NotNull
    private final EGLayoutInflater layoutInflater;

    /* compiled from: TripPlanningFoldersAdapter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TripPlanningFoldersDataKeys.values().length];
            try {
                iArr[TripPlanningFoldersDataKeys.SECTION_HEADER_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.SECTION_SUBHEADER_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.DESTINATION_VIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.SEARCH_CARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.CAROUSEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.FLIGHT_SEARCH_DETAIL_CARD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.COUPON_BANNER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.PULL_REFRESH_MESSAGE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.HOTEL_XSELL_BANNER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.DIRECT_WORD.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripPlanningFoldersAdapter(@NotNull ImageLoader imageLoader, @NotNull AnimatorSource animatorSource, @NotNull EGLayoutInflater layoutInflater) {
        super(TripPlanningDiffUtil.INSTANCE);
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(animatorSource, "animatorSource");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        this.imageLoader = imageLoader;
        this.animatorSource = animatorSource;
        this.layoutInflater = layoutInflater;
        this.compositeDisposable = new C83961b();
    }

    private final View createView(int resId, ViewGroup parent) {
        View viewInflate = C10637Ui.inflate(resId, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemViewType(int position) {
        return getItem(position).getKey();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull RecyclerView.AbstractC4667e0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        getItem(position).bindData(holder);
        if (holder instanceof PullRefreshMessageViewHolder) {
            C63079a.m196324a(((PullRefreshMessageViewHolder) holder).getCompositeDisposable(), this.compositeDisposable);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (WhenMappings.$EnumSwitchMapping$0[TripPlanningFoldersDataKeys.INSTANCE.fromKey(viewType).ordinal()]) {
            case 1:
                View viewCreateView = createView(C9869R.layout.trip_planning_section_header, parent);
                Intrinsics.m123813h(viewCreateView, "null cannot be cast to non-null type com.eg.android.ui.components.TextView");
                return new TextViewHolder((TextView) viewCreateView);
            case 2:
                View viewCreateView2 = createView(C9869R.layout.trip_planning_section_subheader, parent);
                Intrinsics.m123813h(viewCreateView2, "null cannot be cast to non-null type com.eg.android.ui.components.TextView");
                return new TextViewHolder((TextView) viewCreateView2);
            case 3:
                return TravelGuideViewHolder.INSTANCE.create(parent, this.imageLoader);
            case 4:
                return TripPlanningSearchCardViewHolder.INSTANCE.create(parent);
            case 5:
                return TripPlanningCarouselViewHolder.INSTANCE.create(parent, new TripPlanningCarouselAdapter(this.imageLoader, this.layoutInflater), this.layoutInflater);
            case 6:
                return new TripPlanningFlightDetailViewHolder(createView(C9869R.layout.launch_destination_card_view, parent));
            case 7:
                View viewCreateView3 = createView(C9869R.layout.coupons_storefront_card_view, parent);
                Intrinsics.m123813h(viewCreateView3, "null cannot be cast to non-null type com.expedia.android.design.component.UDSMessagingCard");
                return new CouponCardViewHolder((UDSMessagingCard) viewCreateView3);
            case 8:
                View viewCreateView4 = createView(C9867R.layout.pull_refresh_message, parent);
                Intrinsics.m123813h(viewCreateView4, "null cannot be cast to non-null type com.eg.android.ui.components.TextView");
                return new PullRefreshMessageViewHolder((TextView) viewCreateView4, this.animatorSource);
            case 9:
                View viewCreateView5 = createView(C9869R.layout.trip_planning_hotel_x_sell_view, parent);
                Intrinsics.m123813h(viewCreateView5, "null cannot be cast to non-null type com.expedia.android.design.component.UDSMessagingCard");
                return new TripPlanningHotelXSellViewHolder((UDSMessagingCard) viewCreateView5);
            case 10:
                View viewCreateView6 = createView(C9869R.layout.trip_planning_direct_word_view, parent);
                Intrinsics.m123813h(viewCreateView6, "null cannot be cast to non-null type com.expedia.android.design.component.UDSButton");
                return new TripPlanningDirectWordViewHolder((UDSButton) viewCreateView6);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void onDestroy() {
        this.compositeDisposable.dispose();
    }
}
