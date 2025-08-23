package aw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Share.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BD\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012-\u0010\t\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR;\u0010\t\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0002\b\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Law3/w0;", "T", "Law3/j;", "collector", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "action", "<init>", "(Law3/j;Lkotlin/jvm/functions/Function2;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Law3/j;", "e", "Lkotlin/jvm/functions/Function2;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw3.w0 */
/* loaded from: classes11.dex */
public final class C5633w0<T> implements InterfaceC5606j<T> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5606j<T> collector;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC5606j<? super T>, Continuation<? super Unit>, Object> action;

    /* compiled from: Share.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.SubscribedFlowCollector", m123675f = "Share.kt", m123676l = {418, 422}, m123677m = "onSubscription")
    /* renamed from: aw3.w0$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f29987d;

        /* renamed from: e */
        public Object f29988e;

        /* renamed from: f */
        public /* synthetic */ Object f29989f;

        /* renamed from: g */
        public final /* synthetic */ C5633w0<T> f29990g;

        /* renamed from: h */
        public int f29991h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C5633w0<T> c5633w0, Continuation<? super a> continuation) {
            super(continuation);
            this.f29990g = c5633w0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f29989f = obj;
            this.f29991h |= Integer.MIN_VALUE;
            return this.f29990g.m25805a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5633w0(@NotNull InterfaceC5606j<? super T> interfaceC5606j, @NotNull Function2<? super InterfaceC5606j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.collector = interfaceC5606j;
        this.action = function2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (((aw3.C5633w0) r7).m25805a(r0) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m25805a(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof aw3.C5633w0.a
            if (r0 == 0) goto L13
            r0 = r8
            aw3.w0$a r0 = (aw3.C5633w0.a) r0
            int r1 = r0.f29991h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f29991h = r1
            goto L18
        L13:
            aw3.w0$a r0 = new aw3.w0$a
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f29989f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f29991h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r8)
            goto L7a
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.f29988e
            bw3.t r7 = (kotlin.C7176t) r7
            java.lang.Object r2 = r0.f29987d
            aw3.w0 r2 = (aw3.C5633w0) r2
            kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Throwable -> L40
            goto L61
        L40:
            r8 = move-exception
            goto L84
        L42:
            kotlin.ResultKt.m122984b(r8)
            bw3.t r8 = new bw3.t
            aw3.j<T> r2 = r7.collector
            kotlin.coroutines.CoroutineContext r5 = r0.getF93709d()
            r8.<init>(r2, r5)
            kotlin.jvm.functions.Function2<aw3.j<? super T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r7.action     // Catch: java.lang.Throwable -> L80
            r0.f29987d = r7     // Catch: java.lang.Throwable -> L80
            r0.f29988e = r8     // Catch: java.lang.Throwable -> L80
            r0.f29991h = r4     // Catch: java.lang.Throwable -> L80
            java.lang.Object r2 = r2.invoke(r8, r0)     // Catch: java.lang.Throwable -> L80
            if (r2 != r1) goto L5f
            goto L79
        L5f:
            r2 = r7
            r7 = r8
        L61:
            r7.releaseIntercepted()
            aw3.j<T> r7 = r2.collector
            boolean r8 = r7 instanceof aw3.C5633w0
            if (r8 == 0) goto L7d
            aw3.w0 r7 = (aw3.C5633w0) r7
            r8 = 0
            r0.f29987d = r8
            r0.f29988e = r8
            r0.f29991h = r3
            java.lang.Object r7 = r7.m25805a(r0)
            if (r7 != r1) goto L7a
        L79:
            return r1
        L7a:
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        L7d:
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        L80:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L84:
            r7.releaseIntercepted()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.C5633w0.m25805a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // aw3.InterfaceC5606j
    public Object emit(T t14, @NotNull Continuation<? super Unit> continuation) {
        return this.collector.emit(t14, continuation);
    }
}
