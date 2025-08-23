package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import dw3.C23606b;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;

/* compiled from: Timeout.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aT\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0007H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\t\u0010\n\u001aT\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\f\u001a\u00020\u000b2'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0007H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\r\u0010\n\u001aI\u0010\u000e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0007H\u0086@¢\u0006\u0004\b\u000e\u0010\n\u001a^\u0010\u0012\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u000f\"\b\b\u0001\u0010\u0000*\u00028\u00002\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00102'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"T", "", "timeMillis", "Lkotlin/Function2;", "Lxv3/o0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/time/Duration;", "timeout", "d", "e", "U", "Lxv3/a3;", "coroutine", "b", "(Lxv3/a3;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "time", "Lxv3/x0;", "delay", "Lxv3/b2;", "Lkotlinx/coroutines/TimeoutCancellationException;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLxv3/x0;Lxv3/b2;)Lkotlinx/coroutines/TimeoutCancellationException;", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.b3 */
/* loaded from: classes11.dex */
public final class C84047b3 {

    /* compiled from: Timeout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.TimeoutKt", m123675f = "Timeout.kt", m123676l = {101}, m123677m = "withTimeoutOrNull")
    /* renamed from: xv3.b3$a */
    public static final class a<T> extends ContinuationImpl {

        /* renamed from: d */
        public long f346707d;

        /* renamed from: e */
        public Object f346708e;

        /* renamed from: f */
        public Object f346709f;

        /* renamed from: g */
        public /* synthetic */ Object f346710g;

        /* renamed from: h */
        public int f346711h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f346710g = obj;
            this.f346711h |= Integer.MIN_VALUE;
            return C84047b3.m264448e(0L, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlinx.coroutines.TimeoutCancellationException m264444a(long r2, @org.jetbrains.annotations.NotNull xv3.InterfaceC84139x0 r4, @org.jetbrains.annotations.NotNull xv3.InterfaceC84046b2 r5) {
        /*
            boolean r0 = r4 instanceof xv3.InterfaceC84147z0
            if (r0 == 0) goto L7
            xv3.z0 r4 = (xv3.InterfaceC84147z0) r4
            goto L8
        L7:
            r4 = 0
        L8:
            if (r4 == 0) goto L18
            kotlin.time.Duration$Companion r0 = kotlin.time.Duration.INSTANCE
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.f164533g
            long r0 = kotlin.time.DurationKt.m130509t(r2, r0)
            java.lang.String r4 = r4.m264775v(r0)
            if (r4 != 0) goto L2e
        L18:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r0 = "Timed out waiting for "
            r4.append(r0)
            r4.append(r2)
            java.lang.String r2 = " ms"
            r4.append(r2)
            java.lang.String r4 = r4.toString()
        L2e:
            kotlinx.coroutines.TimeoutCancellationException r2 = new kotlinx.coroutines.TimeoutCancellationException
            r2.<init>(r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xv3.C84047b3.m264444a(long, xv3.x0, xv3.b2):kotlinx.coroutines.TimeoutCancellationException");
    }

    /* renamed from: b */
    public static final <U, T extends U> Object m264445b(RunnableC84042a3<U, ? super T> runnableC84042a3, Function2<? super InterfaceC84103o0, ? super Continuation<? super T>, ? extends Object> function2) {
        C84056d2.m264473j(runnableC84042a3, C84143y0.m264762d(runnableC84042a3.uCont.getContext()).mo61088i0(runnableC84042a3.time, runnableC84042a3, runnableC84042a3.getContext()));
        return C23606b.m69409c(runnableC84042a3, runnableC84042a3, function2);
    }

    /* renamed from: c */
    public static final <T> Object m264446c(long j14, @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        if (j14 <= 0) {
            throw new TimeoutCancellationException("Timed out immediately");
        }
        Object objM264445b = m264445b(new RunnableC84042a3(j14, continuation), function2);
        if (objM264445b == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264445b;
    }

    /* renamed from: d */
    public static final <T> Object m264447d(long j14, @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        return m264446c(C84143y0.m264763e(j14), function2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, xv3.a3] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object m264448e(long r7, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super xv3.InterfaceC84103o0, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r10) {
        /*
            boolean r0 = r10 instanceof xv3.C84047b3.a
            if (r0 == 0) goto L13
            r0 = r10
            xv3.b3$a r0 = (xv3.C84047b3.a) r0
            int r1 = r0.f346711h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f346711h = r1
            goto L18
        L13:
            xv3.b3$a r0 = new xv3.b3$a
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f346710g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f346711h
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 != r4) goto L34
            java.lang.Object r7 = r0.f346709f
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
            java.lang.Object r8 = r0.f346708e
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            kotlin.ResultKt.m122984b(r10)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L32
            return r10
        L32:
            r8 = move-exception
            goto L6f
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            kotlin.ResultKt.m122984b(r10)
            r5 = 0
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 > 0) goto L46
            return r3
        L46:
            kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
            r10.<init>()
            r0.f346708e = r9     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            r0.f346709f = r10     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            r0.f346707d = r7     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            r0.f346711h = r4     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            xv3.a3 r2 = new xv3.a3     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            r2.<init>(r7, r0)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            r10.f160328d = r2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            java.lang.Object r7 = m264445b(r2, r9)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            java.lang.Object r8 = du3.C23268a.m68194g()     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            if (r7 != r8) goto L6b
            kotlin.coroutines.jvm.internal.DebugProbesKt.c(r0)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            goto L6b
        L68:
            r8 = move-exception
            r7 = r10
            goto L6f
        L6b:
            if (r7 != r1) goto L6e
            return r1
        L6e:
            return r7
        L6f:
            xv3.b2 r9 = r8.coroutine
            T r7 = r7.f160328d
            if (r9 != r7) goto L76
            return r3
        L76:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: xv3.C84047b3.m264448e(long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
