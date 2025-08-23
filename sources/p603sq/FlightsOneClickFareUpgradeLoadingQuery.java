package p603sq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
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
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.ShoppingContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p621tq.C73928e;
import p621tq.C73934k;
import p650uq.FlightsOneClickFareUpgradeCardLoading;
import p650uq.FlightsOneClickFareUpgradeFragment;
import p713wq.C80233b;
import qa.InterfaceC62145g;

/* compiled from: FlightsOneClickFareUpgradeLoadingQuery.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007-01342*BE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b0\u0010/R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b1\u0010/¨\u00065"}, m122960d2 = {"Lsq/b;", "Lma/y0;", "Lsq/b$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/v21;", "flightsDetailComponentsCriteria", "Lmd0/x21;", "flightsDetailCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sq.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsOneClickFareUpgradeLoadingQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f278748f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* compiled from: FlightsOneClickFareUpgradeLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lsq/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sq.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m217216a() {
            return "query FlightsOneClickFareUpgradeLoadingQuery($context: ContextInput!, $flightsDetailComponentsCriteria: FlightsDetailComponentsCriteriaInput, $flightsDetailCriteria: FlightsDetailCriteriaInput, $shoppingContext: ShoppingContextInput) { flightsDetail(context: $context, flightsDetailCriteria: $flightsDetailCriteria, flightsDetailComponentsCriteria: $flightsDetailComponentsCriteria, queryState: LOADING, shoppingContext: $shoppingContext) { flightsOneClickFareUpgrade { __typename oneClickFareUpgrade { __typename ...FlightsOneClickFareUpgradeFragment } oneClickFareUpgradeCard { __typename ...FlightsOneClickFareUpgradeCardLoading } ... on FlightsOneClickFareUpgradeCardLoading { isSplitTicketBannerAvailable } } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiButton on UIButton { __typename ...uiPrimaryButton ...uiSecondaryButton }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment carouselButton on CarouselButton { button { __typename ...uiButton } action { __typename ...uiLinkAction } }  fragment egdsCarouselItem on EGDSCarouselItem { __typename id ...carouselButton }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment FlightsOneClickFareUpgradeFragment on EGDSCarousel { carouselId items { __typename ...egdsCarouselItem } previousButton { __typename ...egdsButton } nextButton { __typename ...egdsButton } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsTextWrapper on EGDSText { __typename ...egdsHeading ...egdsGraphicText ...egdsPlainText ...egdsStylizedText ...egdsIconText ...egdsParagraph ...egdsStandardLink ...egdsSpannableText ...egdsInlineLink }  fragment FlightsSelectedFareSectionTitleFragment on FareSectionTitle { title { __typename ...egdsTextWrapper } icon { __typename ...icon } fareNameAvailable }  fragment FlightsOneClickFareUpgradeCardLoading on FlightsOneClickFareUpgradeCard { selectedFareSection { title { __typename ...FlightsSelectedFareSectionTitleFragment } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lsq/b$b;", "Lma/y0$a;", "Lsq/b$c;", "flightsDetail", "<init>", "(Lsq/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lsq/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsq/b$c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sq.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetail flightsDetail;

        public Data(@NotNull FlightsDetail flightsDetail) {
            Intrinsics.checkNotNullParameter(flightsDetail, "flightsDetail");
            this.flightsDetail = flightsDetail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetail getFlightsDetail() {
            return this.flightsDetail;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.flightsDetail, ((Data) other).flightsDetail);
        }

        public int hashCode() {
            return this.flightsDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(flightsDetail=" + this.flightsDetail + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsq/b$c;", "", "Lsq/b$d;", "flightsOneClickFareUpgrade", "<init>", "(Lsq/b$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsq/b$d;", "()Lsq/b$d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sq.b$c, reason: from toString */
    public static final /* data */ class FlightsDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final FlightsOneClickFareUpgrade flightsOneClickFareUpgrade;

        public FlightsDetail(FlightsOneClickFareUpgrade flightsOneClickFareUpgrade) {
            this.flightsOneClickFareUpgrade = flightsOneClickFareUpgrade;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsOneClickFareUpgrade getFlightsOneClickFareUpgrade() {
            return this.flightsOneClickFareUpgrade;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsDetail) && Intrinsics.m123810e(this.flightsOneClickFareUpgrade, ((FlightsDetail) other).flightsOneClickFareUpgrade);
        }

        public int hashCode() {
            FlightsOneClickFareUpgrade flightsOneClickFareUpgrade = this.flightsOneClickFareUpgrade;
            if (flightsOneClickFareUpgrade == null) {
                return 0;
            }
            return flightsOneClickFareUpgrade.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsDetail(flightsOneClickFareUpgrade=" + this.flightsOneClickFareUpgrade + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\u0016\u0010 ¨\u0006!"}, m122960d2 = {"Lsq/b$d;", "", "", "__typename", "Lsq/b$f;", "oneClickFareUpgrade", "", "Lsq/b$g;", "oneClickFareUpgradeCard", "Lsq/b$e;", "onFlightsOneClickFareUpgradeCardLoading", "<init>", "(Ljava/lang/String;Lsq/b$f;Ljava/util/List;Lsq/b$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lsq/b$f;", "()Lsq/b$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "Lsq/b$e;", "()Lsq/b$e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sq.b$d, reason: from toString */
    public static final /* data */ class FlightsOneClickFareUpgrade {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OneClickFareUpgrade oneClickFareUpgrade;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<OneClickFareUpgradeCard> oneClickFareUpgradeCard;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OnFlightsOneClickFareUpgradeCardLoading onFlightsOneClickFareUpgradeCardLoading;

        public FlightsOneClickFareUpgrade(@NotNull String __typename, OneClickFareUpgrade oneClickFareUpgrade, List<OneClickFareUpgradeCard> list, OnFlightsOneClickFareUpgradeCardLoading onFlightsOneClickFareUpgradeCardLoading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.oneClickFareUpgrade = oneClickFareUpgrade;
            this.oneClickFareUpgradeCard = list;
            this.onFlightsOneClickFareUpgradeCardLoading = onFlightsOneClickFareUpgradeCardLoading;
        }

        /* renamed from: a, reason: from getter */
        public final OnFlightsOneClickFareUpgradeCardLoading getOnFlightsOneClickFareUpgradeCardLoading() {
            return this.onFlightsOneClickFareUpgradeCardLoading;
        }

        /* renamed from: b, reason: from getter */
        public final OneClickFareUpgrade getOneClickFareUpgrade() {
            return this.oneClickFareUpgrade;
        }

        /* renamed from: c */
        public final List<OneClickFareUpgradeCard> m217221c() {
            return this.oneClickFareUpgradeCard;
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
            if (!(other instanceof FlightsOneClickFareUpgrade)) {
                return false;
            }
            FlightsOneClickFareUpgrade flightsOneClickFareUpgrade = (FlightsOneClickFareUpgrade) other;
            return Intrinsics.m123810e(this.__typename, flightsOneClickFareUpgrade.__typename) && Intrinsics.m123810e(this.oneClickFareUpgrade, flightsOneClickFareUpgrade.oneClickFareUpgrade) && Intrinsics.m123810e(this.oneClickFareUpgradeCard, flightsOneClickFareUpgrade.oneClickFareUpgradeCard) && Intrinsics.m123810e(this.onFlightsOneClickFareUpgradeCardLoading, flightsOneClickFareUpgrade.onFlightsOneClickFareUpgradeCardLoading);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OneClickFareUpgrade oneClickFareUpgrade = this.oneClickFareUpgrade;
            int iHashCode2 = (iHashCode + (oneClickFareUpgrade == null ? 0 : oneClickFareUpgrade.hashCode())) * 31;
            List<OneClickFareUpgradeCard> list = this.oneClickFareUpgradeCard;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            OnFlightsOneClickFareUpgradeCardLoading onFlightsOneClickFareUpgradeCardLoading = this.onFlightsOneClickFareUpgradeCardLoading;
            return iHashCode3 + (onFlightsOneClickFareUpgradeCardLoading != null ? onFlightsOneClickFareUpgradeCardLoading.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsOneClickFareUpgrade(__typename=" + this.__typename + ", oneClickFareUpgrade=" + this.oneClickFareUpgrade + ", oneClickFareUpgradeCard=" + this.oneClickFareUpgradeCard + ", onFlightsOneClickFareUpgradeCardLoading=" + this.onFlightsOneClickFareUpgradeCardLoading + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lsq/b$e;", "", "", "isSplitTicketBannerAvailable", "<init>", "(Ljava/lang/Boolean;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sq.b$e, reason: from toString */
    public static final /* data */ class OnFlightsOneClickFareUpgradeCardLoading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Boolean isSplitTicketBannerAvailable;

        public OnFlightsOneClickFareUpgradeCardLoading(Boolean bool) {
            this.isSplitTicketBannerAvailable = bool;
        }

        /* renamed from: a, reason: from getter */
        public final Boolean getIsSplitTicketBannerAvailable() {
            return this.isSplitTicketBannerAvailable;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnFlightsOneClickFareUpgradeCardLoading) && Intrinsics.m123810e(this.isSplitTicketBannerAvailable, ((OnFlightsOneClickFareUpgradeCardLoading) other).isSplitTicketBannerAvailable);
        }

        public int hashCode() {
            Boolean bool = this.isSplitTicketBannerAvailable;
            if (bool == null) {
                return 0;
            }
            return bool.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsOneClickFareUpgradeCardLoading(isSplitTicketBannerAvailable=" + this.isSplitTicketBannerAvailable + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsq/b$f;", "", "", "__typename", "Luq/d0;", "flightsOneClickFareUpgradeFragment", "<init>", "(Ljava/lang/String;Luq/d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/d0;", "()Luq/d0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sq.b$f, reason: from toString */
    public static final /* data */ class OneClickFareUpgrade {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsOneClickFareUpgradeFragment flightsOneClickFareUpgradeFragment;

        public OneClickFareUpgrade(@NotNull String __typename, @NotNull FlightsOneClickFareUpgradeFragment flightsOneClickFareUpgradeFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsOneClickFareUpgradeFragment, "flightsOneClickFareUpgradeFragment");
            this.__typename = __typename;
            this.flightsOneClickFareUpgradeFragment = flightsOneClickFareUpgradeFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsOneClickFareUpgradeFragment getFlightsOneClickFareUpgradeFragment() {
            return this.flightsOneClickFareUpgradeFragment;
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
            if (!(other instanceof OneClickFareUpgrade)) {
                return false;
            }
            OneClickFareUpgrade oneClickFareUpgrade = (OneClickFareUpgrade) other;
            return Intrinsics.m123810e(this.__typename, oneClickFareUpgrade.__typename) && Intrinsics.m123810e(this.flightsOneClickFareUpgradeFragment, oneClickFareUpgrade.flightsOneClickFareUpgradeFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsOneClickFareUpgradeFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OneClickFareUpgrade(__typename=" + this.__typename + ", flightsOneClickFareUpgradeFragment=" + this.flightsOneClickFareUpgradeFragment + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsq/b$g;", "", "", "__typename", "Luq/z;", "flightsOneClickFareUpgradeCardLoading", "<init>", "(Ljava/lang/String;Luq/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/z;", "()Luq/z;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sq.b$g, reason: from toString */
    public static final /* data */ class OneClickFareUpgradeCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsOneClickFareUpgradeCardLoading flightsOneClickFareUpgradeCardLoading;

        public OneClickFareUpgradeCard(@NotNull String __typename, @NotNull FlightsOneClickFareUpgradeCardLoading flightsOneClickFareUpgradeCardLoading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsOneClickFareUpgradeCardLoading, "flightsOneClickFareUpgradeCardLoading");
            this.__typename = __typename;
            this.flightsOneClickFareUpgradeCardLoading = flightsOneClickFareUpgradeCardLoading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsOneClickFareUpgradeCardLoading getFlightsOneClickFareUpgradeCardLoading() {
            return this.flightsOneClickFareUpgradeCardLoading;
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
            if (!(other instanceof OneClickFareUpgradeCard)) {
                return false;
            }
            OneClickFareUpgradeCard oneClickFareUpgradeCard = (OneClickFareUpgradeCard) other;
            return Intrinsics.m123810e(this.__typename, oneClickFareUpgradeCard.__typename) && Intrinsics.m123810e(this.flightsOneClickFareUpgradeCardLoading, oneClickFareUpgradeCard.flightsOneClickFareUpgradeCardLoading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsOneClickFareUpgradeCardLoading.hashCode();
        }

        @NotNull
        public String toString() {
            return "OneClickFareUpgradeCard(__typename=" + this.__typename + ", flightsOneClickFareUpgradeCardLoading=" + this.flightsOneClickFareUpgradeCardLoading + ")";
        }
    }

    public FlightsOneClickFareUpgradeLoadingQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        this.context = context;
        this.flightsDetailComponentsCriteria = flightsDetailComponentsCriteria;
        this.flightsDetailCriteria = flightsDetailCriteria;
        this.shoppingContext = shoppingContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C73928e.f298665a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> m217213b() {
        return this.flightsDetailComponentsCriteria;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<FlightsDetailCriteriaInput> m217214c() {
        return this.flightsDetailCriteria;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<ShoppingContextInput> m217215d() {
        return this.shoppingContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m217216a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsOneClickFareUpgradeLoadingQuery)) {
            return false;
        }
        FlightsOneClickFareUpgradeLoadingQuery flightsOneClickFareUpgradeLoadingQuery = (FlightsOneClickFareUpgradeLoadingQuery) other;
        return Intrinsics.m123810e(this.context, flightsOneClickFareUpgradeLoadingQuery.context) && Intrinsics.m123810e(this.flightsDetailComponentsCriteria, flightsOneClickFareUpgradeLoadingQuery.flightsDetailComponentsCriteria) && Intrinsics.m123810e(this.flightsDetailCriteria, flightsOneClickFareUpgradeLoadingQuery.flightsDetailCriteria) && Intrinsics.m123810e(this.shoppingContext, flightsOneClickFareUpgradeLoadingQuery.shoppingContext);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.flightsDetailComponentsCriteria.hashCode()) * 31) + this.flightsDetailCriteria.hashCode()) * 31) + this.shoppingContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "23cab97f0a076df9034eb7ec8311e68755434da641bca450730627de3adb2d9f";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "FlightsOneClickFareUpgradeLoadingQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C80233b.f331709a.m253564a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C73934k.f298683a.m233153a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "FlightsOneClickFareUpgradeLoadingQuery(context=" + this.context + ", flightsDetailComponentsCriteria=" + this.flightsDetailComponentsCriteria + ", flightsDetailCriteria=" + this.flightsDetailCriteria + ", shoppingContext=" + this.shoppingContext + ")";
    }
}
