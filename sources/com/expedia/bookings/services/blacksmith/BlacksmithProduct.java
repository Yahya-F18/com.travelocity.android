package com.expedia.bookings.services.blacksmith;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BlacksmithResponse.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/services/blacksmith/BlacksmithProduct;", "", "productLine", "", "productToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getProductLine", "()Ljava/lang/String;", "getProductToken", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BlacksmithProduct {
    private final String productLine;
    private final String productToken;

    public BlacksmithProduct(String str, String str2) {
        this.productLine = str;
        this.productToken = str2;
    }

    public static /* synthetic */ BlacksmithProduct copy$default(BlacksmithProduct blacksmithProduct, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = blacksmithProduct.productLine;
        }
        if ((i14 & 2) != 0) {
            str2 = blacksmithProduct.productToken;
        }
        return blacksmithProduct.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getProductLine() {
        return this.productLine;
    }

    /* renamed from: component2, reason: from getter */
    public final String getProductToken() {
        return this.productToken;
    }

    @NotNull
    public final BlacksmithProduct copy(String productLine, String productToken) {
        return new BlacksmithProduct(productLine, productToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlacksmithProduct)) {
            return false;
        }
        BlacksmithProduct blacksmithProduct = (BlacksmithProduct) other;
        return Intrinsics.m123810e(this.productLine, blacksmithProduct.productLine) && Intrinsics.m123810e(this.productToken, blacksmithProduct.productToken);
    }

    public final String getProductLine() {
        return this.productLine;
    }

    public final String getProductToken() {
        return this.productToken;
    }

    public int hashCode() {
        String str = this.productLine;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productToken;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BlacksmithProduct(productLine=" + this.productLine + ", productToken=" + this.productToken + ")";
    }
}
