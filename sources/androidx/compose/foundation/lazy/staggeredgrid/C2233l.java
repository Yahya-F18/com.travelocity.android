package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.C2178o0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyStaggeredGridItemProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a6\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "state", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/staggeredgrid/y;", "", "Lkotlin/ExtensionFunctionType;", "content", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/staggeredgrid/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function0;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.l */
/* loaded from: classes.dex */
public final class C2233l {

    /* compiled from: LazyStaggeredGridItemProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/h;", "g", "()Landroidx/compose/foundation/lazy/staggeredgrid/h;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.l$b */
    public static final class b extends Lambda implements Function0<C2228h> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<Function1<InterfaceC2246y, Unit>> f11171d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends Function1<? super InterfaceC2246y, Unit>> interfaceC53426d3) {
            super(0);
            this.f11171d = interfaceC53426d3;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C2228h invoke() {
            return new C2228h(this.f11171d.getValue());
        }
    }

    /* compiled from: LazyStaggeredGridItemProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/k;", "g", "()Landroidx/compose/foundation/lazy/staggeredgrid/k;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.l$c */
    public static final class c extends Lambda implements Function0<C2232k> {
        final /* synthetic */ LazyStaggeredGridState $state;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<C2228h> f11172d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC53426d3<C2228h> interfaceC53426d3, LazyStaggeredGridState lazyStaggeredGridState) {
            super(0);
            this.f11172d = interfaceC53426d3;
            this.$state = lazyStaggeredGridState;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C2232k invoke() {
            C2228h value = this.f11172d.getValue();
            return new C2232k(this.$state, value, new C2178o0(this.$state.m8282u(), value));
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Function0<InterfaceC2231j> m8323a(@NotNull LazyStaggeredGridState lazyStaggeredGridState, @NotNull Function1<? super InterfaceC2246y, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(690901732, i14, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberStaggeredGridItemProviderLambda (LazyStaggeredGridItemProvider.kt:40)");
        }
        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(function1, interfaceC3048a, (i14 >> 3) & 14);
        boolean zMo12268t = interfaceC3048a.mo12268t(lazyStaggeredGridState);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new PropertyReference0Impl(C53493s2.m167618e(C53493s2.m167630q(), new c(C53493s2.m167618e(C53493s2.m167630q(), new b(interfaceC53426d3M167631r)), lazyStaggeredGridState))) { // from class: androidx.compose.foundation.lazy.staggeredgrid.l.a
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InterfaceC53426d3) this.receiver).getValue();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        KProperty0 kProperty0 = (KProperty0) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return kProperty0;
    }
}
