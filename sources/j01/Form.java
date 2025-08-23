package j01;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Form.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001b\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001\u0013BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u0017R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0014\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010\u0017¨\u0006("}, m122960d2 = {"Lj01/e;", "", "", "formId", "formVersion", "formName", "", "fieldIsMandatoryBool", "fullFieldName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getFormId", "setFormId", "(Ljava/lang/String;)V", "b", "getFormVersion", "setFormVersion", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getFormName", "setFormName", "d", "Ljava/lang/Boolean;", "getFieldIsMandatoryBool", "()Ljava/lang/Boolean;", "setFieldIsMandatoryBool", "(Ljava/lang/Boolean;)V", "e", "getFullFieldName", "setFullFieldName", PhoneLaunchActivity.TAG, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j01.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Form {

    /* renamed from: g */
    public static final int f137365g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("form_id")
    public String formId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("form_version")
    public String formVersion;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("form_name")
    public String formName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("field_is_mandatory_bool")
    public Boolean fieldIsMandatoryBool;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("full_field_name")
    public String fullFieldName;

    public Form() {
        this(null, null, null, null, null, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Form)) {
            return false;
        }
        Form form = (Form) other;
        return Intrinsics.m123810e(this.formId, form.formId) && Intrinsics.m123810e(this.formVersion, form.formVersion) && Intrinsics.m123810e(this.formName, form.formName) && Intrinsics.m123810e(this.fieldIsMandatoryBool, form.fieldIsMandatoryBool) && Intrinsics.m123810e(this.fullFieldName, form.fullFieldName);
    }

    public int hashCode() {
        String str = this.formId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.formVersion;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.formName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.fieldIsMandatoryBool;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.fullFieldName;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Form(formId=" + this.formId + ", formVersion=" + this.formVersion + ", formName=" + this.formName + ", fieldIsMandatoryBool=" + this.fieldIsMandatoryBool + ", fullFieldName=" + this.fullFieldName + ")";
    }

    public Form(String str, String str2, String str3, Boolean bool, String str4) {
        this.formId = str;
        this.formVersion = str2;
        this.formName = str3;
        this.fieldIsMandatoryBool = bool;
        this.fullFieldName = str4;
    }

    public /* synthetic */ Form(String str, String str2, String str3, Boolean bool, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : bool, (i14 & 16) != 0 ? null : str4);
    }
}
