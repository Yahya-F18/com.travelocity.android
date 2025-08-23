package androidx.view;

import androidx.view.AbstractC4126q;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p419m.C45719a;
import p419m.C45720b;

/* compiled from: LifecycleRegistry.jvm.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \u00152\u00020\u0001:\u0002\u0010%B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u0016J\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\bJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010\bJ\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\u001aJ\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020(0'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u001b\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010,R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010.R\u0016\u00101\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00100R\u0016\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010&R\u0016\u00103\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010&R&\u00107\u001a\u0012\u0012\u0004\u0012\u00020\u001304j\b\u0012\u0004\u0012\u00020\u0013`58\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u00106R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0013088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R$\u0010>\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b%\u0010<\"\u0004\b=\u0010\u0016R\u0014\u0010@\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010?¨\u0006A"}, m122960d2 = {"Landroidx/lifecycle/z;", "Landroidx/lifecycle/q;", "Landroidx/lifecycle/x;", "provider", "", "enforceMainThread", "<init>", "(Landroidx/lifecycle/x;Z)V", "(Landroidx/lifecycle/x;)V", "Landroidx/lifecycle/q$a;", "event", "", "i", "(Landroidx/lifecycle/q$a;)V", "Landroidx/lifecycle/w;", "observer", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/w;)V", "d", "Landroidx/lifecycle/q$b;", "next", "k", "(Landroidx/lifecycle/q$b;)V", PhoneLaunchActivity.TAG, "(Landroidx/lifecycle/w;)Landroidx/lifecycle/q$b;", "l", "()V", "state", "m", "lifecycleOwner", "h", "e", "o", "", "methodName", "g", "(Ljava/lang/String;)V", "b", "Z", "Lm/a;", "Landroidx/lifecycle/z$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lm/a;", "observerMap", "Landroidx/lifecycle/q$b;", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "", "I", "addingObserverCounter", "handlingEvent", "newEventOccurred", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "parentStates", "Law3/e0;", "j", "Law3/e0;", "_currentStateFlow", "()Landroidx/lifecycle/q$b;", "n", "currentState", "()Z", "isSynced", "lifecycle-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.z */
/* loaded from: classes.dex */
public class C4153z extends AbstractC4126q {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean enforceMainThread;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public C45719a<InterfaceC4147w, b> observerMap;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public AbstractC4126q.b state;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<InterfaceC4149x> lifecycleOwner;

    /* renamed from: f, reason: from kotlin metadata */
    public int addingObserverCounter;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean handlingEvent;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean newEventOccurred;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public ArrayList<AbstractC4126q.b> parentStates;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC4126q.b> _currentStateFlow;

    /* compiled from: LifecycleRegistry.jvm.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/lifecycle/z$a;", "", "<init>", "()V", "Landroidx/lifecycle/q$b;", "state1", "state2", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/q$b;Landroidx/lifecycle/q$b;)Landroidx/lifecycle/q$b;", "lifecycle-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.z$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final AbstractC4126q.b m18810a(@NotNull AbstractC4126q.b state1, AbstractC4126q.b state2) {
            Intrinsics.checkNotNullParameter(state1, "state1");
            return (state2 == null || state2.compareTo(state1) >= 0) ? state1 : state2;
        }

        public Companion() {
        }
    }

    /* compiled from: LifecycleRegistry.jvm.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Landroidx/lifecycle/z$b;", "", "Landroidx/lifecycle/w;", "observer", "Landroidx/lifecycle/q$b;", "initialState", "<init>", "(Landroidx/lifecycle/w;Landroidx/lifecycle/q$b;)V", "Landroidx/lifecycle/x;", "owner", "Landroidx/lifecycle/q$a;", "event", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/x;Landroidx/lifecycle/q$a;)V", "Landroidx/lifecycle/q$b;", "b", "()Landroidx/lifecycle/q$b;", "setState", "(Landroidx/lifecycle/q$b;)V", "state", "Landroidx/lifecycle/u;", "Landroidx/lifecycle/u;", "getLifecycleObserver", "()Landroidx/lifecycle/u;", "setLifecycleObserver", "(Landroidx/lifecycle/u;)V", "lifecycleObserver", "lifecycle-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.z$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public AbstractC4126q.b state;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public InterfaceC4139u lifecycleObserver;

        public b(InterfaceC4147w interfaceC4147w, @NotNull AbstractC4126q.b initialState) {
            Intrinsics.checkNotNullParameter(initialState, "initialState");
            Intrinsics.m123812g(interfaceC4147w);
            this.lifecycleObserver = C4085d0.m18655f(interfaceC4147w);
            this.state = initialState;
        }

        /* renamed from: a */
        public final void m18811a(InterfaceC4149x owner, @NotNull AbstractC4126q.a event) {
            Intrinsics.checkNotNullParameter(event, "event");
            AbstractC4126q.b bVarM18750i = event.m18750i();
            this.state = C4153z.INSTANCE.m18810a(this.state, bVarM18750i);
            InterfaceC4139u interfaceC4139u = this.lifecycleObserver;
            Intrinsics.m123812g(owner);
            interfaceC4139u.onStateChanged(owner, event);
            this.state = bVarM18750i;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final AbstractC4126q.b getState() {
            return this.state;
        }
    }

    public C4153z(InterfaceC4149x interfaceC4149x, boolean z14) {
        this.enforceMainThread = z14;
        this.observerMap = new C45719a<>();
        AbstractC4126q.b bVar = AbstractC4126q.b.INITIALIZED;
        this.state = bVar;
        this.parentStates = new ArrayList<>();
        this.lifecycleOwner = new WeakReference<>(interfaceC4149x);
        this._currentStateFlow = C5629u0.m25784a(bVar);
    }

    @Override // androidx.view.AbstractC4126q
    /* renamed from: a */
    public void mo18743a(@NotNull InterfaceC4147w observer) {
        InterfaceC4149x interfaceC4149x;
        Intrinsics.checkNotNullParameter(observer, "observer");
        m18801g("addObserver");
        AbstractC4126q.b bVar = this.state;
        AbstractC4126q.b bVar2 = AbstractC4126q.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = AbstractC4126q.b.INITIALIZED;
        }
        b bVar3 = new b(observer, bVar2);
        if (this.observerMap.mo144016m(observer, bVar3) == null && (interfaceC4149x = this.lifecycleOwner.get()) != null) {
            boolean z14 = this.addingObserverCounter != 0 || this.handlingEvent;
            AbstractC4126q.b bVarM18800f = m18800f(observer);
            this.addingObserverCounter++;
            while (bVar3.getState().compareTo(bVarM18800f) < 0 && this.observerMap.contains(observer)) {
                m18807m(bVar3.getState());
                AbstractC4126q.a aVarM18752b = AbstractC4126q.a.INSTANCE.m18752b(bVar3.getState());
                if (aVarM18752b == null) {
                    throw new IllegalStateException("no event up from " + bVar3.getState());
                }
                bVar3.m18811a(interfaceC4149x, aVarM18752b);
                m18806l();
                bVarM18800f = m18800f(observer);
            }
            if (!z14) {
                m18809o();
            }
            this.addingObserverCounter--;
        }
    }

    @Override // androidx.view.AbstractC4126q
    @NotNull
    /* renamed from: b, reason: from getter */
    public AbstractC4126q.b getState() {
        return this.state;
    }

    @Override // androidx.view.AbstractC4126q
    /* renamed from: d */
    public void mo18746d(@NotNull InterfaceC4147w observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        m18801g("removeObserver");
        this.observerMap.mo144017n(observer);
    }

    /* renamed from: e */
    public final void m18799e(InterfaceC4149x lifecycleOwner) {
        Iterator<Map.Entry<InterfaceC4147w, b>> itDescendingIterator = this.observerMap.descendingIterator();
        Intrinsics.checkNotNullExpressionValue(itDescendingIterator, "observerMap.descendingIterator()");
        while (itDescendingIterator.hasNext() && !this.newEventOccurred) {
            Map.Entry<InterfaceC4147w, b> next = itDescendingIterator.next();
            Intrinsics.checkNotNullExpressionValue(next, "next()");
            InterfaceC4147w key = next.getKey();
            b value = next.getValue();
            while (value.getState().compareTo(this.state) > 0 && !this.newEventOccurred && this.observerMap.contains(key)) {
                AbstractC4126q.a aVarM18751a = AbstractC4126q.a.INSTANCE.m18751a(value.getState());
                if (aVarM18751a == null) {
                    throw new IllegalStateException("no event down from " + value.getState());
                }
                m18807m(aVarM18751a.m18750i());
                value.m18811a(lifecycleOwner, aVarM18751a);
                m18806l();
            }
        }
    }

    /* renamed from: f */
    public final AbstractC4126q.b m18800f(InterfaceC4147w observer) {
        b value;
        Map.Entry<InterfaceC4147w, b> entryM144018o = this.observerMap.m144018o(observer);
        AbstractC4126q.b bVar = null;
        AbstractC4126q.b state = (entryM144018o == null || (value = entryM144018o.getValue()) == null) ? null : value.getState();
        if (!this.parentStates.isEmpty()) {
            bVar = this.parentStates.get(r0.size() - 1);
        }
        Companion companion = INSTANCE;
        return companion.m18810a(companion.m18810a(this.state, state), bVar);
    }

    /* renamed from: g */
    public final void m18801g(String methodName) {
        if (!this.enforceMainThread || C4079b0.m18630a()) {
            return;
        }
        throw new IllegalStateException(("Method " + methodName + " must be called on the main thread").toString());
    }

    /* renamed from: h */
    public final void m18802h(InterfaceC4149x lifecycleOwner) {
        C45720b<InterfaceC4147w, b>.d dVarM144020j = this.observerMap.m144020j();
        Intrinsics.checkNotNullExpressionValue(dVarM144020j, "observerMap.iteratorWithAdditions()");
        while (dVarM144020j.hasNext() && !this.newEventOccurred) {
            Map.Entry next = dVarM144020j.next();
            InterfaceC4147w interfaceC4147w = (InterfaceC4147w) next.getKey();
            b bVar = (b) next.getValue();
            while (bVar.getState().compareTo(this.state) < 0 && !this.newEventOccurred && this.observerMap.contains(interfaceC4147w)) {
                m18807m(bVar.getState());
                AbstractC4126q.a aVarM18752b = AbstractC4126q.a.INSTANCE.m18752b(bVar.getState());
                if (aVarM18752b == null) {
                    throw new IllegalStateException("no event up from " + bVar.getState());
                }
                bVar.m18811a(lifecycleOwner, aVarM18752b);
                m18806l();
            }
        }
    }

    /* renamed from: i */
    public void m18803i(@NotNull AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        m18801g("handleLifecycleEvent");
        m18805k(event.m18750i());
    }

    /* renamed from: j */
    public final boolean m18804j() {
        if (this.observerMap.size() == 0) {
            return true;
        }
        Map.Entry<InterfaceC4147w, b> entryM144019b = this.observerMap.m144019b();
        Intrinsics.m123812g(entryM144019b);
        AbstractC4126q.b state = entryM144019b.getValue().getState();
        Map.Entry<InterfaceC4147w, b> entryM144021k = this.observerMap.m144021k();
        Intrinsics.m123812g(entryM144021k);
        AbstractC4126q.b state2 = entryM144021k.getValue().getState();
        return state == state2 && this.state == state2;
    }

    /* renamed from: k */
    public final void m18805k(AbstractC4126q.b next) {
        AbstractC4126q.b bVar = this.state;
        if (bVar == next) {
            return;
        }
        if (bVar == AbstractC4126q.b.INITIALIZED && next == AbstractC4126q.b.DESTROYED) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + next + ", but was " + this.state + " in component " + this.lifecycleOwner.get()).toString());
        }
        this.state = next;
        if (this.handlingEvent || this.addingObserverCounter != 0) {
            this.newEventOccurred = true;
            return;
        }
        this.handlingEvent = true;
        m18809o();
        this.handlingEvent = false;
        if (this.state == AbstractC4126q.b.DESTROYED) {
            this.observerMap = new C45719a<>();
        }
    }

    /* renamed from: l */
    public final void m18806l() {
        this.parentStates.remove(r1.size() - 1);
    }

    /* renamed from: m */
    public final void m18807m(AbstractC4126q.b state) {
        this.parentStates.add(state);
    }

    /* renamed from: n */
    public void m18808n(@NotNull AbstractC4126q.b state) {
        Intrinsics.checkNotNullParameter(state, "state");
        m18801g("setCurrentState");
        m18805k(state);
    }

    /* renamed from: o */
    public final void m18809o() {
        InterfaceC4149x interfaceC4149x = this.lifecycleOwner.get();
        if (interfaceC4149x == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!m18804j()) {
            this.newEventOccurred = false;
            AbstractC4126q.b bVar = this.state;
            Map.Entry<InterfaceC4147w, b> entryM144019b = this.observerMap.m144019b();
            Intrinsics.m123812g(entryM144019b);
            if (bVar.compareTo(entryM144019b.getValue().getState()) < 0) {
                m18799e(interfaceC4149x);
            }
            Map.Entry<InterfaceC4147w, b> entryM144021k = this.observerMap.m144021k();
            if (!this.newEventOccurred && entryM144021k != null && this.state.compareTo(entryM144021k.getValue().getState()) > 0) {
                m18802h(interfaceC4149x);
            }
        }
        this.newEventOccurred = false;
        this._currentStateFlow.setValue(getState());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4153z(@NotNull InterfaceC4149x provider) {
        this(provider, true);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }
}
