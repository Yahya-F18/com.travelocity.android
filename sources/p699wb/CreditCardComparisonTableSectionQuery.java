package p699wb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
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
import md0.CreditCardComparisonTableInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p706wj.C79560x;
import p734xb.C82336v5;
import p734xb.C82374x5;
import qa.InterfaceC62145g;
import re.CreditCardApplicationBenefitCardContainer;
import re.CreditCardDetailedComparison;
import re.CreditCardSpannableText;

/* compiled from: CreditCardComparisonTableSectionQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005-,.)&B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+¨\u0006/"}, m122960d2 = {"Lwb/x;", "Lma/y0;", "Lwb/x$d;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/p80;", "input", "<init>", "(Lmd0/u40;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.x, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CreditCardComparisonTableSectionQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f325736d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CreditCardComparisonTableInput> input;

    /* compiled from: CreditCardComparisonTableSectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/x$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.x$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m249354a() {
            return "query CreditCardComparisonTableSection($context: ContextInput!, $input: CreditCardComparisonTableInput) { creditCardComparisonTableSection(context: $context, input: $input) { title: stylizedTitle { __typename ...creditCardSpannableText } content { __typename ...creditCardApplicationBenefitCardContainer ...creditCardDetailedComparison } } }  fragment creditCardPlainText on EGDSPlainText { __typename text accessibility }  fragment creditCardStylizedText on EGDSStylizedText { __typename text decorative theme weight size }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment creditCardNoWrapText on CreditCardNoWrapText { noWrapText: text { __typename ...egdsStylizedText } }  fragment creditCardSpannableText on CreditCardSpannableText { __typename egdsElementId inlineContent { __typename ...creditCardPlainText ...creditCardStylizedText ...egdsInlineLink ...creditCardNoWrapText } spannableAccessibility: accessibility }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment creditCardApplicationSizedHeading on CreditCardApplicationSizedHeading { sizedHeadingText: text sizedHeadingSize: size }  fragment icon on Icon { id description size token theme title spotLight }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsExpandoPeekFragment on EGDSExpandoPeek { expandedLabel collapsedLabel expanded collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } expandedAccessibilityText collapsedAccessibilityText items lines }  fragment creditCardExpandoPeek on CreditCardExpandoPeek { expando { __typename ...egdsExpandoPeekFragment } content { __typename ...creditCardSpannableText } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment creditCardApplicationBenefitDetail on CreditCardApplicationBenefitDetail { accessibility heading: benefitHeading { __typename ...creditCardApplicationSizedHeading ...egdsLoyaltyBadge ... on EGDSStylizedText { stylizedText: text stylizedTheme: theme stylizedSize: size weight decorative } } subHeading { __typename ...egdsSpannableText } detailDescription: styledDescription { __typename ...creditCardSpannableText } accessibility showMorePeek { __typename ...creditCardExpandoPeek } intermediateHeading { __typename ...egdsStylizedText } badge { __typename ...egdsBadge } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment applyButton on CreditCardApplyButton { action { __typename ...uiLinkAction } button { __typename ...egdsButton } }  fragment creditCardApplicationBenefitCardInfo on CreditCardApplicationBenefitCardInfo { cardImage { __typename ...image } heading: simpleHeading { __typename ...creditCardPlainText } cardFeeLink { __typename ...egdsInlineLink } benefitDetails { __typename ...creditCardApplicationBenefitDetail } links { __typename ...egdsInlineLink } applyButton { __typename ...applyButton } anniversaryBonus { __typename ...egdsSpannableText } cardType badge { __typename ...egdsBadge } }  fragment creditCardApplicationBenefitCardContainer on CreditCardApplicationBenefitCardContainer { __typename cardInfo { __typename ...creditCardApplicationBenefitCardInfo } disclaimer { __typename ...egdsSpannableText } }  fragment creditCardDetailedComparisonRow on CreditCardDetailedComparisonRow { __typename title: stylizedTitle { __typename ...creditCardSpannableText } comparison { __typename ...creditCardApplicationBenefitDetail ...icon } }  fragment creditCardDetailedComparison on CreditCardDetailedComparison { __typename details { __typename ...creditCardDetailedComparisonRow } }";
        }

        public Companion() {
        }
    }

    /* compiled from: CreditCardComparisonTableSectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/x$b;", "", "", "__typename", "Lre/oj;", "creditCardApplicationBenefitCardContainer", "Lre/wn;", "creditCardDetailedComparison", "<init>", "(Ljava/lang/String;Lre/oj;Lre/wn;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lre/oj;", "()Lre/oj;", "Lre/wn;", "()Lre/wn;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.x$b, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CreditCardApplicationBenefitCardContainer creditCardApplicationBenefitCardContainer;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final CreditCardDetailedComparison creditCardDetailedComparison;

        public Content(@NotNull String __typename, CreditCardApplicationBenefitCardContainer creditCardApplicationBenefitCardContainer, CreditCardDetailedComparison creditCardDetailedComparison) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.creditCardApplicationBenefitCardContainer = creditCardApplicationBenefitCardContainer;
            this.creditCardDetailedComparison = creditCardDetailedComparison;
        }

        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationBenefitCardContainer getCreditCardApplicationBenefitCardContainer() {
            return this.creditCardApplicationBenefitCardContainer;
        }

        /* renamed from: b, reason: from getter */
        public final CreditCardDetailedComparison getCreditCardDetailedComparison() {
            return this.creditCardDetailedComparison;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.creditCardApplicationBenefitCardContainer, content.creditCardApplicationBenefitCardContainer) && Intrinsics.m123810e(this.creditCardDetailedComparison, content.creditCardDetailedComparison);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            CreditCardApplicationBenefitCardContainer creditCardApplicationBenefitCardContainer = this.creditCardApplicationBenefitCardContainer;
            int iHashCode2 = (iHashCode + (creditCardApplicationBenefitCardContainer == null ? 0 : creditCardApplicationBenefitCardContainer.hashCode())) * 31;
            CreditCardDetailedComparison creditCardDetailedComparison = this.creditCardDetailedComparison;
            return iHashCode2 + (creditCardDetailedComparison != null ? creditCardDetailedComparison.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", creditCardApplicationBenefitCardContainer=" + this.creditCardApplicationBenefitCardContainer + ", creditCardDetailedComparison=" + this.creditCardDetailedComparison + ")";
        }
    }

    /* compiled from: CreditCardComparisonTableSectionQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lwb/x$c;", "", "Lwb/x$e;", "title", "", "Lwb/x$b;", "content", "<init>", "(Lwb/x$e;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/x$e;", "b", "()Lwb/x$e;", "Ljava/util/List;", "()Ljava/util/List;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.x$c, reason: from toString */
    public static final /* data */ class CreditCardComparisonTableSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Title title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Content> content;

        public CreditCardComparisonTableSection(@NotNull Title title, @NotNull List<Content> content) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(content, "content");
            this.title = title;
            this.content = content;
        }

        @NotNull
        /* renamed from: a */
        public final List<Content> m249358a() {
            return this.content;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Title getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreditCardComparisonTableSection)) {
                return false;
            }
            CreditCardComparisonTableSection creditCardComparisonTableSection = (CreditCardComparisonTableSection) other;
            return Intrinsics.m123810e(this.title, creditCardComparisonTableSection.title) && Intrinsics.m123810e(this.content, creditCardComparisonTableSection.content);
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.content.hashCode();
        }

        @NotNull
        public String toString() {
            return "CreditCardComparisonTableSection(title=" + this.title + ", content=" + this.content + ")";
        }
    }

    /* compiled from: CreditCardComparisonTableSectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/x$d;", "Lma/y0$a;", "Lwb/x$c;", "creditCardComparisonTableSection", "<init>", "(Lwb/x$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/x$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/x$c;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.x$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final CreditCardComparisonTableSection creditCardComparisonTableSection;

        public Data(CreditCardComparisonTableSection creditCardComparisonTableSection) {
            this.creditCardComparisonTableSection = creditCardComparisonTableSection;
        }

        /* renamed from: a, reason: from getter */
        public final CreditCardComparisonTableSection getCreditCardComparisonTableSection() {
            return this.creditCardComparisonTableSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.creditCardComparisonTableSection, ((Data) other).creditCardComparisonTableSection);
        }

        public int hashCode() {
            CreditCardComparisonTableSection creditCardComparisonTableSection = this.creditCardComparisonTableSection;
            if (creditCardComparisonTableSection == null) {
                return 0;
            }
            return creditCardComparisonTableSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(creditCardComparisonTableSection=" + this.creditCardComparisonTableSection + ")";
        }
    }

    /* compiled from: CreditCardComparisonTableSectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/x$e;", "", "", "__typename", "Lre/lq;", "creditCardSpannableText", "<init>", "(Ljava/lang/String;Lre/lq;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/lq;", "()Lre/lq;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.x$e, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardSpannableText creditCardSpannableText;

        public Title(@NotNull String __typename, @NotNull CreditCardSpannableText creditCardSpannableText) {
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
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.m123810e(this.__typename, title.__typename) && Intrinsics.m123810e(this.creditCardSpannableText, title.creditCardSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(__typename=" + this.__typename + ", creditCardSpannableText=" + this.creditCardSpannableText + ")";
        }
    }

    public CreditCardComparisonTableSectionQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<CreditCardComparisonTableInput> input) {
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
        return C46463b.m146340d(C82336v5.f339935a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<CreditCardComparisonTableInput> m249353b() {
        return this.input;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m249354a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardComparisonTableSectionQuery)) {
            return false;
        }
        CreditCardComparisonTableSectionQuery creditCardComparisonTableSectionQuery = (CreditCardComparisonTableSectionQuery) other;
        return Intrinsics.m123810e(this.context, creditCardComparisonTableSectionQuery.context) && Intrinsics.m123810e(this.input, creditCardComparisonTableSectionQuery.input);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.input.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b669c267b3a7ccd539c5205721d92fe48a85d966fb26973d092506dbe6bad41c";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CreditCardComparisonTableSection";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79560x.f328344a.m250736a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82374x5.f340047a.m260273a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CreditCardComparisonTableSectionQuery(context=" + this.context + ", input=" + this.input + ")";
    }
}
