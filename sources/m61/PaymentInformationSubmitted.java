package m61;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentInformationSubmitted.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00019BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006:"}, m122960d2 = {"Lm61/f;", "Lcom/eg/clickstream/schema_v5/Event;", "Lm61/b;", "event", "Lm61/c;", "experience", "", "Lm61/g;", "paymentList", "Lm61/a;", "checkout", "Lm61/d;", "form", "<init>", "(Lm61/b;Lm61/c;[Lm61/g;Lm61/a;Lm61/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lm61/b;", "getEvent", "()Lm61/b;", "setEvent", "(Lm61/b;)V", "e", "Lm61/c;", "getExperience", "()Lm61/c;", "setExperience", "(Lm61/c;)V", PhoneLaunchActivity.TAG, "[Lm61/g;", "getPaymentList", "()[Lm61/g;", "setPaymentList", "([Lm61/g;)V", "g", "Lm61/a;", "getCheckout", "()Lm61/a;", "setCheckout", "(Lm61/a;)V", "h", "Lm61/d;", "getForm", "()Lm61/d;", "setForm", "(Lm61/d;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m61.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class PaymentInformationSubmitted implements Event {

    /* renamed from: j */
    public static final int f185762j = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("payment_list")
    public PaymentListItem[] paymentList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("checkout")
    public Checkout checkout;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("form")
    public Form form;

    public PaymentInformationSubmitted(@NotNull Event event, @NotNull Experience experience, PaymentListItem[] paymentListItemArr, Checkout checkout, Form form) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.paymentList = paymentListItemArr;
        this.checkout = checkout;
        this.form = form;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentInformationSubmitted)) {
            return false;
        }
        PaymentInformationSubmitted paymentInformationSubmitted = (PaymentInformationSubmitted) other;
        return Intrinsics.m123810e(this.event, paymentInformationSubmitted.event) && Intrinsics.m123810e(this.experience, paymentInformationSubmitted.experience) && Intrinsics.m123810e(this.paymentList, paymentInformationSubmitted.paymentList) && Intrinsics.m123810e(this.checkout, paymentInformationSubmitted.checkout) && Intrinsics.m123810e(this.form, paymentInformationSubmitted.form);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 31;
        PaymentListItem[] paymentListItemArr = this.paymentList;
        int iHashCode2 = (iHashCode + (paymentListItemArr == null ? 0 : Arrays.hashCode(paymentListItemArr))) * 31;
        Checkout checkout = this.checkout;
        int iHashCode3 = (iHashCode2 + (checkout == null ? 0 : checkout.hashCode())) * 31;
        Form form = this.form;
        return iHashCode3 + (form != null ? form.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentInformationSubmitted(event=" + this.event + ", experience=" + this.experience + ", paymentList=" + Arrays.toString(this.paymentList) + ", checkout=" + this.checkout + ", form=" + this.form + ")";
    }
}
