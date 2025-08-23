package vh2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.ClientSideImpressionEventAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md0.vr0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p497oy.LodgingHeader;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p789yv.LodgingTripUpgrade;
import p789yv.LodgingTripUpgradeCallToAction;
import p789yv.LodgingTripUpgradeItem;
import p789yv.LodgingTripUpgradesButton;
import pq1.C60875j;
import s72.C68042r;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import za2.C86982b;

/* compiled from: LodgingTripUpgrades.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\u001aS\u0010\f\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00070\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a?\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u001b\u001a\u00020\u00072\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a7\u0010\u001f\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u000f\u0010!\u001a\u00020\u0007H\u0001¢\u0006\u0004\b!\u0010\"\u001a%\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%0$*\b\u0012\u0004\u0012\u00020#0\u0018H\u0000¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lnz/a$b;", "state", "", "isImpressionTracked", "Lkotlin/Function0;", "", "onSuccess", "Lkotlin/Function1;", "Lyv/b$a;", "onUpgradeClick", "m", "(Ln0/d3;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lyv/a;", "upgrade", "Ltz2/v;", "tracking", "q", "(Lyv/a;Lkotlin/jvm/functions/Function1;Ltz2/v;Ljava/lang/Boolean;Landroidx/compose/runtime/a;I)V", "Loy/d8;", "header", "s", "(Loy/d8;Landroidx/compose/runtime/a;I)V", "", "Lyv/q;", "items", "w", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lyv/b;", "callToAction", "B", "(Lyv/b;Lkotlin/jvm/functions/Function1;Ltz2/v;Landroidx/compose/runtime/a;I)V", "o", "(Landroidx/compose/runtime/a;I)V", "Lke/m4$a;", "", "", "E", "(Ljava/util/List;)Ljava/util/Map;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vh2.n */
/* loaded from: classes19.dex */
public final class C77793n {

    /* compiled from: LodgingTripUpgrades.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh2.n$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingTripUpgrade f318661d;

        /* renamed from: e */
        public final /* synthetic */ Function1<LodgingTripUpgradeCallToAction.Action, Unit> f318662e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f318663f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(LodgingTripUpgrade lodgingTripUpgrade, Function1<? super LodgingTripUpgradeCallToAction.Action, Unit> function1, InterfaceC74590v interfaceC74590v) {
            this.f318661d = lodgingTripUpgrade;
            this.f318662e = function1;
            this.f318663f = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m244636a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1673400856, i14, -1, "com.eg.shareduicomponents.lodging.upgrades.LodgingUpgradeCard.<anonymous> (LodgingTripUpgrades.kt:134)");
            }
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.b bVarM12808k = InterfaceC3070c.INSTANCE.m12808k();
            LodgingTripUpgrade lodgingTripUpgrade = this.f318661d;
            Function1<LodgingTripUpgradeCallToAction.Action, Unit> function1 = this.f318662e;
            InterfaceC74590v interfaceC74590v = this.f318663f;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, bVarM12808k, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            LodgingTripUpgrade.Heading heading = lodgingTripUpgrade.getHeading();
            C77793n.m244628s(heading != null ? heading.getLodgingHeader() : null, interfaceC3048a, 0);
            List<LodgingTripUpgrade.Item> listM270401f = lodgingTripUpgrade.m270401f();
            if (listM270401f != null) {
                List<LodgingTripUpgrade.Item> list = listM270401f;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    arrayList.add(((LodgingTripUpgrade.Item) it4.next()).getLodgingTripUpgradeItem());
                }
            } else {
                arrayList = null;
            }
            C77793n.m244632w(arrayList, interfaceC3048a, 0);
            LodgingTripUpgrade.CallToAction callToAction = lodgingTripUpgrade.getCallToAction();
            C77793n.m244606B(callToAction != null ? callToAction.getLodgingTripUpgradeCallToAction() : null, function1, interfaceC74590v, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m244636a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m244605A(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244632w(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m244606B(final LodgingTripUpgradeCallToAction lodgingTripUpgradeCallToAction, @NotNull final Function1<? super LodgingTripUpgradeCallToAction.Action, Unit> onUpgradeClick, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        LodgingTripUpgradeCallToAction.Button button;
        LodgingTripUpgradesButton lodgingTripUpgradesButton;
        Intrinsics.checkNotNullParameter(onUpgradeClick, "onUpgradeClick");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(438387812);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingTripUpgradeCallToAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onUpgradeClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(438387812, i15, -1, "com.eg.shareduicomponents.lodging.upgrades.UpgradeItemButton (LodgingTripUpgrades.kt:227)");
            }
            String primary = null;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "upgradeItemButton");
            AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
            if (lodgingTripUpgradeCallToAction != null && (button = lodgingTripUpgradeCallToAction.getButton()) != null && (lodgingTripUpgradesButton = button.getLodgingTripUpgradesButton()) != null) {
                primary = lodgingTripUpgradesButton.getPrimary();
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(secondary, null, primary, false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(-635390719);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(lodgingTripUpgradeCallToAction) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: vh2.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77793n.m244607C(onUpgradeClick, lodgingTripUpgradeCallToAction, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vh2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77793n.m244608D(lodgingTripUpgradeCallToAction, onUpgradeClick, tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m244607C(Function1 function1, LodgingTripUpgradeCallToAction lodgingTripUpgradeCallToAction, InterfaceC74590v interfaceC74590v) {
        LodgingTripUpgradeCallToAction.Button button;
        LodgingTripUpgradesButton lodgingTripUpgradesButton;
        LodgingTripUpgradesButton.Analytics analytics;
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = null;
        function1.invoke(lodgingTripUpgradeCallToAction != null ? lodgingTripUpgradeCallToAction.getAction() : null);
        if (lodgingTripUpgradeCallToAction != null && (button = lodgingTripUpgradeCallToAction.getButton()) != null && (lodgingTripUpgradesButton = button.getLodgingTripUpgradesButton()) != null && (analytics = lodgingTripUpgradesButton.getAnalytics()) != null) {
            uisPrimeClientSideAnalytics = analytics.getUisPrimeClientSideAnalytics();
        }
        if (uisPrimeClientSideAnalytics != null && uisPrimeClientSideAnalytics.getLinkName() != null) {
            interfaceC74590v.trackEvent(uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.getLinkName(), vr0.f205000g.getRawValue(), m244609E(uisPrimeClientSideAnalytics.m120756c()));
        }
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m244608D(LodgingTripUpgradeCallToAction lodgingTripUpgradeCallToAction, Function1 function1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244606B(lodgingTripUpgradeCallToAction, function1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: E */
    public static final Map<String, String> m244609E(@NotNull List<UisPrimeClientSideAnalytics.UisPrimeMessage> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list2, 10)), 16));
        for (UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessage : list2) {
            Pair pairM122991a = TuplesKt.m122991a(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return C41077t.m123598r(linkedHashMap, TuplesKt.m122991a(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES));
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0179  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m244622m(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<nz.LodgingTripUpgradesQuery.Data>> r23, java.lang.Boolean r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p789yv.LodgingTripUpgradeCallToAction.Action, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vh2.C77793n.m244622m(n0.d3, java.lang.Boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m244623n(InterfaceC53426d3 interfaceC53426d3, Boolean bool, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m244622m(interfaceC53426d3, bool, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m244624o(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-144026429);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-144026429, i14, -1, "com.eg.shareduicomponents.lodging.upgrades.LodgingTripUpgradesLoading (LodgingTripUpgrades.kt:254)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C60875j.m190242r(null, null, null, null, "lodgingTripUpgradesLoading", 0.0f, null, interfaceC3048aMo12172C, 24576, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vh2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77793n.m244625p(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m244625p(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244624o(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m244626q(@NotNull final LodgingTripUpgrade upgrade, @NotNull final Function1<? super LodgingTripUpgradeCallToAction.Action, Unit> onUpgradeClick, @NotNull final InterfaceC74590v tracking, final Boolean bool, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        Intrinsics.checkNotNullParameter(upgrade, "upgrade");
        Intrinsics.checkNotNullParameter(onUpgradeClick, "onUpgradeClick");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1936100198);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(upgrade) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onUpgradeClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(bool) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1936100198, i15, -1, "com.eg.shareduicomponents.lodging.upgrades.LodgingUpgradeCard (LodgingTripUpgrades.kt:123)");
            }
            LodgingTripUpgrade.ImpressionAnalytics impressionAnalytics = upgrade.getImpressionAnalytics();
            if (impressionAnalytics != null && (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) != null && Intrinsics.m123810e(bool, Boolean.FALSE)) {
                C68042r.m213549l(tracking, C86982b.m272981b(clientSideImpressionEventAnalytics, vr0.f205001h));
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46020j(false, null, null, null, EnumC68178c.f272727d, false, false, false, null, null, C76975c.m241308e(1673400856, true, new a(upgrade, onUpgradeClick, tracking), interfaceC3048aMo12172C, 54), interfaceC3048a2, 24582, 6, 1006);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vh2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77793n.m244627r(upgrade, onUpgradeClick, tracking, bool, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m244627r(LodgingTripUpgrade lodgingTripUpgrade, Function1 function1, InterfaceC74590v interfaceC74590v, Boolean bool, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244626q(lodgingTripUpgrade, function1, interfaceC74590v, bool, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* renamed from: s */
    public static final void m244628s(final LodgingHeader lodgingHeader, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        ?? r102;
        boolean z14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-673937047);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingHeader) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-673937047, i15, -1, "com.eg.shareduicomponents.lodging.upgrades.UpgradeHeader (LodgingTripUpgrades.kt:153)");
            }
            String text = lodgingHeader != null ? lodgingHeader.getText() : null;
            interfaceC3048aMo12172C.mo12271u(100258620);
            if (text == null) {
                z14 = true;
                r102 = 0;
                i16 = 3;
            } else {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(companion, false, null, 3, null), "upgradeItemHeader");
                interfaceC3048aMo12172C.mo12271u(-1867138704);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: vh2.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C77793n.m244631v((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = 3;
                r102 = 0;
                z14 = true;
                C18400a1.m45685a(C77028m.m241497e(modifierM15206a, true, (Function1) objMo12199O), new EGDSTypographyAttributes(text, null, true, null, null, 0, 58, null), AbstractC52077e.g.f208213b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.g.f208222k << 6), 0);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String subText = lodgingHeader != null ? lodgingHeader.getSubText() : null;
            if (subText != null) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM6657c = FocusableKt.m6657c(companion2, r102, null, i16, null);
                interfaceC3048aMo12172C.mo12271u(-1867123920);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: vh2.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C77793n.m244629t((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18400a1.m45685a(C77028m.m241497e(modifierM6657c, z14, (Function1) objMo12199O2), new EGDSTypographyAttributes(subText, subText, true, null, null, 0, 56, null), AbstractC52077e.u.f208350b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << i16) | (AbstractC52077e.u.f208359k << 6), 0);
                C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, r102);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vh2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77793n.m244630u(lodgingHeader, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m244629t(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m244630u(LodgingHeader lodgingHeader, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244628s(lodgingHeader, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m244631v(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m244632w(final List<LodgingTripUpgradeItem> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1238045390);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1238045390, i15, -1, "com.eg.shareduicomponents.lodging.upgrades.UpgradeItem (LodgingTripUpgrades.kt:186)");
            }
            interfaceC3048aMo12172C.mo12271u(856378672);
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    final String primary = ((LodgingTripUpgradeItem) it.next()).getPrimary();
                    interfaceC3048aMo12172C.mo12271u(856379906);
                    if (primary != null) {
                        InterfaceC3070c.c cVarM12809l = InterfaceC3070c.INSTANCE.m12809l();
                        C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
                        Modifier.Companion companion = Modifier.INSTANCE;
                        C18518c c18518c = C18518c.f60317a;
                        int i16 = C18518c.f60318b;
                        Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, c18518c.m48469t5(interfaceC3048aMo12172C, i16), 6, null);
                        interfaceC3048aMo12172C.mo12271u(1439801073);
                        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(primary);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: vh2.l
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C77793n.m244633x(primary, (InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        Modifier modifierM241497e = C77028m.m241497e(modifierM7352o, true, (Function1) objMo12199O);
                        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, cVarM12809l, interfaceC3048aMo12172C, 54);
                        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
                        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                        C2038p1 c2038p1 = C2038p1.f10238a;
                        interfaceC3048aMo12172C.mo12271u(1225735273);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                        if (objMo12199O2 == companion3.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: vh2.m
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C77793n.m244634y((InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        Modifier modifierM241495c = C77028m.m241495c(companion, (Function1) objMo12199O2);
                        EnumC52076d enumC52076d = EnumC52076d.f208148e;
                        AbstractC52073a.b bVar = new AbstractC52073a.b(enumC52076d, null, 0, null, 14, null);
                        int i17 = AbstractC52073a.b.f208126f;
                        C18465v0.m46468a("•\t", bVar, modifierM241495c, 0, 0, null, interfaceC3048aMo12172C, (i17 << 3) | 6, 56);
                        AbstractC52073a.b bVar2 = new AbstractC52073a.b(enumC52076d, null, 0, null, 14, null);
                        interfaceC3048aMo12172C.mo12271u(1225748092);
                        boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(primary);
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12268t2 || objMo12199O3 == companion3.m12453a()) {
                            objMo12199O3 = new Function1() { // from class: vh2.c
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C77793n.m244635z(primary, (InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C18465v0.m46468a(primary, bVar2, C77028m.m241495c(companion, (Function1) objMo12199O3), 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 56);
                        interfaceC3048aMo12172C.mo12244l();
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C42759h.m134762p(10)), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vh2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77793n.m244605A(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m244633x(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m244634y(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m244635z(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241666u0(clearAndSetSemantics, "upgradeItem " + str);
        return Unit.f159932a;
    }
}
