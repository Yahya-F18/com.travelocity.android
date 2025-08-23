package androidx.work;

import com.google.common.util.concurrent.InterfaceFutureC19207o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ListenableFuture.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, m122960d2 = {"<anonymous>", "", "R", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 176)
@SourceDebugExtension
/* renamed from: androidx.work.t */
/* loaded from: classes12.dex */
public final class C4954t extends Lambda implements Function1<Throwable, Unit> {

    /* renamed from: d */
    public final /* synthetic */ InterfaceFutureC19207o<Object> f27051d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4954t(InterfaceFutureC19207o<Object> interfaceFutureC19207o) {
        super(1);
        this.f27051d = interfaceFutureC19207o;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
        invoke2(th4);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th4) {
        this.f27051d.cancel(false);
    }
}
