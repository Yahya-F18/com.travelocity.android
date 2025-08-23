package zg2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import ni2.C55186f;
import ni2.C55191h0;
import ni2.C55212s;
import ni2.LodgingEnrichedMessageData;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingEnrichedMessage;
import p497oy.LodgingPlainMessage;
import p655uw.OneKeyBurnSwitch;
import p685vy.PropertyPriceSummaryQuery;
import rz2.C66903q;
import sb3.AbstractC68185j;
import sy.FreeCancellation;
import sy.PropertyPrice;
import sy.RatePlan;
import tz2.AbstractC74583o;
import x12.C81455a;

/* compiled from: RedesignPriceSummaryComponents.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0002\u001a-\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"", "j", "(Landroidx/compose/runtime/a;I)Z", "k", "Landroidx/compose/ui/Modifier;", "modifier", "Lsy/nm;", "pricePerNightData", "Lsy/qt$s;", "discountBadgeData", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lsy/nm;Lsy/qt$s;Landroidx/compose/runtime/a;II)V", "Lvy/b$o;", "ratePlanFragments", "d", "(Lvy/b$o;Landroidx/compose/runtime/a;I)V", "h", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lvy/b$h;", "Luw/k;", "l", "(Lvy/b$h;)Luw/k;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zg2.s2 */
/* loaded from: classes19.dex */
public final class C87310s2 {
    /* renamed from: d */
    public static final void m274280d(final PropertyPriceSummaryQuery.RatePlan ratePlan, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Iterator it;
        int i16;
        RatePlan ratePlan2;
        FreeCancellation freeCancellation;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1020735176);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(ratePlan) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1020735176, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.RedesignHighlightedMessages (RedesignPriceSummaryComponents.kt:63)");
            }
            Object obj = null;
            List<FreeCancellation.HighlightedMessage> listM219780a = (ratePlan == null || (ratePlan2 = ratePlan.getRatePlan()) == null || (freeCancellation = ratePlan2.getFreeCancellation()) == null) ? null : freeCancellation.m219780a();
            if (listM219780a != null) {
                Iterator it4 = listM219780a.iterator();
                while (it4.hasNext()) {
                    FreeCancellation.HighlightedMessage highlightedMessage = (FreeCancellation.HighlightedMessage) it4.next();
                    LodgingEnrichedMessage lodgingEnrichedMessage = highlightedMessage.getRatePlanMessages().getLodgingEnrichedMessage();
                    interfaceC3048aMo12172C.mo12271u(1067264409);
                    if (lodgingEnrichedMessage == null) {
                        it = it4;
                        i16 = 0;
                    } else {
                        Modifier.Companion companion = Modifier.INSTANCE;
                        C18518c c18518c = C18518c.f60317a;
                        int i17 = C18518c.f60318b;
                        C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
                        it = it4;
                        i16 = 0;
                        C55212s.m171806o(C55186f.m171760d(lodgingEnrichedMessage, null, "300", 0, null, 13, null), C2043r1.m7573h(companion, 0.0f, 1, obj), null, 0.0f, null, false, interfaceC3048aMo12172C, LodgingEnrichedMessageData.f218456h | 48, 60);
                        C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    LodgingPlainMessage lodgingPlainMessage = highlightedMessage.getRatePlanMessages().getLodgingPlainMessage();
                    interfaceC3048aMo12172C.mo12271u(1067277784);
                    if (lodgingPlainMessage != null) {
                        C55191h0.m171767b(lodgingPlainMessage, interfaceC3048aMo12172C, i16);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    it4 = it;
                    obj = null;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.p2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C87310s2.m274281e(ratePlan, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m274281e(PropertyPriceSummaryQuery.RatePlan ratePlan, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274280d(ratePlan, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m274282f(Modifier modifier, final PropertyPrice propertyPrice, final RatePlan.StandardBadge standardBadge, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-196960917);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(propertyPrice) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(standardBadge) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-196960917, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.RedesignPriceBlock (RedesignPriceSummaryComponents.kt:46)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "redesign_price_block");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C87297p1.m274195K(propertyPrice, standardBadge, interfaceC3048aMo12172C, (i16 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.q2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87310s2.m274283g(modifier2, propertyPrice, standardBadge, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m274283g(Modifier modifier, PropertyPrice propertyPrice, RatePlan.StandardBadge standardBadge, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m274282f(modifier, propertyPrice, standardBadge, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m274284h(@NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-570941405);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-570941405, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.RedesignPriceBlockLoading (RedesignPriceSummaryComponents.kt:90)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(modifier, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            C18422e0.m45866b(AbstractC68185j.c.f272777i, C3519q2.m15206a(companion2, "Property price summary loading spinner"), null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j | 48, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.r2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87310s2.m274285i(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m274285i(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274284h(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final boolean m274286j(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1957277777);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1957277777, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.isRedesignPriceBlockEnabled (RedesignPriceSummaryComponents.kt:29)");
        }
        boolean zM257919b = C81455a.m257919b((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zM257919b;
    }

    /* renamed from: k */
    public static final boolean m274287k(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1978055072);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1978055072, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.isUSFTCAdoptTheSRPPriceSummaryComponentOnPDPForVrboBrand (RedesignPriceSummaryComponents.kt:35)");
        }
        boolean zM257922e = C81455a.m257922e((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zM257922e;
    }

    @NotNull
    /* renamed from: l */
    public static final OneKeyBurnSwitch m274288l(@NotNull PropertyPriceSummaryQuery.LodgingOneKeyBurnSwitch lodgingOneKeyBurnSwitch) {
        ClientSideAnalytics clientSideAnalytics;
        ClientSideAnalytics clientSideAnalytics2;
        ClientSideAnalytics clientSideAnalytics3;
        PropertyPriceSummaryQuery.OnMark onMark;
        PropertyPriceSummaryQuery.OnIcon onIcon;
        Intrinsics.checkNotNullParameter(lodgingOneKeyBurnSwitch, "<this>");
        PropertyPriceSummaryQuery.SwitchGraphic switchGraphic = lodgingOneKeyBurnSwitch.getSwitchGraphic();
        vr0 eventType = null;
        String str = switchGraphic != null ? switchGraphic.get__typename() : null;
        if (str == null) {
            str = "";
        }
        PropertyPriceSummaryQuery.SwitchGraphic switchGraphic2 = lodgingOneKeyBurnSwitch.getSwitchGraphic();
        OneKeyBurnSwitch.OnIcon onIcon2 = (switchGraphic2 == null || (onIcon = switchGraphic2.getOnIcon()) == null) ? null : new OneKeyBurnSwitch.OnIcon(onIcon.get__typename(), onIcon.getIcon());
        PropertyPriceSummaryQuery.SwitchGraphic switchGraphic3 = lodgingOneKeyBurnSwitch.getSwitchGraphic();
        OneKeyBurnSwitch.SwitchGraphic switchGraphic4 = new OneKeyBurnSwitch.SwitchGraphic(str, onIcon2, (switchGraphic3 == null || (onMark = switchGraphic3.getOnMark()) == null) ? null : new OneKeyBurnSwitch.OnMark(onMark.getDescription(), onMark.getToken()));
        OneKeyBurnSwitch.Switch r04 = new OneKeyBurnSwitch.Switch(lodgingOneKeyBurnSwitch.getSwitch().get__typename(), lodgingOneKeyBurnSwitch.getSwitch().getEgdsStandardSwitch());
        PropertyPriceSummaryQuery.ImpressionTracking impressionTracking = lodgingOneKeyBurnSwitch.getImpressionTracking();
        String str2 = impressionTracking != null ? impressionTracking.get__typename() : null;
        if (str2 == null) {
            str2 = "";
        }
        PropertyPriceSummaryQuery.ImpressionTracking impressionTracking2 = lodgingOneKeyBurnSwitch.getImpressionTracking();
        String linkName = (impressionTracking2 == null || (clientSideAnalytics3 = impressionTracking2.getClientSideAnalytics()) == null) ? null : clientSideAnalytics3.getLinkName();
        if (linkName == null) {
            linkName = "";
        }
        PropertyPriceSummaryQuery.ImpressionTracking impressionTracking3 = lodgingOneKeyBurnSwitch.getImpressionTracking();
        String referrerId = (impressionTracking3 == null || (clientSideAnalytics2 = impressionTracking3.getClientSideAnalytics()) == null) ? null : clientSideAnalytics2.getReferrerId();
        String str3 = referrerId != null ? referrerId : "";
        PropertyPriceSummaryQuery.ImpressionTracking impressionTracking4 = lodgingOneKeyBurnSwitch.getImpressionTracking();
        if (impressionTracking4 != null && (clientSideAnalytics = impressionTracking4.getClientSideAnalytics()) != null) {
            eventType = clientSideAnalytics.getEventType();
        }
        return new OneKeyBurnSwitch(switchGraphic4, r04, new OneKeyBurnSwitch.ImpressionTracking(str2, new ClientSideAnalytics(linkName, str3, eventType)));
    }
}
