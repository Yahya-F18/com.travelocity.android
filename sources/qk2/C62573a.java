package qk2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import pq1.C60875j;

/* compiled from: GTMessagingCard.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qk2.a */
/* loaded from: classes2.dex */
public final class C62573a {

    /* renamed from: a */
    @NotNull
    public static final C62573a f249186a = new C62573a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f249187b = C76975c.m241306c(-455538540, false, a.f249188d);

    /* compiled from: GTMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qk2.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f249188d = new a();

        /* renamed from: a */
        public final void m194800a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-455538540, i14, -1, "com.eg.shareduicomponents.packages.udp.gt.ComposableSingletons$GTMessagingCardKt.lambda-1.<anonymous> (GTMessagingCard.kt:200)");
            }
            C60875j.m190242r(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48163H0(interfaceC3048a, C18518c.f60318b)), null, null, null, null, 0.0f, null, interfaceC3048a, 0, WebSocketProtocol.PAYLOAD_SHORT);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m194800a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m194799a() {
        return f249187b;
    }
}
