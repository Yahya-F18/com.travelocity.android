package p794z;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1936r0;
import androidx.compose.foundation.gestures.InterfaceC1951z;
import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.InterfaceC2204q;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p794z.InterfaceC86420k;

/* compiled from: LazyListSnapLayoutInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\u000e\u001a\u00020\r*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\"\u0018\u0010\u0014\u001a\u00020\u0011*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Lz/k;", "snapPosition", "Lz/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/LazyListState;Lz/k;)Lz/j;", "Landroidx/compose/foundation/gestures/z;", "d", "(Landroidx/compose/foundation/lazy/LazyListState;Lz/k;Landroidx/compose/runtime/a;II)Landroidx/compose/foundation/gestures/z;", "Ll2/d;", "", "velocity", "Lz/d;", "b", "(Ll2/d;F)I", "Landroidx/compose/foundation/lazy/q;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/lazy/q;)I", "singleAxisViewportSize", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z.f */
/* loaded from: classes.dex */
public final class C86415f {

    /* compiled from: LazyListSnapLayoutInfoProvider.kt */
    @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"z/f$a", "Lz/j;", "", "velocity", "decayOffset", "b", "(FF)F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)F", "Landroidx/compose/foundation/lazy/q;", "d", "()Landroidx/compose/foundation/lazy/q;", "layoutInfo", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "averageItemSize", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: z.f$a */
    public static final class a implements InterfaceC86419j {

        /* renamed from: a */
        public final /* synthetic */ LazyListState f356612a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC86420k f356613b;

        public a(LazyListState lazyListState, InterfaceC86420k interfaceC86420k) {
            this.f356612a = lazyListState;
            this.f356613b = interfaceC86420k;
        }

        @Override // p794z.InterfaceC86419j
        /* renamed from: a */
        public float mo271167a(float velocity) {
            List<InterfaceC2135l> listMo7673h = m271170d().mo7673h();
            InterfaceC86420k interfaceC86420k = this.f356613b;
            int size = listMo7673h.size();
            float f14 = Float.NEGATIVE_INFINITY;
            float f15 = Float.POSITIVE_INFINITY;
            for (int i14 = 0; i14 < size; i14++) {
                InterfaceC2135l interfaceC2135l = listMo7673h.get(i14);
                float fM271209a = C86421l.m271209a(C86415f.m271165c(m271170d()), m271170d().mo7669d(), m271170d().getAfterContentPadding(), interfaceC2135l.getSize(), interfaceC2135l.getOffset(), interfaceC2135l.getIndex(), interfaceC86420k, m271170d().getTotalItemsCount());
                if (fM271209a <= 0.0f && fM271209a > f14) {
                    f14 = fM271209a;
                }
                if (fM271209a >= 0.0f && fM271209a < f15) {
                    f15 = fM271209a;
                }
            }
            return C86418i.m271201j(C86415f.m271164b(this.f356612a.m7711m(), velocity), f14, f15);
        }

        @Override // p794z.InterfaceC86419j
        /* renamed from: b */
        public float mo271168b(float velocity, float decayOffset) {
            return C41123b.m123968f(Math.abs(decayOffset) - m271169c(), 0.0f) * Math.signum(decayOffset);
        }

        /* renamed from: c */
        public final int m271169c() {
            InterfaceC2204q interfaceC2204qM271170d = m271170d();
            int size = 0;
            if (interfaceC2204qM271170d.mo7673h().isEmpty()) {
                return 0;
            }
            int size2 = interfaceC2204qM271170d.mo7673h().size();
            Iterator<T> it = interfaceC2204qM271170d.mo7673h().iterator();
            while (it.hasNext()) {
                size += ((InterfaceC2135l) it.next()).getSize();
            }
            return size / size2;
        }

        /* renamed from: d */
        public final InterfaceC2204q m271170d() {
            return this.f356612a.m7718t();
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC86419j m271163a(@NotNull LazyListState lazyListState, @NotNull InterfaceC86420k interfaceC86420k) {
        return new a(lazyListState, interfaceC86420k);
    }

    /* renamed from: b */
    public static final int m271164b(@NotNull InterfaceC42755d interfaceC42755d, float f14) {
        return Math.abs(f14) < interfaceC42755d.mo6765w1(C86418i.m271204m()) ? C86413d.INSTANCE.m271158a() : f14 > 0.0f ? C86413d.INSTANCE.m271159b() : C86413d.INSTANCE.m271160c();
    }

    /* renamed from: c */
    public static final int m271165c(@NotNull InterfaceC2204q interfaceC2204q) {
        return interfaceC2204q.getCom.expediagroup.ui.platform.mojo.protocol.model.ListElement.JSON_PROPERTY_ORIENTATION java.lang.String() == EnumC1906c0.Vertical ? C42769r.m134845f(interfaceC2204q.mo7667b()) : C42769r.m134846g(interfaceC2204q.mo7667b());
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC1951z m271166d(@NotNull LazyListState lazyListState, InterfaceC86420k interfaceC86420k, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 2) != 0) {
            interfaceC86420k = InterfaceC86420k.a.f356661a;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-338621290, i14, -1, "androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior (LazyListSnapLayoutInfoProvider.kt:115)");
        }
        boolean z14 = (((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(lazyListState)) || (i14 & 6) == 4;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = m271163a(lazyListState, interfaceC86420k);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC1936r0 interfaceC1936r0M271205n = C86418i.m271205n((InterfaceC86419j) objMo12199O, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC1936r0M271205n;
    }
}
