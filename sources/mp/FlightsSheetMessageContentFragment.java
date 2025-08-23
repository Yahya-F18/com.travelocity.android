package mp;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSheetMessageContentFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0019B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Lmp/d6;", "Lma/m0;", "", "Lmp/d6$a;", "content", "Lmp/d6$b;", "flightPills", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.d6, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsSheetMessageContentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Content> content;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightPill> flightPills;

    /* compiled from: FlightsSheetMessageContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmp/d6$a;", "", "", "__typename", "Lmp/q5;", "flightsMessageContentSuccessFragment", "Lmp/m5;", "flightsMessageContentFailureFragment", "<init>", "(Ljava/lang/String;Lmp/q5;Lmp/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lmp/q5;", "()Lmp/q5;", "Lmp/m5;", "()Lmp/m5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.d6$a, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsMessageContentSuccessFragment flightsMessageContentSuccessFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsMessageContentFailureFragment flightsMessageContentFailureFragment;

        public Content(@NotNull String __typename, FlightsMessageContentSuccessFragment flightsMessageContentSuccessFragment, FlightsMessageContentFailureFragment flightsMessageContentFailureFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsMessageContentSuccessFragment = flightsMessageContentSuccessFragment;
            this.flightsMessageContentFailureFragment = flightsMessageContentFailureFragment;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsMessageContentFailureFragment getFlightsMessageContentFailureFragment() {
            return this.flightsMessageContentFailureFragment;
        }

        /* renamed from: b, reason: from getter */
        public final FlightsMessageContentSuccessFragment getFlightsMessageContentSuccessFragment() {
            return this.flightsMessageContentSuccessFragment;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.flightsMessageContentSuccessFragment, content.flightsMessageContentSuccessFragment) && Intrinsics.m123810e(this.flightsMessageContentFailureFragment, content.flightsMessageContentFailureFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsMessageContentSuccessFragment flightsMessageContentSuccessFragment = this.flightsMessageContentSuccessFragment;
            int iHashCode2 = (iHashCode + (flightsMessageContentSuccessFragment == null ? 0 : flightsMessageContentSuccessFragment.hashCode())) * 31;
            FlightsMessageContentFailureFragment flightsMessageContentFailureFragment = this.flightsMessageContentFailureFragment;
            return iHashCode2 + (flightsMessageContentFailureFragment != null ? flightsMessageContentFailureFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", flightsMessageContentSuccessFragment=" + this.flightsMessageContentSuccessFragment + ", flightsMessageContentFailureFragment=" + this.flightsMessageContentFailureFragment + ")";
        }
    }

    /* compiled from: FlightsSheetMessageContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/d6$b;", "", "", "__typename", "Lmp/y5;", "flightsPillFragment", "<init>", "(Ljava/lang/String;Lmp/y5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/y5;", "()Lmp/y5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.d6$b, reason: from toString */
    public static final /* data */ class FlightPill {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsPillFragment flightsPillFragment;

        public FlightPill(@NotNull String __typename, @NotNull FlightsPillFragment flightsPillFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsPillFragment, "flightsPillFragment");
            this.__typename = __typename;
            this.flightsPillFragment = flightsPillFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsPillFragment getFlightsPillFragment() {
            return this.flightsPillFragment;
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
            if (!(other instanceof FlightPill)) {
                return false;
            }
            FlightPill flightPill = (FlightPill) other;
            return Intrinsics.m123810e(this.__typename, flightPill.__typename) && Intrinsics.m123810e(this.flightsPillFragment, flightPill.flightsPillFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsPillFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightPill(__typename=" + this.__typename + ", flightsPillFragment=" + this.flightsPillFragment + ")";
        }
    }

    public FlightsSheetMessageContentFragment(@NotNull List<Content> content, @NotNull List<FlightPill> flightPills) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(flightPills, "flightPills");
        this.content = content;
        this.flightPills = flightPills;
    }

    @NotNull
    /* renamed from: a */
    public final List<Content> m165730a() {
        return this.content;
    }

    @NotNull
    /* renamed from: b */
    public final List<FlightPill> m165731b() {
        return this.flightPills;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSheetMessageContentFragment)) {
            return false;
        }
        FlightsSheetMessageContentFragment flightsSheetMessageContentFragment = (FlightsSheetMessageContentFragment) other;
        return Intrinsics.m123810e(this.content, flightsSheetMessageContentFragment.content) && Intrinsics.m123810e(this.flightPills, flightsSheetMessageContentFragment.flightPills);
    }

    public int hashCode() {
        return (this.content.hashCode() * 31) + this.flightPills.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSheetMessageContentFragment(content=" + this.content + ", flightPills=" + this.flightPills + ")";
    }
}
