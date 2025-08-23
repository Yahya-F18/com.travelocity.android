package kotlin;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.grid.InterfaceC2119o;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import dd3.AbstractC21638a;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;

/* compiled from: AffiliatesTravelerShopLoadingView.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj1.e8 */
/* loaded from: classes18.dex */
public final class C36763e8 {

    /* renamed from: a */
    @NotNull
    public static final C36763e8 f141280a = new C36763e8();

    /* renamed from: b */
    @NotNull
    public static Function4<InterfaceC2119o, Integer, InterfaceC3048a, Integer, Unit> f141281b = C76975c.m241306c(1579131664, false, a.f141283d);

    /* renamed from: c */
    @NotNull
    public static Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> f141282c = C76975c.m241306c(1264257269, false, b.f141284d);

    /* compiled from: AffiliatesTravelerShopLoadingView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jj1.e8$a */
    public static final class a implements Function4<InterfaceC2119o, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f141283d = new a();

        /* renamed from: a */
        public final void m110164a(InterfaceC2119o items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1579131664, i15, -1, "com.eg.shareduicomponents.affiliate.ComposableSingletons$AffiliatesTravelerShopLoadingViewKt.lambda-1.<anonymous> (AffiliatesTravelerShopLoadingView.kt:247)");
            }
            C36889p7.m110364u(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m110164a(interfaceC2119o, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesTravelerShopLoadingView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.e8$b */
    public static final class b implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f141284d = new b();

        /* renamed from: a */
        public final void m110165a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1264257269, i15, -1, "com.eg.shareduicomponents.affiliate.ComposableSingletons$AffiliatesTravelerShopLoadingViewKt.lambda-2.<anonymous> (AffiliatesTravelerShopLoadingView.kt:291)");
            }
            C18449p0.m46231a(EnumC21643f.f74848f, EnumC21639b.f74831e, new AbstractC21638a.SizeValue(C42759h.m134762p(254), C42759h.m134762p(280), null), interfaceC3048a, (AbstractC21638a.SizeValue.f74827c << 6) | 54, 0);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m110165a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function4<InterfaceC2119o, Integer, InterfaceC3048a, Integer, Unit> m110162a() {
        return f141281b;
    }

    @NotNull
    /* renamed from: b */
    public final Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> m110163b() {
        return f141282c;
    }
}
