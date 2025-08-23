package com.expedia.bookings.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelChainInfo.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/HotelChainInfo;", "", "name", "", "url", "isConfirmationNumberRequired", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getName", "()Ljava/lang/String;", "getUrl", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HotelChainInfo {
    private final boolean isConfirmationNumberRequired;

    @NotNull
    private final String name;

    @NotNull
    private final String url;

    public HotelChainInfo(@NotNull String name, @NotNull String url, boolean z14) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        this.name = name;
        this.url = url;
        this.isConfirmationNumberRequired = z14;
    }

    public static /* synthetic */ HotelChainInfo copy$default(HotelChainInfo hotelChainInfo, String str, String str2, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = hotelChainInfo.name;
        }
        if ((i14 & 2) != 0) {
            str2 = hotelChainInfo.url;
        }
        if ((i14 & 4) != 0) {
            z14 = hotelChainInfo.isConfirmationNumberRequired;
        }
        return hotelChainInfo.copy(str, str2, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsConfirmationNumberRequired() {
        return this.isConfirmationNumberRequired;
    }

    @NotNull
    public final HotelChainInfo copy(@NotNull String name, @NotNull String url, boolean isConfirmationNumberRequired) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        return new HotelChainInfo(name, url, isConfirmationNumberRequired);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelChainInfo)) {
            return false;
        }
        HotelChainInfo hotelChainInfo = (HotelChainInfo) other;
        return Intrinsics.m123810e(this.name, hotelChainInfo.name) && Intrinsics.m123810e(this.url, hotelChainInfo.url) && this.isConfirmationNumberRequired == hotelChainInfo.isConfirmationNumberRequired;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.url.hashCode()) * 31) + Boolean.hashCode(this.isConfirmationNumberRequired);
    }

    public final boolean isConfirmationNumberRequired() {
        return this.isConfirmationNumberRequired;
    }

    @NotNull
    public String toString() {
        return "HotelChainInfo(name=" + this.name + ", url=" + this.url + ", isConfirmationNumberRequired=" + this.isConfirmationNumberRequired + ")";
    }
}
