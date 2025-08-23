package ig2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsStandardBadge;
import ig2.C34317i;
import iq1.C35325f;
import java.util.LinkedHashMap;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.C41405k;
import md0.vr0;
import p396l2.EnumC42771t;
import p658v0.C76975c;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import s72.C68042r;
import sy.AllOffersInclude;
import tz2.InterfaceC74590v;
import wc3.AbstractC79166b;

/* compiled from: AllOffersIncludeCard.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001ae\u0010\u0016\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u0018\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a+\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010\u001f\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lsy/a1;", "allOffersInclude", "", "propertyId", "Landroidx/compose/ui/Modifier;", "modifier", "", "h", "(Lsy/a1;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "header", "", "Lge/r7;", "badgeList", "Lsy/a1$f;", "expando", "", "isExpanded", "shouldShowExpando", "Lkotlin/Function1;", "onExpandoClick", "", "numItemsToDisplayCollapsed", "p", "(Ljava/lang/String;Ljava/util/List;Lsy/a1$f;ZZLkotlin/jvm/functions/Function1;ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "n", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", TextNodeElement.JSON_PROPERTY_TEXT, "Lwc3/b$a;", "graphicResource", "r", "(Ljava/lang/String;Lwc3/b$a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "z", "(Lsy/a1;Ljava/lang/String;)Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.i */
/* loaded from: classes19.dex */
public final class C34317i {

    /* compiled from: AllOffersIncludeCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.i$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AllOffersInclude f130450d;

        /* renamed from: e */
        public final /* synthetic */ List<EgdsStandardBadge> f130451e;

        /* renamed from: f */
        public final /* synthetic */ AllOffersInclude.OnEGDSExpandoPeek f130452f;

        /* renamed from: g */
        public final /* synthetic */ boolean f130453g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f130454h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f130455i;

        /* renamed from: j */
        public final /* synthetic */ int f130456j;

        public a(AllOffersInclude allOffersInclude, List<EgdsStandardBadge> list, AllOffersInclude.OnEGDSExpandoPeek onEGDSExpandoPeek, boolean z14, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC74590v interfaceC74590v, int i14) {
            this.f130450d = allOffersInclude;
            this.f130451e = list;
            this.f130452f = onEGDSExpandoPeek;
            this.f130453g = z14;
            this.f130454h = interfaceC53449i1;
            this.f130455i = interfaceC74590v;
            this.f130456j = i14;
        }

        /* renamed from: h */
        public static final Unit m102156h(AllOffersInclude.OnEGDSExpandoPeek onEGDSExpandoPeek, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, boolean z14) {
            AllOffersInclude.CollapseAnalytics collapseAnalytics;
            ClientSideAnalytics clientSideAnalytics;
            AllOffersInclude.ExpandAnalytics expandAnalytics;
            ClientSideAnalytics clientSideAnalytics2;
            C34317i.m102139k(interfaceC53449i1, z14);
            if (C34317i.m102138j(interfaceC53449i1)) {
                if (onEGDSExpandoPeek != null && (expandAnalytics = onEGDSExpandoPeek.getExpandAnalytics()) != null && (clientSideAnalytics2 = expandAnalytics.getClientSideAnalytics()) != null) {
                    C68042r.m213549l(interfaceC74590v, clientSideAnalytics2);
                }
            } else if (onEGDSExpandoPeek != null && (collapseAnalytics = onEGDSExpandoPeek.getCollapseAnalytics()) != null && (clientSideAnalytics = collapseAnalytics.getClientSideAnalytics()) != null) {
                C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m102157g(InterfaceC2006f1 contentPadding, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(contentPadding) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1251197291, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.AllOffersIncludeCard.<anonymous> (AllOffersIncludeCard.kt:92)");
            }
            String strValueOf = String.valueOf(this.f130450d.getHeader());
            List<EgdsStandardBadge> list = this.f130451e;
            AllOffersInclude.OnEGDSExpandoPeek onEGDSExpandoPeek = this.f130452f;
            boolean zM102138j = C34317i.m102138j(this.f130454h);
            boolean z14 = this.f130453g;
            interfaceC3048a.mo12271u(-484085446);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f130454h) | interfaceC3048a.mo12203Q(this.f130452f) | interfaceC3048a.mo12203Q(this.f130455i);
            final AllOffersInclude.OnEGDSExpandoPeek onEGDSExpandoPeek2 = this.f130452f;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f130454h;
            final InterfaceC74590v interfaceC74590v = this.f130455i;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ig2.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34317i.a.m102156h(onEGDSExpandoPeek2, interfaceC53449i1, interfaceC74590v, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            int i15 = this.f130456j;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-484065360);
            float fM48461s5 = this.f130453g ? C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b) : contentPadding.getBottom();
            interfaceC3048a.mo12262r();
            C34317i.m102144p(strValueOf, list, onEGDSExpandoPeek, zM102138j, z14, function1, i15, C1998d1.m7351n(companion, C1998d1.m7346i(contentPadding, (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m())), contentPadding.getTop(), C1998d1.m7345h(contentPadding, (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m())), fM48461s5), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m102157g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AllOffersIncludeCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.i$b */
    public static final class b implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EgdsStandardBadge> f130457d;

        public b(List<EgdsStandardBadge> list) {
            this.f130457d = list;
        }

        /* renamed from: a */
        public final void m102158a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            EgdsStandardBadge.OnIcon onIcon;
            Icon icon;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(5701983, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.AmenitiesItemsPillFlowRow.<anonymous> (AllOffersIncludeCard.kt:186)");
            }
            for (EgdsStandardBadge egdsStandardBadge : this.f130457d) {
                if (C41405k.m130398A(egdsStandardBadge.getTheme(), "secondary", true)) {
                    interfaceC3048a.mo12271u(712027897);
                    String strValueOf = String.valueOf(egdsStandardBadge.getText());
                    EgdsStandardBadge.Graphic graphic = egdsStandardBadge.getGraphic();
                    String token = (graphic == null || (onIcon = graphic.getOnIcon()) == null || (icon = onIcon.getIcon()) == null) ? null : icon.getToken();
                    interfaceC3048a.mo12271u(-808310659);
                    Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048a, 0, 1);
                    interfaceC3048a.mo12262r();
                    InterfaceC3048a interfaceC3048a3 = interfaceC3048a;
                    C34317i.m102146r(strValueOf, numM195972m != null ? new AbstractC79166b.a(numM195972m.intValue(), null, null, 6, null) : null, null, interfaceC3048a3, AbstractC79166b.a.f326108e << 3, 4);
                    interfaceC3048a2 = interfaceC3048a3;
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                    interfaceC3048a2.mo12271u(712307982);
                    C35325f.m105605c(null, egdsStandardBadge, null, interfaceC3048a2, 0, 5);
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m102158a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AllOffersIncludeCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.i$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EgdsStandardBadge> f130458d;

        /* renamed from: e */
        public final /* synthetic */ int f130459e;

        public c(List<EgdsStandardBadge> list, int i14) {
            this.f130458d = list;
            this.f130459e = i14;
        }

        /* renamed from: a */
        public final void m102159a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1104428926, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.AriCardContent.<anonymous>.<anonymous> (AllOffersIncludeCard.kt:160)");
            }
            C34317i.m102142n(CollectionsKt.m123336i1(this.f130458d, this.f130459e), null, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102159a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AllOffersIncludeCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.i$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EgdsStandardBadge> f130460d;

        public d(List<EgdsStandardBadge> list) {
            this.f130460d = list;
        }

        /* renamed from: a */
        public final void m102160a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(37918659, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.AriCardContent.<anonymous>.<anonymous> (AllOffersIncludeCard.kt:165)");
            }
            C34317i.m102142n(this.f130460d, null, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102160a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102136h(@org.jetbrains.annotations.NotNull final sy.AllOffersInclude r27, @org.jetbrains.annotations.NotNull final java.lang.String r28, androidx.compose.p019ui.Modifier r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34317i.m102136h(sy.a1, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final InterfaceC53449i1 m102137i(AllOffersInclude.OnEGDSExpandoPeek onEGDSExpandoPeek) {
        boolean z14 = false;
        if (onEGDSExpandoPeek != null && onEGDSExpandoPeek.getExpanded()) {
            z14 = true;
        }
        return C53513x2.m167685f(Boolean.valueOf(z14), null, 2, null);
    }

    /* renamed from: j */
    public static final boolean m102138j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m102139k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public static final Unit m102140l(AllOffersInclude allOffersInclude, InterfaceC74590v interfaceC74590v) {
        String strName;
        AllOffersInclude.ImpressionAnalytics impressionAnalytics = allOffersInclude.getImpressionAnalytics();
        if (impressionAnalytics != null) {
            String referrerId = impressionAnalytics.getReferrerId();
            String linkName = impressionAnalytics.getLinkName();
            vr0 eventType = impressionAnalytics.getEventType();
            if (eventType == null || (strName = eventType.name()) == null) {
                strName = MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION;
            }
            List<AllOffersInclude.UisPrimeMessage> listM219131d = impressionAnalytics.m219131d();
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(listM219131d, 10)), 16));
            for (AllOffersInclude.UisPrimeMessage uisPrimeMessage : listM219131d) {
                Pair pairM122991a = TuplesKt.m122991a(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent());
                linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
            }
            interfaceC74590v.trackEvent(referrerId, linkName, strName, C41077t.m123598r(linkedHashMap, TuplesKt.m122991a(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES)));
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m102141m(AllOffersInclude allOffersInclude, String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102136h(allOffersInclude, str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m102142n(final List<EgdsStandardBadge> list, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(638530596);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(638530596, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.AmenitiesItemsPillFlowRow (AllOffersIncludeCard.kt:180)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            float fM48517z5 = c18518c.m48517z5(interfaceC3048aMo12172C, i18);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            C1997d0.m7318a(modifier2, c2008g.m7435p(c18518c.m48517z5(interfaceC3048aMo12172C, i18), companion.m12808k()), c2008g.m7436q(fM48517z5, companion.m12809l()), 0, 0, null, C76975c.m241308e(5701983, true, new b(list), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 1572864, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34317i.m102143o(list, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m102143o(List list, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102142n(list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0102  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102144p(final java.lang.String r22, final java.util.List<ge.EgdsStandardBadge> r23, final sy.AllOffersInclude.OnEGDSExpandoPeek r24, final boolean r25, final boolean r26, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r27, final int r28, androidx.compose.p019ui.Modifier r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34317i.m102144p(java.lang.String, java.util.List, sy.a1$f, boolean, boolean, kotlin.jvm.functions.Function1, int, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m102145q(String str, List list, AllOffersInclude.OnEGDSExpandoPeek onEGDSExpandoPeek, boolean z14, boolean z15, Function1 function1, int i14, Modifier modifier, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m102144p(str, list, onEGDSExpandoPeek, z14, z15, function1, i14, modifier, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102146r(final java.lang.String r33, final wc3.AbstractC79166b.a r34, androidx.compose.p019ui.Modifier r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34317i.m102146r(java.lang.String, wc3.b$a, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m102147s(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m102148t(String str, AbstractC79166b.a aVar, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102146r(str, aVar, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final String m102154z(AllOffersInclude allOffersInclude, String str) {
        List<AllOffersInclude.Badge> listM219116a = allOffersInclude.m219116a();
        return (listM219116a != null ? Integer.valueOf(listM219116a.hashCode()) : null) + str;
    }
}
