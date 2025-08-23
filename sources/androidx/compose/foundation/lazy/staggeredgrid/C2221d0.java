package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.InterfaceC2153c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyStaggeredGridSpan.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/d0;", "", "Landroidx/compose/foundation/lazy/layout/c;", "Landroidx/compose/foundation/lazy/staggeredgrid/g;", "intervals", "<init>", "(Landroidx/compose/foundation/lazy/layout/c;)V", "", "itemIndex", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Z", "Landroidx/compose/foundation/lazy/layout/c;", "getIntervals", "()Landroidx/compose/foundation/lazy/layout/c;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.d0 */
/* loaded from: classes.dex */
public final class C2221d0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2153c<C2226g> intervals;

    public C2221d0(@NotNull InterfaceC2153c<C2226g> interfaceC2153c) {
        this.intervals = interfaceC2153c;
    }

    /* renamed from: a */
    public final boolean m8300a(int itemIndex) {
        if (itemIndex >= 0 && itemIndex < this.intervals.getSize()) {
            InterfaceC2153c.a<C2226g> aVar = this.intervals.get(itemIndex);
            Function1<Integer, C2229h0> function1M8311b = aVar.m8020c().m8311b();
            int startIndex = itemIndex - aVar.getStartIndex();
            if (function1M8311b != null && function1M8311b.invoke(Integer.valueOf(startIndex)) == C2229h0.INSTANCE.m8317a()) {
                return true;
            }
        }
        return false;
    }
}
