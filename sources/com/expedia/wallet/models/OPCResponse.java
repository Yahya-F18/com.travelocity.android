package com.expedia.wallet.models;

import com.expedia.bookings.data.SuggestionResultType;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OPCResponse.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006'"}, m122960d2 = {"Lcom/expedia/wallet/models/OPCResponse;", "", "cardNetwork", "", "tokenProvider", TabElement.JSON_PROPERTY_DISPLAY_NAME, "lastDigits", "opc", "userAddress", "Lcom/expedia/wallet/models/BillingAddress;", "cardholderName", "phoneNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/wallet/models/BillingAddress;Ljava/lang/String;Ljava/lang/String;)V", "getCardNetwork", "()Ljava/lang/String;", "getTokenProvider", "getDisplayName", "getLastDigits", "getOpc", "getUserAddress", "()Lcom/expedia/wallet/models/BillingAddress;", "getCardholderName", "getPhoneNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "wallet_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class OPCResponse {
    private final String cardNetwork;
    private final String cardholderName;
    private final String displayName;
    private final String lastDigits;
    private final String opc;
    private final String phoneNumber;
    private final String tokenProvider;
    private final BillingAddress userAddress;

    public OPCResponse() {
        this(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
    }

    public static /* synthetic */ OPCResponse copy$default(OPCResponse oPCResponse, String str, String str2, String str3, String str4, String str5, BillingAddress billingAddress, String str6, String str7, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = oPCResponse.cardNetwork;
        }
        if ((i14 & 2) != 0) {
            str2 = oPCResponse.tokenProvider;
        }
        if ((i14 & 4) != 0) {
            str3 = oPCResponse.displayName;
        }
        if ((i14 & 8) != 0) {
            str4 = oPCResponse.lastDigits;
        }
        if ((i14 & 16) != 0) {
            str5 = oPCResponse.opc;
        }
        if ((i14 & 32) != 0) {
            billingAddress = oPCResponse.userAddress;
        }
        if ((i14 & 64) != 0) {
            str6 = oPCResponse.cardholderName;
        }
        if ((i14 & 128) != 0) {
            str7 = oPCResponse.phoneNumber;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        BillingAddress billingAddress2 = billingAddress;
        return oPCResponse.copy(str, str2, str3, str4, str10, billingAddress2, str8, str9);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCardNetwork() {
        return this.cardNetwork;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTokenProvider() {
        return this.tokenProvider;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getLastDigits() {
        return this.lastDigits;
    }

    /* renamed from: component5, reason: from getter */
    public final String getOpc() {
        return this.opc;
    }

    /* renamed from: component6, reason: from getter */
    public final BillingAddress getUserAddress() {
        return this.userAddress;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCardholderName() {
        return this.cardholderName;
    }

    /* renamed from: component8, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    @NotNull
    public final OPCResponse copy(String cardNetwork, String tokenProvider, String displayName, String lastDigits, String opc, BillingAddress userAddress, String cardholderName, String phoneNumber) {
        return new OPCResponse(cardNetwork, tokenProvider, displayName, lastDigits, opc, userAddress, cardholderName, phoneNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OPCResponse)) {
            return false;
        }
        OPCResponse oPCResponse = (OPCResponse) other;
        return Intrinsics.m123810e(this.cardNetwork, oPCResponse.cardNetwork) && Intrinsics.m123810e(this.tokenProvider, oPCResponse.tokenProvider) && Intrinsics.m123810e(this.displayName, oPCResponse.displayName) && Intrinsics.m123810e(this.lastDigits, oPCResponse.lastDigits) && Intrinsics.m123810e(this.opc, oPCResponse.opc) && Intrinsics.m123810e(this.userAddress, oPCResponse.userAddress) && Intrinsics.m123810e(this.cardholderName, oPCResponse.cardholderName) && Intrinsics.m123810e(this.phoneNumber, oPCResponse.phoneNumber);
    }

    public final String getCardNetwork() {
        return this.cardNetwork;
    }

    public final String getCardholderName() {
        return this.cardholderName;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getLastDigits() {
        return this.lastDigits;
    }

    public final String getOpc() {
        return this.opc;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getTokenProvider() {
        return this.tokenProvider;
    }

    public final BillingAddress getUserAddress() {
        return this.userAddress;
    }

    public int hashCode() {
        String str = this.cardNetwork;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tokenProvider;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.displayName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lastDigits;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.opc;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        BillingAddress billingAddress = this.userAddress;
        int iHashCode6 = (iHashCode5 + (billingAddress == null ? 0 : billingAddress.hashCode())) * 31;
        String str6 = this.cardholderName;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.phoneNumber;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OPCResponse(cardNetwork=" + this.cardNetwork + ", tokenProvider=" + this.tokenProvider + ", displayName=" + this.displayName + ", lastDigits=" + this.lastDigits + ", opc=" + this.opc + ", userAddress=" + this.userAddress + ", cardholderName=" + this.cardholderName + ", phoneNumber=" + this.phoneNumber + ")";
    }

    public OPCResponse(String str, String str2, String str3, String str4, String str5, BillingAddress billingAddress, String str6, String str7) {
        this.cardNetwork = str;
        this.tokenProvider = str2;
        this.displayName = str3;
        this.lastDigits = str4;
        this.opc = str5;
        this.userAddress = billingAddress;
        this.cardholderName = str6;
        this.phoneNumber = str7;
    }

    public /* synthetic */ OPCResponse(String str, String str2, String str3, String str4, String str5, BillingAddress billingAddress, String str6, String str7, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? null : billingAddress, (i14 & 64) != 0 ? null : str6, (i14 & 128) != 0 ? null : str7);
    }
}
