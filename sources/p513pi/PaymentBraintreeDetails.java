package p513pi;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentBraintreeDetails.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0017\u001eB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lpi/l0;", "Lma/m0;", "", "title", "", "Lpi/l0$b;", "views", "Lpi/l0$a;", "paymentMethodAttribute", "<init>", "(Ljava/lang/String;Ljava/util/List;Lpi/l0$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lpi/l0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpi/l0$a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.l0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PaymentBraintreeDetails implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<View> views;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final PaymentMethodAttribute paymentMethodAttribute;

    /* compiled from: PaymentBraintreeDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpi/l0$a;", "", "", "__typename", "Lpi/f;", "braintreePaymentAttribute", "<init>", "(Ljava/lang/String;Lpi/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpi/f;", "()Lpi/f;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.l0$a, reason: from toString */
    public static final /* data */ class PaymentMethodAttribute {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BraintreePaymentAttribute braintreePaymentAttribute;

        public PaymentMethodAttribute(@NotNull String __typename, @NotNull BraintreePaymentAttribute braintreePaymentAttribute) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(braintreePaymentAttribute, "braintreePaymentAttribute");
            this.__typename = __typename;
            this.braintreePaymentAttribute = braintreePaymentAttribute;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BraintreePaymentAttribute getBraintreePaymentAttribute() {
            return this.braintreePaymentAttribute;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentMethodAttribute)) {
                return false;
            }
            PaymentMethodAttribute paymentMethodAttribute = (PaymentMethodAttribute) other;
            return Intrinsics.m123810e(this.__typename, paymentMethodAttribute.__typename) && Intrinsics.m123810e(this.braintreePaymentAttribute, paymentMethodAttribute.braintreePaymentAttribute);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.braintreePaymentAttribute.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentMethodAttribute(__typename=" + this.__typename + ", braintreePaymentAttribute=" + this.braintreePaymentAttribute + ")";
        }
    }

    /* compiled from: PaymentBraintreeDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpi/l0$b;", "", "", "__typename", "Lpi/b4;", "paymentInstrumentView", "<init>", "(Ljava/lang/String;Lpi/b4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpi/b4;", "()Lpi/b4;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.l0$b, reason: from toString */
    public static final /* data */ class View {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PaymentInstrumentView paymentInstrumentView;

        public View(@NotNull String __typename, @NotNull PaymentInstrumentView paymentInstrumentView) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(paymentInstrumentView, "paymentInstrumentView");
            this.__typename = __typename;
            this.paymentInstrumentView = paymentInstrumentView;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PaymentInstrumentView getPaymentInstrumentView() {
            return this.paymentInstrumentView;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof View)) {
                return false;
            }
            View view = (View) other;
            return Intrinsics.m123810e(this.__typename, view.__typename) && Intrinsics.m123810e(this.paymentInstrumentView, view.paymentInstrumentView);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.paymentInstrumentView.hashCode();
        }

        @NotNull
        public String toString() {
            return "View(__typename=" + this.__typename + ", paymentInstrumentView=" + this.paymentInstrumentView + ")";
        }
    }

    public PaymentBraintreeDetails(@NotNull String title, List<View> list, PaymentMethodAttribute paymentMethodAttribute) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.views = list;
        this.paymentMethodAttribute = paymentMethodAttribute;
    }

    /* renamed from: a, reason: from getter */
    public final PaymentMethodAttribute getPaymentMethodAttribute() {
        return this.paymentMethodAttribute;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: c */
    public final List<View> m187890c() {
        return this.views;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentBraintreeDetails)) {
            return false;
        }
        PaymentBraintreeDetails paymentBraintreeDetails = (PaymentBraintreeDetails) other;
        return Intrinsics.m123810e(this.title, paymentBraintreeDetails.title) && Intrinsics.m123810e(this.views, paymentBraintreeDetails.views) && Intrinsics.m123810e(this.paymentMethodAttribute, paymentBraintreeDetails.paymentMethodAttribute);
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        List<View> list = this.views;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        PaymentMethodAttribute paymentMethodAttribute = this.paymentMethodAttribute;
        return iHashCode2 + (paymentMethodAttribute != null ? paymentMethodAttribute.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentBraintreeDetails(title=" + this.title + ", views=" + this.views + ", paymentMethodAttribute=" + this.paymentMethodAttribute + ")";
    }
}
