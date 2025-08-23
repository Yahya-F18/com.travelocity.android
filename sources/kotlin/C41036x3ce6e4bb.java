package kotlin;

import au3.C5426a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Continuation.kt */
@Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016¢\u0006\u0002\u0010\nR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000b¸\u0006\u0000"}, m122960d2 = {"kotlin/coroutines/ContinuationKt$Continuation$1", "Lkotlin/coroutines/Continuation;", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "resumeWith", "", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kotlin.DeepRecursiveScopeImpl$crossFunctionCompletion$$inlined$Continuation$1 */
/* loaded from: classes11.dex */
public final class C41036x3ce6e4bb implements Continuation<Object> {

    /* renamed from: d */
    public final /* synthetic */ CoroutineContext f159872d;

    /* renamed from: e */
    public final /* synthetic */ C5426a f159873e;

    /* renamed from: f */
    public final /* synthetic */ Function3 f159874f;

    /* renamed from: g */
    public final /* synthetic */ Continuation f159875g;

    @Override // kotlin.coroutines.Continuation
    /* renamed from: getContext, reason: from getter */
    public CoroutineContext getF159872d() {
        return this.f159872d;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object result) {
        this.f159873e.function = this.f159874f;
        this.f159873e.cont = this.f159875g;
        this.f159873e.result = result;
    }
}
