package wh2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.pricesummary.AbstractC9428u1;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryActionPatternObject;
import hq1.C32718a;
import ig2.C34299g5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg2.C43974a;
import md0.EnumC46996bm;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p497oy.AdditionalFeesSection;
import p497oy.LodgingEnrichedMessage;
import p497oy.LodgingEnrichedMessageActionTrigger;
import p497oy.LodgingPriceSection;
import p497oy.UpgradeNudgeRoomFragment;
import p497oy.UpgradePriceFragment;
import p587rx.PriceDisplayMessage;
import p658v0.C76975c;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import sy.LodgingButton;
import sy.LodgingCategorizedUnit;
import sy.PropertyGalleryImage;
import sy.PropertyImageGallery;
import sy.PropertyUnitCategorization;
import tz2.C74592x;
import tz2.InterfaceC74591w;
import vp1.C78193g;
import wg2.AbstractC79450a;
import wh2.C79481k;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;

/* compiled from: UpgradeNudge.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001a=\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u000b\u0010\n\u001a5\u0010\r\u001a\u00020\u0005*\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a-\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u001b\u001a\u0004\u0018\u00010\u001a*\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001b\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d*\u00020\u0000H\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Loy/bg;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onClick", "Lcom/eg/shareduicomponents/pricesummary/b;", "actionPattern", "t", "(Loy/bg;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lcom/eg/shareduicomponents/pricesummary/b;Landroidx/compose/runtime/a;II)V", "p", "Landroidx/compose/foundation/layout/q;", "j", "(Landroidx/compose/foundation/layout/q;Loy/bg;Lcom/eg/shareduicomponents/pricesummary/b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Loy/lg;", "priceData", "l", "(Loy/lg;Landroidx/compose/ui/Modifier;Lcom/eg/shareduicomponents/pricesummary/b;Landroidx/compose/runtime/a;II)V", "", "actionId", "Loy/v8$q;", "z", "(Loy/lg;Ljava/lang/String;)Loy/v8$q;", "", "imgIndex", "Lsy/ij;", "x", "(Loy/bg;I)Lsy/ij;", "", "Lsy/i4$c;", "w", "(Loy/bg;)Ljava/util/List;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wh2.k */
/* loaded from: classes19.dex */
public final class C79481k {

    /* compiled from: UpgradeNudge.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wh2.k$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AdditionalFeesSection> f327752d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f327753e;

        public a(List<AdditionalFeesSection> list, C20475j c20475j) {
            this.f327752d = list;
            this.f327753e = c20475j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m250632h(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m250633g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(69894294, i14, -1, "com.eg.shareduicomponents.lodging.upgrades.nudges.PriceSummary.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UpgradeNudge.kt:188)");
            }
            List<AdditionalFeesSection> list = this.f327752d;
            interfaceC3048a.mo12271u(995575884);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f327753e);
            final C20475j c20475j = this.f327753e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wh2.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79481k.a.m250632h(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C78193g.m245594i(list, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m250633g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: UpgradeNudge.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wh2.k$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UpgradeNudgeRoomFragment f327754d;

        /* renamed from: e */
        public final /* synthetic */ PriceSummaryActionPatternObject f327755e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f327756f;

        public b(UpgradeNudgeRoomFragment upgradeNudgeRoomFragment, PriceSummaryActionPatternObject priceSummaryActionPatternObject, Function0<Unit> function0) {
            this.f327754d = upgradeNudgeRoomFragment;
            this.f327755e = priceSummaryActionPatternObject;
            this.f327756f = function0;
        }

        /* renamed from: a */
        public final void m250634a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            String description;
            String url;
            EnumC46996bm aspectRatio;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-373268268, i14, -1, "com.eg.shareduicomponents.lodging.upgrades.nudges.UpgradeNudge.<anonymous> (UpgradeNudge.kt:83)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            UpgradeNudgeRoomFragment upgradeNudgeRoomFragment = this.f327754d;
            PriceSummaryActionPatternObject priceSummaryActionPatternObject = this.f327755e;
            Function0<Unit> function0 = this.f327756f;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
            PropertyGalleryImage propertyGalleryImageM250629y = C79481k.m250629y(upgradeNudgeRoomFragment, 0, 1, null);
            EnumC62199a enumC62199aM96931e = (propertyGalleryImageM250629y == null || (aspectRatio = propertyGalleryImageM250629y.getAspectRatio()) == null) ? null : C32718a.m96931e(aspectRatio, null, 1, null);
            String str = (propertyGalleryImageM250629y == null || (url = propertyGalleryImageM250629y.getUrl()) == null) ? "" : url;
            AbstractC62205g.FillMaxWidth fillMaxWidth = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
            if (enumC62199aM96931e == null) {
                enumC62199aM96931e = EnumC62199a.f247568e;
            }
            EnumC62199a enumC62199a = enumC62199aM96931e;
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(str, false, null, false, 14, null);
            if (propertyGalleryImageM250629y == null || (description = propertyGalleryImageM250629y.getDescription()) == null) {
                description = "";
            }
            C18399a0.m45666b(remote, null, description, fillMaxWidth, enumC62199a, null, null, 0, false, null, null, null, null, interfaceC3048a, 0, 0, 8162);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(companion, c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48112A5(interfaceC3048a, i15));
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7349l);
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
            C79481k.m250614j(c2044s, upgradeNudgeRoomFragment, priceSummaryActionPatternObject, function0, interfaceC3048a, 6 | (PriceSummaryActionPatternObject.f45717c << 6), 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m250634a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final void m250614j(@NotNull final InterfaceC2039q interfaceC2039q, @NotNull final UpgradeNudgeRoomFragment data, PriceSummaryActionPatternObject priceSummaryActionPatternObject, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        int i17;
        int i18;
        C18518c c18518c;
        int i19;
        Modifier.Companion companion;
        final PriceSummaryActionPatternObject priceSummaryActionPatternObject2;
        LodgingButton lodgingButton;
        PriceSummaryActionPatternObject priceSummaryActionPatternObject3 = priceSummaryActionPatternObject;
        Intrinsics.checkNotNullParameter(interfaceC2039q, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-54700309);
        if ((i15 & Integer.MIN_VALUE) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(interfaceC2039q) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 1) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        int i24 = i15 & 2;
        if (i24 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(priceSummaryActionPatternObject3) : interfaceC3048aMo12172C.mo12203Q(priceSummaryActionPatternObject3) ? 256 : 128;
        }
        if ((i15 & 4) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            priceSummaryActionPatternObject2 = priceSummaryActionPatternObject3;
        } else {
            if (i24 != 0) {
                priceSummaryActionPatternObject3 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-54700309, i16, -1, "com.eg.shareduicomponents.lodging.upgrades.nudges.NudgeBody (UpgradeNudge.kt:112)");
            }
            String text = data.getHeader().getLodgingHeader().getText();
            interfaceC3048aMo12172C.mo12271u(1726934576);
            if (text != null) {
                C18465v0.m46468a(text, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 60);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c2 = C18518c.f60317a;
            int i25 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c2.m48517z5(interfaceC3048aMo12172C, i25)), interfaceC3048aMo12172C, 0);
            String subText = data.getHeader().getLodgingHeader().getSubText();
            interfaceC3048aMo12172C.mo12271u(1726944370);
            if (subText == null) {
                i17 = 0;
            } else {
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                i17 = 0;
                C18465v0.m46468a(subText, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048aMo12172C = interfaceC3048a2;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c2.m48112A5(interfaceC3048aMo12172C, i25)), interfaceC3048aMo12172C, i17);
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            C34299g5.m102101l(m250627w(data), c18518c2.m48112A5(interfaceC3048aMo12172C, i25), AbstractC79450a.b.f327673a, null, interfaceC3048a3, 384, 8);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c2.m48112A5(interfaceC3048a3, i25)), interfaceC3048a3, i17);
            PriceSummaryActionPatternObject priceSummaryActionPatternObject4 = priceSummaryActionPatternObject3;
            m250616l(data.getPrice().getUpgradePriceFragment(), C2043r1.m7573h(companion2, 0.0f, 1, null), priceSummaryActionPatternObject4, interfaceC3048a3, (PriceSummaryActionPatternObject.f45717c << 6) | 48 | (i16 & 896), 0);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c2.m48120B5(interfaceC3048a3, i25)), interfaceC3048a3, i17);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion2, 0.0f, 1, null), EnumC79486p.f327764f.getValue());
            AbstractC82441k abstractC82441kM260426b = AbstractC82441k.Companion.m260426b(AbstractC82441k.INSTANCE, 0, null, null, 6, null);
            UpgradeNudgeRoomFragment.LodgingButton lodgingButton2 = data.getLodgingButton();
            String text2 = (lodgingButton2 == null || (lodgingButton = lodgingButton2.getLodgingButton()) == null) ? null : lodgingButton.getText();
            int i26 = i17;
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(abstractC82441kM260426b, null, text2, false, false, false, null, 122, null), onClick, modifierM15206a, null, interfaceC3048a3, ((i16 >> 6) & 112) | 384, 8);
            UpgradeNudgeRoomFragment.FooterText footerText = data.getFooterText();
            String text3 = footerText != null ? footerText.getText() : null;
            interfaceC3048a3.mo12271u(1726975535);
            if (text3 == null) {
                companion = companion2;
                c18518c = c18518c2;
                i19 = i25;
                i18 = i26;
                interfaceC3048aMo12172C = interfaceC3048a3;
            } else {
                Modifier modifierMo7548c = interfaceC2039q.mo7548c(companion2, InterfaceC3070c.INSTANCE.m12804g());
                i18 = i26;
                c18518c = c18518c2;
                i19 = i25;
                companion = companion2;
                C18465v0.m46468a(text3, new AbstractC52073a.b(null, null, 0, null, 15, null), modifierMo7548c, 0, 0, null, interfaceC3048a3, AbstractC52073a.b.f208126f << 3, 56);
                interfaceC3048aMo12172C = interfaceC3048a3;
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i19)), interfaceC3048aMo12172C, i18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            priceSummaryActionPatternObject2 = priceSummaryActionPatternObject4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wh2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79481k.m250615k(interfaceC2039q, data, priceSummaryActionPatternObject2, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m250615k(InterfaceC2039q interfaceC2039q, UpgradeNudgeRoomFragment upgradeNudgeRoomFragment, PriceSummaryActionPatternObject priceSummaryActionPatternObject, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m250614j(interfaceC2039q, upgradeNudgeRoomFragment, priceSummaryActionPatternObject, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00d4 A[SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m250616l(final p497oy.UpgradePriceFragment r20, androidx.compose.p019ui.Modifier r21, com.p063eg.shareduicomponents.pricesummary.PriceSummaryActionPatternObject r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wh2.C79481k.m250616l(oy.lg, androidx.compose.ui.Modifier, com.eg.shareduicomponents.pricesummary.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m250617m(PriceSummaryActionPatternObject priceSummaryActionPatternObject, final C20475j c20475j, AbstractC9428u1 it) {
        PropertyUnitCategorization.ShoppingJoinListContainer joinListContainer;
        List<AdditionalFeesSection> listM138274b;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof AbstractC9428u1.HandleActionId) && priceSummaryActionPatternObject != null && (joinListContainer = priceSummaryActionPatternObject.getJoinListContainer()) != null && (listM138274b = C43974a.m138274b(joinListContainer, ((AbstractC9428u1.HandleActionId) it).getActionId(), priceSummaryActionPatternObject.m36756a())) != null) {
            C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: wh2.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C79481k.m250618n(c20475j);
                }
            }, C76975c.m241306c(69894294, true, new a(listM138274b, c20475j)), 0, 4, null), false, false, 6, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m250618n(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m250619o(UpgradePriceFragment upgradePriceFragment, Modifier modifier, PriceSummaryActionPatternObject priceSummaryActionPatternObject, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m250616l(upgradePriceFragment, modifier, priceSummaryActionPatternObject, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m250620p(final p497oy.UpgradeNudgeRoomFragment r21, androidx.compose.p019ui.Modifier r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, com.p063eg.shareduicomponents.pricesummary.PriceSummaryActionPatternObject r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wh2.C79481k.m250620p(oy.bg, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, com.eg.shareduicomponents.pricesummary.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m250621q() {
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m250622r(InterfaceC74591w interfaceC74591w) {
        C79487q.m250647b(C74592x.m234673a(interfaceC74591w), null, 1, null);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m250623s(UpgradeNudgeRoomFragment upgradeNudgeRoomFragment, Modifier modifier, Function0 function0, PriceSummaryActionPatternObject priceSummaryActionPatternObject, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m250620p(upgradeNudgeRoomFragment, modifier, function0, priceSummaryActionPatternObject, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m250624t(@org.jetbrains.annotations.NotNull final p497oy.UpgradeNudgeRoomFragment r22, androidx.compose.p019ui.Modifier r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, com.p063eg.shareduicomponents.pricesummary.PriceSummaryActionPatternObject r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wh2.C79481k.m250624t(oy.bg, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, com.eg.shareduicomponents.pricesummary.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m250625u() {
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m250626v(UpgradeNudgeRoomFragment upgradeNudgeRoomFragment, Modifier modifier, Function0 function0, PriceSummaryActionPatternObject priceSummaryActionPatternObject, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m250624t(upgradeNudgeRoomFragment, modifier, function0, priceSummaryActionPatternObject, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final List<LodgingCategorizedUnit.Feature> m250627w(UpgradeNudgeRoomFragment upgradeNudgeRoomFragment) {
        List<UpgradeNudgeRoomFragment.Feature> listM182969a = upgradeNudgeRoomFragment.m182969a();
        if (listM182969a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (UpgradeNudgeRoomFragment.Feature feature : listM182969a) {
            arrayList.add(new LodgingCategorizedUnit.Feature(feature.get__typename(), feature.getPropertyInfoItem()));
        }
        return arrayList;
    }

    /* renamed from: x */
    public static final PropertyGalleryImage m250628x(UpgradeNudgeRoomFragment upgradeNudgeRoomFragment, int i14) {
        PropertyImageGallery propertyImageGallery;
        List<PropertyImageGallery.Gallery> listM221333a;
        PropertyImageGallery.Gallery gallery;
        PropertyImageGallery.Image image;
        UpgradeNudgeRoomFragment.UnitGallery unitGallery = upgradeNudgeRoomFragment.getUnitGallery();
        if (unitGallery == null || (propertyImageGallery = unitGallery.getPropertyImageGallery()) == null || (listM221333a = propertyImageGallery.m221333a()) == null || (gallery = listM221333a.get(i14)) == null || (image = gallery.getImage()) == null) {
            return null;
        }
        return image.getPropertyGalleryImage();
    }

    /* renamed from: y */
    public static /* synthetic */ PropertyGalleryImage m250629y(UpgradeNudgeRoomFragment upgradeNudgeRoomFragment, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        return m250628x(upgradeNudgeRoomFragment, i14);
    }

    /* renamed from: z */
    public static final LodgingPriceSection.PriceSummary m250630z(@NotNull UpgradePriceFragment upgradePriceFragment, String str) {
        ArrayList arrayList;
        String value;
        List<UpgradePriceFragment.Action> listM183681a;
        Intrinsics.checkNotNullParameter(upgradePriceFragment, "<this>");
        List<UpgradePriceFragment.DisplayMessage> listM183675a = upgradePriceFragment.m183675a();
        if (listM183675a == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = listM183675a.iterator();
        while (it.hasNext()) {
            List<UpgradePriceFragment.LineItem> listM183678a = ((UpgradePriceFragment.DisplayMessage) it.next()).m183678a();
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM183678a, 10));
            Iterator<T> it4 = listM183678a.iterator();
            while (it4.hasNext()) {
                UpgradePriceFragment.OnLodgingEnrichedMessage onLodgingEnrichedMessage = ((UpgradePriceFragment.LineItem) it4.next()).getOnLodgingEnrichedMessage();
                if (onLodgingEnrichedMessage == null || (listM183681a = onLodgingEnrichedMessage.m183681a()) == null) {
                    arrayList = null;
                } else {
                    List<UpgradePriceFragment.Action> list = listM183681a;
                    ArrayList arrayList4 = new ArrayList(C41064g.m123540y(list, 10));
                    for (UpgradePriceFragment.Action action : list) {
                        arrayList4.add(new LodgingEnrichedMessage.Action("", new LodgingEnrichedMessageActionTrigger(str == null ? action.getOnShoppingActionTrigger().getActionId() : str, action.getOnShoppingActionTrigger().getTriggerType())));
                    }
                    arrayList = arrayList4;
                }
                arrayList3.add(new LodgingPriceSection.DisplayMessagesV2("", new PriceDisplayMessage(C41062e.m123518e(new PriceDisplayMessage.LineItem("", null, new LodgingEnrichedMessage(null, arrayList, null, null, onLodgingEnrichedMessage != null ? onLodgingEnrichedMessage.getState() : null, (onLodgingEnrichedMessage == null || (value = onLodgingEnrichedMessage.getValue()) == null) ? "" : value, null))))));
            }
            C41068k.m123544E(arrayList2, arrayList3);
        }
        return new LodgingPriceSection.PriceSummary(arrayList2, null, null, null, null, null, null);
    }
}
