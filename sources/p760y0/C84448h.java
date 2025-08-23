package p760y0;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: Snapshot.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B/\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u00020\u00012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0010¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0010¢\u0006\u0004\b\u0017\u0010\u0018R(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\"\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001c¨\u0006&"}, m122960d2 = {"Ly0/h;", "Ly0/k;", "", "id", "Ly0/n;", "invalid", "Lkotlin/Function1;", "", "", "readObserver", "<init>", "(ILy0/n;Lkotlin/jvm/functions/Function1;)V", "x", "(Lkotlin/jvm/functions/Function1;)Ly0/k;", "o", "()V", "d", "snapshot", "m", "(Ly0/k;)V", "n", "Ly0/g0;", "state", "p", "(Ly0/g0;)V", "g", "Lkotlin/jvm/functions/Function1;", "A", "()Lkotlin/jvm/functions/Function1;", "h", "I", "snapshots", "", "i", "()Z", "readOnly", "k", "writeObserver", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y0.h */
/* loaded from: classes.dex */
public final class C84448h extends AbstractC84454k {

    /* renamed from: g, reason: from kotlin metadata */
    public final Function1<Object, Unit> readObserver;

    /* renamed from: h, reason: from kotlin metadata */
    public int snapshots;

    public C84448h(int i14, @NotNull C84459n c84459n, Function1<Object, Unit> function1) {
        super(i14, c84459n, null);
        this.readObserver = function1;
        this.snapshots = 1;
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public Function1<Object, Unit> mo265717h() {
        return this.readObserver;
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: d */
    public void mo265678d() {
        if (getDisposed()) {
            return;
        }
        mo265680n(this);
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
    /* renamed from: m */
    public void mo265679m(@NotNull AbstractC84454k snapshot) {
        this.snapshots++;
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: n */
    public void mo265680n(@NotNull AbstractC84454k snapshot) {
        int i14 = this.snapshots - 1;
        this.snapshots = i14;
        if (i14 == 0) {
            m265751b();
        }
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: p */
    public void mo265721p(@NotNull InterfaceC84447g0 state) {
        C84461p.m265838Z();
        throw new KotlinNothingValueException();
    }

    @Override // p760y0.AbstractC84454k
    @NotNull
    /* renamed from: x */
    public AbstractC84454k mo265682x(Function1<Object, Unit> readObserver) {
        C84461p.m265852g0(this);
        return new C84442e(getId(), getInvalid(), C84461p.m265824L(readObserver, mo265717h(), false, 4, null), this);
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: o */
    public void mo265681o() {
    }
}
