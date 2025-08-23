package p433mj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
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
import p448nj.C55237n;
import p448nj.C55239p;
import p479oj.TierProgressionFragment;
import p541qj.C62466d;
import qa.InterfaceC62145g;

/* compiled from: LoyaltyTierProgressionQuery.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003&'#B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\tJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006("}, m122960d2 = {"Lmj/d;", "Lma/y0;", "Lmj/d$b;", "Lmd0/u40;", "context", "<init>", "(Lmd0/u40;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mj.d, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LoyaltyTierProgressionQuery implements InterfaceC46510y0<Data> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f209465c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: LoyaltyTierProgressionQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lmj/d$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mj.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m164519a() {
            return "query loyaltyTierProgression($context: ContextInput!) { loyaltyTierProgression(context: $context) { __typename ...tierProgressionFragment } }  fragment ClickstreamAnalyticsDataFragment on ClickstreamAnalyticsData { __typename eventName eventVersion payload }  fragment EGDSExpandoCardFragment on EGDSExpandoCard { __typename collapsedLabel expanded expandedLabel subtitle triggerPosition }  fragment EGDSStylizedTextFragment on EGDSStylizedText { accessibility text theme weight __typename }  fragment EGDSPlainTextFragment on EGDSPlainText { text __typename }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment EGDSIconTextFragment on EGDSIconText { icon { __typename ...iconFragment } text __typename }  fragment ActionFragment on UILinkAction { accessibility analytics { linkName referrerId __typename } resource { value __typename } target __typename }  fragment EGDSStandardLinkFragment on EGDSStandardLink { action { __typename ...ActionFragment } standardLinkIcon: icon { __typename ...iconFragment } iconPosition size text __typename }  fragment EGDSSpannableTextContentFragment on EGDSText { __typename ...EGDSStylizedTextFragment ...EGDSPlainTextFragment ...EGDSIconTextFragment ...EGDSStandardLinkFragment }  fragment EGDSSpannableTextItemFragment on EGDSText { __typename ... on EGDSGraphicText { __typename text accessibility graphic { __typename ...iconFragment } } ... on EGDSPlainText { __typename text accessibility } }  fragment EGDSSpannableTextFragment on EGDSSpannableText { text contents { __typename ...EGDSSpannableTextContentFragment } inlineContent { __typename ...EGDSSpannableTextItemFragment } __typename }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment loyaltyStandardLinkFragment on LoyaltyStandardLink { __typename analytics { eventName eventVersion payload } link { __typename ...egdsStandardLink } }  fragment radialProgressionBarFragment on RadialProgressionBar { __typename radialTitle: title radialSubtitle: subtitle theme percent secondaryPercent accessibilityLabel }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment LoyaltyPopoverDialogFragment on LoyaltyPopoverDialog { __typename heading contents { __typename ...egdsStylizedText } closeButton { __typename ...egdsButton } closeAnalytics { __typename payload eventName eventVersion } impressionAnalytics { __typename payload eventName eventVersion } }  fragment PopoverDetailsFragment on PopoverDetails { label content { __typename ...LoyaltyPopoverDialogFragment } impressionAnalytics { __typename ...ClickstreamAnalyticsDataFragment } openAnalytics { __typename ...ClickstreamAnalyticsDataFragment } __typename }  fragment LoyaltyEGDSInlineLinkFragment on EGDSInlineLink { action { accessibility analytics { linkName referrerId __typename } resource { __typename value ... on HttpURI { relativePath __typename } } target useRelativePath __typename } disabled size text __typename }  fragment LoyaltyInlineLinkFragment on LoyaltyInlineLink { analytics { __typename ...ClickstreamAnalyticsDataFragment } link { __typename ...LoyaltyEGDSInlineLinkFragment } }  fragment LoyaltySpannableTextFragment on LoyaltySpannableText { __typename accessibilityLabel items { __typename ...egdsStylizedText ...LoyaltyInlineLinkFragment } }  fragment LoyaltyTierProgressionBarElementFragment on LoyaltyTierProgressionBarElement { __typename heading radialBar { __typename ...radialProgressionBarFragment } popover { __typename ...PopoverDetailsFragment } description { __typename ...LoyaltySpannableTextFragment } }  fragment uisPrimeMessagesFragment on EGUisMicroMessage { messageContent schemaName __typename }  fragment tierProgressionClientSideAnalyticsFragment on ClientSideAnalytics { eventType linkName referrerId uisPrimeMessages { __typename ...uisPrimeMessagesFragment } __typename }  fragment tripProgressionUITertiaryButtonFragment on UITertiaryButton { __typename accessibility disabled egdsElementId icon { __typename ...iconFragment } primary analytics { __typename ...tierProgressionClientSideAnalyticsFragment } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment RewardsTripElementsHeaderFragment on RewardsTripElementsHeader { __typename title subtitle { __typename ...egdsStylizedText } brandIcons { __typename ...UIGraphicFragment } }  fragment TripElementFragment on TripElement { __typename icon { __typename ...UIGraphicFragment } title { __typename ...egdsStylizedText } subtitle { __typename ...egdsStylizedText } }  fragment RewardsTripElementsLobSectionFragment on RewardsTripElementsLobSection { __typename elements { __typename ...TripElementFragment } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment RewardsTripElementsConciseLobSectionFragment on RewardsTripElementsConciseLobSection { title { __typename ...egdsSpannableText } tripElements: elements { description icon { __typename ...UIGraphicFragment } } }  fragment RewardsTripElementsSectionFragment on RewardsTripElementsSection { __typename ... on RewardsTripElementsLobSection { __typename ...RewardsTripElementsLobSectionFragment } ... on RewardsTripElementsConciseLobSection { __typename ...RewardsTripElementsConciseLobSectionFragment } }  fragment EGDSLoyaltyBadgeFragment on EGDSLoyaltyBadge { __typename accessibility egdsElementId badgeText: text badgeTheme: theme badgeSize: size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment RewardsTierProgressionFragment on RewardsTierProgression { headers { title contentType } tiers { tierName tripElementRange badge { __typename ...EGDSLoyaltyBadgeFragment } } }  fragment RewardsTierTripElementsProgressionSectionFragment on RewardsTierTripElementsProgressionSection { __typename title subtitle tierProgression { __typename ...RewardsTierProgressionFragment } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment RewardTierDescriptionFragment on RewardTierDescription { __typename badge { __typename ...egdsLoyaltyBadge } subheadline { __typename ...egdsStylizedText } description { __typename ...egdsStylizedText } }  fragment RewardsTierTripElementDescriptionSectionFragment on RewardsTierTripElementDescriptionSection { __typename title tierDescriptions { __typename ...RewardTierDescriptionFragment } footnote { __typename ...egdsStylizedText } }  fragment RewardsTierProgressionDescriptionSectionFragment on RewardsTierProgressionDescriptionSection { __typename ... on RewardsTierTripElementsProgressionSection { __typename ...RewardsTierTripElementsProgressionSectionFragment } ... on RewardsTierTripElementDescriptionSection { __typename ...RewardsTierTripElementDescriptionSectionFragment } }  fragment RewardsTierTripElementsFooterSectionFragment on RewardsTierTripElementsFooterSection { footerNotes }  fragment clickstreamAnalyticsData on ClickstreamAnalyticsData { eventName eventVersion payload }  fragment rewardsTripElementsSheetFragment on RewardsTripElementsSheet { __typename header { __typename ...RewardsTripElementsHeaderFragment } tripElementsSection { __typename ...RewardsTripElementsSectionFragment } tierProgressionDescriptionSection { __typename ...RewardsTierProgressionDescriptionSectionFragment } footerSection { __typename ...RewardsTierTripElementsFooterSectionFragment } impressionAnalytics { __typename ...clickstreamAnalyticsData } }  fragment loyaltyTierTripElementsDetailsFragment on LoyaltyTierTripElementsDetails { __typename modalButton { __typename ...tripProgressionUITertiaryButtonFragment } details { __typename ...rewardsTripElementsSheetFragment } openAnalytics { __typename ...clickstreamAnalyticsData } closeAnalytics { __typename ...clickstreamAnalyticsData } }  fragment loyaltyClarityDetailsFragment on LoyaltyClarityDetails { contents { __typename ...LoyaltyTierProgressionBarElementFragment ...loyaltyTierTripElementsDetailsFragment } }  fragment tierProgressionContentFragment on LoyaltyTierProgressionSectionContent { __typename ... on LoyaltyTierBenefitsDetails { expandAnalytics { eventName eventVersion payload } collapseAnalytics { eventName eventVersion payload } expando { __typename ...EGDSExpandoCardFragment } experienceManagerContent: contents { __typename ...EGDSSpannableTextFragment ...loyaltyStandardLinkFragment } } ...loyaltyClarityDetailsFragment }  fragment tierProgressionSectionFragment on LoyaltyTierProgressionSection { __typename content { __typename ...tierProgressionContentFragment } }  fragment tierProgressionFragment on LoyaltyTierProgression { __typename impressionAnalytics { __typename ...ClickstreamAnalyticsDataFragment } sections { __typename ...tierProgressionSectionFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: LoyaltyTierProgressionQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lmj/d$b;", "Lma/y0$a;", "Lmj/d$c;", "loyaltyTierProgression", "<init>", "(Lmj/d$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmj/d$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmj/d$c;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mj.d$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyTierProgression loyaltyTierProgression;

        public Data(@NotNull LoyaltyTierProgression loyaltyTierProgression) {
            Intrinsics.checkNotNullParameter(loyaltyTierProgression, "loyaltyTierProgression");
            this.loyaltyTierProgression = loyaltyTierProgression;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyTierProgression getLoyaltyTierProgression() {
            return this.loyaltyTierProgression;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.loyaltyTierProgression, ((Data) other).loyaltyTierProgression);
        }

        public int hashCode() {
            return this.loyaltyTierProgression.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(loyaltyTierProgression=" + this.loyaltyTierProgression + ")";
        }
    }

    /* compiled from: LoyaltyTierProgressionQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmj/d$c;", "", "", "__typename", "Loj/p6;", "tierProgressionFragment", "<init>", "(Ljava/lang/String;Loj/p6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loj/p6;", "()Loj/p6;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mj.d$c, reason: from toString */
    public static final /* data */ class LoyaltyTierProgression {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TierProgressionFragment tierProgressionFragment;

        public LoyaltyTierProgression(@NotNull String __typename, @NotNull TierProgressionFragment tierProgressionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tierProgressionFragment, "tierProgressionFragment");
            this.__typename = __typename;
            this.tierProgressionFragment = tierProgressionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TierProgressionFragment getTierProgressionFragment() {
            return this.tierProgressionFragment;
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
            if (!(other instanceof LoyaltyTierProgression)) {
                return false;
            }
            LoyaltyTierProgression loyaltyTierProgression = (LoyaltyTierProgression) other;
            return Intrinsics.m123810e(this.__typename, loyaltyTierProgression.__typename) && Intrinsics.m123810e(this.tierProgressionFragment, loyaltyTierProgression.tierProgressionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tierProgressionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoyaltyTierProgression(__typename=" + this.__typename + ", tierProgressionFragment=" + this.tierProgressionFragment + ")";
        }
    }

    public LoyaltyTierProgressionQuery(@NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C55237n.f218593a, false, 1, null);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m164519a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LoyaltyTierProgressionQuery) && Intrinsics.m123810e(this.context, ((LoyaltyTierProgressionQuery) other).context);
    }

    public int hashCode() {
        return this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "71d3cc723caef5afac79db4a38e9df9031d84b75916ee30ff1589d3832616a26";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "loyaltyTierProgression";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C62466d.f248872a.m194589a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C55239p.f218599a.m171863a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "LoyaltyTierProgressionQuery(context=" + this.context + ")";
    }
}
