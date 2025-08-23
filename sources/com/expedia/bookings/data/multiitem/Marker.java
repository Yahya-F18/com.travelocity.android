package com.expedia.bookings.data.multiitem;

import com.expedia.bookings.data.packages.PackageOfferModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Marker.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/Marker;", "", "sticker", "Lcom/expedia/bookings/data/packages/PackageOfferModel$DealVariation;", "magnitude", "", "<init>", "(Lcom/expedia/bookings/data/packages/PackageOfferModel$DealVariation;Ljava/lang/String;)V", "getSticker", "()Lcom/expedia/bookings/data/packages/PackageOfferModel$DealVariation;", "getMagnitude", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Marker {

    @NotNull
    private final String magnitude;

    @NotNull
    private final PackageOfferModel.DealVariation sticker;

    public Marker(@NotNull PackageOfferModel.DealVariation sticker, @NotNull String magnitude) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(magnitude, "magnitude");
        this.sticker = sticker;
        this.magnitude = magnitude;
    }

    public static /* synthetic */ Marker copy$default(Marker marker, PackageOfferModel.DealVariation dealVariation, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dealVariation = marker.sticker;
        }
        if ((i14 & 2) != 0) {
            str = marker.magnitude;
        }
        return marker.copy(dealVariation, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final PackageOfferModel.DealVariation getSticker() {
        return this.sticker;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getMagnitude() {
        return this.magnitude;
    }

    @NotNull
    public final Marker copy(@NotNull PackageOfferModel.DealVariation sticker, @NotNull String magnitude) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(magnitude, "magnitude");
        return new Marker(sticker, magnitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Marker)) {
            return false;
        }
        Marker marker = (Marker) other;
        return this.sticker == marker.sticker && Intrinsics.m123810e(this.magnitude, marker.magnitude);
    }

    @NotNull
    public final String getMagnitude() {
        return this.magnitude;
    }

    @NotNull
    public final PackageOfferModel.DealVariation getSticker() {
        return this.sticker;
    }

    public int hashCode() {
        return (this.sticker.hashCode() * 31) + this.magnitude.hashCode();
    }

    @NotNull
    public String toString() {
        return "Marker(sticker=" + this.sticker + ", magnitude=" + this.magnitude + ")";
    }
}
