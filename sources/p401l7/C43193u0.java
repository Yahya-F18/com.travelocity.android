package p401l7;

import com.appsflyer.AppsFlyerProperties;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84098n;
import xv3.InterfaceC84103o0;
import zv3.InterfaceC88764w;

/* compiled from: SimpleChannelFlow.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0001¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0096Aø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00122\u0006\u0010\u000e\u001a\u00028\u0000H\u0096\u0001ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0015H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m122960d2 = {"Ll7/u0;", "T", "Ll7/t0;", "Lxv3/o0;", "Lzv3/w;", "scope", AppsFlyerProperties.CHANNEL, "<init>", "(Lxv3/o0;Lzv3/w;)V", "", "cause", "", "q", "(Ljava/lang/Throwable;)Z", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "t", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzv3/k;", "j", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlin/Function0;", "block", "J", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Lzv3/w;", "getChannel", "()Lzv3/w;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l7.u0 */
/* loaded from: classes12.dex */
public final class C43193u0<T> implements InterfaceC43191t0<T>, InterfaceC84103o0, InterfaceC88764w<T> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC88764w<T> channel;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC84103o0 f172647e;

    /* compiled from: SimpleChannelFlow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.paging.SimpleProducerScopeImpl", m123675f = "SimpleChannelFlow.kt", m123676l = {100}, m123677m = "awaitClose")
    /* renamed from: l7.u0$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f172648d;

        /* renamed from: e */
        public Object f172649e;

        /* renamed from: f */
        public /* synthetic */ Object f172650f;

        /* renamed from: g */
        public final /* synthetic */ C43193u0<T> f172651g;

        /* renamed from: h */
        public int f172652h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C43193u0<T> c43193u0, Continuation<? super a> continuation) {
            super(continuation);
            this.f172651g = c43193u0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f172650f = obj;
            this.f172652h |= Integer.MIN_VALUE;
            return this.f172651g.mo136332J(null, this);
        }
    }

    /* compiled from: SimpleChannelFlow.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, m122960d2 = {"<anonymous>", "", "T", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.u0$b */
    public static final class b extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84098n<Unit> f172653d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC84098n<? super Unit> interfaceC84098n) {
            super(1);
            this.f172653d = interfaceC84098n;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            InterfaceC84098n<Unit> interfaceC84098n = this.f172653d;
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098n.resumeWith(Result.m122974b(Unit.f159932a));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C43193u0(@NotNull InterfaceC84103o0 scope, @NotNull InterfaceC88764w<? super T> channel) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.channel = channel;
        this.f172647e = scope;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // p401l7.InterfaceC43191t0
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo136332J(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof p401l7.C43193u0.a
            if (r0 == 0) goto L13
            r0 = r6
            l7.u0$a r0 = (p401l7.C43193u0.a) r0
            int r1 = r0.f172652h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f172652h = r1
            goto L18
        L13:
            l7.u0$a r0 = new l7.u0$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f172650f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f172652h
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r4 = r0.f172649e
            xv3.b2 r4 = (xv3.InterfaceC84046b2) r4
            java.lang.Object r4 = r0.f172648d
            r5 = r4
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Throwable -> L32
            goto L77
        L32:
            r4 = move-exception
            goto L85
        L34:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3c:
            kotlin.ResultKt.m122984b(r6)
            kotlin.coroutines.CoroutineContext r4 = r4.getCoroutineContext()     // Catch: java.lang.Throwable -> L32
            xv3.b2$b r6 = xv3.InterfaceC84046b2.INSTANCE     // Catch: java.lang.Throwable -> L32
            kotlin.coroutines.CoroutineContext$Element r4 = r4.get(r6)     // Catch: java.lang.Throwable -> L32
            if (r4 == 0) goto L7d
            xv3.b2 r4 = (xv3.InterfaceC84046b2) r4     // Catch: java.lang.Throwable -> L32
            r0.f172648d = r5     // Catch: java.lang.Throwable -> L32
            r0.f172649e = r4     // Catch: java.lang.Throwable -> L32
            r0.f172652h = r3     // Catch: java.lang.Throwable -> L32
            xv3.p r6 = new xv3.p     // Catch: java.lang.Throwable -> L32
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.m123666d(r0)     // Catch: java.lang.Throwable -> L32
            r6.<init>(r2, r3)     // Catch: java.lang.Throwable -> L32
            r6.m264689B()     // Catch: java.lang.Throwable -> L32
            l7.u0$b r2 = new l7.u0$b     // Catch: java.lang.Throwable -> L32
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L32
            r4.mo264438x(r2)     // Catch: java.lang.Throwable -> L32
            java.lang.Object r4 = r6.m264711u()     // Catch: java.lang.Throwable -> L32
            java.lang.Object r6 = du3.C23268a.m68194g()     // Catch: java.lang.Throwable -> L32
            if (r4 != r6) goto L74
            kotlin.coroutines.jvm.internal.DebugProbesKt.c(r0)     // Catch: java.lang.Throwable -> L32
        L74:
            if (r4 != r1) goto L77
            return r1
        L77:
            r5.invoke()
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        L7d:
            java.lang.String r4 = "Internal error, context should have a job."
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L32
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L32
            throw r6     // Catch: java.lang.Throwable -> L32
        L85:
            r5.invoke()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p401l7.C43193u0.mo136332J(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // xv3.InterfaceC84103o0
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f172647e.getCoroutineContext();
    }

    @Override // zv3.InterfaceC88764w
    @NotNull
    /* renamed from: j */
    public Object mo136338j(T element) {
        return this.channel.mo136338j(element);
    }

    @Override // zv3.InterfaceC88764w
    /* renamed from: q */
    public boolean mo136339q(Throwable cause) {
        return this.channel.mo136339q(cause);
    }

    @Override // zv3.InterfaceC88764w
    /* renamed from: t */
    public Object mo136340t(T t14, @NotNull Continuation<? super Unit> continuation) {
        return this.channel.mo136340t(t14, continuation);
    }
}
