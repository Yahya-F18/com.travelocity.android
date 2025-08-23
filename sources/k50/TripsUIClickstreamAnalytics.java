package k50;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIClickstreamAnalytics.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u001cB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000b¨\u0006!"}, m122960d2 = {"Lk50/c;", "Lma/m0;", "Lk50/c$b;", "deprecatedEvent", "Lk50/c$a;", "clickstreamEvent", "", "payload", "<init>", "(Lk50/c$b;Lk50/c$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lk50/c$b;", "b", "()Lk50/c$b;", "getDeprecatedEvent$annotations", "()V", "e", "Lk50/c$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lk50/c$a;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k50.c, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIClickstreamAnalytics implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final DeprecatedEvent deprecatedEvent;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClickstreamEvent clickstreamEvent;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String payload;

    /* compiled from: TripsUIClickstreamAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lk50/c$a;", "", "", "__typename", "Lk50/g;", "tripsUIEGClickstreamEvent", "<init>", "(Ljava/lang/String;Lk50/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk50/g;", "()Lk50/g;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k50.c$a, reason: from toString */
    public static final /* data */ class ClickstreamEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent;

        public ClickstreamEvent(@NotNull String __typename, @NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "tripsUIEGClickstreamEvent");
            this.__typename = __typename;
            this.tripsUIEGClickstreamEvent = tripsUIEGClickstreamEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIEGClickstreamEvent getTripsUIEGClickstreamEvent() {
            return this.tripsUIEGClickstreamEvent;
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
            if (!(other instanceof ClickstreamEvent)) {
                return false;
            }
            ClickstreamEvent clickstreamEvent = (ClickstreamEvent) other;
            return Intrinsics.m123810e(this.__typename, clickstreamEvent.__typename) && Intrinsics.m123810e(this.tripsUIEGClickstreamEvent, clickstreamEvent.tripsUIEGClickstreamEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIEGClickstreamEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickstreamEvent(__typename=" + this.__typename + ", tripsUIEGClickstreamEvent=" + this.tripsUIEGClickstreamEvent + ")";
        }
    }

    /* compiled from: TripsUIClickstreamAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lk50/c$b;", "", "", "__typename", "Lk50/a;", "egClickStreamEvent", "<init>", "(Ljava/lang/String;Lk50/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk50/a;", "()Lk50/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k50.c$b, reason: from toString */
    public static final /* data */ class DeprecatedEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgClickStreamEvent egClickStreamEvent;

        public DeprecatedEvent(@NotNull String __typename, @NotNull EgClickStreamEvent egClickStreamEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egClickStreamEvent, "egClickStreamEvent");
            this.__typename = __typename;
            this.egClickStreamEvent = egClickStreamEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgClickStreamEvent getEgClickStreamEvent() {
            return this.egClickStreamEvent;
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
            if (!(other instanceof DeprecatedEvent)) {
                return false;
            }
            DeprecatedEvent deprecatedEvent = (DeprecatedEvent) other;
            return Intrinsics.m123810e(this.__typename, deprecatedEvent.__typename) && Intrinsics.m123810e(this.egClickStreamEvent, deprecatedEvent.egClickStreamEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egClickStreamEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "DeprecatedEvent(__typename=" + this.__typename + ", egClickStreamEvent=" + this.egClickStreamEvent + ")";
        }
    }

    public TripsUIClickstreamAnalytics(@NotNull DeprecatedEvent deprecatedEvent, @NotNull ClickstreamEvent clickstreamEvent, String str) {
        Intrinsics.checkNotNullParameter(deprecatedEvent, "deprecatedEvent");
        Intrinsics.checkNotNullParameter(clickstreamEvent, "clickstreamEvent");
        this.deprecatedEvent = deprecatedEvent;
        this.clickstreamEvent = clickstreamEvent;
        this.payload = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ClickstreamEvent getClickstreamEvent() {
        return this.clickstreamEvent;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DeprecatedEvent getDeprecatedEvent() {
        return this.deprecatedEvent;
    }

    /* renamed from: c, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIClickstreamAnalytics)) {
            return false;
        }
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = (TripsUIClickstreamAnalytics) other;
        return Intrinsics.m123810e(this.deprecatedEvent, tripsUIClickstreamAnalytics.deprecatedEvent) && Intrinsics.m123810e(this.clickstreamEvent, tripsUIClickstreamAnalytics.clickstreamEvent) && Intrinsics.m123810e(this.payload, tripsUIClickstreamAnalytics.payload);
    }

    public int hashCode() {
        int iHashCode = ((this.deprecatedEvent.hashCode() * 31) + this.clickstreamEvent.hashCode()) * 31;
        String str = this.payload;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripsUIClickstreamAnalytics(deprecatedEvent=" + this.deprecatedEvent + ", clickstreamEvent=" + this.clickstreamEvent + ", payload=" + this.payload + ")";
    }
}
