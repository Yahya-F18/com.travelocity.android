package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21063i;
import p165d1.C21067m;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.C42769r;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: AnimateAsState.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aY\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aR\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\u0001\u001a\u00020\r2\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001aO\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0001\u001a\u00020\u00102\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aR\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u0001\u001a\u00020\u00132\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00130\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u007f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u0016\"\b\b\u0001\u0010\u0018*\u00020\u00172\u0006\u0010\u0001\u001a\u00028\u00002\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\"\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00000\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001f\"\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001f\"\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f\"\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001f\"\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001f\"\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001f\"\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020+0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00060²\u0006*\u0010.\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0016\"\b\b\u0001\u0010\u0018*\u00020\u00178\nX\u008a\u0084\u0002²\u0006\"\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0016\"\b\b\u0001\u0010\u0018*\u00020\u00178\nX\u008a\u0084\u0002"}, m122960d2 = {"", "targetValue", "Lv/i;", "animationSpec", "visibilityThreshold", "", PillElement.JSON_PROPERTY_LABEL, "Lkotlin/Function1;", "", "finishedListener", "Ln0/d3;", "d", "(FLv/i;FLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Ln0/d3;", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FLv/i;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Ln0/d3;", "", "e", "(ILv/i;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Ln0/d3;", "Ll2/n;", PhoneLaunchActivity.TAG, "(JLv/i;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Ln0/d3;", "T", "Lv/q;", "V", "Lv/z1;", "typeConverter", "g", "(Ljava/lang/Object;Lv/z1;Lv/i;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Ln0/d3;", "Lv/o1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/o1;", "defaultAnimation", "b", "dpDefaultSpring", "Ld1/m;", "sizeDefaultSpring", "Ld1/g;", "offsetDefaultSpring", "Ld1/i;", "rectDefaultSpring", "intDefaultSpring", "intOffsetDefaultSpring", "Ll2/r;", "h", "intSizeDefaultSpring", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "animSpec", "animation-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.c */
/* loaded from: classes.dex */
public final class C76886c {

    /* renamed from: a */
    @NotNull
    public static final C76936o1<Float> f312108a = C76914j.m240972l(0.0f, 0.0f, null, 7, null);

    /* renamed from: b */
    @NotNull
    public static final C76936o1<C42759h> f312109b = C76914j.m240972l(0.0f, 0.0f, C42759h.m134760k(C76945q2.m241073a(C42759h.INSTANCE)), 3, null);

    /* renamed from: c */
    @NotNull
    public static final C76936o1<C21067m> f312110c = C76914j.m240972l(0.0f, 0.0f, C21067m.m61962c(C76945q2.m241076d(C21067m.INSTANCE)), 3, null);

    /* renamed from: d */
    @NotNull
    public static final C76936o1<C21061g> f312111d = C76914j.m240972l(0.0f, 0.0f, C21061g.m61887d(C76945q2.m241075c(C21061g.INSTANCE)), 3, null);

    /* renamed from: e */
    @NotNull
    public static final C76936o1<C21063i> f312112e = C76914j.m240972l(0.0f, 0.0f, C76945q2.m241079g(C21063i.INSTANCE), 3, null);

    /* renamed from: f */
    @NotNull
    public static final C76936o1<Integer> f312113f = C76914j.m240972l(0.0f, 0.0f, Integer.valueOf(C76945q2.m241074b(IntCompanionObject.f160316a)), 3, null);

    /* renamed from: g */
    @NotNull
    public static final C76936o1<C42765n> f312114g = C76914j.m240972l(0.0f, 0.0f, C42765n.m134802b(C76945q2.m241077e(C42765n.INSTANCE)), 3, null);

    /* renamed from: h */
    @NotNull
    public static final C76936o1<C42769r> f312115h = C76914j.m240972l(0.0f, 0.0f, C42769r.m134841b(C76945q2.m241078f(C42769r.INSTANCE)), 3, null);

    /* compiled from: AnimateAsState.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Lv/q;", "V", "", "invoke", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.c$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC88748g<T> f312116d;

        /* renamed from: e */
        public final /* synthetic */ T f312117e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC88748g<T> interfaceC88748g, T t14) {
            super(0);
            this.f312116d = interfaceC88748g;
            this.f312117e = t14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f312116d.mo136338j(this.f312117e);
        }
    }

    /* compiled from: AnimateAsState.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lv/q;", "V", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1", m123675f = "AnimateAsState.kt", m123676l = {419}, m123677m = "invokeSuspend")
    /* renamed from: v.c$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f312118d;

        /* renamed from: e */
        public int f312119e;

        /* renamed from: f */
        public /* synthetic */ Object f312120f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC88748g<T> f312121g;

        /* renamed from: h */
        public final /* synthetic */ C76878a<T, V> f312122h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53426d3<InterfaceC76910i<T>> f312123i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53426d3<Function1<T, Unit>> f312124j;

        /* compiled from: AnimateAsState.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lv/q;", "V", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1", m123675f = "AnimateAsState.kt", m123676l = {428}, m123677m = "invokeSuspend")
        /* renamed from: v.c$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f312125d;

            /* renamed from: e */
            public final /* synthetic */ T f312126e;

            /* renamed from: f */
            public final /* synthetic */ C76878a<T, V> f312127f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53426d3<InterfaceC76910i<T>> f312128g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53426d3<Function1<T, Unit>> f312129h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(T t14, C76878a<T, V> c76878a, InterfaceC53426d3<? extends InterfaceC76910i<T>> interfaceC53426d3, InterfaceC53426d3<? extends Function1<? super T, Unit>> interfaceC53426d32, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f312126e = t14;
                this.f312127f = c76878a;
                this.f312128g = interfaceC53426d3;
                this.f312129h = interfaceC53426d32;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f312126e, this.f312127f, this.f312128g, this.f312129h, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                a aVar;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f312125d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (!Intrinsics.m123810e(this.f312126e, this.f312127f.m240820l())) {
                        C76878a<T, V> c76878a = this.f312127f;
                        T t14 = this.f312126e;
                        InterfaceC76910i interfaceC76910iM240895i = C76886c.m240895i(this.f312128g);
                        this.f312125d = 1;
                        aVar = this;
                        if (C76878a.m240813g(c76878a, t14, interfaceC76910iM240895i, null, null, aVar, 12, null) == objM68194g) {
                            return objM68194g;
                        }
                    }
                    return Unit.f159932a;
                }
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                aVar = this;
                Function1 function1M240894h = C76886c.m240894h(aVar.f312129h);
                if (function1M240894h != null) {
                    function1M240894h.invoke(aVar.f312127f.m240822n());
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC88748g<T> interfaceC88748g, C76878a<T, V> c76878a, InterfaceC53426d3<? extends InterfaceC76910i<T>> interfaceC53426d3, InterfaceC53426d3<? extends Function1<? super T, Unit>> interfaceC53426d32, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f312121g = interfaceC88748g;
            this.f312122h = c76878a;
            this.f312123i = interfaceC53426d3;
            this.f312124j = interfaceC53426d32;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f312121g, this.f312122h, this.f312123i, this.f312124j, continuation);
            bVar.f312120f = obj;
            return bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0039 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0037 -> B:12:0x003a). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.f312119e
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r11.f312118d
                zv3.i r1 = (zv3.InterfaceC88750i) r1
                java.lang.Object r3 = r11.f312120f
                xv3.o0 r3 = (xv3.InterfaceC84103o0) r3
                kotlin.ResultKt.m122984b(r12)
                goto L3a
            L17:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1f:
                kotlin.ResultKt.m122984b(r12)
                java.lang.Object r12 = r11.f312120f
                xv3.o0 r12 = (xv3.InterfaceC84103o0) r12
                zv3.g<T> r1 = r11.f312121g
                zv3.i r1 = r1.iterator()
                r3 = r12
            L2d:
                r11.f312120f = r3
                r11.f312118d = r1
                r11.f312119e = r2
                java.lang.Object r12 = r1.mo278881a(r11)
                if (r12 != r0) goto L3a
                return r0
            L3a:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 == 0) goto L6a
                java.lang.Object r12 = r1.next()
                zv3.g<T> r4 = r11.f312121g
                java.lang.Object r4 = r4.mo278858n()
                java.lang.Object r4 = zv3.C88752k.m278932f(r4)
                if (r4 != 0) goto L54
                r6 = r12
                goto L55
            L54:
                r6 = r4
            L55:
                v.c$b$a r5 = new v.c$b$a
                v.a<T, V> r7 = r11.f312122h
                n0.d3<v.i<T>> r8 = r11.f312123i
                n0.d3<kotlin.jvm.functions.Function1<T, kotlin.Unit>> r9 = r11.f312124j
                r10 = 0
                r5.<init>(r6, r7, r8, r9, r10)
                r7 = 3
                r8 = 0
                r4 = 0
                r6 = r5
                r5 = 0
                xv3.C84078i.m264603d(r3, r4, r5, r6, r7, r8)
                goto L2d
            L6a:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C76886c.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC53426d3<C42759h> m240889c(float f14, InterfaceC76910i<C42759h> interfaceC76910i, String str, Function1<? super C42759h, Unit> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 2) != 0) {
            interfaceC76910i = f312109b;
        }
        InterfaceC76910i<C42759h> interfaceC76910i2 = interfaceC76910i;
        if ((i15 & 4) != 0) {
            str = "DpAnimation";
        }
        String str2 = str;
        if ((i15 & 8) != 0) {
            function1 = null;
        }
        Function1<? super C42759h, Unit> function12 = function1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1407150062, i14, -1, "androidx.compose.animation.core.animateDpAsState (AnimateAsState.kt:113)");
        }
        int i16 = i14 << 6;
        InterfaceC53426d3<C42759h> interfaceC53426d3M240893g = m240893g(C42759h.m134760k(f14), C76885b2.m240864g(C42759h.INSTANCE), interfaceC76910i2, null, str2, function12, interfaceC3048a, (i14 & 14) | ((i14 << 3) & 896) | (57344 & i16) | (i16 & 458752), 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53426d3M240893g;
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC53426d3<Float> m240890d(float f14, InterfaceC76910i<Float> interfaceC76910i, float f15, String str, Function1<? super Float, Unit> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 2) != 0) {
            interfaceC76910i = f312108a;
        }
        if ((i15 & 4) != 0) {
            f15 = 0.01f;
        }
        if ((i15 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        Function1<? super Float, Unit> function12 = (i15 & 16) != 0 ? null : function1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(668842840, i14, -1, "androidx.compose.animation.core.animateFloatAsState (AnimateAsState.kt:68)");
        }
        if (interfaceC76910i == f312108a) {
            interfaceC3048a.mo12271u(1125598679);
            boolean z14 = (((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12277w(f15)) || (i14 & 384) == 256;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C76914j.m240972l(0.0f, 0.0f, Float.valueOf(f15), 3, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC76910i = (C76936o1) objMo12199O;
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1125708605);
            interfaceC3048a.mo12262r();
        }
        InterfaceC76910i<Float> interfaceC76910i2 = interfaceC76910i;
        Float fValueOf = Float.valueOf(f14);
        InterfaceC76972z1<Float, C76926m> interfaceC76972z1M240862e = C76885b2.m240862e(FloatCompanionObject.f160314a);
        Float fValueOf2 = Float.valueOf(f15);
        int i16 = i14 << 3;
        InterfaceC53426d3<Float> interfaceC53426d3M240893g = m240893g(fValueOf, interfaceC76972z1M240862e, interfaceC76910i2, fValueOf2, str2, function12, interfaceC3048a, (i14 & 14) | (i16 & 7168) | (57344 & i16) | (i16 & 458752), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53426d3M240893g;
    }

    @NotNull
    /* renamed from: e */
    public static final InterfaceC53426d3<Integer> m240891e(int i14, InterfaceC76910i<Integer> interfaceC76910i, String str, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        if ((i16 & 2) != 0) {
            interfaceC76910i = f312113f;
        }
        InterfaceC76910i<Integer> interfaceC76910i2 = interfaceC76910i;
        if ((i16 & 4) != 0) {
            str = "IntAnimation";
        }
        String str2 = str;
        if ((i16 & 8) != 0) {
            function1 = null;
        }
        Function1<? super Integer, Unit> function12 = function1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(428074472, i15, -1, "androidx.compose.animation.core.animateIntAsState (AnimateAsState.kt:273)");
        }
        int i17 = i15 << 6;
        InterfaceC53426d3<Integer> interfaceC53426d3M240893g = m240893g(Integer.valueOf(i14), C76885b2.m240863f(IntCompanionObject.f160316a), interfaceC76910i2, null, str2, function12, interfaceC3048a, (i15 & 14) | ((i15 << 3) & 896) | (57344 & i17) | (i17 & 458752), 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53426d3M240893g;
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC53426d3<C42765n> m240892f(long j14, InterfaceC76910i<C42765n> interfaceC76910i, String str, Function1<? super C42765n, Unit> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 2) != 0) {
            interfaceC76910i = f312114g;
        }
        InterfaceC76910i<C42765n> interfaceC76910i2 = interfaceC76910i;
        if ((i15 & 4) != 0) {
            str = "IntOffsetAnimation";
        }
        String str2 = str;
        if ((i15 & 8) != 0) {
            function1 = null;
        }
        Function1<? super C42765n, Unit> function12 = function1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-696782904, i14, -1, "androidx.compose.animation.core.animateIntOffsetAsState (AnimateAsState.kt:313)");
        }
        int i16 = i14 << 6;
        InterfaceC53426d3<C42765n> interfaceC53426d3M240893g = m240893g(C42765n.m134802b(j14), C76885b2.m240866i(C42765n.INSTANCE), interfaceC76910i2, null, str2, function12, interfaceC3048a, (i14 & 14) | ((i14 << 3) & 896) | (57344 & i16) | (i16 & 458752), 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53426d3M240893g;
    }

    @NotNull
    /* renamed from: g */
    public static final <T, V extends AbstractC76942q> InterfaceC53426d3<T> m240893g(T t14, @NotNull InterfaceC76972z1<T, V> interfaceC76972z1, InterfaceC76910i<T> interfaceC76910i, T t15, String str, Function1<? super T, Unit> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC76910i<T> interfaceC76910iM240971k;
        InterfaceC88748g interfaceC88748g;
        if ((i15 & 4) != 0) {
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C76914j.m240972l(0.0f, 0.0f, null, 7, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC76910iM240971k = (C76936o1) objMo12199O;
        } else {
            interfaceC76910iM240971k = interfaceC76910i;
        }
        T t16 = (i15 & 8) != 0 ? null : t15;
        String str2 = (i15 & 16) != 0 ? "ValueAnimation" : str;
        Function1<? super T, Unit> function12 = (i15 & 32) != 0 ? null : function1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1994373980, i14, -1, "androidx.compose.animation.core.animateValueAsState (AnimateAsState.kt:397)");
        }
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new C76878a(t14, interfaceC76972z1, t16, str2);
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        C76878a c76878a = (C76878a) objMo12199O3;
        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(function12, interfaceC3048a, (i14 >> 15) & 14);
        if (t16 != null && (interfaceC76910iM240971k instanceof C76936o1)) {
            C76936o1 c76936o1 = (C76936o1) interfaceC76910iM240971k;
            if (!Intrinsics.m123810e(c76936o1.m241066h(), t16)) {
                interfaceC76910iM240971k = C76914j.m240971k(c76936o1.getDampingRatio(), c76936o1.getStiffness(), t16);
            }
        }
        InterfaceC53426d3 interfaceC53426d3M167631r2 = C53493s2.m167631r(interfaceC76910iM240971k, interfaceC3048a, 0);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = C88751j.m278926b(-1, null, null, 6, null);
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        InterfaceC88748g interfaceC88748g2 = (InterfaceC88748g) objMo12199O4;
        boolean zMo12203Q = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12203Q(t14)) || (i14 & 6) == 4) | interfaceC3048a.mo12203Q(interfaceC88748g2);
        Object objMo12199O5 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
            objMo12199O5 = new a(interfaceC88748g2, t14);
            interfaceC3048a.mo12187I(objMo12199O5);
        }
        C90423g0.m167429i((Function0) objMo12199O5, interfaceC3048a, 0);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(interfaceC88748g2) | interfaceC3048a.mo12203Q(c76878a) | interfaceC3048a.mo12268t(interfaceC53426d3M167631r2) | interfaceC3048a.mo12268t(interfaceC53426d3M167631r);
        Object objMo12199O6 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O6 == companion.m12453a()) {
            interfaceC88748g = interfaceC88748g2;
            Object bVar = new b(interfaceC88748g, c76878a, interfaceC53426d3M167631r2, interfaceC53426d3M167631r, null);
            interfaceC3048a.mo12187I(bVar);
            objMo12199O6 = bVar;
        } else {
            interfaceC88748g = interfaceC88748g2;
        }
        C90423g0.m167427g(interfaceC88748g, (Function2) objMo12199O6, interfaceC3048a, 0);
        InterfaceC53426d3<T> interfaceC53426d3M240816h = (InterfaceC53426d3) interfaceC53449i1.getValue();
        if (interfaceC53426d3M240816h == null) {
            interfaceC53426d3M240816h = c76878a.m240816h();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53426d3M240816h;
    }

    /* renamed from: h */
    public static final <T> Function1<T, Unit> m240894h(InterfaceC53426d3<? extends Function1<? super T, Unit>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: i */
    public static final <T> InterfaceC76910i<T> m240895i(InterfaceC53426d3<? extends InterfaceC76910i<T>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }
}
