package com.expedia.wallet.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PassThruFromSDK.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/wallet/models/PassThruFromSDK;", "", "walletData", "", "userData", "Lcom/expedia/wallet/models/UserData;", "<init>", "(Ljava/lang/String;Lcom/expedia/wallet/models/UserData;)V", "getWalletData", "()Ljava/lang/String;", "getUserData", "()Lcom/expedia/wallet/models/UserData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "wallet_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PassThruFromSDK {

    @NotNull
    private final UserData userData;

    @NotNull
    private final String walletData;

    public PassThruFromSDK(@NotNull String walletData, @NotNull UserData userData) {
        Intrinsics.checkNotNullParameter(walletData, "walletData");
        Intrinsics.checkNotNullParameter(userData, "userData");
        this.walletData = walletData;
        this.userData = userData;
    }

    public static /* synthetic */ PassThruFromSDK copy$default(PassThruFromSDK passThruFromSDK, String str, UserData userData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = passThruFromSDK.walletData;
        }
        if ((i14 & 2) != 0) {
            userData = passThruFromSDK.userData;
        }
        return passThruFromSDK.copy(str, userData);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getWalletData() {
        return this.walletData;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final UserData getUserData() {
        return this.userData;
    }

    @NotNull
    public final PassThruFromSDK copy(@NotNull String walletData, @NotNull UserData userData) {
        Intrinsics.checkNotNullParameter(walletData, "walletData");
        Intrinsics.checkNotNullParameter(userData, "userData");
        return new PassThruFromSDK(walletData, userData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PassThruFromSDK)) {
            return false;
        }
        PassThruFromSDK passThruFromSDK = (PassThruFromSDK) other;
        return Intrinsics.m123810e(this.walletData, passThruFromSDK.walletData) && Intrinsics.m123810e(this.userData, passThruFromSDK.userData);
    }

    @NotNull
    public final UserData getUserData() {
        return this.userData;
    }

    @NotNull
    public final String getWalletData() {
        return this.walletData;
    }

    public int hashCode() {
        return (this.walletData.hashCode() * 31) + this.userData.hashCode();
    }

    @NotNull
    public String toString() {
        return "PassThruFromSDK(walletData=" + this.walletData + ", userData=" + this.userData + ")";
    }
}
