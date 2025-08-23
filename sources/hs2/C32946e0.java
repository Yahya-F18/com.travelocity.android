package hs2;

import android.content.Context;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6420a;
import bd3.AbstractC6422c;
import coil.compose.AsyncImagePainter;
import coil.compose.C8501a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import db3.C21585p;
import dq1.C22960f;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p265g9.C29135a;
import p265g9.InterfaceC29139e;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.C42769r;
import p469o9.C57178i;
import p509p9.EnumC59715h;
import p658v0.C76975c;
import pr2.EnumC60905a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62203e;
import sb3.EGDSCardContent;
import vq1.C78219b;
import vq1.C78233p;
import vq1.ComposableSize;
import wa3.C79048f;
import xa3.C81911b;
import z20.AdTransparencyTrigger;

/* compiled from: SponsoredContentImageGallery.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\u001a¯\u0001\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0019\u001a\u00020\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001aK\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a'\u0010\u001e\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a-\u0010 \u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b \u0010!\u001aO\u0010#\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00172\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b#\u0010$\u001aO\u0010%\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00172\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b%\u0010$¨\u0006)²\u0006\u000e\u0010'\u001a\u00020&8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010(\u001a\u00020&8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "heading", "paragraph", "Landroidx/compose/ui/Modifier;", "modifier", "", "imageUrls", "subTitles", "descriptions", "standardLogoUrl", "darkModeLogoUrl", "Lpr2/a;", "imageTileLayout", "Lz20/d;", "adTransparencyTrigger", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "Lkotlin/Function0;", "", "onClick", "onView", "y", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lpr2/a;Lz20/d;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "Ln0/i1;", "", "seeState", "Q", "(Ln0/i1;Lkotlin/jvm/functions/Function0;)V", "u", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz20/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "sponsoredLogoURL", "N", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "w", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "isTabletMode", "q", "(ZLjava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "s", "", "videoCardWidth", "videoCardHeight", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hs2.e0 */
/* loaded from: classes2.dex */
public final class C32946e0 {

    /* compiled from: SponsoredContentImageGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hs2.e0$a */
    public static final class a implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<String> f124194d;

        /* renamed from: e */
        public final /* synthetic */ int f124195e;

        /* renamed from: f */
        public final /* synthetic */ List<String> f124196f;

        /* renamed from: g */
        public final /* synthetic */ boolean f124197g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f124198h;

        /* renamed from: i */
        public final /* synthetic */ List<String> f124199i;

        public a(List<String> list, int i14, List<String> list2, boolean z14, Function0<Unit> function0, List<String> list3) {
            this.f124194d = list;
            this.f124195e = i14;
            this.f124196f = list2;
            this.f124197g = z14;
            this.f124198h = function0;
            this.f124199i = list3;
        }

        /* renamed from: a */
        public final void m97782a(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-979225479, i15, -1, "com.eg.shareduicomponents.sponsoredcontent.sponsoredcontentimagegallery.DestinationExperienceSubTitleContent.<anonymous>.<anonymous>.<anonymous> (SponsoredContentImageGallery.kt:326)");
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(this.f124194d.get(this.f124195e), false, null, false, 14, null);
            String str = this.f124196f.get(this.f124195e);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18399a0.m45666b(remote, C2043r1.m7573h(companion, 0.0f, 1, null), str, null, this.f124197g ? EnumC62199a.f247568e : EnumC62199a.f247573j, new EGDSImageRoundCorner(EnumC62203e.f247605f, null, 2, null), null, 0, false, this.f124198h, null, null, null, interfaceC3048a, 196656, 0, 7624);
            C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.a("", this.f124199i.get(this.f124195e))), C3080h.m12843a(C2043r1.m7574i(C2043r1.m7569d(companion, 0.0f, 1, null), C42759h.m134762p(BoxWithConstraints.mo7530f() * (this.f124197g ? 0.42857143f : 1.3333334f))), C2329e.m8720d(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b))), null, interfaceC3048a, AbstractC6422c.a.f33425b, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m97782a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SponsoredContentImageGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hs2.e0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<String> f124200d;

        /* renamed from: e */
        public final /* synthetic */ int f124201e;

        /* renamed from: f */
        public final /* synthetic */ List<String> f124202f;

        /* renamed from: g */
        public final /* synthetic */ boolean f124203g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f124204h;

        public b(List<String> list, int i14, List<String> list2, boolean z14, Function0<Unit> function0) {
            this.f124200d = list;
            this.f124201e = i14;
            this.f124202f = list2;
            this.f124203g = z14;
            this.f124204h = function0;
        }

        /* renamed from: a */
        public final void m97783a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-79730575, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.sponsoredcontentimagegallery.LodgingPdpPartnerGallerySubTitleContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SponsoredContentImageGallery.kt:385)");
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(this.f124200d.get(this.f124201e), false, null, false, 14, null);
            EnumC62201c enumC62201c = EnumC62201c.f247586d;
            C18399a0.m45666b(remote, C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), this.f124202f.get(this.f124201e), new AbstractC62205g.FillMaxWidth(0.0f, 1, null), this.f124203g ? EnumC62199a.f247568e : EnumC62199a.f247569f, new EGDSImageRoundCorner(EnumC62203e.f247605f, null, 2, null), enumC62201c, 0, false, this.f124204h, null, null, null, interfaceC3048a, 1769520, 0, 7552);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m97783a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SponsoredContentImageGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hs2.e0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f124205d;

        /* renamed from: e */
        public final /* synthetic */ String f124206e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f124207f;

        /* renamed from: g */
        public final /* synthetic */ String f124208g;

        /* renamed from: h */
        public final /* synthetic */ String f124209h;

        /* renamed from: i */
        public final /* synthetic */ AdTransparencyTrigger f124210i;

        public c(String str, String str2, Function0<Unit> function0, String str3, String str4, AdTransparencyTrigger adTransparencyTrigger) {
            this.f124205d = str;
            this.f124206e = str2;
            this.f124207f = function0;
            this.f124208g = str3;
            this.f124209h = str4;
            this.f124210i = adTransparencyTrigger;
        }

        /* renamed from: a */
        public final void m97784a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-32835835, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.sponsoredcontentimagegallery.LogoContent.<anonymous>.<anonymous> (SponsoredContentImageGallery.kt:215)");
            }
            String str = this.f124205d;
            String str2 = this.f124206e;
            Function0<Unit> function0 = this.f124207f;
            String str3 = this.f124208g;
            String str4 = this.f124209h;
            AdTransparencyTrigger adTransparencyTrigger = this.f124210i;
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(C2038p1.f10238a, companion, 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            if (!C2654u.m10476a(interfaceC3048a, 0)) {
                str3 = str4;
            }
            C32946e0.m97752N(str3, function0, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a4);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            C22960f.m67283b(adTransparencyTrigger, "Ad", null, null, interfaceC3048a, 48, 12);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            C32946e0.m97778w(str, str2, function0, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m97784a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SponsoredContentImageGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hs2.e0$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f124211a;

        static {
            int[] iArr = new int[EnumC60905a.values().length];
            try {
                iArr[EnumC60905a.f242448e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC60905a.f242447d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f124211a = iArr;
        }
    }

    /* renamed from: A */
    public static final int m97739A(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: B */
    public static final void m97740B(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: C */
    public static final Unit m97741C(InterfaceC53449i1 interfaceC53449i1, Function0 function0) {
        if (!((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            function0.invoke();
        }
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m97742D(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m97740B(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m97751M(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Modifier m97743E(String str, final InterfaceC53449i1 interfaceC53449i1, final Function0 function0, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C78219b.m245650d(conditional, str, null, 0.0f, false, 0L, new Function0() { // from class: hs2.c0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C32946e0.m97744F(interfaceC53449i1, function0);
            }
        }, 30, null);
    }

    /* renamed from: F */
    public static final Unit m97744F(InterfaceC53449i1 interfaceC53449i1, Function0 function0) {
        m97755Q(interfaceC53449i1, function0);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Modifier m97745G(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, final InterfaceC53449i1 interfaceC53449i1, final Function0 function0, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C78233p.m245735z(conditional, "DestinationExperienceGalleryAd", new ComposableSize(m97739A(interfaceC53434f1), m97750L(interfaceC53434f12)), false, true, false, null, new Function0() { // from class: hs2.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C32946e0.m97746H(interfaceC53449i1, function0);
            }
        }, 48, null);
    }

    /* renamed from: H */
    public static final Unit m97746H(InterfaceC53449i1 interfaceC53449i1, Function0 function0) {
        m97755Q(interfaceC53449i1, function0);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m97747I(String str, String str2, Modifier modifier, List list, List list2, List list3, String str3, String str4, EnumC60905a enumC60905a, AdTransparencyTrigger adTransparencyTrigger, String str5, Function0 function0, Function0 function02, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m97780y(str, str2, modifier, list, list2, list3, str3, str4, enumC60905a, adTransparencyTrigger, str5, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m97748J() {
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final InterfaceC53449i1 m97749K() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: L */
    public static final int m97750L(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: M */
    public static final void m97751M(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [androidx.compose.ui.Modifier] */
    /* renamed from: N */
    public static final void m97752N(final String str, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier modifierM7571f;
        AbstractC31158c painter;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1606854440);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1606854440, i15, -1, "com.eg.shareduicomponents.sponsoredcontent.sponsoredcontentimagegallery.SponsoredContentImageGalleryLogoContent (SponsoredContentImageGallery.kt:241)");
            }
            if (str == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hs2.t
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C32946e0.m97753O(str, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            C57178i.a aVarM178255d = new C57178i.a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).m178255d(str);
            aVarM178255d.m178264m(C18515R.drawable.image__missing__fill);
            aVarM178255d.m178260i(C18515R.drawable.image__missing__fill);
            aVarM178255d.m178273v(EnumC59715h.FILL);
            aVarM178255d.m178254c(false);
            C57178i c57178iM178252a = aVarM178255d.m178252a();
            InterfaceC29139e interfaceC29139eM86713a = (InterfaceC29139e) interfaceC3048aMo12172C.mo12231e(C21585p.m63429j());
            interfaceC3048aMo12172C.mo12271u(-1549425646);
            if (interfaceC29139eM86713a == null) {
                interfaceC29139eM86713a = C29135a.m86713a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            }
            interfaceC3048aMo12172C.mo12262r();
            AsyncImagePainter asyncImagePainterM34558d = C8501a.m34558d(c57178iM178252a, interfaceC29139eM86713a, null, null, null, 0, interfaceC3048aMo12172C, 0, 60);
            float fM61966g = C21067m.m61966g(asyncImagePainterM34558d.getIntrinsicSize());
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            boolean z14 = fM61966g <= c18518c.m48444q4(interfaceC3048aMo12172C, i16);
            InterfaceC3070c interfaceC3070cM12812o = InterfaceC3070c.INSTANCE.m12812o();
            InterfaceC3323l interfaceC3323lM14107e = InterfaceC3323l.INSTANCE.m14107e();
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-787190983);
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7576k(C1998d1.m7350m(C79048f.m248150d(companion, onClick, null, 2, null), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 1, null), 0.0f, c18518c.m48444q4(interfaceC3048aMo12172C, i16), 1, null), "sponsorLogoUrlTestTag");
                AsyncImagePainter.AbstractC8493c abstractC8493cM34535y = asyncImagePainterM34558d.m34535y();
                AsyncImagePainter.AbstractC8493c.Success success = abstractC8493cM34535y instanceof AsyncImagePainter.AbstractC8493c.Success ? (AsyncImagePainter.AbstractC8493c.Success) abstractC8493cM34535y : null;
                if (success != null && (painter = success.getPainter()) != null) {
                    long intrinsicSize = painter.getIntrinsicSize();
                    ?? M7589x = C2043r1.m7589x(companion, C42759h.m134762p(C21067m.m61968i(intrinsicSize)), C42759h.m134762p(C21067m.m61966g(intrinsicSize)));
                    if (M7589x != 0) {
                        companion = M7589x;
                    }
                }
                modifierM7571f = modifierM15206a.then(companion);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-786597209);
                modifierM7571f = C2043r1.m7571f(C3519q2.m15206a(C2043r1.m7576k(C1998d1.m7350m(C79048f.m248150d(Modifier.INSTANCE, onClick, null, 2, null), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 1, null), 0.0f, c18518c.m48444q4(interfaceC3048aMo12172C, i16), 1, null), "sponsorLogoUrlTestTag"), 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12262r();
            }
            ImageKt.m6659a(asyncImagePainterM34558d, null, modifierM7571f, interfaceC3070cM12812o, interfaceC3323lM14107e, 0.0f, null, interfaceC3048aMo12172C, 27696, 96);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: hs2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32946e0.m97754P(str, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m97753O(String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97752N(str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m97754P(String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97752N(str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m97755Q(InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function0) {
        if (!interfaceC53449i1.getValue().booleanValue()) {
            function0.invoke();
        }
        interfaceC53449i1.setValue(Boolean.TRUE);
    }

    /* renamed from: q */
    public static final void m97772q(final boolean z14, @NotNull final List<String> list, @NotNull final List<String> list2, @NotNull final List<String> list3, @NotNull final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        boolean z15;
        int i15;
        List<String> imageUrls = list;
        List<String> subTitles = list2;
        List<String> descriptions = list3;
        Function0<Unit> onClick = function0;
        Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
        Intrinsics.checkNotNullParameter(subTitles, "subTitles");
        Intrinsics.checkNotNullParameter(descriptions, "descriptions");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1759123589);
        if ((i14 & 6) == 0) {
            z15 = z14;
            i15 = (interfaceC3048aMo12172C.mo12274v(z15) ? 4 : 2) | i14;
        } else {
            z15 = z14;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(imageUrls) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(subTitles) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(descriptions) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1759123589, i15, -1, "com.eg.shareduicomponents.sponsoredcontent.sponsoredcontentimagegallery.DestinationExperienceSubTitleContent (SponsoredContentImageGallery.kt:314)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "DEGTitleTestTag");
            int i16 = 0;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-67234252);
            for (int size = subTitles.size(); i16 < size; size = size) {
                List<String> list4 = subTitles;
                List<String> list5 = descriptions;
                boolean z16 = z15;
                int i17 = i16;
                C2027m.m7517a(InterfaceC2035o1.m7538e(c2038p1, Modifier.INSTANCE, 1.0f, false, 2, null), null, false, C76975c.m241308e(-979225479, true, new a(imageUrls, i17, list5, z16, onClick, list4), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 6);
                i16 = i17 + 1;
                z15 = z14;
                imageUrls = list;
                subTitles = list2;
                descriptions = list3;
                onClick = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hs2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32946e0.m97773r(z14, list, list2, list3, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m97773r(boolean z14, List list, List list2, List list3, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97772q(z14, list, list2, list3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* renamed from: s */
    public static final void m97774s(final boolean z14, @NotNull final List<String> list, @NotNull final List<String> subTitles, @NotNull final List<String> list2, @NotNull final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<String> imageUrls = list;
        List<String> descriptions = list2;
        Function0<Unit> onClick = function0;
        Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
        Intrinsics.checkNotNullParameter(subTitles, "subTitles");
        Intrinsics.checkNotNullParameter(descriptions, "descriptions");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1530864759);
        boolean z15 = z14;
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z15) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(imageUrls) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(subTitles) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(descriptions) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1530864759, i15, -1, "com.eg.shareduicomponents.sponsoredcontent.sponsoredcontentimagegallery.LodgingPdpPartnerGallerySubTitleContent (SponsoredContentImageGallery.kt:363)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "PartnerGalleryTitleTestTag");
            ?? r102 = 0;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            interfaceC3048aMo12172C.mo12271u(2144582760);
            int size = subTitles.size();
            int i16 = 0;
            while (i16 < size) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), r102);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, r102);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.a("", subTitles.get(i16))), C3080h.m12843a(C2043r1.m7569d(companion2, 0.0f, 1, null), C2329e.m8720d(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b))), C76975c.m241308e(-79730575, true, new b(imageUrls, i16, descriptions, z15, onClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, AbstractC6422c.a.f33425b | 384, 0);
                interfaceC3048aMo12172C.mo12244l();
                i16++;
                imageUrls = list;
                descriptions = list2;
                onClick = function0;
                r102 = 0;
                z15 = z14;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hs2.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32946e0.m97775t(z14, list, subTitles, list2, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m97775t(boolean z14, List list, List list2, List list3, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97774s(z14, list, list2, list3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m97776u(@NotNull final String heading, @NotNull final String paragraph, final String str, final String str2, final AdTransparencyTrigger adTransparencyTrigger, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str3;
        String str4;
        AdTransparencyTrigger adTransparencyTrigger2;
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(paragraph, "paragraph");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1339899357);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(heading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(paragraph) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            str3 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        } else {
            str3 = str;
        }
        if ((i14 & 3072) == 0) {
            str4 = str2;
            i15 |= interfaceC3048aMo12172C.mo12268t(str4) ? 2048 : 1024;
        } else {
            str4 = str2;
        }
        if ((i14 & 24576) == 0) {
            adTransparencyTrigger2 = adTransparencyTrigger;
            i15 |= interfaceC3048aMo12172C.mo12203Q(adTransparencyTrigger2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            adTransparencyTrigger2 = adTransparencyTrigger;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1339899357, i15, -1, "com.eg.shareduicomponents.sponsoredcontent.sponsoredcontentimagegallery.LogoContent (SponsoredContentImageGallery.kt:208)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "LogoContent");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18436j.m46011a(new EGDSCardContent(false, null, C76975c.m241308e(-32835835, true, new c(heading, paragraph, onClick, str4, str3, adTransparencyTrigger2), interfaceC3048aMo12172C, 54), 2, null), C2043r1.m7573h(companion, 0.0f, 1, null), interfaceC3048aMo12172C, EGDSCardContent.f272734d | 48, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hs2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32946e0.m97777v(heading, paragraph, str, str2, adTransparencyTrigger, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m97777v(String str, String str2, String str3, String str4, AdTransparencyTrigger adTransparencyTrigger, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97776u(str, str2, str3, str4, adTransparencyTrigger, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m97778w(@NotNull String heading, @NotNull String paragraph, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str;
        InterfaceC3048a interfaceC3048a2;
        final String str2;
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(paragraph, "paragraph");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(800701029);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(heading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(paragraph) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = paragraph;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            str2 = heading;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(800701029, i15, -1, "com.eg.shareduicomponents.sponsoredcontent.sponsoredcontentimagegallery.ParagraphContent (SponsoredContentImageGallery.kt:286)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM248150d = C79048f.m248150d(companion, onClick, null, 2, null);
            C33519j.Companion companion2 = C33519j.INSTANCE;
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(heading, null, false, null, C33519j.m99518h(companion2.m99530f()), 0, 46, null);
            AbstractC52077e.g gVar = AbstractC52077e.g.f208213b;
            int i16 = EGDSTypographyAttributes.f58720g;
            C18400a1.m45685a(modifierM248150d, eGDSTypographyAttributes, gVar, interfaceC3048aMo12172C, (i16 << 3) | (AbstractC52077e.g.f208222k << 6), 0);
            if (StringsKt.m130339n0(paragraph)) {
                str = paragraph;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                str2 = heading;
            } else {
                str2 = heading;
                str = paragraph;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18400a1.m45685a(C79048f.m248150d(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), onClick, null, 2, null), new EGDSTypographyAttributes(paragraph, null, false, null, C33519j.m99518h(companion2.m99530f()), 0, 46, null), AbstractC52077e.p.f208300b, interfaceC3048a2, (i16 << 3) | (AbstractC52077e.p.f208309k << 6), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hs2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32946e0.m97779x(str2, str, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m97779x(String str, String str2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97778w(str, str2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0717  */
    /* JADX WARN: Removed duplicated region for block: B:308:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011d  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97780y(@org.jetbrains.annotations.NotNull final java.lang.String r35, @org.jetbrains.annotations.NotNull final java.lang.String r36, androidx.compose.p019ui.Modifier r37, java.util.List<java.lang.String> r38, java.util.List<java.lang.String> r39, java.util.List<java.lang.String> r40, java.lang.String r41, java.lang.String r42, @org.jetbrains.annotations.NotNull final pr2.EnumC60905a r43, z20.AdTransparencyTrigger r44, java.lang.String r45, kotlin.jvm.functions.Function0<kotlin.Unit> r46, kotlin.jvm.functions.Function0<kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 1837
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hs2.C32946e0.m97780y(java.lang.String, java.lang.String, androidx.compose.ui.Modifier, java.util.List, java.util.List, java.util.List, java.lang.String, java.lang.String, pr2.a, z20.d, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m97781z() {
        return Unit.f159932a;
    }
}
