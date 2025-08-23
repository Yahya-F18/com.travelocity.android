package com.expedia.wallet.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NonMerchantWallet.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/wallet/models/NonMerchantWallet;", "", "walletId", "", "stableHardwareId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getWalletId", "()Ljava/lang/String;", "getStableHardwareId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "wallet_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class NonMerchantWallet {

    @NotNull
    private final String stableHardwareId;

    @NotNull
    private final String walletId;

    public NonMerchantWallet(@NotNull String walletId, @NotNull String stableHardwareId) {
        Intrinsics.checkNotNullParameter(walletId, "walletId");
        Intrinsics.checkNotNullParameter(stableHardwareId, "stableHardwareId");
        this.walletId = walletId;
        this.stableHardwareId = stableHardwareId;
    }

    public static /* synthetic */ NonMerchantWallet copy$default(NonMerchantWallet nonMerchantWallet, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = nonMerchantWallet.walletId;
        }
        if ((i14 & 2) != 0) {
            str2 = nonMerchantWallet.stableHardwareId;
        }
        return nonMerchantWallet.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getWalletId() {
        return this.walletId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getStableHardwareId() {
        return this.stableHardwareId;
    }

    @NotNull
    public final NonMerchantWallet copy(@NotNull String walletId, @NotNull String stableHardwareId) {
        Intrinsics.checkNotNullParameter(walletId, "walletId");
        Intrinsics.checkNotNullParameter(stableHardwareId, "stableHardwareId");
        return new NonMerchantWallet(walletId, stableHardwareId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NonMerchantWallet)) {
            return false;
        }
        NonMerchantWallet nonMerchantWallet = (NonMerchantWallet) other;
        return Intrinsics.m123810e(this.walletId, nonMerchantWallet.walletId) && Intrinsics.m123810e(this.stableHardwareId, nonMerchantWallet.stableHardwareId);
    }

    @NotNull
    public final String getStableHardwareId() {
        return this.stableHardwareId;
    }

    @NotNull
    public final String getWalletId() {
        return this.walletId;
    }

    public int hashCode() {
        return (this.walletId.hashCode() * 31) + this.stableHardwareId.hashCode();
    }

    @NotNull
    public String toString() {
        return "NonMerchantWallet(walletId=" + this.walletId + ", stableHardwareId=" + this.stableHardwareId + ")";
    }
}
