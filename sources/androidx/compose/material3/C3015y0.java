package androidx.compose.material3;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.p019ui.input.nestedscroll.C3266f;
import androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p396l2.C42759h;
import p396l2.C42776y;
import p396l2.InterfaceC42755d;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;

/* compiled from: SheetDefaults.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aB\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001aC\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/material3/z0;", "sheetState", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "velocity", "", "onFling", "Landroidx/compose/ui/input/nestedscroll/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material3/z0;Landroidx/compose/foundation/gestures/c0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/input/nestedscroll/a;", "", "skipPartiallyExpanded", "Landroidx/compose/material3/a1;", "confirmValueChange", "initialValue", "skipHiddenState", "d", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/material3/a1;ZLandroidx/compose/runtime/a;II)Landroidx/compose/material3/z0;", "Ll2/h;", "F", "DragHandleVerticalPadding", "Lv/i;", "b", "Lv/i;", "BottomSheetAnimationSpec", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.y0 */
/* loaded from: classes.dex */
public final class C3015y0 {

    /* renamed from: a */
    public static final float f17540a = C42759h.m134762p(22);

    /* renamed from: b */
    @NotNull
    public static final InterfaceC76910i<Float> f17541b = C76914j.m240974n(300, 0, C76927m0.m241042d(), 2, null);

    /* compiled from: SheetDefaults.kt */
    @Metadata(m122959d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002*\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\bJ\"\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0016\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, m122960d2 = {"androidx/compose/material3/y0$a", "Landroidx/compose/ui/input/nestedscroll/a;", "", "Ld1/g;", "b", "(F)J", "Ll2/y;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "available", "Landroidx/compose/ui/input/nestedscroll/f;", "source", "onPreScroll-OzD1aCk", "(JI)J", "onPreScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPostScroll", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreFling", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.y0$a */
    public static final class a implements InterfaceC3261a {

        /* renamed from: d */
        public final /* synthetic */ C3017z0 f17542d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Float, Unit> f17543e;

        /* renamed from: f */
        public final /* synthetic */ EnumC1906c0 f17544f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C3017z0 c3017z0, Function1<? super Float, Unit> function1, EnumC1906c0 enumC1906c0) {
            this.f17542d = c3017z0;
            this.f17543e = function1;
            this.f17544f = enumC1906c0;
        }

        @JvmName
        /* renamed from: a */
        private final float m12121a(long j14) {
            return this.f17544f == EnumC1906c0.Horizontal ? C21061g.m61896m(j14) : C21061g.m61897n(j14);
        }

        /* renamed from: b */
        private final long m12122b(float f14) {
            EnumC1906c0 enumC1906c0 = this.f17544f;
            float f15 = enumC1906c0 == EnumC1906c0.Horizontal ? f14 : 0.0f;
            if (enumC1906c0 != EnumC1906c0.Vertical) {
                f14 = 0.0f;
            }
            return C21062h.m61909a(f15, f14);
        }

        @JvmName
        /* renamed from: c */
        private final float m12123c(long j14) {
            return this.f17544f == EnumC1906c0.Horizontal ? C42776y.m134900h(j14) : C42776y.m134901i(j14);
        }

        @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
        /* renamed from: onPostFling-RZ2iAVY */
        public Object mo279717onPostFlingRZ2iAVY(long j14, long j15, @NotNull Continuation<? super C42776y> continuation) {
            this.f17543e.invoke(Boxing.m123671c(m12123c(j15)));
            return C42776y.m134894b(j15);
        }

        @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
        /* renamed from: onPostScroll-DzOQY0M */
        public long mo279718onPostScrollDzOQY0M(long consumed, long available, int source) {
            return C3266f.m13866f(source, C3266f.INSTANCE.m13870d()) ? m12122b(this.f17542d.m12137d().m11829n(m12121a(available))) : C21061g.INSTANCE.m61908c();
        }

        @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
        /* renamed from: onPreFling-QWom1Mo */
        public Object mo279761onPreFlingQWom1Mo(long j14, @NotNull Continuation<? super C42776y> continuation) {
            float fM12123c = m12123c(j14);
            float fM12146m = this.f17542d.m12146m();
            float fMo11854d = this.f17542d.m12137d().m11830o().mo11854d();
            if (fM12123c >= 0.0f || fM12146m <= fMo11854d) {
                j14 = C42776y.INSTANCE.m134908a();
            } else {
                this.f17543e.invoke(Boxing.m123671c(fM12123c));
            }
            return C42776y.m134894b(j14);
        }

        @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
        /* renamed from: onPreScroll-OzD1aCk */
        public long mo279749onPreScrollOzD1aCk(long available, int source) {
            float fM12121a = m12121a(available);
            return (fM12121a >= 0.0f || !C3266f.m13866f(source, C3266f.INSTANCE.m13870d())) ? C21061g.INSTANCE.m61908c() : m12122b(this.f17542d.m12137d().m11829n(fM12121a));
        }
    }

    /* compiled from: SheetDefaults.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.y0$b */
    public static final class b extends Lambda implements Function1<EnumC2923a1, Boolean> {

        /* renamed from: d */
        public static final b f17545d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull EnumC2923a1 enumC2923a1) {
            return Boolean.TRUE;
        }
    }

    /* compiled from: SheetDefaults.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/material3/z0;", "g", "()Landroidx/compose/material3/z0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.y0$c */
    public static final class c extends Lambda implements Function0<C3017z0> {

        /* renamed from: d */
        public final /* synthetic */ boolean f17546d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC42755d f17547e;

        /* renamed from: f */
        public final /* synthetic */ EnumC2923a1 f17548f;

        /* renamed from: g */
        public final /* synthetic */ Function1<EnumC2923a1, Boolean> f17549g;

        /* renamed from: h */
        public final /* synthetic */ boolean f17550h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(boolean z14, InterfaceC42755d interfaceC42755d, EnumC2923a1 enumC2923a1, Function1<? super EnumC2923a1, Boolean> function1, boolean z15) {
            super(0);
            this.f17546d = z14;
            this.f17547e = interfaceC42755d;
            this.f17548f = enumC2923a1;
            this.f17549g = function1;
            this.f17550h = z15;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C3017z0 invoke() {
            return new C3017z0(this.f17546d, this.f17547e, this.f17548f, this.f17549g, this.f17550h);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC3261a m12117a(@NotNull C3017z0 c3017z0, @NotNull EnumC1906c0 enumC1906c0, @NotNull Function1<? super Float, Unit> function1) {
        return new a(c3017z0, function1, enumC1906c0);
    }

    @NotNull
    /* renamed from: d */
    public static final C3017z0 m12120d(boolean z14, Function1<? super EnumC2923a1, Boolean> function1, EnumC2923a1 enumC2923a1, boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        boolean z16 = (i15 & 1) != 0 ? false : z14;
        if ((i15 & 2) != 0) {
            function1 = b.f17545d;
        }
        Function1<? super EnumC2923a1, Boolean> function12 = function1;
        EnumC2923a1 enumC2923a12 = (i15 & 4) != 0 ? EnumC2923a1.Hidden : enumC2923a1;
        boolean z17 = (i15 & 8) != 0 ? false : z15;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1032784200, i14, -1, "androidx.compose.material3.rememberSheetState (SheetDefaults.kt:407)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        Object[] objArr = {Boolean.valueOf(z16), function12, Boolean.valueOf(z17)};
        InterfaceC81233k<C3017z0, EnumC2923a1> interfaceC81233kM12149a = C3017z0.f17558d.m12149a(z16, function12, interfaceC42755d, z17);
        boolean zMo12268t = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12274v(z16)) || (i14 & 6) == 4) | interfaceC3048a.mo12268t(interfaceC42755d) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(enumC2923a12)) || (i14 & 384) == 256) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(function12)) || (i14 & 48) == 32) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12274v(z17)) || (i14 & 3072) == 2048);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            Object cVar = new c(z16, interfaceC42755d, enumC2923a12, function12, z17);
            interfaceC3048a.mo12187I(cVar);
            objMo12199O = cVar;
        }
        C3017z0 c3017z0 = (C3017z0) C81225c.m256795d(objArr, interfaceC81233kM12149a, null, (Function0) objMo12199O, interfaceC3048a, 0, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c3017z0;
    }
}
