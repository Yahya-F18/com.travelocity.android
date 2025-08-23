package com.expedia.bookings.sdui;

import android.content.Context;
import android.view.View;
import c33.InterfaceC7480d;
import fu2.Action;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripItemEventRecommendationViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ(\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JJ\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022 \b\u0002\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0005HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\u000eR2\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\u0011¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripItemEventRecommendationViewModel;", "Lc33/d;", "", "tripItemId", "tripViewId", "Lkotlin/Function3;", "Landroid/content/Context;", "Lfu2/a;", "Landroid/view/View;", "", "openUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lkotlin/jvm/functions/Function3;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;)Lcom/expedia/bookings/sdui/TripItemEventRecommendationViewModel;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripItemId", "getTripViewId", "Lkotlin/jvm/functions/Function3;", "getOpenUrl", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripItemEventRecommendationViewModel implements InterfaceC7480d {
    public static final int $stable = 0;

    @NotNull
    private final Function3<Context, Action, View, Unit> openUrl;
    private final String tripItemId;
    private final String tripViewId;

    /* JADX WARN: Multi-variable type inference failed */
    public TripItemEventRecommendationViewModel(String str, String str2, @NotNull Function3<? super Context, ? super Action, ? super View, Unit> openUrl) {
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        this.tripItemId = str;
        this.tripViewId = str2;
        this.openUrl = openUrl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripItemEventRecommendationViewModel copy$default(TripItemEventRecommendationViewModel tripItemEventRecommendationViewModel, String str, String str2, Function3 function3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripItemEventRecommendationViewModel.tripItemId;
        }
        if ((i14 & 2) != 0) {
            str2 = tripItemEventRecommendationViewModel.tripViewId;
        }
        if ((i14 & 4) != 0) {
            function3 = tripItemEventRecommendationViewModel.openUrl;
        }
        return tripItemEventRecommendationViewModel.copy(str, str2, function3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    @NotNull
    public final Function3<Context, Action, View, Unit> component3() {
        return this.openUrl;
    }

    @NotNull
    public final TripItemEventRecommendationViewModel copy(String tripItemId, String tripViewId, @NotNull Function3<? super Context, ? super Action, ? super View, Unit> openUrl) {
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        return new TripItemEventRecommendationViewModel(tripItemId, tripViewId, openUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripItemEventRecommendationViewModel)) {
            return false;
        }
        TripItemEventRecommendationViewModel tripItemEventRecommendationViewModel = (TripItemEventRecommendationViewModel) other;
        return Intrinsics.m123810e(this.tripItemId, tripItemEventRecommendationViewModel.tripItemId) && Intrinsics.m123810e(this.tripViewId, tripItemEventRecommendationViewModel.tripViewId) && Intrinsics.m123810e(this.openUrl, tripItemEventRecommendationViewModel.openUrl);
    }

    @Override // c33.InterfaceC7480d
    @NotNull
    public Function3<Context, Action, View, Unit> getOpenUrl() {
        return this.openUrl;
    }

    @Override // c33.InterfaceC7480d
    public String getTripItemId() {
        return this.tripItemId;
    }

    @Override // c33.InterfaceC7480d
    public String getTripViewId() {
        return this.tripViewId;
    }

    public int hashCode() {
        String str = this.tripItemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tripViewId;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.openUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripItemEventRecommendationViewModel(tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ", openUrl=" + this.openUrl + ")";
    }
}
