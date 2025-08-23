package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;

/* compiled from: LazyStaggeredGridState.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "initialFirstVisibleItemIndex", "initialFirstVisibleItemScrollOffset", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILandroidx/compose/runtime/a;II)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.e0 */
/* loaded from: classes.dex */
public final class C2223e0 {

    /* compiled from: LazyStaggeredGridState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "g", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.e0$a */
    public static final class a extends Lambda implements Function0<LazyStaggeredGridState> {

        /* renamed from: d */
        public final /* synthetic */ int f11135d;

        /* renamed from: e */
        public final /* synthetic */ int f11136e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, int i15) {
            super(0);
            this.f11135d = i14;
            this.f11136e = i15;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final LazyStaggeredGridState invoke() {
            return new LazyStaggeredGridState(this.f11135d, this.f11136e);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final LazyStaggeredGridState m8303a(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16, int i17) {
        if ((i17 & 1) != 0) {
            i14 = 0;
        }
        if ((i17 & 2) != 0) {
            i15 = 0;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(161145796, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState (LazyStaggeredGridState.kt:73)");
        }
        Object[] objArr = new Object[0];
        InterfaceC81233k<LazyStaggeredGridState, Object> interfaceC81233kM8290a = LazyStaggeredGridState.INSTANCE.m8290a();
        boolean z14 = ((((i16 & 14) ^ 6) > 4 && interfaceC3048a.mo12283y(i14)) || (i16 & 6) == 4) | ((((i16 & 112) ^ 48) > 32 && interfaceC3048a.mo12283y(i15)) || (i16 & 48) == 32);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(i14, i15);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        LazyStaggeredGridState lazyStaggeredGridState = (LazyStaggeredGridState) C81225c.m256795d(objArr, interfaceC81233kM8290a, null, (Function0) objMo12199O, interfaceC3048a, 0, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return lazyStaggeredGridState;
    }
}
