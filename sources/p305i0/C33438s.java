package p305i0;

import androidx.compose.p019ui.graphics.C3182i0;
import androidx.compose.p019ui.graphics.Color;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import kotlin.C76878a;
import kotlin.C76882b;
import kotlin.C76926m;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.C0007c;
import p002a0.C0008d;
import p002a0.C0010f;
import p002a0.C0011g;
import p002a0.InterfaceC0005a;
import p002a0.InterfaceC0013i;
import p165d1.C21067m;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: Ripple.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0015\u001a\u00020\r*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, m122960d2 = {"Li0/s;", "", "", "bounded", "Lkotlin/Function0;", "Li0/g;", "rippleAlpha", "<init>", "(ZLkotlin/jvm/functions/Function0;)V", "La0/i;", "interaction", "Lxv3/o0;", "scope", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(La0/i;Lxv3/o0;)V", "Lf1/f;", "", "radius", "Landroidx/compose/ui/graphics/Color;", "color", "b", "(Lf1/f;FJ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "Lkotlin/jvm/functions/Function0;", "Lv/a;", "Lv/m;", "Lv/a;", "animatedAlpha", "", "d", "Ljava/util/List;", "interactions", "e", "La0/i;", "currentInteraction", "material-ripple_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i0.s */
/* loaded from: classes.dex */
public final class C33438s {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean bounded;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<RippleAlpha> rippleAlpha;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C76878a<Float, C76926m> animatedAlpha = C76882b.m240842b(0.0f, 0.0f, 2, null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC0013i> interactions = new ArrayList();

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC0013i currentInteraction;

    /* compiled from: Ripple.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.ripple.StateLayer$handleInteraction$1", m123675f = "Ripple.kt", m123676l = {497}, m123677m = "invokeSuspend")
    /* renamed from: i0.s$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f126169d;

        /* renamed from: f */
        public final /* synthetic */ float f126171f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC76910i<Float> f126172g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f14, InterfaceC76910i<Float> interfaceC76910i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f126171f = f14;
            this.f126172g = interfaceC76910i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C33438s.this.new a(this.f126171f, this.f126172g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f126169d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a c76878a = C33438s.this.animatedAlpha;
                Float fM123671c = Boxing.m123671c(this.f126171f);
                InterfaceC76910i<Float> interfaceC76910i = this.f126172g;
                this.f126169d = 1;
                if (C76878a.m240813g(c76878a, fM123671c, interfaceC76910i, null, null, this, 12, null) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Ripple.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.ripple.StateLayer$handleInteraction$2", m123675f = "Ripple.kt", m123676l = {503}, m123677m = "invokeSuspend")
    /* renamed from: i0.s$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f126173d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC76910i<Float> f126175f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC76910i<Float> interfaceC76910i, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f126175f = interfaceC76910i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C33438s.this.new b(this.f126175f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f126173d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a c76878a = C33438s.this.animatedAlpha;
                Float fM123671c = Boxing.m123671c(0.0f);
                InterfaceC76910i<Float> interfaceC76910i = this.f126175f;
                this.f126173d = 1;
                if (C76878a.m240813g(c76878a, fM123671c, interfaceC76910i, null, null, this, 12, null) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C33438s(boolean z14, @NotNull Function0<RippleAlpha> function0) {
        this.bounded = z14;
        this.rippleAlpha = function0;
    }

    /* renamed from: b */
    public final void m99105b(@NotNull InterfaceC26244f interfaceC26244f, float f14, long j14) {
        float fFloatValue = this.animatedAlpha.m240822n().floatValue();
        if (fFloatValue > 0.0f) {
            long jM13120n = Color.m13120n(j14, fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
            if (!this.bounded) {
                InterfaceC26244f.m77887a1(interfaceC26244f, jM13120n, f14, 0L, 0.0f, null, null, 0, 124, null);
                return;
            }
            float fM61968i = C21067m.m61968i(interfaceC26244f.mo77893d());
            float fM61966g = C21067m.m61966g(interfaceC26244f.mo77893d());
            int iM13369b = C3182i0.INSTANCE.m13369b();
            InterfaceC26242d drawContext = interfaceC26244f.getDrawContext();
            long jMo77859d = drawContext.mo77859d();
            drawContext.mo77857b().mo13211v();
            try {
                drawContext.getTransform().mo77867a(0.0f, 0.0f, fM61968i, fM61966g, iM13369b);
                InterfaceC26244f.m77887a1(interfaceC26244f, jM13120n, f14, 0L, 0.0f, null, null, 0, 124, null);
            } finally {
                drawContext.mo77857b().mo13207n();
                drawContext.mo77860e(jMo77859d);
            }
        }
    }

    /* renamed from: c */
    public final void m99106c(@NotNull InterfaceC0013i interaction, @NotNull InterfaceC84103o0 scope) {
        boolean z14 = interaction instanceof C0010f;
        if (z14) {
            this.interactions.add(interaction);
        } else if (interaction instanceof C0011g) {
            this.interactions.remove(((C0011g) interaction).getEnter());
        } else if (interaction instanceof C0007c) {
            this.interactions.add(interaction);
        } else if (interaction instanceof C0008d) {
            this.interactions.remove(((C0008d) interaction).getFocus());
        } else if (interaction instanceof InterfaceC0005a.b) {
            this.interactions.add(interaction);
        } else if (interaction instanceof InterfaceC0005a.c) {
            this.interactions.remove(((InterfaceC0005a.c) interaction).getStart());
        } else if (!(interaction instanceof InterfaceC0005a.a)) {
            return;
        } else {
            this.interactions.remove(((InterfaceC0005a.a) interaction).getStart());
        }
        InterfaceC0013i interfaceC0013i = (InterfaceC0013i) CollectionsKt.m123306I0(this.interactions);
        if (Intrinsics.m123810e(this.currentInteraction, interfaceC0013i)) {
            return;
        }
        if (interfaceC0013i != null) {
            RippleAlpha rippleAlphaInvoke = this.rippleAlpha.invoke();
            C84086k.m264625d(scope, null, null, new a(z14 ? rippleAlphaInvoke.getHoveredAlpha() : interaction instanceof C0007c ? rippleAlphaInvoke.getFocusedAlpha() : interaction instanceof InterfaceC0005a.b ? rippleAlphaInvoke.getDraggedAlpha() : 0.0f, C33433n.m99077d(interfaceC0013i), null), 3, null);
        } else {
            C84086k.m264625d(scope, null, null, new b(C33433n.m99078e(this.currentInteraction), null), 3, null);
        }
        this.currentInteraction = interfaceC0013i;
    }
}
