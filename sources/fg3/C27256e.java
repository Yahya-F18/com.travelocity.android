package fg3;

import android.annotation.SuppressLint;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DiscoverTabFragment.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/layout/f1;", "d", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "discover_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fg3.e */
/* loaded from: classes6.dex */
public final class C27256e {

    /* compiled from: DiscoverTabFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fg3.e$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public static final a f99769d = new a();

        /* renamed from: a */
        public final Modifier m80793a(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-384570083);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-384570083, i14, -1, "com.experiences.discover.fragment.componentPadding.<anonymous> (DiscoverTabFragment.kt:157)");
            }
            Modifier modifierThen = composed.then(C1998d1.m7347j(composed, C27256e.m80792d(interfaceC3048a, 0)));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierThen;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m80793a(modifier, interfaceC3048a, num.intValue());
        }
    }

    @SuppressLint({"SuspiciousModifierThen"})
    /* renamed from: c */
    public static final Modifier m80791c(Modifier modifier) {
        return C3093f.m12880c(modifier, null, a.f99769d, 1, null);
    }

    /* renamed from: d */
    public static final InterfaceC2006f1 m80792d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-963686594);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-963686594, i14, -1, "com.experiences.discover.fragment.componentPaddingValues (DiscoverTabFragment.kt:161)");
        }
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        InterfaceC2006f1 interfaceC2006f1M7342e = C1998d1.m7342e(c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48256S5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 8, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7342e;
    }
}
