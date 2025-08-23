package fw3;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import ew3.C25875d;
import fw3.C28469j;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80838f;
import ws3.AbstractC80849q;
import ws3.InterfaceC80851s;
import ws3.InterfaceC80852t;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.C84128u1;
import xv3.EnumC84111q0;
import xv3.InterfaceC84103o0;
import zv3.C88755n;
import zv3.C88759r;
import zv3.InterfaceC88761t;
import zv3.InterfaceC88764w;

/* compiled from: RxConvert.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a1\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"", "T", "Lws3/v;", "Law3/i;", "b", "(Lws3/v;)Law3/i;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lws3/q;", "d", "(Law3/i;Lkotlin/coroutines/CoroutineContext;)Lws3/q;", "Lws3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Law3/i;Lkotlin/coroutines/CoroutineContext;)Lws3/f;", "kotlinx-coroutines-rx3"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fw3.j */
/* loaded from: classes11.dex */
public final class C28469j {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: RxConvert.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "T", "Lzv3/t;", "", "<anonymous>", "(Lzv3/t;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.rx3.RxConvertKt$asFlow$1", m123675f = "RxConvert.kt", m123676l = {91}, m123677m = "invokeSuspend")
    /* renamed from: fw3.j$a */
    public static final class a<T> extends SuspendLambda implements Function2<InterfaceC88761t<? super T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f105571d;

        /* renamed from: e */
        public /* synthetic */ Object f105572e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC80854v<T> f105573f;

        /* compiled from: RxConvert.kt */
        @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"fw3/j$a$a", "Lws3/x;", "", "onComplete", "()V", "Lxs3/c;", "d", "onSubscribe", "(Lxs3/c;)V", "t", "onNext", "(Ljava/lang/Object;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "kotlinx-coroutines-rx3"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: fw3.j$a$a, reason: collision with other inner class name */
        public static final class C89707a implements InterfaceC80856x<T> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC88761t<T> f105574d;

            /* renamed from: e */
            public final /* synthetic */ AtomicReference<InterfaceC83962c> f105575e;

            /* JADX WARN: Multi-variable type inference failed */
            public C89707a(InterfaceC88761t<? super T> interfaceC88761t, AtomicReference<InterfaceC83962c> atomicReference) {
                this.f105574d = interfaceC88761t;
                this.f105575e = atomicReference;
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                InterfaceC88764w.a.m278969a(this.f105574d, null, 1, null);
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                this.f105574d.mo136339q(e14);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(T t14) {
                try {
                    C88755n.m278955b(this.f105574d, t14);
                } catch (InterruptedException unused) {
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c d14) {
                if (C76896e1.m240924a(this.f105575e, null, d14)) {
                    return;
                }
                d14.dispose();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC80854v<T> interfaceC80854v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f105573f = interfaceC80854v;
        }

        /* renamed from: n */
        public static final Unit m84806n(AtomicReference atomicReference) {
            InterfaceC83962c interfaceC83962c = (InterfaceC83962c) atomicReference.getAndSet(InterfaceC83962c.m264285i());
            if (interfaceC83962c != null) {
                interfaceC83962c.dispose();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f105573f, continuation);
            aVar.f105572e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f105571d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88761t interfaceC88761t = (InterfaceC88761t) this.f105572e;
                final AtomicReference atomicReference = new AtomicReference();
                this.f105573f.subscribe(new C89707a(interfaceC88761t, atomicReference));
                Function0 function0 = new Function0() { // from class: fw3.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28469j.a.m84806n(atomicReference);
                    }
                };
                this.f105571d = 1;
                if (C88759r.m278961a(interfaceC88761t, function0, this) == objM68194g) {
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
        public final Object invoke(InterfaceC88761t<? super T> interfaceC88761t, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC88761t, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RxConvert.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.rx3.RxConvertKt$asObservable$1$job$1", m123675f = "RxConvert.kt", m123676l = {110}, m123677m = "invokeSuspend")
    /* renamed from: fw3.j$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f105576d;

        /* renamed from: e */
        public /* synthetic */ Object f105577e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5604i<T> f105578f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC80851s<T> f105579g;

        /* compiled from: RxConvert.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: fw3.j$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC80851s<T> f105580d;

            public a(InterfaceC80851s<T> interfaceC80851s) {
                this.f105580d = interfaceC80851s;
            }

            @Override // aw3.InterfaceC5606j
            public final Object emit(T t14, Continuation<? super Unit> continuation) {
                this.f105580d.onNext(t14);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC5604i<? extends T> interfaceC5604i, InterfaceC80851s<T> interfaceC80851s, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f105578f = interfaceC5604i;
            this.f105579g = interfaceC80851s;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f105578f, this.f105579g, continuation);
            bVar.f105577e = obj;
            return bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f105576d
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r0 = r6.f105577e
                xv3.o0 r0 = (xv3.InterfaceC84103o0) r0
                kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Throwable -> L13
                goto L39
            L13:
                r7 = move-exception
                goto L43
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                kotlin.ResultKt.m122984b(r7)
                java.lang.Object r7 = r6.f105577e
                xv3.o0 r7 = (xv3.InterfaceC84103o0) r7
                aw3.i<T> r1 = r6.f105578f     // Catch: java.lang.Throwable -> L3f
                fw3.j$b$a r3 = new fw3.j$b$a     // Catch: java.lang.Throwable -> L3f
                ws3.s<T> r4 = r6.f105579g     // Catch: java.lang.Throwable -> L3f
                r3.<init>(r4)     // Catch: java.lang.Throwable -> L3f
                r6.f105577e = r7     // Catch: java.lang.Throwable -> L3f
                r6.f105576d = r2     // Catch: java.lang.Throwable -> L3f
                java.lang.Object r1 = r1.collect(r3, r6)     // Catch: java.lang.Throwable -> L3f
                if (r1 != r0) goto L38
                return r0
            L38:
                r0 = r7
            L39:
                ws3.s<T> r7 = r6.f105579g     // Catch: java.lang.Throwable -> L13
                r7.onComplete()     // Catch: java.lang.Throwable -> L13
                goto L5c
            L3f:
                r0 = move-exception
                r5 = r0
                r0 = r7
                r7 = r5
            L43:
                boolean r1 = r7 instanceof java.util.concurrent.CancellationException
                if (r1 != 0) goto L57
                ws3.s<T> r6 = r6.f105579g
                boolean r6 = r6.mo113999a(r7)
                if (r6 != 0) goto L5c
                kotlin.coroutines.CoroutineContext r6 = r0.getCoroutineContext()
                fw3.C28466g.m84798a(r7, r6)
                goto L5c
            L57:
                ws3.s<T> r6 = r6.f105579g
                r6.onComplete()
            L5c:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: fw3.C28469j.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC5604i<T> m84800b(@NotNull InterfaceC80854v<T> interfaceC80854v) {
        return C5608k.m25684e(new a(interfaceC80854v, null));
    }

    @NotNull
    /* renamed from: c */
    public static final <T> AbstractC80838f<T> m84801c(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull CoroutineContext coroutineContext) {
        return AbstractC80838f.m255794f(C25875d.m76695a(interfaceC5604i, coroutineContext));
    }

    @NotNull
    /* renamed from: d */
    public static final <T> AbstractC80849q<T> m84802d(@NotNull final InterfaceC5604i<? extends T> interfaceC5604i, @NotNull final CoroutineContext coroutineContext) {
        return AbstractC80849q.create(new InterfaceC80852t() { // from class: fw3.h
            @Override // ws3.InterfaceC80852t
            /* renamed from: a */
            public final void mo40269a(InterfaceC80851s interfaceC80851s) {
                C28469j.m84804f(coroutineContext, interfaceC5604i, interfaceC80851s);
            }
        });
    }

    /* renamed from: e */
    public static /* synthetic */ AbstractC80849q m84803e(InterfaceC5604i interfaceC5604i, CoroutineContext coroutineContext, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f160155d;
        }
        return m84802d(interfaceC5604i, coroutineContext);
    }

    /* renamed from: f */
    public static final void m84804f(CoroutineContext coroutineContext, InterfaceC5604i interfaceC5604i, InterfaceC80851s interfaceC80851s) {
        interfaceC80851s.mo114000b(new C28465f(C84078i.m264602c(C84128u1.f346822d, C84060e1.m264497d().plus(coroutineContext), EnumC84111q0.f346805f, new b(interfaceC5604i, interfaceC80851s, null))));
    }
}
