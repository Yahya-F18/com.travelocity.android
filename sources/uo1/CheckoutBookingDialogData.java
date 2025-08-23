package uo1;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.cy1;
import org.jetbrains.annotations.NotNull;

/* compiled from: Utility.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u0014\u0010\r¨\u0006 "}, m122960d2 = {"Luo1/b;", "", "", "isDefault", "Lmd0/cy1;", "loaderSize", "", TextNodeElement.JSON_PROPERTY_TEXT, Constants.HOTEL_FILTER_ACCESSIBILITY, "paymentMethod", "<init>", "(ZLmd0/cy1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "b", "Lmd0/cy1;", "getLoaderSize", "()Lmd0/cy1;", "Ljava/lang/String;", "d", "getAccessibility", "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uo1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CheckoutBookingDialogData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isDefault;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final cy1 loaderSize;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String text;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String paymentMethod;

    public CheckoutBookingDialogData(boolean z14, cy1 cy1Var, String str, String str2, String str3) {
        this.isDefault = z14;
        this.loaderSize = cy1Var;
        this.text = str;
        this.accessibility = str2;
        this.paymentMethod = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsDefault() {
        return this.isDefault;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutBookingDialogData)) {
            return false;
        }
        CheckoutBookingDialogData checkoutBookingDialogData = (CheckoutBookingDialogData) other;
        return this.isDefault == checkoutBookingDialogData.isDefault && this.loaderSize == checkoutBookingDialogData.loaderSize && Intrinsics.m123810e(this.text, checkoutBookingDialogData.text) && Intrinsics.m123810e(this.accessibility, checkoutBookingDialogData.accessibility) && Intrinsics.m123810e(this.paymentMethod, checkoutBookingDialogData.paymentMethod);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isDefault) * 31;
        cy1 cy1Var = this.loaderSize;
        int iHashCode2 = (iHashCode + (cy1Var == null ? 0 : cy1Var.hashCode())) * 31;
        String str = this.text;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessibility;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paymentMethod;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckoutBookingDialogData(isDefault=" + this.isDefault + ", loaderSize=" + this.loaderSize + ", text=" + this.text + ", accessibility=" + this.accessibility + ", paymentMethod=" + this.paymentMethod + ")";
    }

    public /* synthetic */ CheckoutBookingDialogData(boolean z14, cy1 cy1Var, String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? cy1.f189497i : cy1Var, str, str2, str3);
    }
}
