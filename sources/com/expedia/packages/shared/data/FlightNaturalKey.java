package com.expedia.packages.shared.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: selectedProducts.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/packages/shared/data/FlightNaturalKey;", "", "ancillaryId", "", "offerToken", "productToken", "", "travelers", "Lcom/expedia/packages/shared/data/Traveler;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getAncillaryId", "()Ljava/lang/String;", "setAncillaryId", "(Ljava/lang/String;)V", "getOfferToken", "getProductToken", "()Ljava/util/List;", "getTravelers", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class FlightNaturalKey {
    public static final int $stable = 8;
    private String ancillaryId;

    @NotNull
    private final String offerToken;

    @NotNull
    private final List<String> productToken;

    @NotNull
    private final List<Traveler> travelers;

    public FlightNaturalKey(String str, @NotNull String offerToken, @NotNull List<String> productToken, @NotNull List<Traveler> travelers) {
        Intrinsics.checkNotNullParameter(offerToken, "offerToken");
        Intrinsics.checkNotNullParameter(productToken, "productToken");
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        this.ancillaryId = str;
        this.offerToken = offerToken;
        this.productToken = productToken;
        this.travelers = travelers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlightNaturalKey copy$default(FlightNaturalKey flightNaturalKey, String str, String str2, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flightNaturalKey.ancillaryId;
        }
        if ((i14 & 2) != 0) {
            str2 = flightNaturalKey.offerToken;
        }
        if ((i14 & 4) != 0) {
            list = flightNaturalKey.productToken;
        }
        if ((i14 & 8) != 0) {
            list2 = flightNaturalKey.travelers;
        }
        return flightNaturalKey.copy(str, str2, list, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAncillaryId() {
        return this.ancillaryId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getOfferToken() {
        return this.offerToken;
    }

    @NotNull
    public final List<String> component3() {
        return this.productToken;
    }

    @NotNull
    public final List<Traveler> component4() {
        return this.travelers;
    }

    @NotNull
    public final FlightNaturalKey copy(String ancillaryId, @NotNull String offerToken, @NotNull List<String> productToken, @NotNull List<Traveler> travelers) {
        Intrinsics.checkNotNullParameter(offerToken, "offerToken");
        Intrinsics.checkNotNullParameter(productToken, "productToken");
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        return new FlightNaturalKey(ancillaryId, offerToken, productToken, travelers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightNaturalKey)) {
            return false;
        }
        FlightNaturalKey flightNaturalKey = (FlightNaturalKey) other;
        return Intrinsics.m123810e(this.ancillaryId, flightNaturalKey.ancillaryId) && Intrinsics.m123810e(this.offerToken, flightNaturalKey.offerToken) && Intrinsics.m123810e(this.productToken, flightNaturalKey.productToken) && Intrinsics.m123810e(this.travelers, flightNaturalKey.travelers);
    }

    public final String getAncillaryId() {
        return this.ancillaryId;
    }

    @NotNull
    public final String getOfferToken() {
        return this.offerToken;
    }

    @NotNull
    public final List<String> getProductToken() {
        return this.productToken;
    }

    @NotNull
    public final List<Traveler> getTravelers() {
        return this.travelers;
    }

    public int hashCode() {
        String str = this.ancillaryId;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.offerToken.hashCode()) * 31) + this.productToken.hashCode()) * 31) + this.travelers.hashCode();
    }

    public final void setAncillaryId(String str) {
        this.ancillaryId = str;
    }

    @NotNull
    public String toString() {
        return "FlightNaturalKey(ancillaryId=" + this.ancillaryId + ", offerToken=" + this.offerToken + ", productToken=" + this.productToken + ", travelers=" + this.travelers + ")";
    }
}
