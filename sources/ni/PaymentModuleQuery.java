package ni;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p478oi.C57511f;
import p478oi.C57514i;
import p513pi.PaymentCheckoutElement;
import p513pi.PaymentCheckoutIdentifier;
import p513pi.PaymentConfidenceNotes;
import p513pi.PaymentHeaderContainerFragment;
import p513pi.PaymentModuleMetaData;
import p513pi.PaymentNoCPMView;
import p513pi.PaymentOptionsLogoList;
import p513pi.PaymentTitle;
import p513pi.PaymentTravelerNotification;
import p576ri.C65470b;
import qa.InterfaceC62145g;

/* compiled from: PaymentModuleQuery.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006,-%+.'B!\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b%\u0010*¨\u0006/"}, m122960d2 = {"Lni/b;", "Lma/y0;", "Lni/b$d;", "Lma/w0;", "", "sessionId", "Lmd0/u40;", "context", "<init>", "(Lma/w0;Lmd0/u40;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "b", "()Lma/w0;", "Lmd0/u40;", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ni.b, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PaymentModuleQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f218323d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> sessionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: PaymentModuleQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lni/b$a;", "", "", "__typename", "Lpi/w1;", "paymentCheckoutIdentifier", "<init>", "(Ljava/lang/String;Lpi/w1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpi/w1;", "()Lpi/w1;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ni.b$a, reason: from toString */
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

    /* compiled from: PaymentModuleQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lni/b$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ni.b$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m171652a() {
            return "query PaymentModule($sessionId: String, $context: ContextInput!) { paymentModule(sessionId: $sessionId, context: $context) { checkoutIdentifier { __typename ...paymentCheckoutIdentifier } components { __typename ...paymentTitle ...paymentConfidenceNotes ...paymentOptionsLogoList ...paymentCheckoutElement ...paymentNoCPMView ...paymentTravelerNotification ...paymentHeaderContainerFragment } metaData { __typename ...paymentModuleMetaData } } }  fragment paymentCheckoutIdentifier on PaymentCheckoutIdentifier { sessionId sessionToken }  fragment paymentTitle on PaymentTitle { title }  fragment paymentConfidenceNotes on PaymentConfidenceNotes { confidenceNotes { description } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment paymentTypeLogo on PaymentTypeLogo { icon { __typename ...icon } mark { __typename ...mark } paymentMethod size }  fragment paymentOptionsLogoList on PaymentOptionsLogoList { paymentLogos { __typename ...paymentTypeLogo } }  fragment paymentInstrumentElement on PaymentInstrument { elementId fopId logo { __typename ...paymentTypeLogo } fopText { text } isDefault state isExpired isStoredCard component paymentMethod paymentMethodUrn viewType paymentInstrumentType storedCardConfig { paymentType postalCode storedPaymentInstrumentId } }  fragment paymentInstrumentContainer on PaymentInstrumentContainer { title instruments { __typename ...paymentInstrumentElement } }  fragment paymentFOPSelector on PaymentFOPSelector { bottomPopoverTitle label selectOptions { __typename ...paymentInstrumentContainer } }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment }  fragment egdsTextInputFieldFragment on EGDSTextInputField { autofill egdsElementId errorMessage instructions label leftIcon { __typename ...icon } placeholder readOnly required rightIcon { __typename ...icon } validations { __typename ...egdsInputValidation } value }  fragment paymentCardDetailsNameField on PaymentCardDetailsNameField { content { __typename ...egdsTextInputFieldFragment } }  fragment paymentEgdsRegexInputValidation on EGDSRegexInputValidation { errorMessage pattern }  fragment paymentEgdsRequiredInputValidation on EGDSRequiredInputValidation { errorMessage }  fragment paymentEgdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { errorMessage maxLength }  fragment paymentEgdsMinLengthInputValidation on EGDSMinLengthInputValidation { errorMessage minLength }  fragment paymentCardNumberLuhnValidation on PaymentCardNumberLuhnValidation { errorMessage }  fragment paymentAllowedBrandValidation on PaymentAllowedBrandValidation { allowedValues errorMessage }  fragment paymentsTextInputField on EGDSTextInputField { autofill egdsElementId errorMessage instructions label leftIcon { __typename ...icon } placeholder readOnly required rightIcon { __typename ...icon } validations { __typename ...paymentEgdsRegexInputValidation ...paymentEgdsRequiredInputValidation ...paymentEgdsMaxLengthInputValidation ...paymentEgdsMinLengthInputValidation ...paymentCardNumberLuhnValidation ...paymentAllowedBrandValidation } value }  fragment paymentCardTypePattern on PaymentCardTypePattern { regex pattern }  fragment paymentCardFormatPatterns on PaymentCardFormatPatterns { patterns { __typename ...paymentCardTypePattern } default }  fragment paymentCardConfiguration on PaymentCardConfiguration { maxLength pattern cardPatterns { __typename ...paymentCardFormatPatterns } }  fragment paymentCardDetailsNumberField on PaymentCardDetailsNumberField { content { __typename ...paymentsTextInputField } cardConfig { __typename ...paymentCardConfiguration } }  fragment paymentInputTextField on PaymentInputTextField { content { __typename ...egdsTextInputFieldFragment } }  fragment paymentTitledImageDialogContent on PaymentTitledImageDialogContent { identifier imageContent { description url } textContent }  fragment paymentDialogElement on PaymentDialogElement { identifier content { __typename ...paymentTitledImageDialogContent } buttons { text type } }  fragment paymentIconDialog on PaymentIconDialog { icon { __typename ...icon } dialog { __typename ...paymentDialogElement } }  fragment paymentCardDetailsCVVField on PaymentCardDetailsCVVField { content { __typename ...paymentsTextInputField } interactiveIcon { __typename ...paymentIconDialog } }  fragment paymentConfigurationInfo on PaymentConfigurationInfo { entryUrn key }  fragment paymentCardDetailsBillingZipCodeField on PaymentCardDetailsBillingZipCodeField { content { __typename ...egdsTextInputFieldFragment } configurationInfo { __typename ...paymentConfigurationInfo } }  fragment storedInstrumentBillingZipCodeField on StoredInstrumentBillingZipCodeField { configurationInfo { __typename ...paymentConfigurationInfo } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment clientSideIncludeURLsAnalytics on ClientSideAnalytics { __typename ...clientSideAnalytics urls }  fragment egdsBasicCheckBox on EGDSBasicCheckBox { name checkboxLabel: label { text } egdsElementId description state enabled errorMessage value checkboxRequired: required checkedAnalytics { __typename ...clientSideIncludeURLsAnalytics } uncheckedAnalytics { __typename ...clientSideIncludeURLsAnalytics } }  fragment paymentCheckboxField on PaymentCheckboxField { content { __typename ...egdsBasicCheckBox } }  fragment paymentCommonField on PaymentDetailsUIElement { __typename ...paymentCardDetailsNameField ...paymentCardDetailsNumberField ...paymentInputTextField ...paymentCardDetailsCVVField ...paymentCardDetailsBillingZipCodeField ...storedInstrumentBillingZipCodeField ...paymentCheckboxField }  fragment paymentEvenColumnsField on PaymentEvenColumnsField { components { __typename ...paymentCommonField } }  fragment paymentCardDetailsTokenizationField on PaymentCardDetailsTokenizationField { accessTokenForCardTokenization cardTokenizationServiceURI }  fragment paymentAffirmDetailsMessageCard on PaymentAffirmDetailsMessageCard { content { egdsElementId primary secondaries } }  fragment paymentInstrumentMessagingCard on PaymentInstrumentMessagingCard { content { egdsElementId primary secondaries } }  fragment paymentInstrumentView on PaymentInstrumentView { components { __typename ...paymentCommonField ...paymentEvenColumnsField ...paymentCardDetailsTokenizationField ...paymentAffirmDetailsMessageCard ...paymentInstrumentMessagingCard } label required viewType }  fragment paymentCreditCardDetails on PaymentCreditCardDetails { title components { __typename ...paymentCommonField ...paymentEvenColumnsField ...paymentCardDetailsTokenizationField } views { __typename ...paymentInstrumentView } }  fragment itemDetails on ItemDetails { display_name item_image_url item_url qty sku unit_price }  fragment merchantDetails on MerchantDetails { name public_api_key use_vcn }  fragment metadata on Metadata { entity_name mode }  fragment affirmCheckoutDetails on AffirmCheckoutDetails { currency items { __typename ...itemDetails } merchant { __typename ...merchantDetails } metadata { __typename ...metadata } total }  fragment paymentAffirmDetails on PaymentAffirmDetails { title checkoutDetails { __typename ...affirmCheckoutDetails } views { __typename ...paymentInstrumentView } }  fragment paymentPaypalDetails on PaymentPayPalDetails { title redirectUrl views { __typename ...paymentInstrumentView } }  fragment payPalPaymentSubMethodAttribute on PayPalPaymentSubMethodAttribute { amount currency enablePayPalAppSwitch intent userAction paymentSubMethodUrn }  fragment braintreePaymentAttribute on BraintreePaymentAttribute { clientToken deepLinkFallbackUrl returnUrl paymentSubMethodAttribute { __typename ...payPalPaymentSubMethodAttribute } }  fragment paymentBraintreeDetails on PaymentBraintreeDetails { title views { __typename ...paymentInstrumentView } paymentMethodAttribute { __typename ...braintreePaymentAttribute } }  fragment paymentFopModuleDetail on PaymentFopModuleDetail { fopSpecificDetails { __typename ...paymentCreditCardDetails ...paymentAffirmDetails ...paymentPaypalDetails ...paymentBraintreeDetails } }  fragment paymentCheckoutElement on PaymentCheckoutElement { fopModule { __typename ...paymentFOPSelector ...paymentFopModuleDetail } }  fragment paymentNoCPMView on PaymentNoCPMView { noView }  fragment paymentNotificationMessage on PaymentNotificationMessage { messageIdentifier }  fragment paymentNotificationContext on PaymentNotificationContext { notificationModuleName messages { __typename ...paymentNotificationMessage } }  fragment paymentTravelerNotification on PaymentTravelerNotification { notificationLocation context { __typename ...paymentNotificationContext } }  fragment ImageFragment on Image { aspectRatio description url }  fragment paymentBackgroundBadgeFragment on PaymentBackgroundBadge { smallViewPortImage { __typename ...ImageFragment } largeViewPortImage { __typename ...ImageFragment } }  fragment paymentHeaderContainerFragment on PaymentHeaderContainer { paymentTitle { __typename ...paymentTitle } paymentConfidenceNotes { __typename ...paymentConfidenceNotes } paymentBackgroundBadge { __typename ...paymentBackgroundBadgeFragment } }  fragment paymentMetaInfoParameters on PaymentMetaInfoParameters { cardOnFile hasStoredCards insuranceDueNow paymentPayType }  fragment paymentModuleMetaData on PaymentModuleMetaData { countryCode paymentParameters { __typename ...paymentMetaInfoParameters } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PaymentModuleQuery.kt */
    @Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b \u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b\u001d\u0010,R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\"\u0010-\u001a\u0004\b'\u0010.R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u001f\u00102\u001a\u0004\b$\u00103¨\u00064"}, m122960d2 = {"Lni/b$c;", "", "", "__typename", "Lpi/y4;", "paymentTitle", "Lpi/a2;", "paymentConfidenceNotes", "Lpi/q4;", "paymentOptionsLogoList", "Lpi/t1;", "paymentCheckoutElement", "Lpi/j4;", "paymentNoCPMView", "Lpi/d5;", "paymentTravelerNotification", "Lpi/e3;", "paymentHeaderContainerFragment", "<init>", "(Ljava/lang/String;Lpi/y4;Lpi/a2;Lpi/q4;Lpi/t1;Lpi/j4;Lpi/d5;Lpi/e3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "h", "b", "Lpi/y4;", PhoneLaunchActivity.TAG, "()Lpi/y4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lpi/a2;", "()Lpi/a2;", "d", "Lpi/q4;", "e", "()Lpi/q4;", "Lpi/t1;", "()Lpi/t1;", "Lpi/j4;", "()Lpi/j4;", "g", "Lpi/d5;", "()Lpi/d5;", "Lpi/e3;", "()Lpi/e3;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ni.b$c, reason: from toString */
    public static final /* data */ class Component {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PaymentTitle paymentTitle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PaymentConfidenceNotes paymentConfidenceNotes;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PaymentOptionsLogoList paymentOptionsLogoList;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final PaymentCheckoutElement paymentCheckoutElement;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final PaymentNoCPMView paymentNoCPMView;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final PaymentTravelerNotification paymentTravelerNotification;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final PaymentHeaderContainerFragment paymentHeaderContainerFragment;

        public Component(@NotNull String __typename, PaymentTitle paymentTitle, PaymentConfidenceNotes paymentConfidenceNotes, PaymentOptionsLogoList paymentOptionsLogoList, PaymentCheckoutElement paymentCheckoutElement, PaymentNoCPMView paymentNoCPMView, PaymentTravelerNotification paymentTravelerNotification, PaymentHeaderContainerFragment paymentHeaderContainerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.paymentTitle = paymentTitle;
            this.paymentConfidenceNotes = paymentConfidenceNotes;
            this.paymentOptionsLogoList = paymentOptionsLogoList;
            this.paymentCheckoutElement = paymentCheckoutElement;
            this.paymentNoCPMView = paymentNoCPMView;
            this.paymentTravelerNotification = paymentTravelerNotification;
            this.paymentHeaderContainerFragment = paymentHeaderContainerFragment;
        }

        /* renamed from: a, reason: from getter */
        public final PaymentCheckoutElement getPaymentCheckoutElement() {
            return this.paymentCheckoutElement;
        }

        /* renamed from: b, reason: from getter */
        public final PaymentConfidenceNotes getPaymentConfidenceNotes() {
            return this.paymentConfidenceNotes;
        }

        /* renamed from: c, reason: from getter */
        public final PaymentHeaderContainerFragment getPaymentHeaderContainerFragment() {
            return this.paymentHeaderContainerFragment;
        }

        /* renamed from: d, reason: from getter */
        public final PaymentNoCPMView getPaymentNoCPMView() {
            return this.paymentNoCPMView;
        }

        /* renamed from: e, reason: from getter */
        public final PaymentOptionsLogoList getPaymentOptionsLogoList() {
            return this.paymentOptionsLogoList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Component)) {
                return false;
            }
            Component component = (Component) other;
            return Intrinsics.m123810e(this.__typename, component.__typename) && Intrinsics.m123810e(this.paymentTitle, component.paymentTitle) && Intrinsics.m123810e(this.paymentConfidenceNotes, component.paymentConfidenceNotes) && Intrinsics.m123810e(this.paymentOptionsLogoList, component.paymentOptionsLogoList) && Intrinsics.m123810e(this.paymentCheckoutElement, component.paymentCheckoutElement) && Intrinsics.m123810e(this.paymentNoCPMView, component.paymentNoCPMView) && Intrinsics.m123810e(this.paymentTravelerNotification, component.paymentTravelerNotification) && Intrinsics.m123810e(this.paymentHeaderContainerFragment, component.paymentHeaderContainerFragment);
        }

        /* renamed from: f, reason: from getter */
        public final PaymentTitle getPaymentTitle() {
            return this.paymentTitle;
        }

        /* renamed from: g, reason: from getter */
        public final PaymentTravelerNotification getPaymentTravelerNotification() {
            return this.paymentTravelerNotification;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PaymentTitle paymentTitle = this.paymentTitle;
            int iHashCode2 = (iHashCode + (paymentTitle == null ? 0 : paymentTitle.hashCode())) * 31;
            PaymentConfidenceNotes paymentConfidenceNotes = this.paymentConfidenceNotes;
            int iHashCode3 = (iHashCode2 + (paymentConfidenceNotes == null ? 0 : paymentConfidenceNotes.hashCode())) * 31;
            PaymentOptionsLogoList paymentOptionsLogoList = this.paymentOptionsLogoList;
            int iHashCode4 = (iHashCode3 + (paymentOptionsLogoList == null ? 0 : paymentOptionsLogoList.hashCode())) * 31;
            PaymentCheckoutElement paymentCheckoutElement = this.paymentCheckoutElement;
            int iHashCode5 = (iHashCode4 + (paymentCheckoutElement == null ? 0 : paymentCheckoutElement.hashCode())) * 31;
            PaymentNoCPMView paymentNoCPMView = this.paymentNoCPMView;
            int iHashCode6 = (iHashCode5 + (paymentNoCPMView == null ? 0 : paymentNoCPMView.hashCode())) * 31;
            PaymentTravelerNotification paymentTravelerNotification = this.paymentTravelerNotification;
            int iHashCode7 = (iHashCode6 + (paymentTravelerNotification == null ? 0 : paymentTravelerNotification.hashCode())) * 31;
            PaymentHeaderContainerFragment paymentHeaderContainerFragment = this.paymentHeaderContainerFragment;
            return iHashCode7 + (paymentHeaderContainerFragment != null ? paymentHeaderContainerFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Component(__typename=" + this.__typename + ", paymentTitle=" + this.paymentTitle + ", paymentConfidenceNotes=" + this.paymentConfidenceNotes + ", paymentOptionsLogoList=" + this.paymentOptionsLogoList + ", paymentCheckoutElement=" + this.paymentCheckoutElement + ", paymentNoCPMView=" + this.paymentNoCPMView + ", paymentTravelerNotification=" + this.paymentTravelerNotification + ", paymentHeaderContainerFragment=" + this.paymentHeaderContainerFragment + ")";
        }
    }

    /* compiled from: PaymentModuleQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lni/b$d;", "Lma/y0$a;", "Lni/b$f;", "paymentModule", "<init>", "(Lni/b$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lni/b$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lni/b$f;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ni.b$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PaymentModule paymentModule;

        public Data(@NotNull PaymentModule paymentModule) {
            Intrinsics.checkNotNullParameter(paymentModule, "paymentModule");
            this.paymentModule = paymentModule;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PaymentModule getPaymentModule() {
            return this.paymentModule;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.paymentModule, ((Data) other).paymentModule);
        }

        public int hashCode() {
            return this.paymentModule.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(paymentModule=" + this.paymentModule + ")";
        }
    }

    /* compiled from: PaymentModuleQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lni/b$e;", "", "", "__typename", "Lpi/g4;", "paymentModuleMetaData", "<init>", "(Ljava/lang/String;Lpi/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpi/g4;", "()Lpi/g4;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ni.b$e, reason: from toString */
    public static final /* data */ class MetaData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PaymentModuleMetaData paymentModuleMetaData;

        public MetaData(@NotNull String __typename, @NotNull PaymentModuleMetaData paymentModuleMetaData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(paymentModuleMetaData, "paymentModuleMetaData");
            this.__typename = __typename;
            this.paymentModuleMetaData = paymentModuleMetaData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PaymentModuleMetaData getPaymentModuleMetaData() {
            return this.paymentModuleMetaData;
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
            if (!(other instanceof MetaData)) {
                return false;
            }
            MetaData metaData = (MetaData) other;
            return Intrinsics.m123810e(this.__typename, metaData.__typename) && Intrinsics.m123810e(this.paymentModuleMetaData, metaData.paymentModuleMetaData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.paymentModuleMetaData.hashCode();
        }

        @NotNull
        public String toString() {
            return "MetaData(__typename=" + this.__typename + ", paymentModuleMetaData=" + this.paymentModuleMetaData + ")";
        }
    }

    /* compiled from: PaymentModuleQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lni/b$f;", "", "Lni/b$a;", "checkoutIdentifier", "", "Lni/b$c;", "components", "Lni/b$e;", "metaData", "<init>", "(Lni/b$a;Ljava/util/List;Lni/b$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lni/b$a;", "()Lni/b$a;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lni/b$e;", "()Lni/b$e;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ni.b$f, reason: from toString */
    public static final /* data */ class PaymentModule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CheckoutIdentifier checkoutIdentifier;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Component> components;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final MetaData metaData;

        public PaymentModule(@NotNull CheckoutIdentifier checkoutIdentifier, @NotNull List<Component> components, @NotNull MetaData metaData) {
            Intrinsics.checkNotNullParameter(checkoutIdentifier, "checkoutIdentifier");
            Intrinsics.checkNotNullParameter(components, "components");
            Intrinsics.checkNotNullParameter(metaData, "metaData");
            this.checkoutIdentifier = checkoutIdentifier;
            this.components = components;
            this.metaData = metaData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CheckoutIdentifier getCheckoutIdentifier() {
            return this.checkoutIdentifier;
        }

        @NotNull
        /* renamed from: b */
        public final List<Component> m171665b() {
            return this.components;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final MetaData getMetaData() {
            return this.metaData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentModule)) {
                return false;
            }
            PaymentModule paymentModule = (PaymentModule) other;
            return Intrinsics.m123810e(this.checkoutIdentifier, paymentModule.checkoutIdentifier) && Intrinsics.m123810e(this.components, paymentModule.components) && Intrinsics.m123810e(this.metaData, paymentModule.metaData);
        }

        public int hashCode() {
            return (((this.checkoutIdentifier.hashCode() * 31) + this.components.hashCode()) * 31) + this.metaData.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentModule(checkoutIdentifier=" + this.checkoutIdentifier + ", components=" + this.components + ", metaData=" + this.metaData + ")";
        }
    }

    public PaymentModuleQuery(@NotNull AbstractC46506w0<String> sessionId, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.sessionId = sessionId;
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C57511f.f228577a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m171649b() {
        return this.sessionId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m171652a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentModuleQuery)) {
            return false;
        }
        PaymentModuleQuery paymentModuleQuery = (PaymentModuleQuery) other;
        return Intrinsics.m123810e(this.sessionId, paymentModuleQuery.sessionId) && Intrinsics.m123810e(this.context, paymentModuleQuery.context);
    }

    public int hashCode() {
        return (this.sessionId.hashCode() * 31) + this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "6996421b382c7715d792bd0fe495b974b72f110003b25910fba9b88467f9dfab";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PaymentModule";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C65470b.f262392a.m204803a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C57514i.f228586a.m179678a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PaymentModuleQuery(sessionId=" + this.sessionId + ", context=" + this.context + ")";
    }
}
