package kotlin.comparisons;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cu3.C20691b;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: Comparisons.kt */
@Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 176)
/* loaded from: classes11.dex */
public final class ComparisonsKt__ComparisonsKt$thenByDescending$1<T> implements Comparator {

    /* renamed from: d */
    public final /* synthetic */ Comparator<T> f160126d;

    /* renamed from: e */
    public final /* synthetic */ Function1<T, Comparable<?>> f160127e;

    @Override // java.util.Comparator
    public final int compare(T t14, T t15) {
        int iCompare = this.f160126d.compare(t14, t15);
        if (iCompare != 0) {
            return iCompare;
        }
        Function1<T, Comparable<?>> function1 = this.f160127e;
        return C20691b.m60631d(function1.invoke(t15), function1.invoke(t14));
    }
}
