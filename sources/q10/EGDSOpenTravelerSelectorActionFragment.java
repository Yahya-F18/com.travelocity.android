package q10;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSOpenTravelerSelectorActionFragment.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\b\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lq10/o;", "Lma/m0;", "Lq10/o$a;", "analytics", "Lq10/o$b;", "travelerSelector", "<init>", "(Lq10/o$a;Lq10/o$b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/o$a;Lq10/o$b;)Lq10/o;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lq10/o$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/o$a;", "e", "Lq10/o$b;", "()Lq10/o$b;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q10.o, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSOpenTravelerSelectorActionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TravelerSelector travelerSelector;

    /* compiled from: EGDSOpenTravelerSelectorActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/o$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.o$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: EGDSOpenTravelerSelectorActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ2\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lq10/o$b;", "", "", "__typename", "Lq10/s;", "eGDSRoomsTravelerSelectorFragment", "Lq10/i;", "eGDSBasicTravelerSelectorFragment", "<init>", "(Ljava/lang/String;Lq10/s;Lq10/i;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lq10/s;Lq10/i;)Lq10/o$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "b", "Lq10/s;", "d", "()Lq10/s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lq10/i;", "()Lq10/i;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.o$b, reason: from toString */
    public static final /* data */ class TravelerSelector {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment;

        public TravelerSelector(@NotNull String __typename, EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, EGDSBasicTravelerSelectorFragment c61777i) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSRoomsTravelerSelectorFragment = eGDSRoomsTravelerSelectorFragment;
            this.eGDSBasicTravelerSelectorFragment = c61777i;
        }

        /* renamed from: b */
        public static /* synthetic */ TravelerSelector m192811b(TravelerSelector travelerSelector, String str, EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, EGDSBasicTravelerSelectorFragment c61777i, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = travelerSelector.__typename;
            }
            if ((i14 & 2) != 0) {
                eGDSRoomsTravelerSelectorFragment = travelerSelector.eGDSRoomsTravelerSelectorFragment;
            }
            if ((i14 & 4) != 0) {
                c61777i = travelerSelector.eGDSBasicTravelerSelectorFragment;
            }
            return travelerSelector.m192812a(str, eGDSRoomsTravelerSelectorFragment, c61777i);
        }

        @NotNull
        /* renamed from: a */
        public final TravelerSelector m192812a(@NotNull String __typename, EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new TravelerSelector(__typename, eGDSRoomsTravelerSelectorFragment, eGDSBasicTravelerSelectorFragment);
        }

        /* renamed from: c, reason: from getter */
        public final EGDSBasicTravelerSelectorFragment getEGDSBasicTravelerSelectorFragment() {
            return this.eGDSBasicTravelerSelectorFragment;
        }

        /* renamed from: d, reason: from getter */
        public final EGDSRoomsTravelerSelectorFragment getEGDSRoomsTravelerSelectorFragment() {
            return this.eGDSRoomsTravelerSelectorFragment;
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
            if (!(other instanceof TravelerSelector)) {
                return false;
            }
            TravelerSelector travelerSelector = (TravelerSelector) other;
            return Intrinsics.m123810e(this.__typename, travelerSelector.__typename) && Intrinsics.m123810e(this.eGDSRoomsTravelerSelectorFragment, travelerSelector.eGDSRoomsTravelerSelectorFragment) && Intrinsics.m123810e(this.eGDSBasicTravelerSelectorFragment, travelerSelector.eGDSBasicTravelerSelectorFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment = this.eGDSRoomsTravelerSelectorFragment;
            int iHashCode2 = (iHashCode + (eGDSRoomsTravelerSelectorFragment == null ? 0 : eGDSRoomsTravelerSelectorFragment.hashCode())) * 31;
            EGDSBasicTravelerSelectorFragment c61777i = this.eGDSBasicTravelerSelectorFragment;
            return iHashCode2 + (c61777i != null ? c61777i.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TravelerSelector(__typename=" + this.__typename + ", eGDSRoomsTravelerSelectorFragment=" + this.eGDSRoomsTravelerSelectorFragment + ", eGDSBasicTravelerSelectorFragment=" + this.eGDSBasicTravelerSelectorFragment + ")";
        }
    }

    public EGDSOpenTravelerSelectorActionFragment(@NotNull Analytics analytics, @NotNull TravelerSelector travelerSelector) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(travelerSelector, "travelerSelector");
        this.analytics = analytics;
        this.travelerSelector = travelerSelector;
    }

    /* renamed from: b */
    public static /* synthetic */ EGDSOpenTravelerSelectorActionFragment m192805b(EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment, Analytics analytics, TravelerSelector travelerSelector, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            analytics = eGDSOpenTravelerSelectorActionFragment.analytics;
        }
        if ((i14 & 2) != 0) {
            travelerSelector = eGDSOpenTravelerSelectorActionFragment.travelerSelector;
        }
        return eGDSOpenTravelerSelectorActionFragment.m192806a(analytics, travelerSelector);
    }

    @NotNull
    /* renamed from: a */
    public final EGDSOpenTravelerSelectorActionFragment m192806a(@NotNull Analytics analytics, @NotNull TravelerSelector travelerSelector) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(travelerSelector, "travelerSelector");
        return new EGDSOpenTravelerSelectorActionFragment(analytics, travelerSelector);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TravelerSelector getTravelerSelector() {
        return this.travelerSelector;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSOpenTravelerSelectorActionFragment)) {
            return false;
        }
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment = (EGDSOpenTravelerSelectorActionFragment) other;
        return Intrinsics.m123810e(this.analytics, eGDSOpenTravelerSelectorActionFragment.analytics) && Intrinsics.m123810e(this.travelerSelector, eGDSOpenTravelerSelectorActionFragment.travelerSelector);
    }

    public int hashCode() {
        return (this.analytics.hashCode() * 31) + this.travelerSelector.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSOpenTravelerSelectorActionFragment(analytics=" + this.analytics + ", travelerSelector=" + this.travelerSelector + ")";
    }
}
