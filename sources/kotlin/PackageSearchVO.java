package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSeachVO.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R)\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Ldh1/v;", "Ljava/io/Serializable;", "", "Lkotlin/Pair;", "", "adaptExEvents", "Ldh1/u;", "results", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh1.v, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PackageSearchVO implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Pair<String, String>> adaptExEvents;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AbstractC21841u> results;

    /* JADX WARN: Multi-variable type inference failed */
    public PackageSearchVO() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a */
    public final List<Pair<String, String>> m64148a() {
        return this.adaptExEvents;
    }

    @NotNull
    /* renamed from: b */
    public final List<AbstractC21841u> m64149b() {
        return this.results;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageSearchVO)) {
            return false;
        }
        PackageSearchVO packageSearchVO = (PackageSearchVO) other;
        return Intrinsics.m123810e(this.adaptExEvents, packageSearchVO.adaptExEvents) && Intrinsics.m123810e(this.results, packageSearchVO.results);
    }

    public int hashCode() {
        return (this.adaptExEvents.hashCode() * 31) + this.results.hashCode();
    }

    @NotNull
    public String toString() {
        return "PackageSearchVO(adaptExEvents=" + this.adaptExEvents + ", results=" + this.results + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PackageSearchVO(@NotNull List<Pair<String, String>> adaptExEvents, @NotNull List<? extends AbstractC21841u> results) {
        Intrinsics.checkNotNullParameter(adaptExEvents, "adaptExEvents");
        Intrinsics.checkNotNullParameter(results, "results");
        this.adaptExEvents = adaptExEvents;
        this.results = results;
    }

    public /* synthetic */ PackageSearchVO(List list, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C41063f.m123527n() : list, (i14 & 2) != 0 ? C41063f.m123527n() : list2);
    }
}
