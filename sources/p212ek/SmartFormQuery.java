package p212ek;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import fk.C27374g;
import fk.C27378k;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormContainer;
import p322ik.C34839b;
import qa.InterfaceC62145g;

/* compiled from: SmartFormQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006)*+',$B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\n¨\u0006-"}, m122960d2 = {"Lek/b;", "Lma/y0;", "Lek/b$c;", "Lmd0/u40;", "context", "", "sessionId", "<init>", "(Lmd0/u40;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "d", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ek.b, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SmartFormQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f89867d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* compiled from: SmartFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lek/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ek.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m74255a() {
            return "query SmartForm($context: ContextInput!, $sessionId: String!) { smartForm(context: $context, sessionId: $sessionId) { __typename view { __typename containers { __typename ...smartFormContainer } shareableInputIds { __typename externalKey internalInputId } } } }  fragment smartFormSelectInputOption on SmartFormSelectInputOption { label selected value shortLabel __typename }  fragment smartFormSelectInput on SmartFormSelectInputComponent { __typename inputId disabled selectLabel: label options { __typename ...smartFormSelectInputOption } selectRequired: required analyticsData { fieldName __typename } }  fragment smartFormTextInput on SmartFormTextInputComponent { __typename inputId instructions label placeholder readOnly required variant value analyticsData { fieldName __typename } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment clientSideIncludeURLsAnalytics on ClientSideAnalytics { __typename ...clientSideAnalytics urls }  fragment egdsBasicCheckBox on EGDSBasicCheckBox { name checkboxLabel: label { text } egdsElementId description state enabled errorMessage value checkboxRequired: required checkedAnalytics { __typename ...clientSideIncludeURLsAnalytics } uncheckedAnalytics { __typename ...clientSideIncludeURLsAnalytics } }  fragment smartFormCheckBox on SmartFormCheckbox { trackingId checkbox { __typename ...egdsBasicCheckBox } }  fragment smartFormCheckBoxGroup on SmartFormCheckBoxGroup { errorMessage groupName options { __typename ...smartFormCheckBox } }  fragment smartFormCheckboxGroupInput on SmartFormCheckboxGroupInputComponent { inputId label smartFormCheckBoxGroup { __typename ...smartFormCheckBoxGroup } analyticsData { fieldName __typename } }  fragment smartFormPhoneNumberInput on SmartFormPhoneNumberInputComponentV2 { __typename countryCode { __typename ...smartFormSelectInput } phoneNumber { __typename ...smartFormTextInput } }  fragment egdsRadioButton on EGDSRadioButton { description disabled label labelSuffix value }  fragment smartFormRadioGroup on SmartFormRadioGroup { errorMessage groupName label selected options { trackingId radioButton { __typename ...egdsRadioButton } } }  fragment smartFormRadioGroupInput on SmartFormRadioGroupInputComponent { __typename inputId label smartFormRadioGroup { __typename ...smartFormRadioGroup } analyticsData { fieldName __typename } }  fragment typeaheadMultiSelect on EGDSTypeaheadMultiSelect { selectedItemHeading isMultiLocation showPills clearAllText }  fragment typeaheadInfo on TypeaheadInfo { allowExactMatch client domain isDestination lineOfBusiness maxNumberOfResults packageType personalize regionType typeaheadFeatures regionId emptyResultsPlaceholder typeaheadMultiSelect { __typename ...typeaheadMultiSelect } }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment }  fragment egdsTypeaheadInputField on EGDSTypeaheadInputField { instructions label placeholder renderType isRequired: required typeaheadInfo { __typename ...typeaheadInfo } typeaheadPlaceholder value validations { __typename ...egdsInputValidation } }  fragment smartFormTypeaheadInput on SmartFormTypeaheadInputComponent { __typename domainId inputId typeahead { __typename ...egdsTypeaheadInputField } }  fragment smartFormInput on SmartFormInput { __typename inputComponent { __typename ...smartFormSelectInput ...smartFormTextInput ...smartFormCheckboxGroupInput ...smartFormPhoneNumberInput ...smartFormRadioGroupInput ...smartFormTypeaheadInput } isVisible validations { __typename ...egdsInputValidation } actions { __typename } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsParagraph on EGDSParagraph { text style }  fragment smartFormText on SmartFormText { __typename textComponent { __typename ...egdsHeading ...egdsParagraph } }  fragment smartFormFieldSet on SmartFormFieldSet { __typename label description required elements { __typename ...smartFormInput ...smartFormText } }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment smartFormEgdsSheetFragment on EGDSSheet { closeAnalytics { __typename ...uisPrimeClientSideAnalytics } closeText }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsToast on EGDSToast { text }  fragment smartFormToastAction on SmartFormToastAction { clientSideAnalytics { __typename ...uisPrimeClientSideAnalytics } toast { __typename ...egdsToast } }  fragment smartFormSaveButton on SmartFormButton { button { __typename ...egdsButton } actions { __typename ...smartFormToastAction } }  fragment smartFormSheet on SmartFormSheet { __typename heading subFormId description elements { __typename ...smartFormFieldSet } sheet { __typename ...smartFormEgdsSheetFragment } saveButton { __typename ...smartFormSaveButton } subHeading }  fragment smartFormOpenSheetAction on SmartFormOpenSheetAction { sheet { __typename ...smartFormSheet } clientSideAnalytics { __typename ...uisPrimeClientSideAnalytics } }  fragment clickAction on SmartFormOpenSheetAction { __typename ...smartFormOpenSheetAction }  fragment smartFormCard on SmartFormCard { card { __typename ...egdsStandardMessagingCard } clickAction { __typename ...clickAction } }  fragment smartFormPrefillData on SmartFormPrefillData { inputId value }  fragment smartFormPrefillOption on SmartFormPrefillOption { label leftIcon { __typename ...icon } selected prefillDataList { __typename ...smartFormPrefillData } }  fragment smartFormPrefillSelection on SmartFormPrefillSelection { label leftIcon { __typename ...icon } listenerInputIds required rightIcon { __typename ...icon } noPrefillOption { __typename ...smartFormPrefillOption } options { __typename ...smartFormPrefillOption } analyticsData { fieldName __typename } }  fragment smartFormMergeToggle on SmartFormMergeToggle { dataMappings { sourceInputId targetInputIds } }  fragment smartFormHeading on SmartFormHeading { size text tag }  fragment smartFormSubSection on SmartFormSubSection { heading { __typename ...smartFormHeading } elements { __typename ...smartFormInput ...smartFormText ...smartFormFieldSet ...smartFormCard ...smartFormPrefillSelection } }  fragment smartFormSection on SmartFormSection { __typename smartFormHeading { size text tag } elements { __typename ...smartFormInput ...smartFormText ...smartFormFieldSet ...smartFormCard ...smartFormPrefillSelection ...smartFormMergeToggle ...smartFormSubSection } }  fragment smartFormContainer on SmartFormContainer { __typename elements { __typename ...smartFormSection } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SmartFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lek/b$b;", "", "", "__typename", "Lgk/q;", "smartFormContainer", "<init>", "(Ljava/lang/String;Lgk/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lgk/q;", "()Lgk/q;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ek.b$b, reason: from toString */
    public static final /* data */ class Container {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SmartFormContainer smartFormContainer;

        public Container(@NotNull String __typename, @NotNull SmartFormContainer smartFormContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(smartFormContainer, "smartFormContainer");
            this.__typename = __typename;
            this.smartFormContainer = smartFormContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SmartFormContainer getSmartFormContainer() {
            return this.smartFormContainer;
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
            if (!(other instanceof Container)) {
                return false;
            }
            Container container = (Container) other;
            return Intrinsics.m123810e(this.__typename, container.__typename) && Intrinsics.m123810e(this.smartFormContainer, container.smartFormContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.smartFormContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Container(__typename=" + this.__typename + ", smartFormContainer=" + this.smartFormContainer + ")";
        }
    }

    /* compiled from: SmartFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lek/b$c;", "Lma/y0$a;", "Lek/b$e;", "smartForm", "<init>", "(Lek/b$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lek/b$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lek/b$e;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ek.b$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SmartForm smartForm;

        public Data(@NotNull SmartForm smartForm) {
            Intrinsics.checkNotNullParameter(smartForm, "smartForm");
            this.smartForm = smartForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SmartForm getSmartForm() {
            return this.smartForm;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.smartForm, ((Data) other).smartForm);
        }

        public int hashCode() {
            return this.smartForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(smartForm=" + this.smartForm + ")";
        }
    }

    /* compiled from: SmartFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lek/b$d;", "", "", "__typename", "externalKey", "internalInputId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ek.b$d, reason: from toString */
    public static final /* data */ class ShareableInputId {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String externalKey;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String internalInputId;

        public ShareableInputId(@NotNull String __typename, @NotNull String externalKey, @NotNull String internalInputId) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(externalKey, "externalKey");
            Intrinsics.checkNotNullParameter(internalInputId, "internalInputId");
            this.__typename = __typename;
            this.externalKey = externalKey;
            this.internalInputId = internalInputId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getExternalKey() {
            return this.externalKey;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getInternalInputId() {
            return this.internalInputId;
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
            if (!(other instanceof ShareableInputId)) {
                return false;
            }
            ShareableInputId shareableInputId = (ShareableInputId) other;
            return Intrinsics.m123810e(this.__typename, shareableInputId.__typename) && Intrinsics.m123810e(this.externalKey, shareableInputId.externalKey) && Intrinsics.m123810e(this.internalInputId, shareableInputId.internalInputId);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.externalKey.hashCode()) * 31) + this.internalInputId.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShareableInputId(__typename=" + this.__typename + ", externalKey=" + this.externalKey + ", internalInputId=" + this.internalInputId + ")";
        }
    }

    /* compiled from: SmartFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lek/b$e;", "", "", "__typename", "Lek/b$f;", "view", "<init>", "(Ljava/lang/String;Lek/b$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lek/b$f;", "()Lek/b$f;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ek.b$e, reason: from toString */
    public static final /* data */ class SmartForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final View view;

        public SmartForm(@NotNull String __typename, @NotNull View view) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(view, "view");
            this.__typename = __typename;
            this.view = view;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final View getView() {
            return this.view;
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
            if (!(other instanceof SmartForm)) {
                return false;
            }
            SmartForm smartForm = (SmartForm) other;
            return Intrinsics.m123810e(this.__typename, smartForm.__typename) && Intrinsics.m123810e(this.view, smartForm.view);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.view.hashCode();
        }

        @NotNull
        public String toString() {
            return "SmartForm(__typename=" + this.__typename + ", view=" + this.view + ")";
        }
    }

    /* compiled from: SmartFormQuery.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lek/b$f;", "", "", "__typename", "", "Lek/b$b;", "containers", "Lek/b$d;", "shareableInputIds", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ek.b$f, reason: from toString */
    public static final /* data */ class View {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Container> containers;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ShareableInputId> shareableInputIds;

        public View(@NotNull String __typename, @NotNull List<Container> containers, @NotNull List<ShareableInputId> shareableInputIds) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(containers, "containers");
            Intrinsics.checkNotNullParameter(shareableInputIds, "shareableInputIds");
            this.__typename = __typename;
            this.containers = containers;
            this.shareableInputIds = shareableInputIds;
        }

        @NotNull
        /* renamed from: a */
        public final List<Container> m74264a() {
            return this.containers;
        }

        @NotNull
        /* renamed from: b */
        public final List<ShareableInputId> m74265b() {
            return this.shareableInputIds;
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
            if (!(other instanceof View)) {
                return false;
            }
            View view = (View) other;
            return Intrinsics.m123810e(this.__typename, view.__typename) && Intrinsics.m123810e(this.containers, view.containers) && Intrinsics.m123810e(this.shareableInputIds, view.shareableInputIds);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.containers.hashCode()) * 31) + this.shareableInputIds.hashCode();
        }

        @NotNull
        public String toString() {
            return "View(__typename=" + this.__typename + ", containers=" + this.containers + ", shareableInputIds=" + this.shareableInputIds + ")";
        }
    }

    public SmartFormQuery(@NotNull ContextInput context, @NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.context = context;
        this.sessionId = sessionId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C27374g.f100729a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m74255a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartFormQuery)) {
            return false;
        }
        SmartFormQuery smartFormQuery = (SmartFormQuery) other;
        return Intrinsics.m123810e(this.context, smartFormQuery.context) && Intrinsics.m123810e(this.sessionId, smartFormQuery.sessionId);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.sessionId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "a7013d9b9542f54ca5593d94b2b5d8e14faf15db878d64da7231430b2d75b9c3";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SmartForm";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C34839b.f132562a.m104216a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C27378k.f100741a.m81564a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SmartFormQuery(context=" + this.context + ", sessionId=" + this.sessionId + ")";
    }
}
