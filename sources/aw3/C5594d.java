package aw3;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Context.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Law3/d;", "T", "Law3/c;", "Law3/i;", CancelUrlParams.flow, "<init>", "(Law3/i;)V", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Law3/i;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw3.d */
/* loaded from: classes11.dex */
public final class C5594d<T> implements InterfaceC5592c<T> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<T> flow;

    /* compiled from: Context.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.d$a */
    public static final class a<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5606j<T> f29783d;

        /* compiled from: Context.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.CancellableFlowImpl$collect$2", m123675f = "Context.kt", m123676l = {271}, m123677m = "emit")
        /* renamed from: aw3.d$a$a, reason: collision with other inner class name */
        public static final class C89296a extends ContinuationImpl {

            /* renamed from: d */
            public /* synthetic */ Object f29784d;

            /* renamed from: e */
            public final /* synthetic */ a<T> f29785e;

            /* renamed from: f */
            public int f29786f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89296a(a<? super T> aVar, Continuation<? super C89296a> continuation) {
                super(continuation);
                this.f29785e = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f29784d = obj;
                this.f29786f |= Integer.MIN_VALUE;
                return this.f29785e.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC5606j<? super T> interfaceC5606j) {
            this.f29783d = interfaceC5606j;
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
                boolean r0 = r6 instanceof aw3.C5594d.a.C89296a
                if (r0 == 0) goto L13
                r0 = r6
                aw3.d$a$a r0 = (aw3.C5594d.a.C89296a) r0
                int r1 = r0.f29786f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f29786f = r1
                goto L18
            L13:
                aw3.d$a$a r0 = new aw3.d$a$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f29784d
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f29786f
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                kotlin.ResultKt.m122984b(r6)
                goto L46
            L29:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L31:
                kotlin.ResultKt.m122984b(r6)
                kotlin.coroutines.CoroutineContext r6 = r0.getContext()
                xv3.C84056d2.m264474k(r6)
                aw3.j<T> r4 = r4.f29783d
                r0.f29786f = r3
                java.lang.Object r4 = r4.emit(r5, r0)
                if (r4 != r1) goto L46
                return r1
            L46:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5594d.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5594d(@NotNull InterfaceC5604i<? extends T> interfaceC5604i) {
        this.flow = interfaceC5604i;
    }

    @Override // aw3.InterfaceC5604i
    public Object collect(@NotNull InterfaceC5606j<? super T> interfaceC5606j, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = this.flow.collect(new a(interfaceC5606j), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }
}
