package j12;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsStandardLink;
import i12.EGMagazineData;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import p396l2.C42769r;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import qr1.C62963h;
import s72.C68042r;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;

/* compiled from: EgMagazineContainer.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001aD\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0013\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0012H\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0018²\u0006\u000e\u0010\u0016\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0017\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Li12/c;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "", "onAction", "o", "(Li12/c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "title", "l", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lge/x7;", "linkData", "Lkotlin/Function0;", "i", "(Lge/x7;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j12.b0 */
/* loaded from: classes19.dex */
public final class C35956b0 {
    /* renamed from: i */
    public static final void m107616i(final EgdsStandardLink egdsStandardLink, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsStandardLink.LinkIcon linkIcon;
        Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-993848882);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStandardLink) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-993848882, i15, -1, "com.eg.shareduicomponents.engagement.magazine.ui.EGMagazineLink (EgMagazineContainer.kt:104)");
            }
            String token = (egdsStandardLink == null || (linkIcon = egdsStandardLink.getLinkIcon()) == null || (icon = linkIcon.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(-77434360);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__arrow_forward;
            String text = egdsStandardLink != null ? egdsStandardLink.getText() : null;
            if (text == null) {
                text = "";
            }
            AbstractC72106j.d dVar = new AbstractC72106j.d(text, EnumC72105i.f289076g, false, false, iIntValue, null, 44, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), "EgMagazineLink"), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null);
            interfaceC3048aMo12172C.mo12271u(-77418521);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsStandardLink);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: j12.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35956b0.m107617j(egdsStandardLink, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(dVar, C77028m.m241495c(modifierM7352o, (Function1) objMo12199O), function0, false, interfaceC3048aMo12172C, AbstractC72106j.d.f289106l | ((i15 << 3) & 896), 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j12.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35956b0.m107618k(egdsStandardLink, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m107617j(EgdsStandardLink egdsStandardLink, InterfaceC77038w clearAndSetSemantics) {
        EgdsStandardLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = (egdsStandardLink == null || (linkAction = egdsStandardLink.getLinkAction()) == null || (uiLinkAction = linkAction.getUiLinkAction()) == null) ? null : uiLinkAction.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m107618k(EgdsStandardLink egdsStandardLink, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107616i(egdsStandardLink, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m107619l(final String str, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1087760171);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1087760171, i15, -1, "com.eg.shareduicomponents.engagement.magazine.ui.EGMagazineTitle (EgMagazineContainer.kt:85)");
            }
            AbstractC52077e.g gVar = AbstractC52077e.g.f208213b;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 7, null), "EgMagazineTitle"), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null);
            interfaceC3048aMo12172C.mo12271u(406410762);
            int i17 = i15 & 14;
            boolean z14 = i17 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: j12.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35956b0.m107620m(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18400a1.m45686b(str, gVar, C77028m.m241495c(modifierM7352o, (Function1) objMo12199O), null, false, null, null, 0, interfaceC3048aMo12172C, i17 | (AbstractC52077e.g.f208222k << 3), 248);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j12.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35956b0.m107621n(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m107620m(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241670w0(clearAndSetSemantics, new C81400d(str, null, null, 6, null));
        C77035t.m241667v(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m107621n(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m107619l(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m107622o(@org.jetbrains.annotations.NotNull final i12.EGMagazineData r24, androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j12.C35956b0.m107622o(i12.c, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final int m107623p(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: q */
    public static final Unit m107624q(InterfaceC74590v interfaceC74590v, EGMagazineData eGMagazineData, Function1 function1) {
        EgdsStandardLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        EgdsStandardLink.LinkAction linkAction2;
        UiLinkAction uiLinkAction2;
        UiLinkAction.Analytics analytics;
        EgdsStandardLink magazineLink = eGMagazineData.getMagazineLink();
        String value = null;
        C68042r.m213549l(interfaceC74590v, (magazineLink == null || (linkAction2 = magazineLink.getLinkAction()) == null || (uiLinkAction2 = linkAction2.getUiLinkAction()) == null || (analytics = uiLinkAction2.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        EgdsStandardLink magazineLink2 = eGMagazineData.getMagazineLink();
        if (magazineLink2 != null && (linkAction = magazineLink2.getLinkAction()) != null && (uiLinkAction = linkAction.getUiLinkAction()) != null && (resource = uiLinkAction.getResource()) != null && (uri = resource.getUri()) != null) {
            value = uri.getValue();
        }
        if (value == null) {
            value = "";
        }
        function1.invoke(value);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m107625r(EGMagazineData eGMagazineData, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m107622o(eGMagazineData, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m107626s(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: t */
    public static final int m107627t(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: u */
    public static final void m107628u(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: v */
    public static final Unit m107629v(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m107628u(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m107626s(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m107630w(InterfaceC74590v interfaceC74590v, EGMagazineData eGMagazineData) {
        C68042r.m213549l(interfaceC74590v, eGMagazineData.getMagazineAnalytics());
        return Unit.f159932a;
    }
}
