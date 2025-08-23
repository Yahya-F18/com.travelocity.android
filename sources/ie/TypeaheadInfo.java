package ie;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeaheadInfo.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b!\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b$\u0010+R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b&\u0010\u0016R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b(\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b,\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b-\u0010\u0016R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\"\u001a\u0004\b)\u0010\u0016R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\"\u001a\u0004\b\u001d\u0010\u0016R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b.\u00103¨\u00064"}, m122960d2 = {"Lie/v0;", "Lma/m0;", "", "allowExactMatch", "", "client", "domain", "isDestination", CarConstants.KEY_LINE_OF_BUSINESS, "", "maxNumberOfResults", "packageType", "personalize", "regionType", "typeaheadFeatures", "regionId", "emptyResultsPlaceholder", "Lie/v0$a;", "typeaheadMultiSelect", "<init>", "(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lie/v0$a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "m", "h", "i", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "j", "k", "l", "n", "o", "p", "Lie/v0$a;", "()Lie/v0$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ie.v0, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class TypeaheadInfo implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean allowExactMatch;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String client;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String domain;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean isDestination;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String lineOfBusiness;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Integer maxNumberOfResults;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String packageType;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean personalize;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Integer regionType;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String typeaheadFeatures;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final String regionId;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final String emptyResultsPlaceholder;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final TypeaheadMultiSelect typeaheadMultiSelect;

    /* compiled from: TypeaheadInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lie/v0$a;", "", "", "__typename", "Lie/y0;", "typeaheadMultiSelect", "<init>", "(Ljava/lang/String;Lie/y0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lie/y0;", "()Lie/y0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ie.v0$a, reason: from toString */
    public static final /* data */ class TypeaheadMultiSelect {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ie.TypeaheadMultiSelect typeaheadMultiSelect;

        public TypeaheadMultiSelect(@NotNull String __typename, @NotNull ie.TypeaheadMultiSelect typeaheadMultiSelect) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(typeaheadMultiSelect, "typeaheadMultiSelect");
            this.__typename = __typename;
            this.typeaheadMultiSelect = typeaheadMultiSelect;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ie.TypeaheadMultiSelect getTypeaheadMultiSelect() {
            return this.typeaheadMultiSelect;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TypeaheadMultiSelect)) {
                return false;
            }
            TypeaheadMultiSelect typeaheadMultiSelect = (TypeaheadMultiSelect) other;
            return Intrinsics.m123810e(this.__typename, typeaheadMultiSelect.__typename) && Intrinsics.m123810e(this.typeaheadMultiSelect, typeaheadMultiSelect.typeaheadMultiSelect);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.typeaheadMultiSelect.hashCode();
        }

        @NotNull
        public String toString() {
            return "TypeaheadMultiSelect(__typename=" + this.__typename + ", typeaheadMultiSelect=" + this.typeaheadMultiSelect + ")";
        }
    }

    public TypeaheadInfo(boolean z14, String str, String str2, boolean z15, String str3, Integer num, String str4, boolean z16, Integer num2, String str5, String str6, String str7, TypeaheadMultiSelect typeaheadMultiSelect) {
        this.allowExactMatch = z14;
        this.client = str;
        this.domain = str2;
        this.isDestination = z15;
        this.lineOfBusiness = str3;
        this.maxNumberOfResults = num;
        this.packageType = str4;
        this.personalize = z16;
        this.regionType = num2;
        this.typeaheadFeatures = str5;
        this.regionId = str6;
        this.emptyResultsPlaceholder = str7;
        this.typeaheadMultiSelect = typeaheadMultiSelect;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAllowExactMatch() {
        return this.allowExactMatch;
    }

    /* renamed from: b, reason: from getter */
    public final String getClient() {
        return this.client;
    }

    /* renamed from: c, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    /* renamed from: d, reason: from getter */
    public final String getEmptyResultsPlaceholder() {
        return this.emptyResultsPlaceholder;
    }

    /* renamed from: e, reason: from getter */
    public final String getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeaheadInfo)) {
            return false;
        }
        TypeaheadInfo typeaheadInfo = (TypeaheadInfo) other;
        return this.allowExactMatch == typeaheadInfo.allowExactMatch && Intrinsics.m123810e(this.client, typeaheadInfo.client) && Intrinsics.m123810e(this.domain, typeaheadInfo.domain) && this.isDestination == typeaheadInfo.isDestination && Intrinsics.m123810e(this.lineOfBusiness, typeaheadInfo.lineOfBusiness) && Intrinsics.m123810e(this.maxNumberOfResults, typeaheadInfo.maxNumberOfResults) && Intrinsics.m123810e(this.packageType, typeaheadInfo.packageType) && this.personalize == typeaheadInfo.personalize && Intrinsics.m123810e(this.regionType, typeaheadInfo.regionType) && Intrinsics.m123810e(this.typeaheadFeatures, typeaheadInfo.typeaheadFeatures) && Intrinsics.m123810e(this.regionId, typeaheadInfo.regionId) && Intrinsics.m123810e(this.emptyResultsPlaceholder, typeaheadInfo.emptyResultsPlaceholder) && Intrinsics.m123810e(this.typeaheadMultiSelect, typeaheadInfo.typeaheadMultiSelect);
    }

    /* renamed from: f, reason: from getter */
    public final Integer getMaxNumberOfResults() {
        return this.maxNumberOfResults;
    }

    /* renamed from: g, reason: from getter */
    public final String getPackageType() {
        return this.packageType;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getPersonalize() {
        return this.personalize;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.allowExactMatch) * 31;
        String str = this.client;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.domain;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isDestination)) * 31;
        String str3 = this.lineOfBusiness;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.maxNumberOfResults;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.packageType;
        int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.personalize)) * 31;
        Integer num2 = this.regionType;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.typeaheadFeatures;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.regionId;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.emptyResultsPlaceholder;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        TypeaheadMultiSelect typeaheadMultiSelect = this.typeaheadMultiSelect;
        return iHashCode10 + (typeaheadMultiSelect != null ? typeaheadMultiSelect.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    /* renamed from: j, reason: from getter */
    public final Integer getRegionType() {
        return this.regionType;
    }

    /* renamed from: k, reason: from getter */
    public final String getTypeaheadFeatures() {
        return this.typeaheadFeatures;
    }

    /* renamed from: l, reason: from getter */
    public final TypeaheadMultiSelect getTypeaheadMultiSelect() {
        return this.typeaheadMultiSelect;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getIsDestination() {
        return this.isDestination;
    }

    @NotNull
    public String toString() {
        return "TypeaheadInfo(allowExactMatch=" + this.allowExactMatch + ", client=" + this.client + ", domain=" + this.domain + ", isDestination=" + this.isDestination + ", lineOfBusiness=" + this.lineOfBusiness + ", maxNumberOfResults=" + this.maxNumberOfResults + ", packageType=" + this.packageType + ", personalize=" + this.personalize + ", regionType=" + this.regionType + ", typeaheadFeatures=" + this.typeaheadFeatures + ", regionId=" + this.regionId + ", emptyResultsPlaceholder=" + this.emptyResultsPlaceholder + ", typeaheadMultiSelect=" + this.typeaheadMultiSelect + ")";
    }
}
