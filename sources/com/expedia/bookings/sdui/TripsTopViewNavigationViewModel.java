package com.expedia.bookings.sdui;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.sdui.navigation.TripsNavButton;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x43.InterfaceViewOnClickListenerC81563b;
import x43.InterfaceViewOnClickListenerC81572k;

/* compiled from: TripsTopViewNavigationViewModel.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\nHÂ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u001a\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJR\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0016J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0016R$\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010.R\u001c\u00100\u001a\u0004\u0018\u00010/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsTopViewNavigationViewModel;", "Lx43/k;", "", "primaryText", "secondaryText", "", "Lx43/b;", "rightActionItem", "Lcom/expedia/bookings/sdui/navigation/TripsNavButton;", "navButton", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "analyticsLogger", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/sdui/navigation/TripsNavButton;Lcom/expedia/bookings/analytics/AnalyticsLogger;)V", "component5", "()Lcom/expedia/bookings/analytics/AnalyticsLogger;", "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "", "onClick", "(Landroid/view/View;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()Lcom/expedia/bookings/sdui/navigation/TripsNavButton;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/sdui/navigation/TripsNavButton;Lcom/expedia/bookings/analytics/AnalyticsLogger;)Lcom/expedia/bookings/sdui/TripsTopViewNavigationViewModel;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimaryText", "getSecondaryText", "Ljava/util/List;", "getRightActionItem", "Lcom/expedia/bookings/sdui/navigation/TripsNavButton;", "getNavButton", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "navIcon", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getNavIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final /* data */ class TripsTopViewNavigationViewModel implements InterfaceViewOnClickListenerC81572k {
    public static final int $stable = 8;

    @NotNull
    private final AnalyticsLogger analyticsLogger;
    private final TripsNavButton navButton;
    private final DrawableResource.ResIdHolder navIcon;
    private final String primaryText;
    private final List<InterfaceViewOnClickListenerC81563b> rightActionItem;
    private final String secondaryText;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsTopViewNavigationViewModel(String str, String str2, List<? extends InterfaceViewOnClickListenerC81563b> list, TripsNavButton tripsNavButton, @NotNull AnalyticsLogger analyticsLogger) {
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        this.primaryText = str;
        this.secondaryText = str2;
        this.rightActionItem = list;
        this.navButton = tripsNavButton;
        this.analyticsLogger = analyticsLogger;
        this.navIcon = tripsNavButton != null ? tripsNavButton.getIcon() : null;
    }

    /* renamed from: component5, reason: from getter */
    private final AnalyticsLogger getAnalyticsLogger() {
        return this.analyticsLogger;
    }

    public static /* synthetic */ TripsTopViewNavigationViewModel copy$default(TripsTopViewNavigationViewModel tripsTopViewNavigationViewModel, String str, String str2, List list, TripsNavButton tripsNavButton, AnalyticsLogger analyticsLogger, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsTopViewNavigationViewModel.primaryText;
        }
        if ((i14 & 2) != 0) {
            str2 = tripsTopViewNavigationViewModel.secondaryText;
        }
        if ((i14 & 4) != 0) {
            list = tripsTopViewNavigationViewModel.rightActionItem;
        }
        if ((i14 & 8) != 0) {
            tripsNavButton = tripsTopViewNavigationViewModel.navButton;
        }
        if ((i14 & 16) != 0) {
            analyticsLogger = tripsTopViewNavigationViewModel.analyticsLogger;
        }
        AnalyticsLogger analyticsLogger2 = analyticsLogger;
        List list2 = list;
        return tripsTopViewNavigationViewModel.copy(str, str2, list2, tripsNavButton, analyticsLogger2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPrimaryText() {
        return this.primaryText;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSecondaryText() {
        return this.secondaryText;
    }

    public final List<InterfaceViewOnClickListenerC81563b> component3() {
        return this.rightActionItem;
    }

    /* renamed from: component4, reason: from getter */
    public final TripsNavButton getNavButton() {
        return this.navButton;
    }

    @NotNull
    public final TripsTopViewNavigationViewModel copy(String primaryText, String secondaryText, List<? extends InterfaceViewOnClickListenerC81563b> rightActionItem, TripsNavButton navButton, @NotNull AnalyticsLogger analyticsLogger) {
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        return new TripsTopViewNavigationViewModel(primaryText, secondaryText, rightActionItem, navButton, analyticsLogger);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsTopViewNavigationViewModel)) {
            return false;
        }
        TripsTopViewNavigationViewModel tripsTopViewNavigationViewModel = (TripsTopViewNavigationViewModel) other;
        return Intrinsics.m123810e(this.primaryText, tripsTopViewNavigationViewModel.primaryText) && Intrinsics.m123810e(this.secondaryText, tripsTopViewNavigationViewModel.secondaryText) && Intrinsics.m123810e(this.rightActionItem, tripsTopViewNavigationViewModel.rightActionItem) && Intrinsics.m123810e(this.navButton, tripsTopViewNavigationViewModel.navButton) && Intrinsics.m123810e(this.analyticsLogger, tripsTopViewNavigationViewModel.analyticsLogger);
    }

    public final TripsNavButton getNavButton() {
        return this.navButton;
    }

    @Override // x43.InterfaceViewOnClickListenerC81572k
    public DrawableResource.ResIdHolder getNavIcon() {
        return this.navIcon;
    }

    @Override // x43.InterfaceViewOnClickListenerC81572k
    public String getPrimaryText() {
        return this.primaryText;
    }

    @Override // x43.InterfaceViewOnClickListenerC81572k
    public List<InterfaceViewOnClickListenerC81563b> getRightActionItem() {
        return this.rightActionItem;
    }

    @Override // x43.InterfaceViewOnClickListenerC81572k
    public String getSecondaryText() {
        return this.secondaryText;
    }

    public int hashCode() {
        String str = this.primaryText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secondaryText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<InterfaceViewOnClickListenerC81563b> list = this.rightActionItem;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        TripsNavButton tripsNavButton = this.navButton;
        return ((iHashCode3 + (tripsNavButton != null ? tripsNavButton.hashCode() : 0)) * 31) + this.analyticsLogger.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        SDUIAnalytics analytics;
        Intrinsics.checkNotNullParameter(v14, "v");
        TripsNavButton tripsNavButton = this.navButton;
        if (tripsNavButton != null && (analytics = tripsNavButton.getAnalytics()) != null) {
            AnalyticsLogger.DefaultImpls.logEvent$default(this.analyticsLogger, analytics, null, 2, null);
        }
        FragmentActivity parentActivity = ViewExtensionsKt.getParentActivity(v14);
        Intrinsics.m123812g(parentActivity);
        parentActivity.onBackPressed();
    }

    @NotNull
    public String toString() {
        return "TripsTopViewNavigationViewModel(primaryText=" + this.primaryText + ", secondaryText=" + this.secondaryText + ", rightActionItem=" + this.rightActionItem + ", navButton=" + this.navButton + ", analyticsLogger=" + this.analyticsLogger + ")";
    }
}
