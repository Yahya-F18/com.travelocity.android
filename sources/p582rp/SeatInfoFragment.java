package p582rp;

import as.EGDSLocalizedTextFragment;
import as.FlightsExperienceActionButtonFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatInfoFragment.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0017\u001b\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lrp/q0;", "Lma/m0;", "Lrp/q0$a;", "seatDetailsTrigger", "Lrp/q0$b;", "seatNameLocalized", "Lrp/q0$c;", "seatTypeLocalized", "<init>", "(Lrp/q0$a;Lrp/q0$b;Lrp/q0$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrp/q0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrp/q0$a;", "e", "Lrp/q0$b;", "b", "()Lrp/q0$b;", PhoneLaunchActivity.TAG, "Lrp/q0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrp/q0$c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rp.q0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class SeatInfoFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final SeatDetailsTrigger seatDetailsTrigger;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final SeatNameLocalized seatNameLocalized;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final SeatTypeLocalized seatTypeLocalized;

    /* compiled from: SeatInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrp/q0$a;", "", "", "__typename", "Las/x0;", "flightsExperienceActionButtonFragment", "<init>", "(Ljava/lang/String;Las/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/x0;", "()Las/x0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rp.q0$a, reason: from toString */
    public static final /* data */ class SeatDetailsTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment;

        public SeatDetailsTrigger(@NotNull String __typename, @NotNull FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsExperienceActionButtonFragment, "flightsExperienceActionButtonFragment");
            this.__typename = __typename;
            this.flightsExperienceActionButtonFragment = flightsExperienceActionButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsExperienceActionButtonFragment getFlightsExperienceActionButtonFragment() {
            return this.flightsExperienceActionButtonFragment;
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
            if (!(other instanceof SeatDetailsTrigger)) {
                return false;
            }
            SeatDetailsTrigger seatDetailsTrigger = (SeatDetailsTrigger) other;
            return Intrinsics.m123810e(this.__typename, seatDetailsTrigger.__typename) && Intrinsics.m123810e(this.flightsExperienceActionButtonFragment, seatDetailsTrigger.flightsExperienceActionButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsExperienceActionButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatDetailsTrigger(__typename=" + this.__typename + ", flightsExperienceActionButtonFragment=" + this.flightsExperienceActionButtonFragment + ")";
        }
    }

    /* compiled from: SeatInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrp/q0$b;", "", "", "__typename", "Las/f;", "eGDSLocalizedTextFragment", "<init>", "(Ljava/lang/String;Las/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/f;", "()Las/f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rp.q0$b, reason: from toString */
    public static final /* data */ class SeatNameLocalized {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSLocalizedTextFragment eGDSLocalizedTextFragment;

        public SeatNameLocalized(@NotNull String __typename, @NotNull EGDSLocalizedTextFragment eGDSLocalizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSLocalizedTextFragment, "eGDSLocalizedTextFragment");
            this.__typename = __typename;
            this.eGDSLocalizedTextFragment = eGDSLocalizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSLocalizedTextFragment getEGDSLocalizedTextFragment() {
            return this.eGDSLocalizedTextFragment;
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
            if (!(other instanceof SeatNameLocalized)) {
                return false;
            }
            SeatNameLocalized seatNameLocalized = (SeatNameLocalized) other;
            return Intrinsics.m123810e(this.__typename, seatNameLocalized.__typename) && Intrinsics.m123810e(this.eGDSLocalizedTextFragment, seatNameLocalized.eGDSLocalizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSLocalizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatNameLocalized(__typename=" + this.__typename + ", eGDSLocalizedTextFragment=" + this.eGDSLocalizedTextFragment + ")";
        }
    }

    /* compiled from: SeatInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrp/q0$c;", "", "", "__typename", "Las/f;", "eGDSLocalizedTextFragment", "<init>", "(Ljava/lang/String;Las/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/f;", "()Las/f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rp.q0$c, reason: from toString */
    public static final /* data */ class SeatTypeLocalized {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSLocalizedTextFragment eGDSLocalizedTextFragment;

        public SeatTypeLocalized(@NotNull String __typename, @NotNull EGDSLocalizedTextFragment eGDSLocalizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSLocalizedTextFragment, "eGDSLocalizedTextFragment");
            this.__typename = __typename;
            this.eGDSLocalizedTextFragment = eGDSLocalizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSLocalizedTextFragment getEGDSLocalizedTextFragment() {
            return this.eGDSLocalizedTextFragment;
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
            if (!(other instanceof SeatTypeLocalized)) {
                return false;
            }
            SeatTypeLocalized seatTypeLocalized = (SeatTypeLocalized) other;
            return Intrinsics.m123810e(this.__typename, seatTypeLocalized.__typename) && Intrinsics.m123810e(this.eGDSLocalizedTextFragment, seatTypeLocalized.eGDSLocalizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSLocalizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatTypeLocalized(__typename=" + this.__typename + ", eGDSLocalizedTextFragment=" + this.eGDSLocalizedTextFragment + ")";
        }
    }

    public SeatInfoFragment(@NotNull SeatDetailsTrigger seatDetailsTrigger, @NotNull SeatNameLocalized seatNameLocalized, @NotNull SeatTypeLocalized seatTypeLocalized) {
        Intrinsics.checkNotNullParameter(seatDetailsTrigger, "seatDetailsTrigger");
        Intrinsics.checkNotNullParameter(seatNameLocalized, "seatNameLocalized");
        Intrinsics.checkNotNullParameter(seatTypeLocalized, "seatTypeLocalized");
        this.seatDetailsTrigger = seatDetailsTrigger;
        this.seatNameLocalized = seatNameLocalized;
        this.seatTypeLocalized = seatTypeLocalized;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final SeatDetailsTrigger getSeatDetailsTrigger() {
        return this.seatDetailsTrigger;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final SeatNameLocalized getSeatNameLocalized() {
        return this.seatNameLocalized;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final SeatTypeLocalized getSeatTypeLocalized() {
        return this.seatTypeLocalized;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeatInfoFragment)) {
            return false;
        }
        SeatInfoFragment seatInfoFragment = (SeatInfoFragment) other;
        return Intrinsics.m123810e(this.seatDetailsTrigger, seatInfoFragment.seatDetailsTrigger) && Intrinsics.m123810e(this.seatNameLocalized, seatInfoFragment.seatNameLocalized) && Intrinsics.m123810e(this.seatTypeLocalized, seatInfoFragment.seatTypeLocalized);
    }

    public int hashCode() {
        return (((this.seatDetailsTrigger.hashCode() * 31) + this.seatNameLocalized.hashCode()) * 31) + this.seatTypeLocalized.hashCode();
    }

    @NotNull
    public String toString() {
        return "SeatInfoFragment(seatDetailsTrigger=" + this.seatDetailsTrigger + ", seatNameLocalized=" + this.seatNameLocalized + ", seatTypeLocalized=" + this.seatTypeLocalized + ")";
    }
}
