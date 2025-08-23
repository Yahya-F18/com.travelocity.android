package com.expedia.bookings.sdui;

import android.content.Context;
import android.view.View;
import aw3.InterfaceC5625s0;
import d00.TripsReviewCollectionQuery;
import i43.InterfaceC33653e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: TripReviewCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001Bh\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012K\u0010\u0010\u001aG\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u001c\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JU\u0010\u0015\u001aG\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016Ju\u0010\u0017\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022M\b\u0002\u0010\u0010\u001aG\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0006HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R&\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0014R_\u0010\u0010\u001aG\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010%\u001a\u0004\b&\u0010\u0016¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripReviewCarouselViewModel;", "Li43/e;", "Law3/s0;", "Luz2/d;", "Ld00/e$f;", "reviewCarouselFlow", "Lkotlin/Function3;", "Landroid/content/Context;", "Lkotlin/ParameterName;", "name", "context", "", "url", "Landroid/view/View;", "view", "", "openUrl", "<init>", "(Law3/s0;Lkotlin/jvm/functions/Function3;)V", "component1", "()Law3/s0;", "component2", "()Lkotlin/jvm/functions/Function3;", "copy", "(Law3/s0;Lkotlin/jvm/functions/Function3;)Lcom/expedia/bookings/sdui/TripReviewCarouselViewModel;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Law3/s0;", "getReviewCarouselFlow", "Lkotlin/jvm/functions/Function3;", "getOpenUrl", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripReviewCarouselViewModel implements InterfaceC33653e {
    public static final int $stable = 8;

    @NotNull
    private final Function3<Context, String, View, Unit> openUrl;

    @NotNull
    private final InterfaceC5625s0<AbstractC76863d<TripsReviewCollectionQuery.ReviewsCarousel>> reviewCarouselFlow;

    /* JADX WARN: Multi-variable type inference failed */
    public TripReviewCarouselViewModel(@NotNull InterfaceC5625s0<? extends AbstractC76863d<TripsReviewCollectionQuery.ReviewsCarousel>> reviewCarouselFlow, @NotNull Function3<? super Context, ? super String, ? super View, Unit> openUrl) {
        Intrinsics.checkNotNullParameter(reviewCarouselFlow, "reviewCarouselFlow");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        this.reviewCarouselFlow = reviewCarouselFlow;
        this.openUrl = openUrl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripReviewCarouselViewModel copy$default(TripReviewCarouselViewModel tripReviewCarouselViewModel, InterfaceC5625s0 interfaceC5625s0, Function3 function3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC5625s0 = tripReviewCarouselViewModel.reviewCarouselFlow;
        }
        if ((i14 & 2) != 0) {
            function3 = tripReviewCarouselViewModel.openUrl;
        }
        return tripReviewCarouselViewModel.copy(interfaceC5625s0, function3);
    }

    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<TripsReviewCollectionQuery.ReviewsCarousel>> component1() {
        return this.reviewCarouselFlow;
    }

    @NotNull
    public final Function3<Context, String, View, Unit> component2() {
        return this.openUrl;
    }

    @NotNull
    public final TripReviewCarouselViewModel copy(@NotNull InterfaceC5625s0<? extends AbstractC76863d<TripsReviewCollectionQuery.ReviewsCarousel>> reviewCarouselFlow, @NotNull Function3<? super Context, ? super String, ? super View, Unit> openUrl) {
        Intrinsics.checkNotNullParameter(reviewCarouselFlow, "reviewCarouselFlow");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        return new TripReviewCarouselViewModel(reviewCarouselFlow, openUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripReviewCarouselViewModel)) {
            return false;
        }
        TripReviewCarouselViewModel tripReviewCarouselViewModel = (TripReviewCarouselViewModel) other;
        return Intrinsics.m123810e(this.reviewCarouselFlow, tripReviewCarouselViewModel.reviewCarouselFlow) && Intrinsics.m123810e(this.openUrl, tripReviewCarouselViewModel.openUrl);
    }

    @Override // i43.InterfaceC33653e
    @NotNull
    public Function3<Context, String, View, Unit> getOpenUrl() {
        return this.openUrl;
    }

    @Override // i43.InterfaceC33653e
    @NotNull
    public InterfaceC5625s0<AbstractC76863d<TripsReviewCollectionQuery.ReviewsCarousel>> getReviewCarouselFlow() {
        return this.reviewCarouselFlow;
    }

    public int hashCode() {
        return (this.reviewCarouselFlow.hashCode() * 31) + this.openUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripReviewCarouselViewModel(reviewCarouselFlow=" + this.reviewCarouselFlow + ", openUrl=" + this.openUrl + ")";
    }
}
