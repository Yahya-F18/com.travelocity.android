package zr2;

import android.content.Context;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import as2.C5378r;
import coil.compose.AsyncImagePainter;
import coil.compose.C8501a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import dq1.C22960f;
import io.ably.lib.transport.Defaults;
import java.util.UUID;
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
import kotlin.text.StringsKt;
import md3.AbstractC52077e;
import p165d1.C21067m;
import p265g9.C29135a;
import p265g9.InterfaceC29139e;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p396l2.C42759h;
import p469o9.C57178i;
import p509p9.EnumC59715h;
import p658v0.C76975c;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qr2.EnumC62975a;
import sb3.EGDSCardContent;
import z20.AdTransparencyTrigger;
import z20.MarqueeSponsoredContent;
import z20.SponsoredContentLogo;

/* compiled from: Marquee.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\u001a^\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aF\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070\tH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aF\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070\tH\u0001¢\u0006\u0004\b\u0013\u0010\u0012\u001a3\u0010\u0019\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010\u001b\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014H\u0003¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lz20/b1;", "marqueeSponsoredContent", "", "isTablet", "Lkotlin/Function0;", "", "onViewed", "Lkotlin/Function1;", "Lqr2/a;", "Lkotlin/ParameterName;", "name", "actionLocation", "onClick", "o", "(Landroidx/compose/ui/Modifier;Lz20/b1;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Lz20/b1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "z", "", "sponsoredLogoURL", "heading", "paragraph", "logoContentDescription", "t", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "m", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zr2.w */
/* loaded from: classes2.dex */
public final class C88482w {

    /* compiled from: Marquee.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zr2.w$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ MarqueeSponsoredContent f366238d;

        /* renamed from: e */
        public final /* synthetic */ Function1<EnumC62975a, Unit> f366239e;

        /* compiled from: Marquee.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zr2.w$a$a, reason: collision with other inner class name */
        public static final class C90387a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ MarqueeSponsoredContent f366240d;

            /* renamed from: e */
            public final /* synthetic */ String f366241e;

            public C90387a(MarqueeSponsoredContent marqueeSponsoredContent, String str) {
                this.f366240d = marqueeSponsoredContent;
                this.f366241e = str;
            }

            /* renamed from: a */
            public final void m278311a(InterfaceC3048a interfaceC3048a, int i14) {
                SponsoredContentLogo sponsoredContentLogo;
                SponsoredContentLogo.DarkMode darkMode;
                SponsoredContentLogo.Url1 url;
                SponsoredContentLogo sponsoredContentLogo2;
                SponsoredContentLogo.Standard standard;
                SponsoredContentLogo.Url url2;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1682064557, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.marquee.MarqueePhone.<anonymous>.<anonymous>.<anonymous> (Marquee.kt:141)");
                }
                String value = null;
                if (C2654u.m10476a(interfaceC3048a, 0)) {
                    MarqueeSponsoredContent.Logo logo = this.f366240d.getLogo();
                    if (logo != null && (sponsoredContentLogo = logo.getSponsoredContentLogo()) != null && (darkMode = sponsoredContentLogo.getDarkMode()) != null && (url = darkMode.getUrl()) != null) {
                        value = url.getValue();
                    }
                } else {
                    MarqueeSponsoredContent.Logo logo2 = this.f366240d.getLogo();
                    if (logo2 != null && (sponsoredContentLogo2 = logo2.getSponsoredContentLogo()) != null && (standard = sponsoredContentLogo2.getStandard()) != null && (url2 = standard.getUrl()) != null) {
                        value = url2.getValue();
                    }
                }
                C88482w.m278303t(value, this.f366240d.getHeading(), this.f366240d.getParagraph(), this.f366241e, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m278311a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(MarqueeSponsoredContent marqueeSponsoredContent, Function1<? super EnumC62975a, Unit> function1) {
            this.f366238d = marqueeSponsoredContent;
            this.f366239e = function1;
        }

        /* renamed from: a */
        public final void m278310a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            MarqueeSponsoredContent marqueeSponsoredContent;
            Modifier.Companion companion;
            SponsoredContentLogo sponsoredContentLogo;
            SponsoredContentLogo.Standard standard;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-978222792, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.marquee.MarqueePhone.<anonymous> (Marquee.kt:108)");
            }
            MarqueeSponsoredContent marqueeSponsoredContent2 = this.f366238d;
            Function1<EnumC62975a, Unit> function1 = this.f366239e;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion2);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion2);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            MarqueeSponsoredContent.Video video = marqueeSponsoredContent2.getVideo();
            if ((video != null ? video.getSponsoredContentVideo() : null) != null) {
                interfaceC3048a.mo12271u(645311563);
                C5378r.m25041p(null, marqueeSponsoredContent2, function1, interfaceC3048a, 0, 1);
                interfaceC3048a.mo12262r();
                marqueeSponsoredContent = marqueeSponsoredContent2;
                companion = companion2;
            } else {
                interfaceC3048a.mo12271u(645556246);
                marqueeSponsoredContent = marqueeSponsoredContent2;
                C18399a0.m45666b(new AbstractC62206h.Remote(marqueeSponsoredContent2.getImage().getImage().m120543g(), false, null, false, 14, null), C2043r1.m7573h(companion2, 0.0f, 1, null), marqueeSponsoredContent2.getImage().getImage().m120541e(), null, EnumC62199a.f247569f, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a, 1597488, 0, 8104);
                MarqueeSponsoredContent.AdTransparencyTrigger adTransparencyTrigger = marqueeSponsoredContent.getAdTransparencyTrigger();
                AdTransparencyTrigger adTransparencyTrigger2 = adTransparencyTrigger != null ? adTransparencyTrigger.getAdTransparencyTrigger() : null;
                MarqueeSponsoredContent.Badge badge = marqueeSponsoredContent.getBadge();
                String text = badge != null ? badge.getText() : null;
                if (text == null) {
                    text = "";
                }
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                companion = companion2;
                C22960f.m67283b(adTransparencyTrigger2, text, c2024l.mo7508d(C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048a, i15)), companion3.m12801d()), c2024l.mo7508d(C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 0.0f, 0.0f, 14, null), companion3.m12801d()), interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            MarqueeSponsoredContent.Logo logo = marqueeSponsoredContent.getLogo();
            C18436j.m46011a(new EGDSCardContent(true, null, C76975c.m241308e(-1682064557, true, new C90387a(marqueeSponsoredContent, (logo == null || (sponsoredContentLogo = logo.getSponsoredContentLogo()) == null || (standard = sponsoredContentLogo.getStandard()) == null) ? null : standard.getDescription()), interfaceC3048a, 54), 2, null), C2043r1.m7573h(companion, 0.0f, 1, null), interfaceC3048a, EGDSCardContent.f272734d | 48, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m278310a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Marquee.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zr2.w$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ MarqueeSponsoredContent f366242d;

        /* renamed from: e */
        public final /* synthetic */ Function1<EnumC62975a, Unit> f366243e;

        /* compiled from: Marquee.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zr2.w$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ MarqueeSponsoredContent f366244d;

            /* renamed from: e */
            public final /* synthetic */ String f366245e;

            public a(MarqueeSponsoredContent marqueeSponsoredContent, String str) {
                this.f366244d = marqueeSponsoredContent;
                this.f366245e = str;
            }

            /* renamed from: a */
            public final void m278313a(InterfaceC3048a interfaceC3048a, int i14) {
                SponsoredContentLogo sponsoredContentLogo;
                SponsoredContentLogo.DarkMode darkMode;
                SponsoredContentLogo.Url1 url;
                SponsoredContentLogo sponsoredContentLogo2;
                SponsoredContentLogo.Standard standard;
                SponsoredContentLogo.Url url2;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(795878315, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.marquee.MarqueeTablet.<anonymous>.<anonymous>.<anonymous> (Marquee.kt:210)");
                }
                String value = null;
                if (C2654u.m10476a(interfaceC3048a, 0)) {
                    MarqueeSponsoredContent.Logo logo = this.f366244d.getLogo();
                    if (logo != null && (sponsoredContentLogo = logo.getSponsoredContentLogo()) != null && (darkMode = sponsoredContentLogo.getDarkMode()) != null && (url = darkMode.getUrl()) != null) {
                        value = url.getValue();
                    }
                } else {
                    MarqueeSponsoredContent.Logo logo2 = this.f366244d.getLogo();
                    if (logo2 != null && (sponsoredContentLogo2 = logo2.getSponsoredContentLogo()) != null && (standard = sponsoredContentLogo2.getStandard()) != null && (url2 = standard.getUrl()) != null) {
                        value = url2.getValue();
                    }
                }
                C88482w.m278303t(value, this.f366244d.getHeading(), this.f366244d.getParagraph(), this.f366245e, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m278313a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(MarqueeSponsoredContent marqueeSponsoredContent, Function1<? super EnumC62975a, Unit> function1) {
            this.f366242d = marqueeSponsoredContent;
            this.f366243e = function1;
        }

        /* renamed from: a */
        public final void m278312a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            MarqueeSponsoredContent marqueeSponsoredContent;
            Modifier.Companion companion;
            SponsoredContentLogo sponsoredContentLogo;
            SponsoredContentLogo.Standard standard;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2019295444, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.marquee.MarqueeTablet.<anonymous> (Marquee.kt:174)");
            }
            MarqueeSponsoredContent marqueeSponsoredContent2 = this.f366242d;
            Function1<EnumC62975a, Unit> function1 = this.f366243e;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion3.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion2);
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
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion2);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            MarqueeSponsoredContent.Video video = marqueeSponsoredContent2.getVideo();
            if ((video != null ? video.getSponsoredContentVideo() : null) != null) {
                interfaceC3048a.mo12271u(262154977);
                C5378r.m25041p(C2043r1.m7574i(companion2, C42759h.m134762p(300)), marqueeSponsoredContent2, function1, interfaceC3048a, 6, 0);
                interfaceC3048a.mo12262r();
                marqueeSponsoredContent = marqueeSponsoredContent2;
                companion = companion2;
            } else {
                interfaceC3048a.mo12271u(262497062);
                marqueeSponsoredContent = marqueeSponsoredContent2;
                C18399a0.m45666b(new AbstractC62206h.Remote(marqueeSponsoredContent2.getImage().getImage().m120543g(), false, null, false, 14, null), C2043r1.m7569d(C2043r1.m7572g(companion2, 0.583f), 0.0f, 1, null), marqueeSponsoredContent2.getImage().getImage().m120541e(), null, EnumC62199a.f247576m, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a, 1597488, 0, 8104);
                MarqueeSponsoredContent.AdTransparencyTrigger adTransparencyTrigger = marqueeSponsoredContent.getAdTransparencyTrigger();
                AdTransparencyTrigger adTransparencyTrigger2 = adTransparencyTrigger != null ? adTransparencyTrigger.getAdTransparencyTrigger() : null;
                MarqueeSponsoredContent.Badge badge = marqueeSponsoredContent.getBadge();
                String text = badge != null ? badge.getText() : null;
                if (text == null) {
                    text = "";
                }
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                companion = companion2;
                C22960f.m67283b(adTransparencyTrigger2, text, c2024l.mo7508d(C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048a, i15)), companion3.m12801d()), c2024l.mo7508d(C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 0.0f, 0.0f, 14, null), companion3.m12801d()), interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            MarqueeSponsoredContent.Logo logo = marqueeSponsoredContent.getLogo();
            C18436j.m46011a(new EGDSCardContent(true, null, C76975c.m241308e(795878315, true, new a(marqueeSponsoredContent, (logo == null || (sponsoredContentLogo = logo.getSponsoredContentLogo()) == null || (standard = sponsoredContentLogo.getStandard()) == null) ? null : standard.getDescription()), interfaceC3048a, 54), 2, null), C2043r1.m7573h(companion, 0.0f, 1, null), interfaceC3048a, EGDSCardContent.f272734d | 48, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m278312a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m278280A(EnumC62975a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m278281B(Function1 function1) {
        function1.invoke(EnumC62975a.f251223h);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m278282C(Modifier modifier, MarqueeSponsoredContent marqueeSponsoredContent, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m278309z(modifier, marqueeSponsoredContent, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v11, types: [androidx.compose.ui.Modifier] */
    /* renamed from: m */
    public static final void m278296m(final String str, String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC31158c painter;
        final String str3 = str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(231752148);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(231752148, i15, -1, "com.eg.shareduicomponents.sponsoredcontent.marquee.LogoImage (Marquee.kt:258)");
            }
            if (str != null) {
                C57178i.a aVarM178255d = new C57178i.a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).m178255d(str);
                aVarM178255d.m178264m(C18515R.drawable.image__missing__fill);
                aVarM178255d.m178260i(C18515R.drawable.image__missing__fill);
                aVarM178255d.m178273v(EnumC59715h.FILL);
                aVarM178255d.m178254c(false);
                C57178i c57178iM178252a = aVarM178255d.m178252a();
                InterfaceC29139e interfaceC29139eM86713a = (InterfaceC29139e) interfaceC3048aMo12172C.mo12231e(C21585p.m63429j());
                interfaceC3048aMo12172C.mo12271u(116755418);
                if (interfaceC29139eM86713a == null) {
                    interfaceC29139eM86713a = C29135a.m86713a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
                }
                interfaceC3048aMo12172C.mo12262r();
                AsyncImagePainter asyncImagePainterM34558d = C8501a.m34558d(c57178iM178252a, interfaceC29139eM86713a, null, null, null, 0, interfaceC3048aMo12172C, 0, 60);
                if (C21067m.m61966g(asyncImagePainterM34558d.getIntrinsicSize()) < 50.0f) {
                    interfaceC3048aMo12172C.mo12271u(-675389097);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7576k(companion, 0.0f, C42759h.m134762p(50), 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                    AsyncImagePainter.AbstractC8493c abstractC8493cM34535y = asyncImagePainterM34558d.m34535y();
                    AsyncImagePainter.AbstractC8493c.Success success = abstractC8493cM34535y instanceof AsyncImagePainter.AbstractC8493c.Success ? (AsyncImagePainter.AbstractC8493c.Success) abstractC8493cM34535y : null;
                    if (success != null && (painter = success.getPainter()) != null) {
                        long intrinsicSize = painter.getIntrinsicSize();
                        ?? M7589x = C2043r1.m7589x(companion, C42759h.m134762p(C21067m.m61968i(intrinsicSize)), C42759h.m134762p(C21067m.m61966g(intrinsicSize)));
                        if (M7589x != 0) {
                            companion = M7589x;
                        }
                    }
                    ImageKt.m6659a(asyncImagePainterM34558d, str3, FocusableKt.m6657c(modifierM7352o.then(companion), false, null, 3, null), null, null, 0.0f, null, interfaceC3048aMo12172C, i15 & 112, Constants.SWIPE_MIN_DISTANCE);
                    interfaceC3048aMo12172C.mo12262r();
                    str3 = str2;
                } else {
                    interfaceC3048aMo12172C.mo12271u(-674672191);
                    str3 = str2;
                    ImageKt.m6659a(asyncImagePainterM34558d, str3, FocusableKt.m6657c(C2043r1.m7571f(C1998d1.m7352o(C2043r1.m7576k(Modifier.INSTANCE, 0.0f, C42759h.m134762p(50), 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), 0.0f, 1, null), false, null, 3, null), InterfaceC3070c.INSTANCE.m12812o(), InterfaceC3323l.INSTANCE.m14107e(), 0.0f, null, interfaceC3048aMo12172C, (i15 & 112) | 27648, 96);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zr2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88482w.m278297n(str, str3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m278297n(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m278296m(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m278298o(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r17, @org.jetbrains.annotations.NotNull final z20.MarqueeSponsoredContent r18, boolean r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, kotlin.jvm.functions.Function1<? super qr2.EnumC62975a, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zr2.C88482w.m278298o(androidx.compose.ui.Modifier, z20.b1, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m278299p() {
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m278300q(EnumC62975a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final String m278301r() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: s */
    public static final Unit m278302s(Modifier modifier, MarqueeSponsoredContent marqueeSponsoredContent, boolean z14, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m278298o(modifier, marqueeSponsoredContent, z14, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m278303t(final String str, final String str2, final String str3, final String str4, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-468250025);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            str5 = str3;
            i15 |= interfaceC3048aMo12172C.mo12268t(str5) ? 256 : 128;
        } else {
            str5 = str3;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str4) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-468250025, i15, -1, "com.eg.shareduicomponents.sponsoredcontent.marquee.MarqueeContent (Marquee.kt:232)");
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
            m278296m(str, str4, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 6) & 112));
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 7, null);
            C33519j.Companion companion3 = C33519j.INSTANCE;
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(str2, null, false, null, C33519j.m99518h(companion3.m99530f()), 0, 46, null);
            AbstractC52077e.g gVar = AbstractC52077e.g.f208213b;
            int i17 = EGDSTypographyAttributes.f58720g;
            C18400a1.m45685a(modifierM7352o, eGDSTypographyAttributes, gVar, interfaceC3048aMo12172C, (i17 << 3) | (AbstractC52077e.g.f208222k << 6), 0);
            interfaceC3048aMo12172C.mo12271u(-1460710188);
            if (!StringsKt.m130339n0(str5)) {
                C18400a1.m45685a(C1998d1.m7352o(companion, 0.0f, c18518c.m48461s5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), new EGDSTypographyAttributes(str5, null, false, null, C33519j.m99518h(companion3.m99530f()), 0, 46, null), AbstractC52077e.p.f208300b, interfaceC3048aMo12172C, (i17 << 3) | (AbstractC52077e.p.f208309k << 6), 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zr2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88482w.m278304u(str, str2, str3, str4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m278304u(String str, String str2, String str3, String str4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m278303t(str, str2, str3, str4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m278305v(androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final z20.MarqueeSponsoredContent r21, kotlin.jvm.functions.Function1<? super qr2.EnumC62975a, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zr2.C88482w.m278305v(androidx.compose.ui.Modifier, z20.b1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m278306w(Function1 function1) {
        function1.invoke(EnumC62975a.f251223h);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m278307x(Modifier modifier, MarqueeSponsoredContent marqueeSponsoredContent, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m278305v(modifier, marqueeSponsoredContent, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m278308y(EnumC62975a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m278309z(androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final z20.MarqueeSponsoredContent r21, kotlin.jvm.functions.Function1<? super qr2.EnumC62975a, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zr2.C88482w.m278309z(androidx.compose.ui.Modifier, z20.b1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }
}
