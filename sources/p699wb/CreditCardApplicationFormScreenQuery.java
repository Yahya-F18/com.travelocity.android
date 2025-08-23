package p699wb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.CreditCardApplicationFormScreenQueryInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p706wj.C79548r;
import p734xb.C82059h4;
import p734xb.C82079i4;
import qa.InterfaceC62145g;

/* compiled from: CreditCardApplicationFormScreenQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003+(%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006,"}, m122960d2 = {"Lwb/r;", "Lma/y0;", "Lwb/r$c;", "Lmd0/u40;", "context", "Lmd0/i70;", "input", "<init>", "(Lmd0/u40;Lmd0/i70;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/i70;", "()Lmd0/i70;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.r, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CreditCardApplicationFormScreenQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f325356d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final CreditCardApplicationFormScreenQueryInput input;

    /* compiled from: CreditCardApplicationFormScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/r$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248986a() {
            return "query CreditCardApplicationFormScreen($context: ContextInput!, $input: CreditCardApplicationFormScreenQueryInput!) { creditCardApplicationFormScreen(context: $context, input: $input) { __typename ...creditCardApplicationFormScreen } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment creditCardPlainText on EGDSPlainText { __typename text accessibility }  fragment creditCardStylizedText on EGDSStylizedText { __typename text decorative theme weight size }  fragment creditCardNoWrapText on CreditCardNoWrapText { noWrapText: text { __typename ...egdsStylizedText } }  fragment creditCardSpannableText on CreditCardSpannableText { __typename egdsElementId inlineContent { __typename ...creditCardPlainText ...creditCardStylizedText ...egdsInlineLink ...creditCardNoWrapText } spannableAccessibility: accessibility }  fragment creditCardBanner on CreditCardApplicationBanner { image { __typename ...image } headingBanner: heading { __typename ...creditCardSpannableText } }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsOrderedList on EGDSOrderedList { size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment homeTextLinkListItem on HomeTextLinkListItem { text subText action { __typename ...uiLinkAction } }  fragment egdsTextIconListItem on EGDSTextIconListItem { text style icon { __typename ...icon } nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsTextIconLinkListItem on EGDSTextIconLinkListItem { action { accessibility analytics { __typename ...clientSideAnalytics } resource { __typename ...uri } target } icon { __typename ...icon } text }  fragment egdsUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem ...homeTextLinkListItem ...egdsTextIconListItem ...egdsTextIconLinkListItem } __typename }  fragment egdsSpannableListItem on EGDSSpannableListItem { __typename text { __typename ...egdsSpannableText } }  fragment egdsSpannableList on EGDSSpannableList { __typename items { __typename ...egdsSpannableListItem } listType }  fragment creditCardApplicationTextField on CreditCardApplicationTextField { __typename ...egdsBulletedList ...egdsOrderedList ...egdsPlainText ...egdsSpannableText ...egdsStandardLink ...egdsUnorderedList ...egdsSpannableList ...creditCardSpannableText }  fragment creditCardBenefitHeaderDetails on CreditCardBenefitHeaderDetails { title { title icon { __typename ...icon } } description { __typename ...creditCardApplicationTextField } }  fragment creditCardBenefitContent on CreditCardBenefitContent { accessibility content { __typename ...creditCardBenefitHeaderDetails } }  fragment creditCardApplicationFormBenefitHeader on CreditCardApplicationBenefitHeader { cardLink { __typename ...egdsInlineLink } disclaimer { __typename ...egdsSpannableText } earningDetails { __typename ...creditCardBenefitHeaderDetails } footer headingDetails { __typename ...creditCardBenefitContent } image { __typename ...image } links { __typename ...egdsInlineLink } }  fragment creditCardApplicationFormHeader on CreditCardApplicationFormHeader { __typename ...creditCardBanner ...creditCardApplicationFormBenefitHeader }  fragment creditCardInfoBox on CreditCardInfoBox { text icon { __typename ...icon } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment creditCardCtaButton on CreditCardCtaButton { __typename action { __typename ...uiLinkAction } button { __typename ...egdsButton } }  fragment creditCardSheetContent on CreditCardSheetContent { title content { paragraph title } }  fragment creditCardInputLink on CreditCardInputLink { button { __typename ...creditCardCtaButton } content { __typename ...creditCardSheetContent } sheet { closeText } }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsRangeInputValidationFragment on EGDSRangeInputValidation { max min }  fragment egdsRequiredInputValidationFragment on EGDSRequiredInputValidation { errorMessage }  fragment egdsCreditCardInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment ...egdsRangeInputValidationFragment ...egdsRequiredInputValidationFragment }  fragment egdsCreditCardApplicationTextInputField on EGDSTextInputField { value autofill egdsElementId errorMessage instructions label value required readOnly validations { __typename ...egdsCreditCardInputValidation } rightIcon { __typename ...icon } }  fragment egdsCreditCardApplicationBasicCheckBox on EGDSBasicCheckBox { description egdsElementId enabled errorMessage egdsText: label { text } name needed: required state }  fragment egdsRadioButton on EGDSRadioButton { description disabled label labelSuffix value }  fragment egdsCreditCardApplicationRadioGroup on EGDSRadioGroup { errorMessage groupName groupLabel: label selected buttons: options { __typename ...egdsRadioButton } }  fragment egdsCreditCardApplicationBasicSelect on EGDSBasicSelect { egdsElementId required errorMessage selectLabel: label options { value label selected } }  fragment egdsCreditCardApplicationNumberInputField on EGDSNumberInputField { title: label value placeholder required readOnly errorMessage instructions egdsElementId validations { __typename ...egdsCreditCardInputValidation } rightIcon { __typename ...icon } leftIcon { __typename ...icon } }  fragment creditCardApplicationFormMaskedNumberInputField on CreditCardApplicationFormMaskedNumberInputField { input { __typename ...egdsCreditCardApplicationNumberInputField } masking }  fragment creditCardDateInputField on CreditCardDateInputField { day { __typename ...egdsCreditCardApplicationNumberInputField } egdsElementId month { __typename ...egdsCreditCardApplicationNumberInputField } validations { __typename ...egdsCreditCardInputValidation } year { __typename ...egdsCreditCardApplicationNumberInputField } }  fragment creditCardInputFieldRemoteValidation on CreditCardInputFieldRemoteValidation { inputField { __typename ...creditCardApplicationFormMaskedNumberInputField } validationType }  fragment creditCardApplicationFormModuleField on CreditCardApplicationFormModuleField { __typename ...egdsCreditCardApplicationTextInputField ...egdsCreditCardApplicationBasicCheckBox ...egdsCreditCardApplicationRadioGroup ...egdsCreditCardApplicationBasicSelect ...egdsCreditCardApplicationNumberInputField ...creditCardApplicationFormMaskedNumberInputField ...creditCardDateInputField ...creditCardInputFieldRemoteValidation }  fragment creditCardApplicationFormModuleInput on CreditCardApplicationFormModuleInput { infoBox { __typename ...creditCardInfoBox } link { __typename ...creditCardInputLink } input { __typename ...creditCardApplicationFormModuleField } }  fragment creditCardVisibleConditions on CreditCardApplicationFormVisibilityCondition { operation fieldId: left fieldValue: right }  fragment creditCardApplicationFormModule on CreditCardApplicationFormModule { description inputFields { __typename ...creditCardApplicationFormModuleInput } heading isRequired moduleId parentId title visibilityConditions { __typename ...creditCardVisibleConditions } visible }  fragment creditCardInactivityAndTimeout on CreditCardApplicationInactivityAndTimeout { inactivityWarningSeconds expiringSessionTimerSeconds inactivityWarningScreen { title content counter { __typename ...egdsGraphicText } buttons { __typename ...creditCardCtaButton } } sessionTimeoutScreen { title content buttons { __typename ...creditCardCtaButton } } }  fragment creditCardApplicationEarlyExitDialog on CreditCardApplicationEarlyExitDialog { title texts: text buttons { __typename ...creditCardCtaButton } }  fragment creditCardConsentAndCta on CreditCardConsentAndCta { consent { __typename ...egdsSpannableText } buttons { __typename ...creditCardCtaButton } }  fragment creditCardApplicationFormScreen on CreditCardApplicationFormScreen { toolbarTitle title subtitles requiredLabel { __typename ...egdsSpannableText } header { __typename ...creditCardApplicationFormHeader } modules { __typename ...creditCardApplicationFormModule } inactivityAndTimeout { __typename ...creditCardInactivityAndTimeout } earlyExitDialog { __typename ...creditCardApplicationEarlyExitDialog } consentAndCta { __typename ...creditCardConsentAndCta } }";
        }

        public Companion() {
        }
    }

    /* compiled from: CreditCardApplicationFormScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r$b;", "", "", "__typename", "Lre/am;", "creditCardApplicationFormScreen", "<init>", "(Ljava/lang/String;Lre/am;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/am;", "()Lre/am;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r$b, reason: from toString */
    public static final /* data */ class CreditCardApplicationFormScreen {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final re.CreditCardApplicationFormScreen creditCardApplicationFormScreen;

        public CreditCardApplicationFormScreen(@NotNull String __typename, re.CreditCardApplicationFormScreen creditCardApplicationFormScreen) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.creditCardApplicationFormScreen = creditCardApplicationFormScreen;
        }

        /* renamed from: a, reason: from getter */
        public final re.CreditCardApplicationFormScreen getCreditCardApplicationFormScreen() {
            return this.creditCardApplicationFormScreen;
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
            if (!(other instanceof CreditCardApplicationFormScreen)) {
                return false;
            }
            CreditCardApplicationFormScreen creditCardApplicationFormScreen = (CreditCardApplicationFormScreen) other;
            return Intrinsics.m123810e(this.__typename, creditCardApplicationFormScreen.__typename) && Intrinsics.m123810e(this.creditCardApplicationFormScreen, creditCardApplicationFormScreen.creditCardApplicationFormScreen);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            re.CreditCardApplicationFormScreen creditCardApplicationFormScreen = this.creditCardApplicationFormScreen;
            return iHashCode + (creditCardApplicationFormScreen == null ? 0 : creditCardApplicationFormScreen.hashCode());
        }

        @NotNull
        public String toString() {
            return "CreditCardApplicationFormScreen(__typename=" + this.__typename + ", creditCardApplicationFormScreen=" + this.creditCardApplicationFormScreen + ")";
        }
    }

    /* compiled from: CreditCardApplicationFormScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/r$c;", "Lma/y0$a;", "Lwb/r$b;", "creditCardApplicationFormScreen", "<init>", "(Lwb/r$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/r$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/r$b;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final CreditCardApplicationFormScreen creditCardApplicationFormScreen;

        public Data(CreditCardApplicationFormScreen creditCardApplicationFormScreen) {
            this.creditCardApplicationFormScreen = creditCardApplicationFormScreen;
        }

        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationFormScreen getCreditCardApplicationFormScreen() {
            return this.creditCardApplicationFormScreen;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.creditCardApplicationFormScreen, ((Data) other).creditCardApplicationFormScreen);
        }

        public int hashCode() {
            CreditCardApplicationFormScreen creditCardApplicationFormScreen = this.creditCardApplicationFormScreen;
            if (creditCardApplicationFormScreen == null) {
                return 0;
            }
            return creditCardApplicationFormScreen.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(creditCardApplicationFormScreen=" + this.creditCardApplicationFormScreen + ")";
        }
    }

    public CreditCardApplicationFormScreenQuery(@NotNull ContextInput context, @NotNull CreditCardApplicationFormScreenQueryInput input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        this.context = context;
        this.input = input;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82059h4.f339180a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CreditCardApplicationFormScreenQueryInput getInput() {
        return this.input;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248986a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardApplicationFormScreenQuery)) {
            return false;
        }
        CreditCardApplicationFormScreenQuery creditCardApplicationFormScreenQuery = (CreditCardApplicationFormScreenQuery) other;
        return Intrinsics.m123810e(this.context, creditCardApplicationFormScreenQuery.context) && Intrinsics.m123810e(this.input, creditCardApplicationFormScreenQuery.input);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.input.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "4f956cff38aaa7cf466339d2021e12182c60d8762c5995787c3008197891f5c8";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CreditCardApplicationFormScreen";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79548r.f328173a.m250724a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82079i4.f339238a.m259721a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CreditCardApplicationFormScreenQuery(context=" + this.context + ", input=" + this.input + ")";
    }
}
