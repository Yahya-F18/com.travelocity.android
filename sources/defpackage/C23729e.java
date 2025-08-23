package defpackage;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.components.core.composables.C18470y;
import ge.EgdsActionDialog;
import ge.EgdsButton;
import ge.EgdsPlainText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityDisclaimerDialogObject;
import p707wk.ActivityGraphicDialogTrigger;
import pc3.EnumC59867a;
import rz2.C66903q;
import s72.C68036l;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: ActivityDisclaimerDialog.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\u000e\u0010\u0006\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lwk/v0;", "disclaimer", "", "e", "(Lwk/v0;Landroidx/compose/runtime/a;I)V", "", "showDisclaimerDialog", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e */
/* loaded from: classes14.dex */
public final class C23729e {
    /* renamed from: e */
    public static final void m69709e(@NotNull final ActivityDisclaimerDialogObject disclaimer, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ActivityGraphicDialogTrigger.Graphic graphic;
        String text;
        String str;
        EgdsButton egdsButton;
        String primary;
        ActivityGraphicDialogTrigger.Analytics analytics;
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1706147801);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(disclaimer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1706147801, i15, -1, "ActivityDisclaimerDialog (ActivityDisclaimerDialog.kt:24)");
            }
            interfaceC3048aMo12172C.mo12271u(-2117811180);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            Icon icon = null;
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2117808703);
            if (m69710f(interfaceC53449i1)) {
                final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                ActivityGraphicDialogTrigger activityGraphicDialogTrigger = disclaimer.getTrigger().getActivityGraphicDialogTrigger();
                C68042r.m213549l(tracking, (activityGraphicDialogTrigger == null || (analytics = activityGraphicDialogTrigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
                List<ActivityDisclaimerDialogObject.Content> listM252052a = disclaimer.m252052a();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM252052a, 10));
                Iterator<T> it = listM252052a.iterator();
                while (it.hasNext()) {
                    EgdsPlainText egdsPlainText = ((ActivityDisclaimerDialogObject.Content) it.next()).getEgdsPlainText();
                    if (egdsPlainText == null || (text = egdsPlainText.getText()) == null) {
                        text = "";
                        str = text;
                    } else {
                        str = "";
                    }
                    EnumC46643c enumC46643c = EnumC46643c.f187443d;
                    EgdsActionDialog.Button button = (EgdsActionDialog.Button) CollectionsKt.m123365x0(disclaimer.getDialog().getEgdsActionDialog().getFooter().m87943a(), 0);
                    String str2 = (button == null || (egdsButton = button.getEgdsButton()) == null || (primary = egdsButton.getPrimary()) == null) ? str : primary;
                    interfaceC3048aMo12172C.mo12271u(1177654774);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(disclaimer);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C23729e.m69714j(tracking, disclaimer, interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {new EGDSDialogButtonAttributes(str2, false, (Function0) objMo12199O2, 2, null)};
                    interfaceC3048aMo12172C.mo12271u(1177665326);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(disclaimer);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C23729e.m69715k(tracking, disclaimer, interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18450q.m46268e(text, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O3, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 6) | 48);
                    arrayList.add(Unit.f159932a);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            ActivityGraphicDialogTrigger activityGraphicDialogTrigger2 = disclaimer.getTrigger().getActivityGraphicDialogTrigger();
            if (activityGraphicDialogTrigger2 != null && (graphic = activityGraphicDialogTrigger2.getGraphic()) != null) {
                icon = graphic.getIcon();
            }
            if (icon != null) {
                int iM213517a = C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), icon.getToken());
                EnumC59867a enumC59867a = EnumC59867a.f237975f;
                int color = EnumC52075c.f208134e.getColor();
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "InfoIcon");
                interfaceC3048aMo12172C.mo12271u(1177687092);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C23729e.m69711g(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18470y.m46500a(iM213517a, enumC59867a, C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O4, 7, null), icon.getDescription(), Integer.valueOf(color), interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23729e.m69712h(disclaimer, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final boolean m69710f(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: g */
    public static final Unit m69711g(InterfaceC53449i1 interfaceC53449i1) {
        m69713i(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m69712h(ActivityDisclaimerDialogObject activityDisclaimerDialogObject, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69709e(activityDisclaimerDialogObject, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m69713i(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: j */
    public static final Unit m69714j(InterfaceC74590v interfaceC74590v, ActivityDisclaimerDialogObject activityDisclaimerDialogObject, InterfaceC53449i1 interfaceC53449i1) {
        m69713i(interfaceC53449i1, false);
        EgdsActionDialog.CloseAnalytics closeAnalytics = activityDisclaimerDialogObject.getDialog().getEgdsActionDialog().getCloseAnalytics();
        C68042r.m213549l(interfaceC74590v, closeAnalytics != null ? closeAnalytics.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m69715k(InterfaceC74590v interfaceC74590v, ActivityDisclaimerDialogObject activityDisclaimerDialogObject, InterfaceC53449i1 interfaceC53449i1) {
        m69713i(interfaceC53449i1, false);
        EgdsActionDialog.CloseAnalytics closeAnalytics = activityDisclaimerDialogObject.getDialog().getEgdsActionDialog().getCloseAnalytics();
        C68042r.m213549l(interfaceC74590v, closeAnalytics != null ? closeAnalytics.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }
}
