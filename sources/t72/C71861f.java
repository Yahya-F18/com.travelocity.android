package t72;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import r72.C63812a;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.InterfaceC74589u;

/* compiled from: ATOSources.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"Lt72/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)Lt72/i;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t72.f */
/* loaded from: classes19.dex */
public final class C71861f {
    @NotNull
    /* renamed from: c */
    public static final C71864i m224259c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1294718537);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1294718537, i14, -1, "com.eg.shareduicomponents.identity.atos.getATOViewModel (ATOSources.kt:13)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
        String locale = C66892f0.m209675E(interfaceC3048a, 0).getLocale();
        interfaceC3048a.mo12271u(-2066618404);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C71869n.m224285a(context, C71869n.m224287c(locale), interfaceC74589u);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final C71867l c71867l = (C71867l) objMo12199O;
        interfaceC3048a.mo12262r();
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(-2066613193);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function0() { // from class: t72.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C71861f.m224260d();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        Object objM256795d = C81225c.m256795d(objArr, null, null, (Function0) objMo12199O2, interfaceC3048a, 3072, 6);
        Intrinsics.checkNotNullExpressionValue(objM256795d, "rememberSaveable(...)");
        String str = (String) objM256795d;
        interfaceC3048a.mo12271u(-2066610527);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c71867l);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new Function0() { // from class: t72.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C71861f.m224261e(c71867l);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1820531104);
        C63812a c63812a = new C63812a((Function0) objMo12199O3);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C71864i.class), interfaceC4101i1M258235a, str, c63812a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12262r();
        Intrinsics.m123813h(abstractC4086d1M258242e, "null cannot be cast to non-null type com.eg.shareduicomponents.identity.atos.ATOViewModel");
        C71864i c71864i = (C71864i) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c71864i;
    }

    /* renamed from: d */
    public static final String m224260d() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: e */
    public static final AbstractC4086d1 m224261e(C71867l c71867l) {
        return new C71864i(c71867l);
    }
}
