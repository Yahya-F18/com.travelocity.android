package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1916h0;
import androidx.compose.foundation.lazy.layout.InterfaceC2161g;
import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import kotlin.C76954t1;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;
import p794z.InterfaceC86420k;
import xv3.C84107p0;

/* compiled from: PagerState.kt */
@Metadata(m122959d1 = {"\u0000c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\u0005*\u0001*\u001a1\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0014\u0010\n\u001a\u00020\t*\u00020\u0006H\u0080@¢\u0006\u0004\b\n\u0010\u000b\u001a\u0014\u0010\f\u001a\u00020\t*\u00020\u0006H\u0080@¢\u0006\u0004\b\f\u0010\u000b\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0012\u001a\u00020\u000e*\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001aQ\u0010\u001d\u001a\u00020\t*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00022\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00172\u001d\u0010\u001c\u001a\u0019\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\u0019¢\u0006\u0002\b\u001bH\u0082@¢\u0006\u0004\b\u001d\u0010\u001e\"\u001a\u0010$\u001a\u00020\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u001a\u0010)\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, m122960d2 = {"", "initialPage", "", "initialPageOffsetFraction", "Lkotlin/Function0;", "pageCount", "Landroidx/compose/foundation/pager/PagerState;", "k", "(IFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)Landroidx/compose/foundation/pager/PagerState;", "", "e", "(Landroidx/compose/foundation/pager/PagerState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/pager/m;", "", "g", "(Landroidx/compose/foundation/pager/m;I)J", "Landroidx/compose/foundation/pager/t;", "h", "(Landroidx/compose/foundation/pager/t;I)J", "Landroidx/compose/foundation/lazy/layout/g;", "targetPage", "targetPageOffsetToSnappedPosition", "Lv/i;", "animationSpec", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/h0;", "Lkotlin/ExtensionFunctionType;", "updateTargetPage", "d", "(Landroidx/compose/foundation/lazy/layout/g;IFLv/i;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "i", "()F", "DefaultPositionThreshold", "b", "Landroidx/compose/foundation/pager/t;", "j", "()Landroidx/compose/foundation/pager/t;", "EmptyLayoutInfo", "androidx/compose/foundation/pager/a0$b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/pager/a0$b;", "UnitDensity", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.pager.a0 */
/* loaded from: classes.dex */
public final class C2275a0 {

    /* renamed from: a */
    public static final float f11399a = C42759h.m134762p(56);

    /* renamed from: b */
    @NotNull
    public static final C2295t f11400b = new C2295t(C41063f.m123527n(), 0, 0, 0, EnumC1906c0.Horizontal, 0, 0, false, 0, null, null, 0.0f, 0, false, InterfaceC86420k.b.f356662a, new a(), false, null, null, C84107p0.m264714a(EmptyCoroutineContext.f160155d), 393216, null);

    /* renamed from: c */
    @NotNull
    public static final b f11401c = new b();

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, m122960d2 = {"androidx/compose/foundation/pager/a0$b", "Ll2/d;", "", "d", "F", "getDensity", "()F", "density", "e", "t1", "fontScale", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.pager.a0$b */
    public static final class b implements InterfaceC42755d {

        /* renamed from: d, reason: from kotlin metadata */
        public final float density = 1.0f;

        /* renamed from: e, reason: from kotlin metadata */
        public final float fontScale = 1.0f;

        @Override // p396l2.InterfaceC42755d
        public float getDensity() {
            return this.density;
        }

        @Override // p396l2.InterfaceC42763l
        /* renamed from: t1, reason: from getter */
        public float getFontScale() {
            return this.fontScale;
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/h0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/h0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2", m123675f = "PagerState.kt", m123676l = {953}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.pager.a0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC1916h0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f11407d;

        /* renamed from: e */
        public /* synthetic */ Object f11408e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC1916h0, Integer, Unit> f11409f;

        /* renamed from: g */
        public final /* synthetic */ int f11410g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC2161g f11411h;

        /* renamed from: i */
        public final /* synthetic */ float f11412i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC76910i<Float> f11413j;

        /* compiled from: PagerState.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "currentValue", "<anonymous parameter 1>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.pager.a0$c$a */
        public static final class a extends Lambda implements Function2<Float, Float, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Ref.FloatRef f11414d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC1916h0 f11415e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.FloatRef floatRef, InterfaceC1916h0 interfaceC1916h0) {
                super(2);
                this.f11414d = floatRef;
                this.f11415e = interfaceC1916h0;
            }

            /* renamed from: a */
            public final void m8534a(float f14, float f15) {
                this.f11414d.f160325d += this.f11415e.mo6809a(f14 - this.f11414d.f160325d);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Float f14, Float f15) {
                m8534a(f14.floatValue(), f15.floatValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super InterfaceC1916h0, ? super Integer, Unit> function2, int i14, InterfaceC2161g interfaceC2161g, float f14, InterfaceC76910i<Float> interfaceC76910i, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f11409f = function2;
            this.f11410g = i14;
            this.f11411h = interfaceC2161g;
            this.f11412i = f14;
            this.f11413j = interfaceC76910i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c cVar = new c(this.f11409f, this.f11410g, this.f11411h, this.f11412i, this.f11413j, continuation);
            cVar.f11408e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f11407d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC1916h0 interfaceC1916h0 = (InterfaceC1916h0) this.f11408e;
                this.f11409f.invoke(interfaceC1916h0, Boxing.m123672d(this.f11410g));
                boolean z14 = this.f11410g > this.f11411h.mo7762a();
                int iMo7764c = (this.f11411h.mo7764c() - this.f11411h.mo7762a()) + 1;
                if (((z14 && this.f11410g > this.f11411h.mo7764c()) || (!z14 && this.f11410g < this.f11411h.mo7762a())) && Math.abs(this.f11410g - this.f11411h.mo7762a()) >= 3) {
                    this.f11411h.mo7763b(interfaceC1916h0, z14 ? C41123b.m123969g(this.f11410g - iMo7764c, this.f11411h.mo7762a()) : C41123b.m123974l(this.f11410g + iMo7764c, this.f11411h.mo7762a()), 0);
                }
                float fMo7765d = this.f11411h.mo7765d(this.f11410g) + this.f11412i;
                Ref.FloatRef floatRef = new Ref.FloatRef();
                InterfaceC76910i<Float> interfaceC76910i = this.f11413j;
                a aVar = new a(floatRef, interfaceC1916h0);
                this.f11407d = 1;
                if (C76954t1.m241108e(0.0f, fMo7765d, 0.0f, interfaceC76910i, aVar, this, 4, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1916h0 interfaceC1916h0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC1916h0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/pager/b;", "g", "()Landroidx/compose/foundation/pager/b;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.a0$d */
    public static final class d extends Lambda implements Function0<C2276b> {

        /* renamed from: d */
        public final /* synthetic */ int f11416d;

        /* renamed from: e */
        public final /* synthetic */ float f11417e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Integer> f11418f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i14, float f14, Function0<Integer> function0) {
            super(0);
            this.f11416d = i14;
            this.f11417e = f14;
            this.f11418f = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C2276b invoke() {
            return new C2276b(this.f11416d, this.f11417e, this.f11418f);
        }
    }

    /* renamed from: d */
    public static final Object m8525d(InterfaceC2161g interfaceC2161g, int i14, float f14, InterfaceC76910i<Float> interfaceC76910i, Function2<? super InterfaceC1916h0, ? super Integer, Unit> function2, Continuation<? super Unit> continuation) {
        Object objMo7766e = interfaceC2161g.mo7766e(new c(function2, i14, interfaceC2161g, f14, interfaceC76910i, null), continuation);
        return objMo7766e == C23268a.m68194g() ? objMo7766e : Unit.f159932a;
    }

    /* renamed from: e */
    public static final Object m8526e(@NotNull PagerState pagerState, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        if (pagerState.getCurrentPage() + 1 >= pagerState.getPageCount()) {
            return Unit.f159932a;
        }
        Object objAnimateScrollToPage$default = PagerState.animateScrollToPage$default(pagerState, pagerState.getCurrentPage() + 1, 0.0f, null, continuation, 6, null);
        return objAnimateScrollToPage$default == C23268a.m68194g() ? objAnimateScrollToPage$default : Unit.f159932a;
    }

    /* renamed from: f */
    public static final Object m8527f(@NotNull PagerState pagerState, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        if (pagerState.getCurrentPage() - 1 < 0) {
            return Unit.f159932a;
        }
        Object objAnimateScrollToPage$default = PagerState.animateScrollToPage$default(pagerState, pagerState.getCurrentPage() - 1, 0.0f, null, continuation, 6, null);
        return objAnimateScrollToPage$default == C23268a.m68194g() ? objAnimateScrollToPage$default : Unit.f159932a;
    }

    /* renamed from: g */
    public static final long m8528g(@NotNull InterfaceC2288m interfaceC2288m, int i14) {
        long pageSpacing = (i14 * (interfaceC2288m.getPageSpacing() + interfaceC2288m.getPageSize())) + interfaceC2288m.mo8577d() + interfaceC2288m.getAfterContentPadding();
        int iM134846g = interfaceC2288m.getCom.expediagroup.ui.platform.mojo.protocol.model.ListElement.JSON_PROPERTY_ORIENTATION java.lang.String() == EnumC1906c0.Horizontal ? C42769r.m134846g(interfaceC2288m.mo8575b()) : C42769r.m134845f(interfaceC2288m.mo8575b());
        return C41123b.m123970h(pageSpacing - (iM134846g - C41123b.m123979q(interfaceC2288m.getSnapPosition().mo198563a(iM134846g, interfaceC2288m.getPageSize(), interfaceC2288m.mo8577d(), interfaceC2288m.getAfterContentPadding(), i14 - 1, i14), 0, iM134846g)), 0L);
    }

    /* renamed from: h */
    public static final long m8529h(C2295t c2295t, int i14) {
        int iM134846g = c2295t.getCom.expediagroup.ui.platform.mojo.protocol.model.ListElement.JSON_PROPERTY_ORIENTATION java.lang.String() == EnumC1906c0.Horizontal ? C42769r.m134846g(c2295t.mo8575b()) : C42769r.m134845f(c2295t.mo8575b());
        return C41123b.m123979q(c2295t.getSnapPosition().mo198563a(iM134846g, c2295t.getPageSize(), c2295t.mo8577d(), c2295t.getAfterContentPadding(), 0, i14), 0, iM134846g);
    }

    /* renamed from: i */
    public static final float m8530i() {
        return f11399a;
    }

    @NotNull
    /* renamed from: j */
    public static final C2295t m8531j() {
        return f11400b;
    }

    @NotNull
    /* renamed from: k */
    public static final PagerState m8532k(int i14, float f14, @NotNull Function0<Integer> function0, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        if ((i16 & 1) != 0) {
            i14 = 0;
        }
        if ((i16 & 2) != 0) {
            f14 = 0.0f;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1210768637, i15, -1, "androidx.compose.foundation.pager.rememberPagerState (PagerState.kt:86)");
        }
        Object[] objArr = new Object[0];
        InterfaceC81233k<C2276b, ?> interfaceC81233kM8541a = C2276b.INSTANCE.m8541a();
        boolean z14 = ((((i15 & 14) ^ 6) > 4 && interfaceC3048a.mo12283y(i14)) || (i15 & 6) == 4) | ((((i15 & 112) ^ 48) > 32 && interfaceC3048a.mo12277w(f14)) || (i15 & 48) == 32) | ((((i15 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function0)) || (i15 & 384) == 256);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new d(i14, f14, function0);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C2276b c2276b = (C2276b) C81225c.m256795d(objArr, interfaceC81233kM8541a, null, (Function0) objMo12199O, interfaceC3048a, 0, 4);
        c2276b.m8537c().setValue(function0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2276b;
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR,\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"androidx/compose/foundation/pager/a0$a", "Landroidx/compose/ui/layout/l0;", "", "x", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getWidth", "()I", OTUXParamsKeys.OT_UX_WIDTH, "b", "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "", "Landroidx/compose/ui/layout/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Map;", Defaults.ABLY_VERSION_PARAM, "()Ljava/util/Map;", "getAlignmentLines$annotations", "alignmentLines", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.pager.a0$a */
    public static final class a implements InterfaceC3324l0 {

        /* renamed from: a, reason: from kotlin metadata */
        public final int width;

        /* renamed from: b, reason: from kotlin metadata */
        public final int height;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Map<AbstractC3290a, Integer> alignmentLines = C41077t.m123590j();

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        public int getHeight() {
            return this.height;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: getWidth, reason: from getter */
        public int getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() {
            return this.width;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        @NotNull
        /* renamed from: v */
        public Map<AbstractC3290a, Integer> mo7684v() {
            return this.alignmentLines;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: x */
        public void mo7686x() {
        }
    }
}
