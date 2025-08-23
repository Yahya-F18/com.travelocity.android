package com.expedia.wallet.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NonMerchantWalletData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/wallet/models/NonMerchantWalletData;", "", "googleAppWalletData", "Lcom/expedia/wallet/models/NonMerchantWallet;", "<init>", "(Lcom/expedia/wallet/models/NonMerchantWallet;)V", "getGoogleAppWalletData", "()Lcom/expedia/wallet/models/NonMerchantWallet;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "wallet_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class NonMerchantWalletData {

    @NotNull
    private final NonMerchantWallet googleAppWalletData;

    public NonMerchantWalletData(@NotNull NonMerchantWallet googleAppWalletData) {
        Intrinsics.checkNotNullParameter(googleAppWalletData, "googleAppWalletData");
        this.googleAppWalletData = googleAppWalletData;
    }

    public static /* synthetic */ NonMerchantWalletData copy$default(NonMerchantWalletData nonMerchantWalletData, NonMerchantWallet nonMerchantWallet, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            nonMerchantWallet = nonMerchantWalletData.googleAppWalletData;
        }
        return nonMerchantWalletData.copy(nonMerchantWallet);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final NonMerchantWallet getGoogleAppWalletData() {
        return this.googleAppWalletData;
    }

    @NotNull
    public final NonMerchantWalletData copy(@NotNull NonMerchantWallet googleAppWalletData) {
        Intrinsics.checkNotNullParameter(googleAppWalletData, "googleAppWalletData");
        return new NonMerchantWalletData(googleAppWalletData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NonMerchantWalletData) && Intrinsics.m123810e(this.googleAppWalletData, ((NonMerchantWalletData) other).googleAppWalletData);
    }

    @NotNull
    public final NonMerchantWallet getGoogleAppWalletData() {
        return this.googleAppWalletData;
    }

    public int hashCode() {
        return this.googleAppWalletData.hashCode();
    }

    @NotNull
    public String toString() {
        return "NonMerchantWalletData(googleAppWalletData=" + this.googleAppWalletData + ")";
    }
}
