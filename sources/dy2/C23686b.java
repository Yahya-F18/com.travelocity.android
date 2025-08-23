package dy2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.launch.models.TravelChatIntentData;
import ey2.C26115h;
import fy2.C28538f;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tz2.AbstractC74583o;
import w12.EnumC78671a;

/* compiled from: TravelChatContainer.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aF\u0010\n\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"", "token", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/launch/models/TravelChatIntentData;", "travelChatData", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "url", "", "openLegacyVac", "b", "(Ljava/lang/String;Lcom/eg/shareduicomponents/virtualAgent/chatbot/launch/models/TravelChatIntentData;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dy2.b */
/* loaded from: classes2.dex */
public final class C23686b {
    /* renamed from: b */
    public static final void m69634b(final String str, TravelChatIntentData travelChatIntentData, @NotNull Function1<? super String, Unit> openLegacyVac, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final TravelChatIntentData travelChatIntentData2;
        final Function1<? super String, Unit> function1;
        Intrinsics.checkNotNullParameter(openLegacyVac, "openLegacyVac");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-632130508);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(travelChatIntentData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(openLegacyVac) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            travelChatIntentData2 = travelChatIntentData;
            function1 = openLegacyVac;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-632130508, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.launch.views.TravelChatContainer (TravelChatContainer.kt:15)");
            }
            AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            if (abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322491a1.getId()).isVariant1() || abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322495b1.getId()).isVariant1()) {
                travelChatIntentData2 = travelChatIntentData;
                function1 = openLegacyVac;
                interfaceC3048aMo12172C.mo12271u(-360121920);
                C28538f.m84981c(str, travelChatIntentData2, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-360057254);
                travelChatIntentData2 = travelChatIntentData;
                function1 = openLegacyVac;
                C26115h.m77422f(travelChatIntentData2, function1, null, interfaceC3048aMo12172C, (i15 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 4);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dy2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23686b.m69635c(str, travelChatIntentData2, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m69635c(String str, TravelChatIntentData travelChatIntentData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69634b(str, travelChatIntentData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
