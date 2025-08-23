package p760y0;

import androidx.collection.C1770o0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.Set;
import kotlin.C53412b;
import kotlin.C53476o1;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p760y0.AbstractC84454k;

/* compiled from: Snapshot.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 /2\u00020\u0001:\u0001\"B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\u00002\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0000H\u0011¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0000H\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0000H ¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0000H ¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H ¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH ¢\u0006\u0004\b\u001a\u0010\nJ\u000f\u0010\u001b\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001b\u0010\nJ\u000f\u0010\u001c\u001a\u00020\bH\u0010¢\u0006\u0004\b\u001c\u0010\nJ\u000f\u0010\u001d\u001a\u00020\bH\u0010¢\u0006\u0004\b\u001d\u0010\nJ\u000f\u0010\u001e\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001e\u0010\nJ\u000f\u0010\u001f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001f\u0010\nJ\u000f\u0010 \u001a\u00020\u0002H\u0000¢\u0006\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010\u0003\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u00028\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010)\u001a\u0004\b*\u0010!\"\u0004\b+\u0010,R\"\u00103\u001a\u00020-8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u00105\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\t\u0010)\u0012\u0004\b4\u0010\nR$\u00109\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u00028P@PX\u0090\u000e¢\u0006\f\u001a\u0004\b7\u0010!\"\u0004\b8\u0010,R\u0014\u0010;\u001a\u00020-8&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u00100R(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b8 X¡\u0004¢\u0006\f\u0012\u0004\b>\u0010\n\u001a\u0004\b<\u0010=R\"\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b8 X \u0004¢\u0006\u0006\u001a\u0004\b?\u0010=\u0082\u0001\u0004ABCD¨\u0006E"}, m122960d2 = {"Ly0/k;", "", "", "id", "Ly0/n;", "invalid", "<init>", "(ILy0/n;)V", "", "d", "()V", "Lkotlin/Function1;", "readObserver", "x", "(Lkotlin/jvm/functions/Function1;)Ly0/k;", "l", "()Ly0/k;", "snapshot", "s", "(Ly0/k;)V", "m", "n", "Ly0/g0;", "state", "p", "(Ly0/g0;)V", "o", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "r", "z", "q", "y", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ly0/n;", "g", "()Ly0/n;", Defaults.ABLY_VERSION_PARAM, "(Ly0/n;)V", "<set-?>", "I", PhoneLaunchActivity.TAG, "u", "(I)V", "", "Z", "e", "()Z", "t", "(Z)V", "disposed", "getPinningTrackingHandle$annotations", "pinningTrackingHandle", "value", "j", "w", "writeCount", "i", "readOnly", "h", "()Lkotlin/jvm/functions/Function1;", "getReadObserver$annotations", "k", "writeObserver", "Ly0/c;", "Ly0/e;", "Ly0/h;", "Ly0/l0;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y0.k */
/* loaded from: classes.dex */
public abstract class AbstractC84454k {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f348022f = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public C84459n invalid;

    /* renamed from: b, reason: from kotlin metadata */
    public int id;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean disposed;

    /* renamed from: d, reason: from kotlin metadata */
    public int pinningTrackingHandle;

    /* compiled from: Snapshot.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00072\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ=\u0010\f\u001a\u00020\u000b2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJQ\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0018\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001d\u001a\u00020\u001c2\u001e\u0010\u0017\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u001b\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\u001c2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\u0003J\r\u0010\"\u001a\u00020\u0005¢\u0006\u0004\b\"\u0010\u0003R\u0011\u0010%\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010)\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001c\u0010,\u001a\u0004\u0018\u00010\u00078@X\u0081\u0004¢\u0006\f\u0012\u0004\b+\u0010\u0003\u001a\u0004\b*\u0010$¨\u0006-"}, m122960d2 = {"Ly0/k$a;", "", "<init>", "()V", "Lkotlin/Function1;", "", "readObserver", "Ly0/k;", "p", "(Lkotlin/jvm/functions/Function1;)Ly0/k;", "writeObserver", "Ly0/c;", "o", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ly0/c;", "T", "Lkotlin/Function0;", "block", "h", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "previous", PhoneLaunchActivity.TAG, "(Ly0/k;)Ly0/k;", "nonObservable", "observer", "m", "(Ly0/k;Ly0/k;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "", "Ly0/f;", "i", "(Lkotlin/jvm/functions/Function2;)Ly0/f;", "k", "(Lkotlin/jvm/functions/Function1;)Ly0/f;", "g", "n", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ly0/k;", "current", "", "e", "()Z", "isInSnapshot", "d", "getCurrentThreadSnapshot$annotations", "currentThreadSnapshot", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: y0.k$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: j */
        public static final void m265765j(Function2 function2) {
            synchronized (C84461p.m265821I()) {
                C84461p.f348066h = CollectionsKt.m123316S0(C84461p.f348066h, function2);
                Unit unit = Unit.f159932a;
            }
        }

        /* renamed from: l */
        public static final void m265766l(Function1 function1) {
            synchronized (C84461p.m265821I()) {
                C84461p.f348067i = CollectionsKt.m123316S0(C84461p.f348067i, function1);
                Unit unit = Unit.f159932a;
            }
            C84461p.m265814B();
        }

        @NotNull
        /* renamed from: c */
        public final AbstractC84454k m265767c() {
            return C84461p.m265820H();
        }

        /* renamed from: d */
        public final AbstractC84454k m265768d() {
            return (AbstractC84454k) C84461p.f348060b.m167692a();
        }

        /* renamed from: e */
        public final boolean m265769e() {
            return C84461p.f348060b.m167692a() != null;
        }

        @PublishedApi
        @NotNull
        /* renamed from: f */
        public final AbstractC84454k m265770f(AbstractC84454k previous) {
            if (previous instanceof C84455k0) {
                C84455k0 c84455k0 = (C84455k0) previous;
                if (c84455k0.getThreadId() == C53412b.m167368a()) {
                    c84455k0.m265783X(null);
                    return previous;
                }
            }
            if (previous instanceof C84457l0) {
                C84457l0 c84457l0 = (C84457l0) previous;
                if (c84457l0.m265787C() == C53412b.m167368a()) {
                    c84457l0.m265790F(null);
                    return previous;
                }
            }
            AbstractC84454k abstractC84454kM265817E = C84461p.m265817E(previous, null, false, 6, null);
            abstractC84454kM265817E.m265755l();
            return abstractC84454kM265817E;
        }

        /* renamed from: g */
        public final void m265771g() {
            C84461p.m265820H().mo265681o();
        }

        /* renamed from: h */
        public final <T> T m265772h(Function1<Object, Unit> readObserver, Function1<Object, Unit> writeObserver, @NotNull Function0<? extends T> block) {
            AbstractC84454k c84455k0;
            if (readObserver == null && writeObserver == null) {
                return block.invoke();
            }
            AbstractC84454k abstractC84454k = (AbstractC84454k) C84461p.f348060b.m167692a();
            if (abstractC84454k instanceof C84455k0) {
                C84455k0 c84455k02 = (C84455k0) abstractC84454k;
                if (c84455k02.getThreadId() == C53412b.m167368a()) {
                    Function1<Object, Unit> function1Mo265705H = c84455k02.mo265717h();
                    Function1<Object, Unit> function1Mo265720k = c84455k02.mo265720k();
                    try {
                        ((C84455k0) abstractC84454k).m265783X(C84461p.m265824L(readObserver, function1Mo265705H, false, 4, null));
                        ((C84455k0) abstractC84454k).m265784Y(C84461p.m265825M(writeObserver, function1Mo265720k));
                        return block.invoke();
                    } finally {
                        c84455k02.m265783X(function1Mo265705H);
                        c84455k02.m265784Y(function1Mo265720k);
                    }
                }
            }
            if (abstractC84454k == null || (abstractC84454k instanceof C84438c)) {
                c84455k0 = new C84455k0(abstractC84454k instanceof C84438c ? (C84438c) abstractC84454k : null, readObserver, writeObserver, true, false);
            } else {
                if (readObserver == null) {
                    return block.invoke();
                }
                c84455k0 = abstractC84454k.mo265682x(readObserver);
            }
            try {
                AbstractC84454k abstractC84454kM265755l = c84455k0.m265755l();
                try {
                    T tInvoke = block.invoke();
                    c84455k0.m265757s(abstractC84454kM265755l);
                    c84455k0.mo265678d();
                    return tInvoke;
                } catch (Throwable th4) {
                    c84455k0.m265757s(abstractC84454kM265755l);
                    throw th4;
                }
            } catch (Throwable th5) {
                c84455k0.mo265678d();
                throw th5;
            }
        }

        @NotNull
        /* renamed from: i */
        public final InterfaceC84444f m265773i(@NotNull final Function2<? super Set<? extends Object>, ? super AbstractC84454k, Unit> observer) {
            C84461p.m265813A(C84461p.f348059a);
            synchronized (C84461p.m265821I()) {
                C84461p.f348066h = CollectionsKt.m123320W0(C84461p.f348066h, observer);
                Unit unit = Unit.f159932a;
            }
            return new InterfaceC84444f() { // from class: y0.i
                @Override // p760y0.InterfaceC84444f
                public final void dispose() {
                    AbstractC84454k.Companion.m265765j(observer);
                }
            };
        }

        @NotNull
        /* renamed from: k */
        public final InterfaceC84444f m265774k(@NotNull final Function1<Object, Unit> observer) {
            synchronized (C84461p.m265821I()) {
                C84461p.f348067i = CollectionsKt.m123320W0(C84461p.f348067i, observer);
                Unit unit = Unit.f159932a;
            }
            C84461p.m265814B();
            return new InterfaceC84444f() { // from class: y0.j
                @Override // p760y0.InterfaceC84444f
                public final void dispose() {
                    AbstractC84454k.Companion.m265766l(observer);
                }
            };
        }

        @PublishedApi
        /* renamed from: m */
        public final void m265775m(AbstractC84454k previous, @NotNull AbstractC84454k nonObservable, Function1<Object, Unit> observer) {
            if (previous != nonObservable) {
                nonObservable.m265757s(previous);
                nonObservable.mo265678d();
            } else if (previous instanceof C84455k0) {
                ((C84455k0) previous).m265783X(observer);
            } else {
                if (previous instanceof C84457l0) {
                    ((C84457l0) previous).m265790F(observer);
                    return;
                }
                throw new IllegalStateException(("Non-transparent snapshot was reused: " + previous).toString());
            }
        }

        /* renamed from: n */
        public final void m265776n() {
            boolean z14;
            synchronized (C84461p.m265821I()) {
                C1770o0<InterfaceC84447g0> c1770o0Mo265702E = ((C84434a) C84461p.f348068j.get()).mo265702E();
                z14 = false;
                if (c1770o0Mo265702E != null) {
                    if (c1770o0Mo265702E.m6298e()) {
                        z14 = true;
                    }
                }
            }
            if (z14) {
                C84461p.m265814B();
            }
        }

        @NotNull
        /* renamed from: o */
        public final C84438c m265777o(Function1<Object, Unit> readObserver, Function1<Object, Unit> writeObserver) {
            C84438c c84438cMo265675Q;
            AbstractC84454k abstractC84454kM265820H = C84461p.m265820H();
            C84438c c84438c = abstractC84454kM265820H instanceof C84438c ? (C84438c) abstractC84454kM265820H : null;
            if (c84438c == null || (c84438cMo265675Q = c84438c.mo265675Q(readObserver, writeObserver)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            return c84438cMo265675Q;
        }

        @NotNull
        /* renamed from: p */
        public final AbstractC84454k m265778p(Function1<Object, Unit> readObserver) {
            return C84461p.m265820H().mo265682x(readObserver);
        }

        public Companion() {
        }
    }

    public /* synthetic */ AbstractC84454k(int i14, C84459n c84459n, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, c84459n);
    }

    /* renamed from: b */
    public final void m265751b() {
        synchronized (C84461p.m265821I()) {
            mo265716c();
            mo265722r();
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: c */
    public void mo265716c() {
        C84461p.f348062d = C84461p.f348062d.m265806q(getId());
    }

    /* renamed from: d */
    public void mo265678d() {
        this.disposed = true;
        synchronized (C84461p.m265821I()) {
            m265756q();
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: e, reason: from getter */
    public final boolean getDisposed() {
        return this.disposed;
    }

    /* renamed from: f, reason: from getter */
    public int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public C84459n getInvalid() {
        return this.invalid;
    }

    /* renamed from: h */
    public abstract Function1<Object, Unit> mo265717h();

    /* renamed from: i */
    public abstract boolean mo265718i();

    /* renamed from: j */
    public int mo265719j() {
        return 0;
    }

    /* renamed from: k */
    public abstract Function1<Object, Unit> mo265720k();

    @PublishedApi
    /* renamed from: l */
    public AbstractC84454k m265755l() {
        AbstractC84454k abstractC84454k = (AbstractC84454k) C84461p.f348060b.m167692a();
        C84461p.f348060b.m167693b(this);
        return abstractC84454k;
    }

    /* renamed from: m */
    public abstract void mo265679m(@NotNull AbstractC84454k snapshot);

    /* renamed from: n */
    public abstract void mo265680n(@NotNull AbstractC84454k snapshot);

    /* renamed from: o */
    public abstract void mo265681o();

    /* renamed from: p */
    public abstract void mo265721p(@NotNull InterfaceC84447g0 state);

    /* renamed from: q */
    public final void m265756q() {
        int i14 = this.pinningTrackingHandle;
        if (i14 >= 0) {
            C84461p.m265837Y(i14);
            this.pinningTrackingHandle = -1;
        }
    }

    /* renamed from: r */
    public void mo265722r() {
        m265756q();
    }

    @PublishedApi
    /* renamed from: s */
    public void m265757s(AbstractC84454k snapshot) {
        C84461p.f348060b.m167693b(snapshot);
    }

    /* renamed from: t */
    public final void m265758t(boolean z14) {
        this.disposed = z14;
    }

    /* renamed from: u */
    public void mo265759u(int i14) {
        this.id = i14;
    }

    /* renamed from: v */
    public void mo265760v(@NotNull C84459n c84459n) {
        this.invalid = c84459n;
    }

    /* renamed from: w */
    public void mo265723w(int i14) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    @NotNull
    /* renamed from: x */
    public abstract AbstractC84454k mo265682x(Function1<Object, Unit> readObserver);

    /* renamed from: y */
    public final int m265761y() {
        int i14 = this.pinningTrackingHandle;
        this.pinningTrackingHandle = -1;
        return i14;
    }

    /* renamed from: z */
    public final void m265762z() {
        if (this.disposed) {
            C53476o1.m167579a("Cannot use a disposed snapshot");
        }
    }

    public AbstractC84454k(int i14, C84459n c84459n) {
        this.invalid = c84459n;
        this.id = i14;
        this.pinningTrackingHandle = i14 != 0 ? C84461p.m265844c0(i14, getInvalid()) : -1;
    }
}
