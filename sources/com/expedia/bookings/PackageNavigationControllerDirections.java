package com.expedia.bookings;

import android.os.Bundle;
import com.expedia.packages.data.PackagesConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import kotlin.InterfaceC33754w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageNavigationControllerDirections.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/PackageNavigationControllerDirections;", "", "<init>", "()V", "ActionPackagesCarResultsToPackagesWebCheckoutFragment", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PackageNavigationControllerDirections {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: PackageNavigationControllerDirections.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007R\u001a\u0010\u0015\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/PackageNavigationControllerDirections$ActionPackagesCarResultsToPackagesWebCheckoutFragment;", "Li7/w;", "", PackagesConstants.PACKAGES_CHECKOUT_URL, "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/expedia/bookings/PackageNavigationControllerDirections$ActionPackagesCarResultsToPackagesWebCheckoutFragment;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCheckoutUrl", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionPackagesCarResultsToPackagesWebCheckoutFragment implements InterfaceC33754w {
        private final int actionId;

        @NotNull
        private final String checkoutUrl;

        public ActionPackagesCarResultsToPackagesWebCheckoutFragment(@NotNull String checkoutUrl) {
            Intrinsics.checkNotNullParameter(checkoutUrl, "checkoutUrl");
            this.checkoutUrl = checkoutUrl;
            this.actionId = C9869R.id.action_packagesCarResults_to_packagesWebCheckoutFragment;
        }

        public static /* synthetic */ ActionPackagesCarResultsToPackagesWebCheckoutFragment copy$default(ActionPackagesCarResultsToPackagesWebCheckoutFragment actionPackagesCarResultsToPackagesWebCheckoutFragment, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = actionPackagesCarResultsToPackagesWebCheckoutFragment.checkoutUrl;
            }
            return actionPackagesCarResultsToPackagesWebCheckoutFragment.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getCheckoutUrl() {
            return this.checkoutUrl;
        }

        @NotNull
        public final ActionPackagesCarResultsToPackagesWebCheckoutFragment copy(@NotNull String checkoutUrl) {
            Intrinsics.checkNotNullParameter(checkoutUrl, "checkoutUrl");
            return new ActionPackagesCarResultsToPackagesWebCheckoutFragment(checkoutUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionPackagesCarResultsToPackagesWebCheckoutFragment) && Intrinsics.m123810e(this.checkoutUrl, ((ActionPackagesCarResultsToPackagesWebCheckoutFragment) other).checkoutUrl);
        }

        @Override // kotlin.InterfaceC33754w
        public int getActionId() {
            return this.actionId;
        }

        @Override // kotlin.InterfaceC33754w
        @NotNull
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            bundle.putString(PackagesConstants.PACKAGES_CHECKOUT_URL, this.checkoutUrl);
            return bundle;
        }

        @NotNull
        public final String getCheckoutUrl() {
            return this.checkoutUrl;
        }

        public int hashCode() {
            return this.checkoutUrl.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionPackagesCarResultsToPackagesWebCheckoutFragment(checkoutUrl=" + this.checkoutUrl + ")";
        }
    }

    /* compiled from: PackageNavigationControllerDirections.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/PackageNavigationControllerDirections$Companion;", "", "<init>", "()V", "", PackagesConstants.PACKAGES_CHECKOUT_URL, "Li7/w;", "actionPackagesCarResultsToPackagesWebCheckoutFragment", "(Ljava/lang/String;)Li7/w;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC33754w actionPackagesCarResultsToPackagesWebCheckoutFragment(@NotNull String checkoutUrl) {
            Intrinsics.checkNotNullParameter(checkoutUrl, "checkoutUrl");
            return new ActionPackagesCarResultsToPackagesWebCheckoutFragment(checkoutUrl);
        }

        private Companion() {
        }
    }

    private PackageNavigationControllerDirections() {
    }
}
