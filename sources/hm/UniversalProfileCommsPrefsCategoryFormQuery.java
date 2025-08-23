package hm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import im.C34909i;
import im.C34912l;
import jm.UniversalProfileCategoryChannelsResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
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
import p411lm.C44347c;
import qa.InterfaceC62145g;

/* compiled from: UniversalProfileCommsPrefsCategoryFormQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004*0,'B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010/¨\u00061"}, m122960d2 = {"Lhm/c;", "Lma/y0;", "Lhm/c$b;", "Lmd0/u40;", "context", "Lmd0/qu4;", "universalProfileContext", "Lmd0/nt4;", "universalProfileClientInfo", "<init>", "(Lmd0/u40;Lmd0/qu4;Lmd0/nt4;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/qu4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/qu4;", "Lmd0/nt4;", "()Lmd0/nt4;", "d", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hm.c, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileCommsPrefsCategoryFormQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f121786e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileContextInput universalProfileContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileClientInfoInput universalProfileClientInfo;

    /* compiled from: UniversalProfileCommsPrefsCategoryFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lhm/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hm.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m95880a() {
            return "query universalProfileCommsPrefsCategoryFormQuery($context: ContextInput!, $universalProfileContext: UniversalProfileContextInput!, $universalProfileClientInfo: UniversalProfileClientInfoInput!) { universalProfile(context: $context, universalProfileClientInfo: $universalProfileClientInfo) { __typename travelerCommunicationPreferencesForm(universalProfileContext: $universalProfileContext) { __typename ...universalProfileCategoryChannelsResponse } } }  fragment universalProfileHeading on UniversalProfileHeading { description subtitle title }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment clientSideIncludeURLsAnalytics on ClientSideAnalytics { __typename ...clientSideAnalytics urls }  fragment egdsBasicCheckBox on EGDSBasicCheckBox { name checkboxLabel: label { text } egdsElementId description state enabled errorMessage value checkboxRequired: required checkedAnalytics { __typename ...clientSideIncludeURLsAnalytics } uncheckedAnalytics { __typename ...clientSideIncludeURLsAnalytics } }  fragment universalProfileRegexValidationRule on UniversalProfileRegexValidationRule { regex }  fragment universalProfileIntegerRangeValidationRule on UniversalProfileIntegerRangeValidationRule { max min }  fragment universalProfileAgeRangeValidationRule on UniversalProfileAgeRangeValidationRule { max min }  fragment universalProfileDependsOnCriteria on UniversalProfileDependsOnCriteria { dependantFieldId field regex }  fragment universalProfileDependsOnValidationRule on UniversalProfileDependsOnValidationRule { errorMessage fieldIdentifier required criteria { __typename ...universalProfileDependsOnCriteria } }  fragment universalProfileValidationRule on UniversalProfileValidationRule { __typename errorMessage ... on UniversalProfileRegexValidationRule { __typename ...universalProfileRegexValidationRule } ... on UniversalProfileIntegerRangeValidationRule { __typename ...universalProfileIntegerRangeValidationRule } ... on UniversalProfileAgeRangeValidationRule { __typename ...universalProfileAgeRangeValidationRule } ... on UniversalProfileDependsOnValidationRule { __typename ...universalProfileDependsOnValidationRule } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment commPreferenceBasicCheckBox on UniversalProfileBasicCheckBox { universalProfileIdentifier input { __typename ...egdsBasicCheckBox } validation { __typename ...universalProfileValidationRule } analytics { __typename ...clickStreamEventFragment } }  fragment universalProfileSwitchChangeCriteria on UniversalProfileSwitchChangeCriteria { __typename fieldIdentifier operator }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsBasicOption on EGDSBasicOption { label selected value changeAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicSelect on EGDSBasicSelect { egdsElementId disabled errorMessage icon { __typename ...iconFragment } label options { __typename ...egdsBasicOption } readOnly clickAnalytics { __typename ...clientSideAnalytics } }  fragment universalProfileAnalyticEvent on UniversalProfileAnalyticEvent { eventName eventVersion payload }  fragment universalProfileBasicSelect on UniversalProfileBasicSelect { input { __typename ...egdsBasicSelect } validation { __typename ...universalProfileValidationRule } inputAnalytics { __typename ...universalProfileAnalyticEvent } universalProfileIdentifier }  fragment egdsNumberInputField on EGDSNumberInputField { errorMessage label value required max min placeholder }  fragment universalProfileInteractionAnalyticEvent on UniversalProfileInteractionAnalyticEvent { __typename eventName eventVersion payload subType }  fragment universalProfileNumberInputField on UniversalProfileNumberInputField { input { __typename ...egdsNumberInputField } validation { __typename ...universalProfileValidationRule } inputAnalytics { __typename ...universalProfileInteractionAnalyticEvent } universalProfileIdentifier }  fragment universalProfileCommPrefsSmsContactInfoDetails on UniversalProfileCommPrefsSmsContactInfoDetails { __typename heading { __typename ...universalProfileHeading } countryCode { __typename ...universalProfileBasicSelect } number { __typename ...universalProfileNumberInputField } }  fragment universalProfileAccountTakeOverWidget on UniversalProfileAccountTakeOverWidget { __typename ... on UniversalProfileAccountTakeOverCsrfWidget { content } }  fragment universalProfileContactInformationSaveAction on UniversalProfileContactInformationSaveAction { accountTakeOverWidgets { __typename ...universalProfileAccountTakeOverWidget } analytics { __typename ...universalProfileAnalyticEvent } }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment universalProfileChannelSaveButton on UniversalProfileButton { __typename action { __typename ...universalProfileContactInformationSaveAction } button { __typename ...egdsButton } }  fragment universalProfileCommunicationPreferencesSMSContactInfoForm on UniversalProfileCommunicationPreferencesSMSContactInfoForm { __typename criteria { __typename ...universalProfileSwitchChangeCriteria } title description contactInfoDetails { __typename ...universalProfileCommPrefsSmsContactInfoDetails } save { __typename ...universalProfileChannelSaveButton } }  fragment universalProfileCommunicationPreferencesCheckBoxComponent on UniversalProfileCommunicationPreferencesCheckBoxComponent { __typename categoryType channelType universalProfileBasicCheckBox { __typename ...commPreferenceBasicCheckBox } commPrefsSMSContactInfo { __typename ...universalProfileCommunicationPreferencesSMSContactInfoForm } }  fragment communicationPreferencesChannelSelectionForm on CommunicationPreferencesChannelSelectionForm { __typename heading { __typename ...universalProfileHeading } channelOptions { __typename ...universalProfileCommunicationPreferencesCheckBoxComponent } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment selfReferencedURI on SelfReferencedURI { value fragment }  fragment communicationPreferencesURI on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI ...selfReferencedURI }  fragment communicationPreferencesUiLinkAction on UILinkAction { accessibility resource { __typename ...communicationPreferencesURI } target analytics { __typename ...clientSideAnalytics } }  fragment communicationPreferencesUiBanner on UIBanner { actions { __typename ...communicationPreferencesUiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message }  fragment universalProfileBasicInformationSaveAction on UniversalProfileBasicInformationSaveAction { accountTakeOverWidgets { __typename ...universalProfileAccountTakeOverWidget } analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileAdditionalTravelerCreateAction on UniversalProfileAdditionalTravelerCreateAction { redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileBasicInformationFormAction on UniversalProfileBasicInformationFormAction { analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileContactInformationFormAction on UniversalProfileContactInformationFormAction { analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileSignOutAction on UniversalProfileSignOutAction { redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileSignInAction on UniversalProfileSignInAction { redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileRedirectAction on UniversalProfileRedirectAction { link: redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileSignOutDialogLaunchAction on UniversalProfileSignOutDialogLaunchAction { analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileButton on UniversalProfileButton { action { __typename analytics { __typename ...universalProfileAnalyticEvent } ...universalProfileBasicInformationSaveAction ...universalProfileAdditionalTravelerCreateAction ...universalProfileBasicInformationFormAction ...universalProfileContactInformationFormAction ...universalProfileSignOutAction ...universalProfileSignInAction ...universalProfileRedirectAction ...universalProfileSignOutDialogLaunchAction } button { __typename ...egdsButton } }  fragment universalProfileFormSubmitConfirmationChannelBasedCriteria on UniversalProfileFormSubmitConfirmationChannelBasedCriteria { __typename fieldIdentifier channels }  fragment universalProfileFormSubmitConfirmationDialog on UniversalProfileFormSubmitConfirmationDialog { __typename heading { __typename ...universalProfileHeading } pushDeviceSettings { __typename ...communicationPreferencesUiBanner } confirmButton { __typename ...universalProfileButton } cancelButton { __typename ...universalProfileButton } formConfirmationCriteria { __typename ...universalProfileFormSubmitConfirmationChannelBasedCriteria } }  fragment universalProfileAccountTakeOverCsrfWidgetFragment on UniversalProfileAccountTakeOverCsrfWidget { content __typename }  fragment universalProfileCommPrefSaveAction on UniversalProfileCommunicationPreferencesCategoryFormSaveAction { accountTakeOverWidgets { __typename ...universalProfileAccountTakeOverCsrfWidgetFragment } analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileCategoryChannelButton on UniversalProfileButton { __typename action { __typename ...universalProfileCommPrefSaveAction } button { __typename ...egdsButton } }  fragment universalProfileCategoryChannelsResponse on CommunicationPreferencesForm { __typename title categoryChannels { __typename ...communicationPreferencesChannelSelectionForm } formSubmitConfirmationDialog { __typename ...universalProfileFormSubmitConfirmationDialog } updateButton { __typename ...universalProfileCategoryChannelButton } }";
        }

        public Companion() {
        }
    }

    /* compiled from: UniversalProfileCommsPrefsCategoryFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lhm/c$b;", "Lma/y0$a;", "Lhm/c$d;", "universalProfile", "<init>", "(Lhm/c$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lhm/c$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lhm/c$d;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hm.c$b, reason: from toString */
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

    /* compiled from: UniversalProfileCommsPrefsCategoryFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhm/c$c;", "", "", "__typename", "Ljm/t0;", "universalProfileCategoryChannelsResponse", "<init>", "(Ljava/lang/String;Ljm/t0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljm/t0;", "()Ljm/t0;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hm.c$c, reason: from toString */
    public static final /* data */ class TravelerCommunicationPreferencesForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileCategoryChannelsResponse universalProfileCategoryChannelsResponse;

        public TravelerCommunicationPreferencesForm(@NotNull String __typename, UniversalProfileCategoryChannelsResponse universalProfileCategoryChannelsResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileCategoryChannelsResponse = universalProfileCategoryChannelsResponse;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileCategoryChannelsResponse getUniversalProfileCategoryChannelsResponse() {
            return this.universalProfileCategoryChannelsResponse;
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
            if (!(other instanceof TravelerCommunicationPreferencesForm)) {
                return false;
            }
            TravelerCommunicationPreferencesForm travelerCommunicationPreferencesForm = (TravelerCommunicationPreferencesForm) other;
            return Intrinsics.m123810e(this.__typename, travelerCommunicationPreferencesForm.__typename) && Intrinsics.m123810e(this.universalProfileCategoryChannelsResponse, travelerCommunicationPreferencesForm.universalProfileCategoryChannelsResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileCategoryChannelsResponse universalProfileCategoryChannelsResponse = this.universalProfileCategoryChannelsResponse;
            return iHashCode + (universalProfileCategoryChannelsResponse == null ? 0 : universalProfileCategoryChannelsResponse.hashCode());
        }

        @NotNull
        public String toString() {
            return "TravelerCommunicationPreferencesForm(__typename=" + this.__typename + ", universalProfileCategoryChannelsResponse=" + this.universalProfileCategoryChannelsResponse + ")";
        }
    }

    /* compiled from: UniversalProfileCommsPrefsCategoryFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhm/c$d;", "", "", "__typename", "Lhm/c$c;", "travelerCommunicationPreferencesForm", "<init>", "(Ljava/lang/String;Lhm/c$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhm/c$c;", "()Lhm/c$c;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hm.c$d, reason: from toString */
    public static final /* data */ class UniversalProfile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TravelerCommunicationPreferencesForm travelerCommunicationPreferencesForm;

        public UniversalProfile(@NotNull String __typename, @NotNull TravelerCommunicationPreferencesForm travelerCommunicationPreferencesForm) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(travelerCommunicationPreferencesForm, "travelerCommunicationPreferencesForm");
            this.__typename = __typename;
            this.travelerCommunicationPreferencesForm = travelerCommunicationPreferencesForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TravelerCommunicationPreferencesForm getTravelerCommunicationPreferencesForm() {
            return this.travelerCommunicationPreferencesForm;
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
            if (!(other instanceof UniversalProfile)) {
                return false;
            }
            UniversalProfile universalProfile = (UniversalProfile) other;
            return Intrinsics.m123810e(this.__typename, universalProfile.__typename) && Intrinsics.m123810e(this.travelerCommunicationPreferencesForm, universalProfile.travelerCommunicationPreferencesForm);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.travelerCommunicationPreferencesForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "UniversalProfile(__typename=" + this.__typename + ", travelerCommunicationPreferencesForm=" + this.travelerCommunicationPreferencesForm + ")";
        }
    }

    public UniversalProfileCommsPrefsCategoryFormQuery(@NotNull ContextInput context, @NotNull UniversalProfileContextInput universalProfileContext, @NotNull UniversalProfileClientInfoInput universalProfileClientInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(universalProfileContext, "universalProfileContext");
        Intrinsics.checkNotNullParameter(universalProfileClientInfo, "universalProfileClientInfo");
        this.context = context;
        this.universalProfileContext = universalProfileContext;
        this.universalProfileClientInfo = universalProfileClientInfo;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C34909i.f133055a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final UniversalProfileClientInfoInput getUniversalProfileClientInfo() {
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
        return INSTANCE.m95880a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileCommsPrefsCategoryFormQuery)) {
            return false;
        }
        UniversalProfileCommsPrefsCategoryFormQuery universalProfileCommsPrefsCategoryFormQuery = (UniversalProfileCommsPrefsCategoryFormQuery) other;
        return Intrinsics.m123810e(this.context, universalProfileCommsPrefsCategoryFormQuery.context) && Intrinsics.m123810e(this.universalProfileContext, universalProfileCommsPrefsCategoryFormQuery.universalProfileContext) && Intrinsics.m123810e(this.universalProfileClientInfo, universalProfileCommsPrefsCategoryFormQuery.universalProfileClientInfo);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.universalProfileContext.hashCode()) * 31) + this.universalProfileClientInfo.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "3ffdc85d956badb6adf68a90d682b0dac97376dcb8ec740b7c1887a13232a4ac";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "universalProfileCommsPrefsCategoryFormQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C44347c.f177897a.m139665a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C34912l.f133064a.m104416a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "UniversalProfileCommsPrefsCategoryFormQuery(context=" + this.context + ", universalProfileContext=" + this.universalProfileContext + ", universalProfileClientInfo=" + this.universalProfileClientInfo + ")";
    }
}
