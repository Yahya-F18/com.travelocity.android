package com.expedia.android.maps.clustering.animation;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MarkerAnimation.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/animation/MarkerAnimation;", "", "egMarker", "Lcom/expedia/android/maps/api/EGMarker;", UrlParamsAndKeys.originKey, "Lcom/expedia/android/maps/api/EGLatLng;", UrlParamsAndKeys.destinationKey, "remove", "", "<init>", "(Lcom/expedia/android/maps/api/EGMarker;Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/EGLatLng;Z)V", "getEgMarker", "()Lcom/expedia/android/maps/api/EGMarker;", "getFrom", "()Lcom/expedia/android/maps/api/EGLatLng;", "getTo", "getRemove", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MarkerAnimation {
    public static final int $stable = 0;

    @NotNull
    private final EGMarker egMarker;

    @NotNull
    private final EGLatLng from;
    private final boolean remove;

    @NotNull
    private final EGLatLng to;

    public MarkerAnimation(@NotNull EGMarker egMarker, @NotNull EGLatLng from, @NotNull EGLatLng to4, boolean z14) {
        Intrinsics.checkNotNullParameter(egMarker, "egMarker");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to4, "to");
        this.egMarker = egMarker;
        this.from = from;
        this.to = to4;
        this.remove = z14;
    }

    public static /* synthetic */ MarkerAnimation copy$default(MarkerAnimation markerAnimation, EGMarker eGMarker, EGLatLng eGLatLng, EGLatLng eGLatLng2, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            eGMarker = markerAnimation.egMarker;
        }
        if ((i14 & 2) != 0) {
            eGLatLng = markerAnimation.from;
        }
        if ((i14 & 4) != 0) {
            eGLatLng2 = markerAnimation.to;
        }
        if ((i14 & 8) != 0) {
            z14 = markerAnimation.remove;
        }
        return markerAnimation.copy(eGMarker, eGLatLng, eGLatLng2, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final EGMarker getEgMarker() {
        return this.egMarker;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final EGLatLng getFrom() {
        return this.from;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final EGLatLng getTo() {
        return this.to;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getRemove() {
        return this.remove;
    }

    @NotNull
    public final MarkerAnimation copy(@NotNull EGMarker egMarker, @NotNull EGLatLng from, @NotNull EGLatLng to4, boolean remove) {
        Intrinsics.checkNotNullParameter(egMarker, "egMarker");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to4, "to");
        return new MarkerAnimation(egMarker, from, to4, remove);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarkerAnimation)) {
            return false;
        }
        MarkerAnimation markerAnimation = (MarkerAnimation) other;
        return Intrinsics.m123810e(this.egMarker, markerAnimation.egMarker) && Intrinsics.m123810e(this.from, markerAnimation.from) && Intrinsics.m123810e(this.to, markerAnimation.to) && this.remove == markerAnimation.remove;
    }

    @NotNull
    public final EGMarker getEgMarker() {
        return this.egMarker;
    }

    @NotNull
    public final EGLatLng getFrom() {
        return this.from;
    }

    public final boolean getRemove() {
        return this.remove;
    }

    @NotNull
    public final EGLatLng getTo() {
        return this.to;
    }

    public int hashCode() {
        return (((((this.egMarker.hashCode() * 31) + this.from.hashCode()) * 31) + this.to.hashCode()) * 31) + Boolean.hashCode(this.remove);
    }

    @NotNull
    public String toString() {
        return "MarkerAnimation(egMarker=" + this.egMarker + ", from=" + this.from + ", to=" + this.to + ", remove=" + this.remove + ")";
    }

    public /* synthetic */ MarkerAnimation(EGMarker eGMarker, EGLatLng eGLatLng, EGLatLng eGLatLng2, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(eGMarker, eGLatLng, eGLatLng2, (i14 & 8) != 0 ? false : z14);
    }
}
