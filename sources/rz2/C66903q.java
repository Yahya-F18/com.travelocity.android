package rz2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import tj0.InterfaceC72636a0;
import tj0.InterfaceC72640c0;
import tz2.AbstractC74583o;
import tz2.InterfaceC74569a;
import tz2.InterfaceC74571c;
import tz2.InterfaceC74575g;
import tz2.InterfaceC74584p;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import xz2.InterfaceC84421c;

/* compiled from: CompositionLocals.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\"\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0010\u0010\f\"\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0016\u0010\f\"&\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\n\u0012\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001a\u0010\f\"\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00000\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\n\u001a\u0004\b\u001e\u0010\f\" \u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\n\u001a\u0004\b\"\u0010\f\"\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\u00078\u0006¢\u0006\f\n\u0004\b%\u0010\n\u001a\u0004\b&\u0010\f\"\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020(0\u00078\u0006¢\u0006\f\n\u0004\b)\u0010\n\u001a\u0004\b*\u0010\f\"\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020,0\u00078\u0006¢\u0006\f\n\u0004\b-\u0010\n\u001a\u0004\b.\u0010\f\"\u001d\u00103\u001a\b\u0012\u0004\u0012\u0002000\u00078\u0006¢\u0006\f\n\u0004\b1\u0010\n\u001a\u0004\b2\u0010\f\"\u001d\u00107\u001a\b\u0012\u0004\u0012\u0002040\u00078\u0006¢\u0006\f\n\u0004\b5\u0010\n\u001a\u0004\b6\u0010\f\"\u001d\u0010;\u001a\b\u0012\u0004\u0012\u0002080\u00078\u0006¢\u0006\f\n\u0004\b9\u0010\n\u001a\u0004\b:\u0010\f\"\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020<0\u00078\u0006¢\u0006\f\n\u0004\b=\u0010\n\u001a\u0004\b>\u0010\f\"\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020@0\u00078\u0006¢\u0006\f\n\u0004\bA\u0010\n\u001a\u0004\bB\u0010\f\"\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020@0\u00078\u0006¢\u0006\f\n\u0004\bD\u0010\n\u001a\u0004\bE\u0010\f¨\u0006G"}, m122960d2 = {"Ltz2/w;", "trackingProvider", "Lkotlin/Function0;", "", "content", "F", "(Ltz2/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Ln0/u1;", "Ltz2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "I", "()Ln0/u1;", "LocalClientInfoProvider", "Lxz2/c;", "b", "S", "getLocalSignalProvider$annotations", "()V", "LocalSignalProvider", "Lvj0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "L", "LocalEGSignalProvider", "Ltz2/o;", "d", "M", "getLocalExperimentProvider$annotations", "LocalExperimentProvider", "e", "U", "LocalTracking", "Ltz2/a;", PhoneLaunchActivity.TAG, "getLocalAnalyticsTracking", "LocalAnalyticsTracking", "Ltz2/u;", "g", "T", "LocalTelemetry", "Ltz2/g;", "h", "K", "LocalContextInput", "Loz2/a$a;", "i", "J", "LocalCommonVMComponentFactory", "Ltz2/p;", "j", "N", "LocalHTTPClientProvider", "Lla/c;", "k", "H", "LocalApolloClientProvider", "Ltj0/a0;", "l", "R", "LocalPerformanceTrackerProvider", "Ltj0/c0;", "m", "Q", "LocalPerformanceTrackableProvider", "", "n", "O", "LocalIsAppShellSRPCard", "o", "P", "LocalIsTabletMode", "shared-ui-core_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rz2.q */
/* loaded from: classes2.dex */
public final class C66903q {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<InterfaceC74571c> f267884a = C53482q.m167588d(null, new Function0() { // from class: rz2.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C66903q.m209741s();
        }
    }, 1, null);

    /* renamed from: b */
    @NotNull
    public static final AbstractC53500u1<InterfaceC84421c> f267885b = C53482q.m167588d(null, new Function0() { // from class: rz2.m
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C66903q.m209704C();
        }
    }, 1, null);

    /* renamed from: c */
    @NotNull
    public static final AbstractC53500u1<InterfaceC77835d> f267886c = C53482q.m167588d(null, new Function0() { // from class: rz2.n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C66903q.m209744v();
        }
    }, 1, null);

    /* renamed from: d */
    @NotNull
    public static final AbstractC53500u1<AbstractC74583o> f267887d = C53482q.m167588d(null, new Function0() { // from class: rz2.o
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C66903q.m209745w();
        }
    }, 1, null);

    /* renamed from: e */
    @NotNull
    public static final AbstractC53500u1<InterfaceC74591w> f267888e = C53482q.m167588d(null, new Function0() { // from class: rz2.p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C66903q.m209706E();
        }
    }, 1, null);

    /* renamed from: f */
    @NotNull
    public static final AbstractC53500u1<InterfaceC74569a> f267889f = C53482q.m167588d(null, new Function0() { // from class: rz2.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C66903q.m209733k();
            return null;
        }
    }, 1, null);

    /* renamed from: g */
    @NotNull
    public static final AbstractC53500u1<InterfaceC74589u> f267890g = C53482q.m167588d(null, new Function0() { // from class: rz2.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C66903q.m209705D();
        }
    }, 1, null);

    /* renamed from: h */
    @NotNull
    public static final AbstractC53500u1<InterfaceC74575g> f267891h = C53482q.m167588d(null, new Function0() { // from class: rz2.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C66903q.m209743u();
        }
    }, 1, null);

    /* renamed from: i */
    @NotNull
    public static final AbstractC53500u1<InterfaceC59117a.a> f267892i = C53482q.m167588d(null, new Function0() { // from class: rz2.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C66903q.m209742t();
        }
    }, 1, null);

    /* renamed from: j */
    @NotNull
    public static final AbstractC53500u1<InterfaceC74584p> f267893j = C53482q.m167588d(null, new Function0() { // from class: rz2.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C66903q.m209746x();
        }
    }, 1, null);

    /* renamed from: k */
    @NotNull
    public static final AbstractC53500u1<C43325c> f267894k = C53482q.m167588d(null, new Function0() { // from class: rz2.h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C66903q.m209740r();
        }
    }, 1, null);

    /* renamed from: l */
    @NotNull
    public static final AbstractC53500u1<InterfaceC72636a0> f267895l = C53482q.m167588d(null, new Function0() { // from class: rz2.i
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C66903q.m209703B();
        }
    }, 1, null);

    /* renamed from: m */
    @NotNull
    public static final AbstractC53500u1<InterfaceC72640c0> f267896m = C53482q.m167588d(null, new Function0() { // from class: rz2.j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C66903q.m209702A();
        }
    }, 1, null);

    /* renamed from: n */
    @NotNull
    public static final AbstractC53500u1<Boolean> f267897n = C53482q.m167588d(null, new Function0() { // from class: rz2.k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C66903q.m209747y());
        }
    }, 1, null);

    /* renamed from: o */
    @NotNull
    public static final AbstractC53500u1<Boolean> f267898o = C53482q.m167588d(null, new Function0() { // from class: rz2.l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C66903q.m209748z());
        }
    }, 1, null);

    /* renamed from: A */
    public static final InterfaceC72640c0 m209702A() {
        throw new IllegalStateException("no Performance trackable provided");
    }

    /* renamed from: B */
    public static final InterfaceC72636a0 m209703B() {
        throw new IllegalStateException("no Performance tracker provided");
    }

    /* renamed from: C */
    public static final InterfaceC84421c m209704C() {
        throw new IllegalStateException("no signal provider available");
    }

    /* renamed from: D */
    public static final InterfaceC74589u m209705D() {
        throw new IllegalStateException("no telemetry provider available");
    }

    /* renamed from: E */
    public static final InterfaceC74591w m209706E() {
        throw new IllegalStateException("no tracking provider available");
    }

    /* renamed from: F */
    public static final void m209707F(@NotNull final InterfaceC74591w trackingProvider, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1690589021);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(trackingProvider) : interfaceC3048aMo12172C.mo12203Q(trackingProvider) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1690589021, i15, -1, "com.eg.shareduicore.internal.ProvideTracking (CompositionLocals.kt:78)");
            }
            C53482q.m167585a(f267888e.m167645d(trackingProvider), content, interfaceC3048aMo12172C, (i15 & 112) | C53504v1.f214261i);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rz2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66903q.m209708G(trackingProvider, content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m209708G(InterfaceC74591w interfaceC74591w, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m209707F(interfaceC74591w, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: H */
    public static final AbstractC53500u1<C43325c> m209709H() {
        return f267894k;
    }

    @NotNull
    /* renamed from: I */
    public static final AbstractC53500u1<InterfaceC74571c> m209710I() {
        return f267884a;
    }

    @NotNull
    /* renamed from: J */
    public static final AbstractC53500u1<InterfaceC59117a.a> m209711J() {
        return f267892i;
    }

    @NotNull
    /* renamed from: K */
    public static final AbstractC53500u1<InterfaceC74575g> m209712K() {
        return f267891h;
    }

    @NotNull
    /* renamed from: L */
    public static final AbstractC53500u1<InterfaceC77835d> m209713L() {
        return f267886c;
    }

    @NotNull
    /* renamed from: M */
    public static final AbstractC53500u1<AbstractC74583o> m209714M() {
        return f267887d;
    }

    @NotNull
    /* renamed from: N */
    public static final AbstractC53500u1<InterfaceC74584p> m209715N() {
        return f267893j;
    }

    @NotNull
    /* renamed from: O */
    public static final AbstractC53500u1<Boolean> m209716O() {
        return f267897n;
    }

    @NotNull
    /* renamed from: P */
    public static final AbstractC53500u1<Boolean> m209717P() {
        return f267898o;
    }

    @NotNull
    /* renamed from: Q */
    public static final AbstractC53500u1<InterfaceC72640c0> m209718Q() {
        return f267896m;
    }

    @NotNull
    /* renamed from: R */
    public static final AbstractC53500u1<InterfaceC72636a0> m209719R() {
        return f267895l;
    }

    @NotNull
    /* renamed from: S */
    public static final AbstractC53500u1<InterfaceC84421c> m209720S() {
        return f267885b;
    }

    @NotNull
    /* renamed from: T */
    public static final AbstractC53500u1<InterfaceC74589u> m209721T() {
        return f267890g;
    }

    @NotNull
    /* renamed from: U */
    public static final AbstractC53500u1<InterfaceC74591w> m209722U() {
        return f267888e;
    }

    /* renamed from: k */
    public static /* synthetic */ InterfaceC74569a m209733k() {
        m209739q();
        return null;
    }

    /* renamed from: q */
    public static final InterfaceC74569a m209739q() {
        throw new IllegalStateException("No AnalyticsProvider found. Please wrap your parent/current composable with AnalyticsInstanceProvider.");
    }

    /* renamed from: r */
    public static final C43325c m209740r() {
        throw new IllegalStateException("no ApolloClient provided");
    }

    /* renamed from: s */
    public static final InterfaceC74571c m209741s() {
        throw new IllegalStateException("no client info provider available");
    }

    /* renamed from: t */
    public static final InterfaceC59117a.a m209742t() {
        throw new IllegalStateException("no Common VM component provided");
    }

    /* renamed from: u */
    public static final InterfaceC74575g m209743u() {
        throw new IllegalStateException("no context input provider available");
    }

    /* renamed from: v */
    public static final InterfaceC77835d m209744v() {
        throw new IllegalStateException("no signal provider available");
    }

    /* renamed from: w */
    public static final AbstractC74583o m209745w() {
        throw new IllegalStateException("no experiment provider available");
    }

    /* renamed from: x */
    public static final InterfaceC74584p m209746x() {
        throw new IllegalStateException("no HttpClient provided");
    }

    /* renamed from: y */
    public static final boolean m209747y() {
        return false;
    }

    /* renamed from: z */
    public static final boolean m209748z() {
        return false;
    }
}
