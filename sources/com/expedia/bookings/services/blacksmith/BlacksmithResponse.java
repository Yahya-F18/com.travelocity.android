package com.expedia.bookings.services.blacksmith;

import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BlacksmithResponse.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/services/blacksmith/BlacksmithResponse;", "", CarConstants.KEY_FUNNEL_LOCATION, "", "destination", "product", "Lcom/expedia/bookings/services/blacksmith/BlacksmithProduct;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/services/blacksmith/BlacksmithProduct;)V", "getFunnelLocation", "()Ljava/lang/String;", "getDestination", "getProduct", "()Lcom/expedia/bookings/services/blacksmith/BlacksmithProduct;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BlacksmithResponse {
    private final String destination;
    private final String funnelLocation;
    private final BlacksmithProduct product;

    public BlacksmithResponse(String str, String str2, BlacksmithProduct blacksmithProduct) {
        this.funnelLocation = str;
        this.destination = str2;
        this.product = blacksmithProduct;
    }

    public static /* synthetic */ BlacksmithResponse copy$default(BlacksmithResponse blacksmithResponse, String str, String str2, BlacksmithProduct blacksmithProduct, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = blacksmithResponse.funnelLocation;
        }
        if ((i14 & 2) != 0) {
            str2 = blacksmithResponse.destination;
        }
        if ((i14 & 4) != 0) {
            blacksmithProduct = blacksmithResponse.product;
        }
        return blacksmithResponse.copy(str, str2, blacksmithProduct);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFunnelLocation() {
        return this.funnelLocation;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    /* renamed from: component3, reason: from getter */
    public final BlacksmithProduct getProduct() {
        return this.product;
    }

    @NotNull
    public final BlacksmithResponse copy(String funnelLocation, String destination, BlacksmithProduct product) {
        return new BlacksmithResponse(funnelLocation, destination, product);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlacksmithResponse)) {
            return false;
        }
        BlacksmithResponse blacksmithResponse = (BlacksmithResponse) other;
        return Intrinsics.m123810e(this.funnelLocation, blacksmithResponse.funnelLocation) && Intrinsics.m123810e(this.destination, blacksmithResponse.destination) && Intrinsics.m123810e(this.product, blacksmithResponse.product);
    }

    public final String getDestination() {
        return this.destination;
    }

    public final String getFunnelLocation() {
        return this.funnelLocation;
    }

    public final BlacksmithProduct getProduct() {
        return this.product;
    }

    public int hashCode() {
        String str = this.funnelLocation;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.destination;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        BlacksmithProduct blacksmithProduct = this.product;
        return iHashCode2 + (blacksmithProduct != null ? blacksmithProduct.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BlacksmithResponse(funnelLocation=" + this.funnelLocation + ", destination=" + this.destination + ", product=" + this.product + ")";
    }
}
