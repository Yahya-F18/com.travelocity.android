package hp1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsDataAndConstants.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0010\b\u0081\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0014\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u0018\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lhp1/a;", "", "Lhp1/d;", "smartFormInputType", "", "shortFieldName", "fullFieldName", "", "isRequiredField", "redirectUrl", "<init>", "(Lhp1/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lhp1/d;", "d", "()Lhp1/d;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class FormAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EnumC32699d smartFormInputType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String shortFieldName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String fullFieldName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Boolean isRequiredField;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String redirectUrl;

    public FormAttributes() {
        this(null, null, null, null, null, 31, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getFullFieldName() {
        return this.fullFieldName;
    }

    /* renamed from: b, reason: from getter */
    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    /* renamed from: c, reason: from getter */
    public final String getShortFieldName() {
        return this.shortFieldName;
    }

    /* renamed from: d, reason: from getter */
    public final EnumC32699d getSmartFormInputType() {
        return this.smartFormInputType;
    }

    /* renamed from: e, reason: from getter */
    public final Boolean getIsRequiredField() {
        return this.isRequiredField;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormAttributes)) {
            return false;
        }
        FormAttributes formAttributes = (FormAttributes) other;
        return this.smartFormInputType == formAttributes.smartFormInputType && Intrinsics.m123810e(this.shortFieldName, formAttributes.shortFieldName) && Intrinsics.m123810e(this.fullFieldName, formAttributes.fullFieldName) && Intrinsics.m123810e(this.isRequiredField, formAttributes.isRequiredField) && Intrinsics.m123810e(this.redirectUrl, formAttributes.redirectUrl);
    }

    public int hashCode() {
        EnumC32699d enumC32699d = this.smartFormInputType;
        int iHashCode = (enumC32699d == null ? 0 : enumC32699d.hashCode()) * 31;
        String str = this.shortFieldName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fullFieldName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isRequiredField;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.redirectUrl;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FormAttributes(smartFormInputType=" + this.smartFormInputType + ", shortFieldName=" + this.shortFieldName + ", fullFieldName=" + this.fullFieldName + ", isRequiredField=" + this.isRequiredField + ", redirectUrl=" + this.redirectUrl + ")";
    }

    public FormAttributes(EnumC32699d enumC32699d, String str, String str2, Boolean bool, String str3) {
        this.smartFormInputType = enumC32699d;
        this.shortFieldName = str;
        this.fullFieldName = str2;
        this.isRequiredField = bool;
        this.redirectUrl = str3;
    }

    public /* synthetic */ FormAttributes(EnumC32699d enumC32699d, String str, String str2, Boolean bool, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : enumC32699d, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : bool, (i14 & 16) != 0 ? null : str3);
    }
}
