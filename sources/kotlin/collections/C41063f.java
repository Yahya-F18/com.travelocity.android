package kotlin.collections;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import cu3.C20691b;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: Collections.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a'\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\f\u0010\n\u001a7\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00028\u00000\rj\b\u0012\u0004\u0012\u00028\u0000`\u000e\"\u0004\b\u0000\u0010\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0000*\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0000*\u00020\u00112\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0001\"\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0015\u0010\n\u001a%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001aG\u0010\u001c\u001a\u00020\u0019\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0018*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00052\b\u0010\u0012\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001d\u001aE\u0010 \u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00190\u001e¢\u0006\u0004\b \u0010!\u001a'\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%\u001a\u000f\u0010&\u001a\u00020#H\u0001¢\u0006\u0004\b&\u0010'\u001a\u000f\u0010(\u001a\u00020#H\u0001¢\u0006\u0004\b(\u0010'\"\u0019\u0010,\u001a\u00020)*\u0006\u0012\u0002\b\u00030\u00028F¢\u0006\u0006\u001a\u0004\b*\u0010+\"!\u0010/\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00058F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, m122960d2 = {"T", "", "", "i", "([Ljava/lang/Object;)Ljava/util/Collection;", "", "n", "()Ljava/util/List;", "elements", "q", "([Ljava/lang/Object;)Ljava/util/List;", "", "t", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "h", "([Ljava/lang/Object;)Ljava/util/ArrayList;", "", ModuleResponse.JSON_PROPERTY_ELEMENT, "r", "(Ljava/lang/Object;)Ljava/util/List;", "s", "u", "(Ljava/util/List;)Ljava/util/List;", "", "", "fromIndex", "toIndex", "k", "(Ljava/util/List;Ljava/lang/Comparable;II)I", "Lkotlin/Function1;", "comparison", "j", "(Ljava/util/List;IILkotlin/jvm/functions/Function1;)I", "size", "", Defaults.ABLY_VERSION_PARAM, "(III)V", "x", "()V", "w", "Lkotlin/ranges/IntRange;", "o", "(Ljava/util/Collection;)Lkotlin/ranges/IntRange;", "indices", "p", "(Ljava/util/List;)I", "lastIndex", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/collections/CollectionsKt")
@SourceDebugExtension
/* renamed from: kotlin.collections.f */
/* loaded from: classes11.dex */
public class C41063f extends C41062e {
    @NotNull
    /* renamed from: h */
    public static <T> ArrayList<T> m123521h(@NotNull T... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return elements.length == 0 ? new ArrayList<>() : new ArrayList<>(new C41054a(elements, true));
    }

    @NotNull
    /* renamed from: i */
    public static final <T> Collection<T> m123522i(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        return new C41054a(tArr, false);
    }

    /* renamed from: j */
    public static <T> int m123523j(@NotNull List<? extends T> list, int i14, int i15, @NotNull Function1<? super T, Integer> comparison) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(comparison, "comparison");
        m123535v(list.size(), i14, i15);
        int i16 = i15 - 1;
        while (i14 <= i16) {
            int i17 = (i14 + i16) >>> 1;
            int iIntValue = comparison.invoke(list.get(i17)).intValue();
            if (iIntValue < 0) {
                i14 = i17 + 1;
            } else {
                if (iIntValue <= 0) {
                    return i17;
                }
                i16 = i17 - 1;
            }
        }
        return -(i14 + 1);
    }

    /* renamed from: k */
    public static final <T extends Comparable<? super T>> int m123524k(@NotNull List<? extends T> list, T t14, int i14, int i15) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        m123535v(list.size(), i14, i15);
        int i16 = i15 - 1;
        while (i14 <= i16) {
            int i17 = (i14 + i16) >>> 1;
            int iM60631d = C20691b.m60631d(list.get(i17), t14);
            if (iM60631d < 0) {
                i14 = i17 + 1;
            } else {
                if (iM60631d <= 0) {
                    return i17;
                }
                i16 = i17 - 1;
            }
        }
        return -(i14 + 1);
    }

    /* renamed from: l */
    public static /* synthetic */ int m123525l(List list, int i14, int i15, Function1 function1, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = 0;
        }
        if ((i16 & 2) != 0) {
            i15 = list.size();
        }
        return m123523j(list, i14, i15, function1);
    }

    /* renamed from: m */
    public static /* synthetic */ int m123526m(List list, Comparable comparable, int i14, int i15, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i14 = 0;
        }
        if ((i16 & 4) != 0) {
            i15 = list.size();
        }
        return m123524k(list, comparable, i14, i15);
    }

    @NotNull
    /* renamed from: n */
    public static <T> List<T> m123527n() {
        return EmptyList.f160020d;
    }

    @NotNull
    /* renamed from: o */
    public static IntRange m123528o(@NotNull Collection<?> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        return new IntRange(0, collection.size() - 1);
    }

    /* renamed from: p */
    public static <T> int m123529p(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return list.size() - 1;
    }

    @NotNull
    /* renamed from: q */
    public static <T> List<T> m123530q(@NotNull T... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return elements.length > 0 ? ArraysKt___ArraysJvmKt.m123146d(elements) : m123527n();
    }

    @NotNull
    /* renamed from: r */
    public static <T> List<T> m123531r(T t14) {
        return t14 != null ? C41062e.m123518e(t14) : m123527n();
    }

    @NotNull
    /* renamed from: s */
    public static <T> List<T> m123532s(@NotNull T... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return ArraysKt___ArraysKt.m123231T(elements);
    }

    @NotNull
    /* renamed from: t */
    public static <T> List<T> m123533t(@NotNull T... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new C41054a(elements, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: u */
    public static final <T> List<T> m123534u(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int size = list.size();
        return size != 0 ? size != 1 ? list : C41062e.m123518e(list.get(0)) : m123527n();
    }

    /* renamed from: v */
    public static final void m123535v(int i14, int i15, int i16) {
        if (i15 > i16) {
            throw new IllegalArgumentException("fromIndex (" + i15 + ") is greater than toIndex (" + i16 + ").");
        }
        if (i15 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i15 + ") is less than zero.");
        }
        if (i16 <= i14) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i16 + ") is greater than size (" + i14 + ").");
    }

    @SinceKotlin
    @PublishedApi
    /* renamed from: w */
    public static void m123536w() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    @SinceKotlin
    @PublishedApi
    /* renamed from: x */
    public static void m123537x() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
