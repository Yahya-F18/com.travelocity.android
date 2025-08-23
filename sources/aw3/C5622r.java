package aw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import cw3.C20875c0;
import du3.C23268a;
import kotlin.C7169m;
import kotlin.C7174r;
import kotlin.Metadata;
import kotlin.OverloadResolutionByLambdaReturnType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;
import zv3.C88752k;
import zv3.InterfaceC88761t;

/* compiled from: Delay.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a9\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\b\u001a-\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u0005\u001a-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u0005¨\u0006\u000f"}, m122960d2 = {"T", "Law3/i;", "", "timeoutMillis", "b", "(Law3/i;J)Law3/i;", "Lkotlin/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Law3/i;Lkotlin/jvm/functions/Function1;)Law3/i;", "timeoutMillisSelector", "e", "Lkotlin/time/Duration;", "timeout", PhoneLaunchActivity.TAG, "g", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension
/* renamed from: aw3.r */
/* loaded from: classes11.dex */
public final /* synthetic */ class C5622r {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Delay.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lxv3/o0;", "Law3/j;", "downstream", "", "<anonymous>", "(Lxv3/o0;Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", m123675f = "Delay.kt", m123676l = {215, 415}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: aw3.r$a */
    public static final class a<T> extends SuspendLambda implements Function3<InterfaceC84103o0, InterfaceC5606j<? super T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f29872d;

        /* renamed from: e */
        public Object f29873e;

        /* renamed from: f */
        public int f29874f;

        /* renamed from: g */
        public /* synthetic */ Object f29875g;

        /* renamed from: h */
        public /* synthetic */ Object f29876h;

        /* renamed from: i */
        public final /* synthetic */ Function1<T, Long> f29877i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC5604i<T> f29878j;

        /* compiled from: Delay.kt */
        @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", m123675f = "Delay.kt", m123676l = {226}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: aw3.r$a$a, reason: collision with other inner class name */
        public static final class C89301a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f29879d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC5606j<T> f29880e;

            /* renamed from: f */
            public final /* synthetic */ Ref.ObjectRef<Object> f29881f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89301a(InterfaceC5606j<? super T> interfaceC5606j, Ref.ObjectRef<Object> objectRef, Continuation<? super C89301a> continuation) {
                super(1, continuation);
                this.f29880e = interfaceC5606j;
                this.f29881f = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C89301a(this.f29880e, this.f29881f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f29879d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5606j<T> interfaceC5606j = this.f29880e;
                    C20875c0 c20875c0 = C7174r.f37368a;
                    T t14 = this.f29881f.f160328d;
                    if (t14 == c20875c0) {
                        t14 = null;
                    }
                    this.f29879d = 1;
                    if (interfaceC5606j.emit(t14, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                this.f29881f.f160328d = null;
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((C89301a) create(continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: Delay.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lzv3/k;", "", "value", "", "<anonymous>", "(Lzv3/k;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", m123675f = "Delay.kt", m123676l = {236}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: aw3.r$a$b */
        public static final class b extends SuspendLambda implements Function2<C88752k<? extends Object>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public Object f29882d;

            /* renamed from: e */
            public int f29883e;

            /* renamed from: f */
            public /* synthetic */ Object f29884f;

            /* renamed from: g */
            public final /* synthetic */ Ref.ObjectRef<Object> f29885g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC5606j<T> f29886h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Ref.ObjectRef<Object> objectRef, InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f29885g = objectRef;
                this.f29886h = interfaceC5606j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.f29885g, this.f29886h, continuation);
                bVar.f29884f = obj;
                return bVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(C88752k<? extends Object> c88752k, Continuation<? super Unit> continuation) {
                return m25765m(c88752k.getHolder(), continuation);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Ref.ObjectRef<Object> objectRef;
                Ref.ObjectRef<Object> objectRef2;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f29883e;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    T t14 = (T) ((C88752k) this.f29884f).getHolder();
                    objectRef = this.f29885g;
                    boolean z14 = t14 instanceof C88752k.c;
                    if (!z14) {
                        objectRef.f160328d = t14;
                    }
                    InterfaceC5606j<T> interfaceC5606j = this.f29886h;
                    if (z14) {
                        Throwable thM278931e = C88752k.m278931e(t14);
                        if (thM278931e != null) {
                            throw thM278931e;
                        }
                        Object obj2 = objectRef.f160328d;
                        if (obj2 != null) {
                            if (obj2 == C7174r.f37368a) {
                                obj2 = null;
                            }
                            this.f29884f = t14;
                            this.f29882d = objectRef;
                            this.f29883e = 1;
                            if (interfaceC5606j.emit(obj2, this) == objM68194g) {
                                return objM68194g;
                            }
                            objectRef2 = objectRef;
                        }
                        objectRef.f160328d = (T) C7174r.f37370c;
                    }
                    return Unit.f159932a;
                }
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef2 = (Ref.ObjectRef) this.f29882d;
                ResultKt.m122984b(obj);
                objectRef = objectRef2;
                objectRef.f160328d = (T) C7174r.f37370c;
                return Unit.f159932a;
            }

            /* renamed from: m */
            public final Object m25765m(Object obj, Continuation<? super Unit> continuation) {
                return ((b) create(C88752k.m278928b(obj), continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: Delay.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lzv3/t;", "", "", "<anonymous>", "(Lzv3/t;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1", m123675f = "Delay.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED}, m123677m = "invokeSuspend")
        /* renamed from: aw3.r$a$c */
        public static final class c extends SuspendLambda implements Function2<InterfaceC88761t<? super Object>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f29887d;

            /* renamed from: e */
            public /* synthetic */ Object f29888e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC5604i<T> f29889f;

            /* compiled from: Delay.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: aw3.r$a$c$a, reason: collision with other inner class name */
            public static final class C89302a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC88761t<Object> f29890d;

                /* compiled from: Delay.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1", m123675f = "Delay.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED}, m123677m = "emit")
                /* renamed from: aw3.r$a$c$a$a, reason: collision with other inner class name */
                public static final class C89303a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f29891d;

                    /* renamed from: e */
                    public final /* synthetic */ C89302a<T> f29892e;

                    /* renamed from: f */
                    public int f29893f;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C89303a(C89302a<? super T> c89302a, Continuation<? super C89303a> continuation) {
                        super(continuation);
                        this.f29892e = c89302a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f29891d = obj;
                        this.f29893f |= Integer.MIN_VALUE;
                        return this.f29892e.emit(null, this);
                    }
                }

                public C89302a(InterfaceC88761t<Object> interfaceC88761t) {
                    this.f29890d = interfaceC88761t;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof aw3.C5622r.a.c.C89302a.C89303a
                        if (r0 == 0) goto L13
                        r0 = r6
                        aw3.r$a$c$a$a r0 = (aw3.C5622r.a.c.C89302a.C89303a) r0
                        int r1 = r0.f29893f
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f29893f = r1
                        goto L18
                    L13:
                        aw3.r$a$c$a$a r0 = new aw3.r$a$c$a$a
                        r0.<init>(r4, r6)
                    L18:
                        java.lang.Object r6 = r0.f29891d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f29893f
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L43
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        zv3.t<java.lang.Object> r4 = r4.f29890d
                        if (r5 != 0) goto L3a
                        cw3.c0 r5 = kotlin.C7174r.f37368a
                    L3a:
                        r0.f29893f = r3
                        java.lang.Object r4 = r4.mo136340t(r5, r0)
                        if (r4 != r1) goto L43
                        return r1
                    L43:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: aw3.C5622r.a.c.C89302a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(InterfaceC5604i<? extends T> interfaceC5604i, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f29889f = interfaceC5604i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(this.f29889f, continuation);
                cVar.f29888e = obj;
                return cVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC88761t<? super Object> interfaceC88761t, Continuation<? super Unit> continuation) {
                return invoke2((InterfaceC88761t<Object>) interfaceC88761t, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f29887d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC88761t interfaceC88761t = (InterfaceC88761t) this.f29888e;
                    InterfaceC5604i<T> interfaceC5604i = this.f29889f;
                    C89302a c89302a = new C89302a(interfaceC88761t);
                    this.f29887d = 1;
                    if (interfaceC5604i.collect(c89302a, this) == objM68194g) {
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

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC88761t<Object> interfaceC88761t, Continuation<? super Unit> continuation) {
                return ((c) create(interfaceC88761t, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super T, Long> function1, InterfaceC5604i<? extends T> interfaceC5604i, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f29877i = function1;
            this.f29878j = interfaceC5604i;
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x009f, code lost:
        
            if (r7.emit(r15, r14) == r0) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00e2, code lost:
        
            if (r7.m98485o(r14) != r0) goto L7;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00a4 A[PHI: r1 r5 r6 r7
  0x00a4: PHI (r1v3 kotlin.jvm.internal.Ref$LongRef) = (r1v5 kotlin.jvm.internal.Ref$LongRef), (r1v7 kotlin.jvm.internal.Ref$LongRef), (r1v7 kotlin.jvm.internal.Ref$LongRef) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
  0x00a4: PHI (r5v3 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r5v5 kotlin.jvm.internal.Ref$ObjectRef)
  (r5v6 kotlin.jvm.internal.Ref$ObjectRef)
  (r5v6 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
  0x00a4: PHI (r6v2 zv3.v) = (r6v4 zv3.v), (r6v5 zv3.v), (r6v5 zv3.v) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
  0x00a4: PHI (r7v2 aw3.j) = (r7v4 aw3.j), (r7v5 aw3.j), (r7v5 aw3.j) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00be  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00e5  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00e2 -> B:7:0x001e). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instructions count: 232
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5622r.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super Unit> continuation) {
            a aVar = new a(this.f29877i, this.f29878j, continuation);
            aVar.f29875g = interfaceC84103o0;
            aVar.f29876h = interfaceC5606j;
            return aVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Delay.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lxv3/o0;", "Law3/j;", "downStream", "", "<anonymous>", "(Lxv3/o0;Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1", m123675f = "Delay.kt", m123676l = {413}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: aw3.r$b */
    public static final class b<T> extends SuspendLambda implements Function3<InterfaceC84103o0, InterfaceC5606j<? super T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public long f29894d;

        /* renamed from: e */
        public int f29895e;

        /* renamed from: f */
        public /* synthetic */ Object f29896f;

        /* renamed from: g */
        public /* synthetic */ Object f29897g;

        /* renamed from: h */
        public final /* synthetic */ long f29898h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC5604i<T> f29899i;

        /* compiled from: Delay.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Lzv3/k;", "value", "", "<anonymous>", "(Lzv3/k;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1", m123675f = "Delay.kt", m123676l = {395}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: aw3.r$b$a */
        public static final class a extends SuspendLambda implements Function2<C88752k<? extends T>, Continuation<? super Boolean>, Object> {

            /* renamed from: d */
            public int f29900d;

            /* renamed from: e */
            public /* synthetic */ Object f29901e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC5606j<T> f29902f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f29902f = interfaceC5606j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f29902f, continuation);
                aVar.f29901e = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Continuation<? super Boolean> continuation) {
                return m25767m(((C88752k) obj).getHolder(), continuation);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.lang.Throwable {
                /*
                    r4 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r4.f29900d
                    r2 = 1
                    if (r1 == 0) goto L19
                    if (r1 != r2) goto L11
                    java.lang.Object r4 = r4.f29901e
                    kotlin.ResultKt.m122984b(r5)
                    goto L36
                L11:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L19:
                    kotlin.ResultKt.m122984b(r5)
                    java.lang.Object r5 = r4.f29901e
                    zv3.k r5 = (zv3.C88752k) r5
                    java.lang.Object r5 = r5.getHolder()
                    aw3.j<T> r1 = r4.f29902f
                    boolean r3 = r5 instanceof zv3.C88752k.c
                    if (r3 != 0) goto L37
                    r4.f29901e = r5
                    r4.f29900d = r2
                    java.lang.Object r4 = r1.emit(r5, r4)
                    if (r4 != r0) goto L35
                    return r0
                L35:
                    r4 = r5
                L36:
                    r5 = r4
                L37:
                    boolean r4 = r5 instanceof zv3.C88752k.Closed
                    if (r4 == 0) goto L48
                    java.lang.Throwable r4 = zv3.C88752k.m278931e(r5)
                    if (r4 != 0) goto L47
                    r4 = 0
                    java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
                    return r4
                L47:
                    throw r4
                L48:
                    java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r2)
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: aw3.C5622r.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* renamed from: m */
            public final Object m25767m(Object obj, Continuation<? super Boolean> continuation) {
                return ((a) create(C88752k.m278928b(obj), continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: Delay.kt */
        @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0001\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$2", m123675f = "Delay.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: aw3.r$b$b, reason: collision with other inner class name */
        public static final class C89304b extends SuspendLambda implements Function1<Continuation<?>, Object> {

            /* renamed from: d */
            public int f29903d;

            /* renamed from: e */
            public final /* synthetic */ long f29904e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89304b(long j14, Continuation<? super C89304b> continuation) {
                super(1, continuation);
                this.f29904e = j14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C89304b(this.f29904e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f29903d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                throw new TimeoutCancellationException("Timed out waiting for " + ((Object) Duration.m130465W(this.f29904e)));
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<?> continuation) {
                return ((C89304b) create(continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(long j14, InterfaceC5604i<? extends T> interfaceC5604i, Continuation<? super b> continuation) {
            super(3, continuation);
            this.f29898h = j14;
            this.f29899i = interfaceC5604i;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0076 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x007f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0074 -> B:14:0x0077). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.f29895e
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L22
                if (r1 != r2) goto L1a
                long r4 = r9.f29894d
                java.lang.Object r1 = r9.f29897g
                zv3.v r1 = (zv3.InterfaceC88763v) r1
                java.lang.Object r6 = r9.f29896f
                aw3.j r6 = (aw3.InterfaceC5606j) r6
                kotlin.ResultKt.m122984b(r10)
                goto L77
            L1a:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L22:
                kotlin.ResultKt.m122984b(r10)
                java.lang.Object r10 = r9.f29896f
                xv3.o0 r10 = (xv3.InterfaceC84103o0) r10
                java.lang.Object r1 = r9.f29897g
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                long r4 = r9.f29898h
                kotlin.time.Duration$Companion r6 = kotlin.time.Duration.INSTANCE
                long r6 = r6.m130487c()
                int r4 = kotlin.time.Duration.m130473q(r4, r6)
                if (r4 <= 0) goto L82
                aw3.i<T> r4 = r9.f29899i
                r5 = 0
                r6 = 2
                aw3.i r4 = aw3.C5608k.m25682d(r4, r5, r3, r6, r3)
                zv3.v r10 = aw3.C5608k.m25673X(r4, r10)
                long r4 = r9.f29898h
                r6 = r1
                r1 = r10
            L4b:
                hw3.i r10 = new hw3.i
                kotlin.coroutines.CoroutineContext r7 = r9.getContext()
                r10.<init>(r7)
                hw3.f r7 = r1.mo278853k()
                aw3.r$b$a r8 = new aw3.r$b$a
                r8.<init>(r6, r3)
                r10.mo98464c(r7, r8)
                aw3.r$b$b r7 = new aw3.r$b$b
                r7.<init>(r4, r3)
                hw3.C33241b.m98462b(r10, r4, r7)
                r9.f29896f = r6
                r9.f29897g = r1
                r9.f29894d = r4
                r9.f29895e = r2
                java.lang.Object r10 = r10.m98485o(r9)
                if (r10 != r0) goto L77
                return r0
            L77:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 != 0) goto L4b
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            L82:
                kotlinx.coroutines.TimeoutCancellationException r9 = new kotlinx.coroutines.TimeoutCancellationException
                java.lang.String r10 = "Timed out immediately"
                r9.<init>(r10)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5622r.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super Unit> continuation) {
            b bVar = new b(this.f29898h, this.f29899i, continuation);
            bVar.f29896f = interfaceC84103o0;
            bVar.f29897g = interfaceC5606j;
            return bVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC5604i<T> m25758b(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, final long j14) {
        if (j14 >= 0) {
            return j14 == 0 ? interfaceC5604i : m25761e(interfaceC5604i, new Function1() { // from class: aw3.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Long.valueOf(C5622r.m25760d(j14, obj));
                }
            });
        }
        throw new IllegalArgumentException("Debounce timeout should not be negative");
    }

    @OverloadResolutionByLambdaReturnType
    @NotNull
    /* renamed from: c */
    public static final <T> InterfaceC5604i<T> m25759c(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull Function1<? super T, Long> function1) {
        return m25761e(interfaceC5604i, function1);
    }

    /* renamed from: e */
    public static final <T> InterfaceC5604i<T> m25761e(InterfaceC5604i<? extends T> interfaceC5604i, Function1<? super T, Long> function1) {
        return C7169m.m30400b(new a(function1, interfaceC5604i, null));
    }

    @NotNull
    /* renamed from: f */
    public static final <T> InterfaceC5604i<T> m25762f(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, long j14) {
        return m25763g(interfaceC5604i, j14);
    }

    /* renamed from: g */
    public static final <T> InterfaceC5604i<T> m25763g(InterfaceC5604i<? extends T> interfaceC5604i, long j14) {
        return C7169m.m30400b(new b(j14, interfaceC5604i, null));
    }

    /* renamed from: d */
    public static final long m25760d(long j14, Object obj) {
        return j14;
    }
}
