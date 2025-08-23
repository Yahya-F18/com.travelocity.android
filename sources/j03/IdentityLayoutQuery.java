package j03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import k03.C38587g;
import k03.C38589i;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import o03.IdentityResponse;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import w03.C78662c;
import x03.C81313j3;
import x03.ContextInput;
import x03.EnumC81293f3;
import x03.EnumC81306i1;
import x03.IdentityClientInfoInput;

/* compiled from: IdentityLayoutQuery.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0086\b\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003,.2B_\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b$\u0010\u0012J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020\u00192\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b,\u00101R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00101R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00058\u0006¢\u0006\f\n\u0004\b7\u00100\u001a\u0004\b5\u00101R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00058\u0006¢\u0006\f\n\u0004\b6\u00100\u001a\u0004\b7\u00101¨\u00069"}, m122960d2 = {"Lj03/c;", "Lma/y0;", "Lj03/c$b;", "Lx03/i;", "context", "Lma/w0;", "Lx03/d1;", "clientInfo", "Lx03/i1;", "layout", "Lx03/f3;", "pageLocation", "", "migrationContext", "migrationStepIdentifier", "<init>", "(Lx03/i;Lma/w0;Lx03/i1;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx03/i;", "b", "()Lx03/i;", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lx03/i1;", "()Lx03/i1;", "d", PhoneLaunchActivity.TAG, "e", "g", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: j03.c, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class IdentityLayoutQuery implements InterfaceC46510y0<Data> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<IdentityClientInfoInput> clientInfo;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC81306i1 layout;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC81293f3> pageLocation;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> migrationContext;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> migrationStepIdentifier;

    /* compiled from: IdentityLayoutQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lj03/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: j03.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m107317a() {
            return "query IdentityLayoutQuery($context: ContextInput!, $clientInfo: IdentityClientInfoInput, $layout: IdentityLayout!, $pageLocation: PageLocation, $migrationContext: String, $migrationStepIdentifier: String) { identityLayout(context: $context, identityClientInfo: $clientInfo, layout: $layout, pageLocation: $pageLocation, migrationContext: $migrationContext, migrationStepIdentifier: $migrationStepIdentifier) { __typename ...identityResponse } }  fragment clientSideAnalytics on ClientSideAnalytics { __typename referrerId linkName }  fragment sessionAction on IdentitySessionAction { session { name value domain expires httpOnly maxAge path secure } accessibility analytics { __typename ...clientSideAnalytics } }  fragment identityCSRFAtoAction on IdentityCsrfWidgetAction { __typename type token inputKeys }  fragment identityCaptchaSafetyNetAndroidWidgetAction on IdentityCaptchaSafetyNetAndroidWidgetAction { __typename type siteKey inputKeys }  fragment identityCaptchaArkoseMobileAppWidgetAction on IdentityCaptchaArkoseMobileAppWidgetAction { __typename type publicKey inputKeys }  fragment identityTrustWidgetAction on IdentityTrustWidgetAction { __typename type inputKeys }  fragment identityDeviceCheckWidgetAction on IdentityDeviceCheckWidgetAction { __typename type inputKeys }  fragment identityATOWidgetAction on IdentityAccountTakeOverWidgetAction { __typename ...identityCSRFAtoAction ...identityCaptchaSafetyNetAndroidWidgetAction ...identityCaptchaArkoseMobileAppWidgetAction ...identityTrustWidgetAction ...identityDeviceCheckWidgetAction }  fragment identityRequestInputPair on IdentityRequestInputPair { __typename key value }  fragment identitySaveCredentialsInputIdsMapping on IdentitySaveCredentialsInputIdsMapping { userName password }  fragment identityAnalyticsImpressionEvent on IdentityAnalyticsImpressionEvent { eventName eventVersion payload }  fragment identityAnalyticsInteractionEvent on IdentityAnalyticsInteractionEvent { eventName eventVersion payload }  fragment identityAnalyticsOutcomeEvent on IdentityAnalyticsOutcomeEvent { eventName eventVersion payload }  fragment identitySubmitAction on IdentitySubmitAction { accessibility analytics { __typename ...clientSideAnalytics } context atoActions { __typename ...identityATOWidgetAction } inputIds migrationContext requestInputPairList { __typename ...identityRequestInputPair } saveCredentialsInputIds { __typename ...identitySaveCredentialsInputIdsMapping } retrieveAtoLayout clickStreamAnalytics { __typename ...identityAnalyticsImpressionEvent ...identityAnalyticsInteractionEvent ...identityAnalyticsOutcomeEvent } }  fragment clientSideImpressionAnalytics on ClientSideImpressionEventAnalytics { __typename referrerId linkName }  fragment identitySignInInputIdsMapping on IdentitySignInInputIdsMapping { userName password }  fragment identityOneTapSelection on IdentityOneTapSelection { emailInputId googleSocialButtonId submitAction { __typename ...identitySubmitAction } submitButtonId clientSideImpressionEventAnalytics { __typename ...clientSideImpressionAnalytics } cancelAnalytics { __typename ...clientSideAnalytics } inputIdsMapping { __typename ...identitySignInInputIdsMapping } clientFailureAnalytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { __typename description id token withBackground size title theme }  fragment tertiaryButton on UITertiaryButton { __typename accessibility disabled egdsElementId icon { __typename ...icon } primary }  fragment toolbarAction on UIToolbarActions { __typename primary { __typename ...tertiaryButton } secondaries { __typename ...tertiaryButton } }  fragment blockProperties on IdentityBasicBlockProperties { alignment topSpace bottomSpace internalSpace hidden enabled }  fragment heading on EGDSHeading { egdsElementId headingType text }  fragment dismissAction on EGDSDismissAction { __typename label accessibility analytics { __typename ...clientSideAnalytics } }  fragment errorStandardMessageCard on EGDSStandardMessagingCard { __typename egdsElementId heading graphic { __typename ...icon } dismiss { __typename ...dismissAction } }  fragment requiredInputValidation on EGDSRequiredInputValidation { errorMessage }  fragment regexInputValidation on EGDSRegexInputValidation { errorMessage pattern }  fragment minLengthInputValidation on EGDSMinLengthInputValidation { errorMessage minLength }  fragment maxLengthInputValidation on EGDSMaxLengthInputValidation { errorMessage maxLength }  fragment forbiddenInputsValidation on IdentityForbiddenInputsValidation { errorMessage inputIds }  fragment regexCustomValidation on IdentityRegexCustomValidation { title pattern errorMessage successAccessibilityMessage }  fragment commonWordsValidation on IdentityCommonWordsValidation { errorMessage }  fragment validations on EGDSInputValidation { __typename ...requiredInputValidation ...regexInputValidation ...minLengthInputValidation ...maxLengthInputValidation ...forbiddenInputsValidation ...regexCustomValidation ...commonWordsValidation }  fragment emailInput on EGDSEmailInputField { egdsElementId placeholder stringLabel: label instructions value autofill validations { __typename ...validations } readOnly }  fragment passwordInput on EGDSPasswordInputField { egdsElementId placeholder stringLabel: label instructions value passwordVisible autofill validations { __typename ...validations } }  fragment stateField on IdentityValidationState { strengthIndicator validationSum stateAccessibilityMessage }  fragment progressBarField on IdentityProgressBar { title states { __typename ...stateField } }  fragment validationsListItems on IdentityValidationList { title icon validations { __typename ...validations } }  fragment passwordStrengthInput on IdentityPasswordStrengthComponent { passwordInput { __typename ...passwordInput } progressBar { __typename ...progressBarField } includeValidationsList { __typename ...validationsListItems } excludeValidationsList { __typename ...validationsListItems } defaultAccessibilityMessage errorAccessibilityMessage }  fragment textInput on EGDSTextInputField { egdsElementId placeholder stringLabel: label instructions value autofill validations { __typename ...validations } }  fragment plainText on EGDSPlainText { text }  fragment linkAction on UILinkAction { target resource { value } accessibility analytics { __typename ...clientSideAnalytics } }  fragment link on EGDSInlineLink { text size action { __typename ...linkAction } }  fragment spannableText on EGDSSpannableText { egdsElementId text contents { __typename ...plainText ...link } }  fragment checkBox on EGDSBasicCheckBox { egdsElementId name state enabled required egdsTextLabel: label { __typename ...plainText ...spannableText } checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment primaryButton on UIPrimaryButton { primary icon { id token } analytics { __typename ...clientSideAnalytics } }  fragment noErrorRule on IdentityNoErrorRule { __typename elements }  fragment visibilityRule on IdentityVisibilityRule { __typename initialVisibility elements }  fragment availabilityRule on IdentityAvailabilityRule { __typename elements initialAvailability }  fragment clickStreamAnalytics on IdentityAnalyticsEvent { __typename ...identityAnalyticsImpressionEvent ...identityAnalyticsInteractionEvent ...identityAnalyticsOutcomeEvent }  fragment identityOtherOptionsSignInAction on IdentityOtherOptionsSignInAction { analytics { __typename ...clientSideAnalytics } accessibility redirectionLayout interactionAnalytics { __typename ...clickStreamAnalytics } analyticsPayloadType }  fragment identityLegalPopupAction on IdentityLegalPopupAction { analytics { __typename ...clientSideAnalytics } accessibility }  fragment identityButton on IdentityButton { egdsElementId element { __typename ...primaryButton ...tertiaryButton } rules { __typename ...noErrorRule ...visibilityRule ...availabilityRule } action { __typename ...identitySubmitAction ...identityOtherOptionsSignInAction ...identityLegalPopupAction } }  fragment mark on Mark { __typename id description token }  fragment identitySubmitPreAction on IdentitySubmitPreAction { showLegalPopup }  fragment identitySocialSubmitAction on IdentitySocialSubmitAction { __typename socialType nonce inputIds accessibility analytics { __typename ...clientSideAnalytics } cancelAnalytics { __typename ...clientSideAnalytics } submitAnalytics { __typename ...clientSideAnalytics } clientFailureAnalytics { __typename ...clientSideAnalytics } atoActions { __typename ...identityATOWidgetAction } context requestInputPairList { __typename ...identityRequestInputPair } retrieveAtoLayout clickStreamAnalytics { __typename ...identityAnalyticsImpressionEvent ...identityAnalyticsInteractionEvent ...identityAnalyticsOutcomeEvent } preAction { __typename ...identitySubmitPreAction } popupShownAnalytics { __typename ...clientSideAnalytics } analyticsPayloadType }  fragment identitySocialSignInInputIdsMapping on IdentitySocialSignInInputIdsMapping { firstName lastName }  fragment identitySocialButton on IdentitySocialButton { __typename label egdsElementId mark { __typename ...mark } action { __typename ...identitySocialSubmitAction } inputIdsMapping { __typename ...identitySocialSignInInputIdsMapping } type }  fragment consentNestedCheckBox on IdentityConsentNestedCheckBox { __typename selectAllCheckbox { __typename ...checkBox } subCheckboxes { __typename ...checkBox } validationRules { __typename ...requiredInputValidation } }  fragment standardLink on EGDSStandardLink { text size disabled egdsElementId iconPosition action { __typename ...linkAction } icon { __typename ...icon } }  fragment identityTraderInfoComponent on IdentityTraderInfoComponent { contents heading }  fragment identityTraderInfoAction on IdentityTraderInfoAction { actionResponse { __typename ...identityTraderInfoComponent } analytics { __typename ...clientSideAnalytics } }  fragment identityTraderInfoLink on IdentityTraderInfoLink { label action { __typename ...identityTraderInfoAction } }  fragment identityInfoLinkComponent on IdentityInfoLinkComponent { contactUs { __typename ...standardLink } traderInformation { __typename ...identityTraderInfoLink } deleteData { __typename ...standardLink } }  fragment identityImg on Image { aspectRatio description thumbnailClickAnalytics { __typename ...clientSideAnalytics } url }  fragment uiToolBar on UIToolbar { __typename actions { __typename ...toolbarAction } }  fragment identityImage on IdentityImage { __typename image { __typename ...identityImg } overlayToolbar { __typename ...uiToolBar } analyticsPayloadType overlayToolbarAnalytics { __typename ...clickStreamAnalytics } }  fragment uiAction on UIAction { accessibility analytics { __typename ...clientSideAnalytics } }  fragment uiTertiaryButton on UITertiaryButton { accessibility action { __typename ...uiAction } analytics { __typename ...clientSideAnalytics } disabled icon { __typename ...icon } primary }  fragment identityResendButton on IdentityResendButton { action { __typename ...identitySubmitAction } buttonElement { __typename ...uiTertiaryButton } egdsElementId maxTimerInSeconds infoText timerText }  fragment egdsNumberInputField on EGDSNumberInputField { __typename egdsElementId errorMessage instructions max min placeholder readOnly stringLabelNullable: label step validations { __typename ...validations } value }  fragment identityText on IdentityText { egdsElementId plainText: text { __typename ...plainText } }  fragment identityImageGallery on IdentityImageGallery { brandLogoLockup { __typename ...mark } markTokenList placement }  fragment egdsToast on EGDSToast { egdsElementId text }  fragment identityLegalConsentNestedCheckBox on IdentityLegalConsentNestedCheckBox { egdsElementId rootCheckBox { __typename ...checkBox } subCheckboxes { __typename ...checkBox } validationRules { __typename ...requiredInputValidation } }  fragment EGDSSheetTypePerViewSize on EGDSSheetTypePerViewSize { sheetType viewSize }  fragment EGDSSheet on EGDSSheet { sheetTypes { __typename ...EGDSSheetTypePerViewSize } }  fragment identitySpannableTextField on IdentitySpannableTextField { text { __typename ...spannableText } interactionAnalytics { __typename ...clickStreamAnalytics } }  fragment identityLegalConsentPopupComponent on IdentityLegalConsentPopupComponent { egdsElementId consentCheckBox { __typename ...identityLegalConsentNestedCheckBox } continueButton { __typename ...identityButton } cancelButton { __typename ...identityButton } egdsSheet { __typename ...EGDSSheet } regulationInformationText { __typename ...identityText } termsAndConditionsText { __typename ...identitySpannableTextField } }  fragment basicBlock on IdentityBasicBlock { egdsElementId properties { __typename ...blockProperties } elements { __typename ...heading ...errorStandardMessageCard ...emailInput ...passwordInput ...passwordStrengthInput ...textInput ...checkBox ...spannableText ...identityButton ...identitySocialButton ...consentNestedCheckBox ...identityInfoLinkComponent ...identityImage ...identityResendButton ...egdsNumberInputField ...identityText ...standardLink ...identityImageGallery ...egdsToast ...identityLegalConsentPopupComponent } }  fragment section on IdentityLayoutSection { blocks { __typename ...basicBlock } layoutSpace { leftSpace rightSpace bottomSpace maxWidth } }  fragment identitySingleColumnComponentLayout on IdentitySingleColumnComponentLayout { egdsElementId identityOneTapSelection { __typename ...identityOneTapSelection } toolbar { actions { __typename ...toolbarAction } } top { __typename ...section } main { __typename ...section } popupLayoutSection { __typename ...section } }  fragment identitySuccessComponentLayout on IdentitySuccessComponentLayout { __typename primary secondary icon { __typename ...icon } }  fragment layout on IdentityComponentLayout { __typename ...identitySingleColumnComponentLayout ...identitySuccessComponentLayout }  fragment identityComponentLayout on IdentityComponentLayout { __typename ...layout }  fragment travelerProfile on Profile { tuid expUserId firstName middleName lastName emailAddress }  fragment tierMaintenanceAndProgressCriteria on TierMaintenanceAndProgressCriteria { __typename hotelNights tierName }  fragment travelerLoyaltyAmount on LoyaltyAmount { __typename amount currencyCode formattedPrice }  fragment travelerLoyaltyMembershipInfo on LoyaltyMembershipInfo { bookingCurrency currentLoyaltyTierCredits { __typename ...tierMaintenanceAndProgressCriteria } enrolledInRewardsDate isAllowedToShopWithPoints loyaltyMembershipActive loyaltyMonetaryValue { __typename ...travelerLoyaltyAmount } loyaltyPointsAvailable loyaltyPointsPending membershipTierName tierProgressionCredit { __typename ...tierMaintenanceAndProgressCriteria } isUserOneKey }  fragment migrationFlowContext on MigrationFlowContext { email flowIdentifier flowScenario }  fragment identitySuccessResponse on IdentitySuccessResponse { identitySessionAction { __typename ...sessionAction } identityComponentLayout { __typename ...identityComponentLayout } clientSideImpressionEventAnalytics { __typename ...clientSideImpressionAnalytics } identityRedirectAction { __typename ...linkAction } identitySuccessType identityLoginScenario profile { __typename ...travelerProfile } loyaltyMembershipInfo { __typename ...travelerLoyaltyMembershipInfo } analytics { __typename ...clickStreamAnalytics } flowContext { __typename ...migrationFlowContext } analyticsPayloadType isNumberCollectionEnabled }  fragment errorFieldSummary on IdentityUpdateErrorSummary { blockId elementId errorText heading }  fragment identityErrorResponse on IdentityErrorResponse { updateAction { actionForElement action { __typename ...identitySubmitAction } } errorFields { __typename ...errorFieldSummary } clientSideImpressionEventAnalytics { __typename ...clientSideImpressionAnalytics } }  fragment identityResendPasscodeSubmitResponse on IdentityResendPasscodeSubmitResponse { __typename }  fragment identityRetrieveATOResponse on IdentityRetrieveATOResponse { status atoActions { __typename ...identityATOWidgetAction } }  fragment identityResponse on IdentityResponse { __typename ...identitySuccessResponse ...identityErrorResponse ...identityResendPasscodeSubmitResponse ...identityRetrieveATOResponse }";
        }

        public Companion() {
        }
    }

    /* compiled from: IdentityLayoutQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lj03/c$b;", "Lma/y0$a;", "Lj03/c$c;", "identityLayout", "<init>", "(Lj03/c$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lj03/c$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lj03/c$c;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: j03.c$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityLayout identityLayout;

        public Data(@NotNull IdentityLayout identityLayout) {
            Intrinsics.checkNotNullParameter(identityLayout, "identityLayout");
            this.identityLayout = identityLayout;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityLayout getIdentityLayout() {
            return this.identityLayout;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.identityLayout, ((Data) other).identityLayout);
        }

        public int hashCode() {
            return this.identityLayout.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(identityLayout=" + this.identityLayout + ")";
        }
    }

    /* compiled from: IdentityLayoutQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj03/c$c;", "", "", "__typename", "Lo03/f4;", "identityResponse", "<init>", "(Ljava/lang/String;Lo03/f4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/f4;", "()Lo03/f4;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: j03.c$c, reason: from toString */
    public static final /* data */ class IdentityLayout {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityResponse identityResponse;

        public IdentityLayout(@NotNull String __typename, @NotNull IdentityResponse identityResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityResponse, "identityResponse");
            this.__typename = __typename;
            this.identityResponse = identityResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityResponse getIdentityResponse() {
            return this.identityResponse;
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
            if (!(other instanceof IdentityLayout)) {
                return false;
            }
            IdentityLayout identityLayout = (IdentityLayout) other;
            return Intrinsics.m123810e(this.__typename, identityLayout.__typename) && Intrinsics.m123810e(this.identityResponse, identityLayout.identityResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "IdentityLayout(__typename=" + this.__typename + ", identityResponse=" + this.identityResponse + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IdentityLayoutQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<IdentityClientInfoInput> clientInfo, @NotNull EnumC81306i1 layout, @NotNull AbstractC46506w0<? extends EnumC81293f3> pageLocation, @NotNull AbstractC46506w0<String> migrationContext, @NotNull AbstractC46506w0<String> migrationStepIdentifier) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientInfo, "clientInfo");
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(migrationContext, "migrationContext");
        Intrinsics.checkNotNullParameter(migrationStepIdentifier, "migrationStepIdentifier");
        this.context = context;
        this.clientInfo = clientInfo;
        this.layout = layout;
        this.pageLocation = pageLocation;
        this.migrationContext = migrationContext;
        this.migrationStepIdentifier = migrationStepIdentifier;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<IdentityClientInfoInput> m107311a() {
        return this.clientInfo;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C38587g.f149229a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC81306i1 getLayout() {
        return this.layout;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m107314d() {
        return this.migrationContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m107317a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m107315e() {
        return this.migrationStepIdentifier;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityLayoutQuery)) {
            return false;
        }
        IdentityLayoutQuery identityLayoutQuery = (IdentityLayoutQuery) other;
        return Intrinsics.m123810e(this.context, identityLayoutQuery.context) && Intrinsics.m123810e(this.clientInfo, identityLayoutQuery.clientInfo) && this.layout == identityLayoutQuery.layout && Intrinsics.m123810e(this.pageLocation, identityLayoutQuery.pageLocation) && Intrinsics.m123810e(this.migrationContext, identityLayoutQuery.migrationContext) && Intrinsics.m123810e(this.migrationStepIdentifier, identityLayoutQuery.migrationStepIdentifier);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<EnumC81293f3> m107316f() {
        return this.pageLocation;
    }

    public int hashCode() {
        return (((((((((this.context.hashCode() * 31) + this.clientInfo.hashCode()) * 31) + this.layout.hashCode()) * 31) + this.pageLocation.hashCode()) * 31) + this.migrationContext.hashCode()) * 31) + this.migrationStepIdentifier.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "bf01f974ca0275c9836e959de3ad277eeb159a176271b7db036892084b7c3b39";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "IdentityLayoutQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", C81313j3.INSTANCE.m257135a()).m146486e(C78662c.f322318a.m247015a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C38589i.f149233a.m115448a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "IdentityLayoutQuery(context=" + this.context + ", clientInfo=" + this.clientInfo + ", layout=" + this.layout + ", pageLocation=" + this.pageLocation + ", migrationContext=" + this.migrationContext + ", migrationStepIdentifier=" + this.migrationStepIdentifier + ")";
    }

    public /* synthetic */ IdentityLayoutQuery(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, EnumC81306i1 enumC81306i1, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, enumC81306i1, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04);
    }
}
