package hc0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import ic0.C34029a;
import ic0.C34032d;
import java.io.IOException;
import java.util.List;
import jc0.TripsUIDestinationGuidePrimer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lc0.C43609a;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import md0.z04;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_DestinationGuideQuery.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004-31*B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b-\u0010\u0010R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b3\u00102\u001a\u0004\b3\u0010\u0010R%\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b0\n8\u0006¢\u0006\f\n\u0004\b/\u00104\u001a\u0004\b1\u00105¨\u00067"}, m122960d2 = {"Lhc0/a;", "Lma/y0;", "Lhc0/a$b;", "Lmd0/u40;", "context", "Lmd0/z04;", "tripsScreen", "", "destinationContext", "tripId", "Lma/w0;", "", C20314k.a.f69535g, "<init>", "(Lmd0/u40;Lmd0/z04;Ljava/lang/String;Ljava/lang/String;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/z04;", "e", "()Lmd0/z04;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "Lma/w0;", "()Lma/w0;", PhoneLaunchActivity.TAG, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hc0.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_DestinationGuideQuery implements InterfaceC46510y0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f119584g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final z04 tripsScreen;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String destinationContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> tags;

    /* compiled from: SharedUIAndroid_DestinationGuideQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lhc0/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hc0.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m94436a() {
            return "query SharedUIAndroid_DestinationGuideQuery($context: ContextInput!, $tripsScreen: TripsScreen!, $destinationContext: String!, $tripId: String!, $tags: [String!]) { tripsPrimer(context: $context, tripsScreen: $tripsScreen) { destinationGuide(tripId: $tripId, destinationContext: $destinationContext, tags: $tags) { __typename ...tripsUIDestinationGuidePrimer } } }  fragment tripsUIDestinationGuidePrimerBestTimeToGoComponent on TripsUIDestinationGuidePrimerBestTimeToGoComponent { regionId }  fragment tripsUIDestinationGuidePrimerHeadingComponent on TripsUIDestinationGuidePrimerHeadingComponent { regionId }  fragment tripsUIDestinationGuidePrimerNeighborhoodComponent on TripsUIDestinationGuidePrimerNeighborhoodComponent { regionId strategy type }  fragment tripsUIDestinationGuidePrimerThingsToDoComponent on TripsUIDestinationGuidePrimerThingsToDoComponent { regionId }  fragment tripsUIDestinationGuidePrimerRecommendationsComponent on TripsUIDestinationGuidePrimerRecommendationsComponent { regionId policy pageType }  fragment tripsUIDestinationGuidePrimerComponent on TripsUIDestinationGuidePrimerComponent { __typename ...tripsUIDestinationGuidePrimerBestTimeToGoComponent ...tripsUIDestinationGuidePrimerHeadingComponent ...tripsUIDestinationGuidePrimerNeighborhoodComponent ...tripsUIDestinationGuidePrimerThingsToDoComponent ...tripsUIDestinationGuidePrimerRecommendationsComponent }  fragment tripsUIDestinationGuidePrimer on TripsUIDestinationGuidePrimer { components { __typename ...tripsUIDestinationGuidePrimerComponent } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_DestinationGuideQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lhc0/a$b;", "Lma/y0$a;", "Lhc0/a$d;", "tripsPrimer", "<init>", "(Lhc0/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lhc0/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lhc0/a$d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hc0.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsPrimer tripsPrimer;

        public Data(@NotNull TripsPrimer tripsPrimer) {
            Intrinsics.checkNotNullParameter(tripsPrimer, "tripsPrimer");
            this.tripsPrimer = tripsPrimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsPrimer getTripsPrimer() {
            return this.tripsPrimer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripsPrimer, ((Data) other).tripsPrimer);
        }

        public int hashCode() {
            return this.tripsPrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripsPrimer=" + this.tripsPrimer + ")";
        }
    }

    /* compiled from: SharedUIAndroid_DestinationGuideQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhc0/a$c;", "", "", "__typename", "Ljc0/q;", "tripsUIDestinationGuidePrimer", "<init>", "(Ljava/lang/String;Ljc0/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljc0/q;", "()Ljc0/q;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hc0.a$c, reason: from toString */
    public static final /* data */ class DestinationGuide {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIDestinationGuidePrimer tripsUIDestinationGuidePrimer;

        public DestinationGuide(@NotNull String __typename, @NotNull TripsUIDestinationGuidePrimer tripsUIDestinationGuidePrimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIDestinationGuidePrimer, "tripsUIDestinationGuidePrimer");
            this.__typename = __typename;
            this.tripsUIDestinationGuidePrimer = tripsUIDestinationGuidePrimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIDestinationGuidePrimer getTripsUIDestinationGuidePrimer() {
            return this.tripsUIDestinationGuidePrimer;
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
            if (!(other instanceof DestinationGuide)) {
                return false;
            }
            DestinationGuide destinationGuide = (DestinationGuide) other;
            return Intrinsics.m123810e(this.__typename, destinationGuide.__typename) && Intrinsics.m123810e(this.tripsUIDestinationGuidePrimer, destinationGuide.tripsUIDestinationGuidePrimer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIDestinationGuidePrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "DestinationGuide(__typename=" + this.__typename + ", tripsUIDestinationGuidePrimer=" + this.tripsUIDestinationGuidePrimer + ")";
        }
    }

    /* compiled from: SharedUIAndroid_DestinationGuideQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lhc0/a$d;", "", "Lhc0/a$c;", "destinationGuide", "<init>", "(Lhc0/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lhc0/a$c;", "()Lhc0/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hc0.a$d, reason: from toString */
    public static final /* data */ class TripsPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final DestinationGuide destinationGuide;

        public TripsPrimer(DestinationGuide destinationGuide) {
            this.destinationGuide = destinationGuide;
        }

        /* renamed from: a, reason: from getter */
        public final DestinationGuide getDestinationGuide() {
            return this.destinationGuide;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsPrimer) && Intrinsics.m123810e(this.destinationGuide, ((TripsPrimer) other).destinationGuide);
        }

        public int hashCode() {
            DestinationGuide destinationGuide = this.destinationGuide;
            if (destinationGuide == null) {
                return 0;
            }
            return destinationGuide.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsPrimer(destinationGuide=" + this.destinationGuide + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SharedUIAndroid_DestinationGuideQuery(@NotNull ContextInput context, @NotNull z04 tripsScreen, @NotNull String destinationContext, @NotNull String tripId, @NotNull AbstractC46506w0<? extends List<String>> tags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripsScreen, "tripsScreen");
        Intrinsics.checkNotNullParameter(destinationContext, "destinationContext");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.context = context;
        this.tripsScreen = tripsScreen;
        this.destinationContext = destinationContext;
        this.tripId = tripId;
        this.tags = tags;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C34029a.f129244a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDestinationContext() {
        return this.destinationContext;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<String>> m94433c() {
        return this.tags;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m94436a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final z04 getTripsScreen() {
        return this.tripsScreen;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_DestinationGuideQuery)) {
            return false;
        }
        SharedUIAndroid_DestinationGuideQuery sharedUIAndroid_DestinationGuideQuery = (SharedUIAndroid_DestinationGuideQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_DestinationGuideQuery.context) && this.tripsScreen == sharedUIAndroid_DestinationGuideQuery.tripsScreen && Intrinsics.m123810e(this.destinationContext, sharedUIAndroid_DestinationGuideQuery.destinationContext) && Intrinsics.m123810e(this.tripId, sharedUIAndroid_DestinationGuideQuery.tripId) && Intrinsics.m123810e(this.tags, sharedUIAndroid_DestinationGuideQuery.tags);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.tripsScreen.hashCode()) * 31) + this.destinationContext.hashCode()) * 31) + this.tripId.hashCode()) * 31) + this.tags.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "045ff0feab3fa7cfa6048b76a9bbe5ac5ecc045ce23202fc202fc779ccf07d84";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_DestinationGuideQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C43609a.f174629a.m137013a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C34032d.f129253a.m101371a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_DestinationGuideQuery(context=" + this.context + ", tripsScreen=" + this.tripsScreen + ", destinationContext=" + this.destinationContext + ", tripId=" + this.tripId + ", tags=" + this.tags + ")";
    }

    public /* synthetic */ SharedUIAndroid_DestinationGuideQuery(ContextInput contextInput, z04 z04Var, String str, String str2, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, z04Var, str, str2, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
