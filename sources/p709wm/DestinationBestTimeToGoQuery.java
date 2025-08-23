package p709wm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.destination.navigation.ScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import ge.EgdsSpannableText;
import java.io.IOException;
import kn.C40886c;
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
import p183dn.BestTimeToGoMonthlyHistoricalForecast;
import p183dn.DestinationRecommendationAnalytics;
import p745xm.C83301l;
import p745xm.C83325p;
import qa.InterfaceC62145g;

/* compiled from: DestinationBestTimeToGoQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006)$*+,&B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001c\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010(¨\u0006-"}, m122960d2 = {"Lwm/c;", "Lma/y0;", "Lwm/c$c;", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "Lmd0/u40;", "context", "<init>", "(Ljava/lang/String;Lmd0/u40;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/u40;", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "e", "d", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wm.c, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DestinationBestTimeToGoQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f330297d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String placeId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: DestinationBestTimeToGoQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Lwm/c$a;", "", "", "title", "Lwm/c$f;", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Lwm/c$e;", "monthlyHistoricalForecast", "Lwm/c$d;", "impression", "<init>", "(Ljava/lang/String;Lwm/c$f;Lwm/c$e;Lwm/c$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lwm/c$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwm/c$f;", "Lwm/c$e;", "()Lwm/c$e;", "Lwm/c$d;", "()Lwm/c$d;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.c$a, reason: from toString */
    public static final /* data */ class BestTimeToGo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Subtitle subtitle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final MonthlyHistoricalForecast monthlyHistoricalForecast;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Impression impression;

        public BestTimeToGo(@NotNull String title, @NotNull Subtitle subtitle, @NotNull MonthlyHistoricalForecast monthlyHistoricalForecast, @NotNull Impression impression) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(monthlyHistoricalForecast, "monthlyHistoricalForecast");
            Intrinsics.checkNotNullParameter(impression, "impression");
            this.title = title;
            this.subtitle = subtitle;
            this.monthlyHistoricalForecast = monthlyHistoricalForecast;
            this.impression = impression;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Impression getImpression() {
            return this.impression;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final MonthlyHistoricalForecast getMonthlyHistoricalForecast() {
            return this.monthlyHistoricalForecast;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Subtitle getSubtitle() {
            return this.subtitle;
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
            if (!(other instanceof BestTimeToGo)) {
                return false;
            }
            BestTimeToGo bestTimeToGo = (BestTimeToGo) other;
            return Intrinsics.m123810e(this.title, bestTimeToGo.title) && Intrinsics.m123810e(this.subtitle, bestTimeToGo.subtitle) && Intrinsics.m123810e(this.monthlyHistoricalForecast, bestTimeToGo.monthlyHistoricalForecast) && Intrinsics.m123810e(this.impression, bestTimeToGo.impression);
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.monthlyHistoricalForecast.hashCode()) * 31) + this.impression.hashCode();
        }

        @NotNull
        public String toString() {
            return "BestTimeToGo(title=" + this.title + ", subtitle=" + this.subtitle + ", monthlyHistoricalForecast=" + this.monthlyHistoricalForecast + ", impression=" + this.impression + ")";
        }
    }

    /* compiled from: DestinationBestTimeToGoQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwm/c$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.c$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m252455a() {
            return "query DestinationBestTimeToGo($placeId: String!, $context: ContextInput!) { bestTimeToGo(placeId: $placeId, context: $context) { title subtitle { __typename ...egdsSpannableText } monthlyHistoricalForecast { __typename ...bestTimeToGoMonthlyHistoricalForecast } impression { __typename ...destinationRecommendationAnalytics } } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment destinationRecommendationAnalytics on ClientSideAnalytics { linkName referrerId eventType uisPrimeMessages { schemaName messageContent } }  fragment destinationRecommendationIcon on Icon { id token description size }  fragment bestTimeToGoMonthForecastTab on MonthsForecastTab { accessibility click { __typename ...destinationRecommendationAnalytics } label badges { graphic { __typename ...destinationRecommendationIcon } text } description monthName temperature { accessibility interaction { __typename ...destinationRecommendationAnalytics } min minTempText max maxTempText weatherIcon { __typename ...destinationRecommendationIcon } } }  fragment bestTimeToGoMessagingCard on EGDSStandardMessagingCard { graphic { __typename ...destinationRecommendationIcon } links { action { target accessibility analytics { __typename ...destinationRecommendationAnalytics } resource { value } } } message rightIcon { __typename ...destinationRecommendationIcon } }  fragment bestTimeToGoMonthlyHotelPricingCard on DestinationPriceInsightModule { priceSection { analytics { __typename ...clientSideAnalytics } interaction { __typename ...clientSideAnalytics } header { __typename ...egdsGraphicText } body { __typename ...egdsSpannableText } description } actionSection { __typename ...bestTimeToGoMessagingCard } legalSheet { closeText sheetType closeAnalytics { __typename ...clientSideAnalytics } } }  fragment bestTimeToGoMonthlyHistoricalForecast on DestinationMonthlyHistoricalForecast { monthsForecast { accessibility overallMaxTemperature overallMinTemperature monthsTabs { __typename ...bestTimeToGoMonthForecastTab } monthlyHotelCards { __typename ...bestTimeToGoMonthlyHotelPricingCard } } description actions { __typename ...bestTimeToGoMessagingCard } }";
        }

        public Companion() {
        }
    }

    /* compiled from: DestinationBestTimeToGoQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwm/c$c;", "Lma/y0$a;", "Lwm/c$a;", "bestTimeToGo", "<init>", "(Lwm/c$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwm/c$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwm/c$a;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.c$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final BestTimeToGo bestTimeToGo;

        public Data(BestTimeToGo bestTimeToGo) {
            this.bestTimeToGo = bestTimeToGo;
        }

        /* renamed from: a, reason: from getter */
        public final BestTimeToGo getBestTimeToGo() {
            return this.bestTimeToGo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.bestTimeToGo, ((Data) other).bestTimeToGo);
        }

        public int hashCode() {
            BestTimeToGo bestTimeToGo = this.bestTimeToGo;
            if (bestTimeToGo == null) {
                return 0;
            }
            return bestTimeToGo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(bestTimeToGo=" + this.bestTimeToGo + ")";
        }
    }

    /* compiled from: DestinationBestTimeToGoQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/c$d;", "", "", "__typename", "Ldn/k2;", "destinationRecommendationAnalytics", "<init>", "(Ljava/lang/String;Ldn/k2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/k2;", "()Ldn/k2;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.c$d, reason: from toString */
    public static final /* data */ class Impression {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DestinationRecommendationAnalytics destinationRecommendationAnalytics;

        public Impression(@NotNull String __typename, @NotNull DestinationRecommendationAnalytics destinationRecommendationAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(destinationRecommendationAnalytics, "destinationRecommendationAnalytics");
            this.__typename = __typename;
            this.destinationRecommendationAnalytics = destinationRecommendationAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DestinationRecommendationAnalytics getDestinationRecommendationAnalytics() {
            return this.destinationRecommendationAnalytics;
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
            if (!(other instanceof Impression)) {
                return false;
            }
            Impression impression = (Impression) other;
            return Intrinsics.m123810e(this.__typename, impression.__typename) && Intrinsics.m123810e(this.destinationRecommendationAnalytics, impression.destinationRecommendationAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.destinationRecommendationAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Impression(__typename=" + this.__typename + ", destinationRecommendationAnalytics=" + this.destinationRecommendationAnalytics + ")";
        }
    }

    /* compiled from: DestinationBestTimeToGoQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/c$e;", "", "", "__typename", "Ldn/q;", "bestTimeToGoMonthlyHistoricalForecast", "<init>", "(Ljava/lang/String;Ldn/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/q;", "()Ldn/q;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.c$e, reason: from toString */
    public static final /* data */ class MonthlyHistoricalForecast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BestTimeToGoMonthlyHistoricalForecast bestTimeToGoMonthlyHistoricalForecast;

        public MonthlyHistoricalForecast(@NotNull String __typename, @NotNull BestTimeToGoMonthlyHistoricalForecast bestTimeToGoMonthlyHistoricalForecast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bestTimeToGoMonthlyHistoricalForecast, "bestTimeToGoMonthlyHistoricalForecast");
            this.__typename = __typename;
            this.bestTimeToGoMonthlyHistoricalForecast = bestTimeToGoMonthlyHistoricalForecast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BestTimeToGoMonthlyHistoricalForecast getBestTimeToGoMonthlyHistoricalForecast() {
            return this.bestTimeToGoMonthlyHistoricalForecast;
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
            if (!(other instanceof MonthlyHistoricalForecast)) {
                return false;
            }
            MonthlyHistoricalForecast monthlyHistoricalForecast = (MonthlyHistoricalForecast) other;
            return Intrinsics.m123810e(this.__typename, monthlyHistoricalForecast.__typename) && Intrinsics.m123810e(this.bestTimeToGoMonthlyHistoricalForecast, monthlyHistoricalForecast.bestTimeToGoMonthlyHistoricalForecast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bestTimeToGoMonthlyHistoricalForecast.hashCode();
        }

        @NotNull
        public String toString() {
            return "MonthlyHistoricalForecast(__typename=" + this.__typename + ", bestTimeToGoMonthlyHistoricalForecast=" + this.bestTimeToGoMonthlyHistoricalForecast + ")";
        }
    }

    /* compiled from: DestinationBestTimeToGoQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/c$f;", "", "", "__typename", "Lge/n7;", "egdsSpannableText", "<init>", "(Ljava/lang/String;Lge/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/n7;", "()Lge/n7;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.c$f, reason: from toString */
    public static final /* data */ class Subtitle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableText egdsSpannableText;

        public Subtitle(@NotNull String __typename, @NotNull EgdsSpannableText egdsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableText, "egdsSpannableText");
            this.__typename = __typename;
            this.egdsSpannableText = egdsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableText getEgdsSpannableText() {
            return this.egdsSpannableText;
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
            if (!(other instanceof Subtitle)) {
                return false;
            }
            Subtitle subtitle = (Subtitle) other;
            return Intrinsics.m123810e(this.__typename, subtitle.__typename) && Intrinsics.m123810e(this.egdsSpannableText, subtitle.egdsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Subtitle(__typename=" + this.__typename + ", egdsSpannableText=" + this.egdsSpannableText + ")";
        }
    }

    public DestinationBestTimeToGoQuery(@NotNull String placeId, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.placeId = placeId;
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
        return C46463b.m146340d(C83301l.f343639a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m252455a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationBestTimeToGoQuery)) {
            return false;
        }
        DestinationBestTimeToGoQuery destinationBestTimeToGoQuery = (DestinationBestTimeToGoQuery) other;
        return Intrinsics.m123810e(this.placeId, destinationBestTimeToGoQuery.placeId) && Intrinsics.m123810e(this.context, destinationBestTimeToGoQuery.context);
    }

    public int hashCode() {
        return (this.placeId.hashCode() * 31) + this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "76276d287e45fe95beea08857a214f2e57b2b5883b037063ec6fa70e80084dd1";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "DestinationBestTimeToGo";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C40886c.f159083a.m122638a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C83325p.f343705a.m262771a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "DestinationBestTimeToGoQuery(placeId=" + this.placeId + ", context=" + this.context + ")";
    }
}
