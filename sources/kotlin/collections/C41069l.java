package kotlin.collections;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReversedViews.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0002\u001a\u001f\u0010\u0003\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0004\u001a#\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\nH\u0007¢\u0006\u0004\b\u000b\u0010\t¨\u0006\f"}, m122960d2 = {"", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Y", "(Ljava/util/List;I)I", "a0", "Z", "T", "W", "(Ljava/util/List;)Ljava/util/List;", "", "X", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/collections/CollectionsKt")
/* renamed from: kotlin.collections.l */
/* loaded from: classes11.dex */
public class C41069l extends C41068k {
    @NotNull
    /* renamed from: W */
    public static <T> List<T> m123562W(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return new ReversedListReadOnly(list);
    }

    @JvmName
    @NotNull
    /* renamed from: X */
    public static <T> List<T> m123563X(@NotNull List<T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return new ReversedList(list);
    }

    /* renamed from: Y */
    public static final int m123564Y(List<?> list, int i14) {
        if (i14 >= 0 && i14 <= C41063f.m123529p(list)) {
            return C41063f.m123529p(list) - i14;
        }
        throw new IndexOutOfBoundsException("Element index " + i14 + " must be in range [" + new IntRange(0, C41063f.m123529p(list)) + "].");
    }

    /* renamed from: Z */
    public static final int m123565Z(List<?> list, int i14) {
        return C41063f.m123529p(list) - i14;
    }

    /* renamed from: a0 */
    public static final int m123566a0(List<?> list, int i14) {
        if (i14 >= 0 && i14 <= list.size()) {
            return list.size() - i14;
        }
        throw new IndexOutOfBoundsException("Position index " + i14 + " must be in range [" + new IntRange(0, list.size()) + "].");
    }
}
