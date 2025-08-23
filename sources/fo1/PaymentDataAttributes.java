package fo1;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsDataAndConstants.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0015\b\u0081\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001d\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b\u001e\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u0018\u0010\u0011R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b\u001b\u0010\u0011¨\u0006'"}, m122960d2 = {"Lfo1/a;", "", "", "paymentMethod", "paymentMethodClass", "paymentMethodSubclass", "Lfo1/e;", "paymentMethodBrand", "Lfo1/d;", "paymentMethodAuthentication", "", "isCardSaved", "formId", "formRedirectUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfo1/e;Lfo1/d;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", PhoneLaunchActivity.TAG, "g", "d", "Lfo1/e;", "e", "()Lfo1/e;", "Lfo1/d;", "()Lfo1/d;", "Ljava/lang/Boolean;", "h", "()Ljava/lang/Boolean;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fo1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PaymentDataAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String paymentMethod;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String paymentMethodClass;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String paymentMethodSubclass;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC27677e paymentMethodBrand;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC27676d paymentMethodAuthentication;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Boolean isCardSaved;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String formId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String formRedirectUrl;

    public PaymentDataAttributes() {
        this(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getFormId() {
        return this.formId;
    }

    /* renamed from: b, reason: from getter */
    public final String getFormRedirectUrl() {
        return this.formRedirectUrl;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC27676d getPaymentMethodAuthentication() {
        return this.paymentMethodAuthentication;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EnumC27677e getPaymentMethodBrand() {
        return this.paymentMethodBrand;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentDataAttributes)) {
            return false;
        }
        PaymentDataAttributes paymentDataAttributes = (PaymentDataAttributes) other;
        return Intrinsics.m123810e(this.paymentMethod, paymentDataAttributes.paymentMethod) && Intrinsics.m123810e(this.paymentMethodClass, paymentDataAttributes.paymentMethodClass) && Intrinsics.m123810e(this.paymentMethodSubclass, paymentDataAttributes.paymentMethodSubclass) && this.paymentMethodBrand == paymentDataAttributes.paymentMethodBrand && this.paymentMethodAuthentication == paymentDataAttributes.paymentMethodAuthentication && Intrinsics.m123810e(this.isCardSaved, paymentDataAttributes.isCardSaved) && Intrinsics.m123810e(this.formId, paymentDataAttributes.formId) && Intrinsics.m123810e(this.formRedirectUrl, paymentDataAttributes.formRedirectUrl);
    }

    /* renamed from: f, reason: from getter */
    public final String getPaymentMethodClass() {
        return this.paymentMethodClass;
    }

    /* renamed from: g, reason: from getter */
    public final String getPaymentMethodSubclass() {
        return this.paymentMethodSubclass;
    }

    /* renamed from: h, reason: from getter */
    public final Boolean getIsCardSaved() {
        return this.isCardSaved;
    }

    public int hashCode() {
        int iHashCode = this.paymentMethod.hashCode() * 31;
        String str = this.paymentMethodClass;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.paymentMethodSubclass;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.paymentMethodBrand.hashCode()) * 31) + this.paymentMethodAuthentication.hashCode()) * 31;
        Boolean bool = this.isCardSaved;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.formId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.formRedirectUrl;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentDataAttributes(paymentMethod=" + this.paymentMethod + ", paymentMethodClass=" + this.paymentMethodClass + ", paymentMethodSubclass=" + this.paymentMethodSubclass + ", paymentMethodBrand=" + this.paymentMethodBrand + ", paymentMethodAuthentication=" + this.paymentMethodAuthentication + ", isCardSaved=" + this.isCardSaved + ", formId=" + this.formId + ", formRedirectUrl=" + this.formRedirectUrl + ")";
    }

    public PaymentDataAttributes(@NotNull String paymentMethod, String str, String str2, @NotNull EnumC27677e paymentMethodBrand, @NotNull EnumC27676d paymentMethodAuthentication, Boolean bool, String str3, String str4) {
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(paymentMethodBrand, "paymentMethodBrand");
        Intrinsics.checkNotNullParameter(paymentMethodAuthentication, "paymentMethodAuthentication");
        this.paymentMethod = paymentMethod;
        this.paymentMethodClass = str;
        this.paymentMethodSubclass = str2;
        this.paymentMethodBrand = paymentMethodBrand;
        this.paymentMethodAuthentication = paymentMethodAuthentication;
        this.isCardSaved = bool;
        this.formId = str3;
        this.formRedirectUrl = str4;
    }

    public /* synthetic */ PaymentDataAttributes(String str, String str2, String str3, EnumC27677e enumC27677e, EnumC27676d enumC27676d, Boolean bool, String str4, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "CREDIT_CARD" : str, (i14 & 2) != 0 ? "CREDIT_CARD" : str2, (i14 & 4) != 0 ? "CREDIT_CARD_DEFAULT" : str3, (i14 & 8) != 0 ? EnumC27677e.f102248e : enumC27677e, (i14 & 16) != 0 ? EnumC27676d.f102243e : enumC27676d, (i14 & 32) != 0 ? Boolean.FALSE : bool, (i14 & 64) != 0 ? null : str4, (i14 & 128) != 0 ? null : str5);
    }
}
