package iw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cw3.AbstractC20909z;
import du3.C23268a;
import hw3.InterfaceC33249j;
import iw3.C35704f;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p462o2.C56828b;
import xv3.AbstractC84087k0;
import xv3.C84106p;
import xv3.C84114r;
import xv3.C84119s0;
import xv3.InterfaceC84067f3;
import xv3.InterfaceC84098n;

/* compiled from: Mutex.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\u0016\u0010\u000bJ\u0019\u0010\u0017\u001a\u00020\u00132\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0015R\u007f\u0010$\u001am\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001d\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001e\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\t0\u00180\u0018j\u0002`!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0013\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00078\u0002X\u0082\u0004¨\u0006("}, m122960d2 = {"Liw3/f;", "Liw3/j;", "Liw3/a;", "", "locked", "<init>", "(Z)V", "", "owner", "", "d", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Z", "e", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "A", "(Ljava/lang/Object;)I", "C", "F", "Lkotlin/Function3;", "Lhw3/j;", "Lkotlin/ParameterName;", "name", "select", "param", "internalResult", "", "Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "h", "Lkotlin/jvm/functions/Function3;", "onSelectCancellationUnlockConstructor", "b", "()Z", "isLocked", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iw3.f */
/* loaded from: classes11.dex */
public class C35704f extends C35708j implements InterfaceC35699a {

    /* renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f136684i = AtomicReferenceFieldUpdater.newUpdater(C35704f.class, Object.class, "owner$volatile");

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function3<InterfaceC33249j<?>, Object, Object, Function3<Throwable, Object, CoroutineContext, Unit>> onSelectCancellationUnlockConstructor;
    private volatile /* synthetic */ Object owner$volatile;

    /* compiled from: Mutex.kt */
    @Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0097\u0001¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0006H\u0097\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u001a\u001a\u00020\u00022'\u0010\u0019\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00020\u0015j\u0002`\u0018H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ$\u0010 \u001a\u00020\u00022\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0096\u0001¢\u0006\u0004\b \u0010!J|\u0010)\u001a\u0004\u0018\u00010\u0006\"\b\b\u0000\u0010\"*\u00020\u00022\u0006\u0010#\u001a\u00028\u00002\b\u0010$\u001a\u0004\u0018\u00010\u00062M\u0010(\u001aI\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110&¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u0002\u0018\u00010%H\u0016¢\u0006\u0004\b)\u0010*Jp\u0010+\u001a\u00020\u0002\"\b\b\u0000\u0010\"*\u00020\u00022\u0006\u0010#\u001a\u00028\u00002M\u0010(\u001aI\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110&¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u0002\u0018\u00010%H\u0016¢\u0006\u0004\b+\u0010,J=\u0010-\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u00022#\u0010(\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0015H\u0097\u0001¢\u0006\u0004\b-\u0010.J\u001c\u00100\u001a\u00020\u0002*\u00020/2\u0006\u0010#\u001a\u00020\u0002H\u0097\u0001¢\u0006\u0004\b0\u00101J\u001e\u00104\u001a\u00020\u00022\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000202H\u0096\u0001¢\u0006\u0004\b4\u00105J$\u00106\u001a\u0004\u0018\u00010\u00062\u0006\u0010#\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010\u0006H\u0097\u0001¢\u0006\u0004\b6\u00107R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u00108R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u00109R\u000b\u0010'\u001a\u00020&8\u0016X\u0096\u0005R\u000b\u0010:\u001a\u00020\u00128\u0016X\u0096\u0005R\u000b\u0010;\u001a\u00020\u00128\u0016X\u0096\u0005R\u000b\u0010<\u001a\u00020\u00128\u0016X\u0096\u0005¨\u0006="}, m122960d2 = {"Liw3/f$a;", "Lxv3/n;", "", "Lxv3/f3;", "Lxv3/p;", "cont", "", "owner", "<init>", "(Liw3/f;Lxv3/p;Ljava/lang/Object;)V", "", "exception", "d0", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "token", "M", "(Ljava/lang/Object;)V", "cause", "", "G", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "O", "(Lkotlin/jvm/functions/Function1;)V", "Lcw3/z;", "segment", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "d", "(Lcw3/z;I)V", "R", "value", "idempotent", "Lkotlin/Function3;", "Lkotlin/coroutines/CoroutineContext;", "context", "onCancellation", "h", "(Lkotlin/Unit;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "e", "(Lkotlin/Unit;Lkotlin/jvm/functions/Function3;)V", "resume", "(VLkotlin/jvm/functions/Function1;)V", "Lxv3/k0;", "resumeUndispatched", "(Lkotlinx/coroutines/CoroutineDispatcher;V)V", "Lkotlin/Result;", "result", "resumeWith", "(Lkotlin/Result;)V", "tryResume", "(VLjava/lang/Object;)Ljava/lang/Object;", "Lxv3/p;", "Ljava/lang/Object;", "isActive", "isCancelled", "isCompleted", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: iw3.f$a */
    public final class a implements InterfaceC84098n<Unit>, InterfaceC84067f3 {

        /* renamed from: d, reason: from kotlin metadata */
        @JvmField
        @NotNull
        public final C84106p<Unit> cont;

        /* renamed from: e, reason: from kotlin metadata */
        @JvmField
        public final Object owner;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull C84106p<? super Unit> c84106p, Object obj) {
            this.cont = c84106p;
            this.owner = obj;
        }

        /* renamed from: f */
        public static final Unit m106802f(C35704f c35704f, a aVar, Throwable th4) {
            c35704f.mo106786e(aVar.owner);
            return Unit.f159932a;
        }

        /* renamed from: i */
        public static final Unit m106803i(C35704f c35704f, a aVar, Throwable th4, Unit unit, CoroutineContext coroutineContext) {
            C35704f.m106796z().set(c35704f, aVar.owner);
            c35704f.mo106786e(aVar.owner);
            return Unit.f159932a;
        }

        @Override // xv3.InterfaceC84098n
        /* renamed from: G */
        public boolean mo106804G(Throwable cause) {
            return this.cont.mo106804G(cause);
        }

        @Override // xv3.InterfaceC84098n
        /* renamed from: M */
        public void mo106806M(@NotNull Object token) {
            this.cont.mo106806M(token);
        }

        @Override // xv3.InterfaceC84098n
        /* renamed from: O */
        public void mo106807O(@NotNull Function1<? super Throwable, Unit> handler) {
            this.cont.mo106807O(handler);
        }

        @Override // xv3.InterfaceC84098n
        /* renamed from: a */
        public boolean mo106808a() {
            return this.cont.mo106808a();
        }

        @Override // xv3.InterfaceC84067f3
        /* renamed from: d */
        public void mo98478d(@NotNull AbstractC20909z<?> segment, int index) {
            this.cont.mo98478d(segment, index);
        }

        @Override // xv3.InterfaceC84098n
        /* renamed from: d0 */
        public Object mo106809d0(@NotNull Throwable exception) {
            return this.cont.mo106809d0(exception);
        }

        @Override // xv3.InterfaceC84098n
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public <R extends Unit> void mo106805L(@NotNull R value, Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation) {
            C35704f.m106796z().set(C35704f.this, this.owner);
            C84106p<Unit> c84106p = this.cont;
            final C35704f c35704f = C35704f.this;
            c84106p.m264698P(value, new Function1() { // from class: iw3.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C35704f.a.m106802f(c35704f, this, (Throwable) obj);
                }
            });
        }

        @Override // xv3.InterfaceC84098n
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo106815v(@NotNull AbstractC84087k0 abstractC84087k0, @NotNull Unit unit) {
            this.cont.mo106815v(abstractC84087k0, unit);
        }

        @Override // kotlin.coroutines.Continuation
        @NotNull
        public CoroutineContext getContext() {
            return this.cont.getContext();
        }

        @Override // xv3.InterfaceC84098n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public <R extends Unit> Object mo106813i0(@NotNull R value, Object idempotent, Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation) {
            final C35704f c35704f = C35704f.this;
            Object objMo106813i0 = this.cont.mo106813i0(value, idempotent, new Function3() { // from class: iw3.d
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return C35704f.a.m106803i(c35704f, this, (Throwable) obj, (Unit) obj2, (CoroutineContext) obj3);
                }
            });
            if (objMo106813i0 != null) {
                C35704f.m106796z().set(C35704f.this, this.owner);
            }
            return objMo106813i0;
        }

        @Override // xv3.InterfaceC84098n
        /* renamed from: r */
        public boolean mo106814r() {
            return this.cont.mo106814r();
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(@NotNull Object obj) {
            this.cont.resumeWith(obj);
        }
    }

    public C35704f(boolean z14) {
        super(1, z14 ? 1 : 0);
        this.owner$volatile = z14 ? null : C35705g.f136689a;
        this.onSelectCancellationUnlockConstructor = new Function3() { // from class: iw3.b
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C35704f.m106791D(this.f136677d, (InterfaceC33249j) obj, obj2, obj3);
            }
        };
    }

    /* renamed from: B */
    public static /* synthetic */ Object m106790B(C35704f c35704f, Object obj, Continuation<? super Unit> continuation) {
        if (c35704f.mo106783a(obj)) {
            return Unit.f159932a;
        }
        Object objM106798C = c35704f.m106798C(obj, continuation);
        return objM106798C == C23268a.m68194g() ? objM106798C : Unit.f159932a;
    }

    /* renamed from: D */
    public static final Function3 m106791D(final C35704f c35704f, InterfaceC33249j interfaceC33249j, final Object obj, Object obj2) {
        return new Function3() { // from class: iw3.c
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return C35704f.m106792E(this.f136678d, obj, (Throwable) obj3, obj4, (CoroutineContext) obj5);
            }
        };
    }

    /* renamed from: E */
    public static final Unit m106792E(C35704f c35704f, Object obj, Throwable th4, Object obj2, CoroutineContext coroutineContext) {
        c35704f.mo106786e(obj);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m106796z() {
        return f136684i;
    }

    /* renamed from: A */
    public final int m106797A(Object owner) {
        while (mo106784b()) {
            Object obj = f136684i.get(this);
            if (obj != C35705g.f136689a) {
                return obj == owner ? 1 : 2;
            }
        }
        return 0;
    }

    /* renamed from: C */
    public final Object m106798C(Object obj, Continuation<? super Unit> continuation) {
        C84106p c84106pM264727b = C84114r.m264727b(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation));
        try {
            m106829h(new a(c84106pM264727b, obj));
            Object objM264711u = c84106pM264727b.m264711u();
            if (objM264711u == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
        } catch (Throwable th4) {
            c84106pM264727b.m264696K();
            throw th4;
        }
    }

    /* renamed from: F */
    public final int m106799F(Object owner) {
        while (!m106835t()) {
            if (owner == null) {
                return 1;
            }
            int iM106797A = m106797A(owner);
            if (iM106797A == 1) {
                return 2;
            }
            if (iM106797A == 2) {
                return 1;
            }
        }
        f136684i.set(this, owner);
        return 0;
    }

    @Override // iw3.InterfaceC35699a
    /* renamed from: a */
    public boolean mo106783a(Object owner) {
        int iM106799F = m106799F(owner);
        if (iM106799F == 0) {
            return true;
        }
        if (iM106799F == 1) {
            return false;
        }
        if (iM106799F != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + owner).toString());
    }

    @Override // iw3.InterfaceC35699a
    /* renamed from: b */
    public boolean mo106784b() {
        return m106834m() == 0;
    }

    @Override // iw3.InterfaceC35699a
    /* renamed from: d */
    public Object mo106785d(Object obj, @NotNull Continuation<? super Unit> continuation) {
        return m106790B(this, obj, continuation);
    }

    @Override // iw3.InterfaceC35699a
    /* renamed from: e */
    public void mo106786e(Object owner) {
        while (mo106784b()) {
            Object obj = f136684i.get(this);
            if (obj != C35705g.f136689a) {
                if (obj != owner && owner != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj + ", but " + owner + " is expected").toString());
                }
                if (C56828b.m177246a(f136684i, this, obj, C35705g.f136689a)) {
                    release();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    @NotNull
    public String toString() {
        return "Mutex@" + C84119s0.m264734b(this) + "[isLocked=" + mo106784b() + ",owner=" + f136684i.get(this) + ']';
    }
}
