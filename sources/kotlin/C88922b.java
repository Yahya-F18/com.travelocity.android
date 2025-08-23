package kotlin;

import androidx.compose.foundation.C2654u;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p607t1.C71326e;
import p658v0.C76975c;
import pc3.EnumC59867a;

/* compiled from: WishlistDestinationToolbar.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zy1.b */
/* loaded from: classes18.dex */
public final class C88922b {

    /* renamed from: a */
    @NotNull
    public static final C88922b f367717a = new C88922b();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f367718b = C76975c.m241306c(1197443579, false, a.f367719d);

    /* compiled from: WishlistDestinationToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zy1.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f367719d = new a();

        /* renamed from: a */
        public final void m279422a(InterfaceC3048a interfaceC3048a, int i14) {
            long jM47571g;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1197443579, i14, -1, "com.eg.shareduicomponents.destination.toolbar.ComposableSingletons$WishlistDestinationToolbarKt.lambda-1.<anonymous> (WishlistDestinationToolbar.kt:44)");
            }
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__chevron_left, interfaceC3048a, 0);
            EnumC59867a enumC59867a = EnumC59867a.f237979j;
            if (C2654u.m10476a(interfaceC3048a, 0)) {
                interfaceC3048a.mo12271u(-1188387795);
                jM47571g = C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b);
            } else {
                interfaceC3048a.mo12271u(-1188386869);
                jM47571g = C18516a.f60310a.m47571g(interfaceC3048a, C18516a.f60311b);
            }
            interfaceC3048a.mo12262r();
            C18470y.m46502c(abstractC31158cM223049c, enumC59867a, jM47571g, null, null, interfaceC3048a, 48, 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m279422a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m279421a() {
        return f367718b;
    }
}
