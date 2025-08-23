package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Iterables.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0003\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\u0006\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0005\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00010\u0001¢\u0006\u0004\b\t\u0010\n\u001aG\u0010\r\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b0\f\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u000b*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f0\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"T", "", "", "z", "(Ljava/lang/Iterable;)Ljava/lang/Integer;", "default", "y", "(Ljava/lang/Iterable;I)I", "", "A", "(Ljava/lang/Iterable;)Ljava/util/List;", "R", "Lkotlin/Pair;", "B", "(Ljava/lang/Iterable;)Lkotlin/Pair;", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/collections/CollectionsKt")
/* renamed from: kotlin.collections.g */
/* loaded from: classes11.dex */
public class C41064g extends C41063f {
    @NotNull
    /* renamed from: A */
    public static <T> List<T> m123538A(@NotNull Iterable<? extends Iterable<? extends T>> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends Iterable<? extends T>> it = iterable.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, it.next());
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: B */
    public static <T, R> Pair<List<T>, List<R>> m123539B(@NotNull Iterable<? extends Pair<? extends T, ? extends R>> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        int iM123540y = m123540y(iterable, 10);
        ArrayList arrayList = new ArrayList(iM123540y);
        ArrayList arrayList2 = new ArrayList(iM123540y);
        for (Pair<? extends T, ? extends R> pair : iterable) {
            arrayList.add(pair.m122970e());
            arrayList2.add(pair.m122971f());
        }
        return TuplesKt.m122991a(arrayList, arrayList2);
    }

    @PublishedApi
    /* renamed from: y */
    public static <T> int m123540y(@NotNull Iterable<? extends T> iterable, int i14) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i14;
    }

    @PublishedApi
    /* renamed from: z */
    public static final <T> Integer m123541z(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof Collection) {
            return Integer.valueOf(((Collection) iterable).size());
        }
        return null;
    }
}
