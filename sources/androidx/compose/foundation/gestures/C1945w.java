package androidx.compose.foundation.gestures;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p165d1.C21061g;
import p396l2.C42776y;
import p396l2.C42777z;
import xv3.InterfaceC84103o0;

/* compiled from: Draggable.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u001a!\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aÍ\u0001\u0010\u001f\u001a\u00020\t*\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\r2>\b\u0002\u0010\u001b\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0012¢\u0006\u0002\b\u001a2>\b\u0002\u0010\u001d\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0012¢\u0006\u0002\b\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u001e\u0010!\u001a\u00020\u0001*\u00020\u00142\u0006\u0010\f\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a\u001e\u0010$\u001a\u00020\u0001*\u00020#2\u0006\u0010\f\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b$\u0010\"\u001a\u0016\u0010%\u001a\u00020#*\u00020#H\u0002ø\u0001\u0000¢\u0006\u0004\b%\u0010&\"J\u0010(\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0012¢\u0006\u0002\b\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'\"J\u0010*\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0012¢\u0006\u0002\b\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006+"}, m122960d2 = {"Lkotlin/Function1;", "", "", "onDelta", "Landroidx/compose/foundation/gestures/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/y;", "i", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/gestures/y;", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "", "enabled", "La0/l;", "interactionSource", "startDragImmediately", "Lkotlin/Function3;", "Lxv3/o0;", "Ld1/g;", "Lkotlin/ParameterName;", "name", "startedPosition", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "onDragStarted", "velocity", "onDragStopped", "reverseDirection", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/c0;ZLa0/l;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Z)Landroidx/compose/ui/Modifier;", "j", "(JLandroidx/compose/foundation/gestures/c0;)F", "Ll2/y;", "k", "l", "(J)J", "Lkotlin/jvm/functions/Function3;", "NoOpOnDragStarted", "b", "NoOpOnDragStopped", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.gestures.w */
/* loaded from: classes.dex */
public final class C1945w {

    /* renamed from: a */
    @NotNull
    public static final Function3<InterfaceC84103o0, C21061g, Continuation<? super Unit>, Object> f9790a = new a(null);

    /* renamed from: b */
    @NotNull
    public static final Function3<InterfaceC84103o0, Float, Continuation<? super Unit>, Object> f9791b = new b(null);

    /* compiled from: Draggable.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "Ld1/g;", "it", "", "<anonymous>", "(Lxv3/o0;Ld1/g;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStarted$1", m123675f = "Draggable.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.w$a */
    public static final class a extends SuspendLambda implements Function3<InterfaceC84103o0, C21061g, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9792d;

        public a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, C21061g c21061g, Continuation<? super Unit> continuation) {
            return m7122m(interfaceC84103o0, c21061g.getPackedValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f9792d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }

        /* renamed from: m */
        public final Object m7122m(@NotNull InterfaceC84103o0 interfaceC84103o0, long j14, Continuation<? super Unit> continuation) {
            return new a(continuation).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Draggable.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "", "it", "", "<anonymous>", "(Lxv3/o0;F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStopped$1", m123675f = "Draggable.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.w$b */
    public static final class b extends SuspendLambda implements Function3<InterfaceC84103o0, Float, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9793d;

        public b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Float f14, Continuation<? super Unit> continuation) {
            return invoke(interfaceC84103o0, f14.floatValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f9793d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }

        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, float f14, Continuation<? super Unit> continuation) {
            return new b(continuation).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Draggable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.w$c */
    public static final class c extends Lambda implements Function1<Float, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<Function1<Float, Unit>> f9794d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53426d3<? extends Function1<? super Float, Unit>> interfaceC53426d3) {
            super(1);
            this.f9794d = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m7123a(float f14) {
            this.f9794d.getValue().invoke(Float.valueOf(f14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f14) {
            m7123a(f14.floatValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC1949y m7110a(@NotNull Function1<? super Float, Unit> function1) {
        return new C1921k(function1);
    }

    @NotNull
    /* renamed from: g */
    public static final Modifier m7116g(@NotNull Modifier modifier, @NotNull InterfaceC1949y interfaceC1949y, @NotNull EnumC1906c0 enumC1906c0, boolean z14, InterfaceC0016l interfaceC0016l, boolean z15, @NotNull Function3<? super InterfaceC84103o0, ? super C21061g, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Function3<? super InterfaceC84103o0, ? super Float, ? super Continuation<? super Unit>, ? extends Object> function32, boolean z16) {
        return modifier.then(new DraggableElement(interfaceC1949y, enumC1906c0, z14, interfaceC0016l, z15, function3, function32, z16));
    }

    /* renamed from: h */
    public static /* synthetic */ Modifier m7117h(Modifier modifier, InterfaceC1949y interfaceC1949y, EnumC1906c0 enumC1906c0, boolean z14, InterfaceC0016l interfaceC0016l, boolean z15, Function3 function3, Function3 function32, boolean z16, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        boolean z17 = z14;
        if ((i14 & 8) != 0) {
            interfaceC0016l = null;
        }
        return m7116g(modifier, interfaceC1949y, enumC1906c0, z17, interfaceC0016l, (i14 & 16) != 0 ? false : z15, (i14 & 32) != 0 ? f9790a : function3, (i14 & 64) != 0 ? f9791b : function32, (i14 & 128) != 0 ? false : z16);
    }

    @NotNull
    /* renamed from: i */
    public static final InterfaceC1949y m7118i(@NotNull Function1<? super Float, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-183245213, i14, -1, "androidx.compose.foundation.gestures.rememberDraggableState (Draggable.kt:135)");
        }
        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(function1, interfaceC3048a, i14 & 14);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = m7110a(new c(interfaceC53426d3M167631r));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC1949y interfaceC1949y = (InterfaceC1949y) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC1949y;
    }

    /* renamed from: j */
    public static final float m7119j(long j14, EnumC1906c0 enumC1906c0) {
        return enumC1906c0 == EnumC1906c0.Vertical ? C21061g.m61897n(j14) : C21061g.m61896m(j14);
    }

    /* renamed from: k */
    public static final float m7120k(long j14, EnumC1906c0 enumC1906c0) {
        return enumC1906c0 == EnumC1906c0.Vertical ? C42776y.m134901i(j14) : C42776y.m134900h(j14);
    }

    /* renamed from: l */
    public static final long m7121l(long j14) {
        return C42777z.m134909a(Float.isNaN(C42776y.m134900h(j14)) ? 0.0f : C42776y.m134900h(j14), Float.isNaN(C42776y.m134901i(j14)) ? 0.0f : C42776y.m134901i(j14));
    }
}
