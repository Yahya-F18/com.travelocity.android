package rr2;

import android.content.res.Resources;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import dq1.C22960f;
import ge.EgdsParagraph;
import ge.EgdsStandardLink;
import ke.UiLinkAction;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.hn0;
import md0.io0;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import qq1.C62915c0;
import qq1.C62940u;
import rr2.C65909g;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import vq1.C78233p;
import z20.AdTransparencyTrigger;

/* compiled from: BrandResultsListingCarsAd.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u00ad\u0001\u0010\u0015\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0083\u0001\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "heading", "paragraph", "linkText", "Lke/s3;", "uiLinkAction", "standardLogoUrl", "darkModeLogoUrl", "badgeText", "Lz20/d;", "adTransparencyTrigger", "badgeAccessibility", "Lkotlin/Function0;", "", "onClick", "onView", "", "viewIndex", "uniqueIdentifier", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lke/s3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz20/d;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/a;III)V", "Ll2/h;", "contentWidth", "Lsb3/d;", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lke/s3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz20/d;Ljava/lang/String;FLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)Lsb3/d;", OTUXParamsKeys.OT_UX_LOGO_URL, "l", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rr2.g */
/* loaded from: classes2.dex */
public final class C65909g {

    /* compiled from: BrandResultsListingCarsAd.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: rr2.g$a */
    public static final class a implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f264764d;

        /* renamed from: e */
        public final /* synthetic */ String f264765e;

        /* renamed from: f */
        public final /* synthetic */ String f264766f;

        /* renamed from: g */
        public final /* synthetic */ UiLinkAction f264767g;

        /* renamed from: h */
        public final /* synthetic */ String f264768h;

        /* renamed from: i */
        public final /* synthetic */ String f264769i;

        /* renamed from: j */
        public final /* synthetic */ String f264770j;

        /* renamed from: k */
        public final /* synthetic */ AdTransparencyTrigger f264771k;

        /* renamed from: l */
        public final /* synthetic */ String f264772l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f264773m;

        /* renamed from: n */
        public final /* synthetic */ Modifier f264774n;

        /* renamed from: o */
        public final /* synthetic */ int f264775o;

        /* renamed from: p */
        public final /* synthetic */ Function0<Unit> f264776p;

        public a(String str, String str2, String str3, UiLinkAction uiLinkAction, String str4, String str5, String str6, AdTransparencyTrigger adTransparencyTrigger, String str7, Function0<Unit> function0, Modifier modifier, int i14, Function0<Unit> function02) {
            this.f264764d = str;
            this.f264765e = str2;
            this.f264766f = str3;
            this.f264767g = uiLinkAction;
            this.f264768h = str4;
            this.f264769i = str5;
            this.f264770j = str6;
            this.f264771k = adTransparencyTrigger;
            this.f264772l = str7;
            this.f264773m = function0;
            this.f264774n = modifier;
            this.f264775o = i14;
            this.f264776p = function02;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m206898h(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m206899g(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(900063422, i15, -1, "com.eg.shareduicomponents.sponsoredcontent.brl.cars.BrandResultsListingCarsAd.<anonymous> (BrandResultsListingCarsAd.kt:72)");
            }
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(C65909g.m206892j(this.f264764d, this.f264765e, this.f264766f, this.f264767g, this.f264768h, this.f264769i, this.f264770j, this.f264771k, this.f264772l, C42759h.m134762p(C42759h.m134762p(BoxWithConstraints.mo7530f() - C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)) - C42759h.m134762p(48)), this.f264773m, interfaceC3048a, 0, 0, 0), null, null, null, EnumC68178c.f272728e, false, false, 110, null);
            Modifier modifierM7573h = C2043r1.m7573h(this.f264774n, 0.0f, 1, null);
            String str = "BRL-AD_" + this.f264775o;
            interfaceC3048a.mo12271u(137930899);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f264776p);
            final Function0<Unit> function0 = this.f264776p;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rr2.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65909g.a.m206898h(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, C78233p.m245735z(modifierM7573h, str, null, false, false, false, null, (Function0) objMo12199O, 62, null), this.f264773m, interfaceC3048a, EGDSCardAttributes.f272704i, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m206899g(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BrandResultsListingCarsAd.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: rr2.g$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f264777d;

        /* renamed from: e */
        public final /* synthetic */ float f264778e;

        /* renamed from: f */
        public final /* synthetic */ String f264779f;

        /* renamed from: g */
        public final /* synthetic */ AdTransparencyTrigger f264780g;

        /* renamed from: h */
        public final /* synthetic */ String f264781h;

        /* renamed from: i */
        public final /* synthetic */ String f264782i;

        /* renamed from: j */
        public final /* synthetic */ String f264783j;

        /* renamed from: k */
        public final /* synthetic */ String f264784k;

        /* renamed from: l */
        public final /* synthetic */ UiLinkAction f264785l;

        /* renamed from: m */
        public final /* synthetic */ String f264786m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f264787n;

        public b(String str, float f14, String str2, AdTransparencyTrigger adTransparencyTrigger, String str3, String str4, String str5, String str6, UiLinkAction uiLinkAction, String str7, Function0<Unit> function0) {
            this.f264777d = str;
            this.f264778e = f14;
            this.f264779f = str2;
            this.f264780g = adTransparencyTrigger;
            this.f264781h = str3;
            this.f264782i = str4;
            this.f264783j = str5;
            this.f264784k = str6;
            this.f264785l = uiLinkAction;
            this.f264786m = str7;
            this.f264787n = function0;
        }

        /* renamed from: i */
        public static final Unit m206902i(UiLinkAction uiLinkAction, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String accessibility = uiLinkAction.getAccessibility();
            if (accessibility == null) {
                accessibility = "";
            }
            C77035t.m241632d0(semantics, accessibility);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m206903k(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (str == null) {
                str = "";
            }
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m206904h(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            float fM134762p;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1230787068, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.brl.cars.CardContent.<anonymous> (BrandResultsListingCarsAd.kt:116)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12809l = companion.m12809l();
            String str = this.f264777d;
            float f14 = this.f264778e;
            String str2 = this.f264779f;
            AdTransparencyTrigger adTransparencyTrigger = this.f264780g;
            String str3 = this.f264781h;
            final String str4 = this.f264782i;
            String str5 = this.f264783j;
            String str6 = this.f264784k;
            final UiLinkAction uiLinkAction = this.f264785l;
            String str7 = this.f264786m;
            Function0<Unit> function0 = this.f264787n;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12809l, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion2);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a.mo12271u(1460066723);
            interfaceC3048a.mo12271u(1460066418);
            boolean z14 = (C2654u.m10476a(interfaceC3048a, 0) || str == null || str.length() == 0) ? false : true;
            interfaceC3048a.mo12262r();
            if (z14) {
                interfaceC3048a.mo12271u(-1982518676);
                C65909g.m206894l(c2038p1.mo7513c(companion2, companion.m12806i()), str, interfaceC3048a, 0);
                fM134762p = C42759h.m134762p(C42759h.m134762p(f14 - C42759h.m134762p(48)) - C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1460073713);
                boolean z15 = (!C2654u.m10476a(interfaceC3048a, 0) || str2 == null || str2.length() == 0) ? false : true;
                interfaceC3048a.mo12262r();
                if (z15) {
                    interfaceC3048a.mo12271u(-1982293492);
                    C65909g.m206894l(c2038p1.mo7513c(companion2, companion.m12806i()), str2, interfaceC3048a, 0);
                    fM134762p = C42759h.m134762p(C42759h.m134762p(f14 - C42759h.m134762p(48)) - C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
                    interfaceC3048a.mo12262r();
                } else {
                    fM134762p = f14;
                }
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C2043r1.m7557A(C2043r1.m7569d(companion2, 0.0f, 1, null), fM134762p), 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a, 54);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7538e);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18400a1.m45686b(str5, AbstractC52077e.i.f208233b, null, null, false, null, null, 0, interfaceC3048a, AbstractC52077e.i.f208242k << 3, 252);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48469t5(interfaceC3048a, i15)), interfaceC3048a, 0);
            C62940u.m195924b(null, null, false, null, null, 0, new EgdsParagraph(str6, io0.f193083i), interfaceC3048a, 0, 63);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12271u(79861077);
            if (uiLinkAction != null) {
                Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, c18518c.m48112A5(interfaceC3048a2, i15), 0.0f, 0.0f, 13, null);
                interfaceC3048a2.mo12271u(-1901735949);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(uiLinkAction);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: rr2.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C65909g.b.m206902i(uiLinkAction, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C62915c0.m195844f(new EgdsStandardLink(str7, false, hn0.f192392h, null, null, new EgdsStandardLink.LinkAction("", uiLinkAction)), function0, C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), 0.0f, null, interfaceC3048a, 0, 24);
                interfaceC3048a2 = interfaceC3048a;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48120B5(interfaceC3048a2, i15)), interfaceC3048a2, 0);
            Modifier modifierMo7513c = c2038p1.mo7513c(companion2, companion.m12809l());
            interfaceC3048a2.mo12271u(1460137421);
            boolean zMo12268t = interfaceC3048a2.mo12268t(str4);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: rr2.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C65909g.b.m206903k(str4, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            C22960f.m67283b(adTransparencyTrigger, str3, C77028m.m241498f(modifierMo7513c, false, (Function1) objMo12199O2, 1, null), c2038p1.mo7513c(companion2, companion.m12809l()), interfaceC3048a2, 0, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m206904h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0130  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m206888f(androidx.compose.p019ui.Modifier r30, @org.jetbrains.annotations.NotNull final java.lang.String r31, @org.jetbrains.annotations.NotNull final java.lang.String r32, @org.jetbrains.annotations.NotNull final java.lang.String r33, ke.UiLinkAction r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, z20.AdTransparencyTrigger r38, java.lang.String r39, kotlin.jvm.functions.Function0<kotlin.Unit> r40, kotlin.jvm.functions.Function0<kotlin.Unit> r41, int r42, int r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46, final int r47) {
        /*
            Method dump skipped, instructions count: 730
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rr2.C65909g.m206888f(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.String, ke.s3, java.lang.String, java.lang.String, java.lang.String, z20.d, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int, int, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m206889g() {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m206890h() {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m206891i(Modifier modifier, String str, String str2, String str3, UiLinkAction uiLinkAction, String str4, String str5, String str6, AdTransparencyTrigger adTransparencyTrigger, String str7, Function0 function0, Function0 function02, int i14, int i15, int i16, int i17, int i18, InterfaceC3048a interfaceC3048a, int i19) {
        m206888f(modifier, str, str2, str3, uiLinkAction, str4, str5, str6, adTransparencyTrigger, str7, function0, function02, i14, i15, interfaceC3048a, C53512x1.m167679a(i16 | 1), C53512x1.m167679a(i17), i18);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final EGDSCardContent m206892j(String str, String str2, String str3, UiLinkAction uiLinkAction, String str4, String str5, String str6, AdTransparencyTrigger adTransparencyTrigger, String str7, float f14, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        Function0<Unit> function02;
        interfaceC3048a.mo12271u(-101375933);
        String str8 = (i16 & 16) != 0 ? null : str4;
        String str9 = (i16 & 32) != 0 ? null : str5;
        String str10 = (i16 & 64) != 0 ? null : str6;
        String str11 = (i16 & 256) != 0 ? null : str7;
        if ((i16 & 1024) != 0) {
            interfaceC3048a.mo12271u(1368480444);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rr2.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65909g.m206893k();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            function02 = (Function0) objMo12199O;
        } else {
            function02 = function0;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-101375933, i14, i15, "com.eg.shareduicomponents.sponsoredcontent.brl.cars.CardContent (BrandResultsListingCarsAd.kt:115)");
        }
        EGDSCardContent eGDSCardContent = new EGDSCardContent(true, null, C76975c.m241308e(-1230787068, true, new b(str8, f14, str9, adTransparencyTrigger, str10, str11, str, str2, uiLinkAction, str3, function02), interfaceC3048a, 54), 2, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSCardContent;
    }

    /* renamed from: k */
    public static final Unit m206893k() {
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m206894l(@NotNull final Modifier modifier, @NotNull final String logoUrl, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(logoUrl, "logoUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2011818110);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(logoUrl) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2011818110, i16, -1, "com.eg.shareduicomponents.sponsoredcontent.brl.cars.LogoImage (BrandResultsListingCarsAd.kt:175)");
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(logoUrl, false, null, false, 14, null);
            EnumC62201c enumC62201c = EnumC62201c.f247586d;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C18399a0.m45666b(remote, modifier, null, new AbstractC62205g.SizeValue(c18518c.m48444q4(interfaceC3048aMo12172C, i17), c18518c.m48444q4(interfaceC3048aMo12172C, i17), null), null, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048aMo12172C, ((i16 << 3) & 112) | 1572864, 0, 8116);
            C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, c18518c.m48120B5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rr2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65909g.m206895m(modifier, logoUrl, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m206895m(Modifier modifier, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m206894l(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
