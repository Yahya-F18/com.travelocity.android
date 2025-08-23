package t50;

import com.appsflyer.AdRevenueScheme;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.gj0;
import md0.hj0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIDivider.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lt50/p2;", "Lma/m0;", "Lmd0/hj0;", "style", "Lmd0/gj0;", AdRevenueScheme.PLACEMENT, "<init>", "(Lmd0/hj0;Lmd0/gj0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/hj0;", "b", "()Lmd0/hj0;", "e", "Lmd0/gj0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/gj0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t50.p2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIDivider implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final hj0 style;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final gj0 placement;

    public TripsUIDivider(@NotNull hj0 style, @NotNull gj0 placement) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(placement, "placement");
        this.style = style;
        this.placement = placement;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final gj0 getPlacement() {
        return this.placement;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final hj0 getStyle() {
        return this.style;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIDivider)) {
            return false;
        }
        TripsUIDivider tripsUIDivider = (TripsUIDivider) other;
        return this.style == tripsUIDivider.style && this.placement == tripsUIDivider.placement;
    }

    public int hashCode() {
        return (this.style.hashCode() * 31) + this.placement.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIDivider(style=" + this.style + ", placement=" + this.placement + ")";
    }
}
