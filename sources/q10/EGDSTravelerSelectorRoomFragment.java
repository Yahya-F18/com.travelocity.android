package q10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ge.EgdsButton;
import ge.EgdsLocalizedText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTravelerSelectorRoomFragment.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001:\u0007\u00125!\u001f#&)BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J^\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010%R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b#\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b&\u0010+R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b)\u0010.R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b,\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b/\u00104¨\u00066"}, m122960d2 = {"Lq10/n0;", "Lma/m0;", "Lq10/n0$a;", "adults", "Lq10/n0$b;", "children", "Lq10/n0$c;", "infantsInSeat", "Lq10/n0$d;", "infantsOnLap", "Lq10/n0$e;", PillElement.JSON_PROPERTY_LABEL, "Lq10/n0$f;", "removeRoomButton", "Lq10/n0$g;", "travelerNote", "<init>", "(Lq10/n0$a;Lq10/n0$b;Lq10/n0$c;Lq10/n0$d;Lq10/n0$e;Lq10/n0$f;Lq10/n0$g;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/n0$a;Lq10/n0$b;Lq10/n0$c;Lq10/n0$d;Lq10/n0$e;Lq10/n0$f;Lq10/n0$g;)Lq10/n0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lq10/n0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/n0$a;", "e", "Lq10/n0$b;", "()Lq10/n0$b;", PhoneLaunchActivity.TAG, "Lq10/n0$c;", "()Lq10/n0$c;", "g", "Lq10/n0$d;", "()Lq10/n0$d;", "h", "Lq10/n0$e;", "()Lq10/n0$e;", "i", "Lq10/n0$f;", "()Lq10/n0$f;", "j", "Lq10/n0$g;", "()Lq10/n0$g;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q10.n0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSTravelerSelectorRoomFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Adults adults;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Children children;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final InfantsInSeat infantsInSeat;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final InfantsOnLap infantsOnLap;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Label label;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final RemoveRoomButton removeRoomButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final TravelerNote travelerNote;

    /* compiled from: EGDSTravelerSelectorRoomFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lq10/n0$a;", "", "", "__typename", "Lq10/w0;", "eGDSTravelerStepInputFragment", "<init>", "(Ljava/lang/String;Lq10/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lq10/w0;)Lq10/n0$a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lq10/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/w0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.n0$a, reason: from toString */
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
        public static /* synthetic */ Adults m192781b(Adults adults, String str, EGDSTravelerStepInputFragment c61820w0, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = adults.__typename;
            }
            if ((i14 & 2) != 0) {
                c61820w0 = adults.eGDSTravelerStepInputFragment;
            }
            return adults.m192782a(str, c61820w0);
        }

        @NotNull
        /* renamed from: a */
        public final Adults m192782a(@NotNull String __typename, EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment) {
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

    /* compiled from: EGDSTravelerSelectorRoomFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lq10/n0$b;", "", "", "__typename", "Lq10/d0;", "eGDSTravelerChildrenFragment", "<init>", "(Ljava/lang/String;Lq10/d0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lq10/d0;)Lq10/n0$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lq10/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/d0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.n0$b, reason: from toString */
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
        public static /* synthetic */ Children m192785b(Children children, String str, EGDSTravelerChildrenFragment c61763d0, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = children.__typename;
            }
            if ((i14 & 2) != 0) {
                c61763d0 = children.eGDSTravelerChildrenFragment;
            }
            return children.m192786a(str, c61763d0);
        }

        @NotNull
        /* renamed from: a */
        public final Children m192786a(@NotNull String __typename, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment) {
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

    /* compiled from: EGDSTravelerSelectorRoomFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lq10/n0$c;", "", "", "__typename", "Lq10/i0;", "eGDSTravelerInfantFragment", "<init>", "(Ljava/lang/String;Lq10/i0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lq10/i0;)Lq10/n0$c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lq10/i0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/i0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.n0$c, reason: from toString */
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
        public static /* synthetic */ InfantsInSeat m192789b(InfantsInSeat infantsInSeat, String str, EGDSTravelerInfantFragment c61778i0, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = infantsInSeat.__typename;
            }
            if ((i14 & 2) != 0) {
                c61778i0 = infantsInSeat.eGDSTravelerInfantFragment;
            }
            return infantsInSeat.m192790a(str, c61778i0);
        }

        @NotNull
        /* renamed from: a */
        public final InfantsInSeat m192790a(@NotNull String __typename, EGDSTravelerInfantFragment eGDSTravelerInfantFragment) {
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

    /* compiled from: EGDSTravelerSelectorRoomFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lq10/n0$d;", "", "", "__typename", "Lq10/i0;", "eGDSTravelerInfantFragment", "<init>", "(Ljava/lang/String;Lq10/i0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lq10/i0;)Lq10/n0$d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lq10/i0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/i0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.n0$d, reason: from toString */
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
        public static /* synthetic */ InfantsOnLap m192793b(InfantsOnLap infantsOnLap, String str, EGDSTravelerInfantFragment c61778i0, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = infantsOnLap.__typename;
            }
            if ((i14 & 2) != 0) {
                c61778i0 = infantsOnLap.eGDSTravelerInfantFragment;
            }
            return infantsOnLap.m192794a(str, c61778i0);
        }

        @NotNull
        /* renamed from: a */
        public final InfantsOnLap m192794a(@NotNull String __typename, EGDSTravelerInfantFragment eGDSTravelerInfantFragment) {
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

    /* compiled from: EGDSTravelerSelectorRoomFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/n0$e;", "", "", "__typename", "Lge/b5;", "egdsLocalizedText", "<init>", "(Ljava/lang/String;Lge/b5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/b5;", "()Lge/b5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.n0$e, reason: from toString */
    public static final /* data */ class Label {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsLocalizedText egdsLocalizedText;

        public Label(@NotNull String __typename, @NotNull EgdsLocalizedText egdsLocalizedText) {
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
            if (!(other instanceof Label)) {
                return false;
            }
            Label label = (Label) other;
            return Intrinsics.m123810e(this.__typename, label.__typename) && Intrinsics.m123810e(this.egdsLocalizedText, label.egdsLocalizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsLocalizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Label(__typename=" + this.__typename + ", egdsLocalizedText=" + this.egdsLocalizedText + ")";
        }
    }

    /* compiled from: EGDSTravelerSelectorRoomFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/n0$f;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.n0$f, reason: from toString */
    public static final /* data */ class RemoveRoomButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public RemoveRoomButton(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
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
            if (!(other instanceof RemoveRoomButton)) {
                return false;
            }
            RemoveRoomButton removeRoomButton = (RemoveRoomButton) other;
            return Intrinsics.m123810e(this.__typename, removeRoomButton.__typename) && Intrinsics.m123810e(this.egdsButton, removeRoomButton.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "RemoveRoomButton(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    /* compiled from: EGDSTravelerSelectorRoomFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/n0$g;", "", "", "__typename", "Lge/b5;", "egdsLocalizedText", "<init>", "(Ljava/lang/String;Lge/b5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/b5;", "()Lge/b5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.n0$g, reason: from toString */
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

    public EGDSTravelerSelectorRoomFragment(@NotNull Adults adults, @NotNull Children children, InfantsInSeat infantsInSeat, InfantsOnLap infantsOnLap, @NotNull Label label, RemoveRoomButton removeRoomButton, TravelerNote travelerNote) {
        Intrinsics.checkNotNullParameter(adults, "adults");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(label, "label");
        this.adults = adults;
        this.children = children;
        this.infantsInSeat = infantsInSeat;
        this.infantsOnLap = infantsOnLap;
        this.label = label;
        this.removeRoomButton = removeRoomButton;
        this.travelerNote = travelerNote;
    }

    /* renamed from: b */
    public static /* synthetic */ EGDSTravelerSelectorRoomFragment m192772b(EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment, Adults adults, Children children, InfantsInSeat infantsInSeat, InfantsOnLap infantsOnLap, Label label, RemoveRoomButton removeRoomButton, TravelerNote travelerNote, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            adults = eGDSTravelerSelectorRoomFragment.adults;
        }
        if ((i14 & 2) != 0) {
            children = eGDSTravelerSelectorRoomFragment.children;
        }
        if ((i14 & 4) != 0) {
            infantsInSeat = eGDSTravelerSelectorRoomFragment.infantsInSeat;
        }
        if ((i14 & 8) != 0) {
            infantsOnLap = eGDSTravelerSelectorRoomFragment.infantsOnLap;
        }
        if ((i14 & 16) != 0) {
            label = eGDSTravelerSelectorRoomFragment.label;
        }
        if ((i14 & 32) != 0) {
            removeRoomButton = eGDSTravelerSelectorRoomFragment.removeRoomButton;
        }
        if ((i14 & 64) != 0) {
            travelerNote = eGDSTravelerSelectorRoomFragment.travelerNote;
        }
        RemoveRoomButton removeRoomButton2 = removeRoomButton;
        TravelerNote travelerNote2 = travelerNote;
        Label label2 = label;
        InfantsInSeat infantsInSeat2 = infantsInSeat;
        return eGDSTravelerSelectorRoomFragment.m192773a(adults, children, infantsInSeat2, infantsOnLap, label2, removeRoomButton2, travelerNote2);
    }

    @NotNull
    /* renamed from: a */
    public final EGDSTravelerSelectorRoomFragment m192773a(@NotNull Adults adults, @NotNull Children children, InfantsInSeat infantsInSeat, InfantsOnLap infantsOnLap, @NotNull Label label, RemoveRoomButton removeRoomButton, TravelerNote travelerNote) {
        Intrinsics.checkNotNullParameter(adults, "adults");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(label, "label");
        return new EGDSTravelerSelectorRoomFragment(adults, children, infantsInSeat, infantsOnLap, label, removeRoomButton, travelerNote);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Adults getAdults() {
        return this.adults;
    }

    @NotNull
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
        if (!(other instanceof EGDSTravelerSelectorRoomFragment)) {
            return false;
        }
        EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment = (EGDSTravelerSelectorRoomFragment) other;
        return Intrinsics.m123810e(this.adults, eGDSTravelerSelectorRoomFragment.adults) && Intrinsics.m123810e(this.children, eGDSTravelerSelectorRoomFragment.children) && Intrinsics.m123810e(this.infantsInSeat, eGDSTravelerSelectorRoomFragment.infantsInSeat) && Intrinsics.m123810e(this.infantsOnLap, eGDSTravelerSelectorRoomFragment.infantsOnLap) && Intrinsics.m123810e(this.label, eGDSTravelerSelectorRoomFragment.label) && Intrinsics.m123810e(this.removeRoomButton, eGDSTravelerSelectorRoomFragment.removeRoomButton) && Intrinsics.m123810e(this.travelerNote, eGDSTravelerSelectorRoomFragment.travelerNote);
    }

    /* renamed from: f, reason: from getter */
    public final InfantsOnLap getInfantsOnLap() {
        return this.infantsOnLap;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Label getLabel() {
        return this.label;
    }

    /* renamed from: h, reason: from getter */
    public final RemoveRoomButton getRemoveRoomButton() {
        return this.removeRoomButton;
    }

    public int hashCode() {
        int iHashCode = ((this.adults.hashCode() * 31) + this.children.hashCode()) * 31;
        InfantsInSeat infantsInSeat = this.infantsInSeat;
        int iHashCode2 = (iHashCode + (infantsInSeat == null ? 0 : infantsInSeat.hashCode())) * 31;
        InfantsOnLap infantsOnLap = this.infantsOnLap;
        int iHashCode3 = (((iHashCode2 + (infantsOnLap == null ? 0 : infantsOnLap.hashCode())) * 31) + this.label.hashCode()) * 31;
        RemoveRoomButton removeRoomButton = this.removeRoomButton;
        int iHashCode4 = (iHashCode3 + (removeRoomButton == null ? 0 : removeRoomButton.hashCode())) * 31;
        TravelerNote travelerNote = this.travelerNote;
        return iHashCode4 + (travelerNote != null ? travelerNote.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final TravelerNote getTravelerNote() {
        return this.travelerNote;
    }

    @NotNull
    public String toString() {
        return "EGDSTravelerSelectorRoomFragment(adults=" + this.adults + ", children=" + this.children + ", infantsInSeat=" + this.infantsInSeat + ", infantsOnLap=" + this.infantsOnLap + ", label=" + this.label + ", removeRoomButton=" + this.removeRoomButton + ", travelerNote=" + this.travelerNote + ")";
    }
}
