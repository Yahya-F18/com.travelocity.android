package xv3;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import du3.C23268a;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84046b2;

/* compiled from: Job.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0014\u0010\u0010\u001a\u00020\u000f*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0016\u001a\u00020\u000f*\u00020\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0011\u0010\u0018\u001a\u00020\u000f*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001a\u001a\u00020\u000f*\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001b\u001a%\u0010\u001f\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010!\u001a\u00020\u000f*\u00020\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014¢\u0006\u0004\b!\u0010\u0017\"\u0015\u0010$\u001a\u00020\u0001*\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\"\u0010#\"\u0015\u0010'\u001a\u00020\u0000*\u00020\u00128F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Lxv3/b2;", "", "invokeImmediately", "Lxv3/f2;", "handler", "Lxv3/g1;", "n", "(Lxv3/b2;ZLxv3/f2;)Lxv3/g1;", LocalState.JSON_PROPERTY_PARENT, "Lxv3/a0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxv3/b2;)Lxv3/a0;", "handle", "j", "(Lxv3/b2;Lxv3/g1;)Lxv3/g1;", "", "g", "(Lxv3/b2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/coroutines/CoroutineContext;Ljava/util/concurrent/CancellationException;)V", "l", "(Lxv3/b2;)V", "k", "(Lkotlin/coroutines/CoroutineContext;)V", "", GrowthMobileProviderImpl.MESSAGE, "", "d", "(Lxv3/b2;Ljava/lang/String;Ljava/lang/Throwable;)V", "h", "p", "(Lkotlin/coroutines/CoroutineContext;)Z", "isActive", "m", "(Lkotlin/coroutines/CoroutineContext;)Lxv3/b2;", "job", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/JobKt")
@SourceDebugExtension
/* renamed from: xv3.e2 */
/* loaded from: classes11.dex */
public final /* synthetic */ class C84061e2 {

    /* compiled from: Job.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xv3.e2$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        public a(Object obj) {
            super(1, obj, AbstractC84066f2.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            m264514r(th4);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m264514r(Throwable th4) {
            ((AbstractC84066f2) this.receiver).mo264422v(th4);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC84039a0 m264498a(InterfaceC84046b2 interfaceC84046b2) {
        return new C84051c2(interfaceC84046b2);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC84039a0 m264499b(InterfaceC84046b2 interfaceC84046b2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC84046b2 = null;
        }
        return C84056d2.m264464a(interfaceC84046b2);
    }

    /* renamed from: c */
    public static final void m264500c(@NotNull CoroutineContext coroutineContext, CancellationException cancellationException) {
        InterfaceC84046b2 interfaceC84046b2 = (InterfaceC84046b2) coroutineContext.get(InterfaceC84046b2.INSTANCE);
        if (interfaceC84046b2 != null) {
            interfaceC84046b2.mo264434d(cancellationException);
        }
    }

    /* renamed from: d */
    public static final void m264501d(@NotNull InterfaceC84046b2 interfaceC84046b2, @NotNull String str, Throwable th4) {
        interfaceC84046b2.mo264434d(C84108p1.m264722a(str, th4));
    }

    /* renamed from: e */
    public static /* synthetic */ void m264502e(CoroutineContext coroutineContext, CancellationException cancellationException, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            cancellationException = null;
        }
        C84056d2.m264466c(coroutineContext, cancellationException);
    }

    /* renamed from: f */
    public static /* synthetic */ void m264503f(InterfaceC84046b2 interfaceC84046b2, String str, Throwable th4, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            th4 = null;
        }
        C84056d2.m264467d(interfaceC84046b2, str, th4);
    }

    /* renamed from: g */
    public static final Object m264504g(@NotNull InterfaceC84046b2 interfaceC84046b2, @NotNull Continuation<? super Unit> continuation) {
        InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        Object objMo264435l0 = interfaceC84046b2.mo264435l0(continuation);
        return objMo264435l0 == C23268a.m68194g() ? objMo264435l0 : Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m264505h(@NotNull CoroutineContext coroutineContext, CancellationException cancellationException) {
        Sequence<InterfaceC84046b2> sequenceMo264433c;
        InterfaceC84046b2 interfaceC84046b2 = (InterfaceC84046b2) coroutineContext.get(InterfaceC84046b2.INSTANCE);
        if (interfaceC84046b2 == null || (sequenceMo264433c = interfaceC84046b2.mo264433c()) == null) {
            return;
        }
        Iterator<InterfaceC84046b2> it = sequenceMo264433c.iterator();
        while (it.hasNext()) {
            it.next().mo264434d(cancellationException);
        }
    }

    /* renamed from: i */
    public static /* synthetic */ void m264506i(CoroutineContext coroutineContext, CancellationException cancellationException, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            cancellationException = null;
        }
        C84056d2.m264471h(coroutineContext, cancellationException);
    }

    @NotNull
    /* renamed from: j */
    public static final InterfaceC84070g1 m264507j(@NotNull InterfaceC84046b2 interfaceC84046b2, @NotNull InterfaceC84070g1 interfaceC84070g1) {
        return m264512o(interfaceC84046b2, false, new C84080i1(interfaceC84070g1), 1, null);
    }

    /* renamed from: k */
    public static final void m264508k(@NotNull CoroutineContext coroutineContext) {
        InterfaceC84046b2 interfaceC84046b2 = (InterfaceC84046b2) coroutineContext.get(InterfaceC84046b2.INSTANCE);
        if (interfaceC84046b2 != null) {
            C84056d2.m264475l(interfaceC84046b2);
        }
    }

    /* renamed from: l */
    public static final void m264509l(@NotNull InterfaceC84046b2 interfaceC84046b2) {
        if (!interfaceC84046b2.mo264413a()) {
            throw interfaceC84046b2.mo264432Z();
        }
    }

    @NotNull
    /* renamed from: m */
    public static final InterfaceC84046b2 m264510m(@NotNull CoroutineContext coroutineContext) {
        InterfaceC84046b2 interfaceC84046b2 = (InterfaceC84046b2) coroutineContext.get(InterfaceC84046b2.INSTANCE);
        if (interfaceC84046b2 != null) {
            return interfaceC84046b2;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + coroutineContext).toString());
    }

    @NotNull
    /* renamed from: n */
    public static final InterfaceC84070g1 m264511n(@NotNull InterfaceC84046b2 interfaceC84046b2, boolean z14, @NotNull AbstractC84066f2 abstractC84066f2) {
        return interfaceC84046b2 instanceof C84071g2 ? ((C84071g2) interfaceC84046b2).m264570v0(z14, abstractC84066f2) : interfaceC84046b2.mo264431Y(abstractC84066f2.mo264421u(), z14, new a(abstractC84066f2));
    }

    /* renamed from: o */
    public static /* synthetic */ InterfaceC84070g1 m264512o(InterfaceC84046b2 interfaceC84046b2, boolean z14, AbstractC84066f2 abstractC84066f2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        return C84056d2.m264477n(interfaceC84046b2, z14, abstractC84066f2);
    }

    /* renamed from: p */
    public static final boolean m264513p(@NotNull CoroutineContext coroutineContext) {
        InterfaceC84046b2 interfaceC84046b2 = (InterfaceC84046b2) coroutineContext.get(InterfaceC84046b2.INSTANCE);
        if (interfaceC84046b2 != null) {
            return interfaceC84046b2.mo264413a();
        }
        return true;
    }
}
