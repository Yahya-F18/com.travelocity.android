package q01;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormOfPaymentRedirectInitiated.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00019BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006:"}, m122960d2 = {"Lq01/e;", "Lcom/eg/clickstream/schema_v5/Event;", "Lq01/b;", "event", "Lq01/c;", "experience", "", "Lq01/g;", "paymentList", "Lq01/d;", "form", "Lq01/a;", "checkout", "<init>", "(Lq01/b;Lq01/c;[Lq01/g;Lq01/d;Lq01/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lq01/b;", "getEvent", "()Lq01/b;", "setEvent", "(Lq01/b;)V", "e", "Lq01/c;", "getExperience", "()Lq01/c;", "setExperience", "(Lq01/c;)V", PhoneLaunchActivity.TAG, "[Lq01/g;", "getPaymentList", "()[Lq01/g;", "setPaymentList", "([Lq01/g;)V", "g", "Lq01/d;", "getForm", "()Lq01/d;", "setForm", "(Lq01/d;)V", "h", "Lq01/a;", "getCheckout", "()Lq01/a;", "setCheckout", "(Lq01/a;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q01.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class FormOfPaymentRedirectInitiated implements Event {

    /* renamed from: j */
    public static final int f245514j = 8;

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
    @InterfaceC55851c("form")
    public Form form;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("checkout")
    public Checkout checkout;

    public FormOfPaymentRedirectInitiated(@NotNull Event event, @NotNull Experience experience, PaymentListItem[] paymentListItemArr, Form form, Checkout checkout) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.paymentList = paymentListItemArr;
        this.form = form;
        this.checkout = checkout;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormOfPaymentRedirectInitiated)) {
            return false;
        }
        FormOfPaymentRedirectInitiated formOfPaymentRedirectInitiated = (FormOfPaymentRedirectInitiated) other;
        return Intrinsics.m123810e(this.event, formOfPaymentRedirectInitiated.event) && Intrinsics.m123810e(this.experience, formOfPaymentRedirectInitiated.experience) && Intrinsics.m123810e(this.paymentList, formOfPaymentRedirectInitiated.paymentList) && Intrinsics.m123810e(this.form, formOfPaymentRedirectInitiated.form) && Intrinsics.m123810e(this.checkout, formOfPaymentRedirectInitiated.checkout);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 31;
        PaymentListItem[] paymentListItemArr = this.paymentList;
        int iHashCode2 = (iHashCode + (paymentListItemArr == null ? 0 : Arrays.hashCode(paymentListItemArr))) * 31;
        Form form = this.form;
        int iHashCode3 = (iHashCode2 + (form == null ? 0 : form.hashCode())) * 31;
        Checkout checkout = this.checkout;
        return iHashCode3 + (checkout != null ? checkout.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FormOfPaymentRedirectInitiated(event=" + this.event + ", experience=" + this.experience + ", paymentList=" + Arrays.toString(this.paymentList) + ", form=" + this.form + ", checkout=" + this.checkout + ")";
    }
}
