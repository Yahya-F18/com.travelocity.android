package m61;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentListItem.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u001e\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0001\u0014BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u0018R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u0018R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0015\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u0018R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0015\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u0018¨\u0006,"}, m122960d2 = {"Lm61/g;", "", "", "paymentMethod", "", "paymentCardSavedBool", "paymentMethodClass", "paymentMethodSubclass", "paymentMethodBrand", "paymentMethodAuthentication", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getPaymentMethod", "setPaymentMethod", "(Ljava/lang/String;)V", "b", "Ljava/lang/Boolean;", "getPaymentCardSavedBool", "()Ljava/lang/Boolean;", "setPaymentCardSavedBool", "(Ljava/lang/Boolean;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getPaymentMethodClass", "setPaymentMethodClass", "d", "getPaymentMethodSubclass", "setPaymentMethodSubclass", "e", "getPaymentMethodBrand", "setPaymentMethodBrand", PhoneLaunchActivity.TAG, "getPaymentMethodAuthentication", "setPaymentMethodAuthentication", "g", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m61.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class PaymentListItem {

    /* renamed from: h */
    public static final int f185769h = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("payment_method")
    public String paymentMethod;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("payment_card_saved_bool")
    public Boolean paymentCardSavedBool;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("payment_method_class")
    public String paymentMethodClass;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("payment_method_subclass")
    public String paymentMethodSubclass;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("payment_method_brand")
    public String paymentMethodBrand;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("payment_method_authentication")
    public String paymentMethodAuthentication;

    public PaymentListItem() {
        this(null, null, null, null, null, null, 63, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentListItem)) {
            return false;
        }
        PaymentListItem paymentListItem = (PaymentListItem) other;
        return Intrinsics.m123810e(this.paymentMethod, paymentListItem.paymentMethod) && Intrinsics.m123810e(this.paymentCardSavedBool, paymentListItem.paymentCardSavedBool) && Intrinsics.m123810e(this.paymentMethodClass, paymentListItem.paymentMethodClass) && Intrinsics.m123810e(this.paymentMethodSubclass, paymentListItem.paymentMethodSubclass) && Intrinsics.m123810e(this.paymentMethodBrand, paymentListItem.paymentMethodBrand) && Intrinsics.m123810e(this.paymentMethodAuthentication, paymentListItem.paymentMethodAuthentication);
    }

    public int hashCode() {
        String str = this.paymentMethod;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.paymentCardSavedBool;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.paymentMethodClass;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paymentMethodSubclass;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.paymentMethodBrand;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.paymentMethodAuthentication;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentListItem(paymentMethod=" + this.paymentMethod + ", paymentCardSavedBool=" + this.paymentCardSavedBool + ", paymentMethodClass=" + this.paymentMethodClass + ", paymentMethodSubclass=" + this.paymentMethodSubclass + ", paymentMethodBrand=" + this.paymentMethodBrand + ", paymentMethodAuthentication=" + this.paymentMethodAuthentication + ")";
    }

    public PaymentListItem(String str, Boolean bool, String str2, String str3, String str4, String str5) {
        this.paymentMethod = str;
        this.paymentCardSavedBool = bool;
        this.paymentMethodClass = str2;
        this.paymentMethodSubclass = str3;
        this.paymentMethodBrand = str4;
        this.paymentMethodAuthentication = str5;
    }

    public /* synthetic */ PaymentListItem(String str, Boolean bool, String str2, String str3, String str4, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : bool, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : str4, (i14 & 32) != 0 ? null : str5);
    }
}
