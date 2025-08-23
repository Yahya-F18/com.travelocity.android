package zv3;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.BuilderInference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84079i0;
import xv3.EnumC84111q0;
import xv3.InterfaceC84098n;
import xv3.InterfaceC84103o0;

/* compiled from: Produce.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a(\u0010\u0004\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005\u001ad\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0006*\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2/\b\u0001\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a§\u0001\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0006*\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152-\b\u0002\u0010\u001d\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0017j\u0004\u0018\u0001`\u001c2/\b\u0001\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f¢\u0006\u0002\b\u000fH\u0000¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lzv3/t;", "Lkotlin/Function0;", "", "block", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzv3/t;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E", "Lxv3/o0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "Lzv3/v;", "b", "(Lxv3/o0;Lkotlin/coroutines/CoroutineContext;ILkotlin/jvm/functions/Function2;)Lzv3/v;", "Lzv3/a;", "onBufferOverflow", "Lxv3/q0;", "start", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlinx/coroutines/CompletionHandler;", "onCompletion", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lxv3/o0;Lkotlin/coroutines/CoroutineContext;ILzv3/a;Lxv3/q0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Lzv3/v;", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zv3.r */
/* loaded from: classes11.dex */
public final class C88759r {

    /* compiled from: Produce.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.channels.ProduceKt", m123675f = "Produce.kt", m123676l = {Constants.LX_EXIT_LOB_RESULT_CODE}, m123677m = "awaitClose")
    /* renamed from: zv3.r$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f367080d;

        /* renamed from: e */
        public Object f367081e;

        /* renamed from: f */
        public /* synthetic */ Object f367082f;

        /* renamed from: g */
        public int f367083g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f367082f = obj;
            this.f367083g |= Integer.MIN_VALUE;
            return C88759r.m278961a(null, null, this);
        }
    }

    /* compiled from: Produce.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv3.r$b */
    public static final class b implements Function1<Throwable, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84098n<Unit> f367084d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC84098n<? super Unit> interfaceC84098n) {
            this.f367084d = interfaceC84098n;
        }

        /* renamed from: a */
        public final void m278966a(Throwable th4) {
            InterfaceC84098n<Unit> interfaceC84098n = this.f367084d;
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098n.resumeWith(Result.m122974b(Unit.f159932a));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            m278966a(th4);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m278961a(@org.jetbrains.annotations.NotNull zv3.InterfaceC88761t<?> r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            boolean r0 = r6 instanceof zv3.C88759r.a
            if (r0 == 0) goto L13
            r0 = r6
            zv3.r$a r0 = (zv3.C88759r.a) r0
            int r1 = r0.f367083g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f367083g = r1
            goto L18
        L13:
            zv3.r$a r0 = new zv3.r$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f367082f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f367083g
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r4 = r0.f367081e
            r5 = r4
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            java.lang.Object r4 = r0.f367080d
            zv3.t r4 = (zv3.InterfaceC88761t) r4
            kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Throwable -> L32
            goto L75
        L32:
            r4 = move-exception
            goto L7b
        L34:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3c:
            kotlin.ResultKt.m122984b(r6)
            kotlin.coroutines.CoroutineContext r6 = r0.getContext()
            xv3.b2$b r2 = xv3.InterfaceC84046b2.INSTANCE
            kotlin.coroutines.CoroutineContext$Element r6 = r6.get(r2)
            if (r6 != r4) goto L7f
            r0.f367080d = r4     // Catch: java.lang.Throwable -> L32
            r0.f367081e = r5     // Catch: java.lang.Throwable -> L32
            r0.f367083g = r3     // Catch: java.lang.Throwable -> L32
            xv3.p r6 = new xv3.p     // Catch: java.lang.Throwable -> L32
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.m123666d(r0)     // Catch: java.lang.Throwable -> L32
            r6.<init>(r2, r3)     // Catch: java.lang.Throwable -> L32
            r6.m264689B()     // Catch: java.lang.Throwable -> L32
            zv3.r$b r2 = new zv3.r$b     // Catch: java.lang.Throwable -> L32
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L32
            r4.mo278849i(r2)     // Catch: java.lang.Throwable -> L32
            java.lang.Object r4 = r6.m264711u()     // Catch: java.lang.Throwable -> L32
            java.lang.Object r6 = du3.C23268a.m68194g()     // Catch: java.lang.Throwable -> L32
            if (r4 != r6) goto L72
            kotlin.coroutines.jvm.internal.DebugProbesKt.c(r0)     // Catch: java.lang.Throwable -> L32
        L72:
            if (r4 != r1) goto L75
            return r1
        L75:
            r5.invoke()
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        L7b:
            r5.invoke()
            throw r4
        L7f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: zv3.C88759r.m278961a(zv3.t, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: b */
    public static final <E> InterfaceC88763v<E> m278962b(@NotNull InterfaceC84103o0 interfaceC84103o0, @NotNull CoroutineContext coroutineContext, int i14, @BuilderInference @NotNull Function2<? super InterfaceC88761t<? super E>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return m278963c(interfaceC84103o0, coroutineContext, i14, EnumC88742a.f367004d, EnumC84111q0.f346803d, null, function2);
    }

    @NotNull
    /* renamed from: c */
    public static final <E> InterfaceC88763v<E> m278963c(@NotNull InterfaceC84103o0 interfaceC84103o0, @NotNull CoroutineContext coroutineContext, int i14, @NotNull EnumC88742a enumC88742a, @NotNull EnumC84111q0 enumC84111q0, Function1<? super Throwable, Unit> function1, @BuilderInference @NotNull Function2<? super InterfaceC88761t<? super E>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        C88760s c88760s = new C88760s(C84079i0.m264617k(interfaceC84103o0, coroutineContext), C88751j.m278926b(i14, enumC88742a, null, 4, null));
        if (function1 != null) {
            c88760s.mo264438x(function1);
        }
        c88760s.m264414a1(enumC84111q0, c88760s, function2);
        return c88760s;
    }

    /* renamed from: d */
    public static /* synthetic */ InterfaceC88763v m278964d(InterfaceC84103o0 interfaceC84103o0, CoroutineContext coroutineContext, int i14, Function2 function2, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f160155d;
        }
        if ((i15 & 2) != 0) {
            i14 = 0;
        }
        return m278962b(interfaceC84103o0, coroutineContext, i14, function2);
    }

    /* renamed from: e */
    public static /* synthetic */ InterfaceC88763v m278965e(InterfaceC84103o0 interfaceC84103o0, CoroutineContext coroutineContext, int i14, EnumC88742a enumC88742a, EnumC84111q0 enumC84111q0, Function1 function1, Function2 function2, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f160155d;
        }
        if ((i15 & 2) != 0) {
            i14 = 0;
        }
        if ((i15 & 4) != 0) {
            enumC88742a = EnumC88742a.f367004d;
        }
        if ((i15 & 8) != 0) {
            enumC84111q0 = EnumC84111q0.f346803d;
        }
        if ((i15 & 16) != 0) {
            function1 = null;
        }
        Function1 function12 = function1;
        return m278963c(interfaceC84103o0, coroutineContext, i14, enumC88742a, enumC84111q0, function12, function2);
    }
}
