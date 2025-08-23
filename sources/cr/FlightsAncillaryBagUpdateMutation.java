package cr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import ge.EgdsToast;
import gr.C30586c;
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
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.FlightsDetailAncillaryUpdateCriteriaInput;
import md0.ShoppingContextInput;
import md0.sd2;
import mp.FlightsBagsCriticalErrorMessagingFragment;
import mp.FlightsBagsInfoMessagingPresentationFragment;
import mp.FlightsClickStreamAnalyticsFragment;
import org.jetbrains.annotations.NotNull;
import p186dr.C23000u;
import p186dr.C23005z;
import qa.InterfaceC62145g;

/* compiled from: FlightsAncillaryBagUpdateMutation.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006,3/24)B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b!\u0010\u0010J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b2\u00100\u001a\u0004\b2\u00101¨\u00065"}, m122960d2 = {"Lcr/c;", "Lma/q0;", "Lcr/c$b;", "Lmd0/u40;", "context", "Lmd0/u21;", "detailAncillaryUpdateCriteria", "Lma/w0;", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "", "isFISSteppedEnabled", "<init>", "(Lmd0/u40;Lmd0/u21;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/u21;", "()Lmd0/u21;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "e", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cr.c, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsAncillaryBagUpdateMutation implements InterfaceC46494q0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f70558f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsDetailAncillaryUpdateCriteriaInput detailAncillaryUpdateCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> isFISSteppedEnabled;

    /* compiled from: FlightsAncillaryBagUpdateMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcr/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m59920a() {
            return "mutation FlightsAncillaryBagUpdate($context: ContextInput!, $detailAncillaryUpdateCriteria: FlightsDetailAncillaryUpdateCriteriaInput!, $shoppingContext: ShoppingContextInput, $isFISSteppedEnabled: Boolean! = false ) { flightsAncillaryUpdate(context: $context, detailAncillaryUpdateCriteria: $detailAncillaryUpdateCriteria, shoppingContext: $shoppingContext) { error ancillaryId egcsDisplayAnalytics @include(if: $isFISSteppedEnabled) { __typename ...FlightsClickStreamAnalyticsFragment } errorMessage @include(if: $isFISSteppedEnabled) { __typename ...FlightsBagsCriticalErrorMessagingFragment ...FlightsBagsInfoMessagingPresentationFragment } selectionToastMessage @include(if: $isFISSteppedEnabled) { __typename ...egdsToast } } }  fragment EGAnalyticsTrackingFragment on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation clickstreamTraceId }  fragment FlightsClickStreamAnalyticsFragment on FlightsClickStreamAnalytics { event { __typename ...EGAnalyticsTrackingFragment } payload }  fragment FlightsIconFragment on Icon { description id size theme title token withBackground }  fragment ClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } urls }  fragment httpURI on HttpURI { value relativePath }  fragment SearchCriteriaFragment on FlightsJourneySearchCriteria { flightsSearchContext { hasCreditRedemptionIntent originalBookingId searchCriteriaMismatch tripType previousOriginalBookingId } travelerDetails { ages count travelerType } }  fragment BagsClientActionFragment on FlightsClientAction { __typename accessibility analyticsList { __typename ...ClientSideAnalyticsFragment } ... on FlightsTriggerDialogOrSheetAction { dialogAction dialogTriggerDialogId: dialogId } ... on FlightsCreditSelectionAction { originalBookingId } ... on FlightsResourceLinkAction { resource { __typename ...httpURI } egcsOnClickAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } } ... on FlightsSelectionAction { value } ... on FlightsSearchCriteriaChangeAction { searchCriteria { __typename ...SearchCriteriaFragment } } ... on FlightsBoundNavigation { jcid mipt pageId stepIndicatorJcid } ... on FlightsNavigateToDetails { dialogId nextPage { __typename ...httpURI } packagesUrl { __typename ...httpURI } } ... on MultiItemSelectProducts { flightsOfferNaturalKeys { flightNaturalKey { offerToken productTokens travelers { age type } } } multiItemPriceToken multiItemSessionId } ... on MultiItemSelectPackage { packageOfferId } ... on InsuranceSwitchToggleAction { insuranceCriteria { freePmpCustomerPlacement selectedProductId } jcidValue: jcid checkedAccessibilityAnnouncement uncheckedAccessibilityAnnouncement } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment FlightsBagsExperienceActionButtonFragment on FlightsExperienceActionButton { clientAction { __typename ...BagsClientActionFragment } disabled primary style accessibility egcsOnClickAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment FlightsBagsCriticalErrorMessagingFragment on FlightsCriticalErrorMessaging { icon { __typename ...FlightsIconFragment } displayAnalytics { __typename ...ClientSideAnalyticsFragment } egcsDisplayAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } message primaryAction { __typename ...FlightsBagsExperienceActionButtonFragment } secondaryAction { __typename ...FlightsBagsExperienceActionButtonFragment } title }  fragment FlightsBagsInfoMessagingPresentationFragment on FlightsInfoMessagingPresentation { displayAnalytics { __typename ...ClientSideAnalyticsFragment } egcsDisplayAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } icon { __typename ...FlightsIconFragment } message title }  fragment egdsToast on EGDSToast { text }";
        }

        public Companion() {
        }
    }

    /* compiled from: FlightsAncillaryBagUpdateMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcr/c$b;", "Lma/q0$a;", "Lcr/c$e;", "flightsAncillaryUpdate", "<init>", "(Lcr/c$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcr/c$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcr/c$e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.c$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightsAncillaryUpdate flightsAncillaryUpdate;

        public Data(FlightsAncillaryUpdate flightsAncillaryUpdate) {
            this.flightsAncillaryUpdate = flightsAncillaryUpdate;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsAncillaryUpdate getFlightsAncillaryUpdate() {
            return this.flightsAncillaryUpdate;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.flightsAncillaryUpdate, ((Data) other).flightsAncillaryUpdate);
        }

        public int hashCode() {
            FlightsAncillaryUpdate flightsAncillaryUpdate = this.flightsAncillaryUpdate;
            if (flightsAncillaryUpdate == null) {
                return 0;
            }
            return flightsAncillaryUpdate.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(flightsAncillaryUpdate=" + this.flightsAncillaryUpdate + ")";
        }
    }

    /* compiled from: FlightsAncillaryBagUpdateMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcr/c$c;", "", "", "__typename", "Lmp/s4;", "flightsClickStreamAnalyticsFragment", "<init>", "(Ljava/lang/String;Lmp/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/s4;", "()Lmp/s4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.c$c, reason: from toString */
    public static final /* data */ class EgcsDisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment;

        public EgcsDisplayAnalytic(@NotNull String __typename, @NotNull FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsClickStreamAnalyticsFragment, "flightsClickStreamAnalyticsFragment");
            this.__typename = __typename;
            this.flightsClickStreamAnalyticsFragment = flightsClickStreamAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsClickStreamAnalyticsFragment getFlightsClickStreamAnalyticsFragment() {
            return this.flightsClickStreamAnalyticsFragment;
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
            if (!(other instanceof EgcsDisplayAnalytic)) {
                return false;
            }
            EgcsDisplayAnalytic egcsDisplayAnalytic = (EgcsDisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, egcsDisplayAnalytic.__typename) && Intrinsics.m123810e(this.flightsClickStreamAnalyticsFragment, egcsDisplayAnalytic.flightsClickStreamAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsClickStreamAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgcsDisplayAnalytic(__typename=" + this.__typename + ", flightsClickStreamAnalyticsFragment=" + this.flightsClickStreamAnalyticsFragment + ")";
        }
    }

    /* compiled from: FlightsAncillaryBagUpdateMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcr/c$d;", "", "", "__typename", "Lmp/c4;", "flightsBagsCriticalErrorMessagingFragment", "Lmp/n4;", "flightsBagsInfoMessagingPresentationFragment", "<init>", "(Ljava/lang/String;Lmp/c4;Lmp/n4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lmp/c4;", "()Lmp/c4;", "Lmp/n4;", "()Lmp/n4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.c$d, reason: from toString */
    public static final /* data */ class ErrorMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsBagsCriticalErrorMessagingFragment flightsBagsCriticalErrorMessagingFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsBagsInfoMessagingPresentationFragment flightsBagsInfoMessagingPresentationFragment;

        public ErrorMessage(@NotNull String __typename, FlightsBagsCriticalErrorMessagingFragment flightsBagsCriticalErrorMessagingFragment, FlightsBagsInfoMessagingPresentationFragment flightsBagsInfoMessagingPresentationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsBagsCriticalErrorMessagingFragment = flightsBagsCriticalErrorMessagingFragment;
            this.flightsBagsInfoMessagingPresentationFragment = flightsBagsInfoMessagingPresentationFragment;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsBagsCriticalErrorMessagingFragment getFlightsBagsCriticalErrorMessagingFragment() {
            return this.flightsBagsCriticalErrorMessagingFragment;
        }

        /* renamed from: b, reason: from getter */
        public final FlightsBagsInfoMessagingPresentationFragment getFlightsBagsInfoMessagingPresentationFragment() {
            return this.flightsBagsInfoMessagingPresentationFragment;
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
            if (!(other instanceof ErrorMessage)) {
                return false;
            }
            ErrorMessage errorMessage = (ErrorMessage) other;
            return Intrinsics.m123810e(this.__typename, errorMessage.__typename) && Intrinsics.m123810e(this.flightsBagsCriticalErrorMessagingFragment, errorMessage.flightsBagsCriticalErrorMessagingFragment) && Intrinsics.m123810e(this.flightsBagsInfoMessagingPresentationFragment, errorMessage.flightsBagsInfoMessagingPresentationFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsBagsCriticalErrorMessagingFragment flightsBagsCriticalErrorMessagingFragment = this.flightsBagsCriticalErrorMessagingFragment;
            int iHashCode2 = (iHashCode + (flightsBagsCriticalErrorMessagingFragment == null ? 0 : flightsBagsCriticalErrorMessagingFragment.hashCode())) * 31;
            FlightsBagsInfoMessagingPresentationFragment flightsBagsInfoMessagingPresentationFragment = this.flightsBagsInfoMessagingPresentationFragment;
            return iHashCode2 + (flightsBagsInfoMessagingPresentationFragment != null ? flightsBagsInfoMessagingPresentationFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ErrorMessage(__typename=" + this.__typename + ", flightsBagsCriticalErrorMessagingFragment=" + this.flightsBagsCriticalErrorMessagingFragment + ", flightsBagsInfoMessagingPresentationFragment=" + this.flightsBagsInfoMessagingPresentationFragment + ")";
        }
    }

    /* compiled from: FlightsAncillaryBagUpdateMutation.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"¨\u0006#"}, m122960d2 = {"Lcr/c$e;", "", "", "error", "ancillaryId", "", "Lcr/c$c;", "egcsDisplayAnalytics", "Lcr/c$d;", "errorMessage", "Lcr/c$f;", "selectionToastMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcr/c$d;Lcr/c$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "d", "Lcr/c$d;", "()Lcr/c$d;", "e", "Lcr/c$f;", "()Lcr/c$f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.c$e, reason: from toString */
    public static final /* data */ class FlightsAncillaryUpdate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String error;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String ancillaryId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<EgcsDisplayAnalytic> egcsDisplayAnalytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ErrorMessage errorMessage;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final SelectionToastMessage selectionToastMessage;

        public FlightsAncillaryUpdate(String str, String str2, List<EgcsDisplayAnalytic> list, ErrorMessage errorMessage, SelectionToastMessage selectionToastMessage) {
            this.error = str;
            this.ancillaryId = str2;
            this.egcsDisplayAnalytics = list;
            this.errorMessage = errorMessage;
            this.selectionToastMessage = selectionToastMessage;
        }

        /* renamed from: a, reason: from getter */
        public final String getAncillaryId() {
            return this.ancillaryId;
        }

        /* renamed from: b */
        public final List<EgcsDisplayAnalytic> m59928b() {
            return this.egcsDisplayAnalytics;
        }

        /* renamed from: c, reason: from getter */
        public final String getError() {
            return this.error;
        }

        /* renamed from: d, reason: from getter */
        public final ErrorMessage getErrorMessage() {
            return this.errorMessage;
        }

        /* renamed from: e, reason: from getter */
        public final SelectionToastMessage getSelectionToastMessage() {
            return this.selectionToastMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsAncillaryUpdate)) {
                return false;
            }
            FlightsAncillaryUpdate flightsAncillaryUpdate = (FlightsAncillaryUpdate) other;
            return Intrinsics.m123810e(this.error, flightsAncillaryUpdate.error) && Intrinsics.m123810e(this.ancillaryId, flightsAncillaryUpdate.ancillaryId) && Intrinsics.m123810e(this.egcsDisplayAnalytics, flightsAncillaryUpdate.egcsDisplayAnalytics) && Intrinsics.m123810e(this.errorMessage, flightsAncillaryUpdate.errorMessage) && Intrinsics.m123810e(this.selectionToastMessage, flightsAncillaryUpdate.selectionToastMessage);
        }

        public int hashCode() {
            String str = this.error;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.ancillaryId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<EgcsDisplayAnalytic> list = this.egcsDisplayAnalytics;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            ErrorMessage errorMessage = this.errorMessage;
            int iHashCode4 = (iHashCode3 + (errorMessage == null ? 0 : errorMessage.hashCode())) * 31;
            SelectionToastMessage selectionToastMessage = this.selectionToastMessage;
            return iHashCode4 + (selectionToastMessage != null ? selectionToastMessage.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsAncillaryUpdate(error=" + this.error + ", ancillaryId=" + this.ancillaryId + ", egcsDisplayAnalytics=" + this.egcsDisplayAnalytics + ", errorMessage=" + this.errorMessage + ", selectionToastMessage=" + this.selectionToastMessage + ")";
        }
    }

    /* compiled from: FlightsAncillaryBagUpdateMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcr/c$f;", "", "", "__typename", "Lge/ua;", "egdsToast", "<init>", "(Ljava/lang/String;Lge/ua;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/ua;", "()Lge/ua;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.c$f, reason: from toString */
    public static final /* data */ class SelectionToastMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsToast egdsToast;

        public SelectionToastMessage(@NotNull String __typename, @NotNull EgdsToast egdsToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsToast, "egdsToast");
            this.__typename = __typename;
            this.egdsToast = egdsToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsToast getEgdsToast() {
            return this.egdsToast;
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
            if (!(other instanceof SelectionToastMessage)) {
                return false;
            }
            SelectionToastMessage selectionToastMessage = (SelectionToastMessage) other;
            return Intrinsics.m123810e(this.__typename, selectionToastMessage.__typename) && Intrinsics.m123810e(this.egdsToast, selectionToastMessage.egdsToast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectionToastMessage(__typename=" + this.__typename + ", egdsToast=" + this.egdsToast + ")";
        }
    }

    public FlightsAncillaryBagUpdateMutation(@NotNull ContextInput context, @NotNull FlightsDetailAncillaryUpdateCriteriaInput detailAncillaryUpdateCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<Boolean> isFISSteppedEnabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(detailAncillaryUpdateCriteria, "detailAncillaryUpdateCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(isFISSteppedEnabled, "isFISSteppedEnabled");
        this.context = context;
        this.detailAncillaryUpdateCriteria = detailAncillaryUpdateCriteria;
        this.shoppingContext = shoppingContext;
        this.isFISSteppedEnabled = isFISSteppedEnabled;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C23000u.f79641a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlightsDetailAncillaryUpdateCriteriaInput getDetailAncillaryUpdateCriteria() {
        return this.detailAncillaryUpdateCriteria;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<ShoppingContextInput> m59918c() {
        return this.shoppingContext;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<Boolean> m59919d() {
        return this.isFISSteppedEnabled;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m59920a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsAncillaryBagUpdateMutation)) {
            return false;
        }
        FlightsAncillaryBagUpdateMutation flightsAncillaryBagUpdateMutation = (FlightsAncillaryBagUpdateMutation) other;
        return Intrinsics.m123810e(this.context, flightsAncillaryBagUpdateMutation.context) && Intrinsics.m123810e(this.detailAncillaryUpdateCriteria, flightsAncillaryBagUpdateMutation.detailAncillaryUpdateCriteria) && Intrinsics.m123810e(this.shoppingContext, flightsAncillaryBagUpdateMutation.shoppingContext) && Intrinsics.m123810e(this.isFISSteppedEnabled, flightsAncillaryBagUpdateMutation.isFISSteppedEnabled);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.detailAncillaryUpdateCriteria.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.isFISSteppedEnabled.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "a7c5dd1192708088a353dd68455f86f08288cc524ac4292f9e950694ef17f946";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "FlightsAncillaryBagUpdate";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C30586c.f114278a.m91301a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C23005z.f79656a.m67376a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "FlightsAncillaryBagUpdateMutation(context=" + this.context + ", detailAncillaryUpdateCriteria=" + this.detailAncillaryUpdateCriteria + ", shoppingContext=" + this.shoppingContext + ", isFISSteppedEnabled=" + this.isFISSteppedEnabled + ")";
    }

    public /* synthetic */ FlightsAncillaryBagUpdateMutation(ContextInput contextInput, FlightsDetailAncillaryUpdateCriteriaInput flightsDetailAncillaryUpdateCriteriaInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, flightsDetailAncillaryUpdateCriteriaInput, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
