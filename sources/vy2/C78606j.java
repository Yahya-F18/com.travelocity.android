package vy2;

import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import coil.compose.C8501a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import db3.C21585p;
import ix2.InterfaceC35731n;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41407m;
import kotlin.text.StringsKt;
import ky2.C42452m0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import ny2.C56415d;
import org.jetbrains.annotations.NotNull;
import p265g9.C29135a;
import p265g9.InterfaceC29139e;
import p307i2.C33529t;
import p396l2.C42759h;
import p469o9.C57178i;
import p509p9.EnumC59715h;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import re.VacAnalyticsFragment;
import re.VirtualAgentControlButtonFragment;
import re.VirtualAgentControlTertiaryButtonFragment;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;
import vx2.ParticipantData;
import vx2.VacChatHeaderData;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: VacChatHeader.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u001aO\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a3\u0010\u0018\u001a\u00020\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lvx2/k0;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onMenuButtonClick", "onCloseClick", "", "Lvx2/c0;", "chatParticipants", "i", "(Lvx2/k0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "Lvy2/a;", "u", "(Landroidx/compose/runtime/a;I)Lvy2/a;", "", "buttonIconId", "onClick", "p", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "humanAgent", "url", "description", "n", "(Lvx2/c0;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", TextNodeElement.JSON_PROPERTY_TEXT, "s", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vy2.j */
/* loaded from: classes2.dex */
public final class C78606j {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vy2.j$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f322075d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f322075d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f322075d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vy2.j$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f322076d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f322077e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f322078f;

        /* renamed from: g */
        public final /* synthetic */ VacChatHeaderData f322079g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC35731n f322080h;

        /* renamed from: i */
        public final /* synthetic */ Function0 f322081i;

        /* renamed from: j */
        public final /* synthetic */ Function0 f322082j;

        /* renamed from: k */
        public final /* synthetic */ ParticipantData f322083k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, VacChatHeaderData vacChatHeaderData, InterfaceC35731n interfaceC35731n, Function0 function02, Function0 function03, ParticipantData participantData) {
            super(2);
            this.f322077e = constraintLayoutScope;
            this.f322078f = function0;
            this.f322079g = vacChatHeaderData;
            this.f322080h = interfaceC35731n;
            this.f322081i = function02;
            this.f322082j = function03;
            this.f322083k = participantData;
            this.f322076d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            String preferredName;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f322077e.getHelpersHashCode();
            this.f322077e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f322077e;
            interfaceC3048a.mo12271u(-120472624);
            String visuallyHiddenHeaderAccessibilityLabel = this.f322079g.getVisuallyHiddenHeaderAccessibilityLabel();
            interfaceC3048a.mo12271u(827395802);
            if (visuallyHiddenHeaderAccessibilityLabel != null) {
                Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m13137g(), null, 2, null);
                interfaceC3048a.mo12271u(-1368185444);
                boolean zMo12268t = interfaceC3048a.mo12268t(visuallyHiddenHeaderAccessibilityLabel);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new c(visuallyHiddenHeaderAccessibilityLabel);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C42452m0.m133662h(C77028m.m241498f(modifierM6778d, false, (Function1) objMo12199O, 1, null), interfaceC3048a, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            c3648aM15582q.m15586d();
            VacChatHeaderFormattingValues vacChatHeaderFormattingValuesM246861u = C78606j.m246861u(interfaceC3048a, 0);
            String buttonIconId = this.f322079g.getButtonIconId();
            interfaceC3048a.mo12271u(827415165);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f322079g) | interfaceC3048a.mo12203Q(this.f322080h) | interfaceC3048a.mo12268t(this.f322081i);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new d(this.f322079g, this.f322081i, this.f322080h);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048a.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(827422974);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = e.f322088d;
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7348k = C1998d1.m7348k(C77028m.m241498f(companion, false, (Function1) objMo12199O3, 1, null), vacChatHeaderFormattingValuesM246861u.getButtonPadding());
            interfaceC3048a.mo12271u(827428192);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = f.f322089d;
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            float f14 = 24;
            C78606j.m246856p(buttonIconId, function0, C3519q2.m15206a(C2043r1.m7587v(constraintLayoutScope.m15580o(modifierM7348k, c3662gM15583a, (Function1) objMo12199O4), C42759h.m134762p(f14)), "VacChatHeaderButton"), interfaceC3048a, 0);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion3.m12806i();
            interfaceC3048a.mo12271u(827440804);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12268t(vacChatHeaderFormattingValuesM246861u) | interfaceC3048a.mo12268t(c3662gM15585c);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O5 == companion2.m12453a()) {
                objMo12199O5 = new g(c3662gM15583a, vacChatHeaderFormattingValuesM246861u, c3662gM15585c);
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7352o(constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O5), 0.0f, vacChatHeaderFormattingValuesM246861u.getHeadingPaddingTop(), 0.0f, vacChatHeaderFormattingValuesM246861u.getHeadingPaddingBottom(), 5, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            ParticipantData participantData = this.f322083k;
            String avatarUrl = this.f322079g.getAvatarUrl();
            String avatarDescription = this.f322079g.getAvatarDescription();
            interfaceC3048a.mo12271u(-1368121770);
            Object objMo12199O6 = interfaceC3048a.mo12199O();
            if (objMo12199O6 == companion2.m12453a()) {
                objMo12199O6 = h.f322093d;
                interfaceC3048a.mo12187I(objMo12199O6);
            }
            interfaceC3048a.mo12262r();
            C78606j.m246854n(participantData, avatarUrl, avatarDescription, C77028m.m241498f(companion, false, (Function1) objMo12199O6, 1, null), interfaceC3048a, 0, 0);
            ParticipantData participantData2 = this.f322083k;
            if (participantData2 == null) {
                preferredName = this.f322079g.getHeadingText();
            } else {
                preferredName = participantData2.getPreferredName();
                if (preferredName == null) {
                    preferredName = "";
                }
            }
            interfaceC3048a.mo12271u(-1368114171);
            Object objMo12199O7 = interfaceC3048a.mo12199O();
            if (objMo12199O7 == companion2.m12453a()) {
                objMo12199O7 = i.f322094d;
                interfaceC3048a.mo12187I(objMo12199O7);
            }
            interfaceC3048a.mo12262r();
            C78606j.m246859s(preferredName, C2043r1.m7573h(c2038p1.mo7513c(C1998d1.m7352o(C77028m.m241498f(companion, false, (Function1) objMo12199O7, 1, null), vacChatHeaderFormattingValuesM246861u.getHeadingPaddingStart(), 0.0f, 0.0f, 0.0f, 14, null), companion3.m12806i()), 0.0f, 1, null), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            VirtualAgentControlTertiaryButtonFragment menuSettingsbutton = this.f322079g.getMenuSettingsbutton();
            interfaceC3048a.mo12271u(827487614);
            Object objMo12199O8 = interfaceC3048a.mo12199O();
            if (objMo12199O8 == companion2.m12453a()) {
                objMo12199O8 = j.f322095d;
                interfaceC3048a.mo12187I(objMo12199O8);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O8, 1, null);
            interfaceC3048a.mo12271u(827491036);
            Object objMo12199O9 = interfaceC3048a.mo12199O();
            if (objMo12199O9 == companion2.m12453a()) {
                objMo12199O9 = k.f322096d;
                interfaceC3048a.mo12187I(objMo12199O9);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7587v(constraintLayoutScope.m15580o(modifierM241498f, c3662gM15585c, (Function1) objMo12199O9), C42759h.m134762p(f14)), "MenuButton");
            interfaceC3048a.mo12271u(827499152);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f322079g) | interfaceC3048a.mo12203Q(this.f322080h) | interfaceC3048a.mo12268t(this.f322082j);
            Object objMo12199O10 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O10 == companion2.m12453a()) {
                objMo12199O10 = new l(this.f322079g, this.f322082j, this.f322080h);
                interfaceC3048a.mo12187I(objMo12199O10);
            }
            interfaceC3048a.mo12262r();
            C56415d.m175731d(menuSettingsbutton, modifierM15206a, (Function0) objMo12199O10, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12262r();
            if (this.f322077e.getHelpersHashCode() != helpersHashCode) {
                this.f322078f.invoke();
            }
        }
    }

    /* compiled from: VacChatHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vy2.j$c */
    public static final class c implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f322084d;

        public c(String str) {
            this.f322084d = str;
        }

        /* renamed from: a */
        public final void m246862a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241667v(semantics);
            C77035t.m241632d0(semantics, this.f322084d);
            C77035t.m241600E0(semantics, -7.0f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m246862a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vy2.j$d */
    public static final class d implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ VacChatHeaderData f322085d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f322086e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC35731n f322087f;

        public d(VacChatHeaderData vacChatHeaderData, Function0<Unit> function0, InterfaceC35731n interfaceC35731n) {
            this.f322085d = vacChatHeaderData;
            this.f322086e = function0;
            this.f322087f = interfaceC35731n;
        }

        /* renamed from: a */
        public final void m246863a() {
            List<VirtualAgentControlButtonFragment.Analytic> listM246510f = this.f322085d.m246510f();
            if (listM246510f != null) {
                ArrayList arrayList = new ArrayList();
                for (VirtualAgentControlButtonFragment.Analytic analytic : listM246510f) {
                    VacAnalyticsFragment vacAnalyticsFragment = analytic != null ? analytic.getVacAnalyticsFragment() : null;
                    if (vacAnalyticsFragment != null) {
                        arrayList.add(vacAnalyticsFragment);
                    }
                }
                InterfaceC35731n interfaceC35731n = this.f322087f;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InterfaceC35731n.a.m106908c(interfaceC35731n, (VacAnalyticsFragment) it.next(), null, null, null, null, 30, null);
                }
            }
            this.f322086e.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m246863a();
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vy2.j$e */
    public static final class e implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final e f322088d = new e();

        /* renamed from: a */
        public final void m246864a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241600E0(semantics, -7.0f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m246864a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vy2.j$f */
    public static final class f implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final f f322089d = new f();

        /* renamed from: a */
        public final void m246865a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m246865a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vy2.j$g */
    public static final class g implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f322090d;

        /* renamed from: e */
        public final /* synthetic */ VacChatHeaderFormattingValues f322091e;

        /* renamed from: f */
        public final /* synthetic */ C3662g f322092f;

        public g(C3662g c3662g, VacChatHeaderFormattingValues vacChatHeaderFormattingValues, C3662g c3662g2) {
            this.f322090d = c3662g;
            this.f322091e = vacChatHeaderFormattingValues;
            this.f322092f = c3662g2;
        }

        /* renamed from: a */
        public final void m246866a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f322090d.getEnd(), this.f322091e.getAvatarMarginStart(), 0.0f, 4, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f322092f.getStart(), this.f322091e.getTextMarginEnd(), 0.0f, 4, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m246866a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vy2.j$h */
    public static final class h implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final h f322093d = new h();

        /* renamed from: a */
        public final void m246867a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241675z(semantics);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m246867a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vy2.j$i */
    public static final class i implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final i f322094d = new i();

        /* renamed from: a */
        public final void m246868a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241600E0(semantics, -7.0f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m246868a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vy2.j$j */
    public static final class j implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final j f322095d = new j();

        /* renamed from: a */
        public final void m246869a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241600E0(semantics, -7.0f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m246869a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vy2.j$k */
    public static final class k implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final k f322096d = new k();

        /* renamed from: a */
        public final void m246870a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m246870a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vy2.j$l */
    public static final class l implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ VacChatHeaderData f322097d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f322098e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC35731n f322099f;

        public l(VacChatHeaderData vacChatHeaderData, Function0<Unit> function0, InterfaceC35731n interfaceC35731n) {
            this.f322097d = vacChatHeaderData;
            this.f322098e = function0;
            this.f322099f = interfaceC35731n;
        }

        /* renamed from: a */
        public final void m246871a() {
            List<VirtualAgentControlTertiaryButtonFragment.Analytic> listM203979a;
            VirtualAgentControlTertiaryButtonFragment menuSettingsbutton = this.f322097d.getMenuSettingsbutton();
            if (menuSettingsbutton != null && (listM203979a = menuSettingsbutton.m203979a()) != null) {
                ArrayList arrayList = new ArrayList();
                for (VirtualAgentControlTertiaryButtonFragment.Analytic analytic : listM203979a) {
                    VacAnalyticsFragment vacAnalyticsFragment = analytic != null ? analytic.getVacAnalyticsFragment() : null;
                    if (vacAnalyticsFragment != null) {
                        arrayList.add(vacAnalyticsFragment);
                    }
                }
                InterfaceC35731n interfaceC35731n = this.f322099f;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InterfaceC35731n.a.m106908c(interfaceC35731n, (VacAnalyticsFragment) it.next(), null, null, null, null, 30, null);
                }
            }
            this.f322098e.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m246871a();
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x018a  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m246849i(@org.jetbrains.annotations.NotNull final vx2.VacChatHeaderData r17, androidx.compose.p019ui.Modifier r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final java.util.List<vx2.ParticipantData> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vy2.C78606j.m246849i(vx2.k0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.util.List, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m246850j() {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m246851k(VacChatHeaderData vacChatHeaderData, Modifier modifier, Function0 function0, Function0 function02, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246849i(vacChatHeaderData, modifier, function0, function02, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m246852l() {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m246853m(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m246854n(ParticipantData participantData, @NotNull final String url, @NotNull final String description, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        String string;
        Character chM130425D1;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(114823993);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(participantData) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(url) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(description) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        int i18 = i16;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                participantData = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(114823993, i18, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.header.VacChatHeaderAvatar (VacChatHeader.kt:244)");
            }
            if (participantData != null) {
                interfaceC3048aMo12172C.mo12271u(362764774);
                String preferredName = participantData.getPreferredName();
                if (preferredName == null || (chM130425D1 = C41407m.m130425D1(preferredName, 0)) == null || (string = chM130425D1.toString()) == null) {
                    string = "L";
                }
                C18407a.m45697b(new AbstractC75423c.c(string), EnumC75422b.f305394j, modifier, false, interfaceC3048aMo12172C, ((i18 >> 3) & 896) | 48, 8);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(363071581);
                if (url.length() > 0) {
                    C57178i.a aVarM178255d = new C57178i.a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).m178255d(url);
                    aVarM178255d.m178264m(C18515R.drawable.icon__account_circle);
                    aVarM178255d.m178260i(C18515R.drawable.icon__account_circle);
                    aVarM178255d.m178254c(false);
                    aVarM178255d.m178273v(EnumC59715h.FILL);
                    C57178i c57178iM178252a = aVarM178255d.m178252a();
                    InterfaceC29139e interfaceC29139eM86713a = (InterfaceC29139e) interfaceC3048aMo12172C.mo12231e(C21585p.m63429j());
                    interfaceC3048aMo12172C.mo12271u(-1512293196);
                    if (interfaceC29139eM86713a == null) {
                        interfaceC29139eM86713a = C29135a.m86713a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    ImageKt.m6659a(C8501a.m34558d(c57178iM178252a, interfaceC29139eM86713a, null, null, null, 0, interfaceC3048aMo12172C, 0, 60), description, modifier, null, null, 0.0f, null, interfaceC3048aMo12172C, (i18 >> 3) & 1008, Constants.SWIPE_MIN_DISTANCE);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final ParticipantData participantData2 = participantData;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78606j.m246855o(participantData2, url, description, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m246855o(ParticipantData participantData, String str, String str2, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246854n(participantData, str, str2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m246856p(@NotNull final String buttonIconId, @NotNull final Function0<Unit> onClick, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC82436f iconOnly;
        Intrinsics.checkNotNullParameter(buttonIconId, "buttonIconId");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(349152786);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(buttonIconId) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(349152786, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.header.VacChatHeaderButton (VacChatHeader.kt:211)");
            }
            interfaceC3048aMo12172C.mo12271u(-112671439);
            if (StringsKt.m130339n0(buttonIconId)) {
                iconOnly = AbstractC82436f.d.f340245d;
            } else {
                Integer numM195972m = C62963h.m195972m(buttonIconId, "icon__", interfaceC3048aMo12172C, (i15 & 14) | 48, 0);
                iconOnly = numM195972m != null ? new AbstractC82436f.IconOnly(numM195972m.intValue(), null, 2, null) : null;
            }
            AbstractC82436f abstractC82436f = iconOnly;
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonAttributes eGDSButtonAttributes = abstractC82436f != null ? new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340257k, null, 2, null), abstractC82436f, null, false, false, false, null, 124, null) : null;
            if (eGDSButtonAttributes != null) {
                interfaceC3048aMo12172C.mo12271u(-1503920750);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: vy2.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C78606j.m246857q((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, onClick, C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null), null, interfaceC3048aMo12172C, i15 & 112, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78606j.m246858r(buttonIconId, onClick, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m246857q(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, "Close Chat");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m246858r(String str, Function0 function0, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246856p(str, function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m246859s(@NotNull final String text, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1981030951);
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
                C3049b.m12472S(-1981030951, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.header.VacChatHeaderText (VacChatHeader.kt:277)");
            }
            C18465v0.m46468a(text, new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), modifier, C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (i15 & 14) | 27648 | (AbstractC52073a.c.f208127f << 3) | ((i15 << 3) & 896), 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78606j.m246860t(text, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m246860t(String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246859s(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: u */
    public static final VacChatHeaderFormattingValues m246861u(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(320545853);
        if (C3049b.m12463J()) {
            C3049b.m12472S(320545853, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.header.fetchHeaderFormattingValues (VacChatHeader.kt:198)");
        }
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        float fM48112A5 = c18518c.m48112A5(interfaceC3048a, i15);
        float fM48112A52 = c18518c.m48112A5(interfaceC3048a, i15);
        VacChatHeaderFormattingValues vacChatHeaderFormattingValues = new VacChatHeaderFormattingValues(fM48112A5, c18518c.m48144E5(interfaceC3048a, i15), fM48112A52, c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48112A5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48112A5(interfaceC3048a, i15), null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return vacChatHeaderFormattingValues;
    }
}
