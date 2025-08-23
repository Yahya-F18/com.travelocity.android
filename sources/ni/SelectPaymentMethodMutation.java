package ni;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.SelectPaymentMethodRequestInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p478oi.C57516k;
import p478oi.C57519n;
import p513pi.PaymentCheckoutIdentifier;
import p576ri.C65471c;
import qa.InterfaceC62145g;

/* compiled from: SelectPaymentMethodMutation.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005,-&.)B!\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+¨\u0006/"}, m122960d2 = {"Lni/c;", "Lma/q0;", "Lni/c$c;", "Lma/w0;", "Lmd0/u40;", "context", "Lmd0/i93;", "selectPaymentMethodRequestInput", "<init>", "(Lma/w0;Lmd0/i93;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Lmd0/i93;", "()Lmd0/i93;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ni.c, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SelectPaymentMethodMutation implements InterfaceC46494q0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f218343d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ContextInput> context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final SelectPaymentMethodRequestInput selectPaymentMethodRequestInput;

    /* compiled from: SelectPaymentMethodMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lni/c$a;", "", "", "__typename", "Lpi/w1;", "paymentCheckoutIdentifier", "<init>", "(Ljava/lang/String;Lpi/w1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpi/w1;", "()Lpi/w1;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ni.c$a, reason: from toString */
    public static final /* data */ class CheckoutIdentifier {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PaymentCheckoutIdentifier paymentCheckoutIdentifier;

        public CheckoutIdentifier(@NotNull String __typename, @NotNull PaymentCheckoutIdentifier paymentCheckoutIdentifier) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(paymentCheckoutIdentifier, "paymentCheckoutIdentifier");
            this.__typename = __typename;
            this.paymentCheckoutIdentifier = paymentCheckoutIdentifier;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PaymentCheckoutIdentifier getPaymentCheckoutIdentifier() {
            return this.paymentCheckoutIdentifier;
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
            if (!(other instanceof CheckoutIdentifier)) {
                return false;
            }
            CheckoutIdentifier checkoutIdentifier = (CheckoutIdentifier) other;
            return Intrinsics.m123810e(this.__typename, checkoutIdentifier.__typename) && Intrinsics.m123810e(this.paymentCheckoutIdentifier, checkoutIdentifier.paymentCheckoutIdentifier);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.paymentCheckoutIdentifier.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckoutIdentifier(__typename=" + this.__typename + ", paymentCheckoutIdentifier=" + this.paymentCheckoutIdentifier + ")";
        }
    }

    /* compiled from: SelectPaymentMethodMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lni/c$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ni.c$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m171671a() {
            return "mutation selectPaymentMethod($context: ContextInput, $selectPaymentMethodRequestInput: SelectPaymentMethodRequestInput!) { selectPaymentMethod(context: $context, selectPaymentMethodRequest: $selectPaymentMethodRequestInput) { checkoutIdentifier { __typename ...paymentCheckoutIdentifier } paymentCheckoutElement { __typename ...paymentCheckoutElement } } }  fragment paymentCheckoutIdentifier on PaymentCheckoutIdentifier { sessionId sessionToken }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment paymentTypeLogo on PaymentTypeLogo { icon { __typename ...icon } mark { __typename ...mark } paymentMethod size }  fragment paymentInstrumentElement on PaymentInstrument { elementId fopId logo { __typename ...paymentTypeLogo } fopText { text } isDefault state isExpired isStoredCard component paymentMethod paymentMethodUrn viewType paymentInstrumentType storedCardConfig { paymentType postalCode storedPaymentInstrumentId } }  fragment paymentInstrumentContainer on PaymentInstrumentContainer { title instruments { __typename ...paymentInstrumentElement } }  fragment paymentFOPSelector on PaymentFOPSelector { bottomPopoverTitle label selectOptions { __typename ...paymentInstrumentContainer } }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment }  fragment egdsTextInputFieldFragment on EGDSTextInputField { autofill egdsElementId errorMessage instructions label leftIcon { __typename ...icon } placeholder readOnly required rightIcon { __typename ...icon } validations { __typename ...egdsInputValidation } value }  fragment paymentCardDetailsNameField on PaymentCardDetailsNameField { content { __typename ...egdsTextInputFieldFragment } }  fragment paymentEgdsRegexInputValidation on EGDSRegexInputValidation { errorMessage pattern }  fragment paymentEgdsRequiredInputValidation on EGDSRequiredInputValidation { errorMessage }  fragment paymentEgdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { errorMessage maxLength }  fragment paymentEgdsMinLengthInputValidation on EGDSMinLengthInputValidation { errorMessage minLength }  fragment paymentCardNumberLuhnValidation on PaymentCardNumberLuhnValidation { errorMessage }  fragment paymentAllowedBrandValidation on PaymentAllowedBrandValidation { allowedValues errorMessage }  fragment paymentsTextInputField on EGDSTextInputField { autofill egdsElementId errorMessage instructions label leftIcon { __typename ...icon } placeholder readOnly required rightIcon { __typename ...icon } validations { __typename ...paymentEgdsRegexInputValidation ...paymentEgdsRequiredInputValidation ...paymentEgdsMaxLengthInputValidation ...paymentEgdsMinLengthInputValidation ...paymentCardNumberLuhnValidation ...paymentAllowedBrandValidation } value }  fragment paymentCardTypePattern on PaymentCardTypePattern { regex pattern }  fragment paymentCardFormatPatterns on PaymentCardFormatPatterns { patterns { __typename ...paymentCardTypePattern } default }  fragment paymentCardConfiguration on PaymentCardConfiguration { maxLength pattern cardPatterns { __typename ...paymentCardFormatPatterns } }  fragment paymentCardDetailsNumberField on PaymentCardDetailsNumberField { content { __typename ...paymentsTextInputField } cardConfig { __typename ...paymentCardConfiguration } }  fragment paymentInputTextField on PaymentInputTextField { content { __typename ...egdsTextInputFieldFragment } }  fragment paymentTitledImageDialogContent on PaymentTitledImageDialogContent { identifier imageContent { description url } textContent }  fragment paymentDialogElement on PaymentDialogElement { identifier content { __typename ...paymentTitledImageDialogContent } buttons { text type } }  fragment paymentIconDialog on PaymentIconDialog { icon { __typename ...icon } dialog { __typename ...paymentDialogElement } }  fragment paymentCardDetailsCVVField on PaymentCardDetailsCVVField { content { __typename ...paymentsTextInputField } interactiveIcon { __typename ...paymentIconDialog } }  fragment paymentConfigurationInfo on PaymentConfigurationInfo { entryUrn key }  fragment paymentCardDetailsBillingZipCodeField on PaymentCardDetailsBillingZipCodeField { content { __typename ...egdsTextInputFieldFragment } configurationInfo { __typename ...paymentConfigurationInfo } }  fragment storedInstrumentBillingZipCodeField on StoredInstrumentBillingZipCodeField { configurationInfo { __typename ...paymentConfigurationInfo } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment clientSideIncludeURLsAnalytics on ClientSideAnalytics { __typename ...clientSideAnalytics urls }  fragment egdsBasicCheckBox on EGDSBasicCheckBox { name checkboxLabel: label { text } egdsElementId description state enabled errorMessage value checkboxRequired: required checkedAnalytics { __typename ...clientSideIncludeURLsAnalytics } uncheckedAnalytics { __typename ...clientSideIncludeURLsAnalytics } }  fragment paymentCheckboxField on PaymentCheckboxField { content { __typename ...egdsBasicCheckBox } }  fragment paymentCommonField on PaymentDetailsUIElement { __typename ...paymentCardDetailsNameField ...paymentCardDetailsNumberField ...paymentInputTextField ...paymentCardDetailsCVVField ...paymentCardDetailsBillingZipCodeField ...storedInstrumentBillingZipCodeField ...paymentCheckboxField }  fragment paymentEvenColumnsField on PaymentEvenColumnsField { components { __typename ...paymentCommonField } }  fragment paymentCardDetailsTokenizationField on PaymentCardDetailsTokenizationField { accessTokenForCardTokenization cardTokenizationServiceURI }  fragment paymentAffirmDetailsMessageCard on PaymentAffirmDetailsMessageCard { content { egdsElementId primary secondaries } }  fragment paymentInstrumentMessagingCard on PaymentInstrumentMessagingCard { content { egdsElementId primary secondaries } }  fragment paymentInstrumentView on PaymentInstrumentView { components { __typename ...paymentCommonField ...paymentEvenColumnsField ...paymentCardDetailsTokenizationField ...paymentAffirmDetailsMessageCard ...paymentInstrumentMessagingCard } label required viewType }  fragment paymentCreditCardDetails on PaymentCreditCardDetails { title components { __typename ...paymentCommonField ...paymentEvenColumnsField ...paymentCardDetailsTokenizationField } views { __typename ...paymentInstrumentView } }  fragment itemDetails on ItemDetails { display_name item_image_url item_url qty sku unit_price }  fragment merchantDetails on MerchantDetails { name public_api_key use_vcn }  fragment metadata on Metadata { entity_name mode }  fragment affirmCheckoutDetails on AffirmCheckoutDetails { currency items { __typename ...itemDetails } merchant { __typename ...merchantDetails } metadata { __typename ...metadata } total }  fragment paymentAffirmDetails on PaymentAffirmDetails { title checkoutDetails { __typename ...affirmCheckoutDetails } views { __typename ...paymentInstrumentView } }  fragment paymentPaypalDetails on PaymentPayPalDetails { title redirectUrl views { __typename ...paymentInstrumentView } }  fragment payPalPaymentSubMethodAttribute on PayPalPaymentSubMethodAttribute { amount currency enablePayPalAppSwitch intent userAction paymentSubMethodUrn }  fragment braintreePaymentAttribute on BraintreePaymentAttribute { clientToken deepLinkFallbackUrl returnUrl paymentSubMethodAttribute { __typename ...payPalPaymentSubMethodAttribute } }  fragment paymentBraintreeDetails on PaymentBraintreeDetails { title views { __typename ...paymentInstrumentView } paymentMethodAttribute { __typename ...braintreePaymentAttribute } }  fragment paymentFopModuleDetail on PaymentFopModuleDetail { fopSpecificDetails { __typename ...paymentCreditCardDetails ...paymentAffirmDetails ...paymentPaypalDetails ...paymentBraintreeDetails } }  fragment paymentCheckoutElement on PaymentCheckoutElement { fopModule { __typename ...paymentFOPSelector ...paymentFopModuleDetail } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SelectPaymentMethodMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lni/c$c;", "Lma/q0$a;", "Lni/c$e;", "selectPaymentMethod", "<init>", "(Lni/c$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lni/c$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lni/c$e;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ni.c$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SelectPaymentMethod selectPaymentMethod;

        public Data(@NotNull SelectPaymentMethod selectPaymentMethod) {
            Intrinsics.checkNotNullParameter(selectPaymentMethod, "selectPaymentMethod");
            this.selectPaymentMethod = selectPaymentMethod;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SelectPaymentMethod getSelectPaymentMethod() {
            return this.selectPaymentMethod;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.selectPaymentMethod, ((Data) other).selectPaymentMethod);
        }

        public int hashCode() {
            return this.selectPaymentMethod.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(selectPaymentMethod=" + this.selectPaymentMethod + ")";
        }
    }

    /* compiled from: SelectPaymentMethodMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lni/c$d;", "", "", "__typename", "Lpi/t1;", "paymentCheckoutElement", "<init>", "(Ljava/lang/String;Lpi/t1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpi/t1;", "()Lpi/t1;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ni.c$d, reason: from toString */
    public static final /* data */ class PaymentCheckoutElement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p513pi.PaymentCheckoutElement paymentCheckoutElement;

        public PaymentCheckoutElement(@NotNull String __typename, @NotNull p513pi.PaymentCheckoutElement paymentCheckoutElement) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(paymentCheckoutElement, "paymentCheckoutElement");
            this.__typename = __typename;
            this.paymentCheckoutElement = paymentCheckoutElement;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p513pi.PaymentCheckoutElement getPaymentCheckoutElement() {
            return this.paymentCheckoutElement;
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
            if (!(other instanceof PaymentCheckoutElement)) {
                return false;
            }
            PaymentCheckoutElement paymentCheckoutElement = (PaymentCheckoutElement) other;
            return Intrinsics.m123810e(this.__typename, paymentCheckoutElement.__typename) && Intrinsics.m123810e(this.paymentCheckoutElement, paymentCheckoutElement.paymentCheckoutElement);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.paymentCheckoutElement.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentCheckoutElement(__typename=" + this.__typename + ", paymentCheckoutElement=" + this.paymentCheckoutElement + ")";
        }
    }

    /* compiled from: SelectPaymentMethodMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lni/c$e;", "", "Lni/c$a;", "checkoutIdentifier", "Lni/c$d;", "paymentCheckoutElement", "<init>", "(Lni/c$a;Lni/c$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lni/c$a;", "()Lni/c$a;", "b", "Lni/c$d;", "()Lni/c$d;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ni.c$e, reason: from toString */
    public static final /* data */ class SelectPaymentMethod {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final CheckoutIdentifier checkoutIdentifier;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PaymentCheckoutElement paymentCheckoutElement;

        public SelectPaymentMethod(CheckoutIdentifier checkoutIdentifier, PaymentCheckoutElement paymentCheckoutElement) {
            this.checkoutIdentifier = checkoutIdentifier;
            this.paymentCheckoutElement = paymentCheckoutElement;
        }

        /* renamed from: a, reason: from getter */
        public final CheckoutIdentifier getCheckoutIdentifier() {
            return this.checkoutIdentifier;
        }

        /* renamed from: b, reason: from getter */
        public final PaymentCheckoutElement getPaymentCheckoutElement() {
            return this.paymentCheckoutElement;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SelectPaymentMethod)) {
                return false;
            }
            SelectPaymentMethod selectPaymentMethod = (SelectPaymentMethod) other;
            return Intrinsics.m123810e(this.checkoutIdentifier, selectPaymentMethod.checkoutIdentifier) && Intrinsics.m123810e(this.paymentCheckoutElement, selectPaymentMethod.paymentCheckoutElement);
        }

        public int hashCode() {
            CheckoutIdentifier checkoutIdentifier = this.checkoutIdentifier;
            int iHashCode = (checkoutIdentifier == null ? 0 : checkoutIdentifier.hashCode()) * 31;
            PaymentCheckoutElement paymentCheckoutElement = this.paymentCheckoutElement;
            return iHashCode + (paymentCheckoutElement != null ? paymentCheckoutElement.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SelectPaymentMethod(checkoutIdentifier=" + this.checkoutIdentifier + ", paymentCheckoutElement=" + this.paymentCheckoutElement + ")";
        }
    }

    public SelectPaymentMethodMutation(@NotNull AbstractC46506w0<ContextInput> context, @NotNull SelectPaymentMethodRequestInput selectPaymentMethodRequestInput) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selectPaymentMethodRequestInput, "selectPaymentMethodRequestInput");
        this.context = context;
        this.selectPaymentMethodRequestInput = selectPaymentMethodRequestInput;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<ContextInput> m171667a() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C57516k.f228590a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final SelectPaymentMethodRequestInput getSelectPaymentMethodRequestInput() {
        return this.selectPaymentMethodRequestInput;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m171671a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectPaymentMethodMutation)) {
            return false;
        }
        SelectPaymentMethodMutation selectPaymentMethodMutation = (SelectPaymentMethodMutation) other;
        return Intrinsics.m123810e(this.context, selectPaymentMethodMutation.context) && Intrinsics.m123810e(this.selectPaymentMethodRequestInput, selectPaymentMethodMutation.selectPaymentMethodRequestInput);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.selectPaymentMethodRequestInput.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "e8f2582ba5013f2b3c6179af9546fbeb5ede4f9a13fae84f0c7367c2e991b6a3";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "selectPaymentMethod";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C65471c.f262399a.m204804a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C57519n.f228599a.m179687a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SelectPaymentMethodMutation(context=" + this.context + ", selectPaymentMethodRequestInput=" + this.selectPaymentMethodRequestInput + ")";
    }
}
