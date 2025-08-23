package p699wb;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import ke.ClientSideAnalytics;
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
import md0.CreditCardComparisonHeaderInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p706wj.C79558w;
import p734xb.C82199o5;
import p734xb.C82279s5;
import qa.InterfaceC62145g;
import re.CreditCardApplicationBenefitCardContainer;
import re.CreditCardPlainText;
import re.CreditCardSpannableText;

/* compiled from: CreditCardComparisonHeaderQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007-,./&0)B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+¨\u00061"}, m122960d2 = {"Lwb/w;", "Lma/y0;", "Lwb/w$d;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/o80;", "input", "<init>", "(Lmd0/u40;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "g", PhoneLaunchActivity.TAG, "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.w, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CreditCardComparisonHeaderQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f325709d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CreditCardComparisonHeaderInput> input;

    /* compiled from: CreditCardComparisonHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/w$a;", "", "", "__typename", "Lre/oj;", "creditCardApplicationBenefitCardContainer", "<init>", "(Ljava/lang/String;Lre/oj;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/oj;", "()Lre/oj;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.w$a, reason: from toString */
    public static final /* data */ class CardContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardApplicationBenefitCardContainer creditCardApplicationBenefitCardContainer;

        public CardContainer(@NotNull String __typename, @NotNull CreditCardApplicationBenefitCardContainer creditCardApplicationBenefitCardContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardApplicationBenefitCardContainer, "creditCardApplicationBenefitCardContainer");
            this.__typename = __typename;
            this.creditCardApplicationBenefitCardContainer = creditCardApplicationBenefitCardContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationBenefitCardContainer getCreditCardApplicationBenefitCardContainer() {
            return this.creditCardApplicationBenefitCardContainer;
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
            if (!(other instanceof CardContainer)) {
                return false;
            }
            CardContainer cardContainer = (CardContainer) other;
            return Intrinsics.m123810e(this.__typename, cardContainer.__typename) && Intrinsics.m123810e(this.creditCardApplicationBenefitCardContainer, cardContainer.creditCardApplicationBenefitCardContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardApplicationBenefitCardContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardContainer(__typename=" + this.__typename + ", creditCardApplicationBenefitCardContainer=" + this.creditCardApplicationBenefitCardContainer + ")";
        }
    }

    /* compiled from: CreditCardComparisonHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/w$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.w$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m249331a() {
            return "query CreditCardComparisonHeader($context: ContextInput!, $input: CreditCardComparisonHeaderInput) { creditCardComparisonHeader(context: $context, input: $input) { heading { __typename ...creditCardSpannableText } subheading { __typename ...creditCardPlainText } cardContainer { __typename ...creditCardApplicationBenefitCardContainer } impressionAnalytics { __typename ...clientSideAnalytics } introOfferDisclaimer } }  fragment creditCardPlainText on EGDSPlainText { __typename text accessibility }  fragment creditCardStylizedText on EGDSStylizedText { __typename text decorative theme weight size }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment creditCardNoWrapText on CreditCardNoWrapText { noWrapText: text { __typename ...egdsStylizedText } }  fragment creditCardSpannableText on CreditCardSpannableText { __typename egdsElementId inlineContent { __typename ...creditCardPlainText ...creditCardStylizedText ...egdsInlineLink ...creditCardNoWrapText } spannableAccessibility: accessibility }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment creditCardApplicationSizedHeading on CreditCardApplicationSizedHeading { sizedHeadingText: text sizedHeadingSize: size }  fragment icon on Icon { id description size token theme title spotLight }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsExpandoPeekFragment on EGDSExpandoPeek { expandedLabel collapsedLabel expanded collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } expandedAccessibilityText collapsedAccessibilityText items lines }  fragment creditCardExpandoPeek on CreditCardExpandoPeek { expando { __typename ...egdsExpandoPeekFragment } content { __typename ...creditCardSpannableText } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment creditCardApplicationBenefitDetail on CreditCardApplicationBenefitDetail { accessibility heading: benefitHeading { __typename ...creditCardApplicationSizedHeading ...egdsLoyaltyBadge ... on EGDSStylizedText { stylizedText: text stylizedTheme: theme stylizedSize: size weight decorative } } subHeading { __typename ...egdsSpannableText } detailDescription: styledDescription { __typename ...creditCardSpannableText } accessibility showMorePeek { __typename ...creditCardExpandoPeek } intermediateHeading { __typename ...egdsStylizedText } badge { __typename ...egdsBadge } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment applyButton on CreditCardApplyButton { action { __typename ...uiLinkAction } button { __typename ...egdsButton } }  fragment creditCardApplicationBenefitCardInfo on CreditCardApplicationBenefitCardInfo { cardImage { __typename ...image } heading: simpleHeading { __typename ...creditCardPlainText } cardFeeLink { __typename ...egdsInlineLink } benefitDetails { __typename ...creditCardApplicationBenefitDetail } links { __typename ...egdsInlineLink } applyButton { __typename ...applyButton } anniversaryBonus { __typename ...egdsSpannableText } cardType badge { __typename ...egdsBadge } }  fragment creditCardApplicationBenefitCardContainer on CreditCardApplicationBenefitCardContainer { __typename cardInfo { __typename ...creditCardApplicationBenefitCardInfo } disclaimer { __typename ...egdsSpannableText } }";
        }

        public Companion() {
        }
    }

    /* compiled from: CreditCardComparisonHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0018\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001f\u0010$R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010%\u001a\u0004\b\"\u0010&¨\u0006'"}, m122960d2 = {"Lwb/w$c;", "", "Lwb/w$e;", "heading", "Lwb/w$g;", "subheading", "Lwb/w$a;", "cardContainer", "Lwb/w$f;", "impressionAnalytics", "", "", "introOfferDisclaimer", "<init>", "(Lwb/w$e;Lwb/w$g;Lwb/w$a;Lwb/w$f;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/w$e;", "b", "()Lwb/w$e;", "Lwb/w$g;", "e", "()Lwb/w$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/w$a;", "()Lwb/w$a;", "d", "Lwb/w$f;", "()Lwb/w$f;", "Ljava/util/List;", "()Ljava/util/List;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.w$c, reason: from toString */
    public static final /* data */ class CreditCardComparisonHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Heading heading;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Subheading subheading;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final CardContainer cardContainer;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ImpressionAnalytics impressionAnalytics;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List<String> introOfferDisclaimer;

        public CreditCardComparisonHeader(@NotNull Heading heading, @NotNull Subheading subheading, @NotNull CardContainer cardContainer, ImpressionAnalytics impressionAnalytics, List<String> list) {
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(subheading, "subheading");
            Intrinsics.checkNotNullParameter(cardContainer, "cardContainer");
            this.heading = heading;
            this.subheading = subheading;
            this.cardContainer = cardContainer;
            this.impressionAnalytics = impressionAnalytics;
            this.introOfferDisclaimer = list;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CardContainer getCardContainer() {
            return this.cardContainer;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Heading getHeading() {
            return this.heading;
        }

        /* renamed from: c, reason: from getter */
        public final ImpressionAnalytics getImpressionAnalytics() {
            return this.impressionAnalytics;
        }

        /* renamed from: d */
        public final List<String> m249335d() {
            return this.introOfferDisclaimer;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Subheading getSubheading() {
            return this.subheading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreditCardComparisonHeader)) {
                return false;
            }
            CreditCardComparisonHeader creditCardComparisonHeader = (CreditCardComparisonHeader) other;
            return Intrinsics.m123810e(this.heading, creditCardComparisonHeader.heading) && Intrinsics.m123810e(this.subheading, creditCardComparisonHeader.subheading) && Intrinsics.m123810e(this.cardContainer, creditCardComparisonHeader.cardContainer) && Intrinsics.m123810e(this.impressionAnalytics, creditCardComparisonHeader.impressionAnalytics) && Intrinsics.m123810e(this.introOfferDisclaimer, creditCardComparisonHeader.introOfferDisclaimer);
        }

        public int hashCode() {
            int iHashCode = ((((this.heading.hashCode() * 31) + this.subheading.hashCode()) * 31) + this.cardContainer.hashCode()) * 31;
            ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
            int iHashCode2 = (iHashCode + (impressionAnalytics == null ? 0 : impressionAnalytics.hashCode())) * 31;
            List<String> list = this.introOfferDisclaimer;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CreditCardComparisonHeader(heading=" + this.heading + ", subheading=" + this.subheading + ", cardContainer=" + this.cardContainer + ", impressionAnalytics=" + this.impressionAnalytics + ", introOfferDisclaimer=" + this.introOfferDisclaimer + ")";
        }
    }

    /* compiled from: CreditCardComparisonHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/w$d;", "Lma/y0$a;", "Lwb/w$c;", "creditCardComparisonHeader", "<init>", "(Lwb/w$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/w$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/w$c;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.w$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final CreditCardComparisonHeader creditCardComparisonHeader;

        public Data(CreditCardComparisonHeader creditCardComparisonHeader) {
            this.creditCardComparisonHeader = creditCardComparisonHeader;
        }

        /* renamed from: a, reason: from getter */
        public final CreditCardComparisonHeader getCreditCardComparisonHeader() {
            return this.creditCardComparisonHeader;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.creditCardComparisonHeader, ((Data) other).creditCardComparisonHeader);
        }

        public int hashCode() {
            CreditCardComparisonHeader creditCardComparisonHeader = this.creditCardComparisonHeader;
            if (creditCardComparisonHeader == null) {
                return 0;
            }
            return creditCardComparisonHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(creditCardComparisonHeader=" + this.creditCardComparisonHeader + ")";
        }
    }

    /* compiled from: CreditCardComparisonHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/w$e;", "", "", "__typename", "Lre/lq;", "creditCardSpannableText", "<init>", "(Ljava/lang/String;Lre/lq;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/lq;", "()Lre/lq;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.w$e, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardSpannableText creditCardSpannableText;

        public Heading(@NotNull String __typename, @NotNull CreditCardSpannableText creditCardSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardSpannableText, "creditCardSpannableText");
            this.__typename = __typename;
            this.creditCardSpannableText = creditCardSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardSpannableText getCreditCardSpannableText() {
            return this.creditCardSpannableText;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.creditCardSpannableText, heading.creditCardSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", creditCardSpannableText=" + this.creditCardSpannableText + ")";
        }
    }

    /* compiled from: CreditCardComparisonHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/w$f;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.w$f, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, impressionAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: CreditCardComparisonHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/w$g;", "", "", "__typename", "Lre/np;", "creditCardPlainText", "<init>", "(Ljava/lang/String;Lre/np;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/np;", "()Lre/np;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.w$g, reason: from toString */
    public static final /* data */ class Subheading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardPlainText creditCardPlainText;

        public Subheading(@NotNull String __typename, @NotNull CreditCardPlainText creditCardPlainText) {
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
            if (!(other instanceof Subheading)) {
                return false;
            }
            Subheading subheading = (Subheading) other;
            return Intrinsics.m123810e(this.__typename, subheading.__typename) && Intrinsics.m123810e(this.creditCardPlainText, subheading.creditCardPlainText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardPlainText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Subheading(__typename=" + this.__typename + ", creditCardPlainText=" + this.creditCardPlainText + ")";
        }
    }

    public CreditCardComparisonHeaderQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<CreditCardComparisonHeaderInput> input) {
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
        return C46463b.m146340d(C82199o5.f339570a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<CreditCardComparisonHeaderInput> m249328b() {
        return this.input;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m249331a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardComparisonHeaderQuery)) {
            return false;
        }
        CreditCardComparisonHeaderQuery creditCardComparisonHeaderQuery = (CreditCardComparisonHeaderQuery) other;
        return Intrinsics.m123810e(this.context, creditCardComparisonHeaderQuery.context) && Intrinsics.m123810e(this.input, creditCardComparisonHeaderQuery.input);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.input.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "3f54e2f3dacfce96e91ef46fc1bcce09d1d57bc18a58488e7488d08efc31ac6b";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CreditCardComparisonHeader";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79558w.f328331a.m250734a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82279s5.f339782a.m260093a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CreditCardComparisonHeaderQuery(context=" + this.context + ", input=" + this.input + ")";
    }
}
