package kotlin;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2724d;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18435i0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsButton;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliateVideoUploadButton;
import p378kc.AffiliateVideoUploadDialog;
import p378kc.AffiliatesCloseAction;
import p378kc.AffiliatesShowDialogAction;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesText;
import p378kc.AffiliatesVideoUploadHomeScreenFragment;
import p607t1.C71323b;
import p607t1.C71327f;
import p658v0.C76975c;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import vq1.C78226i;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xc3.EnumC82459c;
import xc3.EnumC82460d;

/* compiled from: AffiliatesUploadVideoRequirementsSection.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\n\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\f\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0011\u001a\u00020\u00032\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a/\u0010\u0017\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lkc/yv$j;", "videoRequirementsButton", "Lkotlin/Function0;", "", "makeSheetVisible", "j", "(Lkc/yv$j;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lkc/yv$k;", "videoRequirementsDialog", "onDismiss", "n", "(Lkc/yv$k;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "(Lkc/yv$k;Landroidx/compose/runtime/a;I)V", "", "Lkc/s0$a;", "dialogContent", "t", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lkc/s0$b;", "dialogButton", "Ltz2/v;", "tracking", "q", "(Lkc/s0$b;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rj1.s2 */
/* loaded from: classes18.dex */
public final class C65579s2 {

    /* compiled from: AffiliatesUploadVideoRequirementsSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj1.s2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliateVideoUploadDialog.PrimaryButton f262725d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f262726e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f262727f;

        public a(AffiliateVideoUploadDialog.PrimaryButton primaryButton, InterfaceC74590v interfaceC74590v, Function0<Unit> function0) {
            this.f262725d = primaryButton;
            this.f262726e = interfaceC74590v;
            this.f262727f = function0;
        }

        /* renamed from: a */
        public final void m205144a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1247220909, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliatesUploadVideoRequirementsDialog.<anonymous> (AffiliatesUploadVideoRequirementsSection.kt:81)");
            }
            C65579s2.m205137q(this.f262725d, this.f262726e, this.f262727f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m205144a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesUploadVideoRequirementsSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj1.s2$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesVideoUploadHomeScreenFragment.VideoRequirementsDialog f262728d;

        public b(AffiliatesVideoUploadHomeScreenFragment.VideoRequirementsDialog videoRequirementsDialog) {
            this.f262728d = videoRequirementsDialog;
        }

        /* renamed from: a */
        public final void m205145a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1377085487, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliatesUploadVideoRequirementsDialog.<anonymous> (AffiliatesUploadVideoRequirementsSection.kt:77)");
            }
            C65579s2.m205142v(this.f262728d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m205145a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesUploadVideoRequirementsSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj1.s2$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AffiliateVideoUploadDialog.Content> f262729d;

        public c(List<AffiliateVideoUploadDialog.Content> list) {
            this.f262729d = list;
        }

        /* renamed from: a */
        public final void m205146a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-705465872, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliatesUploadVideoRequirementsDialog.<anonymous> (AffiliatesUploadVideoRequirementsSection.kt:78)");
            }
            C65579s2.m205140t(this.f262729d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m205146a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final void m205130j(final AffiliatesVideoUploadHomeScreenFragment.VideoRequirementsButton videoRequirementsButton, @NotNull final Function0<Unit> makeSheetVisible, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliateVideoUploadButton affiliateVideoUploadButton;
        AffiliateVideoUploadButton.Button button;
        Intrinsics.checkNotNullParameter(makeSheetVisible, "makeSheetVisible");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-320199919);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(videoRequirementsButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(makeSheetVisible) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-320199919, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliatesUploadVideoRequirementsButton (AffiliatesUploadVideoRequirementsSection.kt:41)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            EgdsButton egdsButton = (videoRequirementsButton == null || (affiliateVideoUploadButton = videoRequirementsButton.getAffiliateVideoUploadButton()) == null || (button = affiliateVideoUploadButton.getButton()) == null) ? null : button.getEgdsButton();
            if (egdsButton != null) {
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "uploadVideoMoreInfoTrigger");
                interfaceC3048aMo12172C.mo12271u(1658357057);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = new Function0() { // from class: rj1.l2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C65579s2.m205131k();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM245677h = C78226i.m245677h(modifierM15206a, "", false, true, (Function0) objMo12199O, 2, null);
                int i16 = i15;
                EnumC82460d enumC82460d = EnumC82460d.f340391e;
                String primary = egdsButton.getPrimary();
                if (primary == null) {
                    primary = "";
                }
                EnumC82459c enumC82459c = EnumC82459c.f340384e;
                interfaceC3048aMo12172C.mo12271u(1658363734);
                boolean zMo12203Q = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(videoRequirementsButton) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: rj1.m2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C65579s2.m205132l(makeSheetVisible, videoRequirementsButton, interfaceC74590vM234673a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18435i0.m46004a(modifierM245677h, primary, null, enumC82460d, enumC82459c, false, (Function0) objMo12199O2, interfaceC3048aMo12172C, 27648, 36);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.n2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65579s2.m205133m(videoRequirementsButton, makeSheetVisible, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m205131k() {
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m205132l(Function0 function0, AffiliatesVideoUploadHomeScreenFragment.VideoRequirementsButton videoRequirementsButton, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        AffiliatesShowDialogAction affiliatesShowDialogAction = videoRequirementsButton.getAffiliateVideoUploadButton().getAction().getAffiliatesShowDialogAction();
        if (affiliatesShowDialogAction != null) {
            C75879b.m237863x(interfaceC74590v, affiliatesShowDialogAction);
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m205133m(AffiliatesVideoUploadHomeScreenFragment.VideoRequirementsButton videoRequirementsButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205130j(videoRequirementsButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m205134n(final AffiliatesVideoUploadHomeScreenFragment.VideoRequirementsDialog videoRequirementsDialog, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliateVideoUploadDialog affiliateVideoUploadDialog;
        AffiliateVideoUploadDialog affiliateVideoUploadDialog2;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-492787611);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(videoRequirementsDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-492787611, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliatesUploadVideoRequirementsDialog (AffiliatesUploadVideoRequirementsSection.kt:71)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            AffiliateVideoUploadDialog.PrimaryButton primaryButton = null;
            List<AffiliateVideoUploadDialog.Content> listM119225a = (videoRequirementsDialog == null || (affiliateVideoUploadDialog2 = videoRequirementsDialog.getAffiliateVideoUploadDialog()) == null) ? null : affiliateVideoUploadDialog2.m119225a();
            if (videoRequirementsDialog != null && (affiliateVideoUploadDialog = videoRequirementsDialog.getAffiliateVideoUploadDialog()) != null) {
                primaryButton = affiliateVideoUploadDialog.getPrimaryButton();
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "uploadVideoMoreInfoDialog");
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(C71327f.m223050a(C18515R.dimen.dialog__corner_radius, interfaceC3048aMo12172C, 0));
            long jM223039a = C71323b.m223039a(C18515R.color.view__primary__background_color, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(1395682168);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rj1.j2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65579s2.m205135o(onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2724d.m10749a((Function0) objMo12199O, C76975c.m241308e(1247220909, true, new a(primaryButton, interfaceC74590vM234673a, onDismiss), interfaceC3048aMo12172C, 54), modifierM15206a, C76975c.m241308e(1377085487, true, new b(videoRequirementsDialog), interfaceC3048aMo12172C, 54), C76975c.m241308e(-705465872, true, new c(listM119225a), interfaceC3048aMo12172C, 54), roundedCornerShapeM8720d, jM223039a, 0L, null, interfaceC3048aMo12172C, 28080, 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.k2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65579s2.m205136p(videoRequirementsDialog, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m205135o(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m205136p(AffiliatesVideoUploadHomeScreenFragment.VideoRequirementsDialog videoRequirementsDialog, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205134n(videoRequirementsDialog, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m205137q(final AffiliateVideoUploadDialog.PrimaryButton primaryButton, @NotNull final InterfaceC74590v tracking, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliateVideoUploadButton affiliateVideoUploadButton;
        AffiliateVideoUploadButton.Button button;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1767566320);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(primaryButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1767566320, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.VideoRequirementsAlertDialogButton (AffiliatesUploadVideoRequirementsSection.kt:127)");
            }
            EgdsButton egdsButton = (primaryButton == null || (affiliateVideoUploadButton = primaryButton.getAffiliateVideoUploadButton()) == null || (button = affiliateVideoUploadButton.getButton()) == null) ? null : button.getEgdsButton();
            if (egdsButton != null) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "uploadVideoVideoRequirementsDialogButton");
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null), null, egdsButton.getPrimary(), false, false, false, null, 122, null);
                interfaceC3048aMo12172C.mo12271u(285491996);
                boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(primaryButton) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: rj1.o2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C65579s2.m205138r(onDismiss, primaryButton, tracking);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C65507d0.m204910b0(modifierM15206a, eGDSButtonAttributes, (Function0) objMo12199O, interfaceC3048aMo12172C, 6, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.p2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65579s2.m205139s(primaryButton, tracking, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m205138r(Function0 function0, AffiliateVideoUploadDialog.PrimaryButton primaryButton, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        AffiliatesCloseAction affiliatesCloseAction = primaryButton.getAffiliateVideoUploadButton().getAction().getAffiliatesCloseAction();
        if (affiliatesCloseAction != null) {
            C75879b.m237860w(interfaceC74590v, affiliatesCloseAction);
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m205139s(AffiliateVideoUploadDialog.PrimaryButton primaryButton, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205137q(primaryButton, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m205140t(final List<AffiliateVideoUploadDialog.Content> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1465084774);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1465084774, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.VideoRequirementsAlertDialogContent (AffiliatesUploadVideoRequirementsSection.kt:104)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(2070426619);
            if (list != null) {
                List<AffiliateVideoUploadDialog.Content> list2 = list;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    List<AffiliatesSpannableText.InlineContent> listM119443b = ((AffiliateVideoUploadDialog.Content) it.next()).getAffiliatesSpannableText().m119443b();
                    interfaceC3048aMo12172C.mo12271u(2070430360);
                    List<AffiliatesSpannableText.InlineContent> list3 = listM119443b;
                    ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list3, 10));
                    Iterator<T> it4 = list3.iterator();
                    while (it4.hasNext()) {
                        AffiliatesText affiliatesText = ((AffiliatesSpannableText.InlineContent) it4.next()).getAffiliatesText();
                        Unit unit = null;
                        String text = affiliatesText != null ? affiliatesText.getText() : null;
                        interfaceC3048aMo12172C.mo12271u(2070433787);
                        if (text != null) {
                            C18465v0.m46468a(text, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "uploadVideoVideoRequirementsDialogText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                            unit = Unit.f159932a;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        arrayList2.add(unit);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    arrayList.add(arrayList2);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.r2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65579s2.m205141u(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m205141u(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205140t(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m205142v(final AffiliatesVideoUploadHomeScreenFragment.VideoRequirementsDialog videoRequirementsDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliateVideoUploadDialog affiliateVideoUploadDialog;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(716701566);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(videoRequirementsDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(716701566, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.VideoRequirementsAlertDialogTitle (AffiliatesUploadVideoRequirementsSection.kt:91)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "uploadVideoMoreInfoDialogTitle");
            String title = (videoRequirementsDialog == null || (affiliateVideoUploadDialog = videoRequirementsDialog.getAffiliateVideoUploadDialog()) == null) ? null : affiliateVideoUploadDialog.getTitle();
            if (title == null) {
                title = "";
            }
            C18465v0.m46468a(title, new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null), modifierM15206a, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.e.f208129f << 3) | 384, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.q2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65579s2.m205143w(videoRequirementsDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m205143w(AffiliatesVideoUploadHomeScreenFragment.VideoRequirementsDialog videoRequirementsDialog, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205142v(videoRequirementsDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
