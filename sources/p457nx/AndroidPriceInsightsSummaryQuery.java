package p457nx;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import md0.PriceInsightsDeepLinkQueryParamInput;
import md0.PriceInsightsSearchContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p496ox.C58472a;
import p496ox.C58475d;
import p587rx.APIPriceInsightsCard;
import p719wx.C81023a;
import qa.InterfaceC62145g;

/* compiled from: AndroidPriceInsightsSummaryQuery.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,/2)B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b!\u0010\u000fJ\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R%\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101¨\u00063"}, m122960d2 = {"Lnx/a;", "Lma/y0;", "Lnx/a$b;", "Lmd0/u40;", "context", "Lma/w0;", "", "Lmd0/mt2;", "deepLinkQueryParams", "Lmd0/eu2;", "searchContext", "<init>", "(Lmd0/u40;Lma/w0;Lmd0/eu2;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/eu2;", "()Lmd0/eu2;", "d", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nx.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class AndroidPriceInsightsSummaryQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<PriceInsightsDeepLinkQueryParamInput>> deepLinkQueryParams;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final PriceInsightsSearchContextInput searchContext;

    /* compiled from: AndroidPriceInsightsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lnx/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nx.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m175598a() {
            return "query androidPriceInsightsSummary($context: ContextInput!, $deepLinkQueryParams: [PriceInsightsDeepLinkQueryParamInput!], $searchContext: PriceInsightsSearchContextInput!) { priceInsights(context: $context) { priceInsightsCard(deepLinkQueryParams: $deepLinkQueryParams, searchContext: $searchContext) { __typename ...APIPriceInsightsCard } } }  fragment APIClientAccessibility on ClientAccessibility { text }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsHeading on EGDSHeading { text headingType }  fragment APIPriceInsightsCardDisclaimerSheetSubContent on PriceInsightsCardDisclaimerSheetSubContent { content { __typename ...egdsStylizedText } title { __typename ...egdsHeading } heading { __typename ...egdsHeading } }  fragment APIClientAnalytics on ClientSideAnalytics { __typename linkName referrerId }  fragment APIEGDSSheet on EGDSSheet { closeAnalytics { __typename ...APIClientAnalytics } closeText }  fragment APIPriceInsightsCardDisclaimerSheet on PriceInsightsCardDisclaimerSheet { content { __typename ...APIPriceInsightsCardDisclaimerSheetSubContent } sheet { __typename ...APIEGDSSheet } }  fragment APIPriceInsightsCardDisclaimerToolTipAction on PriceInsightsCardDisclaimerToolTipAction { disclaimer { __typename ...APIPriceInsightsCardDisclaimerSheet } }  fragment APIIcon on Icon { __typename description id iconSize: size theme title token withBackground }  fragment APIPriceInsightsCardDisclaimerToolTip on PriceInsightsCardDisclaimerToolTip { __typename accessibility { __typename ...APIClientAccessibility } action { __typename ...APIPriceInsightsCardDisclaimerToolTipAction } icon { __typename ...APIIcon } }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment APIPriceInsightsCardForecast on PriceInsightsCardForecast { message { text icon { __typename ...APIIcon } } }  fragment APIPriceInsightsGraphPoint on PriceInsightsGraphPoint { value offsetHorizontal normalizedValue }  fragment APIPriceInsightsGraphDataDottedLine on PriceInsightsGraphDataDottedLine { points { __typename ...APIPriceInsightsGraphPoint } }  fragment APIPriceInsightsGraphDataSolidLine on PriceInsightsGraphDataSolidLine { points { __typename ...APIPriceInsightsGraphPoint } }  fragment APIPriceInsightsGraphDataMarker on PriceInsightsGraphDataMarker { points { __typename ...APIPriceInsightsGraphPoint } }  fragment APIPriceInsightsGraphData on PriceInsightsGraphData { __typename ...APIPriceInsightsGraphDataDottedLine ...APIPriceInsightsGraphDataSolidLine ...APIPriceInsightsGraphDataMarker }  fragment APIPriceInsightsGraphArea on PriceInsightsGraphArea { topLeft { __typename ...APIPriceInsightsGraphPoint } topRight { __typename ...APIPriceInsightsGraphPoint } bottomLeft { __typename ...APIPriceInsightsGraphPoint } bottomRight { __typename ...APIPriceInsightsGraphPoint } }  fragment APIPriceInsightsGraphShadingSolid on PriceInsightsGraphShadingSolid { __typename area { __typename ...APIPriceInsightsGraphArea } }  fragment APIPriceInsightsGraphShadingHatch on PriceInsightsGraphShadingHatch { __typename area { __typename ...APIPriceInsightsGraphArea } }  fragment APIPriceInsightsGraphShading on PriceInsightsGraphShading { __typename ...APIPriceInsightsGraphShadingSolid ...APIPriceInsightsGraphShadingHatch }  fragment APIPriceInsightLegendLabel on PriceInsightsGraphLabel { normalisedPosition text { text } content { size text theme weight } }  fragment APIPriceInsightsLegendData on PriceInsightsGraphLegend { averagePriceLabel { __typename ...APIPriceInsightLegendLabel } horizontalLabels { __typename ...APIPriceInsightLegendLabel } verticalLabels { __typename ...APIPriceInsightLegendLabel } pinLabel { text } }  fragment APIPriceInsightsToggleActionData on PriceInsightsTrackingToggleActionMetadata { lowestPredictedPrice lowestPredictedPriceDate priceTrend timeSeriesTierShown }  fragment APIPriceInsightsGraphBasedContent on PriceInsightsGraphBasedContent { accessibility { __typename ...APIClientAccessibility } totalHorizontalPoints minValue maxValue data { __typename ...APIPriceInsightsGraphData } shading { __typename ...APIPriceInsightsGraphShading } legend { __typename ...APIPriceInsightsLegendData } trackingToggleActionData { __typename ...APIPriceInsightsToggleActionData } }  fragment APIPriceInsightsCardMessage on PriceInsightsCardMessage { message { text icon { __typename ...APIIcon } } accessibility { __typename ...APIClientAccessibility } }  fragment APIPriceInsightsTextBasedContent on PriceInsightsTextBasedContent { legend { __typename ...APIPriceInsightsLegendData } initialCardMessage { __typename ...APIPriceInsightsCardMessage } optInCardMessage { __typename ...APIPriceInsightsCardMessage } optOutCardMessage { __typename ...APIPriceInsightsCardMessage } trackingToggleActionData { __typename ...APIPriceInsightsToggleActionData } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment ActionFragment on UILinkAction { accessibility analytics { linkName referrerId __typename } resource { value __typename } target __typename }  fragment PriceInsightsEGDSToast on EGDSToast { text button { __typename ... on UIPrimaryButton { accessibility primary } } action { __typename ...ActionFragment } actionText }  fragment PriceInsightsTrackingToast on PriceInsightsTrackingToast { egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } actionAnalytics { event { __typename ...clickStreamEventFragment } payload } toast { __typename ...PriceInsightsEGDSToast } }  fragment APIPriceInsightsCard on PriceInsightsCard { accessibility { __typename ...APIClientAccessibility } header { accessibility { __typename ...APIClientAccessibility } titleText: title { text } subTitleText: subTitle { text } disclaimerToolTip { __typename ...APIPriceInsightsCardDisclaimerToolTip } cardTitle { __typename ...egdsHeading } cardSubTitle { __typename ...egdsHeading } cardSubHeading { __typename ...egdsHeading } cardTitleDescription { __typename ...egdsSpannableText } cardSubTitleText { __typename ...egdsSpannableText } cardSubTitleDescription { __typename ...egdsStylizedText } cardSubTitleDescriptionText { __typename ...egdsStylizedText } } forecast { __typename ...APIPriceInsightsCardForecast } content { __typename ...APIPriceInsightsGraphBasedContent ...APIPriceInsightsTextBasedContent } displayAnalyticsList { event referrerId } onClickAnalyticsList { linkName referrerId } errorMessaging { errorAnalytics { event referrerId } } priceInsightsTrackingToast { __typename ...PriceInsightsTrackingToast } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidPriceInsightsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lnx/a$b;", "Lma/y0$a;", "Lnx/a$c;", "priceInsights", "<init>", "(Lnx/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lnx/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lnx/a$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nx.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PriceInsights priceInsights;

        public Data(PriceInsights priceInsights) {
            this.priceInsights = priceInsights;
        }

        /* renamed from: a, reason: from getter */
        public final PriceInsights getPriceInsights() {
            return this.priceInsights;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.priceInsights, ((Data) other).priceInsights);
        }

        public int hashCode() {
            PriceInsights priceInsights = this.priceInsights;
            if (priceInsights == null) {
                return 0;
            }
            return priceInsights.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(priceInsights=" + this.priceInsights + ")";
        }
    }

    /* compiled from: AndroidPriceInsightsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lnx/a$c;", "", "Lnx/a$d;", "priceInsightsCard", "<init>", "(Lnx/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lnx/a$d;", "()Lnx/a$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nx.a$c, reason: from toString */
    public static final /* data */ class PriceInsights {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final PriceInsightsCard priceInsightsCard;

        public PriceInsights(PriceInsightsCard priceInsightsCard) {
            this.priceInsightsCard = priceInsightsCard;
        }

        /* renamed from: a, reason: from getter */
        public final PriceInsightsCard getPriceInsightsCard() {
            return this.priceInsightsCard;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PriceInsights) && Intrinsics.m123810e(this.priceInsightsCard, ((PriceInsights) other).priceInsightsCard);
        }

        public int hashCode() {
            PriceInsightsCard priceInsightsCard = this.priceInsightsCard;
            if (priceInsightsCard == null) {
                return 0;
            }
            return priceInsightsCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceInsights(priceInsightsCard=" + this.priceInsightsCard + ")";
        }
    }

    /* compiled from: AndroidPriceInsightsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnx/a$d;", "", "", "__typename", "Lrx/x0;", "aPIPriceInsightsCard", "<init>", "(Ljava/lang/String;Lrx/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/x0;", "()Lrx/x0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nx.a$d, reason: from toString */
    public static final /* data */ class PriceInsightsCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightsCard aPIPriceInsightsCard;

        public PriceInsightsCard(@NotNull String __typename, @NotNull APIPriceInsightsCard aPIPriceInsightsCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIPriceInsightsCard, "aPIPriceInsightsCard");
            this.__typename = __typename;
            this.aPIPriceInsightsCard = aPIPriceInsightsCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIPriceInsightsCard getAPIPriceInsightsCard() {
            return this.aPIPriceInsightsCard;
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
            if (!(other instanceof PriceInsightsCard)) {
                return false;
            }
            PriceInsightsCard priceInsightsCard = (PriceInsightsCard) other;
            return Intrinsics.m123810e(this.__typename, priceInsightsCard.__typename) && Intrinsics.m123810e(this.aPIPriceInsightsCard, priceInsightsCard.aPIPriceInsightsCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIPriceInsightsCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceInsightsCard(__typename=" + this.__typename + ", aPIPriceInsightsCard=" + this.aPIPriceInsightsCard + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidPriceInsightsSummaryQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends List<PriceInsightsDeepLinkQueryParamInput>> deepLinkQueryParams, @NotNull PriceInsightsSearchContextInput searchContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkQueryParams, "deepLinkQueryParams");
        Intrinsics.checkNotNullParameter(searchContext, "searchContext");
        this.context = context;
        this.deepLinkQueryParams = deepLinkQueryParams;
        this.searchContext = searchContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C58472a.f232580a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<PriceInsightsDeepLinkQueryParamInput>> m175596b() {
        return this.deepLinkQueryParams;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PriceInsightsSearchContextInput getSearchContext() {
        return this.searchContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m175598a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidPriceInsightsSummaryQuery)) {
            return false;
        }
        AndroidPriceInsightsSummaryQuery androidPriceInsightsSummaryQuery = (AndroidPriceInsightsSummaryQuery) other;
        return Intrinsics.m123810e(this.context, androidPriceInsightsSummaryQuery.context) && Intrinsics.m123810e(this.deepLinkQueryParams, androidPriceInsightsSummaryQuery.deepLinkQueryParams) && Intrinsics.m123810e(this.searchContext, androidPriceInsightsSummaryQuery.searchContext);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.deepLinkQueryParams.hashCode()) * 31) + this.searchContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b4744cba1019c9d463357acbdb7684841939d7b16219a43e02f5f91c939cb109";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidPriceInsightsSummary";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C81023a.f334697a.m256275a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C58475d.f232586a.m182820a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidPriceInsightsSummaryQuery(context=" + this.context + ", deepLinkQueryParams=" + this.deepLinkQueryParams + ", searchContext=" + this.searchContext + ")";
    }
}
