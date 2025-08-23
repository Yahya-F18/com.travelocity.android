package db0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIScheduleItemPrimer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0016B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Ldb0/a1;", "Lma/m0;", "", "itemId", "", "Ldb0/a1$a;", "schedulingData", "tripId", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: db0.a1, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIScheduleItemPrimer implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String itemId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SchedulingDatum> schedulingData;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* compiled from: TripsUIScheduleItemPrimer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldb0/a1$a;", "", "", "__typename", "Ldb0/c;", "tripsGraphQLPair", "<init>", "(Ljava/lang/String;Ldb0/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldb0/c;", "()Ldb0/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: db0.a1$a, reason: from toString */
    public static final /* data */ class SchedulingDatum {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsGraphQLPair tripsGraphQLPair;

        public SchedulingDatum(@NotNull String __typename, @NotNull TripsGraphQLPair tripsGraphQLPair) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsGraphQLPair, "tripsGraphQLPair");
            this.__typename = __typename;
            this.tripsGraphQLPair = tripsGraphQLPair;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsGraphQLPair getTripsGraphQLPair() {
            return this.tripsGraphQLPair;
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
            if (!(other instanceof SchedulingDatum)) {
                return false;
            }
            SchedulingDatum schedulingDatum = (SchedulingDatum) other;
            return Intrinsics.m123810e(this.__typename, schedulingDatum.__typename) && Intrinsics.m123810e(this.tripsGraphQLPair, schedulingDatum.tripsGraphQLPair);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsGraphQLPair.hashCode();
        }

        @NotNull
        public String toString() {
            return "SchedulingDatum(__typename=" + this.__typename + ", tripsGraphQLPair=" + this.tripsGraphQLPair + ")";
        }
    }

    public TripsUIScheduleItemPrimer(String str, @NotNull List<SchedulingDatum> schedulingData, @NotNull String tripId) {
        Intrinsics.checkNotNullParameter(schedulingData, "schedulingData");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.itemId = str;
        this.schedulingData = schedulingData;
        this.tripId = tripId;
    }

    /* renamed from: a, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    /* renamed from: b */
    public final List<SchedulingDatum> m63011b() {
        return this.schedulingData;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIScheduleItemPrimer)) {
            return false;
        }
        TripsUIScheduleItemPrimer tripsUIScheduleItemPrimer = (TripsUIScheduleItemPrimer) other;
        return Intrinsics.m123810e(this.itemId, tripsUIScheduleItemPrimer.itemId) && Intrinsics.m123810e(this.schedulingData, tripsUIScheduleItemPrimer.schedulingData) && Intrinsics.m123810e(this.tripId, tripsUIScheduleItemPrimer.tripId);
    }

    public int hashCode() {
        String str = this.itemId;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.schedulingData.hashCode()) * 31) + this.tripId.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIScheduleItemPrimer(itemId=" + this.itemId + ", schedulingData=" + this.schedulingData + ", tripId=" + this.tripId + ")";
    }
}
