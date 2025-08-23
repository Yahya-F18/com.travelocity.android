package com.expedia.bookings.services.onekey;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.OneKeyCashLoginCardDataInput;
import md0.ak2;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyLoyaltyBannerRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JF\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0017¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyBannerQueryParams;", "", "Lmd0/zl2;", "pageLocation", "Lmd0/xx1;", "lineOfBusinessDomain", "", "useLoyaltyCurrency", "Lmd0/ak2;", "packageType", "Lmd0/uh2;", "oneKeyCashLoginCardData", "<init>", "(Lmd0/zl2;Lmd0/xx1;ZLmd0/ak2;Lmd0/uh2;)V", "component1", "()Lmd0/zl2;", "component2", "()Lmd0/xx1;", "component3", "()Z", "component4", "()Lmd0/ak2;", "component5", "()Lmd0/uh2;", "copy", "(Lmd0/zl2;Lmd0/xx1;ZLmd0/ak2;Lmd0/uh2;)Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyBannerQueryParams;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lmd0/zl2;", "getPageLocation", "Lmd0/xx1;", "getLineOfBusinessDomain", "Z", "getUseLoyaltyCurrency", "Lmd0/ak2;", "getPackageType", "Lmd0/uh2;", "getOneKeyCashLoginCardData", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class OneKeyLoyaltyBannerQueryParams {

    @NotNull
    private final xx1 lineOfBusinessDomain;
    private final OneKeyCashLoginCardDataInput oneKeyCashLoginCardData;
    private final ak2 packageType;

    @NotNull
    private final zl2 pageLocation;
    private final boolean useLoyaltyCurrency;

    public OneKeyLoyaltyBannerQueryParams(@NotNull zl2 pageLocation, @NotNull xx1 lineOfBusinessDomain, boolean z14, ak2 ak2Var, OneKeyCashLoginCardDataInput oneKeyCashLoginCardDataInput) {
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(lineOfBusinessDomain, "lineOfBusinessDomain");
        this.pageLocation = pageLocation;
        this.lineOfBusinessDomain = lineOfBusinessDomain;
        this.useLoyaltyCurrency = z14;
        this.packageType = ak2Var;
        this.oneKeyCashLoginCardData = oneKeyCashLoginCardDataInput;
    }

    public static /* synthetic */ OneKeyLoyaltyBannerQueryParams copy$default(OneKeyLoyaltyBannerQueryParams oneKeyLoyaltyBannerQueryParams, zl2 zl2Var, xx1 xx1Var, boolean z14, ak2 ak2Var, OneKeyCashLoginCardDataInput oneKeyCashLoginCardDataInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            zl2Var = oneKeyLoyaltyBannerQueryParams.pageLocation;
        }
        if ((i14 & 2) != 0) {
            xx1Var = oneKeyLoyaltyBannerQueryParams.lineOfBusinessDomain;
        }
        if ((i14 & 4) != 0) {
            z14 = oneKeyLoyaltyBannerQueryParams.useLoyaltyCurrency;
        }
        if ((i14 & 8) != 0) {
            ak2Var = oneKeyLoyaltyBannerQueryParams.packageType;
        }
        if ((i14 & 16) != 0) {
            oneKeyCashLoginCardDataInput = oneKeyLoyaltyBannerQueryParams.oneKeyCashLoginCardData;
        }
        OneKeyCashLoginCardDataInput oneKeyCashLoginCardDataInput2 = oneKeyCashLoginCardDataInput;
        boolean z15 = z14;
        return oneKeyLoyaltyBannerQueryParams.copy(zl2Var, xx1Var, z15, ak2Var, oneKeyCashLoginCardDataInput2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final zl2 getPageLocation() {
        return this.pageLocation;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final xx1 getLineOfBusinessDomain() {
        return this.lineOfBusinessDomain;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getUseLoyaltyCurrency() {
        return this.useLoyaltyCurrency;
    }

    /* renamed from: component4, reason: from getter */
    public final ak2 getPackageType() {
        return this.packageType;
    }

    /* renamed from: component5, reason: from getter */
    public final OneKeyCashLoginCardDataInput getOneKeyCashLoginCardData() {
        return this.oneKeyCashLoginCardData;
    }

    @NotNull
    public final OneKeyLoyaltyBannerQueryParams copy(@NotNull zl2 pageLocation, @NotNull xx1 lineOfBusinessDomain, boolean useLoyaltyCurrency, ak2 packageType, OneKeyCashLoginCardDataInput oneKeyCashLoginCardData) {
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(lineOfBusinessDomain, "lineOfBusinessDomain");
        return new OneKeyLoyaltyBannerQueryParams(pageLocation, lineOfBusinessDomain, useLoyaltyCurrency, packageType, oneKeyCashLoginCardData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneKeyLoyaltyBannerQueryParams)) {
            return false;
        }
        OneKeyLoyaltyBannerQueryParams oneKeyLoyaltyBannerQueryParams = (OneKeyLoyaltyBannerQueryParams) other;
        return this.pageLocation == oneKeyLoyaltyBannerQueryParams.pageLocation && this.lineOfBusinessDomain == oneKeyLoyaltyBannerQueryParams.lineOfBusinessDomain && this.useLoyaltyCurrency == oneKeyLoyaltyBannerQueryParams.useLoyaltyCurrency && this.packageType == oneKeyLoyaltyBannerQueryParams.packageType && Intrinsics.m123810e(this.oneKeyCashLoginCardData, oneKeyLoyaltyBannerQueryParams.oneKeyCashLoginCardData);
    }

    @NotNull
    public final xx1 getLineOfBusinessDomain() {
        return this.lineOfBusinessDomain;
    }

    public final OneKeyCashLoginCardDataInput getOneKeyCashLoginCardData() {
        return this.oneKeyCashLoginCardData;
    }

    public final ak2 getPackageType() {
        return this.packageType;
    }

    @NotNull
    public final zl2 getPageLocation() {
        return this.pageLocation;
    }

    public final boolean getUseLoyaltyCurrency() {
        return this.useLoyaltyCurrency;
    }

    public int hashCode() {
        int iHashCode = ((((this.pageLocation.hashCode() * 31) + this.lineOfBusinessDomain.hashCode()) * 31) + Boolean.hashCode(this.useLoyaltyCurrency)) * 31;
        ak2 ak2Var = this.packageType;
        int iHashCode2 = (iHashCode + (ak2Var == null ? 0 : ak2Var.hashCode())) * 31;
        OneKeyCashLoginCardDataInput oneKeyCashLoginCardDataInput = this.oneKeyCashLoginCardData;
        return iHashCode2 + (oneKeyCashLoginCardDataInput != null ? oneKeyCashLoginCardDataInput.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OneKeyLoyaltyBannerQueryParams(pageLocation=" + this.pageLocation + ", lineOfBusinessDomain=" + this.lineOfBusinessDomain + ", useLoyaltyCurrency=" + this.useLoyaltyCurrency + ", packageType=" + this.packageType + ", oneKeyCashLoginCardData=" + this.oneKeyCashLoginCardData + ")";
    }

    public /* synthetic */ OneKeyLoyaltyBannerQueryParams(zl2 zl2Var, xx1 xx1Var, boolean z14, ak2 ak2Var, OneKeyCashLoginCardDataInput oneKeyCashLoginCardDataInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(zl2Var, xx1Var, z14, (i14 & 8) != 0 ? null : ak2Var, (i14 & 16) != 0 ? null : oneKeyCashLoginCardDataInput);
    }
}
