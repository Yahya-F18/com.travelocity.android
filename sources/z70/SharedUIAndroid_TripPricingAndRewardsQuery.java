package z70;

import a80.C0328a;
import a80.C0330c;
import b80.TripsPricingAndRewardsSuccessResponse;
import b80.TripsUIPriceAndRewardsFailureResponse;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import d80.C21357a;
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
import md0.TripViewIdInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_TripPricingAndRewardsQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*-'B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00061"}, m122960d2 = {"Lz70/a;", "Lma/y0;", "Lz70/a$b;", "Lmd0/u40;", "context", "Lmd0/cs3;", "primaryId", "Lma/w0;", "secondaryId", "<init>", "(Lmd0/u40;Lmd0/cs3;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/cs3;", "()Lmd0/cs3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z70.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripPricingAndRewardsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f358819e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripViewIdInput primaryId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripViewIdInput> secondaryId;

    /* compiled from: SharedUIAndroid_TripPricingAndRewardsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lz70/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z70.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m272719a() {
            return "query SharedUIAndroid_TripPricingAndRewardsQuery($context: ContextInput!, $primaryId: TripViewIdInput!, $secondaryId: TripViewIdInput) { tripsPricingAndRewards(context: $context, primaryId: $primaryId, secondaryId: $secondaryId) { __typename ...tripsPricingAndRewardsSuccessResponse ...tripsUIPriceAndRewardsFailureResponse } }  fragment TripsUIDivider on TripsUIDivider { style placement }  fragment egdsHeadingFragment on EGDSHeading { text headingType }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIOneKeyMessage on TripsUIOneKeyMessage { oneKeyContent { __typename ...egdsStylizedTextFragment } analytics { __typename ...tripsUIClickstreamAnalytics } }  fragment pricingSummariesFragment on TripsUIPricingSummary { primary { __typename ...egdsStylizedTextFragment } secondary { __typename ...egdsStylizedTextFragment } accessibility }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment tripsUiLinkAction on TripsUILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIPriceAction on TripsUIPriceAction { __typename ...tripsUiLinkAction }  fragment icon on Icon { id description size token theme title spotLight }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIPricingSummaryButton on TripsUIPricingSummaryButton { action { __typename ...tripsUIPriceAction } button { __typename ...tripsUIButton } }  fragment tripsPricingAndRewardsSuccessResponse on TripsUIPriceAndRewardsSuccessResponse { divider { __typename ...TripsUIDivider } heading { __typename ...egdsHeadingFragment } oneKeyMessageContent { __typename ...tripsUIOneKeyMessage } paymentDetailMessages { __typename ...egdsStylizedTextFragment } pricingSummaries { __typename ...pricingSummariesFragment } pricingSummaryButtons { __typename ...tripsUIPricingSummaryButton } impressionAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment tripsUIRefreshAction on TripsUIRefreshAction { accessibility analytics { __typename ...clientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } primary }  fragment tripsUIPriceAndRewardsFailureResponse on TripsUIPriceAndRewardsFailureResponse { divider { __typename ...TripsUIDivider } text refreshButton { __typename ...tripsUIRefreshAction } impressionAnalytics { __typename ...tripsUIClickstreamAnalytics } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripPricingAndRewardsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lz70/a$b;", "Lma/y0$a;", "Lz70/a$c;", "tripsPricingAndRewards", "<init>", "(Lz70/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lz70/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lz70/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z70.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsPricingAndRewards tripsPricingAndRewards;

        public Data(@NotNull TripsPricingAndRewards tripsPricingAndRewards) {
            Intrinsics.checkNotNullParameter(tripsPricingAndRewards, "tripsPricingAndRewards");
            this.tripsPricingAndRewards = tripsPricingAndRewards;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsPricingAndRewards getTripsPricingAndRewards() {
            return this.tripsPricingAndRewards;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripsPricingAndRewards, ((Data) other).tripsPricingAndRewards);
        }

        public int hashCode() {
            return this.tripsPricingAndRewards.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripsPricingAndRewards=" + this.tripsPricingAndRewards + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripPricingAndRewardsQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lz70/a$c;", "", "", "__typename", "Lb80/e;", "tripsPricingAndRewardsSuccessResponse", "Lb80/t;", "tripsUIPriceAndRewardsFailureResponse", "<init>", "(Ljava/lang/String;Lb80/e;Lb80/t;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lb80/e;", "()Lb80/e;", "Lb80/t;", "()Lb80/t;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z70.a$c, reason: from toString */
    public static final /* data */ class TripsPricingAndRewards {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsPricingAndRewardsSuccessResponse tripsPricingAndRewardsSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsUIPriceAndRewardsFailureResponse tripsUIPriceAndRewardsFailureResponse;

        public TripsPricingAndRewards(@NotNull String __typename, TripsPricingAndRewardsSuccessResponse tripsPricingAndRewardsSuccessResponse, TripsUIPriceAndRewardsFailureResponse tripsUIPriceAndRewardsFailureResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsPricingAndRewardsSuccessResponse = tripsPricingAndRewardsSuccessResponse;
            this.tripsUIPriceAndRewardsFailureResponse = tripsUIPriceAndRewardsFailureResponse;
        }

        /* renamed from: a, reason: from getter */
        public final TripsPricingAndRewardsSuccessResponse getTripsPricingAndRewardsSuccessResponse() {
            return this.tripsPricingAndRewardsSuccessResponse;
        }

        /* renamed from: b, reason: from getter */
        public final TripsUIPriceAndRewardsFailureResponse getTripsUIPriceAndRewardsFailureResponse() {
            return this.tripsUIPriceAndRewardsFailureResponse;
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
            if (!(other instanceof TripsPricingAndRewards)) {
                return false;
            }
            TripsPricingAndRewards tripsPricingAndRewards = (TripsPricingAndRewards) other;
            return Intrinsics.m123810e(this.__typename, tripsPricingAndRewards.__typename) && Intrinsics.m123810e(this.tripsPricingAndRewardsSuccessResponse, tripsPricingAndRewards.tripsPricingAndRewardsSuccessResponse) && Intrinsics.m123810e(this.tripsUIPriceAndRewardsFailureResponse, tripsPricingAndRewards.tripsUIPriceAndRewardsFailureResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsPricingAndRewardsSuccessResponse tripsPricingAndRewardsSuccessResponse = this.tripsPricingAndRewardsSuccessResponse;
            int iHashCode2 = (iHashCode + (tripsPricingAndRewardsSuccessResponse == null ? 0 : tripsPricingAndRewardsSuccessResponse.hashCode())) * 31;
            TripsUIPriceAndRewardsFailureResponse tripsUIPriceAndRewardsFailureResponse = this.tripsUIPriceAndRewardsFailureResponse;
            return iHashCode2 + (tripsUIPriceAndRewardsFailureResponse != null ? tripsUIPriceAndRewardsFailureResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripsPricingAndRewards(__typename=" + this.__typename + ", tripsPricingAndRewardsSuccessResponse=" + this.tripsPricingAndRewardsSuccessResponse + ", tripsUIPriceAndRewardsFailureResponse=" + this.tripsUIPriceAndRewardsFailureResponse + ")";
        }
    }

    public SharedUIAndroid_TripPricingAndRewardsQuery(@NotNull ContextInput context, @NotNull TripViewIdInput primaryId, @NotNull AbstractC46506w0<TripViewIdInput> secondaryId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(primaryId, "primaryId");
        Intrinsics.checkNotNullParameter(secondaryId, "secondaryId");
        this.context = context;
        this.primaryId = primaryId;
        this.secondaryId = secondaryId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C0328a.f1544a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TripViewIdInput getPrimaryId() {
        return this.primaryId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<TripViewIdInput> m272718c() {
        return this.secondaryId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m272719a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripPricingAndRewardsQuery)) {
            return false;
        }
        SharedUIAndroid_TripPricingAndRewardsQuery sharedUIAndroid_TripPricingAndRewardsQuery = (SharedUIAndroid_TripPricingAndRewardsQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_TripPricingAndRewardsQuery.context) && Intrinsics.m123810e(this.primaryId, sharedUIAndroid_TripPricingAndRewardsQuery.primaryId) && Intrinsics.m123810e(this.secondaryId, sharedUIAndroid_TripPricingAndRewardsQuery.secondaryId);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.primaryId.hashCode()) * 31) + this.secondaryId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "6fe72639ba190ff07c8b8f35e4e98c061d5a268ae3fa27bf0fff60de7e145e8e";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripPricingAndRewardsQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C21357a.f73642a.m62734a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C0330c.f1550a.m930a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripPricingAndRewardsQuery(context=" + this.context + ", primaryId=" + this.primaryId + ", secondaryId=" + this.secondaryId + ")";
    }
}
