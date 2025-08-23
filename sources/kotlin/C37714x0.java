package kotlin;

import android.content.Context;
import android.content.res.Configuration;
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
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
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
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import ca3.C7810a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21575f;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ko2.C41024e;
import ko2.C41027h;
import ko2.EnumC41023d;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C73886t0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p479oj.EGDSLoyaltyBadgeFragment;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p723x0.C81225c;
import q30.UILinkActionFragment;
import qr1.C62963h;
import re.LoyaltyUniversalPopUpDialog;
import re.OnboardingButtonElementFragment;
import re.OneKeyClientSideAnalyticsFragment;
import re.OneKeyUIPrimaryButton;
import re.OneKeyUniversalContextualOnboardingBalanceFragment;
import re.OneKeyUniversalContextualOnboardingBenefitFragment;
import re.OneKeyUniversalOnboardingButtonFragment;
import re.OneKeyUniversalOnboardingContextualScreenFragment;
import re.OneKeyUniversalOnboardingInfoSectionFragment;
import re.UITertiaryButtonFragment;
import ri2.C65483a;
import s72.C68031g;
import s72.C68032h;
import s72.C68039o;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: OneKeyUniversalOnboardingContextualScreen.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aG\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a;\u0010\r\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\r\u0010\f\u001a\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a?\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001e\u0010\u0014\u001a\u001f\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010!\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b!\u0010\u0014\u001a\u001f\u0010\"\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\"\u0010#\u001a'\u0010$\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b$\u0010%¨\u0006(²\u0006\u000e\u0010'\u001a\u00020&8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lre/p60;", "data", "Lkotlin/Function0;", "", "onPrimaryButtonClicked", "onPrimaryLinkClicked", "onDismissIconClicked", "X", "(Lre/p60;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "H", "(Lre/p60;Ltz2/v;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "J", "", "tier", "Ldb3/c;", "l0", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Ldb3/c;", "V", "(Lre/p60;Landroidx/compose/runtime/a;I)V", "B", "(Lre/p60;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ltz2/v;Landroidx/compose/runtime/a;II)V", "Lre/t50;", "Lmd3/c;", "textTheme", "Lko2/d;", "layoutType", "L", "(Lre/t50;Lmd3/c;Lko2/d;Landroidx/compose/runtime/a;I)V", "d0", "N", "(Lre/p60;Ltz2/v;Landroidx/compose/runtime/a;I)V", "f0", "z", "(Lre/p60;Lmd3/c;Landroidx/compose/runtime/a;I)V", "x", "(Lre/p60;Lmd3/c;Lko2/d;Landroidx/compose/runtime/a;I)V", "", "showDialog", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jo2.x0 */
/* loaded from: classes2.dex */
public final class C37714x0 {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.x0$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f144675d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f144675d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f144675d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jo2.x0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f144676d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f144677e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f144678f;

        /* renamed from: g */
        public final /* synthetic */ OneKeyUniversalOnboardingContextualScreenFragment f144679g;

        /* renamed from: h */
        public final /* synthetic */ Function0 f144680h;

        /* renamed from: i */
        public final /* synthetic */ Function0 f144681i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f144682j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, Function0 function02, Function0 function03, InterfaceC74590v interfaceC74590v) {
            super(2);
            this.f144677e = constraintLayoutScope;
            this.f144678f = function0;
            this.f144679g = oneKeyUniversalOnboardingContextualScreenFragment;
            this.f144680h = function02;
            this.f144681i = function03;
            this.f144682j = interfaceC74590v;
            this.f144676d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f144677e.getHelpersHashCode();
            this.f144677e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f144677e;
            interfaceC3048a.mo12271u(-1363015567);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48112A5 = c18518c.m48112A5(interfaceC3048a, i15);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6667f = ScrollKt.m6667f(C1998d1.m7352o(companion, 0.0f, c18518c.m48152F5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null);
            interfaceC3048a.mo12271u(-1983622087);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(c3662gM15583a);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM6667f, c3662gM15584b, (Function1) objMo12199O);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15580o);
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
            C37714x0.m112813f0(this.f144679g, interfaceC3048a, 0);
            C37714x0.m112797V(this.f144679g, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12271u(-1983606979);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12277w(fM48112A5);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new d(c3662gM15584b, fM48112A5);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15580o2);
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
            C37714x0.m112777B(this.f144679g, this.f144680h, this.f144681i, this.f144682j, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12262r();
            if (this.f144677e.getHelpersHashCode() != helpersHashCode) {
                this.f144678f.invoke();
            }
        }
    }

    /* compiled from: OneKeyUniversalOnboardingContextualScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.x0$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f144683d;

        public c(C3662g c3662g) {
            this.f144683d = c3662g;
        }

        /* renamed from: a */
        public final void m112840a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f144683d.getTop(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15787c());
            C3660f.m15634c(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m112840a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyUniversalOnboardingContextualScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.x0$d */
    public static final class d implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f144684d;

        /* renamed from: e */
        public final /* synthetic */ float f144685e;

        public d(C3662g c3662g, float f14) {
            this.f144684d = c3662g;
            this.f144685e = f14;
        }

        /* renamed from: a */
        public final void m112841a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f144684d.getBottom(), this.f144685e, 0.0f, 4, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15788d());
            C3660f.m15634c(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m112841a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.x0$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f144686d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C3673l0 c3673l0) {
            super(1);
            this.f144686d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f144686d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jo2.x0$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f144687d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f144688e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f144689f;

        /* renamed from: g */
        public final /* synthetic */ OneKeyUniversalOnboardingContextualScreenFragment f144690g;

        /* renamed from: h */
        public final /* synthetic */ Function0 f144691h;

        /* renamed from: i */
        public final /* synthetic */ Function0 f144692i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f144693j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, Function0 function02, Function0 function03, InterfaceC74590v interfaceC74590v) {
            super(2);
            this.f144688e = constraintLayoutScope;
            this.f144689f = function0;
            this.f144690g = oneKeyUniversalOnboardingContextualScreenFragment;
            this.f144691h = function02;
            this.f144692i = function03;
            this.f144693j = interfaceC74590v;
            this.f144687d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f144688e.getHelpersHashCode();
            this.f144688e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f144688e;
            interfaceC3048a.mo12271u(-471965188);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48128C5 = c18518c.m48128C5(interfaceC3048a, i15);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48152F5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null);
            float f14 = 600;
            Modifier modifierM6667f = ScrollKt.m6667f(C2043r1.m7559C(modifierM7352o, 0.0f, C42759h.m134762p(f14), 1, null), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null);
            interfaceC3048a.mo12271u(-1539235397);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new g(c3662gM15583a);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM6667f, c3662gM15584b, (Function1) objMo12199O);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15580o);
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
            C37714x0.m112813f0(this.f144690g, interfaceC3048a, 0);
            C37714x0.m112797V(this.f144690g, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            Modifier modifierM7559C = C2043r1.m7559C(companion, 0.0f, C42759h.m134762p(f14), 1, null);
            interfaceC3048a.mo12271u(-1539221267);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12277w(fM48128C5);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new h(c3662gM15584b, fM48128C5);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o2 = constraintLayoutScope.m15580o(modifierM7559C, c3662gM15583a, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15580o2);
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
            C37714x0.m112777B(this.f144690g, this.f144691h, this.f144692i, this.f144693j, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12262r();
            if (this.f144688e.getHelpersHashCode() != helpersHashCode) {
                this.f144689f.invoke();
            }
        }
    }

    /* compiled from: OneKeyUniversalOnboardingContextualScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.x0$g */
    public static final class g implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f144694d;

        public g(C3662g c3662g) {
            this.f144694d = c3662g;
        }

        /* renamed from: a */
        public final void m112842a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f144694d.getTop(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15787c());
            C3660f.m15634c(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m112842a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyUniversalOnboardingContextualScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.x0$h */
    public static final class h implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f144695d;

        /* renamed from: e */
        public final /* synthetic */ float f144696e;

        public h(C3662g c3662g, float f14) {
            this.f144695d = c3662g;
            this.f144696e = f14;
        }

        /* renamed from: a */
        public final void m112843a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f144695d.getBottom(), this.f144696e, 0.0f, 4, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15788d());
            C3660f.m15634c(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m112843a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyUniversalOnboardingContextualScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.x0$i */
    public static final class i implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OneKeyUniversalOnboardingContextualScreenFragment f144697d;

        /* renamed from: e */
        public final /* synthetic */ EnumC52075c f144698e;

        /* compiled from: OneKeyUniversalOnboardingContextualScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: jo2.x0$i$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ OneKeyUniversalOnboardingContextualScreenFragment f144699d;

            /* renamed from: e */
            public final /* synthetic */ EnumC52075c f144700e;

            public a(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, EnumC52075c enumC52075c) {
                this.f144699d = oneKeyUniversalOnboardingContextualScreenFragment;
                this.f144700e = enumC52075c;
            }

            /* renamed from: a */
            public final void m112845a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1672291602, i14, -1, "com.eg.shareduicomponents.rowonboarding.MiddleSection.<anonymous>.<anonymous> (OneKeyUniversalOnboardingContextualScreen.kt:265)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48152F5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48152F5(interfaceC3048a, i15), 0.0f, 8, null);
                InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
                OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment = this.f144699d;
                EnumC52075c enumC52075c = this.f144700e;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
                EnumC41023d enumC41023dM122892a = C41024e.m122892a(interfaceC3048a, 0);
                C37714x0.m112809d0(oneKeyUniversalOnboardingContextualScreenFragment, interfaceC3048a, 0);
                C37714x0.m112837x(oneKeyUniversalOnboardingContextualScreenFragment, enumC52075c, enumC41023dM122892a, interfaceC3048a, 48);
                C37714x0.m112839z(oneKeyUniversalOnboardingContextualScreenFragment, enumC52075c, interfaceC3048a, 48);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m112845a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public i(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, EnumC52075c enumC52075c) {
            this.f144697d = oneKeyUniversalOnboardingContextualScreenFragment;
            this.f144698e = enumC52075c;
        }

        /* renamed from: a */
        public final void m112844a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(357913057, i14, -1, "com.eg.shareduicomponents.rowonboarding.MiddleSection.<anonymous> (OneKeyUniversalOnboardingContextualScreen.kt:255)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "ContextualScreenOneKeyCashAndTierCard");
            EnumC68177b enumC68177b = EnumC68177b.f272713e;
            EnumC68178c enumC68178c = EnumC68178c.f272727d;
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(1672291602, true, new a(this.f144697d, this.f144698e), interfaceC3048a, 54), 2, null), enumC68177b, null, null, enumC68178c, false, false, 108, null), modifierM15206a, null, interfaceC3048a, EGDSCardAttributes.f272704i | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m112844a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m112776A(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, EnumC52075c enumC52075c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112839z(oneKeyUniversalOnboardingContextualScreenFragment, enumC52075c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e4  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m112777B(@org.jetbrains.annotations.NotNull final re.OneKeyUniversalOnboardingContextualScreenFragment r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C37714x0.m112777B(re.p60, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m112778C() {
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m112779D() {
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m112780E(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, InterfaceC74590v interfaceC74590v, Function0 function0) {
        String referrerId;
        String linkName;
        OneKeyUIPrimaryButton.Analytics analytics;
        OneKeyUIPrimaryButton oneKeyUIPrimaryButton = oneKeyUniversalOnboardingContextualScreenFragment.getPrimaryButton().getOneKeyUniversalOnboardingButton().getButton().getOneKeyUIPrimaryButton();
        OneKeyClientSideAnalyticsFragment oneKeyClientSideAnalyticsFragment = (oneKeyUIPrimaryButton == null || (analytics = oneKeyUIPrimaryButton.getAnalytics()) == null) ? null : analytics.getOneKeyClientSideAnalyticsFragment();
        String str = "";
        if (oneKeyClientSideAnalyticsFragment == null || (referrerId = oneKeyClientSideAnalyticsFragment.getReferrerId()) == null) {
            referrerId = "";
        }
        if (oneKeyClientSideAnalyticsFragment != null && (linkName = oneKeyClientSideAnalyticsFragment.getLinkName()) != null) {
            str = linkName;
        }
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(str, referrerId, vr0.f205000g));
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m112781F(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, InterfaceC74590v interfaceC74590v, Function0 function0) {
        UILinkActionFragment.Analytics analytics = oneKeyUniversalOnboardingContextualScreenFragment.getPrimaryLink().getOneKeyUniversalOnboardingLinkFragment().getLink().getLoyaltyEgdsStandardLinkFragment().getAction().getUILinkActionFragment().getAnalytics();
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(analytics.getLinkName(), analytics.getReferrerId(), vr0.f205000g));
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m112782G(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, Function0 function0, Function0 function02, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m112777B(oneKeyUniversalOnboardingContextualScreenFragment, function0, function02, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m112783H(final OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, final InterfaceC74590v interfaceC74590v, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC74590v interfaceC74590v2;
        Function0<Unit> function03;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2102351789);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(oneKeyUniversalOnboardingContextualScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            interfaceC74590v2 = interfaceC74590v;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2) ? 32 : 16;
        } else {
            interfaceC74590v2 = interfaceC74590v;
        }
        if ((i14 & 384) == 0) {
            function03 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 256 : 128;
        } else {
            function03 = function0;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2102351789, i15, -1, "com.eg.shareduicomponents.rowonboarding.ContextualScreenPhoneVersion (OneKeyUniversalOnboardingContextualScreen.kt:149)");
            }
            interfaceC3048aMo12172C.mo12197N(-270267587);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            C3297c0.m13978a(C77028m.m241498f(companion, false, new a(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new b(constraintLayoutScope, 0, pairM15574j.m122968b(), oneKeyUniversalOnboardingContextualScreenFragment, function03, function02, interfaceC74590v2)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37714x0.m112784I(oneKeyUniversalOnboardingContextualScreenFragment, interfaceC74590v, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m112784I(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, InterfaceC74590v interfaceC74590v, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112783H(oneKeyUniversalOnboardingContextualScreenFragment, interfaceC74590v, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m112785J(final OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, final InterfaceC74590v interfaceC74590v, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC74590v interfaceC74590v2;
        Function0<Unit> function03;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1430488641);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(oneKeyUniversalOnboardingContextualScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            interfaceC74590v2 = interfaceC74590v;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2) ? 32 : 16;
        } else {
            interfaceC74590v2 = interfaceC74590v;
        }
        if ((i14 & 384) == 0) {
            function03 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 256 : 128;
        } else {
            function03 = function0;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1430488641, i15, -1, "com.eg.shareduicomponents.rowonboarding.ContextualScreenTabletVersion (OneKeyUniversalOnboardingContextualScreen.kt:188)");
            }
            interfaceC3048aMo12172C.mo12197N(-270267587);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            C3297c0.m13978a(C77028m.m241498f(companion, false, new e(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new f(constraintLayoutScope, 0, pairM15574j.m122968b(), oneKeyUniversalOnboardingContextualScreenFragment, function03, function02, interfaceC74590v2)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37714x0.m112786K(oneKeyUniversalOnboardingContextualScreenFragment, interfaceC74590v, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m112786K(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, InterfaceC74590v interfaceC74590v, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112785J(oneKeyUniversalOnboardingContextualScreenFragment, interfaceC74590v, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m112787L(final OneKeyUniversalContextualOnboardingBenefitFragment oneKeyUniversalContextualOnboardingBenefitFragment, EnumC52075c enumC52075c, final EnumC41023d enumC41023d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC52073a eVar;
        final EnumC52075c enumC52075c2 = enumC52075c;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1708377811);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(oneKeyUniversalContextualOnboardingBenefitFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC52075c2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC41023d) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1708377811, i15, -1, "com.eg.shareduicomponents.rowonboarding.IconText (OneKeyUniversalOnboardingContextualScreen.kt:345)");
            }
            float f14 = ((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).fontScale;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            Icon icon = oneKeyUniversalContextualOnboardingBenefitFragment.getIcon().getIcon();
            Integer numM195972m = C62963h.m195972m(icon.getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12271u(162145795);
            if (numM195972m == null) {
                numM195972m = C62963h.m195972m("icon__onekey", null, interfaceC3048aMo12172C, 6, 1);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(162148765);
            if (numM195972m != null && (f14 < 1.7f || enumC41023d != EnumC41023d.f159815d)) {
                C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0), C68031g.m213507b(icon.getSize()), C3519q2.m15206a(companion, "IconTextIcon " + icon.getToken()), icon.getDescription(), C68032h.m213511b(icon.getTheme()), interfaceC3048aMo12172C, 0, 0);
                C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(companion, "IconTextText " + icon.getToken());
            String description = oneKeyUniversalContextualOnboardingBenefitFragment.getDescription();
            if (enumC41023d == EnumC41023d.f159815d) {
                eVar = new AbstractC52073a.c(null, enumC52075c2, C33519j.INSTANCE.m99530f(), null, 9, null);
                enumC52075c2 = enumC52075c;
            } else {
                enumC52075c2 = enumC52075c;
                eVar = new AbstractC52073a.e(null, enumC52075c2, C33519j.INSTANCE.m99530f(), null, 9, null);
            }
            C18465v0.m46468a(description, eVar, modifierM15206a, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37714x0.m112788M(oneKeyUniversalContextualOnboardingBenefitFragment, enumC52075c2, enumC41023d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m112788M(OneKeyUniversalContextualOnboardingBenefitFragment oneKeyUniversalContextualOnboardingBenefitFragment, EnumC52075c enumC52075c, EnumC41023d enumC41023d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112787L(oneKeyUniversalContextualOnboardingBenefitFragment, enumC52075c, enumC41023d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m112789N(final OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        OneKeyUniversalOnboardingInfoSectionFragment oneKeyUniversalOnboardingInfoSectionFragment;
        OneKeyUniversalOnboardingInfoSectionFragment.InfoButton infoButton;
        OneKeyUniversalOnboardingButtonFragment oneKeyUniversalOnboardingButtonFragment;
        OneKeyUniversalOnboardingButtonFragment.Button button;
        OnboardingButtonElementFragment onboardingButtonElementFragment;
        OnboardingButtonElementFragment.OnUITertiaryButton onUITertiaryButton;
        OneKeyUniversalOnboardingInfoSectionFragment oneKeyUniversalOnboardingInfoSectionFragment2;
        OneKeyUniversalOnboardingInfoSectionFragment.InfoDialog infoDialog;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-722764359);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(oneKeyUniversalOnboardingContextualScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-722764359, i15, -1, "com.eg.shareduicomponents.rowonboarding.InfoSection (OneKeyUniversalOnboardingContextualScreen.kt:405)");
            }
            OneKeyUniversalOnboardingContextualScreenFragment.OneKeyCashInfoSection oneKeyCashInfoSection = oneKeyUniversalOnboardingContextualScreenFragment.getOneKeyCashInfoSection();
            LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog = (oneKeyCashInfoSection == null || (oneKeyUniversalOnboardingInfoSectionFragment2 = oneKeyCashInfoSection.getOneKeyUniversalOnboardingInfoSectionFragment()) == null || (infoDialog = oneKeyUniversalOnboardingInfoSectionFragment2.getInfoDialog()) == null) ? null : infoDialog.getLoyaltyUniversalPopUpDialog();
            OneKeyUniversalOnboardingContextualScreenFragment.OneKeyCashInfoSection oneKeyCashInfoSection2 = oneKeyUniversalOnboardingContextualScreenFragment.getOneKeyCashInfoSection();
            UITertiaryButtonFragment uITertiaryButtonFragment = (oneKeyCashInfoSection2 == null || (oneKeyUniversalOnboardingInfoSectionFragment = oneKeyCashInfoSection2.getOneKeyUniversalOnboardingInfoSectionFragment()) == null || (infoButton = oneKeyUniversalOnboardingInfoSectionFragment.getInfoButton()) == null || (oneKeyUniversalOnboardingButtonFragment = infoButton.getOneKeyUniversalOnboardingButtonFragment()) == null || (button = oneKeyUniversalOnboardingButtonFragment.getButton()) == null || (onboardingButtonElementFragment = button.getOnboardingButtonElementFragment()) == null || (onUITertiaryButton = onboardingButtonElementFragment.getOnUITertiaryButton()) == null) ? null : onUITertiaryButton.getUITertiaryButtonFragment();
            if (loyaltyUniversalPopUpDialog != null && uITertiaryButtonFragment != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
                Object[] objArr = new Object[0];
                interfaceC3048aMo12172C.mo12271u(-1307812226);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion3.m12453a()) {
                    objMo12199O = new Function0() { // from class: jo2.g0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C37714x0.m112790O();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
                String primary = uITertiaryButtonFragment.getPrimary();
                interfaceC3048aMo12172C.mo12271u(-1307808674);
                if (primary != null) {
                    AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340252f, null, 2, null);
                    Modifier modifierM15206a = C3519q2.m15206a(companion, "ContextualScreenInfoLink");
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    Modifier modifierM7351n = C1998d1.m7351n(modifierM15206a, c18518c.m48517z5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48517z5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16));
                    interfaceC3048aMo12172C.mo12271u(-1172888576);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | interfaceC3048aMo12172C.mo12203Q(oneKeyUniversalOnboardingContextualScreenFragment) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O2 == companion3.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: jo2.h0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C37714x0.m112793R(oneKeyUniversalOnboardingContextualScreenFragment, interfaceC74590v, interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C41027h.m122897e(modifierM7351n, primary, tertiary, (Function0) objMo12199O2, interfaceC3048aMo12172C, 384, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1307766099);
                if (m112791P(interfaceC53449i1)) {
                    final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                    interfaceC3048aMo12172C.mo12271u(-1307760308);
                    boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | interfaceC3048aMo12172C.mo12203Q(context);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t2 || objMo12199O3 == companion3.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: jo2.i0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C37714x0.m112794S(context, interfaceC53449i1, (String) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    Function1 function1 = (Function1) objMo12199O3;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-1307754785);
                    boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t3 || objMo12199O4 == companion3.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: jo2.j0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C37714x0.m112795T(interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C73886t0.m232988I(loyaltyUniversalPopUpDialog, null, function1, (Function0) objMo12199O4, interfaceC3048aMo12172C, 0, 2);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37714x0.m112796U(oneKeyUniversalOnboardingContextualScreenFragment, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final InterfaceC53449i1 m112790O() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: P */
    public static final boolean m112791P(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: Q */
    public static final void m112792Q(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: R */
    public static final Unit m112793R(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
        String referrerId;
        String linkName;
        m112792Q(interfaceC53449i1, true);
        UITertiaryButtonFragment.Analytics analytics = oneKeyUniversalOnboardingContextualScreenFragment.getOneKeyCashInfoSection().getOneKeyUniversalOnboardingInfoSectionFragment().getInfoButton().getOneKeyUniversalOnboardingButtonFragment().getButton().getOnboardingButtonElementFragment().getOnUITertiaryButton().getUITertiaryButtonFragment().getAnalytics();
        String str = "";
        if (analytics == null || (referrerId = analytics.getReferrerId()) == null) {
            referrerId = "";
        }
        if (analytics != null && (linkName = analytics.getLinkName()) != null) {
            str = linkName;
        }
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(str, referrerId, vr0.f205000g));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m112794S(Context context, InterfaceC53449i1 interfaceC53449i1, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        m112792Q(interfaceC53449i1, false);
        C65483a.f262433a.m204831a(context, url);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m112795T(InterfaceC53449i1 interfaceC53449i1) {
        m112792Q(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m112796U(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112789N(oneKeyUniversalOnboardingContextualScreenFragment, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final void m112797V(@NotNull final OneKeyUniversalOnboardingContextualScreenFragment data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1693694675);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1693694675, i15, -1, "com.eg.shareduicomponents.rowonboarding.MiddleSection (OneKeyUniversalOnboardingContextualScreen.kt:252)");
            }
            C21575f.m63405d(m112825l0(data.getTierBadge().getEGDSLoyaltyBadgeFragment().getBadgeText(), interfaceC3048aMo12172C, 0), C76975c.m241308e(357913057, true, new i(data, EnumC52075c.f208134e), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37714x0.m112798W(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: W */
    public static final Unit m112798W(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112797V(oneKeyUniversalOnboardingContextualScreenFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0233  */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m112799X(@org.jetbrains.annotations.NotNull final re.OneKeyUniversalOnboardingContextualScreenFragment r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 965
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C37714x0.m112799X(re.p60, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Y */
    public static final Unit m112800Y() {
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m112801Z(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m112803a0(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, Function0 function0, Function0 function02, Function0 function03, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m112799X(oneKeyUniversalOnboardingContextualScreenFragment, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m112805b0() {
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m112807c0() {
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final void m112809d0(final OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(400464762);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(oneKeyUniversalOnboardingContextualScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(400464762, i15, -1, "com.eg.shareduicomponents.rowonboarding.TierSection (OneKeyUniversalOnboardingContextualScreen.kt:379)");
            }
            EGDSLoyaltyBadgeFragment eGDSLoyaltyBadgeFragment = oneKeyUniversalOnboardingContextualScreenFragment.getTierBadge().getEGDSLoyaltyBadgeFragment();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            Modifier modifierMo7508d = C2024l.f10204a.mo7508d(companion, companion2.m12802e());
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d);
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
            C7810a.m32195a(new AbstractC77610d.Loyalty(C68039o.m213530j(eGDSLoyaltyBadgeFragment.getBadgeTheme()), C68039o.m213521a(eGDSLoyaltyBadgeFragment.getBadgeSize(), EnumC77608b.f316457k)), C3519q2.m15206a(companion, "ContextualScreenOneKeyLoyaltyBadge"), eGDSLoyaltyBadgeFragment.getBadgeText(), null, eGDSLoyaltyBadgeFragment.getAccessibility(), interfaceC3048aMo12172C, AbstractC77610d.Loyalty.f316501e | 3120, 0);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37714x0.m112811e0(oneKeyUniversalOnboardingContextualScreenFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e0 */
    public static final Unit m112811e0(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112809d0(oneKeyUniversalOnboardingContextualScreenFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final void m112813f0(final OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48493w5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2066147500);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(oneKeyUniversalOnboardingContextualScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2066147500, i15, -1, "com.eg.shareduicomponents.rowonboarding.TitleSection (OneKeyUniversalOnboardingContextualScreen.kt:462)");
            }
            EnumC41023d enumC41023dM122892a = C41024e.m122892a(interfaceC3048aMo12172C, 0);
            String title = oneKeyUniversalOnboardingContextualScreenFragment.getTitle();
            EnumC41023d enumC41023d = EnumC41023d.f159815d;
            AbstractC52073a fVar = enumC41023dM122892a == enumC41023d ? new AbstractC52073a.f(EnumC52076d.f208149f, EnumC52075c.f208134e, C33519j.INSTANCE.m99525a(), null, 8, null) : new AbstractC52073a.h(EnumC52076d.f208149f, EnumC52075c.f208134e, C33519j.INSTANCE.m99525a(), null, 8, null);
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            if (enumC41023dM122892a == enumC41023d) {
                interfaceC3048aMo12172C.mo12271u(1803791759);
                fM48493w5 = C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1803793744);
                fM48493w5 = C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            C18465v0.m46468a(title, fVar, C3519q2.m15206a(C1998d1.m7352o(modifierM7573h, 0.0f, 0.0f, 0.0f, fM48493w5, 7, null), "ContextualScreenOneKeyTitle"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37714x0.m112815g0(oneKeyUniversalOnboardingContextualScreenFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g0 */
    public static final Unit m112815g0(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112813f0(oneKeyUniversalOnboardingContextualScreenFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final db3.EGDSColorTheme m112825l0(java.lang.String r3, androidx.compose.runtime.InterfaceC3048a r4, int r5) {
        /*
            r0 = 1682608870(0x644a92e6, float:1.494731E22)
            r4.mo12271u(r0)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L12
            r1 = -1
            java.lang.String r2 = "com.eg.shareduicomponents.rowonboarding.getTierBackgroundColor (OneKeyUniversalOnboardingContextualScreen.kt:224)"
            androidx.compose.runtime.C3049b.m12472S(r0, r5, r1, r2)
        L12:
            r5 = 0
            if (r3 == 0) goto L79
            int r0 = r3.hashCode()
            switch(r0) {
                case -1818443987: goto L62;
                case 2073722: goto L4b;
                case 2225280: goto L34;
                case 1939416652: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L79
        L1d:
            java.lang.String r0 = "Platinum"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L26
            goto L79
        L26:
            r3 = -1633617518(0xffffffff9ea0f992, float:-1.7043879E-20)
            r4.mo12271u(r3)
            db3.c r3 = db3.C21577h.m63412a(r4, r5)
            r4.mo12262r()
            goto L86
        L34:
            java.lang.String r0 = "Gold"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L3d
            goto L79
        L3d:
            r3 = -1633694057(0xffffffff9e9fce97, float:-1.6920223E-20)
            r4.mo12271u(r3)
            db3.c r3 = db3.C21579j.m63414a(r4, r5)
            r4.mo12262r()
            goto L86
        L4b:
            java.lang.String r0 = "Blue"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L54
            goto L79
        L54:
            r3 = -1633838920(0xffffffff9e9d98b8, float:-1.6686185E-20)
            r4.mo12271u(r3)
            db3.c r3 = db3.C21581l.m63416a(r4, r5)
            r4.mo12262r()
            goto L86
        L62:
            java.lang.String r0 = "Silver"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L6b
            goto L79
        L6b:
            r3 = -1633765512(0xffffffff9e9eb778, float:-1.6804782E-20)
            r4.mo12271u(r3)
            db3.c r3 = db3.C21583n.m63418a(r4, r5)
            r4.mo12262r()
            goto L86
        L79:
            r3 = -1633542312(0xffffffff9ea21f58, float:-1.716538E-20)
            r4.mo12271u(r3)
            db3.c r3 = db3.C21581l.m63416a(r4, r5)
            r4.mo12262r()
        L86:
            boolean r5 = androidx.compose.runtime.C3049b.m12463J()
            if (r5 == 0) goto L8f
            androidx.compose.runtime.C3049b.m12471R()
        L8f:
            r4.mo12262r()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C37714x0.m112825l0(java.lang.String, androidx.compose.runtime.a, int):db3.c");
    }

    /* renamed from: x */
    public static final void m112837x(final OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, EnumC52075c enumC52075c, final EnumC41023d enumC41023d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        AbstractC52073a dVar;
        final EnumC52075c enumC52075c2 = enumC52075c;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1124535303);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(oneKeyUniversalOnboardingContextualScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC52075c2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC41023d) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1124535303, i15, -1, "com.eg.shareduicomponents.rowonboarding.BalanceSection (OneKeyUniversalOnboardingContextualScreen.kt:518)");
            }
            OneKeyUniversalOnboardingContextualScreenFragment.BalanceSection balanceSection = oneKeyUniversalOnboardingContextualScreenFragment.getBalanceSection();
            OneKeyUniversalContextualOnboardingBalanceFragment oneKeyUniversalContextualOnboardingBalanceFragment = balanceSection != null ? balanceSection.getOneKeyUniversalContextualOnboardingBalanceFragment() : null;
            if (oneKeyUniversalContextualOnboardingBalanceFragment != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "ContextualScreenOneKeyCashCardTitle");
                String title = oneKeyUniversalContextualOnboardingBalanceFragment.getTitle();
                EnumC41023d enumC41023d2 = EnumC41023d.f159815d;
                AbstractC52073a bVar = enumC41023d == enumC41023d2 ? new AbstractC52073a.b(EnumC52076d.f208148e, enumC52075c2, C33519j.INSTANCE.m99525a(), null, 8, null) : new AbstractC52073a.c(EnumC52076d.f208148e, enumC52075c, C33519j.INSTANCE.m99525a(), null, 8, null);
                int i16 = AbstractC52073a.f208120e;
                C18465v0.m46468a(title, bVar, modifierM15206a, 0, 0, null, interfaceC3048aMo12172C, (i16 << 3) | 384, 56);
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 5, null), "ContextualScreenOneKeyCashCardBalance");
                String balance = oneKeyUniversalContextualOnboardingBalanceFragment.getBalance();
                EnumC52076d enumC52076d = enumC41023d == enumC41023d2 ? EnumC52076d.f208149f : EnumC52076d.f208150g;
                C33519j.Companion companion2 = C33519j.INSTANCE;
                C18465v0.m46468a(balance, new AbstractC52073a.g(enumC52076d, enumC52075c, companion2.m99525a(), null, 8, null), modifierM15206a2, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.g.f208131f << 3, 56);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048aMo12172C.mo12271u(1556070185);
                String str = (String) CollectionsKt.m123361v0(oneKeyUniversalContextualOnboardingBalanceFragment.m202621b());
                Modifier modifierM15206a3 = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 7, null), "ContextualScreenOneKeySubTitle");
                if (enumC41023d == enumC41023d2) {
                    enumC52075c2 = enumC52075c;
                    dVar = new AbstractC52073a.c(EnumC52076d.f208148e, enumC52075c2, companion2.m99525a(), null, 8, null);
                } else {
                    enumC52075c2 = enumC52075c;
                    dVar = new AbstractC52073a.d(EnumC52076d.f208148e, enumC52075c2, companion2.m99525a(), null, 8, null);
                }
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18465v0.m46468a(str, dVar, modifierM15206a3, 0, 0, null, interfaceC3048a2, i16 << 3, 56);
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37714x0.m112838y(oneKeyUniversalOnboardingContextualScreenFragment, enumC52075c2, enumC41023d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m112838y(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, EnumC52075c enumC52075c, EnumC41023d enumC41023d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112837x(oneKeyUniversalOnboardingContextualScreenFragment, enumC52075c, enumC41023d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m112839z(final OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, final EnumC52075c enumC52075c, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-458615179);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(oneKeyUniversalOnboardingContextualScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC52075c) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-458615179, i15, -1, "com.eg.shareduicomponents.rowonboarding.BenefitsSection (OneKeyUniversalOnboardingContextualScreen.kt:495)");
            }
            EnumC41023d enumC41023dM122892a = C41024e.m122892a(interfaceC3048aMo12172C, 0);
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            List<OneKeyUniversalOnboardingContextualScreenFragment.Benefit> listM202241b = oneKeyUniversalOnboardingContextualScreenFragment.m202241b();
            interfaceC3048aMo12172C.mo12271u(-966565366);
            if (listM202241b != null) {
                interfaceC3048aMo12172C.mo12271u(-966564725);
                Iterator<T> it = listM202241b.iterator();
                while (it.hasNext()) {
                    m112787L(((OneKeyUniversalOnboardingContextualScreenFragment.Benefit) it.next()).getOneKeyUniversalContextualOnboardingBenefitFragment(), enumC52075c, enumC41023dM122892a, interfaceC3048aMo12172C, i15 & 112);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37714x0.m112776A(oneKeyUniversalOnboardingContextualScreenFragment, enumC52075c, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
