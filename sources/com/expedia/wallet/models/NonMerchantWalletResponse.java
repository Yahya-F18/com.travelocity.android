package com.expedia.wallet.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NonMerchantWalletResponse.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/wallet/models/NonMerchantWalletResponse;", "", "correlationId", "", "passthruToIdiSdk", "statusCode", "statusDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCorrelationId", "()Ljava/lang/String;", "getPassthruToIdiSdk", "getStatusCode", "getStatusDescription", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "wallet_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class NonMerchantWalletResponse {
    private final String correlationId;
    private final String passthruToIdiSdk;
    private final String statusCode;
    private final String statusDescription;

    public NonMerchantWalletResponse() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ NonMerchantWalletResponse copy$default(NonMerchantWalletResponse nonMerchantWalletResponse, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = nonMerchantWalletResponse.correlationId;
        }
        if ((i14 & 2) != 0) {
            str2 = nonMerchantWalletResponse.passthruToIdiSdk;
        }
        if ((i14 & 4) != 0) {
            str3 = nonMerchantWalletResponse.statusCode;
        }
        if ((i14 & 8) != 0) {
            str4 = nonMerchantWalletResponse.statusDescription;
        }
        return nonMerchantWalletResponse.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCorrelationId() {
        return this.correlationId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPassthruToIdiSdk() {
        return this.passthruToIdiSdk;
    }

    /* renamed from: component3, reason: from getter */
    public final String getStatusCode() {
        return this.statusCode;
    }

    /* renamed from: component4, reason: from getter */
    public final String getStatusDescription() {
        return this.statusDescription;
    }

    @NotNull
    public final NonMerchantWalletResponse copy(String correlationId, String passthruToIdiSdk, String statusCode, String statusDescription) {
        return new NonMerchantWalletResponse(correlationId, passthruToIdiSdk, statusCode, statusDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NonMerchantWalletResponse)) {
            return false;
        }
        NonMerchantWalletResponse nonMerchantWalletResponse = (NonMerchantWalletResponse) other;
        return Intrinsics.m123810e(this.correlationId, nonMerchantWalletResponse.correlationId) && Intrinsics.m123810e(this.passthruToIdiSdk, nonMerchantWalletResponse.passthruToIdiSdk) && Intrinsics.m123810e(this.statusCode, nonMerchantWalletResponse.statusCode) && Intrinsics.m123810e(this.statusDescription, nonMerchantWalletResponse.statusDescription);
    }

    public final String getCorrelationId() {
        return this.correlationId;
    }

    public final String getPassthruToIdiSdk() {
        return this.passthruToIdiSdk;
    }

    public final String getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusDescription() {
        return this.statusDescription;
    }

    public int hashCode() {
        String str = this.correlationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.passthruToIdiSdk;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.statusCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.statusDescription;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NonMerchantWalletResponse(correlationId=" + this.correlationId + ", passthruToIdiSdk=" + this.passthruToIdiSdk + ", statusCode=" + this.statusCode + ", statusDescription=" + this.statusDescription + ")";
    }

    public NonMerchantWalletResponse(String str, String str2, String str3, String str4) {
        this.correlationId = str;
        this.passthruToIdiSdk = str2;
        this.statusCode = str3;
        this.statusDescription = str4;
    }

    public /* synthetic */ NonMerchantWalletResponse(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4);
    }
}
