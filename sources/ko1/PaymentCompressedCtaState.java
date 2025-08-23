package ko1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentCompressedCtaState.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\b\u0081\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ>\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lko1/b;", "", "Lko1/c;", "paymentData", "", "isValidated", "", "errorMessage", "", "validationResultIcon", "<init>", "(Lko1/c;ZLjava/lang/String;Ljava/lang/Integer;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lko1/c;ZLjava/lang/String;Ljava/lang/Integer;)Lko1/b;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lko1/c;", "d", "()Lko1/c;", "b", "Z", PhoneLaunchActivity.TAG, "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ko1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PaymentCompressedCtaState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final PaymentCtaData paymentData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isValidated;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer validationResultIcon;

    public PaymentCompressedCtaState() {
        this(null, false, null, null, 15, null);
    }

    /* renamed from: b */
    public static /* synthetic */ PaymentCompressedCtaState m122872b(PaymentCompressedCtaState paymentCompressedCtaState, PaymentCtaData paymentCtaData, boolean z14, String str, Integer num, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            paymentCtaData = paymentCompressedCtaState.paymentData;
        }
        if ((i14 & 2) != 0) {
            z14 = paymentCompressedCtaState.isValidated;
        }
        if ((i14 & 4) != 0) {
            str = paymentCompressedCtaState.errorMessage;
        }
        if ((i14 & 8) != 0) {
            num = paymentCompressedCtaState.validationResultIcon;
        }
        return paymentCompressedCtaState.m122873a(paymentCtaData, z14, str, num);
    }

    @NotNull
    /* renamed from: a */
    public final PaymentCompressedCtaState m122873a(PaymentCtaData paymentData, boolean isValidated, String errorMessage, Integer validationResultIcon) {
        return new PaymentCompressedCtaState(paymentData, isValidated, errorMessage, validationResultIcon);
    }

    /* renamed from: c, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: d, reason: from getter */
    public final PaymentCtaData getPaymentData() {
        return this.paymentData;
    }

    /* renamed from: e, reason: from getter */
    public final Integer getValidationResultIcon() {
        return this.validationResultIcon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentCompressedCtaState)) {
            return false;
        }
        PaymentCompressedCtaState paymentCompressedCtaState = (PaymentCompressedCtaState) other;
        return Intrinsics.m123810e(this.paymentData, paymentCompressedCtaState.paymentData) && this.isValidated == paymentCompressedCtaState.isValidated && Intrinsics.m123810e(this.errorMessage, paymentCompressedCtaState.errorMessage) && Intrinsics.m123810e(this.validationResultIcon, paymentCompressedCtaState.validationResultIcon);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsValidated() {
        return this.isValidated;
    }

    public int hashCode() {
        PaymentCtaData paymentCtaData = this.paymentData;
        int iHashCode = (((paymentCtaData == null ? 0 : paymentCtaData.hashCode()) * 31) + Boolean.hashCode(this.isValidated)) * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.validationResultIcon;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentCompressedCtaState(paymentData=" + this.paymentData + ", isValidated=" + this.isValidated + ", errorMessage=" + this.errorMessage + ", validationResultIcon=" + this.validationResultIcon + ")";
    }

    public PaymentCompressedCtaState(PaymentCtaData paymentCtaData, boolean z14, String str, Integer num) {
        this.paymentData = paymentCtaData;
        this.isValidated = z14;
        this.errorMessage = str;
        this.validationResultIcon = num;
    }

    public /* synthetic */ PaymentCompressedCtaState(PaymentCtaData paymentCtaData, boolean z14, String str, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : paymentCtaData, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? null : num);
    }
}
