package vd0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsTextInputField.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001:\u0003#%)B\u0081\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u001f\u0010,R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b\"\u0010\u0017R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b$\u00104R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b9\u0010 \u001a\u0004\b(\u0010\u0017R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b&\u0010<¨\u0006="}, m122960d2 = {"Lvd0/m;", "Lma/m0;", "", "autofill", "egdsElementId", "errorMessage", "instructions", PillElement.JSON_PROPERTY_LABEL, "Lvd0/m$a;", "leftIcon", "placeholder", "", "readOnly", "required", "Lvd0/m$b;", "rightIcon", "value", "", "Lvd0/m$c;", "validations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvd0/m$a;Ljava/lang/String;ZLjava/lang/Boolean;Lvd0/m$b;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "getAutofill", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "b", "g", "getInstructions", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "Lvd0/m$a;", "()Lvd0/m$a;", "j", "k", "Z", "getReadOnly", "()Z", "l", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "m", "Lvd0/m$b;", "getRightIcon", "()Lvd0/m$b;", "n", "o", "Ljava/util/List;", "()Ljava/util/List;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: vd0.m, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class EgdsTextInputField implements InterfaceC46486m0 {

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
    public final String value;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final List<Validation> validations;

    /* compiled from: EgdsTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lvd0/m$a;", "", "", "__typename", "Lvd0/n;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lvd0/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Lvd0/n;", "()Lvd0/n;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd0.m$a, reason: from toString */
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

    /* compiled from: EgdsTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lvd0/m$b;", "", "", "__typename", "Lvd0/n;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lvd0/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Lvd0/n;", "getIcon", "()Lvd0/n;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd0.m$b, reason: from toString */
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

    /* compiled from: EgdsTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b\u001b\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001e\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b'\u0010/¨\u00060"}, m122960d2 = {"Lvd0/m$c;", "", "", "__typename", "Lvd0/k;", "egdsRegexInputValidation", "Lvd0/l;", "egdsRequiredInputValidation", "Lvd0/i;", "egdsMaxLengthInputValidation", "Lvd0/j;", "egdsMinLengthInputValidation", "Lvd0/y;", "paymentCardNumberLuhnValidation", "Lvd0/r;", "paymentAllowedBrandValidation", "<init>", "(Ljava/lang/String;Lvd0/k;Lvd0/l;Lvd0/i;Lvd0/j;Lvd0/y;Lvd0/r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Lvd0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lvd0/k;", "Lvd0/l;", "d", "()Lvd0/l;", "Lvd0/i;", "()Lvd0/i;", "e", "Lvd0/j;", "()Lvd0/j;", PhoneLaunchActivity.TAG, "Lvd0/y;", "()Lvd0/y;", "g", "Lvd0/r;", "()Lvd0/r;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd0.m$c, reason: from toString */
    public static final /* data */ class Validation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsRegexInputValidation egdsRegexInputValidation;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EgdsRequiredInputValidation egdsRequiredInputValidation;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EgdsMaxLengthInputValidation egdsMaxLengthInputValidation;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final EgdsMinLengthInputValidation egdsMinLengthInputValidation;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final PaymentCardNumberLuhnValidation paymentCardNumberLuhnValidation;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final PaymentAllowedBrandValidation paymentAllowedBrandValidation;

        public Validation(@NotNull String __typename, EgdsRegexInputValidation egdsRegexInputValidation, EgdsRequiredInputValidation egdsRequiredInputValidation, EgdsMaxLengthInputValidation egdsMaxLengthInputValidation, EgdsMinLengthInputValidation egdsMinLengthInputValidation, PaymentCardNumberLuhnValidation paymentCardNumberLuhnValidation, PaymentAllowedBrandValidation paymentAllowedBrandValidation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsRegexInputValidation = egdsRegexInputValidation;
            this.egdsRequiredInputValidation = egdsRequiredInputValidation;
            this.egdsMaxLengthInputValidation = egdsMaxLengthInputValidation;
            this.egdsMinLengthInputValidation = egdsMinLengthInputValidation;
            this.paymentCardNumberLuhnValidation = paymentCardNumberLuhnValidation;
            this.paymentAllowedBrandValidation = paymentAllowedBrandValidation;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsMaxLengthInputValidation getEgdsMaxLengthInputValidation() {
            return this.egdsMaxLengthInputValidation;
        }

        /* renamed from: b, reason: from getter */
        public final EgdsMinLengthInputValidation getEgdsMinLengthInputValidation() {
            return this.egdsMinLengthInputValidation;
        }

        /* renamed from: c, reason: from getter */
        public final EgdsRegexInputValidation getEgdsRegexInputValidation() {
            return this.egdsRegexInputValidation;
        }

        /* renamed from: d, reason: from getter */
        public final EgdsRequiredInputValidation getEgdsRequiredInputValidation() {
            return this.egdsRequiredInputValidation;
        }

        /* renamed from: e, reason: from getter */
        public final PaymentAllowedBrandValidation getPaymentAllowedBrandValidation() {
            return this.paymentAllowedBrandValidation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Validation)) {
                return false;
            }
            Validation validation = (Validation) other;
            return Intrinsics.m123810e(this.__typename, validation.__typename) && Intrinsics.m123810e(this.egdsRegexInputValidation, validation.egdsRegexInputValidation) && Intrinsics.m123810e(this.egdsRequiredInputValidation, validation.egdsRequiredInputValidation) && Intrinsics.m123810e(this.egdsMaxLengthInputValidation, validation.egdsMaxLengthInputValidation) && Intrinsics.m123810e(this.egdsMinLengthInputValidation, validation.egdsMinLengthInputValidation) && Intrinsics.m123810e(this.paymentCardNumberLuhnValidation, validation.paymentCardNumberLuhnValidation) && Intrinsics.m123810e(this.paymentAllowedBrandValidation, validation.paymentAllowedBrandValidation);
        }

        /* renamed from: f, reason: from getter */
        public final PaymentCardNumberLuhnValidation getPaymentCardNumberLuhnValidation() {
            return this.paymentCardNumberLuhnValidation;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsRegexInputValidation egdsRegexInputValidation = this.egdsRegexInputValidation;
            int iHashCode2 = (iHashCode + (egdsRegexInputValidation == null ? 0 : egdsRegexInputValidation.hashCode())) * 31;
            EgdsRequiredInputValidation egdsRequiredInputValidation = this.egdsRequiredInputValidation;
            int iHashCode3 = (iHashCode2 + (egdsRequiredInputValidation == null ? 0 : egdsRequiredInputValidation.hashCode())) * 31;
            EgdsMaxLengthInputValidation egdsMaxLengthInputValidation = this.egdsMaxLengthInputValidation;
            int iHashCode4 = (iHashCode3 + (egdsMaxLengthInputValidation == null ? 0 : egdsMaxLengthInputValidation.hashCode())) * 31;
            EgdsMinLengthInputValidation egdsMinLengthInputValidation = this.egdsMinLengthInputValidation;
            int iHashCode5 = (iHashCode4 + (egdsMinLengthInputValidation == null ? 0 : egdsMinLengthInputValidation.hashCode())) * 31;
            PaymentCardNumberLuhnValidation paymentCardNumberLuhnValidation = this.paymentCardNumberLuhnValidation;
            int iHashCode6 = (iHashCode5 + (paymentCardNumberLuhnValidation == null ? 0 : paymentCardNumberLuhnValidation.hashCode())) * 31;
            PaymentAllowedBrandValidation paymentAllowedBrandValidation = this.paymentAllowedBrandValidation;
            return iHashCode6 + (paymentAllowedBrandValidation != null ? paymentAllowedBrandValidation.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Validation(__typename=" + this.__typename + ", egdsRegexInputValidation=" + this.egdsRegexInputValidation + ", egdsRequiredInputValidation=" + this.egdsRequiredInputValidation + ", egdsMaxLengthInputValidation=" + this.egdsMaxLengthInputValidation + ", egdsMinLengthInputValidation=" + this.egdsMinLengthInputValidation + ", paymentCardNumberLuhnValidation=" + this.paymentCardNumberLuhnValidation + ", paymentAllowedBrandValidation=" + this.paymentAllowedBrandValidation + ")";
        }
    }

    public EgdsTextInputField(String str, String str2, String str3, String str4, @NotNull String label, LeftIcon leftIcon, String str5, boolean z14, Boolean bool, RightIcon rightIcon, String str6, List<Validation> list) {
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
        this.value = str6;
        this.validations = list;
    }

    /* renamed from: a, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    /* renamed from: b, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: d, reason: from getter */
    public final LeftIcon getLeftIcon() {
        return this.leftIcon;
    }

    /* renamed from: e, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsTextInputField)) {
            return false;
        }
        EgdsTextInputField egdsTextInputField = (EgdsTextInputField) other;
        return Intrinsics.m123810e(this.autofill, egdsTextInputField.autofill) && Intrinsics.m123810e(this.egdsElementId, egdsTextInputField.egdsElementId) && Intrinsics.m123810e(this.errorMessage, egdsTextInputField.errorMessage) && Intrinsics.m123810e(this.instructions, egdsTextInputField.instructions) && Intrinsics.m123810e(this.label, egdsTextInputField.label) && Intrinsics.m123810e(this.leftIcon, egdsTextInputField.leftIcon) && Intrinsics.m123810e(this.placeholder, egdsTextInputField.placeholder) && this.readOnly == egdsTextInputField.readOnly && Intrinsics.m123810e(this.required, egdsTextInputField.required) && Intrinsics.m123810e(this.rightIcon, egdsTextInputField.rightIcon) && Intrinsics.m123810e(this.value, egdsTextInputField.value) && Intrinsics.m123810e(this.validations, egdsTextInputField.validations);
    }

    /* renamed from: f, reason: from getter */
    public final Boolean getRequired() {
        return this.required;
    }

    /* renamed from: g */
    public final List<Validation> m243670g() {
        return this.validations;
    }

    /* renamed from: h, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        boolean z14 = this.readOnly;
        int i14 = z14;
        if (z14 != 0) {
            i14 = 1;
        }
        int i15 = (iHashCode6 + i14) * 31;
        Boolean bool = this.required;
        int iHashCode7 = (i15 + (bool == null ? 0 : bool.hashCode())) * 31;
        RightIcon rightIcon = this.rightIcon;
        int iHashCode8 = (iHashCode7 + (rightIcon == null ? 0 : rightIcon.hashCode())) * 31;
        String str6 = this.value;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<Validation> list = this.validations;
        return iHashCode9 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsTextInputField(autofill=" + this.autofill + ", egdsElementId=" + this.egdsElementId + ", errorMessage=" + this.errorMessage + ", instructions=" + this.instructions + ", label=" + this.label + ", leftIcon=" + this.leftIcon + ", placeholder=" + this.placeholder + ", readOnly=" + this.readOnly + ", required=" + this.required + ", rightIcon=" + this.rightIcon + ", value=" + this.value + ", validations=" + this.validations + ")";
    }
}
