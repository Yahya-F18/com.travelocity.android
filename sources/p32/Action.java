package p32;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.uq4;
import org.jetbrains.annotations.NotNull;

/* compiled from: JourneyDetailsBadge.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lp32/a;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lp32/g;", "analytics", "Lp32/b0;", "resource", "Lmd0/uq4;", "target", "", "useRelativePath", "<init>", "(Ljava/lang/String;Lp32/g;Lp32/b0;Lmd0/uq4;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp32/g;", "getAnalytics", "()Lp32/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lp32/b0;", "()Lp32/b0;", "d", "Lmd0/uq4;", "getTarget", "()Lmd0/uq4;", "e", "Z", "getUseRelativePath", "()Z", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class Action {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Resource resource;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final uq4 target;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean useRelativePath;

    public Action(String str, @NotNull Analytics analytics, @NotNull Resource resource, @NotNull uq4 target, boolean z14) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(target, "target");
        this.accessibility = str;
        this.analytics = analytics;
        this.resource = resource;
        this.target = target;
        this.useRelativePath = z14;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Resource getResource() {
        return this.resource;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Action)) {
            return false;
        }
        Action action = (Action) other;
        return Intrinsics.m123810e(this.accessibility, action.accessibility) && Intrinsics.m123810e(this.analytics, action.analytics) && Intrinsics.m123810e(this.resource, action.resource) && this.target == action.target && this.useRelativePath == action.useRelativePath;
    }

    public int hashCode() {
        String str = this.accessibility;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + this.analytics.hashCode()) * 31) + this.resource.hashCode()) * 31) + this.target.hashCode()) * 31) + Boolean.hashCode(this.useRelativePath);
    }

    @NotNull
    public String toString() {
        return "Action(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", resource=" + this.resource + ", target=" + this.target + ", useRelativePath=" + this.useRelativePath + ")";
    }
}
