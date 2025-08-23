package androidx.compose.material3;

import androidx.compose.foundation.gestures.C1931p;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.gestures.InterfaceC1908d0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42765n;
import p396l2.C42770s;
import p421m1.C45868m;
import p421m1.C45869m0;
import p421m1.EnumC45872o;
import p421m1.InterfaceC45853e0;
import p421m1.InterfaceC45873o0;
import p421m1.PointerInputChange;
import p501p1.AbstractC59275j;
import p501p1.C59269h;
import p501p1.InterfaceC59256c1;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59306w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TimePicker.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ(\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u001c\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00103\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100R\u0014\u00106\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00067"}, m122960d2 = {"Landroidx/compose/material3/d;", "Lp1/j;", "Lp1/c1;", "Lp1/e;", "Lp1/w;", "Landroidx/compose/material3/a;", "state", "", "autoSwitchToMinute", "Landroidx/compose/material3/u1;", "selection", "<init>", "(Landroidx/compose/material3/a;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll2/r;", "size", "", "onRemeasured-ozmzZPI", "(J)V", "onRemeasured", "Lm1/m;", "pointerEvent", "Lm1/o;", "pass", "bounds", "R0", "(Lm1/m;Lm1/o;J)V", "m0", "()V", "Q1", "(Landroidx/compose/material3/a;ZI)V", "d", "Landroidx/compose/material3/a;", "e", "Z", PhoneLaunchActivity.TAG, "I", "", "g", "F", "offsetX", "h", "offsetY", "Ll2/n;", "i", "J", "center", "Lm1/o0;", "j", "Lm1/o0;", "pointerInputTapNode", "k", "pointerInputDragNode", "P1", "()F", "maxDist", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.d */
/* loaded from: classes.dex */
public final class C2931d extends AbstractC59275j implements InterfaceC59256c1, InterfaceC59260e, InterfaceC59306w {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public C2921a state;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean autoSwitchToMinute;

    /* renamed from: f, reason: from kotlin metadata */
    public int selection;

    /* renamed from: g, reason: from kotlin metadata */
    public float offsetX;

    /* renamed from: h, reason: from kotlin metadata */
    public float offsetY;

    /* renamed from: i, reason: from kotlin metadata */
    public long center;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC45873o0 pointerInputTapNode;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC45873o0 pointerInputDragNode;

    /* compiled from: TimePicker.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1", m123675f = "TimePicker.kt", m123676l = {1456}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f16623d;

        /* renamed from: e */
        public /* synthetic */ Object f16624e;

        /* compiled from: TimePicker.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material3.d$a$a, reason: collision with other inner class name */
        public static final class C89206a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ C2931d f16626d;

            /* compiled from: TimePicker.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$1$1", m123675f = "TimePicker.kt", m123676l = {1462}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material3.d$a$a$a, reason: collision with other inner class name */
            public static final class C89207a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f16627d;

                /* renamed from: e */
                public final /* synthetic */ C2931d f16628e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89207a(C2931d c2931d, Continuation<? super C89207a> continuation) {
                    super(2, continuation);
                    this.f16628e = c2931d;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89207a(this.f16628e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f16627d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        if (this.f16628e.autoSwitchToMinute) {
                            this.f16628e.state.mo11536c(C3003u1.INSTANCE.m12076b());
                        }
                        C2921a c2921a = this.f16628e.state;
                        this.f16627d = 1;
                        if (c2921a.m11548x(this) == objM68194g) {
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
                    return ((C89207a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89206a(C2931d c2931d) {
                super(0);
                this.f16626d = c2931d;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C84086k.m264625d(this.f16626d.getCoroutineScope(), null, null, new C89207a(this.f16626d, null), 3, null);
            }
        }

        /* compiled from: TimePicker.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lm1/x;", "<anonymous parameter 0>", "Ld1/g;", "dragAmount", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.d$a$b */
        public static final class b extends Lambda implements Function2<PointerInputChange, C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C2931d f16629d;

            /* compiled from: TimePicker.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$2$1", m123675f = "TimePicker.kt", m123676l = {1469}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material3.d$a$b$a, reason: collision with other inner class name */
            public static final class C89208a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f16630d;

                /* renamed from: e */
                public final /* synthetic */ C2931d f16631e;

                /* renamed from: f */
                public final /* synthetic */ long f16632f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89208a(C2931d c2931d, long j14, Continuation<? super C89208a> continuation) {
                    super(2, continuation);
                    this.f16631e = c2931d;
                    this.f16632f = j14;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89208a(this.f16631e, this.f16632f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f16630d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        this.f16631e.offsetX += C21061g.m61896m(this.f16632f);
                        this.f16631e.offsetY += C21061g.m61897n(this.f16632f);
                        C2921a c2921a = this.f16631e.state;
                        float fM12055e = C3000t1.m12055e(this.f16631e.offsetY - C42765n.m134811k(this.f16631e.center), this.f16631e.offsetX - C42765n.m134810j(this.f16631e.center));
                        this.f16630d = 1;
                        if (C2921a.m11530z(c2921a, fM12055e, false, this, 2, null) == objM68194g) {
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
                    return ((C89208a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2931d c2931d) {
                super(2);
                this.f16629d = c2931d;
            }

            /* renamed from: a */
            public final void m11617a(@NotNull PointerInputChange pointerInputChange, long j14) {
                C84086k.m264625d(this.f16629d.getCoroutineScope(), null, null, new C89208a(this.f16629d, j14, null), 3, null);
                C3000t1.m12057g(this.f16629d.state, this.f16629d.offsetX, this.f16629d.offsetY, this.f16629d.m11615P1(), this.f16629d.center);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange, C21061g c21061g) {
                m11617a(pointerInputChange, c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = C2931d.this.new a(continuation);
            aVar.f16624e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f16623d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f16624e;
                C89206a c89206a = new C89206a(C2931d.this);
                b bVar = new b(C2931d.this);
                this.f16623d = 1;
                if (C1931p.m6986h(interfaceC45853e0, null, c89206a, null, bVar, this, 5, null) == objM68194g) {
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
            return ((a) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TimePicker.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.ClockDialNode$pointerInputTapNode$1", m123675f = "TimePicker.kt", m123676l = {1439}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.d$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f16633d;

        /* renamed from: e */
        public /* synthetic */ Object f16634e;

        /* compiled from: TimePicker.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/gestures/d0;", "Ld1/g;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d0;Ld1/g;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$1", m123675f = "TimePicker.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material3.d$b$a */
        public static final class a extends SuspendLambda implements Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f16636d;

            /* renamed from: e */
            public /* synthetic */ long f16637e;

            /* renamed from: f */
            public final /* synthetic */ C2931d f16638f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2931d c2931d, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f16638f = c2931d;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC1908d0 interfaceC1908d0, C21061g c21061g, Continuation<? super Unit> continuation) {
                return m279766invoked4ec7I(interfaceC1908d0, c21061g.getPackedValue(), continuation);
            }

            /* renamed from: invoke-d-4ec7I, reason: not valid java name */
            public final Object m279766invoked4ec7I(@NotNull InterfaceC1908d0 interfaceC1908d0, long j14, Continuation<? super Unit> continuation) {
                a aVar = new a(this.f16638f, continuation);
                aVar.f16637e = j14;
                return aVar.invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f16636d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                long j14 = this.f16637e;
                this.f16638f.offsetX = C21061g.m61896m(j14);
                this.f16638f.offsetY = C21061g.m61897n(j14);
                return Unit.f159932a;
            }
        }

        /* compiled from: TimePicker.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.d$b$b, reason: collision with other inner class name */
        public static final class C89209b extends Lambda implements Function1<C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C2931d f16639d;

            /* compiled from: TimePicker.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$2$1", m123675f = "TimePicker.kt", m123676l = {1446}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material3.d$b$b$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f16640d;

                /* renamed from: e */
                public final /* synthetic */ C2931d f16641e;

                /* renamed from: f */
                public final /* synthetic */ long f16642f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C2931d c2931d, long j14, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f16641e = c2931d;
                    this.f16642f = j14;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f16641e, this.f16642f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f16640d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C2921a c2921a = this.f16641e.state;
                        float fM61896m = C21061g.m61896m(this.f16642f);
                        float fM61897n = C21061g.m61897n(this.f16642f);
                        float fM11615P1 = this.f16641e.m11615P1();
                        boolean z14 = this.f16641e.autoSwitchToMinute;
                        long j14 = this.f16641e.center;
                        this.f16640d = 1;
                        if (C3000t1.m12058h(c2921a, fM61896m, fM61897n, fM11615P1, z14, j14, this) == objM68194g) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89209b(C2931d c2931d) {
                super(1);
                this.f16639d = c2931d;
            }

            /* renamed from: a */
            public final void m11618a(long j14) {
                C84086k.m264625d(this.f16639d.getCoroutineScope(), null, null, new a(this.f16639d, j14, null), 3, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
                m11618a(c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = C2931d.this.new b(continuation);
            bVar.f16634e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f16633d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f16634e;
                a aVar = new a(C2931d.this, null);
                C89209b c89209b = new C89209b(C2931d.this);
                this.f16633d = 1;
                if (C1934q0.m7069j(interfaceC45853e0, null, null, aVar, c89209b, this, 3, null) == objM68194g) {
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

    /* compiled from: TimePicker.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.ClockDialNode$updateNode$1", m123675f = "TimePicker.kt", m123676l = {1503}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.d$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f16643d;

        /* renamed from: e */
        public final /* synthetic */ C2921a f16644e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2921a c2921a, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f16644e = c2921a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.f16644e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f16643d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2921a c2921a = this.f16644e;
                this.f16643d = 1;
                if (c2921a.m11542r(this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ C2931d(C2921a c2921a, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2921a, z14, i14);
    }

    /* renamed from: P1 */
    public final float m11615P1() {
        return C59269h.m185267i(this).mo6765w1(C3000t1.f17466h);
    }

    /* renamed from: Q1 */
    public final void m11616Q1(@NotNull C2921a state, boolean autoSwitchToMinute, int selection) {
        this.state = state;
        this.autoSwitchToMinute = autoSwitchToMinute;
        if (C3003u1.m12072d(this.selection, selection)) {
            return;
        }
        this.selection = selection;
        C84086k.m264625d(getCoroutineScope(), null, null, new c(state, null), 3, null);
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: R0 */
    public void mo6698R0(@NotNull C45868m pointerEvent, @NotNull EnumC45872o pass, long bounds) {
        this.pointerInputTapNode.mo6698R0(pointerEvent, pass, bounds);
        this.pointerInputDragNode.mo6698R0(pointerEvent, pass, bounds);
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: m0 */
    public void mo6710m0() {
        this.pointerInputTapNode.mo6710m0();
        this.pointerInputDragNode.mo6710m0();
    }

    @Override // p501p1.InterfaceC59306w
    /* renamed from: onRemeasured-ozmzZPI */
    public void mo279716onRemeasuredozmzZPI(long size) {
        this.center = C42770s.m134852b(size);
    }

    public C2931d(C2921a c2921a, boolean z14, int i14) {
        this.state = c2921a;
        this.autoSwitchToMinute = z14;
        this.selection = i14;
        this.center = C42765n.INSTANCE.m134818a();
        this.pointerInputTapNode = (InterfaceC45873o0) delegate(C45869m0.m144482a(new b(null)));
        this.pointerInputDragNode = (InterfaceC45873o0) delegate(C45869m0.m144482a(new a(null)));
    }
}
