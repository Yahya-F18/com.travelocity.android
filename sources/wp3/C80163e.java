package wp3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CameraPositionState.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lwp3/b;", "invoke", "()Lwp3/b;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
@SourceDebugExtension
/* renamed from: wp3.e */
/* loaded from: classes10.dex */
public final class C80163e extends Lambda implements Function0<C80151b> {

    /* renamed from: d */
    public final /* synthetic */ Function1<C80151b, Unit> f331190d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C80163e(Function1<? super C80151b, Unit> function1) {
        super(0);
        this.f331190d = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final C80151b invoke() {
        C80151b c80151b = new C80151b(null, 1, null);
        this.f331190d.invoke(c80151b);
        return c80151b;
    }
}
