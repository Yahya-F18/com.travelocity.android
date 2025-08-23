package com.expedia.bookings.launch.reward;

import android.content.Context;
import android.view.View;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchRewardViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\t\u0010\u0010\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÂ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u000fHÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/launch/reward/LaunchRewardViewModel;", "Landroid/view/View$OnClickListener;", "navUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "tracking", "Lcom/expedia/bookings/launch/reward/LaunchRewardTracking;", "<init>", "(Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/launch/reward/LaunchRewardTracking;)V", "onClick", "", "view", "Landroid/view/View;", "getWebViewURL", "", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LaunchRewardViewModel implements View.OnClickListener {
    public static final int $stable = 8;

    @NotNull
    private final NavUtilsWrapper navUtilsWrapper;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final LaunchRewardTracking tracking;

    public LaunchRewardViewModel(@NotNull NavUtilsWrapper navUtilsWrapper, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull LaunchRewardTracking tracking) {
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.navUtilsWrapper = navUtilsWrapper;
        this.pointOfSaleSource = pointOfSaleSource;
        this.tracking = tracking;
    }

    /* renamed from: component1, reason: from getter */
    private final NavUtilsWrapper getNavUtilsWrapper() {
        return this.navUtilsWrapper;
    }

    /* renamed from: component2, reason: from getter */
    private final PointOfSaleSource getPointOfSaleSource() {
        return this.pointOfSaleSource;
    }

    /* renamed from: component3, reason: from getter */
    private final LaunchRewardTracking getTracking() {
        return this.tracking;
    }

    public static /* synthetic */ LaunchRewardViewModel copy$default(LaunchRewardViewModel launchRewardViewModel, NavUtilsWrapper navUtilsWrapper, PointOfSaleSource pointOfSaleSource, LaunchRewardTracking launchRewardTracking, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            navUtilsWrapper = launchRewardViewModel.navUtilsWrapper;
        }
        if ((i14 & 2) != 0) {
            pointOfSaleSource = launchRewardViewModel.pointOfSaleSource;
        }
        if ((i14 & 4) != 0) {
            launchRewardTracking = launchRewardViewModel.tracking;
        }
        return launchRewardViewModel.copy(navUtilsWrapper, pointOfSaleSource, launchRewardTracking);
    }

    private final String getWebViewURL() {
        String rewardsInfoURL = this.pointOfSaleSource.getPointOfSale().getRewardsInfoURL();
        Intrinsics.checkNotNullExpressionValue(rewardsInfoURL, "getRewardsInfoURL(...)");
        return rewardsInfoURL;
    }

    @NotNull
    public final LaunchRewardViewModel copy(@NotNull NavUtilsWrapper navUtilsWrapper, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull LaunchRewardTracking tracking) {
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        return new LaunchRewardViewModel(navUtilsWrapper, pointOfSaleSource, tracking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaunchRewardViewModel)) {
            return false;
        }
        LaunchRewardViewModel launchRewardViewModel = (LaunchRewardViewModel) other;
        return Intrinsics.m123810e(this.navUtilsWrapper, launchRewardViewModel.navUtilsWrapper) && Intrinsics.m123810e(this.pointOfSaleSource, launchRewardViewModel.pointOfSaleSource) && Intrinsics.m123810e(this.tracking, launchRewardViewModel.tracking);
    }

    public int hashCode() {
        return (((this.navUtilsWrapper.hashCode() * 31) + this.pointOfSaleSource.hashCode()) * 31) + this.tracking.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.tracking.trackClick();
        NavUtilsWrapper navUtilsWrapper = this.navUtilsWrapper;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        navUtilsWrapper.goToWebView(context, getWebViewURL());
    }

    @NotNull
    public String toString() {
        return "LaunchRewardViewModel(navUtilsWrapper=" + this.navUtilsWrapper + ", pointOfSaleSource=" + this.pointOfSaleSource + ", tracking=" + this.tracking + ")";
    }
}
