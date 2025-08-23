package androidx.compose.material3;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C76878a;
import kotlin.C76882b;
import kotlin.C76926m;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0013i;
import p002a0.InterfaceC0014j;
import p002a0.InterfaceC0018n;
import p394l0.C42558s;
import p396l2.C42753b;
import p396l2.C42759h;
import p501p1.C59312z;
import p501p1.InterfaceC59308x;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: Switch.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0014\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001dR$\u0010)\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010+\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0016\u0010.\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0014\u00102\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00063"}, m122960d2 = {"Landroidx/compose/material3/s1;", "Landroidx/compose/ui/Modifier$a;", "Lp1/x;", "La0/j;", "interactionSource", "", "checked", "<init>", "(La0/j;Z)V", "", "onAttach", "()V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "P1", "d", "La0/j;", "M1", "()La0/j;", "O1", "(La0/j;)V", "e", "Z", "L1", "()Z", "N1", "(Z)V", PhoneLaunchActivity.TAG, "isPressed", "Lv/a;", "", "Lv/m;", "g", "Lv/a;", "offsetAnim", "h", "sizeAnim", "i", "F", "initialOffset", "j", "initialSize", "getShouldAutoInvalidate", "shouldAutoInvalidate", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.s1 */
/* loaded from: classes.dex */
public final class C2997s1 extends Modifier.AbstractC3066a implements InterfaceC59308x {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC0014j interactionSource;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean checked;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isPressed;

    /* renamed from: g, reason: from kotlin metadata */
    public C76878a<Float, C76926m> offsetAnim;

    /* renamed from: h, reason: from kotlin metadata */
    public C76878a<Float, C76926m> sizeAnim;

    /* renamed from: i, reason: from kotlin metadata */
    public float initialOffset = Float.NaN;

    /* renamed from: j, reason: from kotlin metadata */
    public float initialSize = Float.NaN;

    /* compiled from: Switch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.ThumbNode$measure$1", m123675f = "Switch.kt", m123676l = {265}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.s1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f17437d;

        /* renamed from: f */
        public final /* synthetic */ float f17439f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f17439f = f14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2997s1.this.new a(this.f17439f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f17437d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a c76878a = C2997s1.this.sizeAnim;
                if (c76878a != null) {
                    Float fM123671c = Boxing.m123671c(this.f17439f);
                    InterfaceC76910i interfaceC76910i = C2997s1.this.isPressed ? C2971j1.f17088f : C2971j1.f17089g;
                    this.f17437d = 1;
                    obj = C76878a.m240813g(c76878a, fM123671c, interfaceC76910i, null, null, this, 12, null);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Switch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.ThumbNode$measure$2", m123675f = "Switch.kt", m123676l = {271}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.s1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f17440d;

        /* renamed from: f */
        public final /* synthetic */ float f17442f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f17442f = f14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2997s1.this.new b(this.f17442f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f17440d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a c76878a = C2997s1.this.offsetAnim;
                if (c76878a != null) {
                    Float fM123671c = Boxing.m123671c(this.f17442f);
                    InterfaceC76910i interfaceC76910i = C2997s1.this.isPressed ? C2971j1.f17088f : C2971j1.f17089g;
                    this.f17440d = 1;
                    obj = C76878a.m240813g(c76878a, fM123671c, interfaceC76910i, null, null, this, 12, null);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Switch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.s1$c */
    public static final class c extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f17443d;

        /* renamed from: e */
        public final /* synthetic */ C2997s1 f17444e;

        /* renamed from: f */
        public final /* synthetic */ float f17445f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC3298c1 abstractC3298c1, C2997s1 c2997s1, float f14) {
            super(1);
            this.f17443d = abstractC3298c1;
            this.f17444e = c2997s1;
            this.f17445f = f14;
        }

        /* renamed from: a */
        public final void m12045a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1 abstractC3298c1 = this.f17443d;
            C76878a c76878a = this.f17444e.offsetAnim;
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, (int) (c76878a != null ? ((Number) c76878a.m240822n()).floatValue() : this.f17445f), 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m12045a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: Switch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.ThumbNode$onAttach$1", m123675f = "Switch.kt", m123676l = {PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.s1$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f17446d;

        /* compiled from: Switch.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"La0/i;", "interaction", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.s1$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Ref.IntRef f17448d;

            /* renamed from: e */
            public final /* synthetic */ C2997s1 f17449e;

            public a(Ref.IntRef intRef, C2997s1 c2997s1) {
                this.f17448d = intRef;
                this.f17449e = c2997s1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull InterfaceC0013i interfaceC0013i, @NotNull Continuation<? super Unit> continuation) {
                if (interfaceC0013i instanceof InterfaceC0018n.b) {
                    this.f17448d.f160326d++;
                } else if (interfaceC0013i instanceof InterfaceC0018n.c) {
                    Ref.IntRef intRef = this.f17448d;
                    intRef.f160326d--;
                } else if (interfaceC0013i instanceof InterfaceC0018n.a) {
                    Ref.IntRef intRef2 = this.f17448d;
                    intRef2.f160326d--;
                }
                boolean z14 = this.f17448d.f160326d > 0;
                if (this.f17449e.isPressed != z14) {
                    this.f17449e.isPressed = z14;
                    C59312z.m185495b(this.f17449e);
                }
                return Unit.f159932a;
            }
        }

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2997s1.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f17446d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Ref.IntRef intRef = new Ref.IntRef();
                InterfaceC5604i<InterfaceC0013i> interfaceC5604iMo15c = C2997s1.this.getInteractionSource().mo15c();
                a aVar = new a(intRef, C2997s1.this);
                this.f17446d = 1;
                if (interfaceC5604iMo15c.collect(aVar, this) == objM68194g) {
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
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C2997s1(@NotNull InterfaceC0014j interfaceC0014j, boolean z14) {
        this.interactionSource = interfaceC0014j;
        this.checked = z14;
    }

    /* renamed from: L1, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    @NotNull
    /* renamed from: M1, reason: from getter */
    public final InterfaceC0014j getInteractionSource() {
        return this.interactionSource;
    }

    /* renamed from: N1 */
    public final void m12042N1(boolean z14) {
        this.checked = z14;
    }

    /* renamed from: O1 */
    public final void m12043O1(@NotNull InterfaceC0014j interfaceC0014j) {
        this.interactionSource = interfaceC0014j;
    }

    /* renamed from: P1 */
    public final void m12044P1() {
        if (this.sizeAnim == null && !Float.isNaN(this.initialSize)) {
            this.sizeAnim = C76882b.m240842b(this.initialSize, 0.0f, 2, null);
        }
        if (this.offsetAnim != null || Float.isNaN(this.initialOffset)) {
            return;
        }
        this.offsetAnim = C76882b.m240842b(this.initialOffset, 0.0f, 2, null);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        float fMo6765w1 = interfaceC3327m0.mo6765w1(this.isPressed ? C42558s.f169494a.m134046a() : ((interfaceC3318j0.mo14136o0(C42753b.m134727l(j14)) != 0 && interfaceC3318j0.mo14134W0(C42753b.m134726k(j14)) != 0) || this.checked) ? C2971j1.m11897f() : C2971j1.m11898g());
        C76878a<Float, C76926m> c76878a = this.sizeAnim;
        int iFloatValue = (int) (c76878a != null ? c76878a.m240822n().floatValue() : fMo6765w1);
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.INSTANCE.m134736c(iFloatValue, iFloatValue));
        float fMo6765w12 = interfaceC3327m0.mo6765w1(C42759h.m134762p(C42759h.m134762p(C2971j1.f17086d - interfaceC3327m0.mo6766x(fMo6765w1)) / 2.0f));
        float fMo6765w13 = interfaceC3327m0.mo6765w1(C42759h.m134762p(C42759h.m134762p(C2971j1.f17085c - C2971j1.m11897f()) - C2971j1.f17087e));
        boolean z14 = this.isPressed;
        if (z14 && this.checked) {
            fMo6765w12 = fMo6765w13 - interfaceC3327m0.mo6765w1(C42558s.f169494a.m134049d());
        } else if (z14 && !this.checked) {
            fMo6765w12 = interfaceC3327m0.mo6765w1(C42558s.f169494a.m134049d());
        } else if (this.checked) {
            fMo6765w12 = fMo6765w13;
        }
        C76878a<Float, C76926m> c76878a2 = this.sizeAnim;
        if (!Intrinsics.m123808c(c76878a2 != null ? c76878a2.m240820l() : null, fMo6765w1)) {
            C84086k.m264625d(getCoroutineScope(), null, null, new a(fMo6765w1, null), 3, null);
        }
        C76878a<Float, C76926m> c76878a3 = this.offsetAnim;
        if (!Intrinsics.m123808c(c76878a3 != null ? c76878a3.m240820l() : null, fMo6765w12)) {
            C84086k.m264625d(getCoroutineScope(), null, null, new b(fMo6765w12, null), 3, null);
        }
        if (Float.isNaN(this.initialSize) && Float.isNaN(this.initialOffset)) {
            this.initialSize = fMo6765w1;
            this.initialOffset = fMo6765w12;
        }
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iFloatValue, iFloatValue, null, new c(abstractC3298c1Mo14089Y0, this, fMo6765w12), 4, null);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        C84086k.m264625d(getCoroutineScope(), null, null, new d(null), 3, null);
    }
}
