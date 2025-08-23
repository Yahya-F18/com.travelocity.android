package p760y0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.C53412b;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: Snapshot.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0010¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0013\u001a\u00020\u00012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0010¢\u0006\u0004\b\u0015\u0010\rJ\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001a\u0010\u0019R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eRF\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0010@VX\u0090\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0010X\u0090\u0004¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b'\u0010$R\u001a\u0010.\u001a\u00020)8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u00102\u001a\u00020\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010\u001c\u001a\u0004\b0\u00101R$\u00109\u001a\u0002032\u0006\u00104\u001a\u0002038V@PX\u0096\u000e¢\u0006\f\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010>\u001a\u00020:2\u0006\u00104\u001a\u00020:8P@PX\u0090\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010;\"\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010?R\u0014\u0010B\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u00101¨\u0006C"}, m122960d2 = {"Ly0/l0;", "Ly0/k;", "previousSnapshot", "Lkotlin/Function1;", "", "", "specifiedReadObserver", "", "mergeParentObservers", "ownsPreviousSnapshot", "<init>", "(Ly0/k;Lkotlin/jvm/functions/Function1;ZZ)V", "d", "()V", "Ly0/g0;", "state", "p", "(Ly0/g0;)V", "readObserver", "x", "(Lkotlin/jvm/functions/Function1;)Ly0/k;", "o", "snapshot", "", "D", "(Ly0/k;)Ljava/lang/Void;", "E", "g", "Ly0/k;", "h", "Z", "i", "<set-?>", "j", "Lkotlin/jvm/functions/Function1;", "B", "()Lkotlin/jvm/functions/Function1;", "F", "(Lkotlin/jvm/functions/Function1;)V", "k", "writeObserver", "", "l", "J", "C", "()J", "threadId", "m", "getRoot", "()Ly0/k;", "root", "", "value", PhoneLaunchActivity.TAG, "()I", "setId$runtime_release", "(I)V", "id", "Ly0/n;", "()Ly0/n;", "setInvalid$runtime_release", "(Ly0/n;)V", "invalid", "()Z", "readOnly", "A", "currentSnapshot", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y0.l0 */
/* loaded from: classes.dex */
public final class C84457l0 extends AbstractC84454k {

    /* renamed from: g, reason: from kotlin metadata */
    public final AbstractC84454k previousSnapshot;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean mergeParentObservers;

    /* renamed from: i, reason: from kotlin metadata */
    public final boolean ownsPreviousSnapshot;

    /* renamed from: j, reason: from kotlin metadata */
    public Function1<Object, Unit> readObserver;

    /* renamed from: k, reason: from kotlin metadata */
    public final Function1<Object, Unit> writeObserver;

    /* renamed from: l, reason: from kotlin metadata */
    public final long threadId;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84454k root;

    public C84457l0(AbstractC84454k abstractC84454k, Function1<Object, Unit> function1, boolean z14, boolean z15) {
        Function1<Object, Unit> function1Mo265717h;
        super(0, C84459n.INSTANCE.m265811a(), null);
        this.previousSnapshot = abstractC84454k;
        this.mergeParentObservers = z14;
        this.ownsPreviousSnapshot = z15;
        this.readObserver = C84461p.m265823K(function1, (abstractC84454k == null || (function1Mo265717h = abstractC84454k.mo265717h()) == null) ? ((C84434a) C84461p.f348068j.get()).mo265717h() : function1Mo265717h, z14);
        this.threadId = C53412b.m167368a();
        this.root = this;
    }

    /* renamed from: A */
    public final AbstractC84454k m265785A() {
        AbstractC84454k abstractC84454k = this.previousSnapshot;
        return abstractC84454k == null ? (AbstractC84454k) C84461p.f348068j.get() : abstractC84454k;
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public Function1<Object, Unit> mo265717h() {
        return this.readObserver;
    }

    /* renamed from: C, reason: from getter */
    public final long getThreadId() {
        return this.threadId;
    }

    @Override // p760y0.AbstractC84454k
    @NotNull
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public Void mo265679m(@NotNull AbstractC84454k snapshot) {
        C84470y.m265925b();
        throw new KotlinNothingValueException();
    }

    @Override // p760y0.AbstractC84454k
    @NotNull
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public Void mo265680n(@NotNull AbstractC84454k snapshot) {
        C84470y.m265925b();
        throw new KotlinNothingValueException();
    }

    /* renamed from: F */
    public void m265790F(Function1<Object, Unit> function1) {
        this.readObserver = function1;
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: d */
    public void mo265678d() {
        AbstractC84454k abstractC84454k;
        m265758t(true);
        if (!this.ownsPreviousSnapshot || (abstractC84454k = this.previousSnapshot) == null) {
            return;
        }
        abstractC84454k.mo265678d();
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: f */
    public int getId() {
        return m265785A().getId();
    }

    @Override // p760y0.AbstractC84454k
    @NotNull
    /* renamed from: g */
    public C84459n getInvalid() {
        return m265785A().getInvalid();
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: i */
    public boolean mo265718i() {
        return m265785A().mo265718i();
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: k */
    public Function1<Object, Unit> mo265720k() {
        return this.writeObserver;
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: o */
    public void mo265681o() {
        m265785A().mo265681o();
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: p */
    public void mo265721p(@NotNull InterfaceC84447g0 state) {
        m265785A().mo265721p(state);
    }

    @Override // p760y0.AbstractC84454k
    @NotNull
    /* renamed from: x */
    public AbstractC84454k mo265682x(Function1<Object, Unit> readObserver) {
        Function1<Object, Unit> function1M265824L = C84461p.m265824L(readObserver, mo265717h(), false, 4, null);
        return !this.mergeParentObservers ? C84461p.m265816D(m265785A().mo265682x(null), function1M265824L, true) : m265785A().mo265682x(function1M265824L);
    }
}
