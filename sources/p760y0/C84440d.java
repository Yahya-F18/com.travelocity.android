package p760y0;

import androidx.collection.C1770o0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p760y0.AbstractC84456l;

/* compiled from: Snapshot.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Ly0/d;", "Ly0/c;", "", "id", "Ly0/n;", "invalid", "Lkotlin/Function1;", "", "", "readObserver", "writeObserver", LocalState.JSON_PROPERTY_PARENT, "<init>", "(ILy0/n;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ly0/c;)V", "d", "()V", "Ly0/l;", "C", "()Ly0/l;", "T", "s", "Ly0/c;", "getParent", "()Ly0/c;", "", "t", "Z", "deactivated", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y0.d */
/* loaded from: classes.dex */
public final class C84440d extends C84438c {

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final C84438c parent;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean deactivated;

    public C84440d(int i14, @NotNull C84459n c84459n, Function1<Object, Unit> function1, Function1<Object, Unit> function12, @NotNull C84438c c84438c) {
        super(i14, c84459n, function1, function12);
        this.parent = c84438c;
        c84438c.mo265679m(this);
    }

    @Override // p760y0.C84438c
    @NotNull
    /* renamed from: C */
    public AbstractC84456l mo265674C() {
        Map<AbstractC84451i0, ? extends AbstractC84451i0> mapM265830R;
        if (this.parent.getApplied() || this.parent.getDisposed()) {
            return new AbstractC84456l.a(this);
        }
        C1770o0<InterfaceC84447g0> c1770o0Mo265702E = mo265702E();
        int id4 = getId();
        if (c1770o0Mo265702E != null) {
            C84438c c84438c = this.parent;
            mapM265830R = C84461p.m265830R(c84438c, this, c84438c.getInvalid());
        } else {
            mapM265830R = null;
        }
        synchronized (C84461p.m265821I()) {
            try {
                C84461p.m265852g0(this);
                if (c1770o0Mo265702E == null || c1770o0Mo265702E.get_size() == 0) {
                    m265751b();
                } else {
                    AbstractC84456l abstractC84456lM265706I = m265706I(this.parent.getId(), mapM265830R, this.parent.getInvalid());
                    if (!Intrinsics.m123810e(abstractC84456lM265706I, AbstractC84456l.b.f348034a)) {
                        return abstractC84456lM265706I;
                    }
                    C1770o0<InterfaceC84447g0> c1770o0Mo265702E2 = this.parent.mo265702E();
                    if (c1770o0Mo265702E2 != null) {
                        c1770o0Mo265702E2.m6186i(c1770o0Mo265702E);
                    } else {
                        this.parent.mo265713P(c1770o0Mo265702E);
                        mo265713P(null);
                    }
                }
                if (this.parent.getId() < id4) {
                    this.parent.m265700B();
                }
                C84438c c84438c2 = this.parent;
                c84438c2.mo265760v(c84438c2.getInvalid().m265806q(id4).m265805p(getPreviousIds()));
                this.parent.m265707J(id4);
                this.parent.m265709L(m265761y());
                this.parent.m265708K(getPreviousIds());
                this.parent.m265710M(getPreviousPinnedSnapshots());
                Unit unit = Unit.f159932a;
                m265712O(true);
                m265726T();
                return AbstractC84456l.b.f348034a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: T */
    public final void m265726T() {
        if (this.deactivated) {
            return;
        }
        this.deactivated = true;
        this.parent.mo265680n(this);
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    /* renamed from: d */
    public void mo265678d() {
        if (getDisposed()) {
            return;
        }
        super.mo265678d();
        m265726T();
    }
}
