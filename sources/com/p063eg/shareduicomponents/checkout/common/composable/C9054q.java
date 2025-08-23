package com.p063eg.shareduicomponents.checkout.common.composable;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import db3.EGDSColorTheme;
import ge.EgdsStandardLink;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Mark;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.tn3;
import md3.AbstractC52073a;
import on1.EnumC57967a;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p415lq.UIGraphicFragment;
import p539qh.LoyaltyEarnCalculationDetailsQuery;
import p607t1.C71326e;
import p724x1.C81400d;
import p724x1.SpanStyle;
import pc3.EnumC59867a;
import qq1.C62915c0;
import qr1.C62963h;
import re.EgdsPlainTextFragment;
import re.IconFragment;
import s72.C68038n;
import s72.C68039o;
import sh.LoyaltyEarnCalculationWidgetContentWithCTA;

/* compiled from: LoyaltyCheckoutOneKeyEarnBanner.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\n\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aM\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lqh/a$i;", "loyaltyEarnCalculationDetails", "Lkotlin/Function1;", "Lon1/a;", "", "trackLoyaltyModuleEvent", "", "onCardClick", "", "isThemeBased", "j", "(Lqh/a$i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "", "Lqh/a$a;", "actions", "g", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "l", "(Lqh/a$i;Landroidx/compose/runtime/a;I)V", "Lsh/o$a;", "content", "Lx1/d;", "r", "(Ljava/util/List;)Lx1/d;", "Lqh/a$l;", "loyaltyEarnCalculationDetailsTriggerIcon", "p", "(Lqh/a$l;Landroidx/compose/runtime/a;I)V", "Lqh/a$g;", "loyaltyEarnCalculationDetailsGraphic", "n", "(Lqh/a$g;ZLandroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.checkout.common.composable.q */
/* loaded from: classes18.dex */
public final class C9054q {
    /* renamed from: g */
    public static final void m35761g(@NotNull final Modifier modifier, @NotNull final List<LoyaltyEarnCalculationDetailsQuery.Action> actions, @NotNull final Function1<? super EnumC57967a, Unit> trackLoyaltyModuleEvent, @NotNull final Function1<? super String, Unit> onCardClick, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(trackLoyaltyModuleEvent, "trackLoyaltyModuleEvent");
        Intrinsics.checkNotNullParameter(onCardClick, "onCardClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1853519407);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actions) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(trackLoyaltyModuleEvent) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCardClick) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1853519407, i15, -1, "com.eg.shareduicomponents.checkout.common.composable.GuestUserLink (LoyaltyCheckoutOneKeyEarnBanner.kt:106)");
            }
            C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = actions.iterator();
            while (it.hasNext()) {
                EgdsStandardLink egdsStandardLink = ((LoyaltyEarnCalculationDetailsQuery.Action) it.next()).getEarnCalculationActions().getEgdsStandardLink();
                if (egdsStandardLink != null) {
                    arrayList.add(egdsStandardLink);
                }
            }
            if (!arrayList.isEmpty()) {
                Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                interfaceC3048aMo12172C.mo12271u(-248895216);
                int i16 = 0;
                for (Object obj : arrayList) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    final EgdsStandardLink egdsStandardLink2 = (EgdsStandardLink) obj;
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "LoyaltyModuleGuestStandardLink");
                    interfaceC3048aMo12172C.mo12271u(1308791707);
                    boolean zMo12203Q = ((i15 & 896) == 256) | ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(egdsStandardLink2);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.checkout.common.composable.o
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C9054q.m35762h(trackLoyaltyModuleEvent, onCardClick, egdsStandardLink2);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C62915c0.m195844f(egdsStandardLink2, (Function0) objMo12199O, modifierM15206a, 0.0f, null, interfaceC3048aMo12172C, 384, 24);
                    i16 = i17;
                    i15 = i15;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.checkout.common.composable.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C9054q.m35763i(modifier, actions, trackLoyaltyModuleEvent, onCardClick, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m35762h(Function1 function1, Function1 function12, EgdsStandardLink egdsStandardLink) {
        function1.invoke(EnumC57967a.f230514e);
        function12.invoke(egdsStandardLink.getLinkAction().getUiLinkAction().getResource().getUri().getValue());
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m35763i(Modifier modifier, List list, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35761g(modifier, list, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x020e  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m35764j(final p539qh.LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super on1.EnumC57967a, kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r25, boolean r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.checkout.common.composable.C9054q.m35764j(qh.a$i, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m35765k(LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails, Function1 function1, Function1 function12, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m35764j(loyaltyEarnCalculationDetails, function1, function12, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m35766l(final LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        LoyaltyEarnCalculationDetailsQuery.Body body;
        LoyaltyEarnCalculationWidgetContentWithCTA loyaltyEarnCalculationWidgetContentWithCTA;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-703586945);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyEarnCalculationDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-703586945, i15, -1, "com.eg.shareduicomponents.checkout.common.composable.LoyaltyModuleContent (LoyaltyCheckoutOneKeyEarnBanner.kt:132)");
            }
            List<LoyaltyEarnCalculationWidgetContentWithCTA.Text> listM214747a = (loyaltyEarnCalculationDetails == null || (body = loyaltyEarnCalculationDetails.getBody()) == null || (loyaltyEarnCalculationWidgetContentWithCTA = body.getLoyaltyEarnCalculationWidgetContentWithCTA()) == null) ? null : loyaltyEarnCalculationWidgetContentWithCTA.m214747a();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "LoyaltyModuleContent");
            interfaceC3048aMo12172C.mo12271u(680520284);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(listM214747a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = m35772r(listM214747a);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C81400d c81400d = (C81400d) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46469b(c81400d, new AbstractC52073a.c(null, C68039o.m213537q(String.valueOf(loyaltyEarnCalculationDetails != null ? loyaltyEarnCalculationDetails.getBackgroundTheme() : null)), 0, null, 13, null), modifierM15206a, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.checkout.common.composable.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9054q.m35767m(loyaltyEarnCalculationDetails, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m35767m(LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35766l(loyaltyEarnCalculationDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m35768n(final LoyaltyEarnCalculationDetailsQuery.Graphic graphic, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Unit unit;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(957820808);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(graphic) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(957820808, i15, -1, "com.eg.shareduicomponents.checkout.common.composable.LoyaltyModuleMark (LoyaltyCheckoutOneKeyEarnBanner.kt:200)");
            }
            UIGraphicFragment.OnMark onMark = graphic.getUIGraphicFragment().getOnMark();
            Mark mark = onMark != null ? onMark.getMark() : null;
            String token = mark != null ? mark.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(-1995893006);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, CarConstants.KEY_MARK, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            String description = mark != null ? mark.getDescription() : null;
            interfaceC3048aMo12172C.mo12271u(-1995889813);
            if (numM195972m == null) {
                unit = null;
            } else {
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(C2043r1.m7587v(C1998d1.m7352o(companion, c18518c.m48516z4(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null), c18518c.m48309Z4(interfaceC3048aMo12172C, i16)), 0.0f, 1, null), mark.getToken());
                interfaceC3048aMo12172C.mo12271u(-1995878545);
                long onSurface = z14 ? ((EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d())).getOnSurface() : Color.INSTANCE.m13138h();
                interfaceC3048aMo12172C.mo12262r();
                C9058u.m35774b(abstractC31158cM223049c, modifierM15206a, description, onSurface, interfaceC3048aMo12172C, 0, 0);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (unit == null) {
                int i17 = C18515R.drawable.icon__person;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c2 = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                C18472z.m46563a(i17, C3519q2.m15206a(C2043r1.m7571f(C2043r1.m7587v(C1998d1.m7352o(companion2, c18518c2.m48516z4(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 0.0f, 14, null), c18518c2.m48309Z4(interfaceC3048aMo12172C, i18)), 0.0f, 1, null), "LoyaltyModuleMark"), false, null, null, interfaceC3048aMo12172C, 0, 28);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.checkout.common.composable.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9054q.m35769o(graphic, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m35769o(LoyaltyEarnCalculationDetailsQuery.Graphic graphic, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35768n(graphic, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m35770p(final LoyaltyEarnCalculationDetailsQuery.TriggerIcon triggerIcon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1404725679);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(triggerIcon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1404725679, i15, -1, "com.eg.shareduicomponents.checkout.common.composable.LoyaltyModuleTriggerIcon (LoyaltyCheckoutOneKeyEarnBanner.kt:179)");
            }
            IconFragment iconFragment = triggerIcon.getIconFragment();
            Integer numM195972m = C62963h.m195972m(iconFragment.getId(), "icon__", interfaceC3048aMo12172C, 48, 0);
            if (numM195972m != null) {
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0);
                EnumC59867a enumC59867a = EnumC59867a.f237977h;
                String description = iconFragment.getDescription();
                long jM47099O0 = C18516a.f60310a.m47099O0(interfaceC3048aMo12172C, C18516a.f60311b);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C18470y.m46502c(abstractC31158cM223049c, enumC59867a, jM47099O0, C3519q2.m15206a(C1998d1.m7350m(C1998d1.m7350m(companion, 0.0f, c18518c.m48396k4(interfaceC3048aMo12172C, i16), 1, null), 0.0f, c18518c.m48191K4(interfaceC3048aMo12172C, i16), 1, null), "LoyaltyModuleTriggerIcon"), description, interfaceC3048aMo12172C, 48, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.checkout.common.composable.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9054q.m35771q(triggerIcon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m35771q(LoyaltyEarnCalculationDetailsQuery.TriggerIcon triggerIcon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35770p(triggerIcon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final C81400d m35772r(List<LoyaltyEarnCalculationWidgetContentWithCTA.Text> list) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb4 = new StringBuilder();
        if (list != null) {
            for (LoyaltyEarnCalculationWidgetContentWithCTA.Text text : list) {
                if (text.getLoyaltyEarnMessageSpannableTextTypes().getEgdsStylizedTextFragment() != null) {
                    String text2 = text.getLoyaltyEarnMessageSpannableTextTypes().getEgdsStylizedTextFragment().getText();
                    int length = sb4.length();
                    sb4.append(text2);
                    tn3 weight = text.getLoyaltyEarnMessageSpannableTextTypes().getEgdsStylizedTextFragment().getWeight();
                    arrayList.add(new C81400d.Range(new SpanStyle(0L, 0L, weight != null ? C68038n.m213520b(weight) : null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null), length, text2.length() + length));
                } else {
                    EgdsPlainTextFragment egdsPlainTextFragment = text.getLoyaltyEarnMessageSpannableTextTypes().getEgdsPlainTextFragment();
                    sb4.append(egdsPlainTextFragment != null ? egdsPlainTextFragment.getText() : null);
                }
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new C81400d(string, arrayList, null, 4, null);
    }
}
