package com.expedia.creditcard.wallet.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DigitalWalletRequest.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\t\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/creditcard/wallet/data/model/DigitalWalletRequest;", "", "accountCountry", "", "passthruFromIdiSdk", "returnUriType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccountCountry", "()Ljava/lang/String;", "getPassthruFromIdiSdk", "setPassthruFromIdiSdk", "(Ljava/lang/String;)V", "getReturnUriType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DigitalWalletRequest {
    public static final int $stable = 8;

    @NotNull
    private final String accountCountry;

    @NotNull
    private String passthruFromIdiSdk;

    @NotNull
    private final String returnUriType;

    public DigitalWalletRequest(@NotNull String accountCountry, @NotNull String passthruFromIdiSdk, @NotNull String returnUriType) {
        Intrinsics.checkNotNullParameter(accountCountry, "accountCountry");
        Intrinsics.checkNotNullParameter(passthruFromIdiSdk, "passthruFromIdiSdk");
        Intrinsics.checkNotNullParameter(returnUriType, "returnUriType");
        this.accountCountry = accountCountry;
        this.passthruFromIdiSdk = passthruFromIdiSdk;
        this.returnUriType = returnUriType;
    }

    public static /* synthetic */ DigitalWalletRequest copy$default(DigitalWalletRequest digitalWalletRequest, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = digitalWalletRequest.accountCountry;
        }
        if ((i14 & 2) != 0) {
            str2 = digitalWalletRequest.passthruFromIdiSdk;
        }
        if ((i14 & 4) != 0) {
            str3 = digitalWalletRequest.returnUriType;
        }
        return digitalWalletRequest.copy(str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAccountCountry() {
        return this.accountCountry;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPassthruFromIdiSdk() {
        return this.passthruFromIdiSdk;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getReturnUriType() {
        return this.returnUriType;
    }

    @NotNull
    public final DigitalWalletRequest copy(@NotNull String accountCountry, @NotNull String passthruFromIdiSdk, @NotNull String returnUriType) {
        Intrinsics.checkNotNullParameter(accountCountry, "accountCountry");
        Intrinsics.checkNotNullParameter(passthruFromIdiSdk, "passthruFromIdiSdk");
        Intrinsics.checkNotNullParameter(returnUriType, "returnUriType");
        return new DigitalWalletRequest(accountCountry, passthruFromIdiSdk, returnUriType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalWalletRequest)) {
            return false;
        }
        DigitalWalletRequest digitalWalletRequest = (DigitalWalletRequest) other;
        return Intrinsics.m123810e(this.accountCountry, digitalWalletRequest.accountCountry) && Intrinsics.m123810e(this.passthruFromIdiSdk, digitalWalletRequest.passthruFromIdiSdk) && Intrinsics.m123810e(this.returnUriType, digitalWalletRequest.returnUriType);
    }

    @NotNull
    public final String getAccountCountry() {
        return this.accountCountry;
    }

    @NotNull
    public final String getPassthruFromIdiSdk() {
        return this.passthruFromIdiSdk;
    }

    @NotNull
    public final String getReturnUriType() {
        return this.returnUriType;
    }

    public int hashCode() {
        return (((this.accountCountry.hashCode() * 31) + this.passthruFromIdiSdk.hashCode()) * 31) + this.returnUriType.hashCode();
    }

    public final void setPassthruFromIdiSdk(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.passthruFromIdiSdk = str;
    }

    @NotNull
    public String toString() {
        return "DigitalWalletRequest(accountCountry=" + this.accountCountry + ", passthruFromIdiSdk=" + this.passthruFromIdiSdk + ", returnUriType=" + this.returnUriType + ")";
    }

    public /* synthetic */ DigitalWalletRequest(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? "ANDROID" : str3);
    }
}
