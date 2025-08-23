package kw2;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: TripsDateSelectorAlertContent.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kw2.a */
/* loaded from: classes2.dex */
public final class C42319a {

    /* renamed from: a */
    @NotNull
    public static final C42319a f167876a = new C42319a();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> f167877b = C76975c.m241306c(324325038, false, a.f167879d);

    /* renamed from: c */
    @NotNull
    public static Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> f167878c = C76975c.m241306c(1693707173, false, b.f167880d);

    /* compiled from: TripsDateSelectorAlertContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw2.a$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f167879d = new a();

        /* renamed from: a */
        public final void m133308a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(324325038, i14, -1, "com.eg.shareduicomponents.trips.tripItems.menu.menuItems.changeDates.ComposableSingletons$TripsDateSelectorAlertContentKt.lambda-1.<anonymous> (TripsDateSelectorAlertContent.kt:89)");
            }
            C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m133308a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsDateSelectorAlertContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw2.a$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f167880d = new b();

        /* renamed from: a */
        public final void m133309a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1693707173, i14, -1, "com.eg.shareduicomponents.trips.tripItems.menu.menuItems.changeDates.ComposableSingletons$TripsDateSelectorAlertContentKt.lambda-2.<anonymous> (TripsDateSelectorAlertContent.kt:109)");
            }
            C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m133309a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> m133306a() {
        return f167877b;
    }

    @NotNull
    /* renamed from: b */
    public final Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> m133307b() {
        return f167878c;
    }
}
