package ed0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import fd0.C26991a;
import fd0.C26993c;
import gd0.TripsUIOverviewTabs;
import id0.C34057a;
import java.io.IOException;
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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_TripOverviewTabsQuery.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003)(&B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b&\u0010+R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00078\u0006¢\u0006\f\n\u0004\b(\u0010,\u001a\u0004\b)\u0010-¨\u0006/"}, m122960d2 = {"Led0/a;", "Lma/y0;", "Led0/a$b;", "", "tripId", "Lmd0/u40;", "context", "Lma/w0;", "selectedTabId", "<init>", "(Ljava/lang/String;Lmd0/u40;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lmd0/u40;", "()Lmd0/u40;", "Lma/w0;", "()Lma/w0;", "d", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ed0.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripOverviewTabsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f87611e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> selectedTabId;

    /* compiled from: SharedUIAndroid_TripOverviewTabsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Led0/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ed0.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m72651a() {
            return "query SharedUIAndroid_TripOverviewTabsQuery($tripId: String!, $context: ContextInput!, $selectedTabId: String) { tripOverviewTabs(context: $context, tripId: $tripId, selectedTabId: $selectedTabId) { __typename ...tripsUIOverviewTabs } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment tripsUITab on TripsUITab { analytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } name tabId }  fragment tripsUIOverviewTabs on TripsUIOverviewTabs { selectedTabId tabs { __typename ...tripsUITab } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripOverviewTabsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Led0/a$b;", "Lma/y0$a;", "Led0/a$c;", "tripOverviewTabs", "<init>", "(Led0/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Led0/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Led0/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ed0.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripOverviewTabs tripOverviewTabs;

        public Data(@NotNull TripOverviewTabs tripOverviewTabs) {
            Intrinsics.checkNotNullParameter(tripOverviewTabs, "tripOverviewTabs");
            this.tripOverviewTabs = tripOverviewTabs;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripOverviewTabs getTripOverviewTabs() {
            return this.tripOverviewTabs;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripOverviewTabs, ((Data) other).tripOverviewTabs);
        }

        public int hashCode() {
            return this.tripOverviewTabs.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripOverviewTabs=" + this.tripOverviewTabs + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripOverviewTabsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Led0/a$c;", "", "", "__typename", "Lgd0/a;", "tripsUIOverviewTabs", "<init>", "(Ljava/lang/String;Lgd0/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lgd0/a;", "()Lgd0/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ed0.a$c, reason: from toString */
    public static final /* data */ class TripOverviewTabs {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIOverviewTabs tripsUIOverviewTabs;

        public TripOverviewTabs(@NotNull String __typename, @NotNull TripsUIOverviewTabs tripsUIOverviewTabs) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIOverviewTabs, "tripsUIOverviewTabs");
            this.__typename = __typename;
            this.tripsUIOverviewTabs = tripsUIOverviewTabs;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIOverviewTabs getTripsUIOverviewTabs() {
            return this.tripsUIOverviewTabs;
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
            if (!(other instanceof TripOverviewTabs)) {
                return false;
            }
            TripOverviewTabs tripOverviewTabs = (TripOverviewTabs) other;
            return Intrinsics.m123810e(this.__typename, tripOverviewTabs.__typename) && Intrinsics.m123810e(this.tripsUIOverviewTabs, tripOverviewTabs.tripsUIOverviewTabs);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIOverviewTabs.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripOverviewTabs(__typename=" + this.__typename + ", tripsUIOverviewTabs=" + this.tripsUIOverviewTabs + ")";
        }
    }

    public SharedUIAndroid_TripOverviewTabsQuery(@NotNull String tripId, @NotNull ContextInput context, @NotNull AbstractC46506w0<String> selectedTabId) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selectedTabId, "selectedTabId");
        this.tripId = tripId;
        this.context = context;
        this.selectedTabId = selectedTabId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C26991a.f98923a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m72649b() {
        return this.selectedTabId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m72651a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripOverviewTabsQuery)) {
            return false;
        }
        SharedUIAndroid_TripOverviewTabsQuery sharedUIAndroid_TripOverviewTabsQuery = (SharedUIAndroid_TripOverviewTabsQuery) other;
        return Intrinsics.m123810e(this.tripId, sharedUIAndroid_TripOverviewTabsQuery.tripId) && Intrinsics.m123810e(this.context, sharedUIAndroid_TripOverviewTabsQuery.context) && Intrinsics.m123810e(this.selectedTabId, sharedUIAndroid_TripOverviewTabsQuery.selectedTabId);
    }

    public int hashCode() {
        return (((this.tripId.hashCode() * 31) + this.context.hashCode()) * 31) + this.selectedTabId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "2a38c2a1b9c59e2e99d930ea7e4ae19e0b934a270652b0a9496b70d94aa5fcac";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripOverviewTabsQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C34057a.f129321a.m101414a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C26993c.f98929a.m80114a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripOverviewTabsQuery(tripId=" + this.tripId + ", context=" + this.context + ", selectedTabId=" + this.selectedTabId + ")";
    }
}
