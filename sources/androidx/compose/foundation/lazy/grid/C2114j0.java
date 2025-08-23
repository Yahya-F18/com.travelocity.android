package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.lazy.layout.C2166i0;
import androidx.compose.foundation.lazy.layout.InterfaceC2164h0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p659v1.C77017b;

/* compiled from: LazySemantics.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState;", "state", "", "reverseScrolling", "Landroidx/compose/foundation/lazy/layout/h0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/LazyGridState;ZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/lazy/layout/h0;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.grid.j0 */
/* loaded from: classes.dex */
public final class C2114j0 {

    /* compiled from: LazySemantics.kt */
    @Metadata(m122959d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0012\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, m122960d2 = {"androidx/compose/foundation/lazy/grid/j0$a", "Landroidx/compose/foundation/lazy/layout/h0;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "b", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv1/b;", "e", "()Lv1/b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "scrollOffset", "d", "maxScrollOffset", "getViewport", "()I", "viewport", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "contentPadding", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.grid.j0$a */
    public static final class a implements InterfaceC2164h0 {
        final /* synthetic */ LazyGridState $state;

        public a(LazyGridState lazyGridState) {
            this.$state = lazyGridState;
        }

        @Override // androidx.compose.foundation.lazy.layout.InterfaceC2164h0
        /* renamed from: a */
        public int mo7757a() {
            return this.$state.m7792p().mo7912d() + this.$state.m7792p().getAfterContentPadding();
        }

        @Override // androidx.compose.foundation.lazy.layout.InterfaceC2164h0
        /* renamed from: b */
        public Object mo7758b(int i14, @NotNull Continuation<? super Unit> continuation) {
            Object objM7770D = LazyGridState.m7770D(this.$state, i14, 0, continuation, 2, null);
            return objM7770D == C23268a.m68194g() ? objM7770D : Unit.f159932a;
        }

        @Override // androidx.compose.foundation.lazy.layout.InterfaceC2164h0
        /* renamed from: c */
        public float mo7759c() {
            return C2166i0.m8080b(this.$state.m7788l(), this.$state.m7789m());
        }

        @Override // androidx.compose.foundation.lazy.layout.InterfaceC2164h0
        /* renamed from: d */
        public float mo7760d() {
            return C2166i0.m8079a(this.$state.m7788l(), this.$state.m7789m(), this.$state.getCanScrollForward());
        }

        @Override // androidx.compose.foundation.lazy.layout.InterfaceC2164h0
        @NotNull
        /* renamed from: e */
        public C77017b mo7761e() {
            return new C77017b(-1, -1);
        }

        @Override // androidx.compose.foundation.lazy.layout.InterfaceC2164h0
        public int getViewport() {
            return this.$state.m7792p().getCom.expediagroup.ui.platform.mojo.protocol.model.ListElement.JSON_PROPERTY_ORIENTATION java.lang.String() == EnumC1906c0.Vertical ? C42769r.m134845f(this.$state.m7792p().mo7910b()) : C42769r.m134846g(this.$state.m7792p().mo7910b());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC2164h0 m7885a(@NotNull LazyGridState lazyGridState, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1247008005, i14, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridSemanticState (LazySemantics.kt:33)");
        }
        boolean z15 = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(lazyGridState)) || (i14 & 6) == 4) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12274v(z14)) || (i14 & 48) == 32);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(lazyGridState);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        a aVar = (a) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return aVar;
    }
}
