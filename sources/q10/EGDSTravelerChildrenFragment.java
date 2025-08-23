package q10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTravelerChildrenFragment.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\"\u000b\u001aB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ4\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!¨\u0006#"}, m122960d2 = {"Lq10/d0;", "Lma/m0;", "Lq10/d0$b;", "ageTemplate", "", "Lq10/d0$a;", "ages", "Lq10/d0$c;", "count", "<init>", "(Lq10/d0$b;Ljava/util/List;Lq10/d0$c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/d0$b;Ljava/util/List;Lq10/d0$c;)Lq10/d0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lq10/d0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/d0$b;", "e", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lq10/d0$c;", "()Lq10/d0$c;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q10.d0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSTravelerChildrenFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AgeTemplate ageTemplate;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Age> ages;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Count count;

    /* compiled from: EGDSTravelerChildrenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/d0$a;", "", "", "__typename", "Lq10/z;", "eGDSTravelerChildAgeSelectFragment", "<init>", "(Ljava/lang/String;Lq10/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lq10/z;", "()Lq10/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.d0$a, reason: from toString */
    public static final /* data */ class Age {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment;

        public Age(@NotNull String __typename, EGDSTravelerChildAgeSelectFragment c61825z) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSTravelerChildAgeSelectFragment = c61825z;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSTravelerChildAgeSelectFragment getEGDSTravelerChildAgeSelectFragment() {
            return this.eGDSTravelerChildAgeSelectFragment;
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
            if (!(other instanceof Age)) {
                return false;
            }
            Age age = (Age) other;
            return Intrinsics.m123810e(this.__typename, age.__typename) && Intrinsics.m123810e(this.eGDSTravelerChildAgeSelectFragment, age.eGDSTravelerChildAgeSelectFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSTravelerChildAgeSelectFragment c61825z = this.eGDSTravelerChildAgeSelectFragment;
            return iHashCode + (c61825z == null ? 0 : c61825z.hashCode());
        }

        @NotNull
        public String toString() {
            return "Age(__typename=" + this.__typename + ", eGDSTravelerChildAgeSelectFragment=" + this.eGDSTravelerChildAgeSelectFragment + ")";
        }
    }

    /* compiled from: EGDSTravelerChildrenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/d0$b;", "", "", "__typename", "Lq10/z;", "eGDSTravelerChildAgeSelectFragment", "<init>", "(Ljava/lang/String;Lq10/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lq10/z;", "()Lq10/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.d0$b, reason: from toString */
    public static final /* data */ class AgeTemplate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment;

        public AgeTemplate(@NotNull String __typename, EGDSTravelerChildAgeSelectFragment c61825z) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSTravelerChildAgeSelectFragment = c61825z;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSTravelerChildAgeSelectFragment getEGDSTravelerChildAgeSelectFragment() {
            return this.eGDSTravelerChildAgeSelectFragment;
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
            if (!(other instanceof AgeTemplate)) {
                return false;
            }
            AgeTemplate ageTemplate = (AgeTemplate) other;
            return Intrinsics.m123810e(this.__typename, ageTemplate.__typename) && Intrinsics.m123810e(this.eGDSTravelerChildAgeSelectFragment, ageTemplate.eGDSTravelerChildAgeSelectFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSTravelerChildAgeSelectFragment c61825z = this.eGDSTravelerChildAgeSelectFragment;
            return iHashCode + (c61825z == null ? 0 : c61825z.hashCode());
        }

        @NotNull
        public String toString() {
            return "AgeTemplate(__typename=" + this.__typename + ", eGDSTravelerChildAgeSelectFragment=" + this.eGDSTravelerChildAgeSelectFragment + ")";
        }
    }

    /* compiled from: EGDSTravelerChildrenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lq10/d0$c;", "", "", "__typename", "Lq10/w0;", "eGDSTravelerStepInputFragment", "<init>", "(Ljava/lang/String;Lq10/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lq10/w0;)Lq10/d0$c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lq10/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/w0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.d0$c, reason: from toString */
    public static final /* data */ class Count {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;

        public Count(@NotNull String __typename, EGDSTravelerStepInputFragment c61820w0) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSTravelerStepInputFragment = c61820w0;
        }

        /* renamed from: b */
        public static /* synthetic */ Count m192651b(Count count, String str, EGDSTravelerStepInputFragment c61820w0, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = count.__typename;
            }
            if ((i14 & 2) != 0) {
                c61820w0 = count.eGDSTravelerStepInputFragment;
            }
            return count.m192652a(str, c61820w0);
        }

        @NotNull
        /* renamed from: a */
        public final Count m192652a(@NotNull String __typename, EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Count(__typename, eGDSTravelerStepInputFragment);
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
            if (!(other instanceof Count)) {
                return false;
            }
            Count count = (Count) other;
            return Intrinsics.m123810e(this.__typename, count.__typename) && Intrinsics.m123810e(this.eGDSTravelerStepInputFragment, count.eGDSTravelerStepInputFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSTravelerStepInputFragment c61820w0 = this.eGDSTravelerStepInputFragment;
            return iHashCode + (c61820w0 == null ? 0 : c61820w0.hashCode());
        }

        @NotNull
        public String toString() {
            return "Count(__typename=" + this.__typename + ", eGDSTravelerStepInputFragment=" + this.eGDSTravelerStepInputFragment + ")";
        }
    }

    public EGDSTravelerChildrenFragment(@NotNull AgeTemplate ageTemplate, @NotNull List<Age> ages, @NotNull Count count) {
        Intrinsics.checkNotNullParameter(ageTemplate, "ageTemplate");
        Intrinsics.checkNotNullParameter(ages, "ages");
        Intrinsics.checkNotNullParameter(count, "count");
        this.ageTemplate = ageTemplate;
        this.ages = ages;
        this.count = count;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ EGDSTravelerChildrenFragment m192642b(EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, AgeTemplate ageTemplate, List list, Count count, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            ageTemplate = eGDSTravelerChildrenFragment.ageTemplate;
        }
        if ((i14 & 2) != 0) {
            list = eGDSTravelerChildrenFragment.ages;
        }
        if ((i14 & 4) != 0) {
            count = eGDSTravelerChildrenFragment.count;
        }
        return eGDSTravelerChildrenFragment.m192643a(ageTemplate, list, count);
    }

    @NotNull
    /* renamed from: a */
    public final EGDSTravelerChildrenFragment m192643a(@NotNull AgeTemplate ageTemplate, @NotNull List<Age> ages, @NotNull Count count) {
        Intrinsics.checkNotNullParameter(ageTemplate, "ageTemplate");
        Intrinsics.checkNotNullParameter(ages, "ages");
        Intrinsics.checkNotNullParameter(count, "count");
        return new EGDSTravelerChildrenFragment(ageTemplate, ages, count);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AgeTemplate getAgeTemplate() {
        return this.ageTemplate;
    }

    @NotNull
    /* renamed from: d */
    public final List<Age> m192645d() {
        return this.ages;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Count getCount() {
        return this.count;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTravelerChildrenFragment)) {
            return false;
        }
        EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment = (EGDSTravelerChildrenFragment) other;
        return Intrinsics.m123810e(this.ageTemplate, eGDSTravelerChildrenFragment.ageTemplate) && Intrinsics.m123810e(this.ages, eGDSTravelerChildrenFragment.ages) && Intrinsics.m123810e(this.count, eGDSTravelerChildrenFragment.count);
    }

    public int hashCode() {
        return (((this.ageTemplate.hashCode() * 31) + this.ages.hashCode()) * 31) + this.count.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSTravelerChildrenFragment(ageTemplate=" + this.ageTemplate + ", ages=" + this.ages + ", count=" + this.count + ")";
    }
}
