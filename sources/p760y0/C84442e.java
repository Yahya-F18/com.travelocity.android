package p760y0;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: Snapshot.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\r\u001a\u00020\u00002\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001a\u0010\u0019R(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\n\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\"\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u001e¨\u0006)"}, m122960d2 = {"Ly0/e;", "Ly0/k;", "", "id", "Ly0/n;", "invalid", "Lkotlin/Function1;", "", "", "readObserver", LocalState.JSON_PROPERTY_PARENT, "<init>", "(ILy0/n;Lkotlin/jvm/functions/Function1;Ly0/k;)V", "E", "(Lkotlin/jvm/functions/Function1;)Ly0/e;", "o", "()V", "d", "Ly0/g0;", "state", "", "D", "(Ly0/g0;)Ljava/lang/Void;", "snapshot", "C", "(Ly0/k;)Ljava/lang/Void;", "B", "g", "Lkotlin/jvm/functions/Function1;", "A", "()Lkotlin/jvm/functions/Function1;", "h", "Ly0/k;", "getParent", "()Ly0/k;", "", "i", "()Z", "readOnly", "k", "writeObserver", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y0.e */
/* loaded from: classes.dex */
public final class C84442e extends AbstractC84454k {

    /* renamed from: g, reason: from kotlin metadata */
    public final Function1<Object, Unit> readObserver;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84454k parent;

    public C84442e(int i14, @NotNull C84459n c84459n, Function1<Object, Unit> function1, @NotNull AbstractC84454k abstractC84454k) {
        super(i14, c84459n, null);
        this.readObserver = function1;
        this.parent = abstractC84454k;
        abstractC84454k.mo265679m(this);
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public Function1<Object, Unit> mo265717h() {
        return this.readObserver;
    }

    @Override // p760y0.AbstractC84454k
    @NotNull
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public Void mo265679m(@NotNull AbstractC84454k snapshot) {
        C84470y.m265925b();
        throw new KotlinNothingValueException();
    }

    @Override // p760y0.AbstractC84454k
    @NotNull
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public Void mo265680n(@NotNull AbstractC84454k snapshot) {
        C84470y.m265925b();
        throw new KotlinNothingValueException();
    }

    @Override // p760y0.AbstractC84454k
    @NotNull
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public Void mo265721p(@NotNull InterfaceC84447g0 state) {
        C84461p.m265838Z();
        throw new KotlinNothingValueException();
    }

    @Override // p760y0.AbstractC84454k
    @NotNull
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public C84442e mo265682x(Function1<Object, Unit> readObserver) {
        return new C84442e(getId(), getInvalid(), C84461p.m265824L(readObserver, mo265717h(), false, 4, null), this.parent);
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: d */
    public void mo265678d() {
        if (getDisposed()) {
            return;
        }
        if (getId() != this.parent.getId()) {
            m265751b();
        }
        this.parent.mo265680n(this);
        super.mo265678d();
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: i */
    public boolean mo265718i() {
        return true;
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: k */
    public Function1<Object, Unit> mo265720k() {
        return null;
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: o */
    public void mo265681o() {
    }
}
