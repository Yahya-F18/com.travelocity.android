package com.expedia.bookings.androidcommon.action;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MesoAnalyticsAction.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/MesoAnalyticsAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "navigationAction", "Lcom/expedia/bookings/androidcommon/action/MerchAction;", "mesoAdUrls", "", "", "<init>", "(Lcom/expedia/bookings/androidcommon/action/MerchAction;Ljava/util/List;)V", "getNavigationAction", "()Lcom/expedia/bookings/androidcommon/action/MerchAction;", "getMesoAdUrls", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MesoAnalyticsAction implements NavigateFromStorefrontAction {
    public static final int $stable = 8;

    @NotNull
    private final List<String> mesoAdUrls;
    private final MerchAction navigationAction;

    public MesoAnalyticsAction(MerchAction merchAction, @NotNull List<String> mesoAdUrls) {
        Intrinsics.checkNotNullParameter(mesoAdUrls, "mesoAdUrls");
        this.navigationAction = merchAction;
        this.mesoAdUrls = mesoAdUrls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MesoAnalyticsAction copy$default(MesoAnalyticsAction mesoAnalyticsAction, MerchAction merchAction, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            merchAction = mesoAnalyticsAction.navigationAction;
        }
        if ((i14 & 2) != 0) {
            list = mesoAnalyticsAction.mesoAdUrls;
        }
        return mesoAnalyticsAction.copy(merchAction, list);
    }

    /* renamed from: component1, reason: from getter */
    public final MerchAction getNavigationAction() {
        return this.navigationAction;
    }

    @NotNull
    public final List<String> component2() {
        return this.mesoAdUrls;
    }

    @NotNull
    public final MesoAnalyticsAction copy(MerchAction navigationAction, @NotNull List<String> mesoAdUrls) {
        Intrinsics.checkNotNullParameter(mesoAdUrls, "mesoAdUrls");
        return new MesoAnalyticsAction(navigationAction, mesoAdUrls);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MesoAnalyticsAction)) {
            return false;
        }
        MesoAnalyticsAction mesoAnalyticsAction = (MesoAnalyticsAction) other;
        return Intrinsics.m123810e(this.navigationAction, mesoAnalyticsAction.navigationAction) && Intrinsics.m123810e(this.mesoAdUrls, mesoAnalyticsAction.mesoAdUrls);
    }

    @NotNull
    public final List<String> getMesoAdUrls() {
        return this.mesoAdUrls;
    }

    public final MerchAction getNavigationAction() {
        return this.navigationAction;
    }

    public int hashCode() {
        MerchAction merchAction = this.navigationAction;
        return ((merchAction == null ? 0 : merchAction.hashCode()) * 31) + this.mesoAdUrls.hashCode();
    }

    @NotNull
    public String toString() {
        return "MesoAnalyticsAction(navigationAction=" + this.navigationAction + ", mesoAdUrls=" + this.mesoAdUrls + ")";
    }

    public /* synthetic */ MesoAnalyticsAction(MerchAction merchAction, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : merchAction, list);
    }
}
