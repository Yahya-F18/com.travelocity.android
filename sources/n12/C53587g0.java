package n12;

import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6422c;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18429g;
import com.expediagroup.egds.components.core.composables.C18441l0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import db3.C21571b;
import db3.C21585p;
import gb3.C29275d;
import ke.ClientSideAnalytics;
import kotlin.C38614f;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m12.C45928f;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import n12.C53587g0;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import o12.SpannableText;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62203e;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xa3.C81911b;
import za3.C87006f;

/* compiled from: SweepstakesDashboard.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u001aV\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00030\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001aP\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00030\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0018\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a)\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a)\u0010 \u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001a2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0003¢\u0006\u0004\b \u0010\u001e\u001a\u0017\u0010\"\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010%\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0007H\u0003¢\u0006\u0004\b%\u0010#\u001a-\u0010'\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020&2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010+\u001a\u00020\u00032\u0006\u0010*\u001a\u00020)H\u0003¢\u0006\u0004\b+\u0010,\u001a\u0017\u0010.\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0007H\u0003¢\u0006\u0004\b.\u0010#\u001a-\u00102\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u00101\u001a\u000200H\u0003¢\u0006\u0004\b2\u00103\u001a!\u00106\u001a\u00020\u00032\b\u00105\u001a\u0004\u0018\u0001042\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b6\u00107\u001a%\u0010<\u001a\u00020\u00032\f\u0010:\u001a\b\u0012\u0004\u0012\u000209082\u0006\u0010;\u001a\u00020\u0007H\u0003¢\u0006\u0004\b<\u0010=\u001a\u0017\u0010?\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\u0007H\u0003¢\u0006\u0004\b?\u0010#\u001a1\u0010@\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00072\b\u00105\u001a\u0004\u0018\u0001042\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b@\u0010A¨\u0006B"}, m122960d2 = {"Ln12/h;", "data", "Lkotlin/Function0;", "", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "sweepstakesStartAction", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "shareText", "sweepstakesShareAction", "Z", "(Ln12/h;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ln12/a;", "dashboardDetailSection", "shareAction", "startAction", "Ltz2/v;", "tracking", "z", "(Ln12/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Lo12/b;", "footer", "F", "(Lo12/b;Landroidx/compose/runtime/a;I)V", "Ln12/e;", "it", "action", "d0", "(Ln12/e;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "onClick", "g0", "entriesHeading", "D", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "description", "x", "Ln12/b;", "H", "(Ln12/b;Lkotlin/jvm/functions/Function0;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Ln12/c;", "progressBar", "P", "(Ln12/c;Landroidx/compose/runtime/a;I)V", "heading", "N", "toolbarText", "Landroidx/compose/ui/Modifier;", "modifier", "b0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Ln12/h0;", "sponsorAction", "R", "(Ln12/h0;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Ln0/i1;", "", "webviewDialogState", "linkUrl", "K", "(Ln0/i1;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "sponsorImageUrl", "U", "X", "(Ljava/lang/String;Ljava/lang/String;Ln12/h0;Ltz2/v;Landroidx/compose/runtime/a;I)V", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n12.g0 */
/* loaded from: classes19.dex */
public final class C53587g0 {

    /* compiled from: SweepstakesDashboard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: n12.g0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DashboardImageSection f214640d;

        public a(DashboardImageSection dashboardImageSection) {
            this.f214640d = dashboardImageSection;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m168021h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241675z(semantics);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m168022g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-915536272, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.ImageSection.<anonymous>.<anonymous> (SweepstakesDashboard.kt:285)");
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(this.f214640d.getBackgroundImageUrl(), false, null, false, 14, null);
            AbstractC62205g.FillMaxWidth fillMaxWidth = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
            EnumC62199a enumC62199a = EnumC62199a.f247576m;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1008725969);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: n12.f0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C53587g0.a.m168021h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18399a0.m45666b(remote, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), null, fillMaxWidth, enumC62199a, null, null, 0, false, null, null, null, null, interfaceC3048a, 24576, 0, 8164);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m168022g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SweepstakesDashboard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n12.g0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DashboardImageSection f214641d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f214642e;

        public b(DashboardImageSection dashboardImageSection, InterfaceC74590v interfaceC74590v) {
            this.f214641d = dashboardImageSection;
            this.f214642e = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m168023a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1316829316, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.ImageSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SweepstakesDashboard.kt:313)");
            }
            C53587g0.m167976X(this.f214641d.getSponsorImageUrl(), this.f214641d.getHeading(), this.f214641d.getSponsorAction(), this.f214642e, interfaceC3048a, 0);
            C53587g0.m167968P(this.f214641d.getProgressBar(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m168023a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SweepstakesDashboard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: n12.g0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SweepstakesDashboardData f214643d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f214644e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f214645f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f214646g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f214647h;

        /* JADX WARN: Multi-variable type inference failed */
        public c(SweepstakesDashboardData sweepstakesDashboardData, Function0<Unit> function0, InterfaceC74590v interfaceC74590v, Function1<? super String, Unit> function1, Function0<Unit> function02) {
            this.f214643d = sweepstakesDashboardData;
            this.f214644e = function0;
            this.f214645f = interfaceC74590v;
            this.f214646g = function1;
            this.f214647h = function02;
        }

        /* renamed from: a */
        public final void m168024a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1506728211, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.SweepstakesDashboard.<anonymous> (SweepstakesDashboard.kt:90)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7424e = c2008g.m7424e();
            SweepstakesDashboardData sweepstakesDashboardData = this.f214643d;
            Function0<Unit> function0 = this.f214644e;
            InterfaceC74590v interfaceC74590v = this.f214645f;
            Function1<String, Unit> function1 = this.f214646g;
            Function0<Unit> function02 = this.f214647h;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7424e, companion2.m12808k(), interfaceC3048a, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C53587g0.m167960H(sweepstakesDashboardData.getImageSection(), function0, interfaceC74590v, interfaceC3048a, 0);
            C53587g0.m168019z(sweepstakesDashboardData.getDetailSection(), function1, function02, interfaceC74590v, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            C53587g0.m167958F(sweepstakesDashboardData.getFooter(), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m168024a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SweepstakesDashboard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n12.g0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SweepstakesAction f214648d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f214649e;

        public d(SweepstakesAction sweepstakesAction, Function0<Unit> function0) {
            this.f214648d = sweepstakesAction;
            this.f214649e = function0;
        }

        /* renamed from: a */
        public final void m168025a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(87879436, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.TriviaAction.<anonymous> (SweepstakesDashboard.kt:185)");
            }
            C53587g0.m167992g0(this.f214648d, this.f214649e, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m168025a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SweepstakesDashboard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n12.g0$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f214650a;

        static {
            int[] iArr = new int[EnumC53584f.values().length];
            try {
                iArr[EnumC53584f.f214629e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC53584f.f214630f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC53584f.f214631g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC53584f.f214632h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f214650a = iArr;
        }
    }

    /* renamed from: A */
    public static final Unit m167953A(SweepstakesAction sweepstakesAction, InterfaceC74590v interfaceC74590v, Function0 function0) {
        ClientSideAnalytics clickAnalytics = sweepstakesAction.getClickAnalytics();
        if (clickAnalytics != null) {
            C38614f.m115481a(clickAnalytics, interfaceC74590v);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m167954B(SweepstakesAction sweepstakesAction, InterfaceC74590v interfaceC74590v, Function1 function1) {
        if (sweepstakesAction.getShareText() != null) {
            ClientSideAnalytics clickAnalytics = sweepstakesAction.getClickAnalytics();
            if (clickAnalytics != null) {
                C38614f.m115481a(clickAnalytics, interfaceC74590v);
            }
            function1.invoke(sweepstakesAction.getShareText());
        }
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m167955C(DashboardDetailSection dashboardDetailSection, Function1 function1, Function0 function0, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168019z(dashboardDetailSection, function1, function0, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m167956D(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1053157586);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1053157586, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.EntriesHeading (SweepstakesDashboard.kt:246)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18465v0.m46468a(str, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(C1998d1.m7350m(C1998d1.m7352o(companion, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 5, null), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), "ENTRIES_HEADING"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.d.f208128f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n12.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53587g0.m167957E(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m167957E(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167956D(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m167958F(final SpannableText spannableText, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(947637147);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(spannableText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(947637147, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.Footer (SweepstakesDashboard.kt:150)");
            }
            if (spannableText != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C18409b0.m45711a(new AbstractC72106j.a(C45928f.m144646m(spannableText, interfaceC3048aMo12172C, i15 & 14), 0, EnumC72105i.f289075f, false, (CharSequence) null, 26, (DefaultConstructorMarker) null), C3519q2.m15206a(C1998d1.m7352o(C1998d1.m7350m(companion, c18518c.m48493w5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48501x5(interfaceC3048aMo12172C, i16), 5, null), "FOOTER"), null, false, interfaceC3048aMo12172C, AbstractC72106j.a.f289092m, 12);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n12.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53587g0.m167959G(spannableText, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m167959G(SpannableText spannableText, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167958F(spannableText, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m167960H(final DashboardImageSection dashboardImageSection, final Function0<Unit> function0, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1783488510);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dashboardImageSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1783488510, i16, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.ImageSection (SweepstakesDashboard.kt:277)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7574i = C2043r1.m7574i(companion, C42759h.m134762p(c18518c.m48287W4(interfaceC3048aMo12172C, i17) + c18518c.m48215N4(interfaceC3048aMo12172C, i17)));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C81911b.m259384a(AbstractC6422c.c.f33429a, null, C76975c.m241308e(-915536272, true, new a(dashboardImageSection), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, AbstractC6422c.c.f33430b | 384, 2);
            Modifier modifierM7352o = C1998d1.m7352o(C1998d1.m7350m(C2043r1.m7571f(companion, 0.0f, 1, null), c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, 2, null), 0.0f, c18518c.m48477u5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 5, null);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            String toolbarText = dashboardImageSection.getToolbarText();
            interfaceC3048aMo12172C.mo12271u(-1008714542);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(dashboardImageSection) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | ((i16 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: n12.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53587g0.m167961I(dashboardImageSection, interfaceC74590v, function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m167982b0(toolbarText, (Function0) objMo12199O, c2024l.mo7508d(companion, companion2.m12812o()), interfaceC3048aMo12172C, 0);
            Modifier modifierMo7508d = c2024l.mo7508d(C2043r1.m7561E(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i17), 5, null), null, false, 3, null), companion2.m12799b());
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C53482q.m167585a(C21585p.m63423d().m167645d(C21571b.m63344a(interfaceC3048aMo12172C, 0)), C76975c.m241308e(-1316829316, true, new b(dashboardImageSection, interfaceC74590v), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n12.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53587g0.m167962J(dashboardImageSection, function0, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m167961I(DashboardImageSection dashboardImageSection, InterfaceC74590v interfaceC74590v, Function0 function0) {
        ClientSideAnalytics clickCloseAnalytics = dashboardImageSection.getClickCloseAnalytics();
        if (clickCloseAnalytics != null) {
            C38614f.m115481a(clickCloseAnalytics, interfaceC74590v);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m167962J(DashboardImageSection dashboardImageSection, Function0 function0, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167960H(dashboardImageSection, function0, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m167963K(final InterfaceC53449i1<Boolean> interfaceC53449i1, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1235739749);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1235739749, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.OpenLinkInWebview (SweepstakesDashboard.kt:403)");
            }
            boolean zBooleanValue = interfaceC53449i1.getValue().booleanValue();
            interfaceC3048aMo12172C.mo12271u(-1944219914);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: n12.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53587g0.m167964L(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C45928f.m144643j((Function0) objMo12199O, zBooleanValue, str, interfaceC3048aMo12172C, (i15 << 3) & 896);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n12.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53587g0.m167965M(interfaceC53449i1, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m167964L(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m167965M(InterfaceC53449i1 interfaceC53449i1, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167963K(interfaceC53449i1, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m167966N(String str, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2032165453);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2032165453, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.PageHeading (SweepstakesDashboard.kt:339)");
            }
            str2 = str;
            C18400a1.m45686b(str2, AbstractC52077e.f.f208203b, C3519q2.m15206a(Modifier.INSTANCE, "PAGE_HEADING"), null, false, null, null, 0, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52077e.f.f208212k << 3), 248);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n12.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53587g0.m167967O(str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m167967O(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m167966N(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m167968P(final DashboardProgressBarData dashboardProgressBarData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(920794085);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(dashboardProgressBarData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(920794085, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.ProgressBarRow (SweepstakesDashboard.kt:327)");
            }
            C18441l0.m46064a(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "PROGRESS_BAR"), dashboardProgressBarData.getLabel(), dashboardProgressBarData.getValue(), dashboardProgressBarData.getProgress(), null, null, interfaceC3048aMo12172C, 0, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n12.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53587g0.m167969Q(dashboardProgressBarData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m167969Q(DashboardProgressBarData dashboardProgressBarData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167968P(dashboardProgressBarData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m167970R(final SweepstakesSponsorAction sweepstakesSponsorAction, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(791312725);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(sweepstakesSponsorAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(791312725, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.SponsorAction (SweepstakesDashboard.kt:367)");
            }
            if (sweepstakesSponsorAction != null) {
                interfaceC3048aMo12172C.mo12271u(1626319807);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(1626323334);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(sweepstakesSponsorAction) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: n12.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C53587g0.m167971S(sweepstakesSponsorAction, tracking, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8471d(companion2, false, null, null, (Function0) objMo12199O2, 7, null), "SPONSOR_ACTION");
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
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
                C18465v0.m46468a(sweepstakesSponsorAction.getText(), new AbstractC52073a.b(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 60);
                C18470y.m46503d(sweepstakesSponsorAction.getIconRes(), EnumC59867a.f237976g, null, null, C18516a.f60310a.m48087zg(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, 48, 12);
                interfaceC3048aMo12172C.mo12244l();
                m167963K(interfaceC53449i1, sweepstakesSponsorAction.getLinkUrl(), interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n12.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53587g0.m167972T(sweepstakesSponsorAction, tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m167971S(SweepstakesSponsorAction sweepstakesSponsorAction, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
        ClientSideAnalytics analytics = sweepstakesSponsorAction.getAnalytics();
        if (analytics != null) {
            C38614f.m115481a(analytics, interfaceC74590v);
        }
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m167972T(SweepstakesSponsorAction sweepstakesSponsorAction, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167970R(sweepstakesSponsorAction, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m167973U(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(440782525);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(440782525, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.SponsorImage (SweepstakesDashboard.kt:415)");
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(str, false, null, false, 14, null);
            EnumC62199a enumC62199a = EnumC62199a.f247572i;
            EGDSImageRoundCorner eGDSImageRoundCorner = new EGDSImageRoundCorner(EnumC62203e.f247606g, null, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            AbstractC62205g.SizeValue sizeValue = new AbstractC62205g.SizeValue(c18518c.m48468t4(interfaceC3048aMo12172C, i16), c18518c.m48468t4(interfaceC3048aMo12172C, i16), null);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-2141460024);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: n12.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C53587g0.m167974V((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), null, sizeValue, enumC62199a, eGDSImageRoundCorner, null, 0, false, null, null, null, null, interfaceC3048a2, 221184, 0, 8132);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n12.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53587g0.m167975W(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m167974V(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m167975W(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167973U(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final void m167976X(final String str, final String str2, final SweepstakesSponsorAction sweepstakesSponsorAction, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1612582435);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(sweepstakesSponsorAction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1612582435, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.SponsorImageAndHeading (SweepstakesDashboard.kt:434)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12809l = companion2.m12809l();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12809l, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            m167973U(str, interfaceC3048aMo12172C, i15 & 14);
            Modifier modifierM7352o2 = C1998d1.m7352o(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i16)), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m167966N(str2, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            m167970R(sweepstakesSponsorAction, interfaceC74590v, interfaceC3048aMo12172C, (i15 >> 6) & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n12.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53587g0.m167977Y(str, str2, sweepstakesSponsorAction, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Y */
    public static final Unit m167977Y(String str, String str2, SweepstakesSponsorAction sweepstakesSponsorAction, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m167976X(str, str2, sweepstakesSponsorAction, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final void m167978Z(@NotNull final SweepstakesDashboardData data, @NotNull final Function0<Unit> closeAction, @NotNull final Function0<Unit> sweepstakesStartAction, @NotNull final Function1<? super String, Unit> sweepstakesShareAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        Intrinsics.checkNotNullParameter(sweepstakesStartAction, "sweepstakesStartAction");
        Intrinsics.checkNotNullParameter(sweepstakesShareAction, "sweepstakesShareAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1284756258);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(closeAction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(sweepstakesStartAction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(sweepstakesShareAction) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1284756258, i16, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.SweepstakesDashboard (SweepstakesDashboard.kt:79)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            C38614f.m115481a(data.getImpressionAnalytics(), interfaceC74590vM234673a);
            C87006f.m273044b(C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "PAGE"), null, closeAction, new AbstractC7990d.c(false, C76975c.m241308e(1506728211, true, new c(data, closeAction, interfaceC74590vM234673a, sweepstakesShareAction, sweepstakesStartAction), interfaceC3048aMo12172C, 54)), false, false, interfaceC3048aMo12172C, ((i16 << 3) & 896) | 221184 | (AbstractC7990d.c.f41033d << 9), 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n12.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53587g0.m167980a0(data, closeAction, sweepstakesStartAction, sweepstakesShareAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: a0 */
    public static final Unit m167980a0(SweepstakesDashboardData sweepstakesDashboardData, Function0 function0, Function0 function02, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167978Z(sweepstakesDashboardData, function0, function02, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final void m167982b0(String str, Function0<Unit> function0, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        final Function0<Unit> function02;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(49793628);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            function02 = function0;
            modifier2 = modifier;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(49793628, i16, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.Toolbar (SweepstakesDashboard.kt:352)");
            }
            str2 = str;
            function02 = function0;
            modifier2 = modifier;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C29275d.m87111b(new EGDSToolBarAttributes(EnumC54975x.f217500i, new EGDSToolBarNavigationItem(EnumC54971t.f217476f, str, false, null, function0, 12, null), null, null, 12, null), modifier2, null, interfaceC3048a2, (i16 >> 3) & 112, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n12.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53587g0.m167984c0(str2, function02, modifier2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c0 */
    public static final Unit m167984c0(String str, Function0 function0, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167982b0(str, function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final void m167986d0(final SweepstakesAction sweepstakesAction, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1159967839);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(sweepstakesAction) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                function0 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1159967839, i16, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.TriviaAction (SweepstakesDashboard.kt:172)");
            }
            Function0<Unit> function02 = (sweepstakesAction.getSweepstakesBadgeType() == EnumC53586g.f214636e && sweepstakesAction.getActionType() == EnumC53584f.f214630f) ? null : function0;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1689651055);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(sweepstakesAction);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: n12.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C53587g0.m167988e0(sweepstakesAction, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18429g.m45916c(C3519q2.m15206a(C77028m.m241495c(companion, (Function1) objMo12199O), "TRIVIA_ACTION"), null, false, true, false, function02, C76975c.m241308e(87879436, true, new d(sweepstakesAction, function0), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1575984, 20);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n12.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53587g0.m167990f0(sweepstakesAction, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e0 */
    public static final Unit m167988e0(SweepstakesAction sweepstakesAction, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, sweepstakesAction.getHeading() + ", " + sweepstakesAction.getBody() + ", " + sweepstakesAction.getBadgeText());
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m167990f0(SweepstakesAction sweepstakesAction, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m167986d0(sweepstakesAction, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02dc  */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m167992g0(final n12.SweepstakesAction r34, kotlin.jvm.functions.Function0<kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n12.C53587g0.m167992g0(n12.e, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h0 */
    public static final Unit m167994h0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m167996i0(SweepstakesAction sweepstakesAction, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m167992g0(sweepstakesAction, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m168017x(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(237426748);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(237426748, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.Description (SweepstakesDashboard.kt:260)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18465v0.m46468a(str, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7350m(C1998d1.m7352o(companion, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), "DESCRIPTION"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n12.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53587g0.m168018y(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m168018y(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168017x(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m168019z(DashboardDetailSection dashboardDetailSection, final Function1<? super String, Unit> function1, final Function0<Unit> function0, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        DashboardDetailSection dashboardDetailSection2;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1229758663);
        if ((i14 & 6) == 0) {
            dashboardDetailSection2 = dashboardDetailSection;
            i15 = (interfaceC3048aMo12172C.mo12203Q(dashboardDetailSection2) ? 4 : 2) | i14;
        } else {
            dashboardDetailSection2 = dashboardDetailSection;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1229758663, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.dashboard.DetailSectionAndFooter (SweepstakesDashboard.kt:119)");
            }
            int i16 = 1;
            Modifier modifierM15206a = C3519q2.m15206a(ScrollKt.m6667f(Modifier.INSTANCE, ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null), "DETAILS_SECTION_SCROLLABLE");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            m168017x(dashboardDetailSection2.getDescription(), interfaceC3048aMo12172C, 0);
            m167956D(dashboardDetailSection2.getEntriesHeading(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-723444312);
            for (final SweepstakesAction sweepstakesAction : dashboardDetailSection2.m167926c()) {
                int i17 = e.f214650a[sweepstakesAction.getActionType().ordinal()];
                if (i17 == i16) {
                    interfaceC3048aMo12172C.mo12271u(613362238);
                    m167986d0(sweepstakesAction, null, interfaceC3048aMo12172C, 0, 2);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (i17 == 2) {
                    interfaceC3048aMo12172C.mo12271u(613364432);
                    interfaceC3048aMo12172C.mo12271u(613364959);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(sweepstakesAction) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | ((i15 & 896) == 256);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: n12.z
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C53587g0.m167953A(sweepstakesAction, interfaceC74590v, function0);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m167986d0(sweepstakesAction, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (i17 == 3) {
                    interfaceC3048aMo12172C.mo12271u(613370250);
                    interfaceC3048aMo12172C.mo12271u(613370777);
                    int i18 = (interfaceC3048aMo12172C.mo12203Q(sweepstakesAction) ? 1 : 0) | (interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 1 : 0) | ((i15 & 112) == 32 ? i16 : 0);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (i18 != 0 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: n12.a0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C53587g0.m167954B(sweepstakesAction, interfaceC74590v, function1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m167986d0(sweepstakesAction, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (i17 != 4) {
                        interfaceC3048aMo12172C.mo12271u(613360583);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(1834870642);
                    interfaceC3048aMo12172C.mo12262r();
                }
                i16 = 1;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final DashboardDetailSection dashboardDetailSection3 = dashboardDetailSection2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n12.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53587g0.m167955C(dashboardDetailSection3, function1, function0, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
