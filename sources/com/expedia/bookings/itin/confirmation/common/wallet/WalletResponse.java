package com.expedia.bookings.itin.confirmation.common.wallet;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WalletResponse.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletResponse;", "", "walletUrl", "", "isError", "", "<init>", "(Ljava/lang/String;Z)V", "getWalletUrl", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class WalletResponse {
    public static final int $stable = 0;
    private final boolean isError;
    private final String walletUrl;

    public WalletResponse(String str, boolean z14) {
        this.walletUrl = str;
        this.isError = z14;
    }

    public static /* synthetic */ WalletResponse copy$default(WalletResponse walletResponse, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = walletResponse.walletUrl;
        }
        if ((i14 & 2) != 0) {
            z14 = walletResponse.isError;
        }
        return walletResponse.copy(str, z14);
    }

    /* renamed from: component1, reason: from getter */
    public final String getWalletUrl() {
        return this.walletUrl;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsError() {
        return this.isError;
    }

    @NotNull
    public final WalletResponse copy(String walletUrl, boolean isError) {
        return new WalletResponse(walletUrl, isError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletResponse)) {
            return false;
        }
        WalletResponse walletResponse = (WalletResponse) other;
        return Intrinsics.m123810e(this.walletUrl, walletResponse.walletUrl) && this.isError == walletResponse.isError;
    }

    public final String getWalletUrl() {
        return this.walletUrl;
    }

    public int hashCode() {
        String str = this.walletUrl;
        return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isError);
    }

    public final boolean isError() {
        return this.isError;
    }

    @NotNull
    public String toString() {
        return "WalletResponse(walletUrl=" + this.walletUrl + ", isError=" + this.isError + ")";
    }

    public /* synthetic */ WalletResponse(String str, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? false : z14);
    }
}
