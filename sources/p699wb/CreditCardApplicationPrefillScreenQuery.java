package p699wb;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import md0.CreditCardApplicationPrefillQueryInput;
import md0.pa0;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p706wj.C79550s;
import p734xb.C82138l4;
import p734xb.C82278s4;
import qa.InterfaceC62145g;
import re.CreditCardApplicationEarlyExitDialog;
import re.CreditCardApplicationFormHeader;
import re.CreditCardApplicationFormMaskedNumberInputField;
import re.CreditCardCtaButton;
import re.CreditCardExpandoPeek;
import re.CreditCardInactivityAndTimeout;
import re.EgdsCreditCardApplicationNumberInputField;

/* compiled from: CreditCardApplicationPrefillScreenQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\n,+-./01%2(B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u00063"}, m122960d2 = {"Lwb/s;", "Lma/y0;", "Lwb/s$d;", "Lmd0/u40;", "context", "Lmd0/r70;", "input", "<init>", "(Lmd0/u40;Lmd0/r70;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/r70;", "()Lmd0/r70;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "e", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.s, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CreditCardApplicationPrefillScreenQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f325495d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final CreditCardApplicationPrefillQueryInput input;

    /* compiled from: CreditCardApplicationPrefillScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/s$a;", "", "", "__typename", "Lre/mn;", "creditCardCtaButton", "<init>", "(Ljava/lang/String;Lre/mn;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/mn;", "()Lre/mn;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.s$a, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardCtaButton creditCardCtaButton;

        public Button(@NotNull String __typename, @NotNull CreditCardCtaButton creditCardCtaButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardCtaButton, "creditCardCtaButton");
            this.__typename = __typename;
            this.creditCardCtaButton = creditCardCtaButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardCtaButton getCreditCardCtaButton() {
            return this.creditCardCtaButton;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.creditCardCtaButton, button.creditCardCtaButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardCtaButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", creditCardCtaButton=" + this.creditCardCtaButton + ")";
        }
    }

    /* compiled from: CreditCardApplicationPrefillScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/s$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.s$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m249125a() {
            return "query CreditCardApplicationPrefillScreen($context: ContextInput!, $input: CreditCardApplicationPrefillQueryInput!) { creditCardApplicationPrefillScreen(context: $context, input: $input) { acquisitionId toolbarTitle header { __typename ...creditCardApplicationFormHeader } cardType inactivityAndTimeout { __typename ...creditCardInactivityAndTimeout } title subtitles phoneNumber { __typename ...creditCardApplicationFormMaskedNumberInputField } phoneNumberDescriptionExpando { __typename ...creditCardExpandoPeek } ssnItinInputField { __typename ...egdsCreditCardApplicationNumberInputField } buttons { __typename ...creditCardCtaButton } earlyExitDialog { __typename ...creditCardApplicationEarlyExitDialog } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment creditCardPlainText on EGDSPlainText { __typename text accessibility }  fragment creditCardStylizedText on EGDSStylizedText { __typename text decorative theme weight size }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment creditCardNoWrapText on CreditCardNoWrapText { noWrapText: text { __typename ...egdsStylizedText } }  fragment creditCardSpannableText on CreditCardSpannableText { __typename egdsElementId inlineContent { __typename ...creditCardPlainText ...creditCardStylizedText ...egdsInlineLink ...creditCardNoWrapText } spannableAccessibility: accessibility }  fragment creditCardBanner on CreditCardApplicationBanner { image { __typename ...image } headingBanner: heading { __typename ...creditCardSpannableText } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsOrderedList on EGDSOrderedList { size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment homeTextLinkListItem on HomeTextLinkListItem { text subText action { __typename ...uiLinkAction } }  fragment egdsTextIconListItem on EGDSTextIconListItem { text style icon { __typename ...icon } nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsTextIconLinkListItem on EGDSTextIconLinkListItem { action { accessibility analytics { __typename ...clientSideAnalytics } resource { __typename ...uri } target } icon { __typename ...icon } text }  fragment egdsUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem ...homeTextLinkListItem ...egdsTextIconListItem ...egdsTextIconLinkListItem } __typename }  fragment egdsSpannableListItem on EGDSSpannableListItem { __typename text { __typename ...egdsSpannableText } }  fragment egdsSpannableList on EGDSSpannableList { __typename items { __typename ...egdsSpannableListItem } listType }  fragment creditCardApplicationTextField on CreditCardApplicationTextField { __typename ...egdsBulletedList ...egdsOrderedList ...egdsPlainText ...egdsSpannableText ...egdsStandardLink ...egdsUnorderedList ...egdsSpannableList ...creditCardSpannableText }  fragment creditCardBenefitHeaderDetails on CreditCardBenefitHeaderDetails { title { title icon { __typename ...icon } } description { __typename ...creditCardApplicationTextField } }  fragment creditCardBenefitContent on CreditCardBenefitContent { accessibility content { __typename ...creditCardBenefitHeaderDetails } }  fragment creditCardApplicationFormBenefitHeader on CreditCardApplicationBenefitHeader { cardLink { __typename ...egdsInlineLink } disclaimer { __typename ...egdsSpannableText } earningDetails { __typename ...creditCardBenefitHeaderDetails } footer headingDetails { __typename ...creditCardBenefitContent } image { __typename ...image } links { __typename ...egdsInlineLink } }  fragment creditCardApplicationFormHeader on CreditCardApplicationFormHeader { __typename ...creditCardBanner ...creditCardApplicationFormBenefitHeader }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment creditCardCtaButton on CreditCardCtaButton { __typename action { __typename ...uiLinkAction } button { __typename ...egdsButton } }  fragment creditCardInactivityAndTimeout on CreditCardApplicationInactivityAndTimeout { inactivityWarningSeconds expiringSessionTimerSeconds inactivityWarningScreen { title content counter { __typename ...egdsGraphicText } buttons { __typename ...creditCardCtaButton } } sessionTimeoutScreen { title content buttons { __typename ...creditCardCtaButton } } }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsRangeInputValidationFragment on EGDSRangeInputValidation { max min }  fragment egdsRequiredInputValidationFragment on EGDSRequiredInputValidation { errorMessage }  fragment egdsCreditCardInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment ...egdsRangeInputValidationFragment ...egdsRequiredInputValidationFragment }  fragment egdsCreditCardApplicationNumberInputField on EGDSNumberInputField { title: label value placeholder required readOnly errorMessage instructions egdsElementId validations { __typename ...egdsCreditCardInputValidation } rightIcon { __typename ...icon } leftIcon { __typename ...icon } }  fragment creditCardApplicationFormMaskedNumberInputField on CreditCardApplicationFormMaskedNumberInputField { input { __typename ...egdsCreditCardApplicationNumberInputField } masking }  fragment egdsExpandoPeekFragment on EGDSExpandoPeek { expandedLabel collapsedLabel expanded collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } expandedAccessibilityText collapsedAccessibilityText items lines }  fragment creditCardExpandoPeek on CreditCardExpandoPeek { expando { __typename ...egdsExpandoPeekFragment } content { __typename ...creditCardSpannableText } }  fragment creditCardApplicationEarlyExitDialog on CreditCardApplicationEarlyExitDialog { title texts: text buttons { __typename ...creditCardCtaButton } }";
        }

        public Companion() {
        }
    }

    /* compiled from: CreditCardApplicationPrefillScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\f\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010$\u001a\u0004\b&\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b'\u0010-R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010$\u001a\u0004\b1\u0010\u001bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b2\u00108R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b6\u0010;R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b4\u0010<\u001a\u0004\b9\u0010=R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\f8\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b%\u00105R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b&\u0010>\u001a\u0004\b+\u0010?¨\u0006@"}, m122960d2 = {"Lwb/s$c;", "", "", "acquisitionId", "toolbarTitle", "Lwb/s$f;", "header", "Lmd0/pa0;", "cardType", "Lwb/s$g;", "inactivityAndTimeout", "title", "", "subtitles", "Lwb/s$h;", "phoneNumber", "Lwb/s$i;", "phoneNumberDescriptionExpando", "Lwb/s$j;", "ssnItinInputField", "Lwb/s$a;", OTUXParamsKeys.OT_UX_BUTTONS, "Lwb/s$e;", "earlyExitDialog", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lwb/s$f;Lmd0/pa0;Lwb/s$g;Ljava/lang/String;Ljava/util/List;Lwb/s$h;Lwb/s$i;Lwb/s$j;Ljava/util/List;Lwb/s$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "l", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/s$f;", "e", "()Lwb/s$f;", "d", "Lmd0/pa0;", "()Lmd0/pa0;", "Lwb/s$g;", PhoneLaunchActivity.TAG, "()Lwb/s$g;", "k", "g", "Ljava/util/List;", "j", "()Ljava/util/List;", "h", "Lwb/s$h;", "()Lwb/s$h;", "i", "Lwb/s$i;", "()Lwb/s$i;", "Lwb/s$j;", "()Lwb/s$j;", "Lwb/s$e;", "()Lwb/s$e;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.s$c, reason: from toString */
    public static final /* data */ class CreditCardApplicationPrefillScreen {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String acquisitionId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String toolbarTitle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Header header;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final pa0 cardType;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final InactivityAndTimeout inactivityAndTimeout;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> subtitles;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final PhoneNumber phoneNumber;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final PhoneNumberDescriptionExpando phoneNumberDescriptionExpando;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final SsnItinInputField ssnItinInputField;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Button> buttons;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final EarlyExitDialog earlyExitDialog;

        public CreditCardApplicationPrefillScreen(@NotNull String acquisitionId, @NotNull String toolbarTitle, @NotNull Header header, @NotNull pa0 cardType, @NotNull InactivityAndTimeout inactivityAndTimeout, @NotNull String title, @NotNull List<String> subtitles, @NotNull PhoneNumber phoneNumber, @NotNull PhoneNumberDescriptionExpando phoneNumberDescriptionExpando, @NotNull SsnItinInputField ssnItinInputField, @NotNull List<Button> buttons, @NotNull EarlyExitDialog earlyExitDialog) {
            Intrinsics.checkNotNullParameter(acquisitionId, "acquisitionId");
            Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(cardType, "cardType");
            Intrinsics.checkNotNullParameter(inactivityAndTimeout, "inactivityAndTimeout");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitles, "subtitles");
            Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
            Intrinsics.checkNotNullParameter(phoneNumberDescriptionExpando, "phoneNumberDescriptionExpando");
            Intrinsics.checkNotNullParameter(ssnItinInputField, "ssnItinInputField");
            Intrinsics.checkNotNullParameter(buttons, "buttons");
            Intrinsics.checkNotNullParameter(earlyExitDialog, "earlyExitDialog");
            this.acquisitionId = acquisitionId;
            this.toolbarTitle = toolbarTitle;
            this.header = header;
            this.cardType = cardType;
            this.inactivityAndTimeout = inactivityAndTimeout;
            this.title = title;
            this.subtitles = subtitles;
            this.phoneNumber = phoneNumber;
            this.phoneNumberDescriptionExpando = phoneNumberDescriptionExpando;
            this.ssnItinInputField = ssnItinInputField;
            this.buttons = buttons;
            this.earlyExitDialog = earlyExitDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAcquisitionId() {
            return this.acquisitionId;
        }

        @NotNull
        /* renamed from: b */
        public final List<Button> m249127b() {
            return this.buttons;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final pa0 getCardType() {
            return this.cardType;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final EarlyExitDialog getEarlyExitDialog() {
            return this.earlyExitDialog;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Header getHeader() {
            return this.header;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreditCardApplicationPrefillScreen)) {
                return false;
            }
            CreditCardApplicationPrefillScreen creditCardApplicationPrefillScreen = (CreditCardApplicationPrefillScreen) other;
            return Intrinsics.m123810e(this.acquisitionId, creditCardApplicationPrefillScreen.acquisitionId) && Intrinsics.m123810e(this.toolbarTitle, creditCardApplicationPrefillScreen.toolbarTitle) && Intrinsics.m123810e(this.header, creditCardApplicationPrefillScreen.header) && this.cardType == creditCardApplicationPrefillScreen.cardType && Intrinsics.m123810e(this.inactivityAndTimeout, creditCardApplicationPrefillScreen.inactivityAndTimeout) && Intrinsics.m123810e(this.title, creditCardApplicationPrefillScreen.title) && Intrinsics.m123810e(this.subtitles, creditCardApplicationPrefillScreen.subtitles) && Intrinsics.m123810e(this.phoneNumber, creditCardApplicationPrefillScreen.phoneNumber) && Intrinsics.m123810e(this.phoneNumberDescriptionExpando, creditCardApplicationPrefillScreen.phoneNumberDescriptionExpando) && Intrinsics.m123810e(this.ssnItinInputField, creditCardApplicationPrefillScreen.ssnItinInputField) && Intrinsics.m123810e(this.buttons, creditCardApplicationPrefillScreen.buttons) && Intrinsics.m123810e(this.earlyExitDialog, creditCardApplicationPrefillScreen.earlyExitDialog);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final InactivityAndTimeout getInactivityAndTimeout() {
            return this.inactivityAndTimeout;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final PhoneNumber getPhoneNumber() {
            return this.phoneNumber;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final PhoneNumberDescriptionExpando getPhoneNumberDescriptionExpando() {
            return this.phoneNumberDescriptionExpando;
        }

        public int hashCode() {
            return (((((((((((((((((((((this.acquisitionId.hashCode() * 31) + this.toolbarTitle.hashCode()) * 31) + this.header.hashCode()) * 31) + this.cardType.hashCode()) * 31) + this.inactivityAndTimeout.hashCode()) * 31) + this.title.hashCode()) * 31) + this.subtitles.hashCode()) * 31) + this.phoneNumber.hashCode()) * 31) + this.phoneNumberDescriptionExpando.hashCode()) * 31) + this.ssnItinInputField.hashCode()) * 31) + this.buttons.hashCode()) * 31) + this.earlyExitDialog.hashCode();
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final SsnItinInputField getSsnItinInputField() {
            return this.ssnItinInputField;
        }

        @NotNull
        /* renamed from: j */
        public final List<String> m249135j() {
            return this.subtitles;
        }

        @NotNull
        /* renamed from: k, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: l, reason: from getter */
        public final String getToolbarTitle() {
            return this.toolbarTitle;
        }

        @NotNull
        public String toString() {
            return "CreditCardApplicationPrefillScreen(acquisitionId=" + this.acquisitionId + ", toolbarTitle=" + this.toolbarTitle + ", header=" + this.header + ", cardType=" + this.cardType + ", inactivityAndTimeout=" + this.inactivityAndTimeout + ", title=" + this.title + ", subtitles=" + this.subtitles + ", phoneNumber=" + this.phoneNumber + ", phoneNumberDescriptionExpando=" + this.phoneNumberDescriptionExpando + ", ssnItinInputField=" + this.ssnItinInputField + ", buttons=" + this.buttons + ", earlyExitDialog=" + this.earlyExitDialog + ")";
        }
    }

    /* compiled from: CreditCardApplicationPrefillScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/s$d;", "Lma/y0$a;", "Lwb/s$c;", "creditCardApplicationPrefillScreen", "<init>", "(Lwb/s$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/s$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/s$c;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.s$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final CreditCardApplicationPrefillScreen creditCardApplicationPrefillScreen;

        public Data(CreditCardApplicationPrefillScreen creditCardApplicationPrefillScreen) {
            this.creditCardApplicationPrefillScreen = creditCardApplicationPrefillScreen;
        }

        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationPrefillScreen getCreditCardApplicationPrefillScreen() {
            return this.creditCardApplicationPrefillScreen;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.creditCardApplicationPrefillScreen, ((Data) other).creditCardApplicationPrefillScreen);
        }

        public int hashCode() {
            CreditCardApplicationPrefillScreen creditCardApplicationPrefillScreen = this.creditCardApplicationPrefillScreen;
            if (creditCardApplicationPrefillScreen == null) {
                return 0;
            }
            return creditCardApplicationPrefillScreen.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(creditCardApplicationPrefillScreen=" + this.creditCardApplicationPrefillScreen + ")";
        }
    }

    /* compiled from: CreditCardApplicationPrefillScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/s$e;", "", "", "__typename", "Lre/vk;", "creditCardApplicationEarlyExitDialog", "<init>", "(Ljava/lang/String;Lre/vk;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/vk;", "()Lre/vk;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.s$e, reason: from toString */
    public static final /* data */ class EarlyExitDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardApplicationEarlyExitDialog creditCardApplicationEarlyExitDialog;

        public EarlyExitDialog(@NotNull String __typename, @NotNull CreditCardApplicationEarlyExitDialog creditCardApplicationEarlyExitDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardApplicationEarlyExitDialog, "creditCardApplicationEarlyExitDialog");
            this.__typename = __typename;
            this.creditCardApplicationEarlyExitDialog = creditCardApplicationEarlyExitDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationEarlyExitDialog getCreditCardApplicationEarlyExitDialog() {
            return this.creditCardApplicationEarlyExitDialog;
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
            if (!(other instanceof EarlyExitDialog)) {
                return false;
            }
            EarlyExitDialog earlyExitDialog = (EarlyExitDialog) other;
            return Intrinsics.m123810e(this.__typename, earlyExitDialog.__typename) && Intrinsics.m123810e(this.creditCardApplicationEarlyExitDialog, earlyExitDialog.creditCardApplicationEarlyExitDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardApplicationEarlyExitDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "EarlyExitDialog(__typename=" + this.__typename + ", creditCardApplicationEarlyExitDialog=" + this.creditCardApplicationEarlyExitDialog + ")";
        }
    }

    /* compiled from: CreditCardApplicationPrefillScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/s$f;", "", "", "__typename", "Lre/kl;", "creditCardApplicationFormHeader", "<init>", "(Ljava/lang/String;Lre/kl;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kl;", "()Lre/kl;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.s$f, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardApplicationFormHeader creditCardApplicationFormHeader;

        public Header(@NotNull String __typename, @NotNull CreditCardApplicationFormHeader creditCardApplicationFormHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardApplicationFormHeader, "creditCardApplicationFormHeader");
            this.__typename = __typename;
            this.creditCardApplicationFormHeader = creditCardApplicationFormHeader;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationFormHeader getCreditCardApplicationFormHeader() {
            return this.creditCardApplicationFormHeader;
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
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.m123810e(this.__typename, header.__typename) && Intrinsics.m123810e(this.creditCardApplicationFormHeader, header.creditCardApplicationFormHeader);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardApplicationFormHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(__typename=" + this.__typename + ", creditCardApplicationFormHeader=" + this.creditCardApplicationFormHeader + ")";
        }
    }

    /* compiled from: CreditCardApplicationPrefillScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/s$g;", "", "", "__typename", "Lre/oo;", "creditCardInactivityAndTimeout", "<init>", "(Ljava/lang/String;Lre/oo;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/oo;", "()Lre/oo;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.s$g, reason: from toString */
    public static final /* data */ class InactivityAndTimeout {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardInactivityAndTimeout creditCardInactivityAndTimeout;

        public InactivityAndTimeout(@NotNull String __typename, @NotNull CreditCardInactivityAndTimeout creditCardInactivityAndTimeout) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardInactivityAndTimeout, "creditCardInactivityAndTimeout");
            this.__typename = __typename;
            this.creditCardInactivityAndTimeout = creditCardInactivityAndTimeout;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardInactivityAndTimeout getCreditCardInactivityAndTimeout() {
            return this.creditCardInactivityAndTimeout;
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
            if (!(other instanceof InactivityAndTimeout)) {
                return false;
            }
            InactivityAndTimeout inactivityAndTimeout = (InactivityAndTimeout) other;
            return Intrinsics.m123810e(this.__typename, inactivityAndTimeout.__typename) && Intrinsics.m123810e(this.creditCardInactivityAndTimeout, inactivityAndTimeout.creditCardInactivityAndTimeout);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardInactivityAndTimeout.hashCode();
        }

        @NotNull
        public String toString() {
            return "InactivityAndTimeout(__typename=" + this.__typename + ", creditCardInactivityAndTimeout=" + this.creditCardInactivityAndTimeout + ")";
        }
    }

    /* compiled from: CreditCardApplicationPrefillScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/s$h;", "", "", "__typename", "Lre/ml;", "creditCardApplicationFormMaskedNumberInputField", "<init>", "(Ljava/lang/String;Lre/ml;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ml;", "()Lre/ml;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.s$h, reason: from toString */
    public static final /* data */ class PhoneNumber {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardApplicationFormMaskedNumberInputField creditCardApplicationFormMaskedNumberInputField;

        public PhoneNumber(@NotNull String __typename, @NotNull CreditCardApplicationFormMaskedNumberInputField creditCardApplicationFormMaskedNumberInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardApplicationFormMaskedNumberInputField, "creditCardApplicationFormMaskedNumberInputField");
            this.__typename = __typename;
            this.creditCardApplicationFormMaskedNumberInputField = creditCardApplicationFormMaskedNumberInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationFormMaskedNumberInputField getCreditCardApplicationFormMaskedNumberInputField() {
            return this.creditCardApplicationFormMaskedNumberInputField;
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
            if (!(other instanceof PhoneNumber)) {
                return false;
            }
            PhoneNumber phoneNumber = (PhoneNumber) other;
            return Intrinsics.m123810e(this.__typename, phoneNumber.__typename) && Intrinsics.m123810e(this.creditCardApplicationFormMaskedNumberInputField, phoneNumber.creditCardApplicationFormMaskedNumberInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardApplicationFormMaskedNumberInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "PhoneNumber(__typename=" + this.__typename + ", creditCardApplicationFormMaskedNumberInputField=" + this.creditCardApplicationFormMaskedNumberInputField + ")";
        }
    }

    /* compiled from: CreditCardApplicationPrefillScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/s$i;", "", "", "__typename", "Lre/ko;", "creditCardExpandoPeek", "<init>", "(Ljava/lang/String;Lre/ko;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ko;", "()Lre/ko;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.s$i, reason: from toString */
    public static final /* data */ class PhoneNumberDescriptionExpando {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardExpandoPeek creditCardExpandoPeek;

        public PhoneNumberDescriptionExpando(@NotNull String __typename, @NotNull CreditCardExpandoPeek creditCardExpandoPeek) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardExpandoPeek, "creditCardExpandoPeek");
            this.__typename = __typename;
            this.creditCardExpandoPeek = creditCardExpandoPeek;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardExpandoPeek getCreditCardExpandoPeek() {
            return this.creditCardExpandoPeek;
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
            if (!(other instanceof PhoneNumberDescriptionExpando)) {
                return false;
            }
            PhoneNumberDescriptionExpando phoneNumberDescriptionExpando = (PhoneNumberDescriptionExpando) other;
            return Intrinsics.m123810e(this.__typename, phoneNumberDescriptionExpando.__typename) && Intrinsics.m123810e(this.creditCardExpandoPeek, phoneNumberDescriptionExpando.creditCardExpandoPeek);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardExpandoPeek.hashCode();
        }

        @NotNull
        public String toString() {
            return "PhoneNumberDescriptionExpando(__typename=" + this.__typename + ", creditCardExpandoPeek=" + this.creditCardExpandoPeek + ")";
        }
    }

    /* compiled from: CreditCardApplicationPrefillScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/s$j;", "", "", "__typename", "Lre/ys;", "egdsCreditCardApplicationNumberInputField", "<init>", "(Ljava/lang/String;Lre/ys;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ys;", "()Lre/ys;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.s$j, reason: from toString */
    public static final /* data */ class SsnItinInputField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsCreditCardApplicationNumberInputField egdsCreditCardApplicationNumberInputField;

        public SsnItinInputField(@NotNull String __typename, @NotNull EgdsCreditCardApplicationNumberInputField egdsCreditCardApplicationNumberInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsCreditCardApplicationNumberInputField, "egdsCreditCardApplicationNumberInputField");
            this.__typename = __typename;
            this.egdsCreditCardApplicationNumberInputField = egdsCreditCardApplicationNumberInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsCreditCardApplicationNumberInputField getEgdsCreditCardApplicationNumberInputField() {
            return this.egdsCreditCardApplicationNumberInputField;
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
            if (!(other instanceof SsnItinInputField)) {
                return false;
            }
            SsnItinInputField ssnItinInputField = (SsnItinInputField) other;
            return Intrinsics.m123810e(this.__typename, ssnItinInputField.__typename) && Intrinsics.m123810e(this.egdsCreditCardApplicationNumberInputField, ssnItinInputField.egdsCreditCardApplicationNumberInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsCreditCardApplicationNumberInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "SsnItinInputField(__typename=" + this.__typename + ", egdsCreditCardApplicationNumberInputField=" + this.egdsCreditCardApplicationNumberInputField + ")";
        }
    }

    public CreditCardApplicationPrefillScreenQuery(@NotNull ContextInput context, @NotNull CreditCardApplicationPrefillQueryInput input) {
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
        return C46463b.m146340d(C82138l4.f339401a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CreditCardApplicationPrefillQueryInput getInput() {
        return this.input;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m249125a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardApplicationPrefillScreenQuery)) {
            return false;
        }
        CreditCardApplicationPrefillScreenQuery creditCardApplicationPrefillScreenQuery = (CreditCardApplicationPrefillScreenQuery) other;
        return Intrinsics.m123810e(this.context, creditCardApplicationPrefillScreenQuery.context) && Intrinsics.m123810e(this.input, creditCardApplicationPrefillScreenQuery.input);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.input.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "7a4c4fde152300e5c5baee64fa6f0ee041791a20e1f0df3098338c6506778acf";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CreditCardApplicationPrefillScreen";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79550s.f328238a.m250726a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82278s4.f339781a.m260092a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CreditCardApplicationPrefillScreenQuery(context=" + this.context + ", input=" + this.input + ")";
    }
}
