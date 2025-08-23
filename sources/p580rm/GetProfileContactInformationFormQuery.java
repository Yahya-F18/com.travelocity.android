package p580rm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p675vm.C78035c;
import qa.InterfaceC62145g;
import sm.C69321i;
import sm.C69326l;
import tm.UniversalProfileContactInformationForm;
import tm.UniversalProfileSignInComponent;

/* compiled from: GetProfileContactInformationFormQuery.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004+1.(B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100¨\u00062"}, m122960d2 = {"Lrm/c;", "Lma/y0;", "Lrm/c$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/nt4;", "universalProfileClientInfo", "Lmd0/qu4;", "universalProfileContext", "<init>", "(Lmd0/u40;Lma/w0;Lmd0/qu4;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/qu4;", "()Lmd0/qu4;", "d", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rm.c, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class GetProfileContactInformationFormQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f263737e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<UniversalProfileClientInfoInput> universalProfileClientInfo;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileContextInput universalProfileContext;

    /* compiled from: GetProfileContactInformationFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lrm/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rm.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m205946a() {
            return "query GetProfileContactInformationForm($context: ContextInput!, $universalProfileClientInfo: UniversalProfileClientInfoInput, $universalProfileContext: UniversalProfileContextInput!) { universalProfile(context: $context, universalProfileClientInfo: $universalProfileClientInfo) { travelerInformationForm(universalProfileContext: $universalProfileContext) { __typename ...universalProfileContactInformationForm ...universalProfileSignInComponent } } }  fragment universalProfileHeading on UniversalProfileHeading { description subtitle title }  fragment universalProfileContentHeading on UniversalProfileContentHeading { description subtitle title }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsBasicOption on EGDSBasicOption { label selected value changeAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicSelect on EGDSBasicSelect { egdsElementId disabled errorMessage icon { __typename ...iconFragment } label options { __typename ...egdsBasicOption } readOnly clickAnalytics { __typename ...clientSideAnalytics } }  fragment universalProfileRegexValidationRule on UniversalProfileRegexValidationRule { regex }  fragment universalProfileIntegerRangeValidationRule on UniversalProfileIntegerRangeValidationRule { max min }  fragment universalProfileAgeRangeValidationRule on UniversalProfileAgeRangeValidationRule { max min }  fragment universalProfileDependsOnCriteria on UniversalProfileDependsOnCriteria { dependantFieldId field regex }  fragment universalProfileDependsOnValidationRule on UniversalProfileDependsOnValidationRule { errorMessage fieldIdentifier required criteria { __typename ...universalProfileDependsOnCriteria } }  fragment universalProfileValidationRule on UniversalProfileValidationRule { __typename errorMessage ... on UniversalProfileRegexValidationRule { __typename ...universalProfileRegexValidationRule } ... on UniversalProfileIntegerRangeValidationRule { __typename ...universalProfileIntegerRangeValidationRule } ... on UniversalProfileAgeRangeValidationRule { __typename ...universalProfileAgeRangeValidationRule } ... on UniversalProfileDependsOnValidationRule { __typename ...universalProfileDependsOnValidationRule } }  fragment universalProfileAnalyticEvent on UniversalProfileAnalyticEvent { eventName eventVersion payload }  fragment universalProfileBasicSelect on UniversalProfileBasicSelect { input { __typename ...egdsBasicSelect } validation { __typename ...universalProfileValidationRule } inputAnalytics { __typename ...universalProfileAnalyticEvent } universalProfileIdentifier }  fragment egdsNumberInputField on EGDSNumberInputField { errorMessage label value required max min placeholder }  fragment universalProfileInteractionAnalyticEvent on UniversalProfileInteractionAnalyticEvent { __typename eventName eventVersion payload subType }  fragment universalProfileNumberInputField on UniversalProfileNumberInputField { input { __typename ...egdsNumberInputField } validation { __typename ...universalProfileValidationRule } inputAnalytics { __typename ...universalProfileInteractionAnalyticEvent } universalProfileIdentifier }  fragment clientSideIncludeURLsAnalytics on ClientSideAnalytics { __typename ...clientSideAnalytics urls }  fragment egdsBasicCheckBox on EGDSBasicCheckBox { name checkboxLabel: label { text } egdsElementId description state enabled errorMessage value checkboxRequired: required checkedAnalytics { __typename ...clientSideIncludeURLsAnalytics } uncheckedAnalytics { __typename ...clientSideIncludeURLsAnalytics } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment universalProfileCheckboxAnalyticEvent on UniversalProfileCheckboxAnalyticEvent { eventName eventVersion payload subType }  fragment universalProfileBasicCheckBox on UniversalProfileBasicCheckBox { input { __typename ...egdsBasicCheckBox } validation { __typename ...universalProfileValidationRule } analytics { __typename ...clickStreamEventFragment } inputAnalytics { __typename ...universalProfileCheckboxAnalyticEvent } }  fragment universalProfilePhoneField on UniversalProfilePhoneField { heading { __typename ...universalProfileContentHeading } countryCode { __typename ...universalProfileBasicSelect } number { __typename ...universalProfileNumberInputField } smsInfo { __typename ...universalProfileBasicCheckBox } universalProfileIdentifier }  fragment universalProfileAdditionalTravelerViewAction on UniversalProfileAdditionalTravelerViewAction { redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileRedirectAction on UniversalProfileRedirectAction { link: redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileUpdatePhoneAction on UniversalProfileUpdatePhoneAction { analytics { __typename ...universalProfileInteractionAnalyticEvent } }  fragment universalProfileStandardLink on UniversalProfileStandardLink { text disabled subtext action { __typename ...universalProfileAdditionalTravelerViewAction ...universalProfileRedirectAction ...universalProfileUpdatePhoneAction } }  fragment universalProfileDefaultAttribute on UniversalProfileDefaultAttribute { attribute value message updateAttribute { __typename ...universalProfileStandardLink } analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfilePhoneView on UniversalProfilePhoneView { phone { __typename ...universalProfileDefaultAttribute } hint smsInfo { __typename ...universalProfileBasicCheckBox } }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment }  fragment egdsTextInputFieldFragment on EGDSTextInputField { autofill egdsElementId errorMessage instructions label leftIcon { __typename ...icon } placeholder readOnly required rightIcon { __typename ...icon } validations { __typename ...egdsInputValidation } value }  fragment universalProfileTextInputField on UniversalProfileTextInputField { input { __typename ...egdsTextInputFieldFragment } validation { __typename ...universalProfileValidationRule } inputAnalytics { __typename ...universalProfileInteractionAnalyticEvent } universalProfileIdentifier }  fragment universalProfileEmergencyContactField on UniversalProfileEmergencyContactField { heading { __typename ...universalProfileContentHeading } contactName { __typename ...universalProfileTextInputField } phone { __typename ...universalProfilePhoneField } validation { __typename ...universalProfileValidationRule } universalProfileIdentifier }  fragment universalProfileEmailView on UniversalProfileEmailView { email { __typename ...universalProfileDefaultAttribute } hint }  fragment universalProfileDependsOnFieldIdentificationCriteriaFragment on UniversalProfileDependsOnFieldIdentificationCriteria { dependsOnFieldIdentifier dependsOnFieldValues fieldIdentifier operator }  fragment universalProfileCountryStateFieldFragment on UniversalProfileCountryStateField { defaultFieldIdentifier fieldIdentificationCriteria { __typename ...universalProfileDependsOnFieldIdentificationCriteriaFragment } fields { __typename ... on UniversalProfileBasicSelect { __typename ...universalProfileBasicSelect } ... on UniversalProfileTextInputField { __typename ...universalProfileTextInputField } } universalProfileIdentifier value }  fragment universalProfileAddressField on UniversalProfileAddressField { heading { __typename ...universalProfileContentHeading } country { __typename ...universalProfileBasicSelect } addressLine1 { __typename ...universalProfileTextInputField } addressLine2 { __typename ...universalProfileTextInputField } city { __typename ...universalProfileTextInputField } state { __typename ...universalProfileCountryStateFieldFragment } zipCode { __typename ...universalProfileTextInputField } universalProfileIdentifier }  fragment universalProfileContactInformationFormContent on UniversalProfileInformationFormContent { __typename ...universalProfilePhoneField ...universalProfilePhoneView ...universalProfileEmergencyContactField ...universalProfileEmailView ...universalProfileAddressField }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment universalProfileErrorSummary on UniversalProfileErrorSummary { summary { __typename ...uiBanner } }  fragment universalProfileAccountTakeOverWidget on UniversalProfileAccountTakeOverWidget { __typename ... on UniversalProfileAccountTakeOverCsrfWidget { content } }  fragment universalProfileContactInformationSaveAction on UniversalProfileContactInformationSaveAction { accountTakeOverWidgets { __typename ...universalProfileAccountTakeOverWidget } analytics { __typename ...universalProfileAnalyticEvent } }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment universalProfileContactInformationSaveButton on UniversalProfileButton { action { __typename ...universalProfileContactInformationSaveAction } button { __typename ...uITertiaryButton ...uiPrimaryButton } }  fragment universalProfileCancelAction on UniversalProfileCancelAction { analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileCancelButton on UniversalProfileButton { action { __typename ...universalProfileCancelAction } button { __typename ...uITertiaryButton ...uiPrimaryButton } }  fragment universalProfileCloseAction on UniversalProfileCloseAction { analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileCloseButton on UniversalProfileCloseButton { action { __typename ...universalProfileCloseAction } }  fragment universalProfileInformationContactForm on UniversalProfileInformationBasicForm { heading { __typename ...universalProfileHeading } content { __typename ...universalProfileContactInformationFormContent } errorSummary { __typename ...universalProfileErrorSummary } saveButton { __typename ...universalProfileContactInformationSaveButton } cancelButton { __typename ...universalProfileCancelButton } closeButton { __typename ...universalProfileCloseButton } impression { __typename ...universalProfileAnalyticEvent } title }  fragment universalProfileContactInformationForm on UniversalProfileContactInformationForm { contactInformation { __typename ...universalProfileInformationContactForm } }  fragment universalProfileBasicInformationSaveAction on UniversalProfileBasicInformationSaveAction { accountTakeOverWidgets { __typename ...universalProfileAccountTakeOverWidget } analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileAdditionalTravelerCreateAction on UniversalProfileAdditionalTravelerCreateAction { redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileBasicInformationFormAction on UniversalProfileBasicInformationFormAction { analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileContactInformationFormAction on UniversalProfileContactInformationFormAction { analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileSignOutAction on UniversalProfileSignOutAction { redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileSignInAction on UniversalProfileSignInAction { redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileSignOutDialogLaunchAction on UniversalProfileSignOutDialogLaunchAction { analytics { __typename ...universalProfileAnalyticEvent } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment universalProfileButton on UniversalProfileButton { action { __typename analytics { __typename ...universalProfileAnalyticEvent } ...universalProfileBasicInformationSaveAction ...universalProfileAdditionalTravelerCreateAction ...universalProfileBasicInformationFormAction ...universalProfileContactInformationFormAction ...universalProfileSignOutAction ...universalProfileSignInAction ...universalProfileRedirectAction ...universalProfileSignOutDialogLaunchAction } button { __typename ...egdsButton } }  fragment profileIllustration on Illustration { description id url }  fragment universalProfileSignInComponent on UniversalProfileSignInComponent { signInButton { __typename ...universalProfileButton } illustration { dark { __typename ...profileIllustration } standard { __typename ...profileIllustration } } createAccountButton { __typename ...universalProfileButton } }";
        }

        public Companion() {
        }
    }

    /* compiled from: GetProfileContactInformationFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrm/c$b;", "Lma/y0$a;", "Lrm/c$d;", "universalProfile", "<init>", "(Lrm/c$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrm/c$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrm/c$d;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rm.c$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfile universalProfile;

        public Data(@NotNull UniversalProfile universalProfile) {
            Intrinsics.checkNotNullParameter(universalProfile, "universalProfile");
            this.universalProfile = universalProfile;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfile getUniversalProfile() {
            return this.universalProfile;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.universalProfile, ((Data) other).universalProfile);
        }

        public int hashCode() {
            return this.universalProfile.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(universalProfile=" + this.universalProfile + ")";
        }
    }

    /* compiled from: GetProfileContactInformationFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lrm/c$c;", "", "", "__typename", "Ltm/c4;", "universalProfileContactInformationForm", "Ltm/ec;", "universalProfileSignInComponent", "<init>", "(Ljava/lang/String;Ltm/c4;Ltm/ec;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ltm/c4;", "()Ltm/c4;", "Ltm/ec;", "()Ltm/ec;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rm.c$c, reason: from toString */
    public static final /* data */ class TravelerInformationForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileContactInformationForm universalProfileContactInformationForm;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UniversalProfileSignInComponent universalProfileSignInComponent;

        public TravelerInformationForm(@NotNull String __typename, UniversalProfileContactInformationForm universalProfileContactInformationForm, UniversalProfileSignInComponent universalProfileSignInComponent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileContactInformationForm = universalProfileContactInformationForm;
            this.universalProfileSignInComponent = universalProfileSignInComponent;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileContactInformationForm getUniversalProfileContactInformationForm() {
            return this.universalProfileContactInformationForm;
        }

        /* renamed from: b, reason: from getter */
        public final UniversalProfileSignInComponent getUniversalProfileSignInComponent() {
            return this.universalProfileSignInComponent;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TravelerInformationForm)) {
                return false;
            }
            TravelerInformationForm travelerInformationForm = (TravelerInformationForm) other;
            return Intrinsics.m123810e(this.__typename, travelerInformationForm.__typename) && Intrinsics.m123810e(this.universalProfileContactInformationForm, travelerInformationForm.universalProfileContactInformationForm) && Intrinsics.m123810e(this.universalProfileSignInComponent, travelerInformationForm.universalProfileSignInComponent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileContactInformationForm universalProfileContactInformationForm = this.universalProfileContactInformationForm;
            int iHashCode2 = (iHashCode + (universalProfileContactInformationForm == null ? 0 : universalProfileContactInformationForm.hashCode())) * 31;
            UniversalProfileSignInComponent universalProfileSignInComponent = this.universalProfileSignInComponent;
            return iHashCode2 + (universalProfileSignInComponent != null ? universalProfileSignInComponent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TravelerInformationForm(__typename=" + this.__typename + ", universalProfileContactInformationForm=" + this.universalProfileContactInformationForm + ", universalProfileSignInComponent=" + this.universalProfileSignInComponent + ")";
        }
    }

    /* compiled from: GetProfileContactInformationFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lrm/c$d;", "", "Lrm/c$c;", "travelerInformationForm", "<init>", "(Lrm/c$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrm/c$c;", "()Lrm/c$c;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rm.c$d, reason: from toString */
    public static final /* data */ class UniversalProfile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TravelerInformationForm travelerInformationForm;

        public UniversalProfile(@NotNull TravelerInformationForm travelerInformationForm) {
            Intrinsics.checkNotNullParameter(travelerInformationForm, "travelerInformationForm");
            this.travelerInformationForm = travelerInformationForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TravelerInformationForm getTravelerInformationForm() {
            return this.travelerInformationForm;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UniversalProfile) && Intrinsics.m123810e(this.travelerInformationForm, ((UniversalProfile) other).travelerInformationForm);
        }

        public int hashCode() {
            return this.travelerInformationForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "UniversalProfile(travelerInformationForm=" + this.travelerInformationForm + ")";
        }
    }

    public GetProfileContactInformationFormQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<UniversalProfileClientInfoInput> universalProfileClientInfo, @NotNull UniversalProfileContextInput universalProfileContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(universalProfileClientInfo, "universalProfileClientInfo");
        Intrinsics.checkNotNullParameter(universalProfileContext, "universalProfileContext");
        this.context = context;
        this.universalProfileClientInfo = universalProfileClientInfo;
        this.universalProfileContext = universalProfileContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C69321i.f277801a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<UniversalProfileClientInfoInput> m205944b() {
        return this.universalProfileClientInfo;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final UniversalProfileContextInput getUniversalProfileContext() {
        return this.universalProfileContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m205946a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetProfileContactInformationFormQuery)) {
            return false;
        }
        GetProfileContactInformationFormQuery getProfileContactInformationFormQuery = (GetProfileContactInformationFormQuery) other;
        return Intrinsics.m123810e(this.context, getProfileContactInformationFormQuery.context) && Intrinsics.m123810e(this.universalProfileClientInfo, getProfileContactInformationFormQuery.universalProfileClientInfo) && Intrinsics.m123810e(this.universalProfileContext, getProfileContactInformationFormQuery.universalProfileContext);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.universalProfileClientInfo.hashCode()) * 31) + this.universalProfileContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "4c7f106ffdf73cc117ec03034d0768a3f0b233c732a00ce3c7405d575c66a412";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "GetProfileContactInformationForm";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C78035c.f319683a.m245221a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C69326l.f277814a.m216554a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "GetProfileContactInformationFormQuery(context=" + this.context + ", universalProfileClientInfo=" + this.universalProfileClientInfo + ", universalProfileContext=" + this.universalProfileContext + ")";
    }
}
