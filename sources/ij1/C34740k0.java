package ij1;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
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
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import fj1.LeadTicketPrice;
import ge.EgdsActionDialog;
import ge.EgdsButton;
import ge.EgdsPlainText;
import ge.EgdsPriceLockup;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33520k;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p707wk.ActivityDisclaimerDialogObject;
import p707wk.ActivityGraphicDialogTrigger;
import p707wk.ActivityTile;
import pc3.EnumC59867a;
import re.EgdsStylizedTextFragment;
import rz2.C66903q;
import s72.C68036l;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;

/* compiled from: ActivitySlimCardPriceDetail.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000b\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u000e\u0010\u0004\u001a#\u0010\u0010\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014²\u0006\u000e\u0010\u0013\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "freeCancellation", "", "o", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lfj1/l;", "leadTicketPrice", "y", "(Lfj1/l;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function0;", "onDismiss", "m", "(Lfj1/l;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "lockupPrice", "r", "Lwk/p8$h;", "u", "(Lfj1/l;Lwk/p8$h;Landroidx/compose/runtime/a;I)V", "", "showPriceDialog", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ij1.k0 */
/* loaded from: classes18.dex */
public final class C34740k0 {

    /* compiled from: ActivitySlimCardPriceDetail.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.card.ActivitySlimCardPriceDetailKt$ShowPriceInfoDialog$1$1", m123675f = "ActivitySlimCardPriceDetail.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ij1.k0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f132081d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f132082e;

        /* renamed from: f */
        public final /* synthetic */ ActivityDisclaimerDialogObject f132083f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, ActivityDisclaimerDialogObject activityDisclaimerDialogObject, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f132082e = interfaceC74590v;
            this.f132083f = activityDisclaimerDialogObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f132082e, this.f132083f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ActivityDisclaimerDialogObject.Trigger trigger;
            ActivityGraphicDialogTrigger activityGraphicDialogTrigger;
            ActivityGraphicDialogTrigger.Analytics analytics;
            C23268a.m68194g();
            if (this.f132081d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f132082e;
            ActivityDisclaimerDialogObject activityDisclaimerDialogObject = this.f132083f;
            C68042r.m213549l(interfaceC74590v, (activityDisclaimerDialogObject == null || (trigger = activityDisclaimerDialogObject.getTrigger()) == null || (activityGraphicDialogTrigger = trigger.getActivityGraphicDialogTrigger()) == null || (analytics = activityGraphicDialogTrigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m103462A(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m103463B(LeadTicketPrice leadTicketPrice, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103491y(leadTicketPrice, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final boolean m103464C(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: D */
    public static final void m103465D(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: E */
    public static final Unit m103466E(InterfaceC53449i1 interfaceC53449i1) {
        m103465D(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m103479m(final LeadTicketPrice leadTicketPrice, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        EgdsActionDialog egdsActionDialog;
        EgdsActionDialog.Footer footer;
        List<EgdsActionDialog.Button> listM87943a;
        EgdsActionDialog.Button button;
        EgdsButton egdsButton;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-381914491);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(leadTicketPrice) ? 4 : 2) | i14;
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
                C3049b.m12472S(-381914491, i16, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.card.ShowPriceInfoDialog (ActivitySlimCardPriceDetail.kt:107)");
            }
            ActivityDisclaimerDialogObject disclaimer = leadTicketPrice != null ? leadTicketPrice.getDisclaimer() : null;
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-125226812);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(disclaimer);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(tracking, disclaimer, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            List<ActivityDisclaimerDialogObject.Content> listM252052a = disclaimer != null ? disclaimer.m252052a() : null;
            ActivityDisclaimerDialogObject.Dialog dialog = disclaimer != null ? disclaimer.getDialog() : null;
            String primary = (dialog == null || (egdsActionDialog = dialog.getEgdsActionDialog()) == null || (footer = egdsActionDialog.getFooter()) == null || (listM87943a = footer.m87943a()) == null || (button = (EgdsActionDialog.Button) CollectionsKt.m123365x0(listM87943a, 0)) == null || (egdsButton = button.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
            if (primary == null) {
                primary = "";
            }
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {new EGDSDialogButtonAttributes(primary, false, onDismiss, 2, null)};
            if (listM252052a != null) {
                Iterator<T> it = listM252052a.iterator();
                while (it.hasNext()) {
                    EgdsPlainText egdsPlainText = ((ActivityDisclaimerDialogObject.Content) it.next()).getEgdsPlainText();
                    String text = egdsPlainText != null ? egdsPlainText.getText() : null;
                    interfaceC3048aMo12172C.mo12271u(-125208946);
                    if (text == null) {
                        interfaceC3048a2 = interfaceC3048aMo12172C;
                    } else {
                        interfaceC3048a2 = interfaceC3048aMo12172C;
                        C18450q.m46268e(text, EnumC46643c.f187443d, (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, 1), onDismiss, interfaceC3048a2, (EGDSDialogButtonAttributes.f187439d << 6) | 48 | ((i16 << 6) & 7168));
                    }
                    interfaceC3048a2.mo12262r();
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34740k0.m103480n(leadTicketPrice, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m103480n(LeadTicketPrice leadTicketPrice, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103479m(leadTicketPrice, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m103481o(@NotNull final String freeCancellation, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(freeCancellation, "freeCancellation");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1559150161);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(freeCancellation) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1559150161, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.card.SlimCardFreeCancellation (ActivitySlimCardPriceDetail.kt:47)");
            }
            interfaceC3048aMo12172C.mo12271u(-1111965183);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC52073a.b bVar = new AbstractC52073a.b(null, EnumC52075c.f208136g, 0, null, 13, null);
            Modifier modifierM6657c = FocusableKt.m6657c(C3144z.m13102a(Modifier.INSTANCE, (C3143y) objMo12199O), false, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(-1111956051);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ij1.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34740k0.m103482p(freeCancellation, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(freeCancellation, bVar, C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O2, 1, null), 0, 0, null, interfaceC3048aMo12172C, i16 | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij1.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34740k0.m103483q(freeCancellation, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m103482p(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m103483q(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103481o(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m103484r(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1084738957);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1084738957, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.card.SlimCardLockUpPrice (ActivitySlimCardPriceDetail.kt:141)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "SlimCardLockupPrice");
            interfaceC3048aMo12172C.mo12271u(99230352);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ij1.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34740k0.m103485s((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str == null ? "" : str, new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null), C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij1.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34740k0.m103486t(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m103485s(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m103486t(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103484r(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m103487u(final LeadTicketPrice leadTicketPrice, final ActivityTile.Features features, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<String> listM88148g;
        ActivityTile.FreeCancellationFeature freeCancellationFeature;
        EgdsStylizedTextFragment egdsStylizedTextFragment;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-26049555);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(leadTicketPrice) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(features) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-26049555, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.card.SlimCardPriceDetail (ActivitySlimCardPriceDetail.kt:157)");
            }
            final EgdsPriceLockup priceLockup = leadTicketPrice != null ? leadTicketPrice.getPriceLockup() : null;
            interfaceC3048aMo12172C.mo12271u(1972232098);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "SlimCardPrice");
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12807j = companion3.m12807j();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12807j, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            String text = (features == null || (freeCancellationFeature = features.getFreeCancellationFeature()) == null || (egdsStylizedTextFragment = freeCancellationFeature.getEgdsStylizedTextFragment()) == null) ? null : egdsStylizedTextFragment.getText();
            Modifier modifierM6657c = FocusableKt.m6657c(C3144z.m13102a(companion2, c3143y), false, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(385733220);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(priceLockup);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ij1.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34740k0.m103488v(priceLockup, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            String str = text;
            Modifier modifierM241498f = C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O2, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion3.m12806i(), interfaceC3048aMo12172C, 48);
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
            m103491y(leadTicketPrice, interfaceC3048aMo12172C, i15 & 14);
            m103484r(priceLockup != null ? priceLockup.getLockupPrice() : null, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            final String str2 = (priceLockup == null || (listM88148g = priceLockup.m88148g()) == null) ? null : (String) CollectionsKt.m123365x0(listM88148g, 0);
            interfaceC3048aMo12172C.mo12271u(385746397);
            if (str2 != null) {
                Modifier modifierM6657c2 = FocusableKt.m6657c(C3144z.m13102a(companion2, c3143y), false, null, 3, null);
                interfaceC3048aMo12172C.mo12271u(-1478813907);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(str2);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: ij1.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34740k0.m103489w(str2, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(str2, new AbstractC52073a.a(null, null, 0, null, 15, null), C77028m.m241498f(modifierM6657c2, false, (Function1) objMo12199O3, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.a.f208125f << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            m103481o(str == null ? "" : str, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij1.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34740k0.m103490x(leadTicketPrice, features, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m103488v(EgdsPriceLockup egdsPriceLockup, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityPrice = egdsPriceLockup != null ? egdsPriceLockup.getAccessibilityPrice() : null;
        if (accessibilityPrice == null) {
            accessibilityPrice = "";
        }
        C77035t.m241632d0(semantics, accessibilityPrice);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m103489w(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m103490x(LeadTicketPrice leadTicketPrice, ActivityTile.Features features, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103487u(leadTicketPrice, features, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m103491y(final LeadTicketPrice leadTicketPrice, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ActivityDisclaimerDialogObject.Trigger trigger;
        ActivityGraphicDialogTrigger activityGraphicDialogTrigger;
        ActivityGraphicDialogTrigger.Graphic graphic;
        EgdsPriceLockup priceLockup;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-610348748);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(leadTicketPrice) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-610348748, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.card.SlimCardStrikeThroughPrice (ActivitySlimCardPriceDetail.kt:63)");
            }
            interfaceC3048aMo12172C.mo12271u(1464403181);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            Icon icon = null;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1464404543);
            if (m103464C(interfaceC53449i1)) {
                interfaceC3048aMo12172C.mo12271u(1464407782);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: ij1.y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C34740k0.m103466E(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m103479m(leadTicketPrice, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i15 & 14) | 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "SlimCardStrikeThroughPrice");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            String strikeThroughPrice = (leadTicketPrice == null || (priceLockup = leadTicketPrice.getPriceLockup()) == null) ? null : priceLockup.getStrikeThroughPrice();
            interfaceC3048aMo12172C.mo12271u(-55767345);
            if (strikeThroughPrice != null && !StringsKt.m130339n0(strikeThroughPrice)) {
                ActivityDisclaimerDialogObject disclaimer = leadTicketPrice.getDisclaimer();
                if (disclaimer != null && (trigger = disclaimer.getTrigger()) != null && (activityGraphicDialogTrigger = trigger.getActivityGraphicDialogTrigger()) != null && (graphic = activityGraphicDialogTrigger.getGraphic()) != null) {
                    icon = graphic.getIcon();
                }
                if (icon != null) {
                    int iM213517a = C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), icon.getToken());
                    EnumC59867a enumC59867a = EnumC59867a.f237975f;
                    int color = EnumC52075c.f208134e.getColor();
                    Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "InfoIcon");
                    interfaceC3048aMo12172C.mo12271u(152301887);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: ij1.b0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C34740k0.m103492z(interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18470y.m46500a(iM213517a, enumC59867a, C2258n.m8471d(modifierM15206a2, false, null, null, (Function0) objMo12199O3, 7, null), icon.getDescription(), Integer.valueOf(color), interfaceC3048aMo12172C, 48, 0);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48517z5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-55736052);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: ij1.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34740k0.m103462A((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(companion2, (Function1) objMo12199O4);
            if (strikeThroughPrice == null) {
                strikeThroughPrice = "";
            }
            C18465v0.m46468a(strikeThroughPrice, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, C33520k.INSTANCE.m99539b(), 6, null), modifierM241495c, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48517z5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34740k0.m103463B(leadTicketPrice, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m103492z(InterfaceC53449i1 interfaceC53449i1) {
        m103465D(interfaceC53449i1, true);
        return Unit.f159932a;
    }
}
