package kotlin;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.maps.model.PinConfig;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import zv3.EnumC88742a;

/* compiled from: Merge.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003Bw\u0012B\u0010\r\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004¢\u0006\u0002\b\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001c\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0094@¢\u0006\u0004\b\u001c\u0010\u001dRP\u0010\r\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004¢\u0006\u0002\b\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lbw3/h;", "T", "R", "Lbw3/f;", "Lkotlin/Function3;", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "transform", "Law3/i;", CancelUrlParams.flow, "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lzv3/a;", "onBufferOverflow", "<init>", "(Lkotlin/jvm/functions/Function3;Law3/i;Lkotlin/coroutines/CoroutineContext;ILzv3/a;)V", "Lbw3/d;", PhoneLaunchActivity.TAG, "(Lkotlin/coroutines/CoroutineContext;ILzv3/a;)Lbw3/d;", "collector", "q", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "Lkotlin/jvm/functions/Function3;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bw3.h */
/* loaded from: classes11.dex */
public final class C7164h<T, R> extends AbstractC7162f<T, R> {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function3<InterfaceC5606j<? super R>, T, Continuation<? super Unit>, Object> transform;

    /* compiled from: Merge.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", m123675f = "Merge.kt", m123676l = {ConnectionResult.API_DISABLED}, m123677m = "invokeSuspend")
    /* renamed from: bw3.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f37316d;

        /* renamed from: e */
        public /* synthetic */ Object f37317e;

        /* renamed from: f */
        public final /* synthetic */ C7164h<T, R> f37318f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC5606j<R> f37319g;

        /* compiled from: Merge.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: bw3.h$a$a, reason: collision with other inner class name */
        public static final class C89331a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Ref.ObjectRef<InterfaceC84046b2> f37320d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f37321e;

            /* renamed from: f */
            public final /* synthetic */ C7164h<T, R> f37322f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC5606j<R> f37323g;

            /* compiled from: Merge.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", m123675f = "Merge.kt", m123676l = {30}, m123677m = "invokeSuspend")
            /* renamed from: bw3.h$a$a$a, reason: collision with other inner class name */
            public static final class C89332a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f37324d;

                /* renamed from: e */
                public final /* synthetic */ C7164h<T, R> f37325e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC5606j<R> f37326f;

                /* renamed from: g */
                public final /* synthetic */ T f37327g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89332a(C7164h<T, R> c7164h, InterfaceC5606j<? super R> interfaceC5606j, T t14, Continuation<? super C89332a> continuation) {
                    super(2, continuation);
                    this.f37325e = c7164h;
                    this.f37326f = interfaceC5606j;
                    this.f37327g = t14;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C89332a(this.f37325e, this.f37326f, this.f37327g, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f37324d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        Function3 function3 = this.f37325e.transform;
                        InterfaceC5606j<R> interfaceC5606j = this.f37326f;
                        T t14 = this.f37327g;
                        this.f37324d = 1;
                        if (function3.invoke(interfaceC5606j, t14, this) == objM68194g) {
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
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89332a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: Merge.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", m123675f = "Merge.kt", m123676l = {PinConfig.BITMAP_WIDTH_DP}, m123677m = "emit")
            /* renamed from: bw3.h$a$a$b */
            public static final class b extends ContinuationImpl {

                /* renamed from: d */
                public Object f37328d;

                /* renamed from: e */
                public Object f37329e;

                /* renamed from: f */
                public Object f37330f;

                /* renamed from: g */
                public /* synthetic */ Object f37331g;

                /* renamed from: h */
                public final /* synthetic */ C89331a<T> f37332h;

                /* renamed from: i */
                public int f37333i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(C89331a<? super T> c89331a, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f37332h = c89331a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f37331g = obj;
                    this.f37333i |= Integer.MIN_VALUE;
                    return this.f37332h.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C89331a(Ref.ObjectRef<InterfaceC84046b2> objectRef, InterfaceC84103o0 interfaceC84103o0, C7164h<T, R> c7164h, InterfaceC5606j<? super R> interfaceC5606j) {
                this.f37320d = objectRef;
                this.f37321e = interfaceC84103o0;
                this.f37322f = c7164h;
                this.f37323g = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof kotlin.C7164h.a.C89331a.b
                    if (r0 == 0) goto L13
                    r0 = r8
                    bw3.h$a$a$b r0 = (kotlin.C7164h.a.C89331a.b) r0
                    int r1 = r0.f37333i
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f37333i = r1
                    goto L18
                L13:
                    bw3.h$a$a$b r0 = new bw3.h$a$a$b
                    r0.<init>(r6, r8)
                L18:
                    java.lang.Object r8 = r0.f37331g
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f37333i
                    r3 = 1
                    if (r2 == 0) goto L3b
                    if (r2 != r3) goto L33
                    java.lang.Object r6 = r0.f37330f
                    xv3.b2 r6 = (xv3.InterfaceC84046b2) r6
                    java.lang.Object r7 = r0.f37329e
                    java.lang.Object r6 = r0.f37328d
                    bw3.h$a$a r6 = (kotlin.C7164h.a.C89331a) r6
                    kotlin.ResultKt.m122984b(r8)
                    goto L5d
                L33:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L3b:
                    kotlin.ResultKt.m122984b(r8)
                    kotlin.jvm.internal.Ref$ObjectRef<xv3.b2> r8 = r6.f37320d
                    T r8 = r8.f160328d
                    xv3.b2 r8 = (xv3.InterfaceC84046b2) r8
                    if (r8 == 0) goto L5d
                    kotlinx.coroutines.flow.internal.ChildCancelledException r2 = new kotlinx.coroutines.flow.internal.ChildCancelledException
                    r2.<init>()
                    r8.mo264434d(r2)
                    r0.f37328d = r6
                    r0.f37329e = r7
                    r0.f37330f = r8
                    r0.f37333i = r3
                    java.lang.Object r8 = r8.mo264435l0(r0)
                    if (r8 != r1) goto L5d
                    return r1
                L5d:
                    kotlin.jvm.internal.Ref$ObjectRef<xv3.b2> r8 = r6.f37320d
                    xv3.o0 r0 = r6.f37321e
                    xv3.q0 r2 = xv3.EnumC84111q0.f346806g
                    bw3.h$a$a$a r3 = new bw3.h$a$a$a
                    bw3.h<T, R> r1 = r6.f37322f
                    aw3.j<R> r6 = r6.f37323g
                    r4 = 0
                    r3.<init>(r1, r6, r7, r4)
                    r4 = 1
                    r5 = 0
                    r1 = 0
                    xv3.b2 r6 = xv3.C84078i.m264603d(r0, r1, r2, r3, r4, r5)
                    r8.f160328d = r6
                    kotlin.Unit r6 = kotlin.Unit.f159932a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C7164h.a.C89331a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C7164h<T, R> c7164h, InterfaceC5606j<? super R> interfaceC5606j, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f37318f = c7164h;
            this.f37319g = interfaceC5606j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f37318f, this.f37319g, continuation);
            aVar.f37317e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f37316d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f37317e;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                C7164h<T, R> c7164h = this.f37318f;
                InterfaceC5604i<S> interfaceC5604i = c7164h.com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams.flow java.lang.String;
                C89331a c89331a = new C89331a(objectRef, interfaceC84103o0, c7164h, this.f37319g);
                this.f37316d = 1;
                if (interfaceC5604i.collect(c89331a, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ C7164h(Function3 function3, InterfaceC5604i interfaceC5604i, CoroutineContext coroutineContext, int i14, EnumC88742a enumC88742a, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(function3, interfaceC5604i, (i15 & 4) != 0 ? EmptyCoroutineContext.f160155d : coroutineContext, (i15 & 8) != 0 ? -2 : i14, (i15 & 16) != 0 ? EnumC88742a.f367004d : enumC88742a);
    }

    @Override // kotlin.AbstractC7160d
    @NotNull
    /* renamed from: f */
    public AbstractC7160d<R> mo25588f(@NotNull CoroutineContext context, int capacity, @NotNull EnumC88742a onBufferOverflow) {
        return new C7164h(this.transform, this.com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams.flow java.lang.String, context, capacity, onBufferOverflow);
    }

    @Override // kotlin.AbstractC7162f
    /* renamed from: q */
    public Object mo30395q(@NotNull InterfaceC5606j<? super R> interfaceC5606j, @NotNull Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new a(this, interfaceC5606j, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7164h(@NotNull Function3<? super InterfaceC5606j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull CoroutineContext coroutineContext, int i14, @NotNull EnumC88742a enumC88742a) {
        super(interfaceC5604i, coroutineContext, i14, enumC88742a);
        this.transform = function3;
    }
}
