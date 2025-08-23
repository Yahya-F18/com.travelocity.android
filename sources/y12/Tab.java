package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p485oo.UisPrimeClientAnalytics;

/* compiled from: TabsConfig.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0013\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ly12/s0;", "", "", "title", "target", "", "disabled", "Loo/n4;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLoo/n4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "Loo/n4;", "()Loo/n4;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.s0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class Tab {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String target;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean disabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final UisPrimeClientAnalytics analytics;

    public Tab(@NotNull String title, @NotNull String target, boolean z14, UisPrimeClientAnalytics uisPrimeClientAnalytics) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(target, "target");
        this.title = title;
        this.target = target;
        this.disabled = z14;
        this.analytics = uisPrimeClientAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final UisPrimeClientAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Tab)) {
            return false;
        }
        Tab tab = (Tab) other;
        return Intrinsics.m123810e(this.title, tab.title) && Intrinsics.m123810e(this.target, tab.target) && this.disabled == tab.disabled && Intrinsics.m123810e(this.analytics, tab.analytics);
    }

    public int hashCode() {
        int iHashCode = ((((this.title.hashCode() * 31) + this.target.hashCode()) * 31) + Boolean.hashCode(this.disabled)) * 31;
        UisPrimeClientAnalytics uisPrimeClientAnalytics = this.analytics;
        return iHashCode + (uisPrimeClientAnalytics == null ? 0 : uisPrimeClientAnalytics.hashCode());
    }

    @NotNull
    public String toString() {
        return "Tab(title=" + this.title + ", target=" + this.target + ", disabled=" + this.disabled + ", analytics=" + this.analytics + ")";
    }
}
