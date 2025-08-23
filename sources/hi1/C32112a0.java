package hi1;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2724d;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsActionDialog;
import ge.EgdsButton;
import ge.EgdsHeading;
import ge.EgdsParagraph;
import ge.EgdsPlainText;
import ge.EgdsPriceLockup;
import ge.EgdsStandardBadge;
import iq1.C35325f;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p307i2.C33520k;
import p607t1.C71323b;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p707wk.ActivityDisclaimerDialogObject;
import p707wk.ActivityLinkDialogTrigger;
import p707wk.Offers;
import pc3.EnumC59867a;
import rz2.C66903q;
import s72.C68039o;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import wc3.AbstractC79166b;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: LXOfferPriceDetailCard.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\n\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\u000f\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0012\u001a\u00020\u00022\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0014\u0010\u0004\u001a\u0019\u0010\u0015\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0015\u0010\u0004\u001a\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u001c\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a%\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006#²\u0006\u000e\u0010!\u001a\u00020 8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020 8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lwk/cb$v;", "priceDetails", "", "w", "(Lwk/cb$v;Landroidx/compose/runtime/a;I)V", "", "detailTitle", "", "Lwk/cb$p;", "lineItems", "A", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "totalTitle", "Lwk/cb$w;", "priceDisplay", "I", "(Ljava/lang/String;Lwk/cb$w;Landroidx/compose/runtime/a;I)V", "priceSubtextStandard", "L", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "C", "y", "p", "(Lwk/cb$w;Landroidx/compose/runtime/a;I)V", "Lwk/cb$l;", "dialog", "Lkotlin/Function0;", "onDismiss", "N", "(Lwk/cb$l;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "P", "(Lwk/cb$w;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "showPriceInfoDialog", "showFooterInfoDialog", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hi1.a0 */
/* loaded from: classes18.dex */
public final class C32112a0 {

    /* compiled from: LXOfferPriceDetailCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hi1.a0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Offers.Footer f120776d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f120777e;

        public a(Offers.Footer footer, Function0<Unit> function0) {
            this.f120776d = footer;
            this.f120777e = function0;
        }

        /* renamed from: a */
        public final void m95114a(InterfaceC3048a interfaceC3048a, int i14) {
            EgdsActionDialog egdsActionDialog;
            EgdsActionDialog.Footer footer;
            List<EgdsActionDialog.Button> listM87943a;
            EgdsActionDialog.Button button;
            EgdsButton egdsButton;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-104901550, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.ShowFooterInfoDialogView.<anonymous> (LXOfferPriceDetailCard.kt:340)");
            }
            String primary = null;
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Offers.Footer footer2 = this.f120776d;
            Function0<Unit> function0 = this.f120777e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null);
            ActivityDisclaimerDialogObject activityDisclaimerDialogObject = footer2.getActivityDisclaimerDialogObject();
            ActivityDisclaimerDialogObject.Dialog dialog = activityDisclaimerDialogObject != null ? activityDisclaimerDialogObject.getDialog() : null;
            if (dialog != null && (egdsActionDialog = dialog.getEgdsActionDialog()) != null && (footer = egdsActionDialog.getFooter()) != null && (listM87943a = footer.m87943a()) != null && (button = (EgdsActionDialog.Button) CollectionsKt.m123365x0(listM87943a, 0)) != null && (egdsButton = button.getEgdsButton()) != null) {
                primary = egdsButton.getPrimary();
            }
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(tertiary, null, primary, false, false, false, null, 122, null), function0, null, null, interfaceC3048a, 0, 12);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m95114a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXOfferPriceDetailCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hi1.a0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ActivityDisclaimerDialogObject.Content> f120778d;

        public b(List<ActivityDisclaimerDialogObject.Content> list) {
            this.f120778d = list;
        }

        /* renamed from: a */
        public final void m95115a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-85360428, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.ShowFooterInfoDialogView.<anonymous> (LXOfferPriceDetailCard.kt:320)");
            }
            Iterator<T> it = this.f120778d.iterator();
            while (it.hasNext()) {
                EgdsHeading egdsHeading = ((ActivityDisclaimerDialogObject.Content) it.next()).getEgdsHeading();
                interfaceC3048a.mo12271u(-1259315201);
                if (egdsHeading == null) {
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                    C18465v0.m46468a(egdsHeading.getText(), new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.e.f208129f << 3, 60);
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m95115a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXOfferPriceDetailCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hi1.a0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ActivityDisclaimerDialogObject.Content> f120779d;

        public c(List<ActivityDisclaimerDialogObject.Content> list) {
            this.f120779d = list;
        }

        /* renamed from: a */
        public final void m95116a(InterfaceC3048a interfaceC3048a, int i14) {
            String text;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-75589867, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.ShowFooterInfoDialogView.<anonymous> (LXOfferPriceDetailCard.kt:330)");
            }
            for (ActivityDisclaimerDialogObject.Content content : this.f120779d) {
                EgdsParagraph egdsParagraph = content.getEgdsParagraph();
                if (egdsParagraph == null || (text = egdsParagraph.getText()) == null) {
                    EgdsPlainText egdsPlainText = content.getEgdsPlainText();
                    text = egdsPlainText != null ? egdsPlainText.getText() : null;
                }
                if (text == null) {
                    text = "";
                }
                C18465v0.m46468a(text, new AbstractC52073a.d(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 60);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m95116a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXOfferPriceDetailCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hi1.a0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Offers.PriceDisplay f120780d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f120781e;

        public d(Offers.PriceDisplay priceDisplay, Function0<Unit> function0) {
            this.f120780d = priceDisplay;
            this.f120781e = function0;
        }

        /* renamed from: a */
        public final void m95117a(InterfaceC3048a interfaceC3048a, int i14) {
            EgdsActionDialog egdsActionDialog;
            EgdsActionDialog.Footer footer;
            List<EgdsActionDialog.Button> listM87943a;
            EgdsActionDialog.Button button;
            EgdsButton egdsButton;
            ActivityDisclaimerDialogObject activityDisclaimerDialogObject;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(394304520, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.ShowPriceInfoDialogView.<anonymous> (LXOfferPriceDetailCard.kt:401)");
            }
            String primary = null;
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Offers.PriceDisplay priceDisplay = this.f120780d;
            Function0<Unit> function0 = this.f120781e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null);
            Offers.Disclaimer disclaimer = priceDisplay.getDisclaimer();
            ActivityDisclaimerDialogObject.Dialog dialog = (disclaimer == null || (activityDisclaimerDialogObject = disclaimer.getActivityDisclaimerDialogObject()) == null) ? null : activityDisclaimerDialogObject.getDialog();
            if (dialog != null && (egdsActionDialog = dialog.getEgdsActionDialog()) != null && (footer = egdsActionDialog.getFooter()) != null && (listM87943a = footer.m87943a()) != null && (button = (EgdsActionDialog.Button) CollectionsKt.m123365x0(listM87943a, 0)) != null && (egdsButton = button.getEgdsButton()) != null) {
                primary = egdsButton.getPrimary();
            }
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(tertiary, null, primary, false, false, false, null, 122, null), function0, null, null, interfaceC3048a, 0, 12);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m95117a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXOfferPriceDetailCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hi1.a0$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ActivityDisclaimerDialogObject.Content> f120782d;

        public e(List<ActivityDisclaimerDialogObject.Content> list) {
            this.f120782d = list;
        }

        /* renamed from: a */
        public final void m95118a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(866644166, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.ShowPriceInfoDialogView.<anonymous> (LXOfferPriceDetailCard.kt:381)");
            }
            Iterator<T> it = this.f120782d.iterator();
            while (it.hasNext()) {
                EgdsHeading egdsHeading = ((ActivityDisclaimerDialogObject.Content) it.next()).getEgdsHeading();
                interfaceC3048a.mo12271u(-588834997);
                if (egdsHeading == null) {
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                    C18465v0.m46468a(egdsHeading.getText(), new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.e.f208129f << 3, 60);
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m95118a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXOfferPriceDetailCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hi1.a0$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ActivityDisclaimerDialogObject.Content> f120783d;

        public f(List<ActivityDisclaimerDialogObject.Content> list) {
            this.f120783d = list;
        }

        /* renamed from: a */
        public final void m95119a(InterfaceC3048a interfaceC3048a, int i14) {
            String text;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1102813989, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.ShowPriceInfoDialogView.<anonymous> (LXOfferPriceDetailCard.kt:391)");
            }
            for (ActivityDisclaimerDialogObject.Content content : this.f120783d) {
                EgdsParagraph egdsParagraph = content.getEgdsParagraph();
                if (egdsParagraph == null || (text = egdsParagraph.getText()) == null) {
                    EgdsPlainText egdsPlainText = content.getEgdsPlainText();
                    text = egdsPlainText != null ? egdsPlainText.getText() : null;
                }
                if (text == null) {
                    text = "";
                }
                C18465v0.m46468a(text, new AbstractC52073a.d(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 60);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m95119a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m95071A(String str, final List<Offers.LineItem> list, InterfaceC3048a interfaceC3048a, final int i14) {
        final String str2;
        InterfaceC3048a interfaceC3048a2;
        Object obj;
        float f14;
        InterfaceC3048a interfaceC3048a3;
        InterfaceC3048a interfaceC3048a4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1938323743);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            interfaceC3048a4 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1938323743, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.PriceDetailHeaderView (LXOfferPriceDetailCard.kt:79)");
            }
            interfaceC3048aMo12172C.mo12271u(-1310775080);
            int i16 = 1;
            float f15 = 0.0f;
            if (str == null) {
                str2 = str;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                str2 = str;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18400a1.m45685a(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), new EGDSTypographyAttributes(str, null, false, null, null, 0, 62, null), AbstractC52077e.h.f208223b, interfaceC3048a2, (AbstractC52077e.h.f208232k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            if (list != null) {
                for (Offers.LineItem lineItem : list) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a2, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, companion);
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    String strikeThroughPrice = lineItem.getStrikeThroughPrice();
                    interfaceC3048a2.mo12271u(-527172704);
                    if (strikeThroughPrice == null) {
                        interfaceC3048a3 = interfaceC3048a2;
                        f14 = f15;
                        obj = null;
                    } else {
                        obj = null;
                        f14 = f15;
                        InterfaceC3048a interfaceC3048a5 = interfaceC3048a2;
                        C18465v0.m46468a(strikeThroughPrice, new AbstractC52073a.d(EnumC52076d.f208150g, null, 0, C33520k.INSTANCE.m99539b(), 6, null), C1998d1.m7350m(companion, f15, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b), i16, null), 0, 0, null, interfaceC3048a5, AbstractC52073a.d.f208128f << 3, 56);
                        interfaceC3048a3 = interfaceC3048a5;
                    }
                    interfaceC3048a3.mo12262r();
                    String priceBreakdown = lineItem.getPriceBreakdown();
                    AbstractC52073a.d dVar = new AbstractC52073a.d(null, null, 0, null, 15, null);
                    C18518c c18518c = C18518c.f60317a;
                    int i17 = C18518c.f60318b;
                    Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48112A5(interfaceC3048a3, i17));
                    int i18 = AbstractC52073a.d.f208128f;
                    InterfaceC3048a interfaceC3048a6 = interfaceC3048a3;
                    C18465v0.m46468a(priceBreakdown, dVar, modifierM7348k, 0, 0, null, interfaceC3048a6, i18 << 3, 56);
                    C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048a6, 0);
                    C18465v0.m46468a(lineItem.getLockupPrice(), new AbstractC52073a.d(null, null, 0, null, 15, null), C1998d1.m7350m(companion, f14, c18518c.m48112A5(interfaceC3048a6, i17), 1, obj), 0, 0, null, interfaceC3048a6, i18 << 3, 56);
                    interfaceC3048a6.mo12244l();
                    i16 = 1;
                    f15 = f14;
                    interfaceC3048a2 = interfaceC3048a6;
                }
            }
            interfaceC3048a4 = interfaceC3048a2;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a4.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C32112a0.m95072B(str2, list, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m95072B(String str, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95071A(str, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m95073C(final Offers.PriceDetails priceDetails, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C18518c c18518c;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        List<Offers.Footer> listM251104c;
        Offers.Footer footer;
        EgdsPlainText egdsPlainText;
        List<Offers.Footer> listM251104c2;
        Offers.Footer footer2;
        ActivityDisclaimerDialogObject activityDisclaimerDialogObject;
        ActivityDisclaimerDialogObject.Trigger trigger;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2060198178);
        int i17 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(priceDetails) ? 4 : 2) | i14 : i14;
        if ((i17 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2060198178, i17, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.PriceDetailView (LXOfferPriceDetailCard.kt:171)");
            }
            interfaceC3048aMo12172C.mo12271u(1647388541);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            String text = null;
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1647389990);
            if (m95074D(interfaceC53449i1)) {
                List<Offers.Footer> listM251104c3 = priceDetails != null ? priceDetails.m251104c() : null;
                if (listM251104c3 != null) {
                    for (Offers.Footer footer3 : listM251104c3) {
                        interfaceC3048aMo12172C.mo12271u(1647392460);
                        interfaceC3048aMo12172C.mo12271u(-2005591332);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: hi1.u
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C32112a0.m95076F(interfaceC53449i1);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        m95084N(footer3, (Function0) objMo12199O2, interfaceC3048aMo12172C, 48);
                        Unit unit = Unit.f159932a;
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    Unit unit2 = Unit.f159932a;
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12807j = companion2.m12807j();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12807j, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            m95112y(priceDetails, interfaceC3048aMo12172C, i17 & 14);
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c2.m48120B5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7422c(), companion2.m12809l(), interfaceC3048aMo12172C, 6);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            ActivityLinkDialogTrigger activityLinkDialogTrigger = (priceDetails == null || (listM251104c2 = priceDetails.m251104c()) == null || (footer2 = (Offers.Footer) CollectionsKt.m123365x0(listM251104c2, 0)) == null || (activityDisclaimerDialogObject = footer2.getActivityDisclaimerDialogObject()) == null || (trigger = activityDisclaimerDialogObject.getTrigger()) == null) ? null : trigger.getActivityLinkDialogTrigger();
            interfaceC3048aMo12172C.mo12271u(-2005574898);
            if (activityLinkDialogTrigger == null) {
                i15 = i18;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                c18518c = c18518c2;
                i16 = 1;
            } else {
                int i19 = C18515R.drawable.icon__info_outline;
                EnumC59867a enumC59867a = EnumC59867a.f237976g;
                int color = EnumC52075c.f208134e.getColor();
                interfaceC3048aMo12172C.mo12271u(-1210891566);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: hi1.v
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C32112a0.m95077G(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                i15 = i18;
                C18470y.m46500a(i19, enumC59867a, C3519q2.m15206a(C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O3, 7, null), "Free cancellation icon"), activityLinkDialogTrigger.getAccessibility(), Integer.valueOf(color), interfaceC3048aMo12172C, 48, 0);
                C2049t1.m7612a(C2043r1.m7557A(companion, c18518c2.m48517z5(interfaceC3048aMo12172C, i15)), interfaceC3048aMo12172C, 0);
                c18518c = c18518c2;
                i16 = 1;
                C18465v0.m46468a(activityLinkDialogTrigger.getLabel(), new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99526b(), null, 11, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (priceDetails != null && (listM251104c = priceDetails.m251104c()) != null && (footer = (Offers.Footer) CollectionsKt.m123365x0(listM251104c, i16)) != null && (egdsPlainText = footer.getEgdsPlainText()) != null) {
                text = egdsPlainText.getText();
            }
            String str = text;
            interfaceC3048a2.mo12271u(-537098731);
            if (str != null) {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C18465v0.m46468a(str, new AbstractC52073a.b(null, null, C33519j.INSTANCE.m99526b(), null, 11, null), C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048a2, i15), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048a3, AbstractC52073a.b.f208126f << 3, 56);
                interfaceC3048a2 = interfaceC3048a3;
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi1.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32112a0.m95078H(priceDetails, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final boolean m95074D(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: E */
    public static final void m95075E(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: F */
    public static final Unit m95076F(InterfaceC53449i1 interfaceC53449i1) {
        m95075E(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m95077G(InterfaceC53449i1 interfaceC53449i1) {
        m95075E(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m95078H(Offers.PriceDetails priceDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95073C(priceDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m95079I(final String str, final Offers.PriceDisplay priceDisplay, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        EgdsPriceLockup egdsPriceLockup;
        EgdsPriceLockup egdsPriceLockup2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1291460554);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(priceDisplay) ? 32 : 16;
        }
        int i17 = i15;
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1291460554, i17, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.PriceDisplayView (LXOfferPriceDetailCard.kt:124)");
            }
            if (priceDisplay == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi1.r
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C32112a0.m95081K(str, priceDisplay, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            int i18 = 0;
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
            interfaceC3048aMo12172C.mo12271u(-1708854005);
            if (str == null) {
                str2 = str;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                str2 = str;
                C18400a1.m45685a(null, new EGDSTypographyAttributes(str, null, false, null, null, 0, 62, null), AbstractC52077e.h.f208223b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.h.f208232k << 6), 1);
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            interfaceC3048a2.mo12262r();
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048a2, 0);
            m95103p(priceDisplay, interfaceC3048a2, (i17 >> 3) & 14);
            interfaceC3048a2.mo12244l();
            Offers.PriceLockup priceLockup = priceDisplay.getPriceLockup();
            List<String> listM88149h = null;
            List<String> listM88148g = (priceLockup == null || (egdsPriceLockup2 = priceLockup.getEgdsPriceLockup()) == null) ? null : egdsPriceLockup2.m88148g();
            interfaceC3048a2.mo12271u(522585464);
            if (listM88148g == null) {
                i16 = 0;
            } else {
                Iterator<T> it = listM88148g.iterator();
                while (it.hasNext()) {
                    C18465v0.m46468a((String) it.next(), new AbstractC52073a.b(null, null, C33519j.INSTANCE.m99526b(), null, 11, null), C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0, 0, null, interfaceC3048a2, (AbstractC52073a.b.f208126f << 3) | 384, 56);
                    i18 = i18;
                }
                i16 = i18;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            Offers.PriceLockup priceLockup2 = priceDisplay.getPriceLockup();
            if (priceLockup2 != null && (egdsPriceLockup = priceLockup2.getEgdsPriceLockup()) != null) {
                listM88149h = egdsPriceLockup.m88149h();
            }
            m95082L(listM88149h, interfaceC3048a2, i16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: hi1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32112a0.m95080J(str2, priceDisplay, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m95080J(String str, Offers.PriceDisplay priceDisplay, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95079I(str, priceDisplay, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m95081K(String str, Offers.PriceDisplay priceDisplay, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95079I(str, priceDisplay, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m95082L(final List<String> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1001277193);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1001277193, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.PriceSubtextStandard (LXOfferPriceDetailCard.kt:155)");
            }
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C18465v0.m46468a((String) it.next(), new AbstractC52073a.a(null, null, C33519j.INSTANCE.m99526b(), null, 11, null), C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.a.f208125f << 3) | 384, 56);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32112a0.m95083M(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m95083M(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95082L(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m95084N(final Offers.Footer footer, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ActivityDisclaimerDialogObject activityDisclaimerDialogObject;
        ActivityDisclaimerDialogObject activityDisclaimerDialogObject2;
        ActivityDisclaimerDialogObject.Trigger trigger;
        ActivityLinkDialogTrigger activityLinkDialogTrigger;
        ActivityLinkDialogTrigger.Analytics analytics;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1934978752);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(footer) ? 4 : 2) | i14;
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
                C3049b.m12472S(1934978752, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.ShowFooterInfoDialogView (LXOfferPriceDetailCard.kt:306)");
            }
            List<ActivityDisclaimerDialogObject.Content> listM252052a = null;
            C68042r.m213549l(((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking(), (footer == null || (activityDisclaimerDialogObject2 = footer.getActivityDisclaimerDialogObject()) == null || (trigger = activityDisclaimerDialogObject2.getTrigger()) == null || (activityLinkDialogTrigger = trigger.getActivityLinkDialogTrigger()) == null || (analytics = activityLinkDialogTrigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
            if (footer != null && (activityDisclaimerDialogObject = footer.getActivityDisclaimerDialogObject()) != null) {
                listM252052a = activityDisclaimerDialogObject.m252052a();
            }
            if (listM252052a != null && !listM252052a.isEmpty()) {
                C2724d.m10749a(onDismiss, C76975c.m241308e(-104901550, true, new a(footer, onDismiss), interfaceC3048aMo12172C, 54), null, C76975c.m241308e(-85360428, true, new b(listM252052a), interfaceC3048aMo12172C, 54), C76975c.m241308e(-75589867, true, new c(listM252052a), interfaceC3048aMo12172C, 54), null, C71323b.m223039a(C18515R.color.view__primary__background_color, interfaceC3048aMo12172C, 0), 0L, null, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 27696, 420);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32112a0.m95085O(footer, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m95085O(Offers.Footer footer, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95084N(footer, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m95086P(@NotNull final Offers.PriceDisplay priceDisplay, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ActivityDisclaimerDialogObject activityDisclaimerDialogObject;
        ActivityDisclaimerDialogObject activityDisclaimerDialogObject2;
        ActivityDisclaimerDialogObject.Trigger trigger;
        ActivityLinkDialogTrigger activityLinkDialogTrigger;
        ActivityLinkDialogTrigger.Analytics analytics;
        Intrinsics.checkNotNullParameter(priceDisplay, "priceDisplay");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1163908698);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(priceDisplay) ? 4 : 2) | i14;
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
                C3049b.m12472S(1163908698, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.ShowPriceInfoDialogView (LXOfferPriceDetailCard.kt:366)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Offers.Disclaimer disclaimer = priceDisplay.getDisclaimer();
            List<ActivityDisclaimerDialogObject.Content> listM252052a = null;
            C68042r.m213549l(tracking, (disclaimer == null || (activityDisclaimerDialogObject2 = disclaimer.getActivityDisclaimerDialogObject()) == null || (trigger = activityDisclaimerDialogObject2.getTrigger()) == null || (activityLinkDialogTrigger = trigger.getActivityLinkDialogTrigger()) == null || (analytics = activityLinkDialogTrigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
            Offers.Disclaimer disclaimer2 = priceDisplay.getDisclaimer();
            if (disclaimer2 != null && (activityDisclaimerDialogObject = disclaimer2.getActivityDisclaimerDialogObject()) != null) {
                listM252052a = activityDisclaimerDialogObject.m252052a();
            }
            if (listM252052a != null && !listM252052a.isEmpty()) {
                C2724d.m10749a(onDismiss, C76975c.m241308e(394304520, true, new d(priceDisplay, onDismiss), interfaceC3048aMo12172C, 54), null, C76975c.m241308e(866644166, true, new e(listM252052a), interfaceC3048aMo12172C, 54), C76975c.m241308e(1102813989, true, new f(listM252052a), interfaceC3048aMo12172C, 54), null, C71323b.m223039a(C18515R.color.view__primary__background_color, interfaceC3048aMo12172C, 0), 0L, null, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 27696, 420);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32112a0.m95087Q(priceDisplay, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m95087Q(Offers.PriceDisplay priceDisplay, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95086P(priceDisplay, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m95103p(@NotNull final Offers.PriceDisplay priceDisplay, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String accessibilityStrikeThroughDialogTrigger;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        EgdsPriceLockup egdsPriceLockup;
        ActivityDisclaimerDialogObject activityDisclaimerDialogObject;
        Intrinsics.checkNotNullParameter(priceDisplay, "priceDisplay");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1423019892);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(priceDisplay) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1423019892, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.FooterPriceDisplayView (LXOfferPriceDetailCard.kt:245)");
            }
            interfaceC3048aMo12172C.mo12271u(1536323103);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1536324462);
            if (m95104q(interfaceC53449i1)) {
                interfaceC3048aMo12172C.mo12271u(1536327121);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: hi1.x
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C32112a0.m95106s(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m95086P(priceDisplay, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i15 & 14) | 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion3.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Offers.Disclaimer disclaimer = priceDisplay.getDisclaimer();
            List<ActivityDisclaimerDialogObject.Content> listM252052a = (disclaimer == null || (activityDisclaimerDialogObject = disclaimer.getActivityDisclaimerDialogObject()) == null) ? null : activityDisclaimerDialogObject.m252052a();
            interfaceC3048aMo12172C.mo12271u(94474406);
            if (listM252052a == null) {
                i16 = 0;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                int i17 = C18515R.drawable.icon__info_outline;
                EnumC59867a enumC59867a = EnumC59867a.f237976g;
                int color = EnumC52075c.f208134e.getColor();
                Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(1579412646);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: hi1.y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C32112a0.m95107t(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8471d(modifierM7352o, false, null, null, (Function0) objMo12199O3, 7, null), "InfoIcon");
                Offers.PriceLockup priceLockup = priceDisplay.getPriceLockup();
                if (priceLockup == null || (egdsPriceLockup = priceLockup.getEgdsPriceLockup()) == null || (accessibilityStrikeThroughDialogTrigger = egdsPriceLockup.getAccessibilityStrikeThroughDialogTrigger()) == null) {
                    accessibilityStrikeThroughDialogTrigger = "";
                }
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = 0;
                C18470y.m46500a(i17, enumC59867a, modifierM15206a, accessibilityStrikeThroughDialogTrigger, Integer.valueOf(color), interfaceC3048a2, 48, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            Offers.PriceLockup priceLockup2 = priceDisplay.getPriceLockup();
            final EgdsPriceLockup egdsPriceLockup2 = priceLockup2 != null ? priceLockup2.getEgdsPriceLockup() : null;
            interfaceC3048a2.mo12271u(94496669);
            if (egdsPriceLockup2 != null) {
                interfaceC3048a2.mo12271u(1579427514);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(egdsPriceLockup2);
                Object objMo12199O4 = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: hi1.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C32112a0.m95108u(egdsPriceLockup2, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O4);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(companion2, (Function1) objMo12199O4);
                InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion3.m12809l(), interfaceC3048a2, i16);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, i16);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM241495c);
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                String strikeThroughPrice = egdsPriceLockup2.getStrikeThroughPrice();
                interfaceC3048a2.mo12271u(-1097896207);
                if (strikeThroughPrice != null) {
                    AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, C33520k.INSTANCE.m99539b(), 6, null);
                    C18518c c18518c = C18518c.f60317a;
                    int i18 = C18518c.f60318b;
                    InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                    C18465v0.m46468a(strikeThroughPrice, dVar, C1998d1.m7352o(companion2, c18518c.m48517z5(interfaceC3048a2, i18), c18518c.m48112A5(interfaceC3048a2, i18), c18518c.m48517z5(interfaceC3048a2, i18), 0.0f, 8, null), 0, 0, null, interfaceC3048a3, AbstractC52073a.d.f208128f << 3, 56);
                    interfaceC3048a2 = interfaceC3048a3;
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                String lockupPrice = egdsPriceLockup2.getLockupPrice();
                interfaceC3048a2.mo12271u(-1097873737);
                if (lockupPrice != null) {
                    InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
                    C18465v0.m46468a(lockupPrice, new AbstractC52073a.e(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99526b(), null, 10, null), C1998d1.m7352o(companion2, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048a4, AbstractC52073a.e.f208129f << 3, 56);
                    interfaceC3048a2 = interfaceC3048a4;
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32112a0.m95109v(priceDisplay, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final boolean m95104q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final void m95105r(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: s */
    public static final Unit m95106s(InterfaceC53449i1 interfaceC53449i1) {
        m95105r(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m95107t(InterfaceC53449i1 interfaceC53449i1) {
        m95105r(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m95108u(EgdsPriceLockup egdsPriceLockup, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, egdsPriceLockup.getAccessibilityPrice());
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m95109v(Offers.PriceDisplay priceDisplay, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95103p(priceDisplay, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m95110w(final Offers.PriceDetails priceDetails, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-185961218);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(priceDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-185961218, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.OfferPriceDetailView (LXOfferPriceDetailCard.kt:54)");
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
            m95071A(priceDetails != null ? priceDetails.getDetailsTitle() : null, priceDetails != null ? priceDetails.m251105d() : null, interfaceC3048aMo12172C, 0);
            C18452r.m46347a(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48143E4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
            m95079I(priceDetails != null ? priceDetails.getTotalTitle() : null, priceDetails != null ? priceDetails.getPriceDisplay() : null, interfaceC3048aMo12172C, 0);
            m95073C(priceDetails, interfaceC3048aMo12172C, i15 & 14);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32112a0.m95111x(priceDetails, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m95111x(Offers.PriceDetails priceDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95110w(priceDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m95112y(final Offers.PriceDetails priceDetails, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Offers.Badge badge;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1917786073);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(priceDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1917786073, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.PriceBadgeDisplay (LXOfferPriceDetailCard.kt:228)");
            }
            EgdsStandardBadge egdsStandardBadge = (priceDetails == null || (badge = priceDetails.getBadge()) == null) ? null : badge.getEgdsStandardBadge();
            if (egdsStandardBadge != null) {
                AbstractC77610d abstractC77610dM213522b = C68039o.m213522b(egdsStandardBadge.getTheme(), EnumC77608b.f316456j);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C7810a.m32195a(abstractC77610dM213522b, C3080h.m12843a(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), C2329e.m8720d(c18518c.m48407m(interfaceC3048aMo12172C, i16))), egdsStandardBadge.getText(), C35325f.m105610h(egdsStandardBadge, interfaceC3048aMo12172C, 0), null, interfaceC3048aMo12172C, AbstractC77610d.f316499b | (AbstractC79166b.f326105c << 9), 16);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32112a0.m95113z(priceDetails, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m95113z(Offers.PriceDetails priceDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95112y(priceDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
