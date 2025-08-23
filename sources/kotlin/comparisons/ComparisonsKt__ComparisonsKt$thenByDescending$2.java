package kotlin.comparisons;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: Comparisons.kt */
@Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0004\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"<anonymous>", "", "T", "K", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 176)
/* loaded from: classes11.dex */
public final class ComparisonsKt__ComparisonsKt$thenByDescending$2<T> implements Comparator {

    /* renamed from: d */
    public final /* synthetic */ Comparator<T> f160128d;

    /* renamed from: e */
    public final /* synthetic */ Comparator<Object> f160129e;

    /* renamed from: f */
    public final /* synthetic */ Function1<T, Object> f160130f;

    @Override // java.util.Comparator
    public final int compare(T t14, T t15) {
        int iCompare = this.f160128d.compare(t14, t15);
        if (iCompare != 0) {
            return iCompare;
        }
        Comparator<Object> comparator = this.f160129e;
        Function1<T, Object> function1 = this.f160130f;
        return comparator.compare(function1.invoke(t15), function1.invoke(t14));
    }
}
