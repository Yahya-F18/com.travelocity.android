package p539qh;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import ge.EgdsInlineLink;
import java.io.IOException;
import java.util.List;
import ke.EgdsThemeProvider;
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
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p575rh.C65420e;
import p575rh.C65427l;
import p642uh.C75624a;
import qa.InterfaceC62145g;
import re.IconFragment;
import sh.EarnCalculationActions;
import sh.LoyaltyEarnCalculationWidgetContentWithCTA;
import sh.LoyaltySaveYourWayBannerCard;

/* compiled from: LoyaltyEarnCalculationDetailsQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\f340+562789).BM\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b!\u0010\u0010J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b)\u0010\u0010R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00078\u0006¢\u0006\f\n\u0004\b0\u0010/\u001a\u0004\b.\u00101R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00078\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b2\u00101¨\u0006:"}, m122960d2 = {"Lqh/a;", "Lma/y0;", "Lqh/a$f;", "Lmd0/u40;", "context", "", "checkoutSessionId", "Lma/w0;", "loyaltyDomainId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "withSaveYourWay", "<init>", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "d", "()Lma/w0;", "e", PhoneLaunchActivity.TAG, "i", "l", "g", "h", "j", "k", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qh.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LoyaltyEarnCalculationDetailsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f248438g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkoutSessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> loyaltyDomainId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<xx1> lineOfBusiness;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> withSaveYourWay;

    /* compiled from: LoyaltyEarnCalculationDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqh/a$a;", "", "", "__typename", "Lsh/a;", "earnCalculationActions", "<init>", "(Ljava/lang/String;Lsh/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsh/a;", "()Lsh/a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.a$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EarnCalculationActions earnCalculationActions;

        public Action(@NotNull String __typename, @NotNull EarnCalculationActions earnCalculationActions) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(earnCalculationActions, "earnCalculationActions");
            this.__typename = __typename;
            this.earnCalculationActions = earnCalculationActions;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EarnCalculationActions getEarnCalculationActions() {
            return this.earnCalculationActions;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.earnCalculationActions, action.earnCalculationActions);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.earnCalculationActions.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", earnCalculationActions=" + this.earnCalculationActions + ")";
        }
    }

    /* compiled from: LoyaltyEarnCalculationDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqh/a$b;", "", "", "__typename", "Lsh/o;", "loyaltyEarnCalculationWidgetContentWithCTA", "<init>", "(Ljava/lang/String;Lsh/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsh/o;", "()Lsh/o;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.a$b, reason: from toString */
    public static final /* data */ class Body {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LoyaltyEarnCalculationWidgetContentWithCTA loyaltyEarnCalculationWidgetContentWithCTA;

        public Body(@NotNull String __typename, LoyaltyEarnCalculationWidgetContentWithCTA loyaltyEarnCalculationWidgetContentWithCTA) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.loyaltyEarnCalculationWidgetContentWithCTA = loyaltyEarnCalculationWidgetContentWithCTA;
        }

        /* renamed from: a, reason: from getter */
        public final LoyaltyEarnCalculationWidgetContentWithCTA getLoyaltyEarnCalculationWidgetContentWithCTA() {
            return this.loyaltyEarnCalculationWidgetContentWithCTA;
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
            if (!(other instanceof Body)) {
                return false;
            }
            Body body = (Body) other;
            return Intrinsics.m123810e(this.__typename, body.__typename) && Intrinsics.m123810e(this.loyaltyEarnCalculationWidgetContentWithCTA, body.loyaltyEarnCalculationWidgetContentWithCTA);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LoyaltyEarnCalculationWidgetContentWithCTA loyaltyEarnCalculationWidgetContentWithCTA = this.loyaltyEarnCalculationWidgetContentWithCTA;
            return iHashCode + (loyaltyEarnCalculationWidgetContentWithCTA == null ? 0 : loyaltyEarnCalculationWidgetContentWithCTA.hashCode());
        }

        @NotNull
        public String toString() {
            return "Body(__typename=" + this.__typename + ", loyaltyEarnCalculationWidgetContentWithCTA=" + this.loyaltyEarnCalculationWidgetContentWithCTA + ")";
        }
    }

    /* compiled from: LoyaltyEarnCalculationDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lqh/a$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.a$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m194328a() {
            return "query LoyaltyEarnCalculationDetails($context: ContextInput!, $checkoutSessionId: String!, $loyaltyDomainId: String, $lineOfBusiness: LineOfBusinessDomain, $withSaveYourWay: Boolean) { loyaltyEarnCalculationDetails(context: $context, checkoutSessionId: $checkoutSessionId, loyaltyDomainId: $loyaltyDomainId, lineOfBusiness: $lineOfBusiness, withSaveYourWay: $withSaveYourWay) { containerLink { __typename ...egdsInlineLink } body { __typename ...loyaltyEarnCalculationWidgetContentWithCTA } triggerIcon { __typename ...iconFragment } graphic { __typename ...UIGraphicFragment } darkThemeGraphic { __typename ...UIGraphicFragment } lightThemeGraphic { __typename ...UIGraphicFragment } backgroundTheme saveYourWayBannerCard { __typename ...loyaltySaveYourWayBannerCard } theme { __typename ...egdsThemeProvider } actions { __typename ...earnCalculationActions } } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsTextMenu on EGDSTextMenu { title subMenus { title items { title } } }  fragment egdsPlainTextFragment on EGDSPlainText { text }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment loyaltyEarnMessageSpannableTextTypes on LoyaltyEarnMessageSpannableTextTypes { __typename ...egdsTextMenu ...egdsPlainTextFragment ...egdsStylizedTextFragment }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsButtonFragment on EGDSButton { accessibility disabled primary icon { __typename ...iconFragment } }  fragment uiTertiaryButtonFragment on UITertiaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment loyaltyEarnCalculationWidgetCTAContent on LoyaltyEarnCalculationWidgetCTAContent { title { __typename ...egdsHeading } list { __typename ...egdsBulletedList } }  fragment loyaltyEarnCalculationWidgetCTA on LoyaltyEarnCalculationWidgetCTA { widgetButton { __typename ...uiTertiaryButtonFragment } widgetContent { __typename ...loyaltyEarnCalculationWidgetCTAContent } }  fragment loyaltyEarnCalculationWidgetContentWithCTA on LoyaltyEarnCalculationWidgetContentWithCTA { text { __typename ...loyaltyEarnMessageSpannableTextTypes } viewDetailsCTA { __typename ...loyaltyEarnCalculationWidgetCTA } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment loyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId badgeText: text themeType: theme impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment dialogSpannableListItem on EGDSSpannableListItem { __typename graphic { __typename ...icon } listItemText: text { __typename ...egdsSpannableText } }  fragment dialogSpannableList on EGDSSpannableList { __typename items { __typename ...dialogSpannableListItem } listType }  fragment loyaltyDialogTextWithHeader on LoyaltyDialogTextWithHeader { header dialogText: text { __typename ...egdsStylizedText } }  fragment egdsExpandoListItemFragment on EGDSExpandoListItem { collapseAnalytics { __typename ...clientSideAnalytics } collapsedLabel expandAnalytics { __typename ...clientSideAnalytics } expandedLabel expanded }  fragment loyaltyEGDSExpandoListItem on LoyaltyExpandoListItem { expandoListItem { __typename ...egdsExpandoListItemFragment } loyaltyDialogContents { __typename ...egdsHeading ...loyaltyBadge ...dialogSpannableList ...egdsStylizedText } }  fragment egdsThemeProviderConfig on EGDSThemeProviderConfig { isGradient isThemeBase themeProviderColor }  fragment egdsThemeProvider on EGDSThemeProvider { isColorThemeContainer darkMode { __typename ...egdsThemeProviderConfig } lightMode { __typename ...egdsThemeProviderConfig } }  fragment badgeTrigger on LoyaltyMoreInfoBadgeTrigger { badge { __typename ...loyaltyBadge } badgeShimmer icon { __typename ...icon } impressionAnalytics { __typename ...clientSideAnalytics } clickAnalytics { __typename ...clientSideAnalytics } }  fragment loyaltyDialogWithTrigger on LoyaltyDialogWithTrigger { dialogBody: dialog { additionalLink { accessibility analytics { __typename ...clientSideAnalytics } primary action { __typename ...uiLinkAction } } closeButton { __typename ...uiPrimaryButton } dismissDialogButton { __typename ...uiPrimaryButton } dialogImpressionAnalytics: impressionAnalytics { __typename ...clientSideAnalytics } sections { dialogImage: image { image { __typename ...image } position } contents { __typename ...egdsHeading ...loyaltyBadge ...dialogSpannableList ...egdsStylizedText ... on LoyaltyDialogMarkGroup { marks { __typename ...mark } } ...loyaltyDialogTextWithHeader ...loyaltyEGDSExpandoListItem } themeProvider { __typename ...egdsThemeProvider } contentAlignment } closeAnalytics { __typename ...clientSideAnalytics } themeProvider { __typename ...egdsThemeProvider } } trigger { __typename ...badgeTrigger ...egdsStandardLink } dialogDisplayTypes { sheetType viewSize } }  fragment egdsRadioButton on EGDSRadioButton { description disabled label labelSuffix value }  fragment egdsRadioGroup on EGDSRadioGroup { errorMessage groupName options { __typename ...egdsRadioButton } selected }  fragment clickstreamAnalyticsData on ClickstreamAnalyticsData { eventName eventVersion payload }  fragment loyaltySaveYourWayBannerCard on LoyaltySaveYourWayBannerCard { financialAdjustmentId heading label graphic { __typename ...UIGraphicFragment } dialogAction { __typename ...loyaltyDialogWithTrigger } egdsRadioGroup { __typename ...egdsRadioGroup } egClickStreamAnalytics { __typename ...clickstreamAnalyticsData } }  fragment earnCalculationActions on EarnCalculationActions { __typename ...egdsStandardLink }";
        }

        public Companion() {
        }
    }

    /* compiled from: LoyaltyEarnCalculationDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqh/a$d;", "", "", "__typename", "Lge/y4;", "egdsInlineLink", "<init>", "(Ljava/lang/String;Lge/y4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/y4;", "()Lge/y4;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.a$d, reason: from toString */
    public static final /* data */ class ContainerLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsInlineLink egdsInlineLink;

        public ContainerLink(@NotNull String __typename, @NotNull EgdsInlineLink egdsInlineLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsInlineLink, "egdsInlineLink");
            this.__typename = __typename;
            this.egdsInlineLink = egdsInlineLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsInlineLink getEgdsInlineLink() {
            return this.egdsInlineLink;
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
            if (!(other instanceof ContainerLink)) {
                return false;
            }
            ContainerLink containerLink = (ContainerLink) other;
            return Intrinsics.m123810e(this.__typename, containerLink.__typename) && Intrinsics.m123810e(this.egdsInlineLink, containerLink.egdsInlineLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsInlineLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContainerLink(__typename=" + this.__typename + ", egdsInlineLink=" + this.egdsInlineLink + ")";
        }
    }

    /* compiled from: LoyaltyEarnCalculationDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqh/a$e;", "", "", "__typename", "Llq/fi;", "uIGraphicFragment", "<init>", "(Ljava/lang/String;Llq/fi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fi;", "()Llq/fi;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.a$e, reason: from toString */
    public static final /* data */ class DarkThemeGraphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UIGraphicFragment uIGraphicFragment;

        public DarkThemeGraphic(@NotNull String __typename, @NotNull UIGraphicFragment uIGraphicFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uIGraphicFragment, "uIGraphicFragment");
            this.__typename = __typename;
            this.uIGraphicFragment = uIGraphicFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UIGraphicFragment getUIGraphicFragment() {
            return this.uIGraphicFragment;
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
            if (!(other instanceof DarkThemeGraphic)) {
                return false;
            }
            DarkThemeGraphic darkThemeGraphic = (DarkThemeGraphic) other;
            return Intrinsics.m123810e(this.__typename, darkThemeGraphic.__typename) && Intrinsics.m123810e(this.uIGraphicFragment, darkThemeGraphic.uIGraphicFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uIGraphicFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DarkThemeGraphic(__typename=" + this.__typename + ", uIGraphicFragment=" + this.uIGraphicFragment + ")";
        }
    }

    /* compiled from: LoyaltyEarnCalculationDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lqh/a$f;", "Lma/y0$a;", "Lqh/a$i;", "loyaltyEarnCalculationDetails", "<init>", "(Lqh/a$i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lqh/a$i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lqh/a$i;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.a$f, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails;

        public Data(LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails) {
            this.loyaltyEarnCalculationDetails = loyaltyEarnCalculationDetails;
        }

        /* renamed from: a, reason: from getter */
        public final LoyaltyEarnCalculationDetails getLoyaltyEarnCalculationDetails() {
            return this.loyaltyEarnCalculationDetails;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.loyaltyEarnCalculationDetails, ((Data) other).loyaltyEarnCalculationDetails);
        }

        public int hashCode() {
            LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails = this.loyaltyEarnCalculationDetails;
            if (loyaltyEarnCalculationDetails == null) {
                return 0;
            }
            return loyaltyEarnCalculationDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(loyaltyEarnCalculationDetails=" + this.loyaltyEarnCalculationDetails + ")";
        }
    }

    /* compiled from: LoyaltyEarnCalculationDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqh/a$g;", "", "", "__typename", "Llq/fi;", "uIGraphicFragment", "<init>", "(Ljava/lang/String;Llq/fi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fi;", "()Llq/fi;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.a$g, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UIGraphicFragment uIGraphicFragment;

        public Graphic(@NotNull String __typename, @NotNull UIGraphicFragment uIGraphicFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uIGraphicFragment, "uIGraphicFragment");
            this.__typename = __typename;
            this.uIGraphicFragment = uIGraphicFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UIGraphicFragment getUIGraphicFragment() {
            return this.uIGraphicFragment;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.uIGraphicFragment, graphic.uIGraphicFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uIGraphicFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", uIGraphicFragment=" + this.uIGraphicFragment + ")";
        }
    }

    /* compiled from: LoyaltyEarnCalculationDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqh/a$h;", "", "", "__typename", "Llq/fi;", "uIGraphicFragment", "<init>", "(Ljava/lang/String;Llq/fi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fi;", "()Llq/fi;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.a$h, reason: from toString */
    public static final /* data */ class LightThemeGraphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UIGraphicFragment uIGraphicFragment;

        public LightThemeGraphic(@NotNull String __typename, @NotNull UIGraphicFragment uIGraphicFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uIGraphicFragment, "uIGraphicFragment");
            this.__typename = __typename;
            this.uIGraphicFragment = uIGraphicFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UIGraphicFragment getUIGraphicFragment() {
            return this.uIGraphicFragment;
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
            if (!(other instanceof LightThemeGraphic)) {
                return false;
            }
            LightThemeGraphic lightThemeGraphic = (LightThemeGraphic) other;
            return Intrinsics.m123810e(this.__typename, lightThemeGraphic.__typename) && Intrinsics.m123810e(this.uIGraphicFragment, lightThemeGraphic.uIGraphicFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uIGraphicFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "LightThemeGraphic(__typename=" + this.__typename + ", uIGraphicFragment=" + this.uIGraphicFragment + ")";
        }
    }

    /* compiled from: LoyaltyEarnCalculationDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010*\u001a\u0004\b+\u0010,R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010-\u0012\u0004\b0\u00101\u001a\u0004\b.\u0010/R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b.\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b6\u00108\u001a\u0004\b&\u0010\u001aR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b9\u0010;R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b<\u0010>R\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b+\u0010?\u001a\u0004\b\"\u0010@¨\u0006A"}, m122960d2 = {"Lqh/a$i;", "", "Lqh/a$d;", "containerLink", "Lqh/a$b;", "body", "Lqh/a$l;", "triggerIcon", "Lqh/a$g;", "graphic", "Lqh/a$e;", "darkThemeGraphic", "Lqh/a$h;", "lightThemeGraphic", "", "backgroundTheme", "Lqh/a$j;", "saveYourWayBannerCard", "Lqh/a$k;", "theme", "", "Lqh/a$a;", "actions", "<init>", "(Lqh/a$d;Lqh/a$b;Lqh/a$l;Lqh/a$g;Lqh/a$e;Lqh/a$h;Ljava/lang/String;Lqh/a$j;Lqh/a$k;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqh/a$d;", "d", "()Lqh/a$d;", "b", "Lqh/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lqh/a$b;", "Lqh/a$l;", "j", "()Lqh/a$l;", "Lqh/a$g;", PhoneLaunchActivity.TAG, "()Lqh/a$g;", "getGraphic$annotations", "()V", "e", "Lqh/a$e;", "()Lqh/a$e;", "Lqh/a$h;", "g", "()Lqh/a$h;", "Ljava/lang/String;", "h", "Lqh/a$j;", "()Lqh/a$j;", "i", "Lqh/a$k;", "()Lqh/a$k;", "Ljava/util/List;", "()Ljava/util/List;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.a$i, reason: from toString */
    public static final /* data */ class LoyaltyEarnCalculationDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ContainerLink containerLink;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Body body;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TriggerIcon triggerIcon;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Graphic graphic;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final DarkThemeGraphic darkThemeGraphic;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final LightThemeGraphic lightThemeGraphic;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final String backgroundTheme;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final SaveYourWayBannerCard saveYourWayBannerCard;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final Theme theme;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final List<Action> actions;

        public LoyaltyEarnCalculationDetails(ContainerLink containerLink, @NotNull Body body, TriggerIcon triggerIcon, Graphic graphic, DarkThemeGraphic darkThemeGraphic, LightThemeGraphic lightThemeGraphic, String str, SaveYourWayBannerCard saveYourWayBannerCard, Theme theme, List<Action> list) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.containerLink = containerLink;
            this.body = body;
            this.triggerIcon = triggerIcon;
            this.graphic = graphic;
            this.darkThemeGraphic = darkThemeGraphic;
            this.lightThemeGraphic = lightThemeGraphic;
            this.backgroundTheme = str;
            this.saveYourWayBannerCard = saveYourWayBannerCard;
            this.theme = theme;
            this.actions = list;
        }

        /* renamed from: a */
        public final List<Action> m194338a() {
            return this.actions;
        }

        /* renamed from: b, reason: from getter */
        public final String getBackgroundTheme() {
            return this.backgroundTheme;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Body getBody() {
            return this.body;
        }

        /* renamed from: d, reason: from getter */
        public final ContainerLink getContainerLink() {
            return this.containerLink;
        }

        /* renamed from: e, reason: from getter */
        public final DarkThemeGraphic getDarkThemeGraphic() {
            return this.darkThemeGraphic;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoyaltyEarnCalculationDetails)) {
                return false;
            }
            LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails = (LoyaltyEarnCalculationDetails) other;
            return Intrinsics.m123810e(this.containerLink, loyaltyEarnCalculationDetails.containerLink) && Intrinsics.m123810e(this.body, loyaltyEarnCalculationDetails.body) && Intrinsics.m123810e(this.triggerIcon, loyaltyEarnCalculationDetails.triggerIcon) && Intrinsics.m123810e(this.graphic, loyaltyEarnCalculationDetails.graphic) && Intrinsics.m123810e(this.darkThemeGraphic, loyaltyEarnCalculationDetails.darkThemeGraphic) && Intrinsics.m123810e(this.lightThemeGraphic, loyaltyEarnCalculationDetails.lightThemeGraphic) && Intrinsics.m123810e(this.backgroundTheme, loyaltyEarnCalculationDetails.backgroundTheme) && Intrinsics.m123810e(this.saveYourWayBannerCard, loyaltyEarnCalculationDetails.saveYourWayBannerCard) && Intrinsics.m123810e(this.theme, loyaltyEarnCalculationDetails.theme) && Intrinsics.m123810e(this.actions, loyaltyEarnCalculationDetails.actions);
        }

        /* renamed from: f, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
        }

        /* renamed from: g, reason: from getter */
        public final LightThemeGraphic getLightThemeGraphic() {
            return this.lightThemeGraphic;
        }

        /* renamed from: h, reason: from getter */
        public final SaveYourWayBannerCard getSaveYourWayBannerCard() {
            return this.saveYourWayBannerCard;
        }

        public int hashCode() {
            ContainerLink containerLink = this.containerLink;
            int iHashCode = (((containerLink == null ? 0 : containerLink.hashCode()) * 31) + this.body.hashCode()) * 31;
            TriggerIcon triggerIcon = this.triggerIcon;
            int iHashCode2 = (iHashCode + (triggerIcon == null ? 0 : triggerIcon.hashCode())) * 31;
            Graphic graphic = this.graphic;
            int iHashCode3 = (iHashCode2 + (graphic == null ? 0 : graphic.hashCode())) * 31;
            DarkThemeGraphic darkThemeGraphic = this.darkThemeGraphic;
            int iHashCode4 = (iHashCode3 + (darkThemeGraphic == null ? 0 : darkThemeGraphic.hashCode())) * 31;
            LightThemeGraphic lightThemeGraphic = this.lightThemeGraphic;
            int iHashCode5 = (iHashCode4 + (lightThemeGraphic == null ? 0 : lightThemeGraphic.hashCode())) * 31;
            String str = this.backgroundTheme;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            SaveYourWayBannerCard saveYourWayBannerCard = this.saveYourWayBannerCard;
            int iHashCode7 = (iHashCode6 + (saveYourWayBannerCard == null ? 0 : saveYourWayBannerCard.hashCode())) * 31;
            Theme theme = this.theme;
            int iHashCode8 = (iHashCode7 + (theme == null ? 0 : theme.hashCode())) * 31;
            List<Action> list = this.actions;
            return iHashCode8 + (list != null ? list.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final Theme getTheme() {
            return this.theme;
        }

        /* renamed from: j, reason: from getter */
        public final TriggerIcon getTriggerIcon() {
            return this.triggerIcon;
        }

        @NotNull
        public String toString() {
            return "LoyaltyEarnCalculationDetails(containerLink=" + this.containerLink + ", body=" + this.body + ", triggerIcon=" + this.triggerIcon + ", graphic=" + this.graphic + ", darkThemeGraphic=" + this.darkThemeGraphic + ", lightThemeGraphic=" + this.lightThemeGraphic + ", backgroundTheme=" + this.backgroundTheme + ", saveYourWayBannerCard=" + this.saveYourWayBannerCard + ", theme=" + this.theme + ", actions=" + this.actions + ")";
        }
    }

    /* compiled from: LoyaltyEarnCalculationDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqh/a$j;", "", "", "__typename", "Lsh/u;", "loyaltySaveYourWayBannerCard", "<init>", "(Ljava/lang/String;Lsh/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsh/u;", "()Lsh/u;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.a$j, reason: from toString */
    public static final /* data */ class SaveYourWayBannerCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltySaveYourWayBannerCard loyaltySaveYourWayBannerCard;

        public SaveYourWayBannerCard(@NotNull String __typename, @NotNull LoyaltySaveYourWayBannerCard loyaltySaveYourWayBannerCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltySaveYourWayBannerCard, "loyaltySaveYourWayBannerCard");
            this.__typename = __typename;
            this.loyaltySaveYourWayBannerCard = loyaltySaveYourWayBannerCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltySaveYourWayBannerCard getLoyaltySaveYourWayBannerCard() {
            return this.loyaltySaveYourWayBannerCard;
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
            if (!(other instanceof SaveYourWayBannerCard)) {
                return false;
            }
            SaveYourWayBannerCard saveYourWayBannerCard = (SaveYourWayBannerCard) other;
            return Intrinsics.m123810e(this.__typename, saveYourWayBannerCard.__typename) && Intrinsics.m123810e(this.loyaltySaveYourWayBannerCard, saveYourWayBannerCard.loyaltySaveYourWayBannerCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltySaveYourWayBannerCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "SaveYourWayBannerCard(__typename=" + this.__typename + ", loyaltySaveYourWayBannerCard=" + this.loyaltySaveYourWayBannerCard + ")";
        }
    }

    /* compiled from: LoyaltyEarnCalculationDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqh/a$k;", "", "", "__typename", "Lke/k1;", "egdsThemeProvider", "<init>", "(Ljava/lang/String;Lke/k1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/k1;", "()Lke/k1;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.a$k, reason: from toString */
    public static final /* data */ class Theme {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsThemeProvider egdsThemeProvider;

        public Theme(@NotNull String __typename, @NotNull EgdsThemeProvider egdsThemeProvider) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsThemeProvider, "egdsThemeProvider");
            this.__typename = __typename;
            this.egdsThemeProvider = egdsThemeProvider;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsThemeProvider getEgdsThemeProvider() {
            return this.egdsThemeProvider;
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
            if (!(other instanceof Theme)) {
                return false;
            }
            Theme theme = (Theme) other;
            return Intrinsics.m123810e(this.__typename, theme.__typename) && Intrinsics.m123810e(this.egdsThemeProvider, theme.egdsThemeProvider);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsThemeProvider.hashCode();
        }

        @NotNull
        public String toString() {
            return "Theme(__typename=" + this.__typename + ", egdsThemeProvider=" + this.egdsThemeProvider + ")";
        }
    }

    /* compiled from: LoyaltyEarnCalculationDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqh/a$l;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.a$l, reason: from toString */
    public static final /* data */ class TriggerIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconFragment iconFragment;

        public TriggerIcon(@NotNull String __typename, @NotNull IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IconFragment getIconFragment() {
            return this.iconFragment;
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
            if (!(other instanceof TriggerIcon)) {
                return false;
            }
            TriggerIcon triggerIcon = (TriggerIcon) other;
            return Intrinsics.m123810e(this.__typename, triggerIcon.__typename) && Intrinsics.m123810e(this.iconFragment, triggerIcon.iconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "TriggerIcon(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LoyaltyEarnCalculationDetailsQuery(@NotNull ContextInput context, @NotNull String checkoutSessionId, @NotNull AbstractC46506w0<String> loyaltyDomainId, @NotNull AbstractC46506w0<? extends xx1> lineOfBusiness, @NotNull AbstractC46506w0<Boolean> withSaveYourWay) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(loyaltyDomainId, "loyaltyDomainId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(withSaveYourWay, "withSaveYourWay");
        this.context = context;
        this.checkoutSessionId = checkoutSessionId;
        this.loyaltyDomainId = loyaltyDomainId;
        this.lineOfBusiness = lineOfBusiness;
        this.withSaveYourWay = withSaveYourWay;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C65420e.f262223a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<xx1> m194321c() {
        return this.lineOfBusiness;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m194322d() {
        return this.loyaltyDomainId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m194328a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<Boolean> m194323e() {
        return this.withSaveYourWay;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyEarnCalculationDetailsQuery)) {
            return false;
        }
        LoyaltyEarnCalculationDetailsQuery loyaltyEarnCalculationDetailsQuery = (LoyaltyEarnCalculationDetailsQuery) other;
        return Intrinsics.m123810e(this.context, loyaltyEarnCalculationDetailsQuery.context) && Intrinsics.m123810e(this.checkoutSessionId, loyaltyEarnCalculationDetailsQuery.checkoutSessionId) && Intrinsics.m123810e(this.loyaltyDomainId, loyaltyEarnCalculationDetailsQuery.loyaltyDomainId) && Intrinsics.m123810e(this.lineOfBusiness, loyaltyEarnCalculationDetailsQuery.lineOfBusiness) && Intrinsics.m123810e(this.withSaveYourWay, loyaltyEarnCalculationDetailsQuery.withSaveYourWay);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.checkoutSessionId.hashCode()) * 31) + this.loyaltyDomainId.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31) + this.withSaveYourWay.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "015458d0682e1e620af5736b6cfe9f2f935b6071f43748067e8ec97d664ba38f";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "LoyaltyEarnCalculationDetails";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C75624a.f306346a.m236963a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C65427l.f262244a.m204688a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "LoyaltyEarnCalculationDetailsQuery(context=" + this.context + ", checkoutSessionId=" + this.checkoutSessionId + ", loyaltyDomainId=" + this.loyaltyDomainId + ", lineOfBusiness=" + this.lineOfBusiness + ", withSaveYourWay=" + this.withSaveYourWay + ")";
    }
}
