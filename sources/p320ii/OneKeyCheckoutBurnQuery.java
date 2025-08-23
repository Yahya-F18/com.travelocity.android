package p320ii;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import ge.EgdsStandardMessagingCard;
import ge.EgdsStandardSwitch;
import java.io.IOException;
import ki.OneKeyCheckoutPartialBurnToggleFragment;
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
import p350ji.C36662e;
import p350ji.C36669l;
import p432mi.C52268b;
import qa.InterfaceC62145g;

/* compiled from: OneKeyCheckoutBurnQuery.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\b',+-./0%B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b%\u0010*¨\u00061"}, m122960d2 = {"Lii/b;", "Lma/y0;", "Lii/b$b;", "Lmd0/u40;", "context", "Lma/w0;", "", "checkoutSessionId", "<init>", "(Lmd0/u40;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", PhoneLaunchActivity.TAG, "e", "g", "d", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ii.b, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class OneKeyCheckoutBurnQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f131733d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> checkoutSessionId;

    /* compiled from: OneKeyCheckoutBurnQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lii/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ii.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m103218a() {
            return "query OneKeyCheckoutBurn($context: ContextInput!, $checkoutSessionId: String) { oneKeyCheckoutBurn(context: $context, checkoutSessionId: $checkoutSessionId) { title burnAmount element { __typename ... on EGDSStandardSwitch { __typename ...egdsStandardSwitch } ... on EGDSStandardMessagingCard { __typename ...egdsStandardMessagingCard } ... on OneKeyCheckoutPartialBurnToggle { __typename ...oneKeyCheckoutPartialBurnToggleFragment } } giftCardConflictPopup { __typename ...giftCardConflictPopup } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsStandardSwitch on EGDSStandardSwitch { id enabled checked checkedLabel uncheckedLabel checkedDescription uncheckedDescription checkedAccessibilityLabel uncheckedAccessibilityLabel checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsHeading on EGDSHeading { text headingType }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment EGDSSpannableText on EGDSSpannableText { text inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsStylizedText } __typename }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment EGDSMinLengthInputValidationFragment on EGDSMinLengthInputValidation { errorMessage minLength }  fragment EGDSMaxLengthInputValidationFragment on EGDSMaxLengthInputValidation { errorMessage maxLength }  fragment templateModel on TemplateModel { key source }  fragment egdsBasicLocalizedText on EGDSBasicLocalizedText { egdsElementId models { __typename ...templateModel } template text }  fragment cardinalTemplate on CardinalTemplate { category template }  fragment egdsCardinalLocalizedText on EGDSCardinalLocalizedText { egdsElementId models { __typename ...templateModel } templates { __typename ...cardinalTemplate } secondaryTemplates { __typename ...cardinalTemplate } accessibilityTemplates { __typename ...cardinalTemplate } text }  fragment compositeLocalizedTextModel on CompositeLocalizedTextModel { key localizedFragment { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText } }  fragment egdsCompositeLocalizedText on EGDSCompositeLocalizedText { egdsElementId models { __typename ...compositeLocalizedTextModel } template text }  fragment egdsLocalizedText on EGDSLocalizedText { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText ...egdsCompositeLocalizedText }  fragment ClientSideImpressionEventAnalyticsFragment on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment EGDSErrorSummaryFragment on EGDSErrorSummary { egdsElementId goToErrorLinkText goToFirstErrorLinkText heading headingTemplate { __typename ...egdsLocalizedText } body { text } impressionAnalytics { __typename ...ClientSideImpressionEventAnalyticsFragment } }  fragment EGDSTravelersInputValidationFragment on EGDSTravelersInputValidation { type maxCount errorMessage errorSummary { __typename ...EGDSErrorSummaryFragment } infantsInSeatPerAdult minAgeToHoldInfant }  fragment EGDSRequiredInputValidationFragment on EGDSRequiredInputValidation { errorMessage }  fragment EGDSSameValueInputValidationFragment on EGDSSameValueInputValidation { errorMessage }  fragment EGDSRangeInputValidationFragment on EGDSRangeInputValidation { min max errorMessage }  fragment EGDSInputValidationFragment on EGDSInputValidation { __typename ...EGDSMinLengthInputValidationFragment ...EGDSMaxLengthInputValidationFragment ...EGDSTravelersInputValidationFragment ...EGDSRequiredInputValidationFragment ...EGDSSameValueInputValidationFragment ...EGDSRangeInputValidationFragment }  fragment EGDSNumberInputField on EGDSNumberInputField { egdsElementId errorMessage instructions label max min placeholder step readOnly required leftIcon { __typename ...iconFragment } rightIcon { __typename ...iconFragment } validations { __typename ...EGDSInputValidationFragment } value __typename }  fragment oneKeyCheckoutPartialBurnToggleFragment on OneKeyCheckoutPartialBurnToggle { checked checkedAccessibilityLabel checkedDescription checkedTitle { __typename ...EGDSSpannableText } inputField { __typename ...EGDSNumberInputField } uncheckedAccessibilityLabel uncheckedDescription uncheckedTitle { __typename ...EGDSSpannableText } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment giftCardConflictPopup on OneKeyGiftCardConflictPopup { heading message choiceButtons { __typename ...egdsButton } }";
        }

        public Companion() {
        }
    }

    /* compiled from: OneKeyCheckoutBurnQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lii/b$b;", "Lma/y0$a;", "Lii/b$h;", "oneKeyCheckoutBurn", "<init>", "(Lii/b$h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lii/b$h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lii/b$h;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ii.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OneKeyCheckoutBurn oneKeyCheckoutBurn;

        public Data(OneKeyCheckoutBurn oneKeyCheckoutBurn) {
            this.oneKeyCheckoutBurn = oneKeyCheckoutBurn;
        }

        /* renamed from: a, reason: from getter */
        public final OneKeyCheckoutBurn getOneKeyCheckoutBurn() {
            return this.oneKeyCheckoutBurn;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.oneKeyCheckoutBurn, ((Data) other).oneKeyCheckoutBurn);
        }

        public int hashCode() {
            OneKeyCheckoutBurn oneKeyCheckoutBurn = this.oneKeyCheckoutBurn;
            if (oneKeyCheckoutBurn == null) {
                return 0;
            }
            return oneKeyCheckoutBurn.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(oneKeyCheckoutBurn=" + this.oneKeyCheckoutBurn + ")";
        }
    }

    /* compiled from: OneKeyCheckoutBurnQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lii/b$c;", "", "", "__typename", "Lii/b$f;", "onEGDSStandardSwitch", "Lii/b$e;", "onEGDSStandardMessagingCard", "Lii/b$g;", "onOneKeyCheckoutPartialBurnToggle", "<init>", "(Ljava/lang/String;Lii/b$f;Lii/b$e;Lii/b$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lii/b$f;", "()Lii/b$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lii/b$e;", "()Lii/b$e;", "Lii/b$g;", "()Lii/b$g;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ii.b$c, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSStandardSwitch onEGDSStandardSwitch;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnEGDSStandardMessagingCard onEGDSStandardMessagingCard;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OnOneKeyCheckoutPartialBurnToggle onOneKeyCheckoutPartialBurnToggle;

        public Element(@NotNull String __typename, OnEGDSStandardSwitch onEGDSStandardSwitch, OnEGDSStandardMessagingCard onEGDSStandardMessagingCard, OnOneKeyCheckoutPartialBurnToggle onOneKeyCheckoutPartialBurnToggle) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSStandardSwitch = onEGDSStandardSwitch;
            this.onEGDSStandardMessagingCard = onEGDSStandardMessagingCard;
            this.onOneKeyCheckoutPartialBurnToggle = onOneKeyCheckoutPartialBurnToggle;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSStandardMessagingCard getOnEGDSStandardMessagingCard() {
            return this.onEGDSStandardMessagingCard;
        }

        /* renamed from: b, reason: from getter */
        public final OnEGDSStandardSwitch getOnEGDSStandardSwitch() {
            return this.onEGDSStandardSwitch;
        }

        /* renamed from: c, reason: from getter */
        public final OnOneKeyCheckoutPartialBurnToggle getOnOneKeyCheckoutPartialBurnToggle() {
            return this.onOneKeyCheckoutPartialBurnToggle;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.onEGDSStandardSwitch, element.onEGDSStandardSwitch) && Intrinsics.m123810e(this.onEGDSStandardMessagingCard, element.onEGDSStandardMessagingCard) && Intrinsics.m123810e(this.onOneKeyCheckoutPartialBurnToggle, element.onOneKeyCheckoutPartialBurnToggle);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSStandardSwitch onEGDSStandardSwitch = this.onEGDSStandardSwitch;
            int iHashCode2 = (iHashCode + (onEGDSStandardSwitch == null ? 0 : onEGDSStandardSwitch.hashCode())) * 31;
            OnEGDSStandardMessagingCard onEGDSStandardMessagingCard = this.onEGDSStandardMessagingCard;
            int iHashCode3 = (iHashCode2 + (onEGDSStandardMessagingCard == null ? 0 : onEGDSStandardMessagingCard.hashCode())) * 31;
            OnOneKeyCheckoutPartialBurnToggle onOneKeyCheckoutPartialBurnToggle = this.onOneKeyCheckoutPartialBurnToggle;
            return iHashCode3 + (onOneKeyCheckoutPartialBurnToggle != null ? onOneKeyCheckoutPartialBurnToggle.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", onEGDSStandardSwitch=" + this.onEGDSStandardSwitch + ", onEGDSStandardMessagingCard=" + this.onEGDSStandardMessagingCard + ", onOneKeyCheckoutPartialBurnToggle=" + this.onOneKeyCheckoutPartialBurnToggle + ")";
        }
    }

    /* compiled from: OneKeyCheckoutBurnQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lii/b$d;", "", "", "__typename", "Lki/i;", "giftCardConflictPopup", "<init>", "(Ljava/lang/String;Lki/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lki/i;", "()Lki/i;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ii.b$d, reason: from toString */
    public static final /* data */ class GiftCardConflictPopup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ki.GiftCardConflictPopup giftCardConflictPopup;

        public GiftCardConflictPopup(@NotNull String __typename, @NotNull ki.GiftCardConflictPopup giftCardConflictPopup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(giftCardConflictPopup, "giftCardConflictPopup");
            this.__typename = __typename;
            this.giftCardConflictPopup = giftCardConflictPopup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ki.GiftCardConflictPopup getGiftCardConflictPopup() {
            return this.giftCardConflictPopup;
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
            if (!(other instanceof GiftCardConflictPopup)) {
                return false;
            }
            GiftCardConflictPopup giftCardConflictPopup = (GiftCardConflictPopup) other;
            return Intrinsics.m123810e(this.__typename, giftCardConflictPopup.__typename) && Intrinsics.m123810e(this.giftCardConflictPopup, giftCardConflictPopup.giftCardConflictPopup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.giftCardConflictPopup.hashCode();
        }

        @NotNull
        public String toString() {
            return "GiftCardConflictPopup(__typename=" + this.__typename + ", giftCardConflictPopup=" + this.giftCardConflictPopup + ")";
        }
    }

    /* compiled from: OneKeyCheckoutBurnQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lii/b$e;", "", "", "__typename", "Lge/b8;", "egdsStandardMessagingCard", "<init>", "(Ljava/lang/String;Lge/b8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/b8;", "()Lge/b8;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ii.b$e, reason: from toString */
    public static final /* data */ class OnEGDSStandardMessagingCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardMessagingCard egdsStandardMessagingCard;

        public OnEGDSStandardMessagingCard(@NotNull String __typename, @NotNull EgdsStandardMessagingCard egdsStandardMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardMessagingCard, "egdsStandardMessagingCard");
            this.__typename = __typename;
            this.egdsStandardMessagingCard = egdsStandardMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardMessagingCard getEgdsStandardMessagingCard() {
            return this.egdsStandardMessagingCard;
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
            if (!(other instanceof OnEGDSStandardMessagingCard)) {
                return false;
            }
            OnEGDSStandardMessagingCard onEGDSStandardMessagingCard = (OnEGDSStandardMessagingCard) other;
            return Intrinsics.m123810e(this.__typename, onEGDSStandardMessagingCard.__typename) && Intrinsics.m123810e(this.egdsStandardMessagingCard, onEGDSStandardMessagingCard.egdsStandardMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSStandardMessagingCard(__typename=" + this.__typename + ", egdsStandardMessagingCard=" + this.egdsStandardMessagingCard + ")";
        }
    }

    /* compiled from: OneKeyCheckoutBurnQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lii/b$f;", "", "", "__typename", "Lge/u8;", "egdsStandardSwitch", "<init>", "(Ljava/lang/String;Lge/u8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/u8;", "()Lge/u8;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ii.b$f, reason: from toString */
    public static final /* data */ class OnEGDSStandardSwitch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardSwitch egdsStandardSwitch;

        public OnEGDSStandardSwitch(@NotNull String __typename, @NotNull EgdsStandardSwitch egdsStandardSwitch) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardSwitch, "egdsStandardSwitch");
            this.__typename = __typename;
            this.egdsStandardSwitch = egdsStandardSwitch;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardSwitch getEgdsStandardSwitch() {
            return this.egdsStandardSwitch;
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
            if (!(other instanceof OnEGDSStandardSwitch)) {
                return false;
            }
            OnEGDSStandardSwitch onEGDSStandardSwitch = (OnEGDSStandardSwitch) other;
            return Intrinsics.m123810e(this.__typename, onEGDSStandardSwitch.__typename) && Intrinsics.m123810e(this.egdsStandardSwitch, onEGDSStandardSwitch.egdsStandardSwitch);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardSwitch.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSStandardSwitch(__typename=" + this.__typename + ", egdsStandardSwitch=" + this.egdsStandardSwitch + ")";
        }
    }

    /* compiled from: OneKeyCheckoutBurnQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lii/b$g;", "", "", "__typename", "Lki/l;", "oneKeyCheckoutPartialBurnToggleFragment", "<init>", "(Ljava/lang/String;Lki/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lki/l;", "()Lki/l;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ii.b$g, reason: from toString */
    public static final /* data */ class OnOneKeyCheckoutPartialBurnToggle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyCheckoutPartialBurnToggleFragment oneKeyCheckoutPartialBurnToggleFragment;

        public OnOneKeyCheckoutPartialBurnToggle(@NotNull String __typename, @NotNull OneKeyCheckoutPartialBurnToggleFragment oneKeyCheckoutPartialBurnToggleFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyCheckoutPartialBurnToggleFragment, "oneKeyCheckoutPartialBurnToggleFragment");
            this.__typename = __typename;
            this.oneKeyCheckoutPartialBurnToggleFragment = oneKeyCheckoutPartialBurnToggleFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyCheckoutPartialBurnToggleFragment getOneKeyCheckoutPartialBurnToggleFragment() {
            return this.oneKeyCheckoutPartialBurnToggleFragment;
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
            if (!(other instanceof OnOneKeyCheckoutPartialBurnToggle)) {
                return false;
            }
            OnOneKeyCheckoutPartialBurnToggle onOneKeyCheckoutPartialBurnToggle = (OnOneKeyCheckoutPartialBurnToggle) other;
            return Intrinsics.m123810e(this.__typename, onOneKeyCheckoutPartialBurnToggle.__typename) && Intrinsics.m123810e(this.oneKeyCheckoutPartialBurnToggleFragment, onOneKeyCheckoutPartialBurnToggle.oneKeyCheckoutPartialBurnToggleFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyCheckoutPartialBurnToggleFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnOneKeyCheckoutPartialBurnToggle(__typename=" + this.__typename + ", oneKeyCheckoutPartialBurnToggleFragment=" + this.oneKeyCheckoutPartialBurnToggleFragment + ")";
        }
    }

    /* compiled from: OneKeyCheckoutBurnQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lii/b$h;", "", "", "title", "burnAmount", "Lii/b$c;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lii/b$d;", "giftCardConflictPopup", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lii/b$c;Lii/b$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lii/b$c;", "()Lii/b$c;", "Lii/b$d;", "()Lii/b$d;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ii.b$h, reason: from toString */
    public static final /* data */ class OneKeyCheckoutBurn {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String burnAmount;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Element element;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final GiftCardConflictPopup giftCardConflictPopup;

        public OneKeyCheckoutBurn(@NotNull String title, String str, @NotNull Element element, GiftCardConflictPopup giftCardConflictPopup) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(element, "element");
            this.title = title;
            this.burnAmount = str;
            this.element = element;
            this.giftCardConflictPopup = giftCardConflictPopup;
        }

        /* renamed from: a, reason: from getter */
        public final String getBurnAmount() {
            return this.burnAmount;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Element getElement() {
            return this.element;
        }

        /* renamed from: c, reason: from getter */
        public final GiftCardConflictPopup getGiftCardConflictPopup() {
            return this.giftCardConflictPopup;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OneKeyCheckoutBurn)) {
                return false;
            }
            OneKeyCheckoutBurn oneKeyCheckoutBurn = (OneKeyCheckoutBurn) other;
            return Intrinsics.m123810e(this.title, oneKeyCheckoutBurn.title) && Intrinsics.m123810e(this.burnAmount, oneKeyCheckoutBurn.burnAmount) && Intrinsics.m123810e(this.element, oneKeyCheckoutBurn.element) && Intrinsics.m123810e(this.giftCardConflictPopup, oneKeyCheckoutBurn.giftCardConflictPopup);
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.burnAmount;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.element.hashCode()) * 31;
            GiftCardConflictPopup giftCardConflictPopup = this.giftCardConflictPopup;
            return iHashCode2 + (giftCardConflictPopup != null ? giftCardConflictPopup.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OneKeyCheckoutBurn(title=" + this.title + ", burnAmount=" + this.burnAmount + ", element=" + this.element + ", giftCardConflictPopup=" + this.giftCardConflictPopup + ")";
        }
    }

    public OneKeyCheckoutBurnQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<String> checkoutSessionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        this.context = context;
        this.checkoutSessionId = checkoutSessionId;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m103216a() {
        return this.checkoutSessionId;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C36662e.f140808a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m103218a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneKeyCheckoutBurnQuery)) {
            return false;
        }
        OneKeyCheckoutBurnQuery oneKeyCheckoutBurnQuery = (OneKeyCheckoutBurnQuery) other;
        return Intrinsics.m123810e(this.context, oneKeyCheckoutBurnQuery.context) && Intrinsics.m123810e(this.checkoutSessionId, oneKeyCheckoutBurnQuery.checkoutSessionId);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.checkoutSessionId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "1c1e91e6888ed479aa4169ce93655c6d10ddccb396844402382108498099765f";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "OneKeyCheckoutBurn";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C52268b.f209243a.m164380a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C36669l.f140829a.m109584a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "OneKeyCheckoutBurnQuery(context=" + this.context + ", checkoutSessionId=" + this.checkoutSessionId + ")";
    }
}
