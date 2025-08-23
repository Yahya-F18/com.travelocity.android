package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.C2158e0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyLayoutBeyondBoundsState.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/s;", "Landroidx/compose/foundation/lazy/layout/e0;", "pinnedItemList", "Landroidx/compose/foundation/lazy/layout/i;", "beyondBoundsInfo", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/layout/s;Landroidx/compose/foundation/lazy/layout/e0;Landroidx/compose/foundation/lazy/layout/i;)Ljava/util/List;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.l */
/* loaded from: classes.dex */
public final class C2171l {
    @NotNull
    /* renamed from: a */
    public static final List<Integer> m8106a(@NotNull InterfaceC2185s interfaceC2185s, @NotNull C2158e0 c2158e0, @NotNull C2165i c2165i) {
        if (!c2165i.m8075d() && c2158e0.isEmpty()) {
            return C41063f.m123527n();
        }
        ArrayList arrayList = new ArrayList();
        IntRange intRange = c2165i.m8075d() ? new IntRange(c2165i.m8074c(), Math.min(c2165i.m8073b(), interfaceC2185s.getItemCount() - 1)) : IntRange.INSTANCE.m123940a();
        int size = c2158e0.size();
        for (int i14 = 0; i14 < size; i14++) {
            C2158e0.a aVar = c2158e0.get(i14);
            int iM8207a = C2187t.m8207a(interfaceC2185s, aVar.getKey(), aVar.getIndex());
            int first = intRange.getFirst();
            if ((iM8207a > intRange.getLast() || first > iM8207a) && iM8207a >= 0 && iM8207a < interfaceC2185s.getItemCount()) {
                arrayList.add(Integer.valueOf(iM8207a));
            }
        }
        int first2 = intRange.getFirst();
        int last = intRange.getLast();
        if (first2 <= last) {
            while (true) {
                arrayList.add(Integer.valueOf(first2));
                if (first2 == last) {
                    break;
                }
                first2++;
            }
        }
        return arrayList;
    }
}
