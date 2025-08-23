package com.expedia.bookings.data.sdui.search;

import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeaheadInfo.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jj\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\bHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/search/TypeaheadInfo;", "", "client", "", "isDestination", "", CarConstants.KEY_LINE_OF_BUSINESS, "maxNumberOfResults", "", "packageType", "personalize", "regionType", "typeaheadFeatures", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;)V", "getClient", "()Ljava/lang/String;", "()Z", "getLineOfBusiness", "getMaxNumberOfResults", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPackageType", "getPersonalize", "getRegionType", "getTypeaheadFeatures", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/search/TypeaheadInfo;", "equals", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TypeaheadInfo {
    private final String client;
    private final boolean isDestination;
    private final String lineOfBusiness;
    private final Integer maxNumberOfResults;
    private final String packageType;
    private final boolean personalize;
    private final Integer regionType;
    private final String typeaheadFeatures;

    public TypeaheadInfo(String str, boolean z14, String str2, Integer num, String str3, boolean z15, Integer num2, String str4) {
        this.client = str;
        this.isDestination = z14;
        this.lineOfBusiness = str2;
        this.maxNumberOfResults = num;
        this.packageType = str3;
        this.personalize = z15;
        this.regionType = num2;
        this.typeaheadFeatures = str4;
    }

    public static /* synthetic */ TypeaheadInfo copy$default(TypeaheadInfo typeaheadInfo, String str, boolean z14, String str2, Integer num, String str3, boolean z15, Integer num2, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = typeaheadInfo.client;
        }
        if ((i14 & 2) != 0) {
            z14 = typeaheadInfo.isDestination;
        }
        if ((i14 & 4) != 0) {
            str2 = typeaheadInfo.lineOfBusiness;
        }
        if ((i14 & 8) != 0) {
            num = typeaheadInfo.maxNumberOfResults;
        }
        if ((i14 & 16) != 0) {
            str3 = typeaheadInfo.packageType;
        }
        if ((i14 & 32) != 0) {
            z15 = typeaheadInfo.personalize;
        }
        if ((i14 & 64) != 0) {
            num2 = typeaheadInfo.regionType;
        }
        if ((i14 & 128) != 0) {
            str4 = typeaheadInfo.typeaheadFeatures;
        }
        Integer num3 = num2;
        String str5 = str4;
        String str6 = str3;
        boolean z16 = z15;
        return typeaheadInfo.copy(str, z14, str2, num, str6, z16, num3, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getClient() {
        return this.client;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsDestination() {
        return this.isDestination;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getMaxNumberOfResults() {
        return this.maxNumberOfResults;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPackageType() {
        return this.packageType;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getPersonalize() {
        return this.personalize;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getRegionType() {
        return this.regionType;
    }

    /* renamed from: component8, reason: from getter */
    public final String getTypeaheadFeatures() {
        return this.typeaheadFeatures;
    }

    @NotNull
    public final TypeaheadInfo copy(String client, boolean isDestination, String lineOfBusiness, Integer maxNumberOfResults, String packageType, boolean personalize, Integer regionType, String typeaheadFeatures) {
        return new TypeaheadInfo(client, isDestination, lineOfBusiness, maxNumberOfResults, packageType, personalize, regionType, typeaheadFeatures);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeaheadInfo)) {
            return false;
        }
        TypeaheadInfo typeaheadInfo = (TypeaheadInfo) other;
        return Intrinsics.m123810e(this.client, typeaheadInfo.client) && this.isDestination == typeaheadInfo.isDestination && Intrinsics.m123810e(this.lineOfBusiness, typeaheadInfo.lineOfBusiness) && Intrinsics.m123810e(this.maxNumberOfResults, typeaheadInfo.maxNumberOfResults) && Intrinsics.m123810e(this.packageType, typeaheadInfo.packageType) && this.personalize == typeaheadInfo.personalize && Intrinsics.m123810e(this.regionType, typeaheadInfo.regionType) && Intrinsics.m123810e(this.typeaheadFeatures, typeaheadInfo.typeaheadFeatures);
    }

    public final String getClient() {
        return this.client;
    }

    public final String getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    public final Integer getMaxNumberOfResults() {
        return this.maxNumberOfResults;
    }

    public final String getPackageType() {
        return this.packageType;
    }

    public final boolean getPersonalize() {
        return this.personalize;
    }

    public final Integer getRegionType() {
        return this.regionType;
    }

    public final String getTypeaheadFeatures() {
        return this.typeaheadFeatures;
    }

    public int hashCode() {
        String str = this.client;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isDestination)) * 31;
        String str2 = this.lineOfBusiness;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.maxNumberOfResults;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.packageType;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.personalize)) * 31;
        Integer num2 = this.regionType;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.typeaheadFeatures;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isDestination() {
        return this.isDestination;
    }

    @NotNull
    public String toString() {
        return "TypeaheadInfo(client=" + this.client + ", isDestination=" + this.isDestination + ", lineOfBusiness=" + this.lineOfBusiness + ", maxNumberOfResults=" + this.maxNumberOfResults + ", packageType=" + this.packageType + ", personalize=" + this.personalize + ", regionType=" + this.regionType + ", typeaheadFeatures=" + this.typeaheadFeatures + ")";
    }
}
