package rz2;

import a03.C0074a;
import a03.C0083j;
import a03.InterfaceC0078e;
import a03.InterfaceC0087n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import hz2.C33416e;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46494q0;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import tz2.InterfaceC74575g;
import vz2.AbstractC78634e;

/* compiled from: SharedUIUtils.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001aK\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0004*\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a=\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0004*\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aG\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0004*\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016\"\b\b\u0000\u0010\u0004*\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u000f\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\r\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001d\u001a;\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0004*\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u001f\u001aA\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010%\"\u0004\b\u0000\u0010 \"\u0004\b\u0001\u0010!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b&\u0010'\u001a\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Lmd0/u40;", "E", "(Landroidx/compose/runtime/a;I)Lmd0/u40;", "Lma/y0$a;", "D", "Lma/y0;", "query", "Lvz2/e;", "batching", "", "allowPartialSuccess", "enableAutoPersistedQueries", "La03/n;", "x", "(Lma/y0;Lvz2/e;ZZLandroidx/compose/runtime/a;II)La03/n;", "y", "(Lvz2/e;ZZLandroidx/compose/runtime/a;II)La03/n;", "", Element.JSON_PROPERTY_KEY, "z", "(Lvz2/e;ZZLjava/lang/String;Landroidx/compose/runtime/a;II)La03/n;", "Lma/q0$a;", "La03/e;", "r", "(Landroidx/compose/runtime/a;I)La03/e;", "La03/j;", "u", "(Landroidx/compose/runtime/a;I)La03/j;", "k", "()La03/j;", "l", "(Lvz2/e;ZZ)La03/n;", "T", "S", "Ljava/lang/Class;", "modelClass", "sharedKey", "La03/a;", "o", "(Ljava/lang/Class;Ljava/lang/String;Landroidx/compose/runtime/a;II)La03/a;", "Ltz2/g;", "n", "()Ltz2/g;", "shared-ui-core_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rz2.f0 */
/* loaded from: classes2.dex */
public final class C66892f0 {
    /* renamed from: A */
    public static final String m209671A() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: B */
    public static final String m209672B() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: C */
    public static final String m209673C() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: D */
    public static final InterfaceC0087n m209674D(InterfaceC59117a interfaceC59117a, AbstractC78634e abstractC78634e, boolean z14, boolean z15) {
        return interfaceC59117a.viewModelFactory().mo245a(abstractC78634e, z14, z15);
    }

    @NotNull
    /* renamed from: E */
    public static final ContextInput m209675E(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-823721901);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-823721901, i14, -1, "com.eg.shareduicore.internal.useContext (SharedUIUtils.kt:60)");
        }
        ContextInput u40VarContextInput = ((InterfaceC74575g) interfaceC3048a.mo12231e(C66903q.m209712K())).contextInput();
        if (u40VarContextInput == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return u40VarContextInput;
    }

    @NotNull
    /* renamed from: k */
    public static final C0083j m209686k() {
        return C33416e.f126056a.m99022e().create().mo184980a().create();
    }

    @NotNull
    /* renamed from: l */
    public static final <D extends InterfaceC46510y0.a> InterfaceC0087n<D> m209687l(@NotNull AbstractC78634e batching, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(batching, "batching");
        return C33416e.f126056a.m99022e().create().viewModelFactory().mo245a(batching, z14, z15);
    }

    /* renamed from: m */
    public static /* synthetic */ InterfaceC0087n m209688m(AbstractC78634e abstractC78634e, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            z15 = true;
        }
        return m209687l(abstractC78634e, z14, z15);
    }

    @NotNull
    /* renamed from: n */
    public static final InterfaceC74575g m209689n() {
        return C33416e.f126056a.m99022e().create().contextInputProvider();
    }

    @NotNull
    /* renamed from: o */
    public static final <T, S> C0074a<T, S> m209690o(@NotNull Class<T> modelClass, final String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        interfaceC3048a.mo12271u(-1860752269);
        if ((i15 & 2) != 0) {
            str = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1860752269, i14, -1, "com.eg.shareduicore.internal.sharedUIInternalViewModel (SharedUIUtils.kt:243)");
        }
        final String canonicalName = modelClass.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(742841961);
        boolean zMo12268t = interfaceC3048a.mo12268t(canonicalName) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(str)) || (i14 & 48) == 32);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: rz2.a0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C66892f0.m209691p(str, canonicalName);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        String str2 = (String) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 0, 6);
        final InterfaceC59117a interfaceC59117aCreate = ((InterfaceC59117a.a) interfaceC3048a.mo12231e(C66903q.m209711J())).create();
        interfaceC3048a.mo12271u(742850981);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC59117aCreate);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: rz2.b0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C66892f0.m209692q(interfaceC59117aCreate);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C66907u c66907u = new C66907u((Function0) objMo12199O2);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C0074a.class), interfaceC4101i1M258235a, str2, c66907u, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        C0074a<T, S> c0074a = (C0074a) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c0074a;
    }

    /* renamed from: p */
    public static final String m209691p(String str, String str2) {
        if (str != null) {
            String str3 = str2 + str;
            if (str3 != null) {
                return str3;
            }
        }
        return str2 + UUID.randomUUID();
    }

    /* renamed from: q */
    public static final C0074a m209692q(InterfaceC59117a interfaceC59117a) {
        return interfaceC59117a.mo184981b().create();
    }

    @NotNull
    /* renamed from: r */
    public static final <D extends InterfaceC46494q0.a> InterfaceC0078e<D> m209693r(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(515266904);
        if (C3049b.m12463J()) {
            C3049b.m12472S(515266904, i14, -1, "com.eg.shareduicore.internal.sharedUIMutationViewModel (SharedUIUtils.kt:186)");
        }
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(-1584085368);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion aVar = InterfaceC3048a.INSTANCE;
        if (objMo12199O == aVar.m12453a()) {
            objMo12199O = new Function0() { // from class: rz2.d0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C66892f0.m209694s();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Object objM256795d = C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 3072, 6);
        Intrinsics.checkNotNullExpressionValue(objM256795d, "rememberSaveable(...)");
        String str = (String) objM256795d;
        final InterfaceC59117a interfaceC59117aCreate = ((InterfaceC59117a.a) interfaceC3048a.mo12231e(C66903q.m209711J())).create();
        interfaceC3048a.mo12271u(-1584078027);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC59117aCreate);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == aVar.m12453a()) {
            objMo12199O2 = new Function0() { // from class: rz2.e0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C66892f0.m209695t(interfaceC59117aCreate);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C66905s c66905s = new C66905s((Function0) objMo12199O2);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        Object objM258242e = C81552c.m258242e(Reflection.m123839c(Object.class), interfaceC4101i1M258235a, str, c66905s, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        InterfaceC0078e<D> interfaceC0078e = (InterfaceC0078e) objM258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0078e;
    }

    /* renamed from: s */
    public static final String m209694s() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: t */
    public static final InterfaceC0078e m209695t(InterfaceC59117a interfaceC59117a) {
        return interfaceC59117a.mo184983d().create();
    }

    @NotNull
    /* renamed from: u */
    public static final C0083j m209696u(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1412242064);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1412242064, i14, -1, "com.eg.shareduicore.internal.sharedUIMutationsViewModel (SharedUIUtils.kt:202)");
        }
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(-566430611);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion aVar = InterfaceC3048a.INSTANCE;
        if (objMo12199O == aVar.m12453a()) {
            objMo12199O = new Function0() { // from class: rz2.v
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C66892f0.m209697v();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Object objM256795d = C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 3072, 6);
        Intrinsics.checkNotNullExpressionValue(objM256795d, "rememberSaveable(...)");
        String str = (String) objM256795d;
        final InterfaceC59117a interfaceC59117aCreate = ((InterfaceC59117a.a) interfaceC3048a.mo12231e(C66903q.m209711J())).create();
        interfaceC3048a.mo12271u(-566423301);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC59117aCreate);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == aVar.m12453a()) {
            objMo12199O2 = new Function0() { // from class: rz2.w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C66892f0.m209698w(interfaceC59117aCreate);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C66906t c66906t = new C66906t((Function0) objMo12199O2);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C0083j.class), interfaceC4101i1M258235a, str, c66906t, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        C0083j c0083j = (C0083j) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c0083j;
    }

    /* renamed from: v */
    public static final String m209697v() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: w */
    public static final C0083j m209698w(InterfaceC59117a interfaceC59117a) {
        return interfaceC59117a.mo184980a().create();
    }

    @Deprecated
    @NotNull
    /* renamed from: x */
    public static final <D extends InterfaceC46510y0.a> InterfaceC0087n<D> m209699x(@NotNull InterfaceC46510y0<D> query, AbstractC78634e abstractC78634e, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(query, "query");
        interfaceC3048a.mo12271u(-194241292);
        if ((i15 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        if ((i15 & 4) != 0) {
            z14 = false;
        }
        boolean z16 = z14;
        if ((i15 & 8) != 0) {
            z15 = true;
        }
        boolean z17 = z15;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-194241292, i14, -1, "com.eg.shareduicore.internal.sharedUIViewModel (SharedUIUtils.kt:124)");
        }
        InterfaceC0087n<D> interfaceC0087nM209700y = m209700y(abstractC78634e2, z16, z17, interfaceC3048a, (i14 >> 3) & 1022, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209700y;
    }

    @Deprecated
    @NotNull
    /* renamed from: y */
    public static final <D extends InterfaceC46510y0.a> InterfaceC0087n<D> m209700y(AbstractC78634e abstractC78634e, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1441772360);
        AbstractC78634e abstractC78634e2 = (i15 & 1) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e;
        boolean z16 = (i15 & 2) != 0 ? false : z14;
        boolean z17 = (i15 & 4) != 0 ? true : z15;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1441772360, i14, -1, "com.eg.shareduicore.internal.sharedUIViewModel (SharedUIUtils.kt:145)");
        }
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(-310204975);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: rz2.c0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C66892f0.m209671A();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Object objM256795d = C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 3072, 6);
        Intrinsics.checkNotNullExpressionValue(objM256795d, "rememberSaveable(...)");
        InterfaceC0087n<D> interfaceC0087nM209701z = m209701z(abstractC78634e2, z16, z17, (String) objM256795d, interfaceC3048a, i14 & 1022, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }

    @NotNull
    /* renamed from: z */
    public static final <D extends InterfaceC46510y0.a> InterfaceC0087n<D> m209701z(final AbstractC78634e abstractC78634e, boolean z14, boolean z15, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        String str2;
        interfaceC3048a.mo12271u(29012401);
        if ((i15 & 1) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        final boolean z16 = (i15 & 2) != 0 ? false : z14;
        final boolean z17 = (i15 & 4) != 0 ? true : z15;
        if ((i15 & 8) != 0) {
            Object[] objArr = new Object[0];
            interfaceC3048a.mo12271u(-310191119);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rz2.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C66892f0.m209672B();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            str2 = (String) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 3072, 6);
        } else {
            str2 = str;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(29012401, i14, -1, "com.eg.shareduicore.internal.sharedUIViewModel (SharedUIUtils.kt:164)");
        }
        final InterfaceC59117a interfaceC59117aCreate = ((InterfaceC59117a.a) interfaceC3048a.mo12231e(C66903q.m209711J())).create();
        interfaceC3048a.mo12271u(-310183590);
        if (str2.length() == 0) {
            Object[] objArr2 = new Object[0];
            interfaceC3048a.mo12271u(307871248);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: rz2.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C66892f0.m209673C();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            str2 = (String) C81225c.m256795d(objArr2, null, null, (Function0) objMo12199O2, interfaceC3048a, 3072, 6);
        }
        String str3 = str2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-310177248);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC59117aCreate) | ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(abstractC78634e)) || (i14 & 6) == 4) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12274v(z16)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12274v(z17)) || (i14 & 384) == 256);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function0() { // from class: rz2.z
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C66892f0.m209674D(interfaceC59117aCreate, abstractC78634e, z16, z17);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        C66904r c66904r = new C66904r((Function0) objMo12199O3);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        Object objM258242e = C81552c.m258242e(Reflection.m123839c(Object.class), interfaceC4101i1M258235a, str3, c66904r, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        InterfaceC0087n<D> interfaceC0087n = (InterfaceC0087n) objM258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087n;
    }
}
