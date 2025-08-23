package p352jk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lk.C44152a;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.kh3;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormContainer;
import p382kk.C40612b;
import p382kk.C40615e;
import qa.InterfaceC62145g;

/* compiled from: SpecialRequestQuery.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005+./)&B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-¨\u00060"}, m122960d2 = {"Ljk/a;", "Lma/y0;", "Ljk/a$c;", "Lmd0/u40;", "context", "", "sessionId", "Lmd0/kh3;", "type", "<init>", "(Lmd0/u40;Ljava/lang/String;Lmd0/kh3;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/kh3;", "()Lmd0/kh3;", "d", "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jk.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SpecialRequestQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f142014e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final kh3 type;

    /* compiled from: SpecialRequestQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljk/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jk.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m110575a() {
            return "query SpecialRequest($context: ContextInput!, $sessionId: String!, $type: SmartFormType!) { smartForm(context: $context, sessionId: $sessionId, type: $type) { __typename view { __typename containers { __typename ...smartFormContainer } } } }  fragment smartFormSelectInputOption on SmartFormSelectInputOption { label selected value shortLabel __typename }  fragment smartFormSelectInput on SmartFormSelectInputComponent { __typename inputId disabled selectLabel: label options { __typename ...smartFormSelectInputOption } selectRequired: required analyticsData { fieldName __typename } }  fragment smartFormTextInput on SmartFormTextInputComponent { __typename inputId instructions label placeholder readOnly required variant value analyticsData { fieldName __typename } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment clientSideIncludeURLsAnalytics on ClientSideAnalytics { __typename ...clientSideAnalytics urls }  fragment egdsBasicCheckBox on EGDSBasicCheckBox { name checkboxLabel: label { text } egdsElementId description state enabled errorMessage value checkboxRequired: required checkedAnalytics { __typename ...clientSideIncludeURLsAnalytics } uncheckedAnalytics { __typename ...clientSideIncludeURLsAnalytics } }  fragment smartFormCheckBox on SmartFormCheckbox { trackingId checkbox { __typename ...egdsBasicCheckBox } }  fragment smartFormCheckBoxGroup on SmartFormCheckBoxGroup { errorMessage groupName options { __typename ...smartFormCheckBox } }  fragment smartFormCheckboxGroupInput on SmartFormCheckboxGroupInputComponent { inputId label smartFormCheckBoxGroup { __typename ...smartFormCheckBoxGroup } analyticsData { fieldName __typename } }  fragment smartFormPhoneNumberInput on SmartFormPhoneNumberInputComponentV2 { __typename countryCode { __typename ...smartFormSelectInput } phoneNumber { __typename ...smartFormTextInput } }  fragment egdsRadioButton on EGDSRadioButton { description disabled label labelSuffix value }  fragment smartFormRadioGroup on SmartFormRadioGroup { errorMessage groupName label selected options { trackingId radioButton { __typename ...egdsRadioButton } } }  fragment smartFormRadioGroupInput on SmartFormRadioGroupInputComponent { __typename inputId label smartFormRadioGroup { __typename ...smartFormRadioGroup } analyticsData { fieldName __typename } }  fragment typeaheadMultiSelect on EGDSTypeaheadMultiSelect { selectedItemHeading isMultiLocation showPills clearAllText }  fragment typeaheadInfo on TypeaheadInfo { allowExactMatch client domain isDestination lineOfBusiness maxNumberOfResults packageType personalize regionType typeaheadFeatures regionId emptyResultsPlaceholder typeaheadMultiSelect { __typename ...typeaheadMultiSelect } }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment }  fragment egdsTypeaheadInputField on EGDSTypeaheadInputField { instructions label placeholder renderType isRequired: required typeaheadInfo { __typename ...typeaheadInfo } typeaheadPlaceholder value validations { __typename ...egdsInputValidation } }  fragment smartFormTypeaheadInput on SmartFormTypeaheadInputComponent { __typename domainId inputId typeahead { __typename ...egdsTypeaheadInputField } }  fragment smartFormInput on SmartFormInput { __typename inputComponent { __typename ...smartFormSelectInput ...smartFormTextInput ...smartFormCheckboxGroupInput ...smartFormPhoneNumberInput ...smartFormRadioGroupInput ...smartFormTypeaheadInput } isVisible validations { __typename ...egdsInputValidation } actions { __typename } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsParagraph on EGDSParagraph { text style }  fragment smartFormText on SmartFormText { __typename textComponent { __typename ...egdsHeading ...egdsParagraph } }  fragment smartFormFieldSet on SmartFormFieldSet { __typename label description required elements { __typename ...smartFormInput ...smartFormText } }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment smartFormEgdsSheetFragment on EGDSSheet { closeAnalytics { __typename ...uisPrimeClientSideAnalytics } closeText }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsToast on EGDSToast { text }  fragment smartFormToastAction on SmartFormToastAction { clientSideAnalytics { __typename ...uisPrimeClientSideAnalytics } toast { __typename ...egdsToast } }  fragment smartFormSaveButton on SmartFormButton { button { __typename ...egdsButton } actions { __typename ...smartFormToastAction } }  fragment smartFormSheet on SmartFormSheet { __typename heading subFormId description elements { __typename ...smartFormFieldSet } sheet { __typename ...smartFormEgdsSheetFragment } saveButton { __typename ...smartFormSaveButton } subHeading }  fragment smartFormOpenSheetAction on SmartFormOpenSheetAction { sheet { __typename ...smartFormSheet } clientSideAnalytics { __typename ...uisPrimeClientSideAnalytics } }  fragment clickAction on SmartFormOpenSheetAction { __typename ...smartFormOpenSheetAction }  fragment smartFormCard on SmartFormCard { card { __typename ...egdsStandardMessagingCard } clickAction { __typename ...clickAction } }  fragment smartFormPrefillData on SmartFormPrefillData { inputId value }  fragment smartFormPrefillOption on SmartFormPrefillOption { label leftIcon { __typename ...icon } selected prefillDataList { __typename ...smartFormPrefillData } }  fragment smartFormPrefillSelection on SmartFormPrefillSelection { label leftIcon { __typename ...icon } listenerInputIds required rightIcon { __typename ...icon } noPrefillOption { __typename ...smartFormPrefillOption } options { __typename ...smartFormPrefillOption } analyticsData { fieldName __typename } }  fragment smartFormMergeToggle on SmartFormMergeToggle { dataMappings { sourceInputId targetInputIds } }  fragment smartFormHeading on SmartFormHeading { size text tag }  fragment smartFormSubSection on SmartFormSubSection { heading { __typename ...smartFormHeading } elements { __typename ...smartFormInput ...smartFormText ...smartFormFieldSet ...smartFormCard ...smartFormPrefillSelection } }  fragment smartFormSection on SmartFormSection { __typename smartFormHeading { size text tag } elements { __typename ...smartFormInput ...smartFormText ...smartFormFieldSet ...smartFormCard ...smartFormPrefillSelection ...smartFormMergeToggle ...smartFormSubSection } }  fragment smartFormContainer on SmartFormContainer { __typename elements { __typename ...smartFormSection } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SpecialRequestQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljk/a$b;", "", "", "__typename", "Lgk/q;", "smartFormContainer", "<init>", "(Ljava/lang/String;Lgk/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lgk/q;", "()Lgk/q;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jk.a$b, reason: from toString */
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

    /* compiled from: SpecialRequestQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljk/a$c;", "Lma/y0$a;", "Ljk/a$d;", "smartForm", "<init>", "(Ljk/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljk/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljk/a$d;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jk.a$c, reason: from toString */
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

    /* compiled from: SpecialRequestQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljk/a$d;", "", "", "__typename", "Ljk/a$e;", "view", "<init>", "(Ljava/lang/String;Ljk/a$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljk/a$e;", "()Ljk/a$e;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jk.a$d, reason: from toString */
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

    /* compiled from: SpecialRequestQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ljk/a$e;", "", "", "__typename", "", "Ljk/a$b;", "containers", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jk.a$e, reason: from toString */
    public static final /* data */ class View {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Container> containers;

        public View(@NotNull String __typename, @NotNull List<Container> containers) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(containers, "containers");
            this.__typename = __typename;
            this.containers = containers;
        }

        @NotNull
        /* renamed from: a */
        public final List<Container> m110581a() {
            return this.containers;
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
            return Intrinsics.m123810e(this.__typename, view.__typename) && Intrinsics.m123810e(this.containers, view.containers);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.containers.hashCode();
        }

        @NotNull
        public String toString() {
            return "View(__typename=" + this.__typename + ", containers=" + this.containers + ")";
        }
    }

    public SpecialRequestQuery(@NotNull ContextInput context, @NotNull String sessionId, @NotNull kh3 type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.context = context;
        this.sessionId = sessionId;
        this.type = type;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C40612b.f158107a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final kh3 getType() {
        return this.type;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m110575a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpecialRequestQuery)) {
            return false;
        }
        SpecialRequestQuery specialRequestQuery = (SpecialRequestQuery) other;
        return Intrinsics.m123810e(this.context, specialRequestQuery.context) && Intrinsics.m123810e(this.sessionId, specialRequestQuery.sessionId) && this.type == specialRequestQuery.type;
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.sessionId.hashCode()) * 31) + this.type.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "561035056c8c5d240da8422329619d90e4f3d52afa5f20f741365de29d735f70";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SpecialRequest";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C44152a.f177036a.m138984a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C40615e.f158116a.m122050a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SpecialRequestQuery(context=" + this.context + ", sessionId=" + this.sessionId + ", type=" + this.type + ")";
    }
}
