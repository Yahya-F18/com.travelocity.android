package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.action.StorefrontAction;
import com.expedia.bookings.androidcommon.action.WarmStartNameAction;
import com.expedia.bookings.androidcommon.action.WarmStartSignInAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p699wb.LoyaltyAccountSummaryQuery;

/* compiled from: WarmStartNameItem.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010JF\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b%\u0010\u0010¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "action", "signInAction", "", "title", "Lwb/k0$e;", "loyaltyAccountSummary", "signInTitle", "<init>", "(Lcom/expedia/bookings/androidcommon/action/StorefrontAction;Lcom/expedia/bookings/androidcommon/action/StorefrontAction;Ljava/lang/String;Lwb/k0$e;Ljava/lang/String;)V", "component1", "()Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "component2", "component3", "()Ljava/lang/String;", "component4", "()Lwb/k0$e;", "component5", "copy", "(Lcom/expedia/bookings/androidcommon/action/StorefrontAction;Lcom/expedia/bookings/androidcommon/action/StorefrontAction;Ljava/lang/String;Lwb/k0$e;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "getAction", "getSignInAction", "Ljava/lang/String;", "getTitle", "Lwb/k0$e;", "getLoyaltyAccountSummary", "getSignInTitle", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class WarmStartNameItem {
    public static final int $stable = LoyaltyAccountSummaryQuery.LoyaltyAccountSummary.f325063g;

    @NotNull
    private final StorefrontAction action;
    private final LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary;

    @NotNull
    private final StorefrontAction signInAction;
    private final String signInTitle;

    @NotNull
    private final String title;

    public WarmStartNameItem(@NotNull StorefrontAction action, @NotNull StorefrontAction signInAction, @NotNull String title, LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary, String str) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(signInAction, "signInAction");
        Intrinsics.checkNotNullParameter(title, "title");
        this.action = action;
        this.signInAction = signInAction;
        this.title = title;
        this.loyaltyAccountSummary = loyaltyAccountSummary;
        this.signInTitle = str;
    }

    public static /* synthetic */ WarmStartNameItem copy$default(WarmStartNameItem warmStartNameItem, StorefrontAction storefrontAction, StorefrontAction storefrontAction2, String str, LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            storefrontAction = warmStartNameItem.action;
        }
        if ((i14 & 2) != 0) {
            storefrontAction2 = warmStartNameItem.signInAction;
        }
        if ((i14 & 4) != 0) {
            str = warmStartNameItem.title;
        }
        if ((i14 & 8) != 0) {
            loyaltyAccountSummary = warmStartNameItem.loyaltyAccountSummary;
        }
        if ((i14 & 16) != 0) {
            str2 = warmStartNameItem.signInTitle;
        }
        String str3 = str2;
        String str4 = str;
        return warmStartNameItem.copy(storefrontAction, storefrontAction2, str4, loyaltyAccountSummary, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final StorefrontAction getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final StorefrontAction getSignInAction() {
        return this.signInAction;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component4, reason: from getter */
    public final LoyaltyAccountSummaryQuery.LoyaltyAccountSummary getLoyaltyAccountSummary() {
        return this.loyaltyAccountSummary;
    }

    /* renamed from: component5, reason: from getter */
    public final String getSignInTitle() {
        return this.signInTitle;
    }

    @NotNull
    public final WarmStartNameItem copy(@NotNull StorefrontAction action, @NotNull StorefrontAction signInAction, @NotNull String title, LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary, String signInTitle) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(signInAction, "signInAction");
        Intrinsics.checkNotNullParameter(title, "title");
        return new WarmStartNameItem(action, signInAction, title, loyaltyAccountSummary, signInTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WarmStartNameItem)) {
            return false;
        }
        WarmStartNameItem warmStartNameItem = (WarmStartNameItem) other;
        return Intrinsics.m123810e(this.action, warmStartNameItem.action) && Intrinsics.m123810e(this.signInAction, warmStartNameItem.signInAction) && Intrinsics.m123810e(this.title, warmStartNameItem.title) && Intrinsics.m123810e(this.loyaltyAccountSummary, warmStartNameItem.loyaltyAccountSummary) && Intrinsics.m123810e(this.signInTitle, warmStartNameItem.signInTitle);
    }

    @NotNull
    public final StorefrontAction getAction() {
        return this.action;
    }

    public final LoyaltyAccountSummaryQuery.LoyaltyAccountSummary getLoyaltyAccountSummary() {
        return this.loyaltyAccountSummary;
    }

    @NotNull
    public final StorefrontAction getSignInAction() {
        return this.signInAction;
    }

    public final String getSignInTitle() {
        return this.signInTitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((this.action.hashCode() * 31) + this.signInAction.hashCode()) * 31) + this.title.hashCode()) * 31;
        LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary = this.loyaltyAccountSummary;
        int iHashCode2 = (iHashCode + (loyaltyAccountSummary == null ? 0 : loyaltyAccountSummary.hashCode())) * 31;
        String str = this.signInTitle;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WarmStartNameItem(action=" + this.action + ", signInAction=" + this.signInAction + ", title=" + this.title + ", loyaltyAccountSummary=" + this.loyaltyAccountSummary + ", signInTitle=" + this.signInTitle + ")";
    }

    public /* synthetic */ WarmStartNameItem(StorefrontAction storefrontAction, StorefrontAction storefrontAction2, String str, LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? WarmStartNameAction.INSTANCE : storefrontAction, (i14 & 2) != 0 ? WarmStartSignInAction.INSTANCE : storefrontAction2, str, loyaltyAccountSummary, (i14 & 16) != 0 ? null : str2);
    }
}
