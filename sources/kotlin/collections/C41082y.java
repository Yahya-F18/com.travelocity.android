package kotlin.collections;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Sets.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0006\u001a.\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a4\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a.\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\t\u0010\u0004\u001a4\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\u0002¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, m122960d2 = {"T", "", ModuleResponse.JSON_PROPERTY_ELEMENT, "l", "(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;", "", "elements", "k", "(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;", "n", "m", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/collections/SetsKt")
@SourceDebugExtension
/* renamed from: kotlin.collections.y */
/* loaded from: classes11.dex */
public class C41082y extends C41081x {
    @NotNull
    /* renamed from: k */
    public static <T> Set<T> m123635k(@NotNull Set<? extends T> set, @NotNull Iterable<? extends T> elements) {
        Intrinsics.checkNotNullParameter(set, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Collection<?> collectionM123546G = C41068k.m123546G(elements);
        if (collectionM123546G.isEmpty()) {
            return CollectionsKt___CollectionsKt.m123362v1(set);
        }
        if (!(collectionM123546G instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionM123546G);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (T t14 : set) {
            if (!collectionM123546G.contains(t14)) {
                linkedHashSet2.add(t14);
            }
        }
        return linkedHashSet2;
    }

    @NotNull
    /* renamed from: l */
    public static <T> Set<T> m123636l(@NotNull Set<? extends T> set, T t14) {
        Intrinsics.checkNotNullParameter(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(C41076s.m123583e(set.size()));
        boolean z14 = false;
        for (T t15 : set) {
            boolean z15 = true;
            if (!z14 && Intrinsics.m123810e(t15, t14)) {
                z14 = true;
                z15 = false;
            }
            if (z15) {
                linkedHashSet.add(t15);
            }
        }
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: m */
    public static <T> Set<T> m123637m(@NotNull Set<? extends T> set, @NotNull Iterable<? extends T> elements) {
        int size;
        Intrinsics.checkNotNullParameter(set, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Integer numM123541z = C41064g.m123541z(elements);
        if (numM123541z != null) {
            size = set.size() + numM123541z.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(C41076s.m123583e(size));
        linkedHashSet.addAll(set);
        C41068k.m123544E(linkedHashSet, elements);
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: n */
    public static <T> Set<T> m123638n(@NotNull Set<? extends T> set, T t14) {
        Intrinsics.checkNotNullParameter(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(C41076s.m123583e(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(t14);
        return linkedHashSet;
    }
}
