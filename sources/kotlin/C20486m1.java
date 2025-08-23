package kotlin;

import android.content.Context;
import android.os.Build;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18518c;
import gd3.EGDSIconSpotlightAttributes;
import io.ably.lib.transport.Defaults;
import kotlin.C20486m1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p607t1.C71326e;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import qr1.C62963h;
import rr1.AbstractC65899b;
import rr1.IconVO;
import rr1.IllustrationVO;
import rr1.MarkVO;
import s72.C68031g;
import s72.C68032h;
import sb3.EnumC68177b;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;

/* compiled from: SharedUIMessagingCard.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\u001aõ\u0001\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a-\u0010\u001d\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a!\u0010\u001f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u0019\u0010!\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b!\u0010\"\u001a{\u0010$\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b$\u0010%\u001a9\u0010)\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010&\u001a\u0004\u0018\u00010\u00022\u0006\u0010'\u001a\u00020\u00022\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b)\u0010*\u001a\u0017\u0010+\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0002H\u0007¢\u0006\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "heading", GrowthMobileProviderImpl.MESSAGE, "Lrr1/b;", "graphic", "Lkotlin/Function0;", "", "onClick", "", "showBorder", "linkText", "secondaryLinkText", "dismissLinkText", "primaryLinkAction", "secondaryLinkAction", "dismissLinkAction", "externalImageUrl", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "iconData", "primaryLinkAccessibility", "secondaryLinkAccessibility", "dismissLinkAccessibility", "Lsb3/b;", "background", "isThemeBase", "z", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lrr1/b;Lkotlin/jvm/functions/Function0;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsb3/b;ZLandroidx/compose/runtime/a;III)V", "F", "(Ljava/lang/String;Lrr1/b;Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)V", "H", "(Landroidx/compose/ui/Modifier;Lrr1/b;Landroidx/compose/runtime/a;II)V", "r", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)V", "primaryLinkText", "t", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "linkAccessibility", "testTag", "linkAction", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "o", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cq1.m1 */
/* loaded from: classes18.dex */
public final class C20486m1 {

    /* compiled from: SharedUIMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cq1.m1$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f70385d;

        /* renamed from: e */
        public final /* synthetic */ String f70386e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f70387f;

        /* renamed from: g */
        public final /* synthetic */ String f70388g;

        /* renamed from: h */
        public final /* synthetic */ String f70389h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f70390i;

        /* renamed from: j */
        public final /* synthetic */ String f70391j;

        /* renamed from: k */
        public final /* synthetic */ String f70392k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f70393l;

        public a(String str, String str2, Function0<Unit> function0, String str3, String str4, Function0<Unit> function02, String str5, String str6, Function0<Unit> function03) {
            this.f70385d = str;
            this.f70386e = str2;
            this.f70387f = function0;
            this.f70388g = str3;
            this.f70389h = str4;
            this.f70390i = function02;
            this.f70391j = str5;
            this.f70392k = str6;
            this.f70393l = function03;
        }

        /* renamed from: a */
        public final void m59758a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2087687284, i14, -1, "com.eg.shareduicomponents.common.composable.InlineLinks.<anonymous> (SharedUIMessagingCard.kt:219)");
            }
            C20486m1.m59753v(this.f70385d, this.f70386e, "SharedUIMessagingCardPrimaryLink", this.f70387f, interfaceC3048a, 384);
            C20486m1.m59753v(this.f70388g, this.f70389h, "SharedUIMessagingCardSecondaryLink", this.f70390i, interfaceC3048a, 384);
            C20486m1.m59753v(this.f70391j, this.f70392k, "SharedUIMessagingCardDismissLink", this.f70393l, interfaceC3048a, 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m59758a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SharedUIMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cq1.m1$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f70394d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC65899b f70395e;

        /* renamed from: f */
        public final /* synthetic */ Icon f70396f;

        /* renamed from: g */
        public final /* synthetic */ String f70397g;

        /* renamed from: h */
        public final /* synthetic */ String f70398h;

        /* renamed from: i */
        public final /* synthetic */ String f70399i;

        /* renamed from: j */
        public final /* synthetic */ String f70400j;

        /* renamed from: k */
        public final /* synthetic */ String f70401k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f70402l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f70403m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f70404n;

        /* renamed from: o */
        public final /* synthetic */ String f70405o;

        /* renamed from: p */
        public final /* synthetic */ String f70406p;

        /* renamed from: q */
        public final /* synthetic */ String f70407q;

        public b(String str, AbstractC65899b abstractC65899b, Icon icon, String str2, String str3, String str4, String str5, String str6, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, String str7, String str8, String str9) {
            this.f70394d = str;
            this.f70395e = abstractC65899b;
            this.f70396f = icon;
            this.f70397g = str2;
            this.f70398h = str3;
            this.f70399i = str4;
            this.f70400j = str5;
            this.f70401k = str6;
            this.f70402l = function0;
            this.f70403m = function02;
            this.f70404n = function03;
            this.f70405o = str7;
            this.f70406p = str8;
            this.f70407q = str9;
        }

        /* renamed from: i */
        public static final Unit m59761i(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m59762k(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m59763h(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Modifier.Companion companion;
            String str;
            String str2;
            Function0<Unit> function0;
            Function0<Unit> function02;
            String str3;
            String str4;
            boolean z14;
            String str5;
            String str6;
            Function0<Unit> function03;
            int i16;
            int i17;
            InterfaceC0016l interfaceC0016l;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-241195243, i15, -1, "com.eg.shareduicomponents.common.composable.SharedUIMessagingCard.<anonymous> (SharedUIMessagingCard.kt:93)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion2, it);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion3.m12806i();
            String str7 = this.f70394d;
            AbstractC65899b abstractC65899b = this.f70395e;
            Icon icon = this.f70396f;
            final String str8 = this.f70397g;
            final String str9 = this.f70398h;
            String str10 = this.f70399i;
            String str11 = this.f70400j;
            String str12 = this.f70401k;
            Function0<Unit> function04 = this.f70402l;
            Function0<Unit> function05 = this.f70403m;
            Function0<Unit> function06 = this.f70404n;
            String str13 = this.f70405o;
            String str14 = this.f70406p;
            String str15 = this.f70407q;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C20486m1.m59725F(str7, abstractC65899b, icon, interfaceC3048a, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), companion3.m12808k(), interfaceC3048a, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion2);
            Function0<InterfaceC3377c> function0M14357a2 = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = aVar.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, aVar.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(-1809771027);
            if (str8 == null || StringsKt.m130339n0(str8)) {
                companion = companion2;
                str = str11;
                str2 = str12;
                function0 = function04;
                function02 = function05;
                str3 = str13;
                str4 = str14;
                z14 = false;
                str5 = str15;
                str6 = str10;
                function03 = function06;
                i16 = 1;
                i17 = 3;
                interfaceC0016l = null;
            } else {
                str = str11;
                function0 = function04;
                function02 = function05;
                str2 = str12;
                str3 = str13;
                str4 = str14;
                str6 = str10;
                function03 = function06;
                companion = companion2;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48469t5(interfaceC3048a, C18518c.f60318b), 7, null), "SharedUIMessagingCardHeading");
                interfaceC3048a.mo12271u(-1809762346);
                boolean zMo12268t = interfaceC3048a.mo12268t(str8);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: cq1.n1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C20486m1.b.m59761i(str8, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                i16 = 1;
                i17 = 3;
                interfaceC0016l = null;
                z14 = false;
                str5 = str15;
                C18465v0.m46468a(str8, new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), FocusableKt.m6657c(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), false, null, 3, null), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1809752701);
            if (str9.length() > 0) {
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                interfaceC3048a.mo12271u(-1809746770);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(str9);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: cq1.o1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C20486m1.b.m59762k(str9, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C18465v0.m46468a(str9, cVar, FocusableKt.m6657c(C77028m.m241498f(companion, z14, (Function1) objMo12199O2, i16, interfaceC0016l), z14, interfaceC0016l, i17, interfaceC0016l), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
            }
            interfaceC3048a.mo12262r();
            C20486m1.m59751t(str6, str, str2, function0, function02, function03, str3, str4, str5, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m59763h(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m59720A() {
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m59721B() {
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m59722C() {
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m59723D(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m59724E(Modifier modifier, String str, String str2, AbstractC65899b abstractC65899b, Function0 function0, boolean z14, String str3, String str4, String str5, Function0 function02, Function0 function03, Function0 function04, String str6, Icon icon, String str7, String str8, String str9, EnumC68177b enumC68177b, boolean z15, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m59757z(modifier, str, str2, abstractC65899b, function0, z14, str3, str4, str5, function02, function03, function04, str6, icon, str7, str8, str9, enumC68177b, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m59725F(final String str, final AbstractC65899b abstractC65899b, final Icon icon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1652067571);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC65899b) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(icon) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1652067571, i15, -1, "com.eg.shareduicomponents.common.composable.StartImage (SharedUIMessagingCard.kt:133)");
            }
            if (abstractC65899b instanceof MarkVO) {
                interfaceC3048aMo12172C.mo12271u(-415734945);
                MarkVO markVO = (MarkVO) abstractC65899b;
                int id4 = markVO.getId();
                String contentDescription = markVO.getContentDescription();
                if (contentDescription == null) {
                    contentDescription = "";
                }
                String str2 = contentDescription;
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(companion, false, null, 3, null), "SharedUIMessagingCardMark");
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C18430g0.m45932a(id4, C2043r1.m7587v(modifierM15206a, c18518c.m48354f2(interfaceC3048aMo12172C, i16)), str2, interfaceC3048aMo12172C, 0, 0);
                C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC65899b instanceof IconVO) {
                interfaceC3048aMo12172C.mo12271u(-415322583);
                m59727H(null, abstractC65899b, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
            } else if ((abstractC65899b instanceof IllustrationVO) && ((IllustrationVO) abstractC65899b).getId() != 0) {
                interfaceC3048aMo12172C.mo12271u(-415168823);
                m59727H(null, abstractC65899b, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
            } else if (str == null || StringsKt.m130339n0(str)) {
                interfaceC3048aMo12172C.mo12271u(-290467219);
                m59749r(icon, interfaceC3048aMo12172C, (i15 >> 6) & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-415044358);
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(str, false, null, false, 14, null);
                C18518c c18518c2 = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                AbstractC62205g.SizeValue sizeValue = new AbstractC62205g.SizeValue(c18518c2.m48354f2(interfaceC3048aMo12172C, i17), c18518c2.m48354f2(interfaceC3048aMo12172C, i17), null);
                EnumC62201c enumC62201c = EnumC62201c.f247586d;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18399a0.m45666b(remote, FocusableKt.m6657c(C3519q2.m15206a(companion2, "SharedUIMessagingCardIconRemote"), false, null, 3, null), null, sizeValue, null, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1572912, 0, 8116);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c2.m48120B5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cq1.l1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20486m1.m59726G(str, abstractC65899b, icon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m59726G(String str, AbstractC65899b abstractC65899b, Icon icon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m59725F(str, abstractC65899b, icon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m59727H(Modifier modifier, final AbstractC65899b abstractC65899b, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-707419253);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(abstractC65899b) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-707419253, i16, -1, "com.eg.shareduicomponents.common.composable.StartImageIconSpotlight (SharedUIMessagingCard.kt:172)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "SharedUIMessagingCardIcon");
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM6657c = FocusableKt.m6657c(C2043r1.m7587v(modifierM15206a, c18518c.m48354f2(interfaceC3048aMo12172C, i18)), false, null, 3, null);
            int id4 = abstractC65899b.getId();
            String contentDescription = abstractC65899b.getContentDescription();
            if (contentDescription == null) {
                contentDescription = "";
            }
            C18472z.m46564b(new EGDSIconSpotlightAttributes(id4, false, contentDescription, null, 10, null), modifierM6657c, interfaceC3048aMo12172C, 0, 0);
            C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, c18518c.m48120B5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cq1.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20486m1.m59728I(modifier3, abstractC65899b, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m59728I(Modifier modifier, AbstractC65899b abstractC65899b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m59727H(modifier, abstractC65899b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m59746o(@NotNull final String message, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AccessibilityEvent accessibilityEventObtain;
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1993676267);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(message) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1993676267, i15, -1, "com.eg.shareduicomponents.common.composable.AnnounceAccessibilityEvent (SharedUIMessagingCard.kt:269)");
            }
            Object systemService = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getApplicationContext().getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
            Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            interfaceC3048aMo12172C.mo12271u(1880050126);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.valueOf(accessibilityManager.isEnabled()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1880054013);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: cq1.i1
                    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                    public final void onAccessibilityStateChanged(boolean z14) {
                        C20486m1.m59747p(interfaceC53449i1, z14);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            accessibilityManager.addAccessibilityStateChangeListener((AccessibilityManager.AccessibilityStateChangeListener) objMo12199O2);
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                if (Build.VERSION.SDK_INT >= 30) {
                    accessibilityEventObtain = C20517x0.m59839a();
                    accessibilityEventObtain.setEventType(Http2.INITIAL_MAX_FRAME_SIZE);
                    accessibilityEventObtain.getText().add(message);
                } else {
                    accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(Http2.INITIAL_MAX_FRAME_SIZE);
                    accessibilityEventObtain.getText().add(message);
                }
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cq1.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20486m1.m59748q(message, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final void m59747p(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: q */
    public static final Unit m59748q(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m59746o(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m59749r(final Icon icon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-986281720);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-986281720, i15, -1, "com.eg.shareduicomponents.common.composable.CardLeftIcon (SharedUIMessagingCard.kt:187)");
            }
            if (icon != null) {
                Integer numM195972m = C62963h.m195972m(icon.getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12271u(1872176730);
                if (numM195972m != null) {
                    C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0), icon.getSize() != null ? C68031g.m213507b(icon.getSize()) : EnumC59867a.f237979j, null, icon.getDescription(), C68032h.m213511b(icon.getTheme()), interfaceC3048aMo12172C, 0, 4);
                    C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cq1.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20486m1.m59750s(icon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m59750s(Icon icon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m59749r(icon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f1  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m59751t(final java.lang.String r22, final java.lang.String r23, final java.lang.String r24, final kotlin.jvm.functions.Function0<kotlin.Unit> r25, final kotlin.jvm.functions.Function0<kotlin.Unit> r26, final kotlin.jvm.functions.Function0<kotlin.Unit> r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C20486m1.m59751t(java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m59752u(String str, String str2, String str3, Function0 function0, Function0 function02, Function0 function03, String str4, String str5, String str6, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m59751t(str, str2, str3, function0, function02, function03, str4, str5, str6, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m59753v(final String str, final String str2, final String str3, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(931488896);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(931488896, i15, -1, "com.eg.shareduicomponents.common.composable.LinkButton (SharedUIMessagingCard.kt:246)");
            }
            if (str == null || StringsKt.m130339n0(str)) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                int i16 = i15;
                AbstractC72106j.c cVar = new AbstractC72106j.c(str, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), str3);
                interfaceC3048aMo12172C.mo12271u(-2022276137);
                boolean z14 = (i16 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: cq1.z0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C20486m1.m59754w(str2, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
                if (str2 != null) {
                    FocusableKt.m6657c(modifierM241498f, false, null, 3, null);
                }
                interfaceC3048aMo12172C.mo12271u(-2022265855);
                boolean z15 = (i16 & 7168) == 2048;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: cq1.a1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C20486m1.m59755x(function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18409b0.m45711a(cVar, modifierM241498f, (Function0) objMo12199O2, false, interfaceC3048a2, AbstractC72106j.c.f289105k, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cq1.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20486m1.m59756y(str, str2, str3, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m59754w(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str != null) {
            C77035t.m241632d0(semantics, str);
        }
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m59755x(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m59756y(String str, String str2, String str3, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m59753v(str, str2, str3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:284:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012a  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m59757z(androidx.compose.p019ui.Modifier r38, final java.lang.String r39, @org.jetbrains.annotations.NotNull final java.lang.String r40, rr1.AbstractC65899b r41, final kotlin.jvm.functions.Function0<kotlin.Unit> r42, boolean r43, java.lang.String r44, java.lang.String r45, java.lang.String r46, kotlin.jvm.functions.Function0<kotlin.Unit> r47, kotlin.jvm.functions.Function0<kotlin.Unit> r48, kotlin.jvm.functions.Function0<kotlin.Unit> r49, java.lang.String r50, com.bex.graphqlmodels.egds.fragment.Icon r51, java.lang.String r52, java.lang.String r53, java.lang.String r54, sb3.EnumC68177b r55, boolean r56, androidx.compose.runtime.InterfaceC3048a r57, final int r58, final int r59, final int r60) {
        /*
            Method dump skipped, instructions count: 1132
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C20486m1.m59757z(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, rr1.b, kotlin.jvm.functions.Function0, boolean, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.lang.String, com.bex.graphqlmodels.egds.fragment.Icon, java.lang.String, java.lang.String, java.lang.String, sb3.b, boolean, androidx.compose.runtime.a, int, int, int):void");
    }
}
