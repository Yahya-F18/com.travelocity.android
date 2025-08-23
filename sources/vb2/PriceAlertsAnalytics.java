package vb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.n22;
import md0.p32;
import md0.r22;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPriceAlertsState.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R/\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lvb2/l1;", "", "", "Lmd0/p32;", "Lvb2/b;", "toolbarIcon", "Lmd0/r22;", "Lmd0/n22;", "Lvb2/a;", "alertMessageViaToolbar", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Map;", "b", "()Ljava/util/Map;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vb2.l1, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PriceAlertsAnalytics {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<p32, BellIconAnalytics> toolbarIcon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<r22, Map<n22, AlertMessageAnalytics>> alertMessageViaToolbar;

    /* JADX WARN: Multi-variable type inference failed */
    public PriceAlertsAnalytics(@NotNull Map<p32, BellIconAnalytics> toolbarIcon, @NotNull Map<r22, ? extends Map<n22, AlertMessageAnalytics>> alertMessageViaToolbar) {
        Intrinsics.checkNotNullParameter(toolbarIcon, "toolbarIcon");
        Intrinsics.checkNotNullParameter(alertMessageViaToolbar, "alertMessageViaToolbar");
        this.toolbarIcon = toolbarIcon;
        this.alertMessageViaToolbar = alertMessageViaToolbar;
    }

    @NotNull
    /* renamed from: a */
    public final Map<r22, Map<n22, AlertMessageAnalytics>> m243400a() {
        return this.alertMessageViaToolbar;
    }

    @NotNull
    /* renamed from: b */
    public final Map<p32, BellIconAnalytics> m243401b() {
        return this.toolbarIcon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceAlertsAnalytics)) {
            return false;
        }
        PriceAlertsAnalytics priceAlertsAnalytics = (PriceAlertsAnalytics) other;
        return Intrinsics.m123810e(this.toolbarIcon, priceAlertsAnalytics.toolbarIcon) && Intrinsics.m123810e(this.alertMessageViaToolbar, priceAlertsAnalytics.alertMessageViaToolbar);
    }

    public int hashCode() {
        return (this.toolbarIcon.hashCode() * 31) + this.alertMessageViaToolbar.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceAlertsAnalytics(toolbarIcon=" + this.toolbarIcon + ", alertMessageViaToolbar=" + this.alertMessageViaToolbar + ")";
    }
}
