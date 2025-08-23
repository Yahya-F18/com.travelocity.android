package xv3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompletableDeferred.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\r8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxv3/y;", "T", "Lxv3/g2;", "Lxv3/x;", "Lxv3/b2;", LocalState.JSON_PROPERTY_PARENT, "<init>", "(Lxv3/b2;)V", "g", "()Ljava/lang/Object;", "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "", "A", "(Ljava/lang/Object;)Z", "", "exception", "b", "(Ljava/lang/Throwable;)Z", "f0", "()Z", "onCancelComplete", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.y */
/* loaded from: classes11.dex */
public final class C84142y<T> extends C84071g2 implements InterfaceC84138x<T> {
    public C84142y(InterfaceC84046b2 interfaceC84046b2) {
        super(true);
        m264569u0(interfaceC84046b2);
    }

    @Override // xv3.InterfaceC84138x
    /* renamed from: A */
    public boolean mo264754A(T value) {
        return m264527A0(value);
    }

    @Override // xv3.InterfaceC84138x
    /* renamed from: b */
    public boolean mo264755b(@NotNull Throwable exception) {
        return m264527A0(new C84049c0(exception, false, 2, null));
    }

    @Override // xv3.C84071g2
    /* renamed from: f0 */
    public boolean mo264460f0() {
        return true;
    }

    @Override // xv3.InterfaceC84131v0
    /* renamed from: g */
    public T mo264748g() {
        return (T) m264559X();
    }

    @Override // xv3.InterfaceC84131v0
    /* renamed from: l */
    public Object mo264749l(@NotNull Continuation<? super T> continuation) throws Throwable {
        Object objM264530D = m264530D(continuation);
        C23268a.m68194g();
        return objM264530D;
    }
}
