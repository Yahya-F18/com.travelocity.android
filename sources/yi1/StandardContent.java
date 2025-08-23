package yi1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityItineraryCardStandardContentFragment;

/* compiled from: LXStaticDetailsDataModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0015\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lyi1/p;", "", "", "Lyi1/r;", "stops", "Lyi1/n;", "menu", "Lwk/c3$a;", "expando", "<init>", "(Ljava/util/List;Ljava/util/List;Lwk/c3$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "b", "Lwk/c3$a;", "()Lwk/c3$a;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yi1.p, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class StandardContent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<StopLocation> stops;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<MenuLocation> menu;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ActivityItineraryCardStandardContentFragment.Expando expando;

    public StandardContent(@NotNull List<StopLocation> stops, List<MenuLocation> list, ActivityItineraryCardStandardContentFragment.Expando aVar) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        this.stops = stops;
        this.menu = list;
        this.expando = aVar;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityItineraryCardStandardContentFragment.Expando getExpando() {
        return this.expando;
    }

    /* renamed from: b */
    public final List<MenuLocation> m268682b() {
        return this.menu;
    }

    @NotNull
    /* renamed from: c */
    public final List<StopLocation> m268683c() {
        return this.stops;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandardContent)) {
            return false;
        }
        StandardContent standardContent = (StandardContent) other;
        return Intrinsics.m123810e(this.stops, standardContent.stops) && Intrinsics.m123810e(this.menu, standardContent.menu) && Intrinsics.m123810e(this.expando, standardContent.expando);
    }

    public int hashCode() {
        int iHashCode = this.stops.hashCode() * 31;
        List<MenuLocation> list = this.menu;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ActivityItineraryCardStandardContentFragment.Expando aVar = this.expando;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StandardContent(stops=" + this.stops + ", menu=" + this.menu + ", expando=" + this.expando + ")";
    }
}
