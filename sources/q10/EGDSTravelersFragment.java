package q10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsLocalizedText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTravelersFragment.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u00100\u001f\u001d!$BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJV\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b!\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b$\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b'\u0010,R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b*\u0010/¨\u00061"}, m122960d2 = {"Lq10/c1;", "Lma/m0;", "Lq10/c1$a;", "adults", "Lq10/c1$b;", "children", "Lq10/c1$c;", "infantsInSeat", "Lq10/c1$d;", "infantsOnLap", "Lq10/c1$e;", "pets", "Lq10/c1$f;", "travelerNote", "<init>", "(Lq10/c1$a;Lq10/c1$b;Lq10/c1$c;Lq10/c1$d;Lq10/c1$e;Lq10/c1$f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/c1$a;Lq10/c1$b;Lq10/c1$c;Lq10/c1$d;Lq10/c1$e;Lq10/c1$f;)Lq10/c1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lq10/c1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/c1$a;", "e", "Lq10/c1$b;", "()Lq10/c1$b;", PhoneLaunchActivity.TAG, "Lq10/c1$c;", "()Lq10/c1$c;", "g", "Lq10/c1$d;", "()Lq10/c1$d;", "h", "Lq10/c1$e;", "()Lq10/c1$e;", "i", "Lq10/c1$f;", "()Lq10/c1$f;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q10.c1, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSTravelersFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Adults adults;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Children children;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final InfantsInSeat infantsInSeat;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final InfantsOnLap infantsOnLap;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Pets pets;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final TravelerNote travelerNote;

    /* compiled from: EGDSTravelersFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lq10/c1$a;", "", "", "__typename", "Lq10/w0;", "eGDSTravelerStepInputFragment", "<init>", "(Ljava/lang/String;Lq10/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lq10/w0;)Lq10/c1$a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lq10/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/w0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.c1$a, reason: from toString */
    public static final /* data */ class Adults {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;

        public Adults(@NotNull String __typename, EGDSTravelerStepInputFragment c61820w0) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSTravelerStepInputFragment = c61820w0;
        }

        /* renamed from: b */
        public static /* synthetic */ Adults m192620b(Adults adults, String str, EGDSTravelerStepInputFragment c61820w0, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = adults.__typename;
            }
            if ((i14 & 2) != 0) {
                c61820w0 = adults.eGDSTravelerStepInputFragment;
            }
            return adults.m192621a(str, c61820w0);
        }

        @NotNull
        /* renamed from: a */
        public final Adults m192621a(@NotNull String __typename, EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Adults(__typename, eGDSTravelerStepInputFragment);
        }

        /* renamed from: c, reason: from getter */
        public final EGDSTravelerStepInputFragment getEGDSTravelerStepInputFragment() {
            return this.eGDSTravelerStepInputFragment;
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
            if (!(other instanceof Adults)) {
                return false;
            }
            Adults adults = (Adults) other;
            return Intrinsics.m123810e(this.__typename, adults.__typename) && Intrinsics.m123810e(this.eGDSTravelerStepInputFragment, adults.eGDSTravelerStepInputFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSTravelerStepInputFragment c61820w0 = this.eGDSTravelerStepInputFragment;
            return iHashCode + (c61820w0 == null ? 0 : c61820w0.hashCode());
        }

        @NotNull
        public String toString() {
            return "Adults(__typename=" + this.__typename + ", eGDSTravelerStepInputFragment=" + this.eGDSTravelerStepInputFragment + ")";
        }
    }

    /* compiled from: EGDSTravelersFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lq10/c1$b;", "", "", "__typename", "Lq10/d0;", "eGDSTravelerChildrenFragment", "<init>", "(Ljava/lang/String;Lq10/d0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lq10/d0;)Lq10/c1$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lq10/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/d0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.c1$b, reason: from toString */
    public static final /* data */ class Children {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment;

        public Children(@NotNull String __typename, EGDSTravelerChildrenFragment c61763d0) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSTravelerChildrenFragment = c61763d0;
        }

        /* renamed from: b */
        public static /* synthetic */ Children m192624b(Children children, String str, EGDSTravelerChildrenFragment c61763d0, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = children.__typename;
            }
            if ((i14 & 2) != 0) {
                c61763d0 = children.eGDSTravelerChildrenFragment;
            }
            return children.m192625a(str, c61763d0);
        }

        @NotNull
        /* renamed from: a */
        public final Children m192625a(@NotNull String __typename, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Children(__typename, eGDSTravelerChildrenFragment);
        }

        /* renamed from: c, reason: from getter */
        public final EGDSTravelerChildrenFragment getEGDSTravelerChildrenFragment() {
            return this.eGDSTravelerChildrenFragment;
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
            if (!(other instanceof Children)) {
                return false;
            }
            Children children = (Children) other;
            return Intrinsics.m123810e(this.__typename, children.__typename) && Intrinsics.m123810e(this.eGDSTravelerChildrenFragment, children.eGDSTravelerChildrenFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSTravelerChildrenFragment c61763d0 = this.eGDSTravelerChildrenFragment;
            return iHashCode + (c61763d0 == null ? 0 : c61763d0.hashCode());
        }

        @NotNull
        public String toString() {
            return "Children(__typename=" + this.__typename + ", eGDSTravelerChildrenFragment=" + this.eGDSTravelerChildrenFragment + ")";
        }
    }

    /* compiled from: EGDSTravelersFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lq10/c1$c;", "", "", "__typename", "Lq10/i0;", "eGDSTravelerInfantFragment", "<init>", "(Ljava/lang/String;Lq10/i0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lq10/i0;)Lq10/c1$c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lq10/i0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/i0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.c1$c, reason: from toString */
    public static final /* data */ class InfantsInSeat {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSTravelerInfantFragment eGDSTravelerInfantFragment;

        public InfantsInSeat(@NotNull String __typename, EGDSTravelerInfantFragment c61778i0) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSTravelerInfantFragment = c61778i0;
        }

        /* renamed from: b */
        public static /* synthetic */ InfantsInSeat m192628b(InfantsInSeat infantsInSeat, String str, EGDSTravelerInfantFragment c61778i0, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = infantsInSeat.__typename;
            }
            if ((i14 & 2) != 0) {
                c61778i0 = infantsInSeat.eGDSTravelerInfantFragment;
            }
            return infantsInSeat.m192629a(str, c61778i0);
        }

        @NotNull
        /* renamed from: a */
        public final InfantsInSeat m192629a(@NotNull String __typename, EGDSTravelerInfantFragment eGDSTravelerInfantFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new InfantsInSeat(__typename, eGDSTravelerInfantFragment);
        }

        /* renamed from: c, reason: from getter */
        public final EGDSTravelerInfantFragment getEGDSTravelerInfantFragment() {
            return this.eGDSTravelerInfantFragment;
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
            if (!(other instanceof InfantsInSeat)) {
                return false;
            }
            InfantsInSeat infantsInSeat = (InfantsInSeat) other;
            return Intrinsics.m123810e(this.__typename, infantsInSeat.__typename) && Intrinsics.m123810e(this.eGDSTravelerInfantFragment, infantsInSeat.eGDSTravelerInfantFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSTravelerInfantFragment c61778i0 = this.eGDSTravelerInfantFragment;
            return iHashCode + (c61778i0 == null ? 0 : c61778i0.hashCode());
        }

        @NotNull
        public String toString() {
            return "InfantsInSeat(__typename=" + this.__typename + ", eGDSTravelerInfantFragment=" + this.eGDSTravelerInfantFragment + ")";
        }
    }

    /* compiled from: EGDSTravelersFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lq10/c1$d;", "", "", "__typename", "Lq10/i0;", "eGDSTravelerInfantFragment", "<init>", "(Ljava/lang/String;Lq10/i0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lq10/i0;)Lq10/c1$d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lq10/i0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/i0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.c1$d, reason: from toString */
    public static final /* data */ class InfantsOnLap {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSTravelerInfantFragment eGDSTravelerInfantFragment;

        public InfantsOnLap(@NotNull String __typename, EGDSTravelerInfantFragment c61778i0) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSTravelerInfantFragment = c61778i0;
        }

        /* renamed from: b */
        public static /* synthetic */ InfantsOnLap m192632b(InfantsOnLap infantsOnLap, String str, EGDSTravelerInfantFragment c61778i0, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = infantsOnLap.__typename;
            }
            if ((i14 & 2) != 0) {
                c61778i0 = infantsOnLap.eGDSTravelerInfantFragment;
            }
            return infantsOnLap.m192633a(str, c61778i0);
        }

        @NotNull
        /* renamed from: a */
        public final InfantsOnLap m192633a(@NotNull String __typename, EGDSTravelerInfantFragment eGDSTravelerInfantFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new InfantsOnLap(__typename, eGDSTravelerInfantFragment);
        }

        /* renamed from: c, reason: from getter */
        public final EGDSTravelerInfantFragment getEGDSTravelerInfantFragment() {
            return this.eGDSTravelerInfantFragment;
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
            if (!(other instanceof InfantsOnLap)) {
                return false;
            }
            InfantsOnLap infantsOnLap = (InfantsOnLap) other;
            return Intrinsics.m123810e(this.__typename, infantsOnLap.__typename) && Intrinsics.m123810e(this.eGDSTravelerInfantFragment, infantsOnLap.eGDSTravelerInfantFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSTravelerInfantFragment c61778i0 = this.eGDSTravelerInfantFragment;
            return iHashCode + (c61778i0 == null ? 0 : c61778i0.hashCode());
        }

        @NotNull
        public String toString() {
            return "InfantsOnLap(__typename=" + this.__typename + ", eGDSTravelerInfantFragment=" + this.eGDSTravelerInfantFragment + ")";
        }
    }

    /* compiled from: EGDSTravelersFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/c1$e;", "", "", "__typename", "Lq10/a;", "eGDSBasicCheckBoxFragment", "<init>", "(Ljava/lang/String;Lq10/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lq10/a;", "()Lq10/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.c1$e, reason: from toString */
    public static final /* data */ class Pets {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment;

        public Pets(@NotNull String __typename, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSBasicCheckBoxFragment = eGDSBasicCheckBoxFragment;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSBasicCheckBoxFragment getEGDSBasicCheckBoxFragment() {
            return this.eGDSBasicCheckBoxFragment;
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
            if (!(other instanceof Pets)) {
                return false;
            }
            Pets pets = (Pets) other;
            return Intrinsics.m123810e(this.__typename, pets.__typename) && Intrinsics.m123810e(this.eGDSBasicCheckBoxFragment, pets.eGDSBasicCheckBoxFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment = this.eGDSBasicCheckBoxFragment;
            return iHashCode + (eGDSBasicCheckBoxFragment == null ? 0 : eGDSBasicCheckBoxFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Pets(__typename=" + this.__typename + ", eGDSBasicCheckBoxFragment=" + this.eGDSBasicCheckBoxFragment + ")";
        }
    }

    /* compiled from: EGDSTravelersFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/c1$f;", "", "", "__typename", "Lge/b5;", "egdsLocalizedText", "<init>", "(Ljava/lang/String;Lge/b5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/b5;", "()Lge/b5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.c1$f, reason: from toString */
    public static final /* data */ class TravelerNote {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsLocalizedText egdsLocalizedText;

        public TravelerNote(@NotNull String __typename, @NotNull EgdsLocalizedText egdsLocalizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsLocalizedText, "egdsLocalizedText");
            this.__typename = __typename;
            this.egdsLocalizedText = egdsLocalizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsLocalizedText getEgdsLocalizedText() {
            return this.egdsLocalizedText;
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
            if (!(other instanceof TravelerNote)) {
                return false;
            }
            TravelerNote travelerNote = (TravelerNote) other;
            return Intrinsics.m123810e(this.__typename, travelerNote.__typename) && Intrinsics.m123810e(this.egdsLocalizedText, travelerNote.egdsLocalizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsLocalizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "TravelerNote(__typename=" + this.__typename + ", egdsLocalizedText=" + this.egdsLocalizedText + ")";
        }
    }

    public EGDSTravelersFragment(@NotNull Adults adults, Children children, InfantsInSeat infantsInSeat, InfantsOnLap infantsOnLap, Pets pets, TravelerNote travelerNote) {
        Intrinsics.checkNotNullParameter(adults, "adults");
        this.adults = adults;
        this.children = children;
        this.infantsInSeat = infantsInSeat;
        this.infantsOnLap = infantsOnLap;
        this.pets = pets;
        this.travelerNote = travelerNote;
    }

    /* renamed from: b */
    public static /* synthetic */ EGDSTravelersFragment m192612b(EGDSTravelersFragment eGDSTravelersFragment, Adults adults, Children children, InfantsInSeat infantsInSeat, InfantsOnLap infantsOnLap, Pets pets, TravelerNote travelerNote, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            adults = eGDSTravelersFragment.adults;
        }
        if ((i14 & 2) != 0) {
            children = eGDSTravelersFragment.children;
        }
        if ((i14 & 4) != 0) {
            infantsInSeat = eGDSTravelersFragment.infantsInSeat;
        }
        if ((i14 & 8) != 0) {
            infantsOnLap = eGDSTravelersFragment.infantsOnLap;
        }
        if ((i14 & 16) != 0) {
            pets = eGDSTravelersFragment.pets;
        }
        if ((i14 & 32) != 0) {
            travelerNote = eGDSTravelersFragment.travelerNote;
        }
        Pets pets2 = pets;
        TravelerNote travelerNote2 = travelerNote;
        return eGDSTravelersFragment.m192613a(adults, children, infantsInSeat, infantsOnLap, pets2, travelerNote2);
    }

    @NotNull
    /* renamed from: a */
    public final EGDSTravelersFragment m192613a(@NotNull Adults adults, Children children, InfantsInSeat infantsInSeat, InfantsOnLap infantsOnLap, Pets pets, TravelerNote travelerNote) {
        Intrinsics.checkNotNullParameter(adults, "adults");
        return new EGDSTravelersFragment(adults, children, infantsInSeat, infantsOnLap, pets, travelerNote);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Adults getAdults() {
        return this.adults;
    }

    /* renamed from: d, reason: from getter */
    public final Children getChildren() {
        return this.children;
    }

    /* renamed from: e, reason: from getter */
    public final InfantsInSeat getInfantsInSeat() {
        return this.infantsInSeat;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTravelersFragment)) {
            return false;
        }
        EGDSTravelersFragment eGDSTravelersFragment = (EGDSTravelersFragment) other;
        return Intrinsics.m123810e(this.adults, eGDSTravelersFragment.adults) && Intrinsics.m123810e(this.children, eGDSTravelersFragment.children) && Intrinsics.m123810e(this.infantsInSeat, eGDSTravelersFragment.infantsInSeat) && Intrinsics.m123810e(this.infantsOnLap, eGDSTravelersFragment.infantsOnLap) && Intrinsics.m123810e(this.pets, eGDSTravelersFragment.pets) && Intrinsics.m123810e(this.travelerNote, eGDSTravelersFragment.travelerNote);
    }

    /* renamed from: f, reason: from getter */
    public final InfantsOnLap getInfantsOnLap() {
        return this.infantsOnLap;
    }

    /* renamed from: g, reason: from getter */
    public final Pets getPets() {
        return this.pets;
    }

    /* renamed from: h, reason: from getter */
    public final TravelerNote getTravelerNote() {
        return this.travelerNote;
    }

    public int hashCode() {
        int iHashCode = this.adults.hashCode() * 31;
        Children children = this.children;
        int iHashCode2 = (iHashCode + (children == null ? 0 : children.hashCode())) * 31;
        InfantsInSeat infantsInSeat = this.infantsInSeat;
        int iHashCode3 = (iHashCode2 + (infantsInSeat == null ? 0 : infantsInSeat.hashCode())) * 31;
        InfantsOnLap infantsOnLap = this.infantsOnLap;
        int iHashCode4 = (iHashCode3 + (infantsOnLap == null ? 0 : infantsOnLap.hashCode())) * 31;
        Pets pets = this.pets;
        int iHashCode5 = (iHashCode4 + (pets == null ? 0 : pets.hashCode())) * 31;
        TravelerNote travelerNote = this.travelerNote;
        return iHashCode5 + (travelerNote != null ? travelerNote.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSTravelersFragment(adults=" + this.adults + ", children=" + this.children + ", infantsInSeat=" + this.infantsInSeat + ", infantsOnLap=" + this.infantsOnLap + ", pets=" + this.pets + ", travelerNote=" + this.travelerNote + ")";
    }
}
