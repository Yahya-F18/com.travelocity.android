package ky2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p618te.VirtualAgentControlActionableFragment;
import p699wb.CreateConversationMutation;

/* compiled from: AiAgentMarker.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a:\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lwb/n$a;", "aiAgentMarker", "Lkotlin/Function1;", "Lte/e5;", "Lkotlin/ParameterName;", "name", "actionFrag", "", "actionClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwb/n$a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ky2.c */
/* loaded from: classes2.dex */
public final class C42391c {
    /* renamed from: c */
    public static final void m133534c(@NotNull final CreateConversationMutation.AiAgentMarker aiAgentMarker, @NotNull final Function1<? super VirtualAgentControlActionableFragment, Unit> actionClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(aiAgentMarker, "aiAgentMarker");
        Intrinsics.checkNotNullParameter(actionClick, "actionClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2040637663);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(aiAgentMarker) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actionClick) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2040637663, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.AiAgentMarker (AiAgentMarker.kt:21)");
            }
            String text = aiAgentMarker.getOnAiAgentDisclaimerMarker().getMarkerLabel().getText();
            CreateConversationMutation.MarkerActionElement markerActionElement = aiAgentMarker.getOnAiAgentDisclaimerMarker().getMarkerActionElement();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "aiAgentMarker");
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7351n(modifierM15206a, c18518c.m48128C5(interfaceC3048aMo12172C, i17), c18518c.m48152F5(interfaceC3048aMo12172C, i17), c18518c.m48128C5(interfaceC3048aMo12172C, i17), c18518c.m48128C5(interfaceC3048aMo12172C, i17)), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i17)), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18465v0.m46468a(text, new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.b.f208126f << 3, 60);
            interfaceC3048a2.mo12271u(-797769691);
            if (markerActionElement != null) {
                final VirtualAgentControlActionableFragment virtualAgentControlActionableFragment = markerActionElement.getOnVirtualAgentControlActionable().getVirtualAgentControlActionableFragment();
                interfaceC3048a2.mo12271u(2083103949);
                boolean zMo12268t = ((i16 & 112) == 32) | interfaceC3048a2.mo12268t(virtualAgentControlActionableFragment);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ky2.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C42391c.m133535d(actionClick, virtualAgentControlActionableFragment);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(-797760525);
                C42456m4.m133676k(virtualAgentControlActionableFragment.getElement().getVirtualAgentControlActionableElementFragment(), null, (Function0) objMo12199O, interfaceC3048a2, 0, 2);
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42391c.m133536e(aiAgentMarker, actionClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m133535d(Function1 function1, VirtualAgentControlActionableFragment virtualAgentControlActionableFragment) {
        function1.invoke(virtualAgentControlActionableFragment);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m133536e(CreateConversationMutation.AiAgentMarker aiAgentMarker, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m133534c(aiAgentMarker, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
