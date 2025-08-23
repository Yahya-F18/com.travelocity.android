package p699wb;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsToast;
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
import md0.CreditCardApplicationConfirmIdentityScreenInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p706wj.C79546q;
import p734xb.C82019f4;
import p734xb.C82353w3;
import qa.InterfaceC62145g;
import re.CreditCardApplicationEarlyExitDialog;
import re.CreditCardApplicationFormHeader;
import re.CreditCardCtaButton;
import re.CreditCardInactivityAndTimeout;
import re.CreditCardPlainText;
import re.EgdsCreditCardApplicationNumberInputField;

/* compiled from: CreditCardApplicationConfirmIdentityScreenQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\f,+-./%01234(B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u00065"}, m122960d2 = {"Lwb/q;", "Lma/y0;", "Lwb/q$d;", "Lmd0/u40;", "context", "Lmd0/u60;", "input", "<init>", "(Lmd0/u40;Lmd0/u60;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/u60;", "()Lmd0/u60;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "g", "h", PhoneLaunchActivity.TAG, "i", "k", "l", "j", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.q, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CreditCardApplicationConfirmIdentityScreenQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f325312d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final CreditCardApplicationConfirmIdentityScreenInput input;

    /* compiled from: CreditCardApplicationConfirmIdentityScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/q$a;", "", "", "__typename", "Lre/mn;", "creditCardCtaButton", "<init>", "(Ljava/lang/String;Lre/mn;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/mn;", "()Lre/mn;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.q$a, reason: from toString */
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

    /* compiled from: CreditCardApplicationConfirmIdentityScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/q$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.q$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248946a() {
            return "query CreditCardApplicationConfirmIdentityScreen($context: ContextInput!, $input: CreditCardApplicationConfirmIdentityScreenInput!) { creditCardApplicationConfirmIdentityScreen(context: $context, input: $input) { toolbarTitle description { __typename ...creditCardPlainText } header { __typename ...creditCardApplicationFormHeader } inactivityAndTimeout { __typename ...creditCardInactivityAndTimeout } title buttons { __typename ...creditCardCtaButton } earlyExitDialog { __typename ...creditCardApplicationEarlyExitDialog } requestNewSecurityCode { __typename ...creditCardCtaButton } securityCodeNotReceived { __typename ...creditCardPlainText } securityCodeRequestToast { __typename ...egdsToast } securityCode { __typename ...egdsCreditCardApplicationNumberInputField } footer } }  fragment creditCardPlainText on EGDSPlainText { __typename text accessibility }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment creditCardStylizedText on EGDSStylizedText { __typename text decorative theme weight size }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment creditCardNoWrapText on CreditCardNoWrapText { noWrapText: text { __typename ...egdsStylizedText } }  fragment creditCardSpannableText on CreditCardSpannableText { __typename egdsElementId inlineContent { __typename ...creditCardPlainText ...creditCardStylizedText ...egdsInlineLink ...creditCardNoWrapText } spannableAccessibility: accessibility }  fragment creditCardBanner on CreditCardApplicationBanner { image { __typename ...image } headingBanner: heading { __typename ...creditCardSpannableText } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsOrderedList on EGDSOrderedList { size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment homeTextLinkListItem on HomeTextLinkListItem { text subText action { __typename ...uiLinkAction } }  fragment egdsTextIconListItem on EGDSTextIconListItem { text style icon { __typename ...icon } nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsTextIconLinkListItem on EGDSTextIconLinkListItem { action { accessibility analytics { __typename ...clientSideAnalytics } resource { __typename ...uri } target } icon { __typename ...icon } text }  fragment egdsUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem ...homeTextLinkListItem ...egdsTextIconListItem ...egdsTextIconLinkListItem } __typename }  fragment egdsSpannableListItem on EGDSSpannableListItem { __typename text { __typename ...egdsSpannableText } }  fragment egdsSpannableList on EGDSSpannableList { __typename items { __typename ...egdsSpannableListItem } listType }  fragment creditCardApplicationTextField on CreditCardApplicationTextField { __typename ...egdsBulletedList ...egdsOrderedList ...egdsPlainText ...egdsSpannableText ...egdsStandardLink ...egdsUnorderedList ...egdsSpannableList ...creditCardSpannableText }  fragment creditCardBenefitHeaderDetails on CreditCardBenefitHeaderDetails { title { title icon { __typename ...icon } } description { __typename ...creditCardApplicationTextField } }  fragment creditCardBenefitContent on CreditCardBenefitContent { accessibility content { __typename ...creditCardBenefitHeaderDetails } }  fragment creditCardApplicationFormBenefitHeader on CreditCardApplicationBenefitHeader { cardLink { __typename ...egdsInlineLink } disclaimer { __typename ...egdsSpannableText } earningDetails { __typename ...creditCardBenefitHeaderDetails } footer headingDetails { __typename ...creditCardBenefitContent } image { __typename ...image } links { __typename ...egdsInlineLink } }  fragment creditCardApplicationFormHeader on CreditCardApplicationFormHeader { __typename ...creditCardBanner ...creditCardApplicationFormBenefitHeader }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment creditCardCtaButton on CreditCardCtaButton { __typename action { __typename ...uiLinkAction } button { __typename ...egdsButton } }  fragment creditCardInactivityAndTimeout on CreditCardApplicationInactivityAndTimeout { inactivityWarningSeconds expiringSessionTimerSeconds inactivityWarningScreen { title content counter { __typename ...egdsGraphicText } buttons { __typename ...creditCardCtaButton } } sessionTimeoutScreen { title content buttons { __typename ...creditCardCtaButton } } }  fragment creditCardApplicationEarlyExitDialog on CreditCardApplicationEarlyExitDialog { title texts: text buttons { __typename ...creditCardCtaButton } }  fragment egdsToast on EGDSToast { text }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsRangeInputValidationFragment on EGDSRangeInputValidation { max min }  fragment egdsRequiredInputValidationFragment on EGDSRequiredInputValidation { errorMessage }  fragment egdsCreditCardInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment ...egdsRangeInputValidationFragment ...egdsRequiredInputValidationFragment }  fragment egdsCreditCardApplicationNumberInputField on EGDSNumberInputField { title: label value placeholder required readOnly errorMessage instructions egdsElementId validations { __typename ...egdsCreditCardInputValidation } rightIcon { __typename ...icon } leftIcon { __typename ...icon } }";
        }

        public Companion() {
        }
    }

    /* compiled from: CreditCardApplicationConfirmIdentityScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b2\u0010\u001cR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0006¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b$\u0010)R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b*\u00105R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b3\u00108R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b9\u0010;R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b<\u0010>R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b2\u0010?\u001a\u0004\b6\u0010@R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b.\u0010\u001c¨\u0006A"}, m122960d2 = {"Lwb/q$c;", "", "", "toolbarTitle", "", "Lwb/q$e;", "description", "Lwb/q$g;", "header", "Lwb/q$h;", "inactivityAndTimeout", "title", "Lwb/q$a;", OTUXParamsKeys.OT_UX_BUTTONS, "Lwb/q$f;", "earlyExitDialog", "Lwb/q$i;", "requestNewSecurityCode", "Lwb/q$k;", "securityCodeNotReceived", "Lwb/q$l;", "securityCodeRequestToast", "Lwb/q$j;", "securityCode", "footer", "<init>", "(Ljava/lang/String;Ljava/util/List;Lwb/q$g;Lwb/q$h;Ljava/lang/String;Ljava/util/List;Lwb/q$f;Lwb/q$i;Lwb/q$k;Lwb/q$l;Lwb/q$j;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "l", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/q$g;", "e", "()Lwb/q$g;", "d", "Lwb/q$h;", PhoneLaunchActivity.TAG, "()Lwb/q$h;", "k", "g", "Lwb/q$f;", "()Lwb/q$f;", "h", "Lwb/q$i;", "()Lwb/q$i;", "i", "Lwb/q$k;", "()Lwb/q$k;", "j", "Lwb/q$l;", "()Lwb/q$l;", "Lwb/q$j;", "()Lwb/q$j;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.q$c, reason: from toString */
    public static final /* data */ class CreditCardApplicationConfirmIdentityScreen {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String toolbarTitle;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Description> description;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Header header;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final InactivityAndTimeout inactivityAndTimeout;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Button> buttons;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final EarlyExitDialog earlyExitDialog;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final RequestNewSecurityCode requestNewSecurityCode;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final SecurityCodeNotReceived securityCodeNotReceived;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final SecurityCodeRequestToast securityCodeRequestToast;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final SecurityCode securityCode;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final String footer;

        public CreditCardApplicationConfirmIdentityScreen(@NotNull String toolbarTitle, @NotNull List<Description> description, @NotNull Header header, @NotNull InactivityAndTimeout inactivityAndTimeout, @NotNull String title, @NotNull List<Button> buttons, @NotNull EarlyExitDialog earlyExitDialog, @NotNull RequestNewSecurityCode requestNewSecurityCode, @NotNull SecurityCodeNotReceived securityCodeNotReceived, SecurityCodeRequestToast securityCodeRequestToast, @NotNull SecurityCode securityCode, @NotNull String footer) {
            Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(inactivityAndTimeout, "inactivityAndTimeout");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(buttons, "buttons");
            Intrinsics.checkNotNullParameter(earlyExitDialog, "earlyExitDialog");
            Intrinsics.checkNotNullParameter(requestNewSecurityCode, "requestNewSecurityCode");
            Intrinsics.checkNotNullParameter(securityCodeNotReceived, "securityCodeNotReceived");
            Intrinsics.checkNotNullParameter(securityCode, "securityCode");
            Intrinsics.checkNotNullParameter(footer, "footer");
            this.toolbarTitle = toolbarTitle;
            this.description = description;
            this.header = header;
            this.inactivityAndTimeout = inactivityAndTimeout;
            this.title = title;
            this.buttons = buttons;
            this.earlyExitDialog = earlyExitDialog;
            this.requestNewSecurityCode = requestNewSecurityCode;
            this.securityCodeNotReceived = securityCodeNotReceived;
            this.securityCodeRequestToast = securityCodeRequestToast;
            this.securityCode = securityCode;
            this.footer = footer;
        }

        @NotNull
        /* renamed from: a */
        public final List<Button> m248947a() {
            return this.buttons;
        }

        @NotNull
        /* renamed from: b */
        public final List<Description> m248948b() {
            return this.description;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final EarlyExitDialog getEarlyExitDialog() {
            return this.earlyExitDialog;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getFooter() {
            return this.footer;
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
            if (!(other instanceof CreditCardApplicationConfirmIdentityScreen)) {
                return false;
            }
            CreditCardApplicationConfirmIdentityScreen creditCardApplicationConfirmIdentityScreen = (CreditCardApplicationConfirmIdentityScreen) other;
            return Intrinsics.m123810e(this.toolbarTitle, creditCardApplicationConfirmIdentityScreen.toolbarTitle) && Intrinsics.m123810e(this.description, creditCardApplicationConfirmIdentityScreen.description) && Intrinsics.m123810e(this.header, creditCardApplicationConfirmIdentityScreen.header) && Intrinsics.m123810e(this.inactivityAndTimeout, creditCardApplicationConfirmIdentityScreen.inactivityAndTimeout) && Intrinsics.m123810e(this.title, creditCardApplicationConfirmIdentityScreen.title) && Intrinsics.m123810e(this.buttons, creditCardApplicationConfirmIdentityScreen.buttons) && Intrinsics.m123810e(this.earlyExitDialog, creditCardApplicationConfirmIdentityScreen.earlyExitDialog) && Intrinsics.m123810e(this.requestNewSecurityCode, creditCardApplicationConfirmIdentityScreen.requestNewSecurityCode) && Intrinsics.m123810e(this.securityCodeNotReceived, creditCardApplicationConfirmIdentityScreen.securityCodeNotReceived) && Intrinsics.m123810e(this.securityCodeRequestToast, creditCardApplicationConfirmIdentityScreen.securityCodeRequestToast) && Intrinsics.m123810e(this.securityCode, creditCardApplicationConfirmIdentityScreen.securityCode) && Intrinsics.m123810e(this.footer, creditCardApplicationConfirmIdentityScreen.footer);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final InactivityAndTimeout getInactivityAndTimeout() {
            return this.inactivityAndTimeout;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final RequestNewSecurityCode getRequestNewSecurityCode() {
            return this.requestNewSecurityCode;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final SecurityCode getSecurityCode() {
            return this.securityCode;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.toolbarTitle.hashCode() * 31) + this.description.hashCode()) * 31) + this.header.hashCode()) * 31) + this.inactivityAndTimeout.hashCode()) * 31) + this.title.hashCode()) * 31) + this.buttons.hashCode()) * 31) + this.earlyExitDialog.hashCode()) * 31) + this.requestNewSecurityCode.hashCode()) * 31) + this.securityCodeNotReceived.hashCode()) * 31;
            SecurityCodeRequestToast securityCodeRequestToast = this.securityCodeRequestToast;
            return ((((iHashCode + (securityCodeRequestToast == null ? 0 : securityCodeRequestToast.hashCode())) * 31) + this.securityCode.hashCode()) * 31) + this.footer.hashCode();
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final SecurityCodeNotReceived getSecurityCodeNotReceived() {
            return this.securityCodeNotReceived;
        }

        /* renamed from: j, reason: from getter */
        public final SecurityCodeRequestToast getSecurityCodeRequestToast() {
            return this.securityCodeRequestToast;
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
            return "CreditCardApplicationConfirmIdentityScreen(toolbarTitle=" + this.toolbarTitle + ", description=" + this.description + ", header=" + this.header + ", inactivityAndTimeout=" + this.inactivityAndTimeout + ", title=" + this.title + ", buttons=" + this.buttons + ", earlyExitDialog=" + this.earlyExitDialog + ", requestNewSecurityCode=" + this.requestNewSecurityCode + ", securityCodeNotReceived=" + this.securityCodeNotReceived + ", securityCodeRequestToast=" + this.securityCodeRequestToast + ", securityCode=" + this.securityCode + ", footer=" + this.footer + ")";
        }
    }

    /* compiled from: CreditCardApplicationConfirmIdentityScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/q$d;", "Lma/y0$a;", "Lwb/q$c;", "creditCardApplicationConfirmIdentityScreen", "<init>", "(Lwb/q$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/q$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/q$c;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.q$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final CreditCardApplicationConfirmIdentityScreen creditCardApplicationConfirmIdentityScreen;

        public Data(CreditCardApplicationConfirmIdentityScreen creditCardApplicationConfirmIdentityScreen) {
            this.creditCardApplicationConfirmIdentityScreen = creditCardApplicationConfirmIdentityScreen;
        }

        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationConfirmIdentityScreen getCreditCardApplicationConfirmIdentityScreen() {
            return this.creditCardApplicationConfirmIdentityScreen;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.creditCardApplicationConfirmIdentityScreen, ((Data) other).creditCardApplicationConfirmIdentityScreen);
        }

        public int hashCode() {
            CreditCardApplicationConfirmIdentityScreen creditCardApplicationConfirmIdentityScreen = this.creditCardApplicationConfirmIdentityScreen;
            if (creditCardApplicationConfirmIdentityScreen == null) {
                return 0;
            }
            return creditCardApplicationConfirmIdentityScreen.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(creditCardApplicationConfirmIdentityScreen=" + this.creditCardApplicationConfirmIdentityScreen + ")";
        }
    }

    /* compiled from: CreditCardApplicationConfirmIdentityScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/q$e;", "", "", "__typename", "Lre/np;", "creditCardPlainText", "<init>", "(Ljava/lang/String;Lre/np;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/np;", "()Lre/np;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.q$e, reason: from toString */
    public static final /* data */ class Description {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardPlainText creditCardPlainText;

        public Description(@NotNull String __typename, @NotNull CreditCardPlainText creditCardPlainText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardPlainText, "creditCardPlainText");
            this.__typename = __typename;
            this.creditCardPlainText = creditCardPlainText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardPlainText getCreditCardPlainText() {
            return this.creditCardPlainText;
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
            if (!(other instanceof Description)) {
                return false;
            }
            Description description = (Description) other;
            return Intrinsics.m123810e(this.__typename, description.__typename) && Intrinsics.m123810e(this.creditCardPlainText, description.creditCardPlainText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardPlainText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Description(__typename=" + this.__typename + ", creditCardPlainText=" + this.creditCardPlainText + ")";
        }
    }

    /* compiled from: CreditCardApplicationConfirmIdentityScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/q$f;", "", "", "__typename", "Lre/vk;", "creditCardApplicationEarlyExitDialog", "<init>", "(Ljava/lang/String;Lre/vk;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/vk;", "()Lre/vk;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.q$f, reason: from toString */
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

    /* compiled from: CreditCardApplicationConfirmIdentityScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/q$g;", "", "", "__typename", "Lre/kl;", "creditCardApplicationFormHeader", "<init>", "(Ljava/lang/String;Lre/kl;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kl;", "()Lre/kl;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.q$g, reason: from toString */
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

    /* compiled from: CreditCardApplicationConfirmIdentityScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/q$h;", "", "", "__typename", "Lre/oo;", "creditCardInactivityAndTimeout", "<init>", "(Ljava/lang/String;Lre/oo;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/oo;", "()Lre/oo;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.q$h, reason: from toString */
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

    /* compiled from: CreditCardApplicationConfirmIdentityScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/q$i;", "", "", "__typename", "Lre/mn;", "creditCardCtaButton", "<init>", "(Ljava/lang/String;Lre/mn;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/mn;", "()Lre/mn;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.q$i, reason: from toString */
    public static final /* data */ class RequestNewSecurityCode {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardCtaButton creditCardCtaButton;

        public RequestNewSecurityCode(@NotNull String __typename, @NotNull CreditCardCtaButton creditCardCtaButton) {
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
            if (!(other instanceof RequestNewSecurityCode)) {
                return false;
            }
            RequestNewSecurityCode requestNewSecurityCode = (RequestNewSecurityCode) other;
            return Intrinsics.m123810e(this.__typename, requestNewSecurityCode.__typename) && Intrinsics.m123810e(this.creditCardCtaButton, requestNewSecurityCode.creditCardCtaButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardCtaButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "RequestNewSecurityCode(__typename=" + this.__typename + ", creditCardCtaButton=" + this.creditCardCtaButton + ")";
        }
    }

    /* compiled from: CreditCardApplicationConfirmIdentityScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/q$j;", "", "", "__typename", "Lre/ys;", "egdsCreditCardApplicationNumberInputField", "<init>", "(Ljava/lang/String;Lre/ys;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ys;", "()Lre/ys;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.q$j, reason: from toString */
    public static final /* data */ class SecurityCode {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsCreditCardApplicationNumberInputField egdsCreditCardApplicationNumberInputField;

        public SecurityCode(@NotNull String __typename, @NotNull EgdsCreditCardApplicationNumberInputField egdsCreditCardApplicationNumberInputField) {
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
            if (!(other instanceof SecurityCode)) {
                return false;
            }
            SecurityCode securityCode = (SecurityCode) other;
            return Intrinsics.m123810e(this.__typename, securityCode.__typename) && Intrinsics.m123810e(this.egdsCreditCardApplicationNumberInputField, securityCode.egdsCreditCardApplicationNumberInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsCreditCardApplicationNumberInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecurityCode(__typename=" + this.__typename + ", egdsCreditCardApplicationNumberInputField=" + this.egdsCreditCardApplicationNumberInputField + ")";
        }
    }

    /* compiled from: CreditCardApplicationConfirmIdentityScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/q$k;", "", "", "__typename", "Lre/np;", "creditCardPlainText", "<init>", "(Ljava/lang/String;Lre/np;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/np;", "()Lre/np;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.q$k, reason: from toString */
    public static final /* data */ class SecurityCodeNotReceived {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardPlainText creditCardPlainText;

        public SecurityCodeNotReceived(@NotNull String __typename, @NotNull CreditCardPlainText creditCardPlainText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardPlainText, "creditCardPlainText");
            this.__typename = __typename;
            this.creditCardPlainText = creditCardPlainText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardPlainText getCreditCardPlainText() {
            return this.creditCardPlainText;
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
            if (!(other instanceof SecurityCodeNotReceived)) {
                return false;
            }
            SecurityCodeNotReceived securityCodeNotReceived = (SecurityCodeNotReceived) other;
            return Intrinsics.m123810e(this.__typename, securityCodeNotReceived.__typename) && Intrinsics.m123810e(this.creditCardPlainText, securityCodeNotReceived.creditCardPlainText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardPlainText.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecurityCodeNotReceived(__typename=" + this.__typename + ", creditCardPlainText=" + this.creditCardPlainText + ")";
        }
    }

    /* compiled from: CreditCardApplicationConfirmIdentityScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/q$l;", "", "", "__typename", "Lge/ua;", "egdsToast", "<init>", "(Ljava/lang/String;Lge/ua;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/ua;", "()Lge/ua;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.q$l, reason: from toString */
    public static final /* data */ class SecurityCodeRequestToast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsToast egdsToast;

        public SecurityCodeRequestToast(@NotNull String __typename, @NotNull EgdsToast egdsToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsToast, "egdsToast");
            this.__typename = __typename;
            this.egdsToast = egdsToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsToast getEgdsToast() {
            return this.egdsToast;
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
            if (!(other instanceof SecurityCodeRequestToast)) {
                return false;
            }
            SecurityCodeRequestToast securityCodeRequestToast = (SecurityCodeRequestToast) other;
            return Intrinsics.m123810e(this.__typename, securityCodeRequestToast.__typename) && Intrinsics.m123810e(this.egdsToast, securityCodeRequestToast.egdsToast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecurityCodeRequestToast(__typename=" + this.__typename + ", egdsToast=" + this.egdsToast + ")";
        }
    }

    public CreditCardApplicationConfirmIdentityScreenQuery(@NotNull ContextInput context, @NotNull CreditCardApplicationConfirmIdentityScreenInput input) {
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
        return C46463b.m146340d(C82353w3.f339984a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CreditCardApplicationConfirmIdentityScreenInput getInput() {
        return this.input;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248946a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardApplicationConfirmIdentityScreenQuery)) {
            return false;
        }
        CreditCardApplicationConfirmIdentityScreenQuery creditCardApplicationConfirmIdentityScreenQuery = (CreditCardApplicationConfirmIdentityScreenQuery) other;
        return Intrinsics.m123810e(this.context, creditCardApplicationConfirmIdentityScreenQuery.context) && Intrinsics.m123810e(this.input, creditCardApplicationConfirmIdentityScreenQuery.input);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.input.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "74cf0d2b551ce838df37294584cbbc5dd07a937c23b4346881d1d975b00c8c3a";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CreditCardApplicationConfirmIdentityScreen";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79546q.f328155a.m250722a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82019f4.f339076a.m259610a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CreditCardApplicationConfirmIdentityScreenQuery(context=" + this.context + ", input=" + this.input + ")";
    }
}
