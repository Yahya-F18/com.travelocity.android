package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.AbstractC1929o;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import com.appsflyer.AppsFlyerProperties;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0005a;
import p002a0.InterfaceC0016l;
import p165d1.C21061g;
import p396l2.C42777z;
import p421m1.C45868m;
import p421m1.C45869m0;
import p421m1.EnumC45872o;
import p421m1.InterfaceC45853e0;
import p421m1.InterfaceC45873o0;
import p421m1.PointerInputChange;
import p436n1.C53535d;
import p436n1.C53536e;
import p501p1.AbstractC59275j;
import p501p1.C59263f;
import p501p1.InterfaceC59256c1;
import p501p1.InterfaceC59260e;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.C88752k;
import zv3.InterfaceC88748g;

/* compiled from: Draggable.kt */
@Metadata(m122959d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B7\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJO\u0010\u0018\u001a\u00020\u00142=\u0010\u0017\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000fH¦@¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH&ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001eH&ø\u0001\u0000¢\u0006\u0004\b \u0010\u001dJ\u000f\u0010!\u001a\u00020\u0006H&¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0014H\u0016¢\u0006\u0004\b#\u0010$J*\u0010+\u001a\u00020\u00142\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0014H\u0016¢\u0006\u0004\b-\u0010$J\r\u0010.\u001a\u00020\u0014¢\u0006\u0004\b.\u0010$JO\u00100\u001a\u00020\u00142\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010/\u001a\u00020\u0006¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0014H\u0002¢\u0006\u0004\b2\u0010$J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u0018\u00108\u001a\u00020\u00142\u0006\u00107\u001a\u000206H\u0082@¢\u0006\u0004\b8\u00109J\u0018\u0010;\u001a\u00020\u00142\u0006\u00107\u001a\u00020:H\u0082@¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b=\u0010>R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R<\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER$\u0010\b\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\u00068\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010\"R(\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010A\u001a\u0004\u0018\u00010\t8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR \u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010CR\u001e\u0010S\u001a\n\u0012\u0004\u0012\u00020P\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010GR\u0018\u0010\\\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006]"}, m122960d2 = {"Landroidx/compose/foundation/gestures/q;", "Lp1/j;", "Lp1/c1;", "Lp1/e;", "Lkotlin/Function1;", "Lm1/x;", "", "canDrag", "enabled", "La0/l;", "interactionSource", "Landroidx/compose/foundation/gestures/c0;", "orientationLock", "<init>", "(Lkotlin/jvm/functions/Function1;ZLa0/l;Landroidx/compose/foundation/gestures/c0;)V", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/o$b;", "Lkotlin/ParameterName;", "name", "dragDelta", "", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "Q1", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld1/g;", "startedPosition", "U1", "(J)V", "Ll2/y;", "velocity", "V1", "Z1", "()Z", "onDetach", "()V", "Lm1/m;", "pointerEvent", "Lm1/o;", "pass", "Ll2/r;", "bounds", "R0", "(Lm1/m;Lm1/o;J)V", "m0", "P1", "shouldResetPointerInputHandling", "b2", "(Lkotlin/jvm/functions/Function1;ZLa0/l;Landroidx/compose/foundation/gestures/c0;Z)V", "a2", "Lm1/o0;", "T1", "()Lm1/o0;", "Landroidx/compose/foundation/gestures/o$c;", "event", "X1", "(Landroidx/compose/foundation/gestures/o$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/o$d;", "Y1", "(Landroidx/compose/foundation/gestures/o$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W1", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Landroidx/compose/foundation/gestures/c0;", "<set-?>", "e", "Lkotlin/jvm/functions/Function1;", "R1", "()Lkotlin/jvm/functions/Function1;", PhoneLaunchActivity.TAG, "Z", "S1", "g", "La0/l;", "getInteractionSource", "()La0/l;", "h", "_canDrag", "Lzv3/g;", "Landroidx/compose/foundation/gestures/o;", "i", "Lzv3/g;", AppsFlyerProperties.CHANNEL, "La0/a$b;", "j", "La0/a$b;", "dragInteraction", "k", "isListeningForEvents", "l", "Lm1/o0;", "pointerInputNode", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.gestures.q */
/* loaded from: classes.dex */
public abstract class AbstractC1933q extends AbstractC59275j implements InterfaceC59256c1, InterfaceC59260e {

    /* renamed from: d, reason: from kotlin metadata */
    public EnumC1906c0 orientationLock;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Function1<? super PointerInputChange, Boolean> canDrag;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean enabled;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC0016l interactionSource;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function1<PointerInputChange, Boolean> _canDrag = new a();

    /* renamed from: i, reason: from kotlin metadata */
    public InterfaceC88748g<AbstractC1929o> channel;

    /* renamed from: j, reason: from kotlin metadata */
    public InterfaceC0005a.b dragInteraction;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean isListeningForEvents;

    /* renamed from: l, reason: from kotlin metadata */
    public InterfaceC45873o0 pointerInputNode;

    /* compiled from: Draggable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/x;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.q$a */
    public static final class a extends Lambda implements Function1<PointerInputChange, Boolean> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull PointerInputChange pointerInputChange) {
            return AbstractC1933q.this.m7047R1().invoke(pointerInputChange);
        }
    }

    /* compiled from: Draggable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1", m123675f = "Draggable.kt", m123676l = {524}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.q$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9606d;

        /* renamed from: e */
        public /* synthetic */ Object f9607e;

        /* compiled from: Draggable.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$1", m123675f = "Draggable.kt", m123676l = {526}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.gestures.q$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f9609d;

            /* renamed from: e */
            public /* synthetic */ Object f9610e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC1933q f9611f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC45853e0 f9612g;

            /* renamed from: h */
            public final /* synthetic */ Function3<PointerInputChange, PointerInputChange, C21061g, Unit> f9613h;

            /* renamed from: i */
            public final /* synthetic */ Function1<PointerInputChange, Unit> f9614i;

            /* renamed from: j */
            public final /* synthetic */ Function0<Unit> f9615j;

            /* renamed from: k */
            public final /* synthetic */ Function0<Boolean> f9616k;

            /* renamed from: l */
            public final /* synthetic */ Function2<PointerInputChange, C21061g, Unit> f9617l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(AbstractC1933q abstractC1933q, InterfaceC45853e0 interfaceC45853e0, Function3<? super PointerInputChange, ? super PointerInputChange, ? super C21061g, Unit> function3, Function1<? super PointerInputChange, Unit> function1, Function0<Unit> function0, Function0<Boolean> function02, Function2<? super PointerInputChange, ? super C21061g, Unit> function2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f9611f = abstractC1933q;
                this.f9612g = interfaceC45853e0;
                this.f9613h = function3;
                this.f9614i = function1;
                this.f9615j = function0;
                this.f9616k = function02;
                this.f9617l = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f9611f, this.f9612g, this.f9613h, this.f9614i, this.f9615j, this.f9616k, this.f9617l, continuation);
                aVar.f9610e = obj;
                return aVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r11.f9609d
                    r2 = 1
                    if (r1 == 0) goto L20
                    if (r1 != r2) goto L18
                    java.lang.Object r0 = r11.f9610e
                    r1 = r0
                    xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                    kotlin.ResultKt.m122984b(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                    goto L63
                L14:
                    r0 = move-exception
                    r12 = r0
                    r10 = r11
                    goto L4c
                L18:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r12)
                    throw r11
                L20:
                    kotlin.ResultKt.m122984b(r12)
                    java.lang.Object r12 = r11.f9610e
                    r1 = r12
                    xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                    androidx.compose.foundation.gestures.q r12 = r11.f9611f     // Catch: java.util.concurrent.CancellationException -> L49
                    androidx.compose.foundation.gestures.c0 r8 = androidx.compose.foundation.gestures.AbstractC1933q.m7038I1(r12)     // Catch: java.util.concurrent.CancellationException -> L49
                    m1.e0 r3 = r11.f9612g     // Catch: java.util.concurrent.CancellationException -> L49
                    kotlin.jvm.functions.Function3<m1.x, m1.x, d1.g, kotlin.Unit> r4 = r11.f9613h     // Catch: java.util.concurrent.CancellationException -> L49
                    kotlin.jvm.functions.Function1<m1.x, kotlin.Unit> r5 = r11.f9614i     // Catch: java.util.concurrent.CancellationException -> L49
                    kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r11.f9615j     // Catch: java.util.concurrent.CancellationException -> L49
                    kotlin.jvm.functions.Function0<java.lang.Boolean> r7 = r11.f9616k     // Catch: java.util.concurrent.CancellationException -> L49
                    kotlin.jvm.functions.Function2<m1.x, d1.g, kotlin.Unit> r9 = r11.f9617l     // Catch: java.util.concurrent.CancellationException -> L49
                    r11.f9610e = r1     // Catch: java.util.concurrent.CancellationException -> L49
                    r11.f9609d = r2     // Catch: java.util.concurrent.CancellationException -> L49
                    r10 = r11
                    java.lang.Object r11 = androidx.compose.foundation.gestures.C1931p.m6985g(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.util.concurrent.CancellationException -> L46
                    if (r11 != r0) goto L63
                    return r0
                L46:
                    r0 = move-exception
                L47:
                    r12 = r0
                    goto L4c
                L49:
                    r0 = move-exception
                    r10 = r11
                    goto L47
                L4c:
                    androidx.compose.foundation.gestures.q r11 = r10.f9611f
                    zv3.g r11 = androidx.compose.foundation.gestures.AbstractC1933q.m7037H1(r11)
                    if (r11 == 0) goto L5d
                    androidx.compose.foundation.gestures.o$a r0 = androidx.compose.foundation.gestures.AbstractC1929o.a.f9468a
                    java.lang.Object r11 = r11.mo136338j(r0)
                    zv3.C88752k.m278928b(r11)
                L5d:
                    boolean r11 = xv3.C84107p0.m264720g(r1)
                    if (r11 == 0) goto L66
                L63:
                    kotlin.Unit r11 = kotlin.Unit.f159932a
                    return r11
                L66:
                    throw r12
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractC1933q.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: Draggable.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lm1/x;", "change", "Ld1/g;", "delta", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.gestures.q$b$b, reason: collision with other inner class name */
        public static final class C89078b extends Lambda implements Function2<PointerInputChange, C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C53535d f9618d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC1933q f9619e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89078b(C53535d c53535d, AbstractC1933q abstractC1933q) {
                super(2);
                this.f9618d = c53535d;
                this.f9619e = abstractC1933q;
            }

            /* renamed from: a */
            public final void m7056a(@NotNull PointerInputChange pointerInputChange, long j14) {
                C53536e.m167766c(this.f9618d, pointerInputChange);
                InterfaceC88748g interfaceC88748g = this.f9619e.channel;
                if (interfaceC88748g != null) {
                    C88752k.m278928b(interfaceC88748g.mo136338j(new AbstractC1929o.b(j14, null)));
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange, C21061g c21061g) {
                m7056a(pointerInputChange, c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: Draggable.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.gestures.q$b$c */
        public static final class c extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC1933q f9620d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AbstractC1933q abstractC1933q) {
                super(0);
                this.f9620d = abstractC1933q;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                InterfaceC88748g interfaceC88748g = this.f9620d.channel;
                if (interfaceC88748g != null) {
                    C88752k.m278928b(interfaceC88748g.mo136338j(AbstractC1929o.a.f9468a));
                }
            }
        }

        /* compiled from: Draggable.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/x;", "upEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.gestures.q$b$d */
        public static final class d extends Lambda implements Function1<PointerInputChange, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C53535d f9621d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC1933q f9622e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C53535d c53535d, AbstractC1933q abstractC1933q) {
                super(1);
                this.f9621d = c53535d;
                this.f9622e = abstractC1933q;
            }

            /* renamed from: a */
            public final void m7057a(@NotNull PointerInputChange pointerInputChange) {
                C53536e.m167766c(this.f9621d, pointerInputChange);
                float fMo14963h = ((InterfaceC3450c3) C59263f.m185257a(this.f9622e, C3448c1.m14939t())).mo14963h();
                long jM167758c = this.f9621d.m167758c(C42777z.m134909a(fMo14963h, fMo14963h));
                this.f9621d.m167761f();
                InterfaceC88748g interfaceC88748g = this.f9622e.channel;
                if (interfaceC88748g != null) {
                    C88752k.m278928b(interfaceC88748g.mo136338j(new AbstractC1929o.d(C1945w.m7121l(jM167758c), null)));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
                m7057a(pointerInputChange);
                return Unit.f159932a;
            }
        }

        /* compiled from: Draggable.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Lm1/x;", "down", "slopTriggerChange", "Ld1/g;", "postSlopOffset", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;Lm1/x;J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.gestures.q$b$e */
        public static final class e extends Lambda implements Function3<PointerInputChange, PointerInputChange, C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC1933q f9623d;

            /* renamed from: e */
            public final /* synthetic */ C53535d f9624e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(AbstractC1933q abstractC1933q, C53535d c53535d) {
                super(3);
                this.f9623d = abstractC1933q;
                this.f9624e = c53535d;
            }

            /* renamed from: a */
            public final void m7058a(@NotNull PointerInputChange pointerInputChange, @NotNull PointerInputChange pointerInputChange2, long j14) {
                if (this.f9623d.m7047R1().invoke(pointerInputChange).booleanValue()) {
                    if (!this.f9623d.isListeningForEvents) {
                        if (this.f9623d.channel == null) {
                            this.f9623d.channel = C88751j.m278926b(Integer.MAX_VALUE, null, null, 6, null);
                        }
                        this.f9623d.m7053a2();
                    }
                    C53536e.m167766c(this.f9624e, pointerInputChange);
                    long jM61900q = C21061g.m61900q(pointerInputChange2.getPosition(), j14);
                    InterfaceC88748g interfaceC88748g = this.f9623d.channel;
                    if (interfaceC88748g != null) {
                        C88752k.m278928b(interfaceC88748g.mo136338j(new AbstractC1929o.c(jM61900q, null)));
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange, PointerInputChange pointerInputChange2, C21061g c21061g) {
                m7058a(pointerInputChange, pointerInputChange2, c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: Draggable.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.gestures.q$b$f */
        public static final class f extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC1933q f9625d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(AbstractC1933q abstractC1933q) {
                super(0);
                this.f9625d = abstractC1933q;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(!this.f9625d.getStartDragImmediately());
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = AbstractC1933q.this.new b(continuation);
            bVar.f9607e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9606d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f9607e;
                C53535d c53535d = new C53535d();
                a aVar = new a(AbstractC1933q.this, interfaceC45853e0, new e(AbstractC1933q.this, c53535d), new d(c53535d, AbstractC1933q.this), new c(AbstractC1933q.this), new f(AbstractC1933q.this), new C89078b(c53535d, AbstractC1933q.this), null);
                this.f9606d = 1;
                if (C84107p0.m264718e(aVar, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Draggable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureNode", m123675f = "Draggable.kt", m123676l = {566}, m123677m = "processDragCancel")
    /* renamed from: androidx.compose.foundation.gestures.q$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f9626d;

        /* renamed from: e */
        public /* synthetic */ Object f9627e;

        /* renamed from: g */
        public int f9629g;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9627e = obj;
            this.f9629g |= Integer.MIN_VALUE;
            return AbstractC1933q.this.m7050W1(this);
        }
    }

    /* compiled from: Draggable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureNode", m123675f = "Draggable.kt", m123676l = {548, 551}, m123677m = "processDragStart")
    /* renamed from: androidx.compose.foundation.gestures.q$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f9630d;

        /* renamed from: e */
        public Object f9631e;

        /* renamed from: f */
        public Object f9632f;

        /* renamed from: g */
        public /* synthetic */ Object f9633g;

        /* renamed from: i */
        public int f9635i;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9633g = obj;
            this.f9635i |= Integer.MIN_VALUE;
            return AbstractC1933q.this.m7051X1(null, this);
        }
    }

    /* compiled from: Draggable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureNode", m123675f = "Draggable.kt", m123676l = {558}, m123677m = "processDragStop")
    /* renamed from: androidx.compose.foundation.gestures.q$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public Object f9636d;

        /* renamed from: e */
        public Object f9637e;

        /* renamed from: f */
        public /* synthetic */ Object f9638f;

        /* renamed from: h */
        public int f9640h;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9638f = obj;
            this.f9640h |= Integer.MIN_VALUE;
            return AbstractC1933q.this.m7052Y1(null, this);
        }
    }

    /* compiled from: Draggable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1", m123675f = "Draggable.kt", m123676l = {431, 433, 435, 442, 444, 447}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.q$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f9641d;

        /* renamed from: e */
        public Object f9642e;

        /* renamed from: f */
        public int f9643f;

        /* renamed from: g */
        public /* synthetic */ Object f9644g;

        /* compiled from: Draggable.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0000H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/o$b;", "Lkotlin/ParameterName;", "name", "dragDelta", "", "processDelta", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1", m123675f = "Draggable.kt", m123676l = {438}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.gestures.q$f$a */
        public static final class a extends SuspendLambda implements Function2<Function1<? super AbstractC1929o.b, ? extends Unit>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public Object f9646d;

            /* renamed from: e */
            public int f9647e;

            /* renamed from: f */
            public /* synthetic */ Object f9648f;

            /* renamed from: g */
            public final /* synthetic */ Ref.ObjectRef<AbstractC1929o> f9649g;

            /* renamed from: h */
            public final /* synthetic */ AbstractC1933q f9650h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.ObjectRef<AbstractC1929o> objectRef, AbstractC1933q abstractC1933q, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f9649g = objectRef;
                this.f9650h = abstractC1933q;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f9649g, this.f9650h, continuation);
                aVar.f9648f = obj;
                return aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0049 -> B:25:0x005b). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0055 -> B:24:0x0058). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r5.f9647e
                    r2 = 1
                    if (r1 == 0) goto L1f
                    if (r1 != r2) goto L17
                    java.lang.Object r1 = r5.f9646d
                    kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                    java.lang.Object r3 = r5.f9648f
                    kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
                    kotlin.ResultKt.m122984b(r6)
                    goto L58
                L17:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L1f:
                    kotlin.ResultKt.m122984b(r6)
                    java.lang.Object r6 = r5.f9648f
                    kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
                    r3 = r6
                L27:
                    kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.o> r6 = r5.f9649g
                    T r6 = r6.f160328d
                    boolean r1 = r6 instanceof androidx.compose.foundation.gestures.AbstractC1929o.d
                    if (r1 != 0) goto L5e
                    boolean r1 = r6 instanceof androidx.compose.foundation.gestures.AbstractC1929o.a
                    if (r1 != 0) goto L5e
                    boolean r1 = r6 instanceof androidx.compose.foundation.gestures.AbstractC1929o.b
                    r4 = 0
                    if (r1 == 0) goto L3b
                    androidx.compose.foundation.gestures.o$b r6 = (androidx.compose.foundation.gestures.AbstractC1929o.b) r6
                    goto L3c
                L3b:
                    r6 = r4
                L3c:
                    if (r6 == 0) goto L41
                    r3.invoke(r6)
                L41:
                    kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.o> r1 = r5.f9649g
                    androidx.compose.foundation.gestures.q r6 = r5.f9650h
                    zv3.g r6 = androidx.compose.foundation.gestures.AbstractC1933q.m7037H1(r6)
                    if (r6 == 0) goto L5b
                    r5.f9648f = r3
                    r5.f9646d = r1
                    r5.f9647e = r2
                    java.lang.Object r6 = r6.mo278843e(r5)
                    if (r6 != r0) goto L58
                    return r0
                L58:
                    r4 = r6
                    androidx.compose.foundation.gestures.o r4 = (androidx.compose.foundation.gestures.AbstractC1929o) r4
                L5b:
                    r1.f160328d = r4
                    goto L27
                L5e:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractC1933q.f.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull Function1<? super AbstractC1929o.b, Unit> function1, Continuation<? super Unit> continuation) {
                return ((a) create(function1, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            f fVar = AbstractC1933q.this.new f(continuation);
            fVar.f9644g = obj;
            return fVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x00fb, code lost:
        
            if (r7.m7050W1(r6) != r0) goto L11;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:44:0x00da, B:40:0x00c1], limit reached: 56 */
        /* JADX WARN: Path cross not found for [B:46:0x00de, B:19:0x005e], limit reached: 56 */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0034 A[PHI: r1 r3
  0x0034: PHI (r1v14 kotlin.jvm.internal.Ref$ObjectRef) = (r1v6 kotlin.jvm.internal.Ref$ObjectRef), (r1v19 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:13:0x0031, B:36:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x0034: PHI (r3v8 xv3.o0) = (r3v5 xv3.o0), (r3v11 xv3.o0) binds: [B:13:0x0031, B:36:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x005e A[PHI: r4
  0x005e: PHI (r4v7 xv3.o0) = (r4v0 xv3.o0), (r4v3 xv3.o0), (r4v3 xv3.o0), (r4v3 xv3.o0), (r4v5 xv3.o0), (r4v8 xv3.o0) binds: [B:18:0x0056, B:45:0x00dc, B:47:0x00eb, B:41:0x00d5, B:30:0x008e, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00c1 A[Catch: CancellationException -> 0x00d8, TryCatch #2 {CancellationException -> 0x00d8, blocks: (B:38:0x00bb, B:40:0x00c1, B:44:0x00da, B:46:0x00de), top: B:59:0x00bb }] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00da A[Catch: CancellationException -> 0x00d8, TryCatch #2 {CancellationException -> 0x00d8, blocks: (B:38:0x00bb, B:40:0x00c1, B:44:0x00da, B:46:0x00de), top: B:59:0x00bb }] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00fe  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008e -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d5 -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00dc -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00eb -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00fb -> B:11:0x0027). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                Method dump skipped, instructions count: 276
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractC1933q.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AbstractC1933q(@NotNull Function1<? super PointerInputChange, Boolean> function1, boolean z14, InterfaceC0016l interfaceC0016l, EnumC1906c0 enumC1906c0) {
        this.orientationLock = enumC1906c0;
        this.canDrag = function1;
        this.enabled = z14;
        this.interactionSource = interfaceC0016l;
    }

    /* renamed from: c2 */
    public static /* synthetic */ void m7045c2(AbstractC1933q abstractC1933q, Function1 function1, boolean z14, InterfaceC0016l interfaceC0016l, EnumC1906c0 enumC1906c0, boolean z15, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i14 & 1) != 0) {
            function1 = abstractC1933q.canDrag;
        }
        if ((i14 & 2) != 0) {
            z14 = abstractC1933q.enabled;
        }
        if ((i14 & 4) != 0) {
            interfaceC0016l = abstractC1933q.interactionSource;
        }
        if ((i14 & 8) != 0) {
            enumC1906c0 = abstractC1933q.orientationLock;
        }
        if ((i14 & 16) != 0) {
            z15 = false;
        }
        boolean z16 = z15;
        InterfaceC0016l interfaceC0016l2 = interfaceC0016l;
        Function1 function12 = function1;
        abstractC1933q.m7054b2(function12, z14, interfaceC0016l2, enumC1906c0, z16);
    }

    /* renamed from: P1 */
    public final void m7046P1() {
        InterfaceC0005a.b bVar = this.dragInteraction;
        if (bVar != null) {
            InterfaceC0016l interfaceC0016l = this.interactionSource;
            if (interfaceC0016l != null) {
                interfaceC0016l.mo17a(new InterfaceC0005a.a(bVar));
            }
            this.dragInteraction = null;
        }
    }

    /* renamed from: Q1 */
    public abstract Object mo6846Q1(@NotNull Function2<? super Function1<? super AbstractC1929o.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation);

    /* renamed from: R0 */
    public void mo6698R0(@NotNull C45868m pointerEvent, @NotNull EnumC45872o pass, long bounds) {
        if (this.enabled && this.pointerInputNode == null) {
            this.pointerInputNode = (InterfaceC45873o0) delegate(m7049T1());
        }
        InterfaceC45873o0 interfaceC45873o0 = this.pointerInputNode;
        if (interfaceC45873o0 != null) {
            interfaceC45873o0.mo6698R0(pointerEvent, pass, bounds);
        }
    }

    @NotNull
    /* renamed from: R1 */
    public final Function1<PointerInputChange, Boolean> m7047R1() {
        return this.canDrag;
    }

    /* renamed from: S1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: T1 */
    public final InterfaceC45873o0 m7049T1() {
        return C45869m0.m144482a(new b(null));
    }

    /* renamed from: U1 */
    public abstract void mo6847U1(long startedPosition);

    /* renamed from: V1 */
    public abstract void mo6848V1(long velocity);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: W1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7050W1(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.compose.foundation.gestures.AbstractC1933q.c
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.foundation.gestures.q$c r0 = (androidx.compose.foundation.gestures.AbstractC1933q.c) r0
            int r1 = r0.f9629g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9629g = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.q$c r0 = new androidx.compose.foundation.gestures.q$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f9627e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f9629g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.f9626d
            androidx.compose.foundation.gestures.q r5 = (androidx.compose.foundation.gestures.AbstractC1933q) r5
            kotlin.ResultKt.m122984b(r6)
            goto L50
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.m122984b(r6)
            a0.a$b r6 = r5.dragInteraction
            if (r6 == 0) goto L53
            a0.l r2 = r5.interactionSource
            if (r2 == 0) goto L50
            a0.a$a r4 = new a0.a$a
            r4.<init>(r6)
            r0.f9626d = r5
            r0.f9629g = r3
            java.lang.Object r6 = r2.mo18b(r4, r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            r6 = 0
            r5.dragInteraction = r6
        L53:
            l2.y$a r6 = p396l2.C42776y.INSTANCE
            long r0 = r6.m134908a()
            r5.mo6848V1(r0)
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractC1933q.m7050W1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: X1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7051X1(androidx.compose.foundation.gestures.AbstractC1929o.c r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.AbstractC1933q.d
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.gestures.q$d r0 = (androidx.compose.foundation.gestures.AbstractC1933q.d) r0
            int r1 = r0.f9635i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9635i = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.q$d r0 = new androidx.compose.foundation.gestures.q$d
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f9633g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f9635i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r6 = r0.f9632f
            a0.a$b r6 = (p002a0.InterfaceC0005a.b) r6
            java.lang.Object r7 = r0.f9631e
            androidx.compose.foundation.gestures.o$c r7 = (androidx.compose.foundation.gestures.AbstractC1929o.c) r7
            java.lang.Object r0 = r0.f9630d
            androidx.compose.foundation.gestures.q r0 = (androidx.compose.foundation.gestures.AbstractC1933q) r0
            kotlin.ResultKt.m122984b(r8)
            goto L84
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            java.lang.Object r6 = r0.f9631e
            r7 = r6
            androidx.compose.foundation.gestures.o$c r7 = (androidx.compose.foundation.gestures.AbstractC1929o.c) r7
            java.lang.Object r6 = r0.f9630d
            androidx.compose.foundation.gestures.q r6 = (androidx.compose.foundation.gestures.AbstractC1933q) r6
            kotlin.ResultKt.m122984b(r8)
            goto L6a
        L4d:
            kotlin.ResultKt.m122984b(r8)
            a0.a$b r8 = r6.dragInteraction
            if (r8 == 0) goto L6a
            a0.l r2 = r6.interactionSource
            if (r2 == 0) goto L6a
            a0.a$a r5 = new a0.a$a
            r5.<init>(r8)
            r0.f9630d = r6
            r0.f9631e = r7
            r0.f9635i = r4
            java.lang.Object r8 = r2.mo18b(r5, r0)
            if (r8 != r1) goto L6a
            goto L81
        L6a:
            a0.a$b r8 = new a0.a$b
            r8.<init>()
            a0.l r2 = r6.interactionSource
            if (r2 == 0) goto L86
            r0.f9630d = r6
            r0.f9631e = r7
            r0.f9632f = r8
            r0.f9635i = r3
            java.lang.Object r0 = r2.mo18b(r8, r0)
            if (r0 != r1) goto L82
        L81:
            return r1
        L82:
            r0 = r6
            r6 = r8
        L84:
            r8 = r6
            r6 = r0
        L86:
            r6.dragInteraction = r8
            long r7 = r7.getStartPoint()
            r6.mo6847U1(r7)
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractC1933q.m7051X1(androidx.compose.foundation.gestures.o$c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: Y1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7052Y1(androidx.compose.foundation.gestures.AbstractC1929o.d r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.compose.foundation.gestures.AbstractC1933q.e
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.foundation.gestures.q$e r0 = (androidx.compose.foundation.gestures.AbstractC1933q.e) r0
            int r1 = r0.f9640h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9640h = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.q$e r0 = new androidx.compose.foundation.gestures.q$e
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f9638f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f9640h
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r5 = r0.f9637e
            r6 = r5
            androidx.compose.foundation.gestures.o$d r6 = (androidx.compose.foundation.gestures.AbstractC1929o.d) r6
            java.lang.Object r5 = r0.f9636d
            androidx.compose.foundation.gestures.q r5 = (androidx.compose.foundation.gestures.AbstractC1933q) r5
            kotlin.ResultKt.m122984b(r7)
            goto L57
        L32:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3a:
            kotlin.ResultKt.m122984b(r7)
            a0.a$b r7 = r5.dragInteraction
            if (r7 == 0) goto L5a
            a0.l r2 = r5.interactionSource
            if (r2 == 0) goto L57
            a0.a$c r4 = new a0.a$c
            r4.<init>(r7)
            r0.f9636d = r5
            r0.f9637e = r6
            r0.f9640h = r3
            java.lang.Object r7 = r2.mo18b(r4, r0)
            if (r7 != r1) goto L57
            return r1
        L57:
            r7 = 0
            r5.dragInteraction = r7
        L5a:
            long r6 = r6.getVelocity()
            r5.mo6848V1(r6)
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractC1933q.m7052Y1(androidx.compose.foundation.gestures.o$d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: Z1 */
    public abstract boolean getStartDragImmediately();

    /* renamed from: a2 */
    public final void m7053a2() {
        this.isListeningForEvents = true;
        C84086k.m264625d(getCoroutineScope(), null, null, new f(null), 3, null);
    }

    /* renamed from: b2 */
    public final void m7054b2(@NotNull Function1<? super PointerInputChange, Boolean> canDrag, boolean enabled, InterfaceC0016l interactionSource, EnumC1906c0 orientationLock, boolean shouldResetPointerInputHandling) {
        InterfaceC45873o0 interfaceC45873o0;
        this.canDrag = canDrag;
        boolean z14 = true;
        if (this.enabled != enabled) {
            this.enabled = enabled;
            if (!enabled) {
                m7046P1();
                InterfaceC45873o0 interfaceC45873o02 = this.pointerInputNode;
                if (interfaceC45873o02 != null) {
                    undelegate(interfaceC45873o02);
                }
                this.pointerInputNode = null;
            }
            shouldResetPointerInputHandling = true;
        }
        if (!Intrinsics.m123810e(this.interactionSource, interactionSource)) {
            m7046P1();
            this.interactionSource = interactionSource;
        }
        if (this.orientationLock != orientationLock) {
            this.orientationLock = orientationLock;
        } else {
            z14 = shouldResetPointerInputHandling;
        }
        if (!z14 || (interfaceC45873o0 = this.pointerInputNode) == null) {
            return;
        }
        interfaceC45873o0.mo144500Y0();
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: m0 */
    public void mo6710m0() {
        InterfaceC45873o0 interfaceC45873o0 = this.pointerInputNode;
        if (interfaceC45873o0 != null) {
            interfaceC45873o0.mo6710m0();
        }
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        this.isListeningForEvents = false;
        m7046P1();
    }
}
