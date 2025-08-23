package p274h0;

import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import xv3.InterfaceC84103o0;

/* compiled from: PullRefreshState.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a<\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"", "refreshing", "Lkotlin/Function0;", "", "onRefresh", "Ll2/h;", "refreshThreshold", "refreshingOffset", "Lh0/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLkotlin/jvm/functions/Function0;FFLandroidx/compose/runtime/a;II)Lh0/g;", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h0.h */
/* loaded from: classes.dex */
public final class C31132h {

    /* compiled from: PullRefreshState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: h0.h$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C31131g f116644d;

        /* renamed from: e */
        public final /* synthetic */ boolean f116645e;

        /* renamed from: f */
        public final /* synthetic */ Ref.FloatRef f116646f;

        /* renamed from: g */
        public final /* synthetic */ Ref.FloatRef f116647g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C31131g c31131g, boolean z14, Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
            super(0);
            this.f116644d = c31131g;
            this.f116645e = z14;
            this.f116646f = floatRef;
            this.f116647g = floatRef2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f116644d.m92856t(this.f116645e);
            this.f116644d.m92858v(this.f116646f.f160325d);
            this.f116644d.m92857u(this.f116647g.f160325d);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final C31131g m92864a(boolean z14, @NotNull Function0<Unit> function0, float f14, float f15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 4) != 0) {
            f14 = C31126b.f116583a.m92813a();
        }
        if ((i15 & 8) != 0) {
            f15 = C31126b.f116583a.m92814b();
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-174977512, i14, -1, "androidx.compose.material.pullrefresh.rememberPullRefreshState (PullRefreshState.kt:62)");
        }
        if (C42759h.m134761m(f14, C42759h.m134762p(0)) <= 0) {
            throw new IllegalArgumentException("The refresh trigger must be greater than zero!");
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O = c53498u;
        }
        InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(function0, interfaceC3048a, (i14 >> 3) & 14);
        Ref.FloatRef floatRef = new Ref.FloatRef();
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        floatRef.f160325d = interfaceC42755d.mo6765w1(f14);
        floatRef2.f160325d = interfaceC42755d.mo6765w1(f15);
        boolean zMo12268t = interfaceC3048a.mo12268t(coroutineScope);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new C31131g(coroutineScope, interfaceC53426d3M167631r, floatRef2.f160325d, floatRef.f160325d);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        C31131g c31131g = (C31131g) objMo12199O2;
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c31131g) | ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12274v(z14)) || (i14 & 6) == 4) | interfaceC3048a.mo12277w(floatRef.f160325d) | interfaceC3048a.mo12277w(floatRef2.f160325d);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new a(c31131g, z14, floatRef, floatRef2);
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        C90423g0.m167429i((Function0) objMo12199O3, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c31131g;
    }
}
