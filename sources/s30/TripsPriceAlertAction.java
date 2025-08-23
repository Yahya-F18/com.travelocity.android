package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.e24;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsPriceAlertAction.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001d!B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u0019\u0010)¨\u0006*"}, m122960d2 = {"Ls30/si;", "Lma/m0;", "", "__typename", "Lmd0/e24;", "alertStatus", "", "Ls30/si$a;", "emitSignals", "Ls30/si$b;", "tripItem", "Ls30/g2;", "tripsActionFields", "<init>", "(Ljava/lang/String;Lmd0/e24;Ljava/util/List;Ls30/si$b;Ls30/g2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lmd0/e24;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/e24;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "b", "()Ljava/util/List;", "g", "Ls30/si$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/si$b;", "h", "Ls30/g2;", "()Ls30/g2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.si, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsPriceAlertAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final e24 alertStatus;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<EmitSignal> emitSignals;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripItem tripItem;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsActionFields tripsActionFields;

    /* compiled from: TripsPriceAlertAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/si$a;", "", "", "__typename", "Ls30/x9;", "tripsEmitSignal", "<init>", "(Ljava/lang/String;Ls30/x9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/x9;", "()Ls30/x9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.si$a, reason: from toString */
    public static final /* data */ class EmitSignal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsEmitSignal tripsEmitSignal;

        public EmitSignal(@NotNull String __typename, @NotNull TripsEmitSignal tripsEmitSignal) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsEmitSignal, "tripsEmitSignal");
            this.__typename = __typename;
            this.tripsEmitSignal = tripsEmitSignal;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsEmitSignal getTripsEmitSignal() {
            return this.tripsEmitSignal;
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
            if (!(other instanceof EmitSignal)) {
                return false;
            }
            EmitSignal emitSignal = (EmitSignal) other;
            return Intrinsics.m123810e(this.__typename, emitSignal.__typename) && Intrinsics.m123810e(this.tripsEmitSignal, emitSignal.tripsEmitSignal);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsEmitSignal.hashCode();
        }

        @NotNull
        public String toString() {
            return "EmitSignal(__typename=" + this.__typename + ", tripsEmitSignal=" + this.tripsEmitSignal + ")";
        }
    }

    /* compiled from: TripsPriceAlertAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Ls30/si$b;", "", "", "tripItemId", "tripViewId", "filter", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.si$b, reason: from toString */
    public static final /* data */ class TripItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String tripItemId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String tripViewId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String filter;

        public TripItem(@NotNull String tripItemId, @NotNull String tripViewId, String str) {
            Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            this.tripItemId = tripItemId;
            this.tripViewId = tripViewId;
            this.filter = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getFilter() {
            return this.filter;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTripItemId() {
            return this.tripItemId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTripViewId() {
            return this.tripViewId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripItem)) {
                return false;
            }
            TripItem tripItem = (TripItem) other;
            return Intrinsics.m123810e(this.tripItemId, tripItem.tripItemId) && Intrinsics.m123810e(this.tripViewId, tripItem.tripViewId) && Intrinsics.m123810e(this.filter, tripItem.filter);
        }

        public int hashCode() {
            int iHashCode = ((this.tripItemId.hashCode() * 31) + this.tripViewId.hashCode()) * 31;
            String str = this.filter;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "TripItem(tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ", filter=" + this.filter + ")";
        }
    }

    public TripsPriceAlertAction(@NotNull String __typename, @NotNull e24 alertStatus, List<EmitSignal> list, @NotNull TripItem tripItem, @NotNull TripsActionFields tripsActionFields) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(alertStatus, "alertStatus");
        Intrinsics.checkNotNullParameter(tripItem, "tripItem");
        Intrinsics.checkNotNullParameter(tripsActionFields, "tripsActionFields");
        this.__typename = __typename;
        this.alertStatus = alertStatus;
        this.emitSignals = list;
        this.tripItem = tripItem;
        this.tripsActionFields = tripsActionFields;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final e24 getAlertStatus() {
        return this.alertStatus;
    }

    /* renamed from: b */
    public final List<EmitSignal> m212402b() {
        return this.emitSignals;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TripItem getTripItem() {
        return this.tripItem;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TripsActionFields getTripsActionFields() {
        return this.tripsActionFields;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsPriceAlertAction)) {
            return false;
        }
        TripsPriceAlertAction tripsPriceAlertAction = (TripsPriceAlertAction) other;
        return Intrinsics.m123810e(this.__typename, tripsPriceAlertAction.__typename) && this.alertStatus == tripsPriceAlertAction.alertStatus && Intrinsics.m123810e(this.emitSignals, tripsPriceAlertAction.emitSignals) && Intrinsics.m123810e(this.tripItem, tripsPriceAlertAction.tripItem) && Intrinsics.m123810e(this.tripsActionFields, tripsPriceAlertAction.tripsActionFields);
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.alertStatus.hashCode()) * 31;
        List<EmitSignal> list = this.emitSignals;
        return ((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.tripItem.hashCode()) * 31) + this.tripsActionFields.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsPriceAlertAction(__typename=" + this.__typename + ", alertStatus=" + this.alertStatus + ", emitSignals=" + this.emitSignals + ", tripItem=" + this.tripItem + ", tripsActionFields=" + this.tripsActionFields + ")";
    }
}
