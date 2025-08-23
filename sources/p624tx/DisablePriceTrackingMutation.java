package p624tx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.PriceInsightsDisableMutationDataInput;
import md0.mf2;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p587rx.APIPriceInsightsTrackingView;
import p656ux.C76766d;
import p656ux.C76768f;
import p684vx.C78494b;
import qa.InterfaceC62145g;

/* compiled from: DisablePriceTrackingMutation.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0086\b\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003-0*BM\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b1\u0010/R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0010R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00058\u0006¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b0\u0010/¨\u00065"}, m122960d2 = {"Ltx/b;", "Lma/q0;", "Ltx/b$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/mf2;", "notificationPreference", "", "priceShown", "subscriptionId", "Lmd0/ot2;", "priceInsightsOperationData", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tx.b, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class DisablePriceTrackingMutation implements InterfaceC46494q0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<mf2> notificationPreference;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> priceShown;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subscriptionId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PriceInsightsDisableMutationDataInput> priceInsightsOperationData;

    /* compiled from: DisablePriceTrackingMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ltx/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tx.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m234347a() {
            return "mutation disablePriceTracking($context: ContextInput!, $notificationPreference: NotificationPreferenceType, $priceShown: String, $subscriptionId: String!, $priceInsightsOperationData: PriceInsightsDisableMutationDataInput) { disablePriceTracking(context: $context, notificationPreference: $notificationPreference, priceShown: $priceShown, subscriptionId: $subscriptionId, priceInsightsOperationData: $priceInsightsOperationData) { __typename ...APIPriceInsightsTrackingView } }  fragment APIClientAnalytics on ClientSideAnalytics { __typename linkName referrerId }  fragment APIPriceInsightsRetryDialogButtonAction on PriceInsightsRetryTrackingDialogButtonAction { analytics { __typename ...APIClientAnalytics } actionType }  fragment APIClientSideErrorRepresentationDialogFooterButtonAction on ClientSideErrorRepresentationDialogFooterButtonAction { __typename analytics { __typename ...APIClientAnalytics } accessibility actionType }  fragment APIClientSideErrorRepresentationDialogFooter on ClientSideErrorRepresentationDialogFooter { __typename buttons { __typename primary disabled accessibility action { __typename ...APIClientSideErrorRepresentationDialogFooterButtonAction } } }  fragment APIClientSideErrorRepresentationDialog on ClientSideErrorRepresentationDialog { __typename content heading paragraph dialogFooter { __typename ...APIClientSideErrorRepresentationDialogFooter } displayAnalytics { event referrerId } accessibility closeAnalytics { __typename ...APIClientAnalytics } }  fragment APIPriceInsightsExistingDialogButtonAction on PriceInsightsExistingDialogButtonAction { priceShown subscriptionId analytics { linkName referrerId } clientSideErrorRepresentationDialog { __typename ...APIClientSideErrorRepresentationDialog } timeSeriesTierShown priceTrend lowestPredictedPrice lowestPredictedPriceDate }  fragment APIPriceInsightsDialogFooter on EGDSInlineDialogFooter { buttons { __typename primary disabled accessibility action { __typename ...APIPriceInsightsRetryDialogButtonAction ...APIPriceInsightsExistingDialogButtonAction } } }  fragment APIExistingTrackingDialog on PriceInsightsExistingTrackingDialogAction { title description dialogFooter { __typename ...APIPriceInsightsDialogFooter } displayAnalytics { event referrerId } }  fragment APISystemNotificationPermissionsDisabledAction on UIDisableSystemNotificationsAction { cancelButtonText confirmationButtonText dialogMessageHeading dialogMessageSubHeading displayAnalytics { event referrerId } }  fragment APICreatePriceInsightsTrackingAction on UICreatePriceInsightsTrackingAction { priceShown accessibility existingTrackingDialog { __typename ...APIExistingTrackingDialog } systemNotificationPermissionsDisabledAction { __typename ...APISystemNotificationPermissionsDisabledAction } analytics { __typename ...APIClientAnalytics } clientSideErrorRepresentationDialog { __typename ...APIClientSideErrorRepresentationDialog } timeSeriesTierShown priceTrend lowestPredictedPrice lowestPredictedPriceDate }  fragment APIValidateTravelerLoggedInAction on UIValidateTravelerLoggedInAction { analytics { __typename ...APIClientAnalytics } clientSideErrorRepresentationDialog { __typename ...APIClientSideErrorRepresentationDialog } }  fragment APIPriceInsightsToggleOffAction on PriceInsightsTrackingToggleOffAction { accessibility subscriptionId priceShown analytics { __typename ...APIClientAnalytics } clientSideErrorRepresentationDialog { __typename ...APIClientSideErrorRepresentationDialog } timeSeriesTierShown priceTrend lowestPredictedPrice lowestPredictedPriceDate }  fragment APIPriceInsightsTrackingToggle on PriceInsightsTrackingToggle { checked checkedLabel enabled uncheckedLabel uncheckedDescription checkedDescription checkedAnalytics { linkName referrerId } uncheckedAnalytics { linkName referrerId } checkedAccessibilityDescription checkedAccessibilityLabel uncheckedAccessibilityDescription uncheckedAccessibilityLabel toggleOnAction { __typename ...APICreatePriceInsightsTrackingAction ...APIValidateTravelerLoggedInAction } toggleOffAction { __typename ...APIPriceInsightsToggleOffAction } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment APIRetryTrackingDialog on PriceInsightsTrackingRetryDialogAction { content heading paragraph dialogFooter { __typename ...APIPriceInsightsDialogFooter } displayAnalytics { event referrerId } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment icon on Icon { id description size token theme title spotLight }  fragment priceInsightsCloseDialogButtonAction on PriceInsightsCloseDialogButtonAction { analytics { __typename ...clickStreamEventFragment } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment priceInsightsOptOutOperationData on PriceInsightsOptOutOperationData { notificationPreferenceType subscriptionId }  fragment priceInsightsOptOutDialogButtonAction on PriceInsightsOptOutDialogButtonAction { analytics { __typename ...clickStreamEventFragment } clientSideErrorRepresentationDialog { __typename ...APIClientSideErrorRepresentationDialog } operationData { __typename ...priceInsightsOptOutOperationData } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment priceInsightsUIPrimaryButton on PriceInsightsUIPrimaryButton { disabled primary icon { __typename ...icon } action { __typename ...priceInsightsCloseDialogButtonAction ...priceInsightsOptOutDialogButtonAction } }  fragment priceInsightsUITertiaryButton on PriceInsightsUITertiaryButton { disabled primary icon { __typename ...icon } action { __typename ...priceInsightsCloseDialogButtonAction ...priceInsightsOptOutDialogButtonAction } }  fragment priceInsightsTrackingDialogFooter on PriceInsightsTrackingDialogFooter { buttons { __typename ...priceInsightsUIPrimaryButton ...priceInsightsUITertiaryButton } }  fragment priceInsightsDialog on PriceInsightsDialog { heading paragraph footer { __typename ...priceInsightsTrackingDialogFooter } closeAnalytics { __typename ...clickStreamEventFragment } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment ActionFragment on UILinkAction { accessibility analytics { linkName referrerId __typename } resource { value __typename } target __typename }  fragment PriceInsightsEGDSToast on EGDSToast { text button { __typename ... on UIPrimaryButton { accessibility primary } } action { __typename ...ActionFragment } actionText }  fragment PriceInsightsTrackingToast on PriceInsightsTrackingToast { egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } actionAnalytics { event { __typename ...clickStreamEventFragment } payload } toast { __typename ...PriceInsightsEGDSToast } }  fragment APIPriceInsightsTrackingView on PriceInsightsTrackingView { priceTrackingToggle { __typename ...APIPriceInsightsTrackingToggle } retryTrackingDialog { __typename ...APIRetryTrackingDialog } trackingDialog { __typename ...priceInsightsDialog } priceInsightsTrackingToast { __typename ...PriceInsightsTrackingToast } }";
        }

        public Companion() {
        }
    }

    /* compiled from: DisablePriceTrackingMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ltx/b$b;", "Lma/q0$a;", "Ltx/b$c;", "disablePriceTracking", "<init>", "(Ltx/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ltx/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltx/b$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tx.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final DisablePriceTracking disablePriceTracking;

        public Data(@NotNull DisablePriceTracking disablePriceTracking) {
            Intrinsics.checkNotNullParameter(disablePriceTracking, "disablePriceTracking");
            this.disablePriceTracking = disablePriceTracking;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DisablePriceTracking getDisablePriceTracking() {
            return this.disablePriceTracking;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.disablePriceTracking, ((Data) other).disablePriceTracking);
        }

        public int hashCode() {
            return this.disablePriceTracking.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(disablePriceTracking=" + this.disablePriceTracking + ")";
        }
    }

    /* compiled from: DisablePriceTrackingMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltx/b$c;", "", "", "__typename", "Lrx/x5;", "aPIPriceInsightsTrackingView", "<init>", "(Ljava/lang/String;Lrx/x5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/x5;", "()Lrx/x5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tx.b$c, reason: from toString */
    public static final /* data */ class DisablePriceTracking {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightsTrackingView aPIPriceInsightsTrackingView;

        public DisablePriceTracking(@NotNull String __typename, @NotNull APIPriceInsightsTrackingView aPIPriceInsightsTrackingView) {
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
            if (!(other instanceof DisablePriceTracking)) {
                return false;
            }
            DisablePriceTracking disablePriceTracking = (DisablePriceTracking) other;
            return Intrinsics.m123810e(this.__typename, disablePriceTracking.__typename) && Intrinsics.m123810e(this.aPIPriceInsightsTrackingView, disablePriceTracking.aPIPriceInsightsTrackingView);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIPriceInsightsTrackingView.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisablePriceTracking(__typename=" + this.__typename + ", aPIPriceInsightsTrackingView=" + this.aPIPriceInsightsTrackingView + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DisablePriceTrackingMutation(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends mf2> notificationPreference, @NotNull AbstractC46506w0<String> priceShown, @NotNull String subscriptionId, @NotNull AbstractC46506w0<PriceInsightsDisableMutationDataInput> priceInsightsOperationData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationPreference, "notificationPreference");
        Intrinsics.checkNotNullParameter(priceShown, "priceShown");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(priceInsightsOperationData, "priceInsightsOperationData");
        this.context = context;
        this.notificationPreference = notificationPreference;
        this.priceShown = priceShown;
        this.subscriptionId = subscriptionId;
        this.priceInsightsOperationData = priceInsightsOperationData;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C76766d.f311419a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<mf2> m234343b() {
        return this.notificationPreference;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<PriceInsightsDisableMutationDataInput> m234344c() {
        return this.priceInsightsOperationData;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m234345d() {
        return this.priceShown;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m234347a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisablePriceTrackingMutation)) {
            return false;
        }
        DisablePriceTrackingMutation disablePriceTrackingMutation = (DisablePriceTrackingMutation) other;
        return Intrinsics.m123810e(this.context, disablePriceTrackingMutation.context) && Intrinsics.m123810e(this.notificationPreference, disablePriceTrackingMutation.notificationPreference) && Intrinsics.m123810e(this.priceShown, disablePriceTrackingMutation.priceShown) && Intrinsics.m123810e(this.subscriptionId, disablePriceTrackingMutation.subscriptionId) && Intrinsics.m123810e(this.priceInsightsOperationData, disablePriceTrackingMutation.priceInsightsOperationData);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.notificationPreference.hashCode()) * 31) + this.priceShown.hashCode()) * 31) + this.subscriptionId.hashCode()) * 31) + this.priceInsightsOperationData.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "1b910701d61911fe5501b9a31a82fb19f7e0e578d4a81e8d84b46983fa7b6083";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "disablePriceTracking";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C78494b.f321576a.m246421a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C76768f.f311423a.m240512a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "DisablePriceTrackingMutation(context=" + this.context + ", notificationPreference=" + this.notificationPreference + ", priceShown=" + this.priceShown + ", subscriptionId=" + this.subscriptionId + ", priceInsightsOperationData=" + this.priceInsightsOperationData + ")";
    }

    public /* synthetic */ DisablePriceTrackingMutation(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, String str, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, str, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
