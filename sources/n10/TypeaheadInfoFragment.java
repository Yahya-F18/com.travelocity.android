package n10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeaheadInfoFragment.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0084\u0001\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b\u001e\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\"\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b#\u0010\u0014R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b&\u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b(\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001c\u001a\u0004\b'\u0010\u0014R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b)\u0010\u0014R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001c\u001a\u0004\b\u001b\u0010\u0014¨\u0006+"}, m122960d2 = {"Ln10/e0;", "Lma/m0;", "", "client", "", "isDestination", CarConstants.KEY_LINE_OF_BUSINESS, "", "maxNumberOfResults", "packageType", "personalize", "regionType", "regionId", "typeaheadFeatures", "emptyResultsPlaceholder", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ln10/e0;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Z", "l", "()Z", PhoneLaunchActivity.TAG, "g", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "h", "i", "j", "k", "m", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n10.e0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class TypeaheadInfoFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String client;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isDestination;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String lineOfBusiness;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Integer maxNumberOfResults;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String packageType;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean personalize;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Integer regionType;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String regionId;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String typeaheadFeatures;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String emptyResultsPlaceholder;

    public TypeaheadInfoFragment(String str, boolean z14, String str2, Integer num, String str3, boolean z15, Integer num2, String str4, String str5, String str6) {
        this.client = str;
        this.isDestination = z14;
        this.lineOfBusiness = str2;
        this.maxNumberOfResults = num;
        this.packageType = str3;
        this.personalize = z15;
        this.regionType = num2;
        this.regionId = str4;
        this.typeaheadFeatures = str5;
        this.emptyResultsPlaceholder = str6;
    }

    /* renamed from: b */
    public static /* synthetic */ TypeaheadInfoFragment m167834b(TypeaheadInfoFragment typeaheadInfoFragment, String str, boolean z14, String str2, Integer num, String str3, boolean z15, Integer num2, String str4, String str5, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = typeaheadInfoFragment.client;
        }
        if ((i14 & 2) != 0) {
            z14 = typeaheadInfoFragment.isDestination;
        }
        if ((i14 & 4) != 0) {
            str2 = typeaheadInfoFragment.lineOfBusiness;
        }
        if ((i14 & 8) != 0) {
            num = typeaheadInfoFragment.maxNumberOfResults;
        }
        if ((i14 & 16) != 0) {
            str3 = typeaheadInfoFragment.packageType;
        }
        if ((i14 & 32) != 0) {
            z15 = typeaheadInfoFragment.personalize;
        }
        if ((i14 & 64) != 0) {
            num2 = typeaheadInfoFragment.regionType;
        }
        if ((i14 & 128) != 0) {
            str4 = typeaheadInfoFragment.regionId;
        }
        if ((i14 & 256) != 0) {
            str5 = typeaheadInfoFragment.typeaheadFeatures;
        }
        if ((i14 & 512) != 0) {
            str6 = typeaheadInfoFragment.emptyResultsPlaceholder;
        }
        String str7 = str5;
        String str8 = str6;
        Integer num3 = num2;
        String str9 = str4;
        String str10 = str3;
        boolean z16 = z15;
        return typeaheadInfoFragment.m167835a(str, z14, str2, num, str10, z16, num3, str9, str7, str8);
    }

    @NotNull
    /* renamed from: a */
    public final TypeaheadInfoFragment m167835a(String client, boolean isDestination, String lineOfBusiness, Integer maxNumberOfResults, String packageType, boolean personalize, Integer regionType, String regionId, String typeaheadFeatures, String emptyResultsPlaceholder) {
        return new TypeaheadInfoFragment(client, isDestination, lineOfBusiness, maxNumberOfResults, packageType, personalize, regionType, regionId, typeaheadFeatures, emptyResultsPlaceholder);
    }

    /* renamed from: c, reason: from getter */
    public final String getClient() {
        return this.client;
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
        if (!(other instanceof TypeaheadInfoFragment)) {
            return false;
        }
        TypeaheadInfoFragment typeaheadInfoFragment = (TypeaheadInfoFragment) other;
        return Intrinsics.m123810e(this.client, typeaheadInfoFragment.client) && this.isDestination == typeaheadInfoFragment.isDestination && Intrinsics.m123810e(this.lineOfBusiness, typeaheadInfoFragment.lineOfBusiness) && Intrinsics.m123810e(this.maxNumberOfResults, typeaheadInfoFragment.maxNumberOfResults) && Intrinsics.m123810e(this.packageType, typeaheadInfoFragment.packageType) && this.personalize == typeaheadInfoFragment.personalize && Intrinsics.m123810e(this.regionType, typeaheadInfoFragment.regionType) && Intrinsics.m123810e(this.regionId, typeaheadInfoFragment.regionId) && Intrinsics.m123810e(this.typeaheadFeatures, typeaheadInfoFragment.typeaheadFeatures) && Intrinsics.m123810e(this.emptyResultsPlaceholder, typeaheadInfoFragment.emptyResultsPlaceholder);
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
        String str4 = this.regionId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.typeaheadFeatures;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.emptyResultsPlaceholder;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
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
    public final boolean getIsDestination() {
        return this.isDestination;
    }

    @NotNull
    public String toString() {
        return "TypeaheadInfoFragment(client=" + this.client + ", isDestination=" + this.isDestination + ", lineOfBusiness=" + this.lineOfBusiness + ", maxNumberOfResults=" + this.maxNumberOfResults + ", packageType=" + this.packageType + ", personalize=" + this.personalize + ", regionType=" + this.regionType + ", regionId=" + this.regionId + ", typeaheadFeatures=" + this.typeaheadFeatures + ", emptyResultsPlaceholder=" + this.emptyResultsPlaceholder + ")";
    }
}
