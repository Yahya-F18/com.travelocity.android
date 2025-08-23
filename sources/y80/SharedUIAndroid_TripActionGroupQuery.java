package y80;

import a90.TripsUIActionGroup;
import c90.C7645a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.GraphQLPairInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import z80.C86923a;
import z80.C86925c;

/* compiled from: SharedUIAndroid_TripActionGroupQuery.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*,'B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010\rR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.¨\u00060"}, m122960d2 = {"Ly80/a;", "Lma/y0;", "Ly80/a$b;", "Lmd0/u40;", "context", "", "groupCategory", "", "Lmd0/df1;", "groupIdentifiers", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/util/List;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "d", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y80.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripActionGroupQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f349938e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String groupCategory;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<GraphQLPairInput> groupIdentifiers;

    /* compiled from: SharedUIAndroid_TripActionGroupQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ly80/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y80.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m267254a() {
            return "query SharedUIAndroid_TripActionGroup($context: ContextInput!, $groupCategory: String!, $groupIdentifiers: [GraphQLPairInput!]!) { tripActionGroup(context: $context, groupCategory: $groupCategory, groupIdentifiers: $groupIdentifiers) { __typename ...tripsUIActionGroup } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment EGDSBasicPillFragment on EGDSBasicPill { __typename accessibility disabled icon { __typename ...iconFragment } id name primary selectAnalytics { __typename ...clientSideAnalytics } deselectAnalytics { __typename ...clientSideAnalytics } selected selectedText value }  fragment tripsUITag on TripsUITag { key displayName }  fragment tripsUITagFilterAction on TripsUITagFilterAction { tag { __typename ...tripsUITag } }  fragment tripsUIActionGroupPillAction on TripsUIActionGroupPillAction { __typename ...tripsUITagFilterAction }  fragment tripsUIActionGroupPill on TripsUIActionGroupPill { pill { __typename ...EGDSBasicPillFragment } action { __typename ...tripsUIActionGroupPillAction } }  fragment tripsUIPillActionGroup on TripsUIPillActionGroup { pills { __typename ...tripsUIActionGroupPill } }  fragment tripsUINotePrimer on TripsUINotePrimer { date noteId tripId }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUISheetToolbar on TripsUISheetToolbar { title closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUINoteSheet on TripsUINoteSheet { primer { __typename ...tripsUINotePrimer } toolbar { __typename ...tripsUISheetToolbar } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUITripScheduleTripItemPrimer on TripsUITripScheduleTripItemPrimer { tripId itemId scheduleDate: date }  fragment tripsUITripScheduleItineraryItemPrimer on TripsUITripScheduleItineraryItemPrimer { itineraryId itineraryItemId scheduleDate: date }  fragment tripsUITripScheduleItemPrimer on TripsUITripScheduleItemPrimer { __typename ...tripsUITripScheduleTripItemPrimer ...tripsUITripScheduleItineraryItemPrimer }  fragment tripsUIScheduleItemSheet on TripsUIScheduleItemSheet { toolbar { __typename ...tripsUISheetToolbar } primer { __typename ...tripsUITripScheduleItemPrimer } }  fragment tripsUIActionGroupCardAction on TripsUIActionGroupCardAction { __typename ...tripsUINoteSheet ...tripsUIScheduleItemSheet }  fragment icon on Icon { id description size token theme title spotLight }  fragment tripsUIActionGroupCard on TripsUIActionGroupCard { action { __typename ...tripsUIActionGroupCardAction } icon { __typename ...icon } identifier primary }  fragment tripsUICardActionGroup on TripsUICardActionGroup { cards { __typename ...tripsUIActionGroupCard } }  fragment tripsUIActionGroup on TripsUIActionGroup { __typename ...tripsUIPillActionGroup ...tripsUICardActionGroup }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripActionGroupQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ly80/a$b;", "Lma/y0$a;", "Ly80/a$c;", "tripActionGroup", "<init>", "(Ly80/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ly80/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ly80/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y80.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripActionGroup tripActionGroup;

        public Data(@NotNull TripActionGroup tripActionGroup) {
            Intrinsics.checkNotNullParameter(tripActionGroup, "tripActionGroup");
            this.tripActionGroup = tripActionGroup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripActionGroup getTripActionGroup() {
            return this.tripActionGroup;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripActionGroup, ((Data) other).tripActionGroup);
        }

        public int hashCode() {
            return this.tripActionGroup.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripActionGroup=" + this.tripActionGroup + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripActionGroupQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ly80/a$c;", "", "", "__typename", "La90/a;", "tripsUIActionGroup", "<init>", "(Ljava/lang/String;La90/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "La90/a;", "()La90/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y80.a$c, reason: from toString */
    public static final /* data */ class TripActionGroup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIActionGroup tripsUIActionGroup;

        public TripActionGroup(@NotNull String __typename, @NotNull TripsUIActionGroup tripsUIActionGroup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIActionGroup, "tripsUIActionGroup");
            this.__typename = __typename;
            this.tripsUIActionGroup = tripsUIActionGroup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIActionGroup getTripsUIActionGroup() {
            return this.tripsUIActionGroup;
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
            if (!(other instanceof TripActionGroup)) {
                return false;
            }
            TripActionGroup tripActionGroup = (TripActionGroup) other;
            return Intrinsics.m123810e(this.__typename, tripActionGroup.__typename) && Intrinsics.m123810e(this.tripsUIActionGroup, tripActionGroup.tripsUIActionGroup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIActionGroup.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripActionGroup(__typename=" + this.__typename + ", tripsUIActionGroup=" + this.tripsUIActionGroup + ")";
        }
    }

    public SharedUIAndroid_TripActionGroupQuery(@NotNull ContextInput context, @NotNull String groupCategory, @NotNull List<GraphQLPairInput> groupIdentifiers) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupCategory, "groupCategory");
        Intrinsics.checkNotNullParameter(groupIdentifiers, "groupIdentifiers");
        this.context = context;
        this.groupCategory = groupCategory;
        this.groupIdentifiers = groupIdentifiers;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C86923a.f358921a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getGroupCategory() {
        return this.groupCategory;
    }

    @NotNull
    /* renamed from: c */
    public final List<GraphQLPairInput> m267253c() {
        return this.groupIdentifiers;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m267254a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripActionGroupQuery)) {
            return false;
        }
        SharedUIAndroid_TripActionGroupQuery sharedUIAndroid_TripActionGroupQuery = (SharedUIAndroid_TripActionGroupQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_TripActionGroupQuery.context) && Intrinsics.m123810e(this.groupCategory, sharedUIAndroid_TripActionGroupQuery.groupCategory) && Intrinsics.m123810e(this.groupIdentifiers, sharedUIAndroid_TripActionGroupQuery.groupIdentifiers);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.groupCategory.hashCode()) * 31) + this.groupIdentifiers.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "6fa50183c5ceb7922d877f95ccaad3f271988ccae348f9d0800872510caa6a35";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripActionGroup";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C7645a.f39298a.m31751a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C86925c.f358927a.m272771a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripActionGroupQuery(context=" + this.context + ", groupCategory=" + this.groupCategory + ", groupIdentifiers=" + this.groupIdentifiers + ")";
    }
}
