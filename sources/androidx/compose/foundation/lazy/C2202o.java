package androidx.compose.foundation.lazy;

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

/* compiled from: LazyListItemProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a6\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "state", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/x;", "", "Lkotlin/ExtensionFunctionType;", "content", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function0;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.o */
/* loaded from: classes.dex */
public final class C2202o {

    /* compiled from: LazyListItemProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/lazy/k;", "g", "()Landroidx/compose/foundation/lazy/k;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.o$b */
    public static final class b extends Lambda implements Function0<C2134k> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<Function1<InterfaceC2252x, Unit>> f11013d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends Function1<? super InterfaceC2252x, Unit>> interfaceC53426d3) {
            super(0);
            this.f11013d = interfaceC53426d3;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C2134k invoke() {
            return new C2134k(this.f11013d.getValue());
        }
    }

    /* compiled from: LazyListItemProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/lazy/n;", "g", "()Landroidx/compose/foundation/lazy/n;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.o$c */
    public static final class c extends Lambda implements Function0<C2201n> {
        final /* synthetic */ LazyListState $state;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<C2134k> f11014d;

        /* renamed from: e */
        public final /* synthetic */ C2083d f11015e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC53426d3<C2134k> interfaceC53426d3, LazyListState lazyListState, C2083d c2083d) {
            super(0);
            this.f11014d = interfaceC53426d3;
            this.$state = lazyListState;
            this.f11015e = c2083d;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C2201n invoke() {
            C2134k value = this.f11014d.getValue();
            return new C2201n(this.$state, value, this.f11015e, new C2178o0(this.$state.m7720v(), value));
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Function0<InterfaceC2200m> m8229a(@NotNull LazyListState lazyListState, @NotNull Function1<? super InterfaceC2252x, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-343736148, i14, -1, "androidx.compose.foundation.lazy.rememberLazyListItemProviderLambda (LazyListItemProvider.kt:43)");
        }
        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(function1, interfaceC3048a, (i14 >> 3) & 14);
        boolean z14 = (((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(lazyListState)) || (i14 & 6) == 4;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new PropertyReference0Impl(C53493s2.m167618e(C53493s2.m167630q(), new c(C53493s2.m167618e(C53493s2.m167630q(), new b(interfaceC53426d3M167631r)), lazyListState, new C2083d()))) { // from class: androidx.compose.foundation.lazy.o.a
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
