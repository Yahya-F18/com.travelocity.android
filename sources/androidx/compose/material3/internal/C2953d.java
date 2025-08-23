package androidx.compose.material3.internal;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.p019ui.Modifier;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.C76954t1;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42769r;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: AnchoredDraggable.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a>\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u001d\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a2\u0010\u000e\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u000b\u001a\u00028\u00002\b\b\u0002\u0010\r\u001a\u00020\fH\u0080@¢\u0006\u0004\b\u000e\u0010\u000f\u001aH\u0010\u0016\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0013H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018\"\u0004\b\u0000\u0010\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001ay\u0010'\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u0001*\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u001e\u001a\u00020\u001d2H\u0010&\u001aD\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110#¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b($\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00028\u00000%0\u0013H\u0000¢\u0006\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"", "T", "Lkotlin/Function1;", "Landroidx/compose/material3/internal/i;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Landroidx/compose/material3/internal/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/material3/internal/h;", "Landroidx/compose/material3/internal/e;", "targetValue", "", "velocity", "d", "(Landroidx/compose/material3/internal/e;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "Lkotlin/Function0;", "inputs", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "h", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/material3/internal/l;", "g", "()Landroidx/compose/material3/internal/l;", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "Ll2/r;", "Lkotlin/ParameterName;", "name", "size", "Ll2/b;", "constraints", "Lkotlin/Pair;", "anchors", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/internal/e;Landroidx/compose/foundation/gestures/c0;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/Modifier;", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material3.internal.d */
/* loaded from: classes.dex */
public final class C2953d {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\u008a@"}, m122960d2 = {"T", "Landroidx/compose/material3/internal/c;", "Landroidx/compose/material3/internal/h;", "anchors", "latestTarget", "", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.internal.AnchoredDraggableKt$animateTo$2", m123675f = "AnchoredDraggable.kt", m123676l = {685}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.internal.d$a */
    public static final class a<T> extends SuspendLambda implements Function4<InterfaceC2952c, InterfaceC2957h<T>, T, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f16935d;

        /* renamed from: e */
        public /* synthetic */ Object f16936e;

        /* renamed from: f */
        public /* synthetic */ Object f16937f;

        /* renamed from: g */
        public /* synthetic */ Object f16938g;

        /* renamed from: h */
        public final /* synthetic */ C2954e<T> f16939h;

        /* renamed from: i */
        public final /* synthetic */ float f16940i;

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "", "value", "velocity", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.internal.d$a$a, reason: collision with other inner class name */
        public static final class C89213a extends Lambda implements Function2<Float, Float, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2952c f16941d;

            /* renamed from: e */
            public final /* synthetic */ Ref.FloatRef f16942e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89213a(InterfaceC2952c interfaceC2952c, Ref.FloatRef floatRef) {
                super(2);
                this.f16941d = interfaceC2952c;
                this.f16942e = floatRef;
            }

            /* renamed from: a */
            public final void m11806a(float f14, float f15) {
                this.f16941d.mo11796a(f14, f15);
                this.f16942e.f160325d = f14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Float f14, Float f15) {
                m11806a(f14.floatValue(), f15.floatValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2954e<T> c2954e, float f14, Continuation<? super a> continuation) {
            super(4, continuation);
            this.f16939h = c2954e;
            this.f16940i = f14;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f16935d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC2952c interfaceC2952c = (InterfaceC2952c) this.f16936e;
                float fMo11855e = ((InterfaceC2957h) this.f16937f).mo11855e(this.f16938g);
                if (!Float.isNaN(fMo11855e)) {
                    Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fM11838w = Float.isNaN(this.f16939h.m11838w()) ? 0.0f : this.f16939h.m11838w();
                    floatRef.f160325d = fM11838w;
                    float f14 = this.f16940i;
                    InterfaceC76910i<Float> interfaceC76910iM11831p = this.f16939h.m11831p();
                    C89213a c89213a = new C89213a(interfaceC2952c, floatRef);
                    this.f16936e = null;
                    this.f16937f = null;
                    this.f16935d = 1;
                    if (C76954t1.m241105b(fM11838w, fMo11855e, f14, interfaceC76910iM11831p, c89213a, this) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function4
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC2952c interfaceC2952c, @NotNull InterfaceC2957h<T> interfaceC2957h, T t14, Continuation<? super Unit> continuation) {
            a aVar = new a(this.f16939h, this.f16940i, continuation);
            aVar.f16936e = interfaceC2952c;
            aVar.f16937f = interfaceC2957h;
            aVar.f16938g = t14;
            return aVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material3.internal.AnchoredDraggableKt", m123675f = "AnchoredDraggable.kt", m123676l = {713}, m123677m = "restartable")
    /* renamed from: androidx.compose.material3.internal.d$b */
    public static final class b<I> extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f16943d;

        /* renamed from: e */
        public int f16944e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16943d = obj;
            this.f16944e |= Integer.MIN_VALUE;
            return C2953d.m11804h(null, null, this);
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"I", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2", m123675f = "AnchoredDraggable.kt", m123676l = {715}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.internal.d$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f16945d;

        /* renamed from: e */
        public /* synthetic */ Object f16946e;

        /* renamed from: f */
        public final /* synthetic */ Function0<I> f16947f;

        /* renamed from: g */
        public final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f16948g;

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "", "I", "latestInputs", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material3.internal.d$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Ref.ObjectRef<InterfaceC84046b2> f16949d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f16950e;

            /* renamed from: f */
            public final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f16951f;

            /* compiled from: AnchoredDraggable.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"I", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1$2", m123675f = "AnchoredDraggable.kt", m123676l = {722}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material3.internal.d$c$a$a, reason: collision with other inner class name */
            public static final class C89214a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f16952d;

                /* renamed from: e */
                public final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f16953e;

                /* renamed from: f */
                public final /* synthetic */ I f16954f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC84103o0 f16955g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89214a(Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, I i14, InterfaceC84103o0 interfaceC84103o0, Continuation<? super C89214a> continuation) {
                    super(2, continuation);
                    this.f16953e = function2;
                    this.f16954f = i14;
                    this.f16955g = interfaceC84103o0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89214a(this.f16953e, this.f16954f, this.f16955g, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f16952d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        Function2<I, Continuation<? super Unit>, Object> function2 = this.f16953e;
                        I i15 = this.f16954f;
                        this.f16952d = 1;
                        if (function2.invoke(i15, this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    C84107p0.m264716c(this.f16955g, new C2951b());
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89214a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: AnchoredDraggable.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1", m123675f = "AnchoredDraggable.kt", m123676l = {718}, m123677m = "emit")
            /* renamed from: androidx.compose.material3.internal.d$c$a$b */
            public static final class b extends ContinuationImpl {

                /* renamed from: d */
                public Object f16956d;

                /* renamed from: e */
                public Object f16957e;

                /* renamed from: f */
                public Object f16958f;

                /* renamed from: g */
                public /* synthetic */ Object f16959g;

                /* renamed from: h */
                public final /* synthetic */ a<T> f16960h;

                /* renamed from: i */
                public int f16961i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(a<? super T> aVar, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f16960h = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f16959g = obj;
                    this.f16961i |= Integer.MIN_VALUE;
                    return this.f16960h.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(Ref.ObjectRef<InterfaceC84046b2> objectRef, InterfaceC84103o0 interfaceC84103o0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2) {
                this.f16949d = objectRef;
                this.f16950e = interfaceC84103o0;
                this.f16951f = function2;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(I r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof androidx.compose.material3.internal.C2953d.c.a.b
                    if (r0 == 0) goto L13
                    r0 = r8
                    androidx.compose.material3.internal.d$c$a$b r0 = (androidx.compose.material3.internal.C2953d.c.a.b) r0
                    int r1 = r0.f16961i
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f16961i = r1
                    goto L18
                L13:
                    androidx.compose.material3.internal.d$c$a$b r0 = new androidx.compose.material3.internal.d$c$a$b
                    r0.<init>(r6, r8)
                L18:
                    java.lang.Object r8 = r0.f16959g
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f16961i
                    r3 = 1
                    if (r2 == 0) goto L3b
                    if (r2 != r3) goto L33
                    java.lang.Object r6 = r0.f16958f
                    xv3.b2 r6 = (xv3.InterfaceC84046b2) r6
                    java.lang.Object r7 = r0.f16957e
                    java.lang.Object r6 = r0.f16956d
                    androidx.compose.material3.internal.d$c$a r6 = (androidx.compose.material3.internal.C2953d.c.a) r6
                    kotlin.ResultKt.m122984b(r8)
                    goto L5d
                L33:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L3b:
                    kotlin.ResultKt.m122984b(r8)
                    kotlin.jvm.internal.Ref$ObjectRef<xv3.b2> r8 = r6.f16949d
                    T r8 = r8.f160328d
                    xv3.b2 r8 = (xv3.InterfaceC84046b2) r8
                    if (r8 == 0) goto L5d
                    androidx.compose.material3.internal.b r2 = new androidx.compose.material3.internal.b
                    r2.<init>()
                    r8.mo264434d(r2)
                    r0.f16956d = r6
                    r0.f16957e = r7
                    r0.f16958f = r8
                    r0.f16961i = r3
                    java.lang.Object r8 = r8.mo264435l0(r0)
                    if (r8 != r1) goto L5d
                    return r1
                L5d:
                    kotlin.jvm.internal.Ref$ObjectRef<xv3.b2> r8 = r6.f16949d
                    xv3.o0 r0 = r6.f16950e
                    xv3.q0 r2 = xv3.EnumC84111q0.f346806g
                    androidx.compose.material3.internal.d$c$a$a r3 = new androidx.compose.material3.internal.d$c$a$a
                    kotlin.jvm.functions.Function2<I, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r6 = r6.f16951f
                    r1 = 0
                    r3.<init>(r6, r7, r0, r1)
                    r4 = 1
                    r5 = 0
                    xv3.b2 r6 = xv3.C84078i.m264603d(r0, r1, r2, r3, r4, r5)
                    r8.f160328d = r6
                    kotlin.Unit r6 = kotlin.Unit.f159932a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.C2953d.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f16947f = function0;
            this.f16948g = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c cVar = new c(this.f16947f, this.f16948g, continuation);
            cVar.f16946e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f16945d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f16946e;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(this.f16947f);
                a aVar = new a(objectRef, interfaceC84103o0, this.f16948g);
                this.f16945d = 1;
                if (interfaceC5604iM167632s.collect(aVar, this) == objM68194g) {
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

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC2957h<T> m11797a(@NotNull Function1<? super C2958i<T>, Unit> function1) {
        C2958i c2958i = new C2958i();
        function1.invoke(c2958i);
        return new MapDraggableAnchors(c2958i.m11858b());
    }

    /* renamed from: d */
    public static final <T> Object m11800d(@NotNull C2954e<T> c2954e, T t14, float f14, @NotNull Continuation<? super Unit> continuation) {
        Object objM11815k = C2954e.m11815k(c2954e, t14, null, new a(c2954e, f14, null), continuation, 2, null);
        return objM11815k == C23268a.m68194g() ? objM11815k : Unit.f159932a;
    }

    /* renamed from: e */
    public static /* synthetic */ Object m11801e(C2954e c2954e, Object obj, float f14, Continuation continuation, int i14, Object obj2) {
        if ((i14 & 2) != 0) {
            f14 = c2954e.m11837v();
        }
        return m11800d(c2954e, obj, f14, continuation);
    }

    @NotNull
    /* renamed from: f */
    public static final <T> Modifier m11802f(@NotNull Modifier modifier, @NotNull C2954e<T> c2954e, @NotNull EnumC1906c0 enumC1906c0, @NotNull Function2<? super C42769r, ? super C42753b, ? extends Pair<? extends InterfaceC2957h<T>, ? extends T>> function2) {
        return modifier.then(new DraggableAnchorsElement(c2954e, function2, enumC1906c0));
    }

    /* renamed from: g */
    public static final <T> MapDraggableAnchors<T> m11803g() {
        return new MapDraggableAnchors<>(C41077t.m123590j());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <I> java.lang.Object m11804h(kotlin.jvm.functions.Function0<? extends I> r4, kotlin.jvm.functions.Function2<? super I, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            boolean r0 = r6 instanceof androidx.compose.material3.internal.C2953d.b
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.material3.internal.d$b r0 = (androidx.compose.material3.internal.C2953d.b) r0
            int r1 = r0.f16944e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16944e = r1
            goto L18
        L13:
            androidx.compose.material3.internal.d$b r0 = new androidx.compose.material3.internal.d$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f16943d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f16944e
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r6)     // Catch: androidx.compose.material3.internal.C2951b -> L43
            goto L43
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r6)
            androidx.compose.material3.internal.d$c r6 = new androidx.compose.material3.internal.d$c     // Catch: androidx.compose.material3.internal.C2951b -> L43
            r2 = 0
            r6.<init>(r4, r5, r2)     // Catch: androidx.compose.material3.internal.C2951b -> L43
            r0.f16944e = r3     // Catch: androidx.compose.material3.internal.C2951b -> L43
            java.lang.Object r4 = xv3.C84107p0.m264718e(r6, r0)     // Catch: androidx.compose.material3.internal.C2951b -> L43
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.C2953d.m11804h(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
