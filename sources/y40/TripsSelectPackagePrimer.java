package y40;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIToast;

/* compiled from: TripsSelectPackagePrimer.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ly40/k;", "Lma/m0;", "", "sessionId", "packageOfferId", "Ly40/k$a;", "errorToast", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ly40/k$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "Ly40/k$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ly40/k$a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y40.k, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsSelectPackagePrimer implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String packageOfferId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final ErrorToast errorToast;

    /* compiled from: TripsSelectPackagePrimer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ly40/k$a;", "", "", "__typename", "Lt50/r4;", "tripsUIToast", "<init>", "(Ljava/lang/String;Lt50/r4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/r4;", "()Lt50/r4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y40.k$a, reason: from toString */
    public static final /* data */ class ErrorToast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIToast tripsUIToast;

        public ErrorToast(@NotNull String __typename, @NotNull TripsUIToast tripsUIToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIToast, "tripsUIToast");
            this.__typename = __typename;
            this.tripsUIToast = tripsUIToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIToast getTripsUIToast() {
            return this.tripsUIToast;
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
            if (!(other instanceof ErrorToast)) {
                return false;
            }
            ErrorToast errorToast = (ErrorToast) other;
            return Intrinsics.m123810e(this.__typename, errorToast.__typename) && Intrinsics.m123810e(this.tripsUIToast, errorToast.tripsUIToast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorToast(__typename=" + this.__typename + ", tripsUIToast=" + this.tripsUIToast + ")";
        }
    }

    public TripsSelectPackagePrimer(@NotNull String sessionId, @NotNull String packageOfferId, @NotNull ErrorToast errorToast) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(packageOfferId, "packageOfferId");
        Intrinsics.checkNotNullParameter(errorToast, "errorToast");
        this.sessionId = sessionId;
        this.packageOfferId = packageOfferId;
        this.errorToast = errorToast;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ErrorToast getErrorToast() {
        return this.errorToast;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPackageOfferId() {
        return this.packageOfferId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsSelectPackagePrimer)) {
            return false;
        }
        TripsSelectPackagePrimer tripsSelectPackagePrimer = (TripsSelectPackagePrimer) other;
        return Intrinsics.m123810e(this.sessionId, tripsSelectPackagePrimer.sessionId) && Intrinsics.m123810e(this.packageOfferId, tripsSelectPackagePrimer.packageOfferId) && Intrinsics.m123810e(this.errorToast, tripsSelectPackagePrimer.errorToast);
    }

    public int hashCode() {
        return (((this.sessionId.hashCode() * 31) + this.packageOfferId.hashCode()) * 31) + this.errorToast.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsSelectPackagePrimer(sessionId=" + this.sessionId + ", packageOfferId=" + this.packageOfferId + ", errorToast=" + this.errorToast + ")";
    }
}
