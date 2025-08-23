package fy2;

import android.app.Activity;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.launch.models.TravelChatIntentData;
import gz2.C31121c;
import java.util.List;
import java.util.UUID;
import jx2.C38415c;
import jx2.C38417e;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ChatbotIntentValueInput;
import md0.ConversationContextInput;
import md0.VirtualAgentControlAttributeInput;
import md0.d50;
import md0.g50;
import mx2.C53336e;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import px2.C61539b;
import px2.InterfaceC61538a;
import rz2.C66903q;
import tz2.InterfaceC74589u;
import vx2.AbstractC78518i0;
import vx2.ChatOptions;
import wx2.C81041b;

/* compiled from: SharedUIVacContainer.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "token", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/launch/models/TravelChatIntentData;", "travelChatIntentData", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lcom/eg/shareduicomponents/virtualAgent/chatbot/launch/models/TravelChatIntentData;Landroidx/compose/runtime/a;I)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fy2.f */
/* loaded from: classes2.dex */
public final class C28538f {
    /* renamed from: c */
    public static final void m84981c(String str, final TravelChatIntentData travelChatIntentData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<ChatbotIntentValueInput> listM123527n;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(178080020);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(travelChatIntentData) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(178080020, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.launch.views.sharedui.SharedUIVacContainer (SharedUIVacContainer.kt:31)");
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
            String string = uuidRandomUUID.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C81041b.f334779a.m256329c(string, (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T()));
            C38417e.m114918b(C38417e.f148333a, C38415c.f.f148329c, true, null, 4, null);
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Intrinsics.m123813h(objMo12231e, "null cannot be cast to non-null type android.app.Activity");
            final Activity activity = (Activity) objMo12231e;
            ConversationContextInput conversationContextInput = new ConversationContextInput(null, null, null, AbstractC46506w0.INSTANCE.m146518b(g50.f191498j), null, null, null, 119, null);
            d50 d50Var = d50.f189635g;
            List listM123518e = C41062e.m123518e(new VirtualAgentControlAttributeInput("forceNewConversation", "false"));
            String pageName = travelChatIntentData != null ? travelChatIntentData.getPageName() : null;
            if (travelChatIntentData == null || (listM123527n = travelChatIntentData.m37113a()) == null) {
                listM123527n = C41063f.m123527n();
            }
            ChatOptions chatOptions = new ChatOptions(conversationContextInput, d50Var, true, listM123518e, str, pageName, listM123527n);
            str2 = str;
            C61539b c61539b = new C61539b(C31121c.m92800a(interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            Object objM258242e = C81552c.m258242e(Reflection.m123839c(Object.class), interfaceC4101i1M258235a, null, c61539b, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12221Z();
            InterfaceC61538a interfaceC61538a = (InterfaceC61538a) objM258242e;
            Modifier modifierM6778d = C1882e.m6778d(C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "SharedUIVacContainer"), C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(-1472118689);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(activity);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fy2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28538f.m84982d(activity, (AbstractC78518i0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C53336e.m167163e(chatOptions, interfaceC61538a, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fy2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28538f.m84983e(str2, travelChatIntentData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m84982d(Activity activity, AbstractC78518i0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m123810e(it, AbstractC78518i0.c.f321666a)) {
            activity.finish();
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m84983e(String str, TravelChatIntentData travelChatIntentData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m84981c(str, travelChatIntentData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
