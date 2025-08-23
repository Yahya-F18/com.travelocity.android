package np2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.Option;

/* compiled from: RoomTravelerSelectorViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001Bg\u0012\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00030\u0002\u0012\u001e\u0010\u0007\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00030\u0002\u0012\u001e\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00030\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R/\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R/\u0010\u0007\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016R/\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Lnp2/b;", "", "Lkotlin/Pair;", "", "Lsb3/t;", "", "children", "infantsOnLap", "infantsInSeat", "<init>", "(Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Pair;", "()Lkotlin/Pair;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: np2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class AllChildrenSelectedAgesWithErrors {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Pair<List<Option>, List<String>> children;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Pair<List<Option>, List<String>> infantsOnLap;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Pair<List<Option>, List<String>> infantsInSeat;

    /* JADX WARN: Multi-variable type inference failed */
    public AllChildrenSelectedAgesWithErrors(@NotNull Pair<? extends List<Option>, ? extends List<String>> children, @NotNull Pair<? extends List<Option>, ? extends List<String>> infantsOnLap, @NotNull Pair<? extends List<Option>, ? extends List<String>> infantsInSeat) {
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(infantsOnLap, "infantsOnLap");
        Intrinsics.checkNotNullParameter(infantsInSeat, "infantsInSeat");
        this.children = children;
        this.infantsOnLap = infantsOnLap;
        this.infantsInSeat = infantsInSeat;
    }

    @NotNull
    /* renamed from: a */
    public final Pair<List<Option>, List<String>> m174139a() {
        return this.children;
    }

    @NotNull
    /* renamed from: b */
    public final Pair<List<Option>, List<String>> m174140b() {
        return this.infantsInSeat;
    }

    @NotNull
    /* renamed from: c */
    public final Pair<List<Option>, List<String>> m174141c() {
        return this.infantsOnLap;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AllChildrenSelectedAgesWithErrors)) {
            return false;
        }
        AllChildrenSelectedAgesWithErrors allChildrenSelectedAgesWithErrors = (AllChildrenSelectedAgesWithErrors) other;
        return Intrinsics.m123810e(this.children, allChildrenSelectedAgesWithErrors.children) && Intrinsics.m123810e(this.infantsOnLap, allChildrenSelectedAgesWithErrors.infantsOnLap) && Intrinsics.m123810e(this.infantsInSeat, allChildrenSelectedAgesWithErrors.infantsInSeat);
    }

    public int hashCode() {
        return (((this.children.hashCode() * 31) + this.infantsOnLap.hashCode()) * 31) + this.infantsInSeat.hashCode();
    }

    @NotNull
    public String toString() {
        return "AllChildrenSelectedAgesWithErrors(children=" + this.children + ", infantsOnLap=" + this.infantsOnLap + ", infantsInSeat=" + this.infantsInSeat + ")";
    }
}
