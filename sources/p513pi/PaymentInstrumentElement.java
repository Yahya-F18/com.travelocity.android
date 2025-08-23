package p513pi;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.lq2;
import md0.mp2;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentInstrumentElement.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001:\u0003$:&B\u0087\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010)R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\"\u0010,R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b8\u00105\u001a\u0004\b9\u00107R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010#\u001a\u0004\b:\u0010\u001aR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b6\u0010;\u001a\u0004\b*\u0010<R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b9\u0010#\u001a\u0004\b-\u0010\u001aR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b=\u0010#\u001a\u0004\b8\u0010\u001aR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b>\u0010#\u001a\u0004\b'\u0010\u001aR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b4\u0010A¨\u0006B"}, m122960d2 = {"Lpi/t3;", "Lma/m0;", "", "elementId", "fopId", "Lpi/t3$b;", "logo", "Lpi/t3$a;", "fopText", "", "isDefault", "Lmd0/lq2;", "state", "isExpired", "isStoredCard", CarsTestingTags.CHECKBOX_COMPONENT, "Lmd0/mp2;", "paymentMethod", "paymentMethodUrn", "viewType", "paymentInstrumentType", "Lpi/t3$c;", "storedCardConfig", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lpi/t3$b;Lpi/t3$a;ZLmd0/lq2;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lmd0/mp2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lpi/t3$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Lpi/t3$b;", "()Lpi/t3$b;", "g", "Lpi/t3$a;", "()Lpi/t3$a;", "h", "Z", "l", "()Z", "i", "Lmd0/lq2;", "()Lmd0/lq2;", "j", "Ljava/lang/Boolean;", "m", "()Ljava/lang/Boolean;", "k", "n", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/mp2;", "()Lmd0/mp2;", "o", "p", "q", "Lpi/t3$c;", "()Lpi/t3$c;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.t3, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PaymentInstrumentElement implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String elementId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fopId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Logo logo;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final FopText fopText;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean isDefault;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final lq2 state;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Boolean isExpired;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Boolean isStoredCard;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String component;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final mp2 paymentMethod;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final String paymentMethodUrn;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final String viewType;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final String paymentInstrumentType;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final StoredCardConfig storedCardConfig;

    /* compiled from: PaymentInstrumentElement.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lpi/t3$a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.t3$a, reason: from toString */
    public static final /* data */ class FopText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public FopText(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FopText) && Intrinsics.m123810e(this.text, ((FopText) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "FopText(text=" + this.text + ")";
        }
    }

    /* compiled from: PaymentInstrumentElement.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpi/t3$b;", "", "", "__typename", "Lpi/g5;", "paymentTypeLogo", "<init>", "(Ljava/lang/String;Lpi/g5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpi/g5;", "()Lpi/g5;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.t3$b, reason: from toString */
    public static final /* data */ class Logo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PaymentTypeLogo paymentTypeLogo;

        public Logo(@NotNull String __typename, @NotNull PaymentTypeLogo paymentTypeLogo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(paymentTypeLogo, "paymentTypeLogo");
            this.__typename = __typename;
            this.paymentTypeLogo = paymentTypeLogo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PaymentTypeLogo getPaymentTypeLogo() {
            return this.paymentTypeLogo;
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
            if (!(other instanceof Logo)) {
                return false;
            }
            Logo logo = (Logo) other;
            return Intrinsics.m123810e(this.__typename, logo.__typename) && Intrinsics.m123810e(this.paymentTypeLogo, logo.paymentTypeLogo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.paymentTypeLogo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Logo(__typename=" + this.__typename + ", paymentTypeLogo=" + this.paymentTypeLogo + ")";
        }
    }

    /* compiled from: PaymentInstrumentElement.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lpi/t3$c;", "", "", Constants.HOTEL_FILTER_PAYMENT_TYPE_KEY, "postalCode", "storedPaymentInstrumentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.t3$c, reason: from toString */
    public static final /* data */ class StoredCardConfig {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String paymentType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String postalCode;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String storedPaymentInstrumentId;

        public StoredCardConfig(String str, String str2, @NotNull String storedPaymentInstrumentId) {
            Intrinsics.checkNotNullParameter(storedPaymentInstrumentId, "storedPaymentInstrumentId");
            this.paymentType = str;
            this.postalCode = str2;
            this.storedPaymentInstrumentId = storedPaymentInstrumentId;
        }

        /* renamed from: a, reason: from getter */
        public final String getPaymentType() {
            return this.paymentType;
        }

        /* renamed from: b, reason: from getter */
        public final String getPostalCode() {
            return this.postalCode;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getStoredPaymentInstrumentId() {
            return this.storedPaymentInstrumentId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StoredCardConfig)) {
                return false;
            }
            StoredCardConfig storedCardConfig = (StoredCardConfig) other;
            return Intrinsics.m123810e(this.paymentType, storedCardConfig.paymentType) && Intrinsics.m123810e(this.postalCode, storedCardConfig.postalCode) && Intrinsics.m123810e(this.storedPaymentInstrumentId, storedCardConfig.storedPaymentInstrumentId);
        }

        public int hashCode() {
            String str = this.paymentType;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.postalCode;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.storedPaymentInstrumentId.hashCode();
        }

        @NotNull
        public String toString() {
            return "StoredCardConfig(paymentType=" + this.paymentType + ", postalCode=" + this.postalCode + ", storedPaymentInstrumentId=" + this.storedPaymentInstrumentId + ")";
        }
    }

    public PaymentInstrumentElement(String str, @NotNull String fopId, @NotNull Logo logo, @NotNull FopText fopText, boolean z14, @NotNull lq2 state, Boolean bool, Boolean bool2, @NotNull String component, mp2 mp2Var, String str2, String str3, String str4, StoredCardConfig storedCardConfig) {
        Intrinsics.checkNotNullParameter(fopId, "fopId");
        Intrinsics.checkNotNullParameter(logo, "logo");
        Intrinsics.checkNotNullParameter(fopText, "fopText");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(component, "component");
        this.elementId = str;
        this.fopId = fopId;
        this.logo = logo;
        this.fopText = fopText;
        this.isDefault = z14;
        this.state = state;
        this.isExpired = bool;
        this.isStoredCard = bool2;
        this.component = component;
        this.paymentMethod = mp2Var;
        this.paymentMethodUrn = str2;
        this.viewType = str3;
        this.paymentInstrumentType = str4;
        this.storedCardConfig = storedCardConfig;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getComponent() {
        return this.component;
    }

    /* renamed from: b, reason: from getter */
    public final String getElementId() {
        return this.elementId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getFopId() {
        return this.fopId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final FopText getFopText() {
        return this.fopText;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Logo getLogo() {
        return this.logo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentInstrumentElement)) {
            return false;
        }
        PaymentInstrumentElement paymentInstrumentElement = (PaymentInstrumentElement) other;
        return Intrinsics.m123810e(this.elementId, paymentInstrumentElement.elementId) && Intrinsics.m123810e(this.fopId, paymentInstrumentElement.fopId) && Intrinsics.m123810e(this.logo, paymentInstrumentElement.logo) && Intrinsics.m123810e(this.fopText, paymentInstrumentElement.fopText) && this.isDefault == paymentInstrumentElement.isDefault && this.state == paymentInstrumentElement.state && Intrinsics.m123810e(this.isExpired, paymentInstrumentElement.isExpired) && Intrinsics.m123810e(this.isStoredCard, paymentInstrumentElement.isStoredCard) && Intrinsics.m123810e(this.component, paymentInstrumentElement.component) && this.paymentMethod == paymentInstrumentElement.paymentMethod && Intrinsics.m123810e(this.paymentMethodUrn, paymentInstrumentElement.paymentMethodUrn) && Intrinsics.m123810e(this.viewType, paymentInstrumentElement.viewType) && Intrinsics.m123810e(this.paymentInstrumentType, paymentInstrumentElement.paymentInstrumentType) && Intrinsics.m123810e(this.storedCardConfig, paymentInstrumentElement.storedCardConfig);
    }

    /* renamed from: f, reason: from getter */
    public final String getPaymentInstrumentType() {
        return this.paymentInstrumentType;
    }

    /* renamed from: g, reason: from getter */
    public final mp2 getPaymentMethod() {
        return this.paymentMethod;
    }

    /* renamed from: h, reason: from getter */
    public final String getPaymentMethodUrn() {
        return this.paymentMethodUrn;
    }

    public int hashCode() {
        String str = this.elementId;
        int iHashCode = (((((((((((str == null ? 0 : str.hashCode()) * 31) + this.fopId.hashCode()) * 31) + this.logo.hashCode()) * 31) + this.fopText.hashCode()) * 31) + Boolean.hashCode(this.isDefault)) * 31) + this.state.hashCode()) * 31;
        Boolean bool = this.isExpired;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isStoredCard;
        int iHashCode3 = (((iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + this.component.hashCode()) * 31;
        mp2 mp2Var = this.paymentMethod;
        int iHashCode4 = (iHashCode3 + (mp2Var == null ? 0 : mp2Var.hashCode())) * 31;
        String str2 = this.paymentMethodUrn;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.viewType;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.paymentInstrumentType;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        StoredCardConfig storedCardConfig = this.storedCardConfig;
        return iHashCode7 + (storedCardConfig != null ? storedCardConfig.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final lq2 getState() {
        return this.state;
    }

    /* renamed from: j, reason: from getter */
    public final StoredCardConfig getStoredCardConfig() {
        return this.storedCardConfig;
    }

    /* renamed from: k, reason: from getter */
    public final String getViewType() {
        return this.viewType;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getIsDefault() {
        return this.isDefault;
    }

    /* renamed from: m, reason: from getter */
    public final Boolean getIsExpired() {
        return this.isExpired;
    }

    /* renamed from: n, reason: from getter */
    public final Boolean getIsStoredCard() {
        return this.isStoredCard;
    }

    @NotNull
    public String toString() {
        return "PaymentInstrumentElement(elementId=" + this.elementId + ", fopId=" + this.fopId + ", logo=" + this.logo + ", fopText=" + this.fopText + ", isDefault=" + this.isDefault + ", state=" + this.state + ", isExpired=" + this.isExpired + ", isStoredCard=" + this.isStoredCard + ", component=" + this.component + ", paymentMethod=" + this.paymentMethod + ", paymentMethodUrn=" + this.paymentMethodUrn + ", viewType=" + this.viewType + ", paymentInstrumentType=" + this.paymentInstrumentType + ", storedCardConfig=" + this.storedCardConfig + ")";
    }
}
