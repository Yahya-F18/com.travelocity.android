package p707wk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsExpandoPeekFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import uk.ActivityCardTextListContentFragment;

/* compiled from: ActivityItineraryCardStandardContentFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0019\u001c\u001fB7\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0017\u0010\u000e¨\u0006#"}, m122960d2 = {"Lwk/c3;", "Lma/m0;", "", "Lwk/c3$c;", "stops", "Lwk/c3$b;", "menu", "Lwk/c3$a;", "expando", "", "__typename", "<init>", "(Ljava/util/List;Ljava/util/List;Lwk/c3$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "e", "b", PhoneLaunchActivity.TAG, "Lwk/c3$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwk/c3$a;", "g", "Ljava/lang/String;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.c3, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ActivityItineraryCardStandardContentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Stop> stops;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Menu> menu;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Expando expando;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: ActivityItineraryCardStandardContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/c3$a;", "", "", "__typename", "Lge/m3;", "egdsExpandoPeekFragment", "<init>", "(Ljava/lang/String;Lge/m3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m3;", "()Lge/m3;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.c3$a, reason: from toString */
    public static final /* data */ class Expando {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsExpandoPeekFragment egdsExpandoPeekFragment;

        public Expando(@NotNull String __typename, EgdsExpandoPeekFragment egdsExpandoPeekFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsExpandoPeekFragment = egdsExpandoPeekFragment;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsExpandoPeekFragment getEgdsExpandoPeekFragment() {
            return this.egdsExpandoPeekFragment;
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
            if (!(other instanceof Expando)) {
                return false;
            }
            Expando expando = (Expando) other;
            return Intrinsics.m123810e(this.__typename, expando.__typename) && Intrinsics.m123810e(this.egdsExpandoPeekFragment, expando.egdsExpandoPeekFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsExpandoPeekFragment egdsExpandoPeekFragment = this.egdsExpandoPeekFragment;
            return iHashCode + (egdsExpandoPeekFragment == null ? 0 : egdsExpandoPeekFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Expando(__typename=" + this.__typename + ", egdsExpandoPeekFragment=" + this.egdsExpandoPeekFragment + ")";
        }
    }

    /* compiled from: ActivityItineraryCardStandardContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/c3$b;", "", "", "__typename", "Luk/c0;", "activityCardTextListContentFragment", "<init>", "(Ljava/lang/String;Luk/c0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luk/c0;", "()Luk/c0;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.c3$b, reason: from toString */
    public static final /* data */ class Menu {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityCardTextListContentFragment activityCardTextListContentFragment;

        public Menu(@NotNull String __typename, @NotNull ActivityCardTextListContentFragment activityCardTextListContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityCardTextListContentFragment, "activityCardTextListContentFragment");
            this.__typename = __typename;
            this.activityCardTextListContentFragment = activityCardTextListContentFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityCardTextListContentFragment getActivityCardTextListContentFragment() {
            return this.activityCardTextListContentFragment;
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
            if (!(other instanceof Menu)) {
                return false;
            }
            Menu menu = (Menu) other;
            return Intrinsics.m123810e(this.__typename, menu.__typename) && Intrinsics.m123810e(this.activityCardTextListContentFragment, menu.activityCardTextListContentFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityCardTextListContentFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Menu(__typename=" + this.__typename + ", activityCardTextListContentFragment=" + this.activityCardTextListContentFragment + ")";
        }
    }

    /* compiled from: ActivityItineraryCardStandardContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/c3$c;", "", "", "__typename", "Lwk/h3;", "activityItineraryStopLocationContentFragment", "<init>", "(Ljava/lang/String;Lwk/h3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/h3;", "()Lwk/h3;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.c3$c, reason: from toString */
    public static final /* data */ class Stop {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityItineraryStopLocationContentFragment activityItineraryStopLocationContentFragment;

        public Stop(@NotNull String __typename, @NotNull ActivityItineraryStopLocationContentFragment activityItineraryStopLocationContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityItineraryStopLocationContentFragment, "activityItineraryStopLocationContentFragment");
            this.__typename = __typename;
            this.activityItineraryStopLocationContentFragment = activityItineraryStopLocationContentFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityItineraryStopLocationContentFragment getActivityItineraryStopLocationContentFragment() {
            return this.activityItineraryStopLocationContentFragment;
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
            if (!(other instanceof Stop)) {
                return false;
            }
            Stop stop = (Stop) other;
            return Intrinsics.m123810e(this.__typename, stop.__typename) && Intrinsics.m123810e(this.activityItineraryStopLocationContentFragment, stop.activityItineraryStopLocationContentFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityItineraryStopLocationContentFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Stop(__typename=" + this.__typename + ", activityItineraryStopLocationContentFragment=" + this.activityItineraryStopLocationContentFragment + ")";
        }
    }

    public ActivityItineraryCardStandardContentFragment(@NotNull List<Stop> stops, List<Menu> list, Expando expando, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.stops = stops;
        this.menu = list;
        this.expando = expando;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final Expando getExpando() {
        return this.expando;
    }

    /* renamed from: b */
    public final List<Menu> m251004b() {
        return this.menu;
    }

    @NotNull
    /* renamed from: c */
    public final List<Stop> m251005c() {
        return this.stops;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityItineraryCardStandardContentFragment)) {
            return false;
        }
        ActivityItineraryCardStandardContentFragment activityItineraryCardStandardContentFragment = (ActivityItineraryCardStandardContentFragment) other;
        return Intrinsics.m123810e(this.stops, activityItineraryCardStandardContentFragment.stops) && Intrinsics.m123810e(this.menu, activityItineraryCardStandardContentFragment.menu) && Intrinsics.m123810e(this.expando, activityItineraryCardStandardContentFragment.expando) && Intrinsics.m123810e(this.__typename, activityItineraryCardStandardContentFragment.__typename);
    }

    public int hashCode() {
        int iHashCode = this.stops.hashCode() * 31;
        List<Menu> list = this.menu;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Expando expando = this.expando;
        return ((iHashCode2 + (expando != null ? expando.hashCode() : 0)) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityItineraryCardStandardContentFragment(stops=" + this.stops + ", menu=" + this.menu + ", expando=" + this.expando + ", __typename=" + this.__typename + ")";
    }
}
