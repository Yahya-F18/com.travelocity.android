package y01;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Form.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001\u0012B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\n\"\u0004\b\u0019\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\u0016R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010\u0016¨\u0006!"}, m122960d2 = {"Ly01/d;", "", "", "formRedirectUrl", "formId", "formVersion", "formName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getFormRedirectUrl", "setFormRedirectUrl", "(Ljava/lang/String;)V", "b", "getFormId", "setFormId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getFormVersion", "setFormVersion", "d", "getFormName", "setFormName", "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y01.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Form {

    /* renamed from: f */
    public static final int f348167f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("form_redirect_url")
    @NotNull
    public String formRedirectUrl;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("form_id")
    @NotNull
    public String formId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("form_version")
    public String formVersion;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("form_name")
    public String formName;

    public Form(@NotNull String formRedirectUrl, @NotNull String formId, String str, String str2) {
        Intrinsics.checkNotNullParameter(formRedirectUrl, "formRedirectUrl");
        Intrinsics.checkNotNullParameter(formId, "formId");
        this.formRedirectUrl = formRedirectUrl;
        this.formId = formId;
        this.formVersion = str;
        this.formName = str2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Form)) {
            return false;
        }
        Form form = (Form) other;
        return Intrinsics.m123810e(this.formRedirectUrl, form.formRedirectUrl) && Intrinsics.m123810e(this.formId, form.formId) && Intrinsics.m123810e(this.formVersion, form.formVersion) && Intrinsics.m123810e(this.formName, form.formName);
    }

    public int hashCode() {
        int iHashCode = ((this.formRedirectUrl.hashCode() * 31) + this.formId.hashCode()) * 31;
        String str = this.formVersion;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.formName;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Form(formRedirectUrl=" + this.formRedirectUrl + ", formId=" + this.formId + ", formVersion=" + this.formVersion + ", formName=" + this.formName + ")";
    }
}
