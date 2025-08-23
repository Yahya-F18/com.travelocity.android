package p760y0;

import androidx.collection.C1770o0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import io.ably.lib.transport.Defaults;
import kotlin.C53412b;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: Snapshot.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0010¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u00020\u00172\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010\u001b\u001a\u00020\u00012\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0010¢\u0006\u0004\b\u001d\u0010\u000eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0017H\u0010¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0017H\u0010¢\u0006\u0004\b\"\u0010!R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&RF\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0010@VX\u0090\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.RF\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0010@VX\u0090\u000e¢\u0006\u0012\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R\u001a\u00106\u001a\u0002028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u00103\u001a\u0004\b4\u00105R$\u0010<\u001a\u0002072\u0006\u00108\u001a\u0002078V@PX\u0096\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b'\u0010;R$\u0010A\u001a\u00020=2\u0006\u00108\u001a\u00020=8P@PX\u0090\u000e¢\u0006\f\u001a\u0004\b>\u0010?\"\u0004\b)\u0010@R4\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010B2\u000e\u00108\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010B8P@VX\u0090\u000e¢\u0006\f\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010I\u001a\u0002072\u0006\u00108\u001a\u0002078P@PX\u0090\u000e¢\u0006\f\u001a\u0004\bH\u0010:\"\u0004\b/\u0010;R\u0014\u0010L\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010O\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010N¨\u0006P"}, m122960d2 = {"Ly0/k0;", "Ly0/c;", "parentSnapshot", "Lkotlin/Function1;", "", "", "specifiedReadObserver", "specifiedWriteObserver", "", "mergeParentObservers", "ownsParentSnapshot", "<init>", "(Ly0/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZ)V", "d", "()V", "Ly0/l;", "C", "()Ly0/l;", "Ly0/g0;", "state", "p", "(Ly0/g0;)V", "readObserver", "Ly0/k;", "x", "(Lkotlin/jvm/functions/Function1;)Ly0/k;", "writeObserver", "Q", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ly0/c;", "o", "snapshot", "", "V", "(Ly0/k;)Ljava/lang/Void;", "W", "s", "Ly0/c;", "t", "Z", "u", "<set-?>", Defaults.ABLY_VERSION_PARAM, "Lkotlin/jvm/functions/Function1;", "H", "()Lkotlin/jvm/functions/Function1;", "X", "(Lkotlin/jvm/functions/Function1;)V", "w", "k", "Y", "", "J", "U", "()J", "threadId", "", "value", PhoneLaunchActivity.TAG, "()I", "(I)V", "id", "Ly0/n;", "g", "()Ly0/n;", "(Ly0/n;)V", "invalid", "Landroidx/collection/o0;", "E", "()Landroidx/collection/o0;", "P", "(Landroidx/collection/o0;)V", "modified", "j", "writeCount", "i", "()Z", "readOnly", "T", "()Ly0/c;", "currentSnapshot", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y0.k0 */
/* loaded from: classes.dex */
public final class C84455k0 extends C84438c {

    /* renamed from: s, reason: from kotlin metadata */
    public final C84438c parentSnapshot;

    /* renamed from: t, reason: from kotlin metadata */
    public final boolean mergeParentObservers;

    /* renamed from: u, reason: from kotlin metadata */
    public final boolean ownsParentSnapshot;

    /* renamed from: v, reason: from kotlin metadata */
    public Function1<Object, Unit> readObserver;

    /* renamed from: w, reason: from kotlin metadata */
    public Function1<Object, Unit> writeObserver;

    /* renamed from: x, reason: from kotlin metadata */
    public final long threadId;

    public C84455k0(C84438c c84438c, Function1<Object, Unit> function1, Function1<Object, Unit> function12, boolean z14, boolean z15) {
        Function1<Object, Unit> function1Mo265720k;
        Function1<Object, Unit> function1Mo265717h;
        super(0, C84459n.INSTANCE.m265811a(), C84461p.m265823K(function1, (c84438c == null || (function1Mo265717h = c84438c.mo265717h()) == null) ? ((C84434a) C84461p.f348068j.get()).mo265717h() : function1Mo265717h, z14), C84461p.m265825M(function12, (c84438c == null || (function1Mo265720k = c84438c.mo265720k()) == null) ? ((C84434a) C84461p.f348068j.get()).mo265720k() : function1Mo265720k));
        this.parentSnapshot = c84438c;
        this.mergeParentObservers = z14;
        this.ownsParentSnapshot = z15;
        this.readObserver = super.mo265717h();
        this.writeObserver = super.mo265720k();
        this.threadId = C53412b.m167368a();
    }

    @Override // p760y0.C84438c
    @NotNull
    /* renamed from: C */
    public AbstractC84456l mo265674C() {
        return m265779T().mo265674C();
    }

    @Override // p760y0.C84438c
    /* renamed from: E */
    public C1770o0<InterfaceC84447g0> mo265702E() {
        return m265779T().mo265702E();
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public Function1<Object, Unit> mo265717h() {
        return this.readObserver;
    }

    @Override // p760y0.C84438c
    /* renamed from: P */
    public void mo265713P(C1770o0<InterfaceC84447g0> c1770o0) {
        C84470y.m265925b();
        throw new KotlinNothingValueException();
    }

    @Override // p760y0.C84438c
    @NotNull
    /* renamed from: Q */
    public C84438c mo265675Q(Function1<Object, Unit> readObserver, Function1<Object, Unit> writeObserver) {
        Function1<Object, Unit> function1M265824L = C84461p.m265824L(readObserver, mo265717h(), false, 4, null);
        Function1<Object, Unit> function1M265825M = C84461p.m265825M(writeObserver, mo265720k());
        return !this.mergeParentObservers ? new C84455k0(m265779T().mo265675Q(null, function1M265825M), function1M265824L, function1M265825M, false, true) : m265779T().mo265675Q(function1M265824L, function1M265825M);
    }

    /* renamed from: T */
    public final C84438c m265779T() {
        C84438c c84438c = this.parentSnapshot;
        return c84438c == null ? (C84438c) C84461p.f348068j.get() : c84438c;
    }

    /* renamed from: U, reason: from getter */
    public final long getThreadId() {
        return this.threadId;
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    @NotNull
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public Void mo265679m(@NotNull AbstractC84454k snapshot) {
        C84470y.m265925b();
        throw new KotlinNothingValueException();
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    @NotNull
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public Void mo265680n(@NotNull AbstractC84454k snapshot) {
        C84470y.m265925b();
        throw new KotlinNothingValueException();
    }

    /* renamed from: X */
    public void m265783X(Function1<Object, Unit> function1) {
        this.readObserver = function1;
    }

    /* renamed from: Y */
    public void m265784Y(Function1<Object, Unit> function1) {
        this.writeObserver = function1;
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    /* renamed from: d */
    public void mo265678d() {
        C84438c c84438c;
        m265758t(true);
        if (!this.ownsParentSnapshot || (c84438c = this.parentSnapshot) == null) {
            return;
        }
        c84438c.mo265678d();
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: f */
    public int getId() {
        return m265779T().getId();
    }

    @Override // p760y0.AbstractC84454k
    @NotNull
    /* renamed from: g */
    public C84459n getInvalid() {
        return m265779T().getInvalid();
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    /* renamed from: i */
    public boolean mo265718i() {
        return m265779T().mo265718i();
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    /* renamed from: j */
    public int getWriteCount() {
        return m265779T().getWriteCount();
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    /* renamed from: k */
    public Function1<Object, Unit> mo265720k() {
        return this.writeObserver;
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    /* renamed from: o */
    public void mo265681o() {
        m265779T().mo265681o();
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    /* renamed from: p */
    public void mo265721p(@NotNull InterfaceC84447g0 state) {
        m265779T().mo265721p(state);
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: u */
    public void mo265759u(int i14) {
        C84470y.m265925b();
        throw new KotlinNothingValueException();
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: v */
    public void mo265760v(@NotNull C84459n c84459n) {
        C84470y.m265925b();
        throw new KotlinNothingValueException();
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    /* renamed from: w */
    public void mo265723w(int i14) {
        m265779T().mo265723w(i14);
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    @NotNull
    /* renamed from: x */
    public AbstractC84454k mo265682x(Function1<Object, Unit> readObserver) {
        Function1<Object, Unit> function1M265824L = C84461p.m265824L(readObserver, mo265717h(), false, 4, null);
        return !this.mergeParentObservers ? C84461p.m265816D(m265779T().mo265682x(null), function1M265824L, true) : m265779T().mo265682x(function1M265824L);
    }
}
