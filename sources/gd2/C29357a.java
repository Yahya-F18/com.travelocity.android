package gd2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import er2.C25553i;
import fr2.AttachMarketingCoachMarkContent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: MarketingCoachMarkOverlay.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gd2.a */
/* loaded from: classes19.dex */
public final class C29357a {

    /* renamed from: a */
    @NotNull
    public static final C29357a f109559a = new C29357a();

    /* renamed from: b */
    @NotNull
    public static Function5<Modifier, AttachMarketingCoachMarkContent, Function0<Unit>, InterfaceC3048a, Integer, Unit> f109560b = C76975c.m241306c(650796800, false, a.f109561d);

    /* compiled from: MarketingCoachMarkOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gd2.a$a */
    public static final class a implements Function5<Modifier, AttachMarketingCoachMarkContent, Function0<? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f109561d = new a();

        /* renamed from: a */
        public final void m87270a(Modifier modifier, AttachMarketingCoachMarkContent data, Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12268t(modifier) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i14 & 48) == 0) {
                i15 |= (i14 & 64) == 0 ? interfaceC3048a.mo12268t(data) : interfaceC3048a.mo12203Q(data) ? 32 : 16;
            }
            if ((i14 & 384) == 0) {
                i15 |= interfaceC3048a.mo12203Q(onDismiss) ? 256 : 128;
            }
            if ((i15 & 1171) == 1170 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(650796800, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.coachmark.ComposableSingletons$MarketingCoachMarkOverlayKt.lambda-1.<anonymous> (MarketingCoachMarkOverlay.kt:55)");
            }
            C25553i.m75814j(modifier, data, onDismiss, interfaceC3048a, (i15 & 14) | (AttachMarketingCoachMarkContent.f103356f << 3) | (i15 & 112) | (i15 & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, AttachMarketingCoachMarkContent attachMarketingCoachMarkContent, Function0<? extends Unit> function0, InterfaceC3048a interfaceC3048a, Integer num) {
            m87270a(modifier, attachMarketingCoachMarkContent, function0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function5<Modifier, AttachMarketingCoachMarkContent, Function0<Unit>, InterfaceC3048a, Integer, Unit> m87269a() {
        return f109560b;
    }
}
