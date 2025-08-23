package t50;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsEgClickStreamAnalytics.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, m122960d2 = {"Lt50/t;", "Lma/m0;", "Lt50/t$a;", "event", "", "payload", "<init>", "(Lt50/t$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lt50/t$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lt50/t$a;", "e", "Ljava/lang/String;", "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t50.t, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsEgClickStreamAnalytics implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String payload;

    /* compiled from: TripsEgClickStreamAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lt50/t$a;", "", "", "__typename", "Lt50/w;", "tripsEgClickStreamEvent", "<init>", "(Ljava/lang/String;Lt50/w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/w;", "()Lt50/w;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t50.t$a, reason: from toString */
    public static final /* data */ class Event {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsEgClickStreamEvent tripsEgClickStreamEvent;

        public Event(@NotNull String __typename, @NotNull TripsEgClickStreamEvent tripsEgClickStreamEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsEgClickStreamEvent, "tripsEgClickStreamEvent");
            this.__typename = __typename;
            this.tripsEgClickStreamEvent = tripsEgClickStreamEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsEgClickStreamEvent getTripsEgClickStreamEvent() {
            return this.tripsEgClickStreamEvent;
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
            if (!(other instanceof Event)) {
                return false;
            }
            Event event = (Event) other;
            return Intrinsics.m123810e(this.__typename, event.__typename) && Intrinsics.m123810e(this.tripsEgClickStreamEvent, event.tripsEgClickStreamEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsEgClickStreamEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Event(__typename=" + this.__typename + ", tripsEgClickStreamEvent=" + this.tripsEgClickStreamEvent + ")";
        }
    }

    public TripsEgClickStreamAnalytics(@NotNull Event event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.event = event;
        this.payload = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Event getEvent() {
        return this.event;
    }

    /* renamed from: b, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsEgClickStreamAnalytics)) {
            return false;
        }
        TripsEgClickStreamAnalytics tripsEgClickStreamAnalytics = (TripsEgClickStreamAnalytics) other;
        return Intrinsics.m123810e(this.event, tripsEgClickStreamAnalytics.event) && Intrinsics.m123810e(this.payload, tripsEgClickStreamAnalytics.payload);
    }

    public int hashCode() {
        int iHashCode = this.event.hashCode() * 31;
        String str = this.payload;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripsEgClickStreamAnalytics(event=" + this.event + ", payload=" + this.payload + ")";
    }
}
