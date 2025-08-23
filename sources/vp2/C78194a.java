package vp2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import sp2.C69543b;

/* compiled from: SearchPlayback.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vp2.a */
/* loaded from: classes2.dex */
public final class C78194a {

    /* renamed from: a */
    @NotNull
    public static final C78194a f320269a = new C78194a();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f320270b = C76975c.m241306c(1022922414, false, a.f320271d);

    /* compiled from: SearchPlayback.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vp2.a$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f320271d = new a();

        /* renamed from: a */
        public final void m245604a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1022922414, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.playback.ComposableSingletons$SearchPlaybackKt.lambda-1.<anonymous> (SearchPlayback.kt:230)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C69543b.m217190b(C1998d1.m7349l(companion, c18518c.m48120B5(interfaceC3048a, i15), C42759h.m134762p(c18518c.m48112A5(interfaceC3048a, i15) + c18518c.m48469t5(interfaceC3048a, i15))), 2, true, interfaceC3048a, 432, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m245604a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> m245603a() {
        return f320270b;
    }
}
