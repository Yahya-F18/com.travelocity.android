package com.expedia.bookings.sdui.lodgingupgrades;

import android.view.View;
import com.expedia.packages.data.PackagesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingUpgradesAction.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingRedirectionAction;", "Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesAction;", "view", "Landroid/view/View;", PackagesConstants.PACKAGES_CHECKOUT_URL, "", "<init>", "(Landroid/view/View;Ljava/lang/String;)V", "getView", "()Landroid/view/View;", "getCheckoutUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LodgingRedirectionAction implements LodgingUpgradesAction {
    public static final int $stable = 8;

    @NotNull
    private final String checkoutUrl;

    @NotNull
    private final View view;

    public LodgingRedirectionAction(@NotNull View view, @NotNull String checkoutUrl) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(checkoutUrl, "checkoutUrl");
        this.view = view;
        this.checkoutUrl = checkoutUrl;
    }

    public static /* synthetic */ LodgingRedirectionAction copy$default(LodgingRedirectionAction lodgingRedirectionAction, View view, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            view = lodgingRedirectionAction.view;
        }
        if ((i14 & 2) != 0) {
            str = lodgingRedirectionAction.checkoutUrl;
        }
        return lodgingRedirectionAction.copy(view, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final View getView() {
        return this.view;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getCheckoutUrl() {
        return this.checkoutUrl;
    }

    @NotNull
    public final LodgingRedirectionAction copy(@NotNull View view, @NotNull String checkoutUrl) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(checkoutUrl, "checkoutUrl");
        return new LodgingRedirectionAction(view, checkoutUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingRedirectionAction)) {
            return false;
        }
        LodgingRedirectionAction lodgingRedirectionAction = (LodgingRedirectionAction) other;
        return Intrinsics.m123810e(this.view, lodgingRedirectionAction.view) && Intrinsics.m123810e(this.checkoutUrl, lodgingRedirectionAction.checkoutUrl);
    }

    @NotNull
    public final String getCheckoutUrl() {
        return this.checkoutUrl;
    }

    @NotNull
    public final View getView() {
        return this.view;
    }

    public int hashCode() {
        return (this.view.hashCode() * 31) + this.checkoutUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "LodgingRedirectionAction(view=" + this.view + ", checkoutUrl=" + this.checkoutUrl + ")";
    }
}
