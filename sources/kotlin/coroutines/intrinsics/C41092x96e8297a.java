package kotlin.coroutines.intrinsics;

import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.jvm.functions.Function1;

/* compiled from: IntrinsicsJvm.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"kotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$1", "Lkotlin/coroutines/jvm/internal/RestrictedContinuationImpl;", "Lkotlin/Result;", "", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "d", "I", PillElement.JSON_PROPERTY_LABEL, "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$1 */
/* loaded from: classes11.dex */
public final class C41092x96e8297a extends RestrictedContinuationImpl {

    /* renamed from: d, reason: from kotlin metadata */
    public int label;

    /* renamed from: e */
    public final /* synthetic */ Function1<Continuation<Object>, Object> f160175e;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public Object invokeSuspend(Object result) {
        int i14 = this.label;
        if (i14 == 0) {
            this.label = 1;
            ResultKt.m122984b(result);
            return this.f160175e.invoke(this);
        }
        if (i14 != 1) {
            throw new IllegalStateException("This coroutine had already completed");
        }
        this.label = 2;
        ResultKt.m122984b(result);
        return result;
    }
}
