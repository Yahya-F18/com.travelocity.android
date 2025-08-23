package ij1;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.cars.utils.Navigation;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import fj1.ActivityCard;
import fj1.Duration;
import fj1.ReviewSummary;
import ge.EgdsActionDialog;
import ge.EgdsButton;
import ge.EgdsParagraph;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import jh1.LXBadgeRating;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lh1.C44007y;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p707wk.ActivityDisclaimerDialogObject;
import p707wk.ActivityLinkDialogTrigger;
import pc3.EnumC59867a;
import rz2.C66903q;
import s72.C68036l;
import s72.C68037m;
import s72.C68038n;
import s72.C68042r;
import tz2.AbstractC74583o;
import tz2.InterfaceC74591w;
import w12.EnumC78671a;

/* compiled from: ActivityCardContent.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u001a\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001e²\u0006\u000e\u0010\u001d\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Landroidx/compose/ui/Modifier;", "modifier", "", "t", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lfj1/h;", "activityDuration", "o", "(Lfj1/h;Landroidx/compose/runtime/a;I)V", "Lfj1/b;", "activityTile", "F", "(Lfj1/b;Landroidx/compose/runtime/a;I)V", "Lfj1/m;", Navigation.NAV_CUSTOMER_RECOMMENDATION, "w", "(Lfj1/m;Landroidx/compose/runtime/a;I)V", "Ljh1/d;", "lxBadgeRating", "r", "(Ljh1/d;Landroidx/compose/runtime/a;I)V", "reviewSummary", "Lkotlin/Function0;", "onDismiss", "H", "(Lfj1/m;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "showReviewDialog", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ij1.o */
/* loaded from: classes18.dex */
public final class C34744o {
    /* renamed from: A */
    public static final Unit m103493A(ReviewSummary reviewSummary, InterfaceC77038w semantics) {
        List<EgdsStylizedText> listM81305a;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (reviewSummary != null && (listM81305a = reviewSummary.m81305a()) != null) {
            Iterator<T> it = listM81305a.iterator();
            while (it.hasNext()) {
                C77035t.m241632d0(semantics, ((EgdsStylizedText) it.next()).getText());
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m103494B(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m103495C(InterfaceC53449i1 interfaceC53449i1) {
        m103527y(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m103496D(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m103497E(ReviewSummary reviewSummary, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103525w(reviewSummary, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m103498F(final ActivityCard activityCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ReviewSummary reviewSummary;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-729838951);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(activityCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-729838951, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.card.ActivityReviews (ActivityCardContent.kt:111)");
            }
            lxBadgeRating = null;
            LXBadgeRating lxBadgeRating = null;
            if (((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322506d4.getId()).isVariant1()) {
                interfaceC3048aMo12172C.mo12271u(2073268730);
                if (activityCard != null && (reviewSummary = activityCard.getReviewSummary()) != null) {
                    lxBadgeRating = reviewSummary.getLxBadgeRating();
                }
                if (lxBadgeRating != null) {
                    m103520r(lxBadgeRating, interfaceC3048aMo12172C, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(2073434611);
                m103525w(activityCard != null ? activityCard.getReviewSummary() : null, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34744o.m103499G(activityCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m103499G(ActivityCard activityCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103498F(activityCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m103500H(final ReviewSummary reviewSummary, @NotNull Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EGDSDialogButtonAttributes eGDSDialogButtonAttributes;
        ArrayList arrayList;
        InterfaceC3048a interfaceC3048a2;
        Unit unit;
        ActivityDisclaimerDialogObject.DialogAction dialogAction;
        ActivityDisclaimerDialogObject.OnActivityLinkClickAction onActivityLinkClickAction;
        EgdsActionDialog.Button button;
        EgdsActionDialog.Button button2;
        InterfaceC3048a interfaceC3048a3;
        ActivityDisclaimerDialogObject.Trigger trigger;
        ActivityLinkDialogTrigger activityLinkDialogTrigger;
        ActivityLinkDialogTrigger.Analytics analytics;
        ActivityDisclaimerDialogObject.Dialog dialog;
        EgdsActionDialog egdsActionDialog;
        EgdsActionDialog.Footer footer;
        final Function0<Unit> onDismiss = function0;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2039293751);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(reviewSummary) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2039293751, i16, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.card.ShowReviewInfoDialog (ActivityCardContent.kt:200)");
            }
            ActivityDisclaimerDialogObject disclaimer = reviewSummary != null ? reviewSummary.getDisclaimer() : null;
            List<EgdsActionDialog.Button> listM87943a = (disclaimer == null || (dialog = disclaimer.getDialog()) == null || (egdsActionDialog = dialog.getEgdsActionDialog()) == null || (footer = egdsActionDialog.getFooter()) == null) ? null : footer.m87943a();
            C68042r.m213549l(((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking(), (disclaimer == null || (trigger = disclaimer.getTrigger()) == null || (activityLinkDialogTrigger = trigger.getActivityLinkDialogTrigger()) == null || (analytics = activityLinkDialogTrigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            List<ActivityDisclaimerDialogObject.Content> listM252052a = disclaimer != null ? disclaimer.m252052a() : null;
            if (listM252052a != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = listM252052a.iterator();
                while (it.hasNext()) {
                    EgdsParagraph egdsParagraph = ((ActivityDisclaimerDialogObject.Content) it.next()).getEgdsParagraph();
                    String text = egdsParagraph != null ? egdsParagraph.getText() : null;
                    interfaceC3048aMo12172C.mo12271u(1611517921);
                    if (text == null) {
                        interfaceC3048a2 = interfaceC3048aMo12172C;
                        unit = null;
                    } else {
                        EgdsButton egdsButton = (listM87943a == null || (button2 = (EgdsActionDialog.Button) CollectionsKt.firstOrNull(listM87943a)) == null) ? null : button2.getEgdsButton();
                        EgdsButton egdsButton2 = (listM87943a == null || (button = (EgdsActionDialog.Button) CollectionsKt.m123365x0(listM87943a, 1)) == null) ? null : button.getEgdsButton();
                        EnumC46643c enumC46643c = (egdsButton == null || egdsButton2 == null) ? EnumC46643c.f187443d : EnumC46643c.f187444e;
                        List<ActivityDisclaimerDialogObject.DialogAction> listM252054c = disclaimer.m252054c();
                        final String linkTagUrl = (listM252054c == null || (dialogAction = (ActivityDisclaimerDialogObject.DialogAction) CollectionsKt.firstOrNull(listM252054c)) == null || (onActivityLinkClickAction = dialogAction.getOnActivityLinkClickAction()) == null) ? null : onActivityLinkClickAction.getLinkTagUrl();
                        interfaceC3048aMo12172C.mo12271u(-1899127361);
                        if (disclaimer.m252054c() != null) {
                            String primary = egdsButton != null ? egdsButton.getPrimary() : null;
                            String str = primary == null ? "" : primary;
                            interfaceC3048aMo12172C.mo12271u(346159506);
                            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(linkTagUrl) | interfaceC3048aMo12172C.mo12203Q(context);
                            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function0() { // from class: ij1.l
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return C34744o.m103501I(linkTagUrl, context);
                                    }
                                };
                                interfaceC3048aMo12172C.mo12187I(objMo12199O);
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(str, false, (Function0) objMo12199O, 2, null);
                        } else {
                            EgdsButton egdsButton3 = egdsButton;
                            String primary2 = egdsButton3 != null ? egdsButton3.getPrimary() : null;
                            if (primary2 == null) {
                                primary2 = "";
                            }
                            eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(primary2, false, onDismiss, 2, null);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        ArrayList arrayListM123521h = C41063f.m123521h(eGDSDialogButtonAttributes);
                        if (egdsButton2 != null) {
                            String primary3 = egdsButton2.getPrimary();
                            arrayList = arrayListM123521h;
                            arrayList.add(new EGDSDialogButtonAttributes(primary3 != null ? primary3 : "", false, function0, 2, null));
                        } else {
                            arrayList = arrayListM123521h;
                        }
                        EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) arrayList.toArray(new EGDSDialogButtonAttributes[0]);
                        onDismiss = function0;
                        interfaceC3048a2 = interfaceC3048aMo12172C;
                        C18450q.m46268e(text, enumC46643c, (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length), onDismiss, interfaceC3048a2, (EGDSDialogButtonAttributes.f187439d << 6) | ((i16 << 6) & 7168));
                        unit = Unit.f159932a;
                    }
                    interfaceC3048a2.mo12262r();
                    if (unit != null) {
                        arrayList2.add(unit);
                    }
                    interfaceC3048aMo12172C = interfaceC3048a2;
                }
            }
            interfaceC3048a3 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34744o.m103502J(reviewSummary, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m103501I(String str, Context context) {
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m103502J(ReviewSummary reviewSummary, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103500H(reviewSummary, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m103517o(final Duration duration, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(945919095);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(duration) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(945919095, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.card.ActivityDuration (ActivityCardContent.kt:79)");
            }
            interfaceC3048aMo12172C.mo12271u(899681640);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Unit unit = null;
            Modifier modifierM6657c = FocusableKt.m6657c(C3144z.m13102a(C3519q2.m15206a(companion2, "ActivityDuration"), (C3143y) objMo12199O), false, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(899689832);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ij1.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34744o.m103518p(duration, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O2, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String token = duration != null ? duration.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(-1218696102);
            if (token != null) {
                C18470y.m46500a(C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), token), EnumC59867a.f237975f, C3519q2.m15206a(companion2, "DurationIcon"), null, Integer.valueOf(EnumC52075c.f208134e.getColor()), interfaceC3048aMo12172C, 432, 8);
                C2049t1.m7612a(C2043r1.m7557A(companion2, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                String duration2 = duration.getDuration();
                interfaceC3048aMo12172C.mo12271u(-1218681542);
                if (duration2 != null) {
                    C18465v0.m46468a(duration2, new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 60);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                }
                interfaceC3048aMo12172C.mo12262r();
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1218696817);
            if (unit == null) {
                C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34744o.m103519q(duration, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m103518p(Duration duration, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String duration2 = duration != null ? duration.getDuration() : null;
        if (duration2 == null) {
            duration2 = "";
        }
        C77035t.m241632d0(semantics, duration2);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m103519q(Duration duration, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103517o(duration, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m103520r(@NotNull LXBadgeRating lxBadgeRating, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final LXBadgeRating lXBadgeRating;
        Intrinsics.checkNotNullParameter(lxBadgeRating, "lxBadgeRating");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1380515631);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lxBadgeRating) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            lXBadgeRating = lxBadgeRating;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1380515631, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.card.ActivityHighlightedReviews (ActivityCardContent.kt:192)");
            }
            lXBadgeRating = lxBadgeRating;
            C44007y.m138384h(lXBadgeRating, false, null, interfaceC3048aMo12172C, i15 & 14, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34744o.m103521s(lXBadgeRating, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m103521s(LXBadgeRating lXBadgeRating, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103520r(lXBadgeRating, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m103522t(@NotNull final String text, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(352156638);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(352156638, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.card.ActivityImageTitle (ActivityCardContent.kt:61)");
            }
            AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null);
            int iM99604b = C33529t.INSTANCE.m99604b();
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "ActivityImageTitle");
            interfaceC3048aMo12172C.mo12271u(-1889929258);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ij1.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34744o.m103523u((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(text, dVar, C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), iM99604b, 3, null, interfaceC3048aMo12172C, (i15 & 14) | 27648 | (AbstractC52073a.d.f208128f << 3), 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34744o.m103524v(text, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m103523u(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m103524v(String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103522t(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m103525w(final ReviewSummary reviewSummary, InterfaceC3048a interfaceC3048a, final int i14) {
        C18518c c18518c;
        int i15;
        ActivityDisclaimerDialogObject disclaimer;
        ActivityDisclaimerDialogObject.Trigger trigger;
        ActivityLinkDialogTrigger activityLinkDialogTrigger;
        ActivityLinkDialogTrigger.LinkGraphic linkGraphic;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1907497493);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(reviewSummary) ? 4 : 2) | i14 : i14;
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1907497493, i16, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.card.ActivityReviewSummary (ActivityCardContent.kt:131)");
            }
            interfaceC3048aMo12172C.mo12271u(614275924);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(614277785);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(614279127);
            if (m103526x(interfaceC53449i1)) {
                interfaceC3048aMo12172C.mo12271u(614281383);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: ij1.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C34744o.m103528z(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                m103500H(reviewSummary, (Function0) objMo12199O3, interfaceC3048aMo12172C, (i16 & 14) | 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3070c.c cVarM12806i = companion3.m12806i();
            Modifier modifierM6657c = FocusableKt.m6657c(C3144z.m13102a(C3519q2.m15206a(companion2, "ReviewSummary"), c3143y), false, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(914886146);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(reviewSummary);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: ij1.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34744o.m103493A(reviewSummary, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O4, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            List<EgdsStylizedText> listM81305a = reviewSummary != null ? reviewSummary.m81305a() : null;
            interfaceC3048aMo12172C.mo12271u(-1239903973);
            if (listM81305a != null) {
                for (EgdsStylizedText egdsStylizedText : listM81305a) {
                    String text = egdsStylizedText.getText();
                    AbstractC52073a.b bVar = new AbstractC52073a.b(C68038n.m213519a(egdsStylizedText.getWeight()), C68037m.m213518a(egdsStylizedText.getTheme()), 0, null, 12, null);
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ReviewScore");
                    interfaceC3048aMo12172C.mo12271u(1157934678);
                    Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O5 = new Function1() { // from class: ij1.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C34744o.m103494B((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18465v0.m46468a(text, bVar, C77028m.m241495c(modifierM15206a, (Function1) objMo12199O5), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                }
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion5 = Modifier.INSTANCE;
            C18518c c18518c2 = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7557A(companion5, c18518c2.m48516z4(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            Icon icon = (reviewSummary == null || (disclaimer = reviewSummary.getDisclaimer()) == null || (trigger = disclaimer.getTrigger()) == null || (activityLinkDialogTrigger = trigger.getActivityLinkDialogTrigger()) == null || (linkGraphic = activityLinkDialogTrigger.getLinkGraphic()) == null) ? null : linkGraphic.getIcon();
            interfaceC3048aMo12172C.mo12271u(-1239883610);
            if (icon != null) {
                int iM213517a = C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), icon.getToken());
                EnumC59867a enumC59867a = EnumC59867a.f237975f;
                int color = EnumC52075c.f208134e.getColor();
                Modifier modifierM15206a2 = C3519q2.m15206a(companion5, "ReviewIcon");
                interfaceC3048aMo12172C.mo12271u(-1239869596);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: ij1.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C34744o.m103495C(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                i15 = i17;
                c18518c = c18518c2;
                C18470y.m46500a(iM213517a, enumC59867a, C2258n.m8471d(modifierM15206a2, false, null, null, (Function0) objMo12199O6, 7, null), icon.getDescription(), Integer.valueOf(color), interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                c18518c = c18518c2;
                i15 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            final String reviewCount = reviewSummary != null ? reviewSummary.getReviewCount() : null;
            interfaceC3048aMo12172C.mo12271u(914932165);
            if (reviewCount != null) {
                Modifier modifierM6657c2 = FocusableKt.m6657c(C3144z.m13102a(C1998d1.m7352o(companion5, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i15), 0.0f, 0.0f, 13, null), c3143y), false, null, 3, null);
                interfaceC3048aMo12172C.mo12271u(-1239855725);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(reviewCount);
                Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O7 = new Function1() { // from class: ij1.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34744o.m103496D(reviewCount, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(reviewCount, new AbstractC52073a.a(null, null, 0, null, 15, null), C77028m.m241498f(modifierM6657c2, false, (Function1) objMo12199O7, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.a.f208125f << 3, 56);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34744o.m103497E(reviewSummary, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final boolean m103526x(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: y */
    public static final void m103527y(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: z */
    public static final Unit m103528z(InterfaceC53449i1 interfaceC53449i1) {
        m103527y(interfaceC53449i1, false);
        return Unit.f159932a;
    }
}
