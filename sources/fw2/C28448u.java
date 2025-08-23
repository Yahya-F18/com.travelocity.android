package fw2;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.widget.Toast;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import jw2.C38397x;
import k50.TripsUIClickstreamAnalytics;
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
import mb0.TripsUIItemCardCopyContextualContent;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qp0.Event;
import qp0.TripMessagePresented;
import rp0.TripMessageSelected;
import rz2.C66903q;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import t50.TripsUIButton;
import t50.TripsUIToast;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import za2.C86982b;

/* compiled from: ContextualCardCopyContent.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0005\u0010\u0004\u001a+\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lmb0/j;", "tripsUIItemCardCopyContextualContent", "", "h", "(Lmb0/j;Landroidx/compose/runtime/a;I)V", "p", "Landroidx/compose/ui/Modifier;", "modifier", "Lmb0/j$a;", "button", "Lmb0/j$b;", "buttonAction", "k", "(Landroidx/compose/ui/Modifier;Lmb0/j$a;Lmb0/j$b;Landroidx/compose/runtime/a;I)V", "Lk50/c;", "Lrp0/c;", "t", "(Lk50/c;)Lrp0/c;", "Lqp0/c;", "s", "(Lk50/c;)Lqp0/c;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fw2.u */
/* loaded from: classes2.dex */
public final class C28448u {

    /* compiled from: ContextualCardCopyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fw2.u$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItemCardCopyContextualContent f105512d;

        public a(TripsUIItemCardCopyContextualContent tripsUIItemCardCopyContextualContent) {
            this.f105512d = tripsUIItemCardCopyContextualContent;
        }

        /* renamed from: a */
        public final void m84783a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1781542088, i14, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.ContextualCardCopyContent.<anonymous> (ContextualCardCopyContent.kt:62)");
            }
            C28448u.m84778p(this.f105512d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m84783a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m84770h(@NotNull final TripsUIItemCardCopyContextualContent tripsUIItemCardCopyContextualContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripsUIItemCardCopyContextualContent, "tripsUIItemCardCopyContextualContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1264436857);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItemCardCopyContextualContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1264436857, i15, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.ContextualCardCopyContent (ContextualCardCopyContent.kt:48)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "ItemCardCopyContextualContentView"), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(633804388);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fw2.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28448u.m84771i((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-1781542088, true, new a(tripsUIItemCardCopyContextualContent), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272714f, null, null, EnumC68178c.f272727d, false, false, 76, null), C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fw2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28448u.m84772j(tripsUIItemCardCopyContextualContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m84771i(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m84772j(TripsUIItemCardCopyContextualContent tripsUIItemCardCopyContextualContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m84770h(tripsUIItemCardCopyContextualContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m84773k(final Modifier modifier, final TripsUIItemCardCopyContextualContent.Button button, final TripsUIItemCardCopyContextualContent.ButtonAction buttonAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2008279912);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(button) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(buttonAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2008279912, i15, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.CopyButton (ContextualCardCopyContent.kt:116)");
            }
            if (button == null || buttonAction == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fw2.q
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C28448u.m84777o(modifier, button, buttonAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            boolean z14 = !button.getTripsUIButton().getDisabled();
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(799839828);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                Object systemService = context.getSystemService("clipboard");
                Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                objMo12199O = (ClipboardManager) systemService;
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final ClipboardManager clipboardManager = (ClipboardManager) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(799846598);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(button);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: fw2.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28448u.m84774l(button, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifier, false, (Function1) objMo12199O2, 1, null);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340252f), null, button.getTripsUIButton().getPrimary(), false, z14, false, null, 106, null);
            interfaceC3048aMo12172C.mo12271u(799861538);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(buttonAction) | interfaceC3048aMo12172C.mo12203Q(clipboardManager) | interfaceC3048aMo12172C.mo12203Q(button) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                Function0 function0 = new Function0() { // from class: fw2.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28448u.m84775m(buttonAction, clipboardManager, button, context, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O3 = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O3, modifierM241498f, null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: fw2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28448u.m84776n(modifier, button, buttonAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m84774l(TripsUIItemCardCopyContextualContent.Button button, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = button.getTripsUIButton().getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m84775m(TripsUIItemCardCopyContextualContent.ButtonAction buttonAction, ClipboardManager clipboardManager, TripsUIItemCardCopyContextualContent.Button button, Context context, InterfaceC74590v interfaceC74590v) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics2;
        String copyText = buttonAction.getTripsUIItemCardCopyContextualContentAction().getCopyText();
        String text = buttonAction.getTripsUIItemCardCopyContextualContentAction().getToast().getTripsUIToast().getText();
        clipboardManager.setPrimaryClip(ClipData.newPlainText(text, copyText));
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics = button.getTripsUIButton().getClickstreamAnalytics();
        if (clickstreamAnalytics != null && (tripsUIClickstreamAnalytics2 = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null) {
            interfaceC74590v.track(m84782t(tripsUIClickstreamAnalytics2), tripsUIClickstreamAnalytics2.getPayload());
        }
        if (Build.VERSION.SDK_INT < 33) {
            Toast.makeText(context, text, 0).show();
            TripsUIToast.ClickstreamAnalytics clickstreamAnalytics2 = buttonAction.getTripsUIItemCardCopyContextualContentAction().getToast().getTripsUIToast().getClickstreamAnalytics();
            if (clickstreamAnalytics2 != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics2.getTripsUIClickstreamAnalytics()) != null) {
                interfaceC74590v.track(C38397x.m114863M(tripsUIClickstreamAnalytics), tripsUIClickstreamAnalytics.getPayload());
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m84776n(Modifier modifier, TripsUIItemCardCopyContextualContent.Button button, TripsUIItemCardCopyContextualContent.ButtonAction buttonAction, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m84773k(modifier, button, buttonAction, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m84777o(Modifier modifier, TripsUIItemCardCopyContextualContent.Button button, TripsUIItemCardCopyContextualContent.ButtonAction buttonAction, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m84773k(modifier, button, buttonAction, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m84778p(final TripsUIItemCardCopyContextualContent tripsUIItemCardCopyContextualContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-936901018);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItemCardCopyContextualContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-936901018, i15, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.ItemCardCopyContextualContentCardBody (ContextualCardCopyContent.kt:71)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            C68042r.m213549l(tracking, C86982b.m272981b(tripsUIItemCardCopyContextualContent.getImpressionAnalytics().getClientSideImpressionEventAnalytics(), vr0.f205001h));
            TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = tripsUIItemCardCopyContextualContent.getClickstreamAnalytics().getTripsUIClickstreamAnalytics();
            tracking.track(m84781s(tripsUIClickstreamAnalytics), tripsUIClickstreamAnalytics.getPayload());
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(modifierM7573h, c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48469t5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48469t5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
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
            C28410b1.m84689u(C3519q2.m15206a(companion, "HeadingIcon"), tripsUIItemCardCopyContextualContent.getIcon().getIconFragment(), interfaceC3048aMo12172C, 6);
            C28410b1.m84681m(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), tripsUIItemCardCopyContextualContent.getPrimary(), interfaceC3048aMo12172C, 0);
            m84773k(C3519q2.m15206a(companion, "CopyButton"), tripsUIItemCardCopyContextualContent.getButton(), tripsUIItemCardCopyContextualContent.getButtonAction(), interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fw2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28448u.m84779q(tripsUIItemCardCopyContextualContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m84779q(TripsUIItemCardCopyContextualContent tripsUIItemCardCopyContextualContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m84778p(tripsUIItemCardCopyContextualContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final TripMessagePresented m84781s(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new TripMessagePresented(new Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null), null, 2, null);
    }

    /* renamed from: t */
    public static final TripMessageSelected m84782t(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new TripMessageSelected(new rp0.Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null), null, 2, null);
    }
}
