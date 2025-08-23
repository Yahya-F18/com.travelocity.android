package p392kx;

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
import mx.C53325a;
import org.jetbrains.annotations.NotNull;
import p417lx.C45577a;
import p417lx.C45580d;
import p587rx.APIPriceInsightsTrackingView;
import qa.InterfaceC62145g;

/* compiled from: AndroidPriceInsightsTrackingViewQuery.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,.2)B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b!\u0010\u000fJ\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b,\u00101¨\u00063"}, m122960d2 = {"Lkx/a;", "Lma/y0;", "Lkx/a$b;", "Lmd0/u40;", "context", "Lmd0/eu2;", "searchContext", "Lma/w0;", "", "Lmd0/mt2;", "deepLinkQueryParams", "<init>", "(Lmd0/u40;Lmd0/eu2;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/eu2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/eu2;", "Lma/w0;", "()Lma/w0;", "d", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kx.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class AndroidPriceInsightsTrackingViewQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f167969e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PriceInsightsSearchContextInput searchContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<PriceInsightsDeepLinkQueryParamInput>> deepLinkQueryParams;

    /* compiled from: AndroidPriceInsightsTrackingViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lkx/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kx.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m133400a() {
            return "query androidPriceInsightsTrackingView($context: ContextInput!, $searchContext: PriceInsightsSearchContextInput!, $deepLinkQueryParams: [PriceInsightsDeepLinkQueryParamInput!]) { priceInsights(context: $context) { priceInsightsTrackingView(searchContext: $searchContext, deepLinkQueryParams: $deepLinkQueryParams) { __typename ...APIPriceInsightsTrackingView } } }  fragment APIClientAnalytics on ClientSideAnalytics { __typename linkName referrerId }  fragment APIPriceInsightsRetryDialogButtonAction on PriceInsightsRetryTrackingDialogButtonAction { analytics { __typename ...APIClientAnalytics } actionType }  fragment APIClientSideErrorRepresentationDialogFooterButtonAction on ClientSideErrorRepresentationDialogFooterButtonAction { __typename analytics { __typename ...APIClientAnalytics } accessibility actionType }  fragment APIClientSideErrorRepresentationDialogFooter on ClientSideErrorRepresentationDialogFooter { __typename buttons { __typename primary disabled accessibility action { __typename ...APIClientSideErrorRepresentationDialogFooterButtonAction } } }  fragment APIClientSideErrorRepresentationDialog on ClientSideErrorRepresentationDialog { __typename content heading paragraph dialogFooter { __typename ...APIClientSideErrorRepresentationDialogFooter } displayAnalytics { event referrerId } accessibility closeAnalytics { __typename ...APIClientAnalytics } }  fragment APIPriceInsightsExistingDialogButtonAction on PriceInsightsExistingDialogButtonAction { priceShown subscriptionId analytics { linkName referrerId } clientSideErrorRepresentationDialog { __typename ...APIClientSideErrorRepresentationDialog } timeSeriesTierShown priceTrend lowestPredictedPrice lowestPredictedPriceDate }  fragment APIPriceInsightsDialogFooter on EGDSInlineDialogFooter { buttons { __typename primary disabled accessibility action { __typename ...APIPriceInsightsRetryDialogButtonAction ...APIPriceInsightsExistingDialogButtonAction } } }  fragment APIExistingTrackingDialog on PriceInsightsExistingTrackingDialogAction { title description dialogFooter { __typename ...APIPriceInsightsDialogFooter } displayAnalytics { event referrerId } }  fragment APISystemNotificationPermissionsDisabledAction on UIDisableSystemNotificationsAction { cancelButtonText confirmationButtonText dialogMessageHeading dialogMessageSubHeading displayAnalytics { event referrerId } }  fragment APICreatePriceInsightsTrackingAction on UICreatePriceInsightsTrackingAction { priceShown accessibility existingTrackingDialog { __typename ...APIExistingTrackingDialog } systemNotificationPermissionsDisabledAction { __typename ...APISystemNotificationPermissionsDisabledAction } analytics { __typename ...APIClientAnalytics } clientSideErrorRepresentationDialog { __typename ...APIClientSideErrorRepresentationDialog } timeSeriesTierShown priceTrend lowestPredictedPrice lowestPredictedPriceDate }  fragment APIValidateTravelerLoggedInAction on UIValidateTravelerLoggedInAction { analytics { __typename ...APIClientAnalytics } clientSideErrorRepresentationDialog { __typename ...APIClientSideErrorRepresentationDialog } }  fragment APIPriceInsightsToggleOffAction on PriceInsightsTrackingToggleOffAction { accessibility subscriptionId priceShown analytics { __typename ...APIClientAnalytics } clientSideErrorRepresentationDialog { __typename ...APIClientSideErrorRepresentationDialog } timeSeriesTierShown priceTrend lowestPredictedPrice lowestPredictedPriceDate }  fragment APIPriceInsightsTrackingToggle on PriceInsightsTrackingToggle { checked checkedLabel enabled uncheckedLabel uncheckedDescription checkedDescription checkedAnalytics { linkName referrerId } uncheckedAnalytics { linkName referrerId } checkedAccessibilityDescription checkedAccessibilityLabel uncheckedAccessibilityDescription uncheckedAccessibilityLabel toggleOnAction { __typename ...APICreatePriceInsightsTrackingAction ...APIValidateTravelerLoggedInAction } toggleOffAction { __typename ...APIPriceInsightsToggleOffAction } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment APIRetryTrackingDialog on PriceInsightsTrackingRetryDialogAction { content heading paragraph dialogFooter { __typename ...APIPriceInsightsDialogFooter } displayAnalytics { event referrerId } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment icon on Icon { id description size token theme title spotLight }  fragment priceInsightsCloseDialogButtonAction on PriceInsightsCloseDialogButtonAction { analytics { __typename ...clickStreamEventFragment } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment priceInsightsOptOutOperationData on PriceInsightsOptOutOperationData { notificationPreferenceType subscriptionId }  fragment priceInsightsOptOutDialogButtonAction on PriceInsightsOptOutDialogButtonAction { analytics { __typename ...clickStreamEventFragment } clientSideErrorRepresentationDialog { __typename ...APIClientSideErrorRepresentationDialog } operationData { __typename ...priceInsightsOptOutOperationData } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment priceInsightsUIPrimaryButton on PriceInsightsUIPrimaryButton { disabled primary icon { __typename ...icon } action { __typename ...priceInsightsCloseDialogButtonAction ...priceInsightsOptOutDialogButtonAction } }  fragment priceInsightsUITertiaryButton on PriceInsightsUITertiaryButton { disabled primary icon { __typename ...icon } action { __typename ...priceInsightsCloseDialogButtonAction ...priceInsightsOptOutDialogButtonAction } }  fragment priceInsightsTrackingDialogFooter on PriceInsightsTrackingDialogFooter { buttons { __typename ...priceInsightsUIPrimaryButton ...priceInsightsUITertiaryButton } }  fragment priceInsightsDialog on PriceInsightsDialog { heading paragraph footer { __typename ...priceInsightsTrackingDialogFooter } closeAnalytics { __typename ...clickStreamEventFragment } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment ActionFragment on UILinkAction { accessibility analytics { linkName referrerId __typename } resource { value __typename } target __typename }  fragment PriceInsightsEGDSToast on EGDSToast { text button { __typename ... on UIPrimaryButton { accessibility primary } } action { __typename ...ActionFragment } actionText }  fragment PriceInsightsTrackingToast on PriceInsightsTrackingToast { egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } actionAnalytics { event { __typename ...clickStreamEventFragment } payload } toast { __typename ...PriceInsightsEGDSToast } }  fragment APIPriceInsightsTrackingView on PriceInsightsTrackingView { priceTrackingToggle { __typename ...APIPriceInsightsTrackingToggle } retryTrackingDialog { __typename ...APIRetryTrackingDialog } trackingDialog { __typename ...priceInsightsDialog } priceInsightsTrackingToast { __typename ...PriceInsightsTrackingToast } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidPriceInsightsTrackingViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lkx/a$b;", "Lma/y0$a;", "Lkx/a$c;", "priceInsights", "<init>", "(Lkx/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lkx/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkx/a$c;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kx.a$b, reason: from toString */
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

    /* compiled from: AndroidPriceInsightsTrackingViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lkx/a$c;", "", "Lkx/a$d;", "priceInsightsTrackingView", "<init>", "(Lkx/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkx/a$d;", "()Lkx/a$d;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kx.a$c, reason: from toString */
    public static final /* data */ class PriceInsights {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final PriceInsightsTrackingView priceInsightsTrackingView;

        public PriceInsights(PriceInsightsTrackingView priceInsightsTrackingView) {
            this.priceInsightsTrackingView = priceInsightsTrackingView;
        }

        /* renamed from: a, reason: from getter */
        public final PriceInsightsTrackingView getPriceInsightsTrackingView() {
            return this.priceInsightsTrackingView;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PriceInsights) && Intrinsics.m123810e(this.priceInsightsTrackingView, ((PriceInsights) other).priceInsightsTrackingView);
        }

        public int hashCode() {
            PriceInsightsTrackingView priceInsightsTrackingView = this.priceInsightsTrackingView;
            if (priceInsightsTrackingView == null) {
                return 0;
            }
            return priceInsightsTrackingView.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceInsights(priceInsightsTrackingView=" + this.priceInsightsTrackingView + ")";
        }
    }

    /* compiled from: AndroidPriceInsightsTrackingViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkx/a$d;", "", "", "__typename", "Lrx/x5;", "aPIPriceInsightsTrackingView", "<init>", "(Ljava/lang/String;Lrx/x5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/x5;", "()Lrx/x5;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kx.a$d, reason: from toString */
    public static final /* data */ class PriceInsightsTrackingView {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightsTrackingView aPIPriceInsightsTrackingView;

        public PriceInsightsTrackingView(@NotNull String __typename, @NotNull APIPriceInsightsTrackingView aPIPriceInsightsTrackingView) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIPriceInsightsTrackingView, "aPIPriceInsightsTrackingView");
            this.__typename = __typename;
            this.aPIPriceInsightsTrackingView = aPIPriceInsightsTrackingView;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIPriceInsightsTrackingView getAPIPriceInsightsTrackingView() {
            return this.aPIPriceInsightsTrackingView;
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
            if (!(other instanceof PriceInsightsTrackingView)) {
                return false;
            }
            PriceInsightsTrackingView priceInsightsTrackingView = (PriceInsightsTrackingView) other;
            return Intrinsics.m123810e(this.__typename, priceInsightsTrackingView.__typename) && Intrinsics.m123810e(this.aPIPriceInsightsTrackingView, priceInsightsTrackingView.aPIPriceInsightsTrackingView);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIPriceInsightsTrackingView.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceInsightsTrackingView(__typename=" + this.__typename + ", aPIPriceInsightsTrackingView=" + this.aPIPriceInsightsTrackingView + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidPriceInsightsTrackingViewQuery(@NotNull ContextInput context, @NotNull PriceInsightsSearchContextInput searchContext, @NotNull AbstractC46506w0<? extends List<PriceInsightsDeepLinkQueryParamInput>> deepLinkQueryParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchContext, "searchContext");
        Intrinsics.checkNotNullParameter(deepLinkQueryParams, "deepLinkQueryParams");
        this.context = context;
        this.searchContext = searchContext;
        this.deepLinkQueryParams = deepLinkQueryParams;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C45577a.f183023a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<PriceInsightsDeepLinkQueryParamInput>> m133398b() {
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
        return INSTANCE.m133400a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidPriceInsightsTrackingViewQuery)) {
            return false;
        }
        AndroidPriceInsightsTrackingViewQuery androidPriceInsightsTrackingViewQuery = (AndroidPriceInsightsTrackingViewQuery) other;
        return Intrinsics.m123810e(this.context, androidPriceInsightsTrackingViewQuery.context) && Intrinsics.m123810e(this.searchContext, androidPriceInsightsTrackingViewQuery.searchContext) && Intrinsics.m123810e(this.deepLinkQueryParams, androidPriceInsightsTrackingViewQuery.deepLinkQueryParams);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.searchContext.hashCode()) * 31) + this.deepLinkQueryParams.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "baea173bdf27f709410283d9911a46ff1167aa38484c2ab6ba90814d500721fe";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidPriceInsightsTrackingView";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C53325a.f213747a.m167155a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C45580d.f183032a.m143546a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidPriceInsightsTrackingViewQuery(context=" + this.context + ", searchContext=" + this.searchContext + ", deepLinkQueryParams=" + this.deepLinkQueryParams + ")";
    }
}
