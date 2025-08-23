package p513pi;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentsTextInputField.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001:\u0003!#%B\u0081\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b\u001f\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b\"\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b$\u0010*R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b&\u0010\u0017R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b'\u0010.R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b(\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b+\u00104R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b,\u00107R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u0010 \u001a\u0004\b/\u0010\u0017¨\u00069"}, m122960d2 = {"Lpi/k5;", "Lma/m0;", "", "autofill", "egdsElementId", "errorMessage", "instructions", PillElement.JSON_PROPERTY_LABEL, "Lpi/k5$a;", "leftIcon", "placeholder", "", "readOnly", "required", "Lpi/k5$b;", "rightIcon", "", "Lpi/k5$c;", "validations", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lpi/k5$a;Ljava/lang/String;ZLjava/lang/Boolean;Lpi/k5$b;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "i", "Lpi/k5$a;", "()Lpi/k5$a;", "j", "k", "Z", "()Z", "l", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "m", "Lpi/k5$b;", "()Lpi/k5$b;", "n", "Ljava/util/List;", "()Ljava/util/List;", "o", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.k5, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PaymentsTextInputField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String autofill;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String instructions;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final LeftIcon leftIcon;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String placeholder;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean readOnly;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Boolean required;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final RightIcon rightIcon;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final List<Validation> validations;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final String value;

    /* compiled from: PaymentsTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpi/k5$a;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.k5$a, reason: from toString */
    public static final /* data */ class LeftIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public LeftIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof LeftIcon)) {
                return false;
            }
            LeftIcon leftIcon = (LeftIcon) other;
            return Intrinsics.m123810e(this.__typename, leftIcon.__typename) && Intrinsics.m123810e(this.icon, leftIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "LeftIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: PaymentsTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpi/k5$b;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.k5$b, reason: from toString */
    public static final /* data */ class RightIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public RightIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof RightIcon)) {
                return false;
            }
            RightIcon rightIcon = (RightIcon) other;
            return Intrinsics.m123810e(this.__typename, rightIcon.__typename) && Intrinsics.m123810e(this.icon, rightIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "RightIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: PaymentsTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\"\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010)\u001a\u0004\b&\u0010*R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b$\u0010+\u001a\u0004\b\u001e\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b\u001b\u0010.¨\u0006/"}, m122960d2 = {"Lpi/k5$c;", "", "", "__typename", "Lpi/r2;", "paymentEgdsRegexInputValidation", "Lpi/t2;", "paymentEgdsRequiredInputValidation", "Lpi/n2;", "paymentEgdsMaxLengthInputValidation", "Lpi/p2;", "paymentEgdsMinLengthInputValidation", "Lpi/m1;", "paymentCardNumberLuhnValidation", "Lpi/f0;", "paymentAllowedBrandValidation", "<init>", "(Ljava/lang/String;Lpi/r2;Lpi/t2;Lpi/n2;Lpi/p2;Lpi/m1;Lpi/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Lpi/r2;", "e", "()Lpi/r2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lpi/t2;", PhoneLaunchActivity.TAG, "()Lpi/t2;", "d", "Lpi/n2;", "()Lpi/n2;", "Lpi/p2;", "()Lpi/p2;", "Lpi/m1;", "()Lpi/m1;", "Lpi/f0;", "()Lpi/f0;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.k5$c, reason: from toString */
    public static final /* data */ class Validation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PaymentEgdsRegexInputValidation paymentEgdsRegexInputValidation;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PaymentEgdsRequiredInputValidation paymentEgdsRequiredInputValidation;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PaymentEgdsMaxLengthInputValidation paymentEgdsMaxLengthInputValidation;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final PaymentEgdsMinLengthInputValidation paymentEgdsMinLengthInputValidation;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final PaymentCardNumberLuhnValidation paymentCardNumberLuhnValidation;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final PaymentAllowedBrandValidation paymentAllowedBrandValidation;

        public Validation(@NotNull String __typename, PaymentEgdsRegexInputValidation paymentEgdsRegexInputValidation, PaymentEgdsRequiredInputValidation paymentEgdsRequiredInputValidation, PaymentEgdsMaxLengthInputValidation paymentEgdsMaxLengthInputValidation, PaymentEgdsMinLengthInputValidation paymentEgdsMinLengthInputValidation, PaymentCardNumberLuhnValidation paymentCardNumberLuhnValidation, PaymentAllowedBrandValidation paymentAllowedBrandValidation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.paymentEgdsRegexInputValidation = paymentEgdsRegexInputValidation;
            this.paymentEgdsRequiredInputValidation = paymentEgdsRequiredInputValidation;
            this.paymentEgdsMaxLengthInputValidation = paymentEgdsMaxLengthInputValidation;
            this.paymentEgdsMinLengthInputValidation = paymentEgdsMinLengthInputValidation;
            this.paymentCardNumberLuhnValidation = paymentCardNumberLuhnValidation;
            this.paymentAllowedBrandValidation = paymentAllowedBrandValidation;
        }

        /* renamed from: a, reason: from getter */
        public final PaymentAllowedBrandValidation getPaymentAllowedBrandValidation() {
            return this.paymentAllowedBrandValidation;
        }

        /* renamed from: b, reason: from getter */
        public final PaymentCardNumberLuhnValidation getPaymentCardNumberLuhnValidation() {
            return this.paymentCardNumberLuhnValidation;
        }

        /* renamed from: c, reason: from getter */
        public final PaymentEgdsMaxLengthInputValidation getPaymentEgdsMaxLengthInputValidation() {
            return this.paymentEgdsMaxLengthInputValidation;
        }

        /* renamed from: d, reason: from getter */
        public final PaymentEgdsMinLengthInputValidation getPaymentEgdsMinLengthInputValidation() {
            return this.paymentEgdsMinLengthInputValidation;
        }

        /* renamed from: e, reason: from getter */
        public final PaymentEgdsRegexInputValidation getPaymentEgdsRegexInputValidation() {
            return this.paymentEgdsRegexInputValidation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Validation)) {
                return false;
            }
            Validation validation = (Validation) other;
            return Intrinsics.m123810e(this.__typename, validation.__typename) && Intrinsics.m123810e(this.paymentEgdsRegexInputValidation, validation.paymentEgdsRegexInputValidation) && Intrinsics.m123810e(this.paymentEgdsRequiredInputValidation, validation.paymentEgdsRequiredInputValidation) && Intrinsics.m123810e(this.paymentEgdsMaxLengthInputValidation, validation.paymentEgdsMaxLengthInputValidation) && Intrinsics.m123810e(this.paymentEgdsMinLengthInputValidation, validation.paymentEgdsMinLengthInputValidation) && Intrinsics.m123810e(this.paymentCardNumberLuhnValidation, validation.paymentCardNumberLuhnValidation) && Intrinsics.m123810e(this.paymentAllowedBrandValidation, validation.paymentAllowedBrandValidation);
        }

        /* renamed from: f, reason: from getter */
        public final PaymentEgdsRequiredInputValidation getPaymentEgdsRequiredInputValidation() {
            return this.paymentEgdsRequiredInputValidation;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PaymentEgdsRegexInputValidation paymentEgdsRegexInputValidation = this.paymentEgdsRegexInputValidation;
            int iHashCode2 = (iHashCode + (paymentEgdsRegexInputValidation == null ? 0 : paymentEgdsRegexInputValidation.hashCode())) * 31;
            PaymentEgdsRequiredInputValidation paymentEgdsRequiredInputValidation = this.paymentEgdsRequiredInputValidation;
            int iHashCode3 = (iHashCode2 + (paymentEgdsRequiredInputValidation == null ? 0 : paymentEgdsRequiredInputValidation.hashCode())) * 31;
            PaymentEgdsMaxLengthInputValidation paymentEgdsMaxLengthInputValidation = this.paymentEgdsMaxLengthInputValidation;
            int iHashCode4 = (iHashCode3 + (paymentEgdsMaxLengthInputValidation == null ? 0 : paymentEgdsMaxLengthInputValidation.hashCode())) * 31;
            PaymentEgdsMinLengthInputValidation paymentEgdsMinLengthInputValidation = this.paymentEgdsMinLengthInputValidation;
            int iHashCode5 = (iHashCode4 + (paymentEgdsMinLengthInputValidation == null ? 0 : paymentEgdsMinLengthInputValidation.hashCode())) * 31;
            PaymentCardNumberLuhnValidation paymentCardNumberLuhnValidation = this.paymentCardNumberLuhnValidation;
            int iHashCode6 = (iHashCode5 + (paymentCardNumberLuhnValidation == null ? 0 : paymentCardNumberLuhnValidation.hashCode())) * 31;
            PaymentAllowedBrandValidation paymentAllowedBrandValidation = this.paymentAllowedBrandValidation;
            return iHashCode6 + (paymentAllowedBrandValidation != null ? paymentAllowedBrandValidation.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Validation(__typename=" + this.__typename + ", paymentEgdsRegexInputValidation=" + this.paymentEgdsRegexInputValidation + ", paymentEgdsRequiredInputValidation=" + this.paymentEgdsRequiredInputValidation + ", paymentEgdsMaxLengthInputValidation=" + this.paymentEgdsMaxLengthInputValidation + ", paymentEgdsMinLengthInputValidation=" + this.paymentEgdsMinLengthInputValidation + ", paymentCardNumberLuhnValidation=" + this.paymentCardNumberLuhnValidation + ", paymentAllowedBrandValidation=" + this.paymentAllowedBrandValidation + ")";
        }
    }

    public PaymentsTextInputField(String str, String str2, String str3, String str4, @NotNull String label, LeftIcon leftIcon, String str5, boolean z14, Boolean bool, RightIcon rightIcon, List<Validation> list, String str6) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.autofill = str;
        this.egdsElementId = str2;
        this.errorMessage = str3;
        this.instructions = str4;
        this.label = label;
        this.leftIcon = leftIcon;
        this.placeholder = str5;
        this.readOnly = z14;
        this.required = bool;
        this.rightIcon = rightIcon;
        this.validations = list;
        this.value = str6;
    }

    /* renamed from: a, reason: from getter */
    public final String getAutofill() {
        return this.autofill;
    }

    /* renamed from: b, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    /* renamed from: c, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: d, reason: from getter */
    public final String getInstructions() {
        return this.instructions;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentsTextInputField)) {
            return false;
        }
        PaymentsTextInputField paymentsTextInputField = (PaymentsTextInputField) other;
        return Intrinsics.m123810e(this.autofill, paymentsTextInputField.autofill) && Intrinsics.m123810e(this.egdsElementId, paymentsTextInputField.egdsElementId) && Intrinsics.m123810e(this.errorMessage, paymentsTextInputField.errorMessage) && Intrinsics.m123810e(this.instructions, paymentsTextInputField.instructions) && Intrinsics.m123810e(this.label, paymentsTextInputField.label) && Intrinsics.m123810e(this.leftIcon, paymentsTextInputField.leftIcon) && Intrinsics.m123810e(this.placeholder, paymentsTextInputField.placeholder) && this.readOnly == paymentsTextInputField.readOnly && Intrinsics.m123810e(this.required, paymentsTextInputField.required) && Intrinsics.m123810e(this.rightIcon, paymentsTextInputField.rightIcon) && Intrinsics.m123810e(this.validations, paymentsTextInputField.validations) && Intrinsics.m123810e(this.value, paymentsTextInputField.value);
    }

    /* renamed from: f, reason: from getter */
    public final LeftIcon getLeftIcon() {
        return this.leftIcon;
    }

    /* renamed from: g, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getReadOnly() {
        return this.readOnly;
    }

    public int hashCode() {
        String str = this.autofill;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.egdsElementId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorMessage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.instructions;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.label.hashCode()) * 31;
        LeftIcon leftIcon = this.leftIcon;
        int iHashCode5 = (iHashCode4 + (leftIcon == null ? 0 : leftIcon.hashCode())) * 31;
        String str5 = this.placeholder;
        int iHashCode6 = (((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.readOnly)) * 31;
        Boolean bool = this.required;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        RightIcon rightIcon = this.rightIcon;
        int iHashCode8 = (iHashCode7 + (rightIcon == null ? 0 : rightIcon.hashCode())) * 31;
        List<Validation> list = this.validations;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.value;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final Boolean getRequired() {
        return this.required;
    }

    /* renamed from: j, reason: from getter */
    public final RightIcon getRightIcon() {
        return this.rightIcon;
    }

    /* renamed from: k */
    public final List<Validation> m187873k() {
        return this.validations;
    }

    /* renamed from: l, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public String toString() {
        return "PaymentsTextInputField(autofill=" + this.autofill + ", egdsElementId=" + this.egdsElementId + ", errorMessage=" + this.errorMessage + ", instructions=" + this.instructions + ", label=" + this.label + ", leftIcon=" + this.leftIcon + ", placeholder=" + this.placeholder + ", readOnly=" + this.readOnly + ", required=" + this.required + ", rightIcon=" + this.rightIcon + ", validations=" + this.validations + ", value=" + this.value + ")";
    }
}
