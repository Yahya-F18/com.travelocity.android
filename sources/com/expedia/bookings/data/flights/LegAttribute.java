package com.expedia.bookings.data.flights;

import com.expedia.bookings.data.flights.FlightLeg;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpsellData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/LegAttribute;", "", "isRestrictive", "", "isFreeChangeAvailable", "jsonBaggageFeesUrl", "Lcom/expedia/bookings/data/flights/FlightLeg$BaggageInfoFormData;", "segmentAttributes", "", "Lcom/expedia/bookings/data/flights/SegmentAttribute;", "<init>", "(ZZLcom/expedia/bookings/data/flights/FlightLeg$BaggageInfoFormData;Ljava/util/List;)V", "()Z", "getJsonBaggageFeesUrl", "()Lcom/expedia/bookings/data/flights/FlightLeg$BaggageInfoFormData;", "getSegmentAttributes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LegAttribute {
    private final boolean isFreeChangeAvailable;
    private final boolean isRestrictive;

    @NotNull
    private final FlightLeg.BaggageInfoFormData jsonBaggageFeesUrl;

    @NotNull
    private final List<SegmentAttribute> segmentAttributes;

    public LegAttribute(boolean z14, boolean z15, @NotNull FlightLeg.BaggageInfoFormData jsonBaggageFeesUrl, @NotNull List<SegmentAttribute> segmentAttributes) {
        Intrinsics.checkNotNullParameter(jsonBaggageFeesUrl, "jsonBaggageFeesUrl");
        Intrinsics.checkNotNullParameter(segmentAttributes, "segmentAttributes");
        this.isRestrictive = z14;
        this.isFreeChangeAvailable = z15;
        this.jsonBaggageFeesUrl = jsonBaggageFeesUrl;
        this.segmentAttributes = segmentAttributes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LegAttribute copy$default(LegAttribute legAttribute, boolean z14, boolean z15, FlightLeg.BaggageInfoFormData baggageInfoFormData, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = legAttribute.isRestrictive;
        }
        if ((i14 & 2) != 0) {
            z15 = legAttribute.isFreeChangeAvailable;
        }
        if ((i14 & 4) != 0) {
            baggageInfoFormData = legAttribute.jsonBaggageFeesUrl;
        }
        if ((i14 & 8) != 0) {
            list = legAttribute.segmentAttributes;
        }
        return legAttribute.copy(z14, z15, baggageInfoFormData, list);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsRestrictive() {
        return this.isRestrictive;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsFreeChangeAvailable() {
        return this.isFreeChangeAvailable;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final FlightLeg.BaggageInfoFormData getJsonBaggageFeesUrl() {
        return this.jsonBaggageFeesUrl;
    }

    @NotNull
    public final List<SegmentAttribute> component4() {
        return this.segmentAttributes;
    }

    @NotNull
    public final LegAttribute copy(boolean isRestrictive, boolean isFreeChangeAvailable, @NotNull FlightLeg.BaggageInfoFormData jsonBaggageFeesUrl, @NotNull List<SegmentAttribute> segmentAttributes) {
        Intrinsics.checkNotNullParameter(jsonBaggageFeesUrl, "jsonBaggageFeesUrl");
        Intrinsics.checkNotNullParameter(segmentAttributes, "segmentAttributes");
        return new LegAttribute(isRestrictive, isFreeChangeAvailable, jsonBaggageFeesUrl, segmentAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegAttribute)) {
            return false;
        }
        LegAttribute legAttribute = (LegAttribute) other;
        return this.isRestrictive == legAttribute.isRestrictive && this.isFreeChangeAvailable == legAttribute.isFreeChangeAvailable && Intrinsics.m123810e(this.jsonBaggageFeesUrl, legAttribute.jsonBaggageFeesUrl) && Intrinsics.m123810e(this.segmentAttributes, legAttribute.segmentAttributes);
    }

    @NotNull
    public final FlightLeg.BaggageInfoFormData getJsonBaggageFeesUrl() {
        return this.jsonBaggageFeesUrl;
    }

    @NotNull
    public final List<SegmentAttribute> getSegmentAttributes() {
        return this.segmentAttributes;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.isRestrictive) * 31) + Boolean.hashCode(this.isFreeChangeAvailable)) * 31) + this.jsonBaggageFeesUrl.hashCode()) * 31) + this.segmentAttributes.hashCode();
    }

    public final boolean isFreeChangeAvailable() {
        return this.isFreeChangeAvailable;
    }

    public final boolean isRestrictive() {
        return this.isRestrictive;
    }

    @NotNull
    public String toString() {
        return "LegAttribute(isRestrictive=" + this.isRestrictive + ", isFreeChangeAvailable=" + this.isFreeChangeAvailable + ", jsonBaggageFeesUrl=" + this.jsonBaggageFeesUrl + ", segmentAttributes=" + this.segmentAttributes + ")";
    }
}
