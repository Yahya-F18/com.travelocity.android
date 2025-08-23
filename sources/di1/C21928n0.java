package di1;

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
import ci1.Footer;
import ci1.LineItem;
import ci1.PriceDetails;
import ci1.PriceDisplay;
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

/* compiled from: LXOfferPriceDetailCardNew.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\n\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\u000f\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0012\u001a\u00020\u00022\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0014\u0010\u0004\u001a\u0019\u0010\u0015\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0015\u0010\u0004\u001a\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u001c\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a%\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006#²\u0006\u000e\u0010!\u001a\u00020 8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020 8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lci1/q;", "priceDetails", "", "w", "(Lci1/q;Landroidx/compose/runtime/a;I)V", "", "detailTitle", "", "Lci1/l;", "lineItems", "A", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "totalTitle", "Lci1/r;", "priceDisplay", "I", "(Ljava/lang/String;Lci1/r;Landroidx/compose/runtime/a;I)V", "priceSubtextStandard", "L", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "C", "y", "p", "(Lci1/r;Landroidx/compose/runtime/a;I)V", "Lci1/g;", "dialog", "Lkotlin/Function0;", "onDismiss", "N", "(Lci1/g;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "P", "(Lci1/r;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "showPriceInfoDialog", "showFooterInfoDialog", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: di1.n0 */
/* loaded from: classes18.dex */
public final class C21928n0 {

    /* compiled from: LXOfferPriceDetailCardNew.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: di1.n0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Footer f75861d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f75862e;

        public a(Footer footer, Function0<Unit> function0) {
            this.f75861d = footer;
            this.f75862e = function0;
        }

        /* renamed from: a */
        public final void m64361a(InterfaceC3048a interfaceC3048a, int i14) {
            EgdsButton egdsButton;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(484830114, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.ShowFooterInfoDialogViewNew.<anonymous> (LXOfferPriceDetailCardNew.kt:340)");
            }
            String primary = null;
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Footer footer = this.f75861d;
            Function0<Unit> function0 = this.f75862e;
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
            EgdsActionDialog.Button button = (EgdsActionDialog.Button) CollectionsKt.m123365x0(footer.getDisclaimer().getDialog().getEgdsActionDialog().getFooter().m87943a(), 0);
            if (button != null && (egdsButton = button.getEgdsButton()) != null) {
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
            m64361a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXOfferPriceDetailCardNew.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: di1.n0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ActivityDisclaimerDialogObject.Content> f75863d;

        public b(List<ActivityDisclaimerDialogObject.Content> list) {
            this.f75863d = list;
        }

        /* renamed from: a */
        public final void m64362a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-387580448, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.ShowFooterInfoDialogViewNew.<anonymous> (LXOfferPriceDetailCardNew.kt:320)");
            }
            Iterator<T> it = this.f75863d.iterator();
            while (it.hasNext()) {
                EgdsHeading egdsHeading = ((ActivityDisclaimerDialogObject.Content) it.next()).getEgdsHeading();
                interfaceC3048a.mo12271u(-349909829);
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
            m64362a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXOfferPriceDetailCardNew.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: di1.n0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ActivityDisclaimerDialogObject.Content> f75864d;

        public c(List<ActivityDisclaimerDialogObject.Content> list) {
            this.f75864d = list;
        }

        /* renamed from: a */
        public final void m64363a(InterfaceC3048a interfaceC3048a, int i14) {
            String text;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1323697919, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.ShowFooterInfoDialogViewNew.<anonymous> (LXOfferPriceDetailCardNew.kt:330)");
            }
            for (ActivityDisclaimerDialogObject.Content content : this.f75864d) {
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
            m64363a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXOfferPriceDetailCardNew.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: di1.n0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PriceDisplay f75865d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f75866e;

        public d(PriceDisplay priceDisplay, Function0<Unit> function0) {
            this.f75865d = priceDisplay;
            this.f75866e = function0;
        }

        /* renamed from: a */
        public final void m64364a(InterfaceC3048a interfaceC3048a, int i14) {
            EgdsButton egdsButton;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1009305680, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.ShowPriceInfoDialogViewNew.<anonymous> (LXOfferPriceDetailCardNew.kt:400)");
            }
            String primary = null;
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            PriceDisplay priceDisplay = this.f75865d;
            Function0<Unit> function0 = this.f75866e;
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
            EgdsActionDialog.Button button = (EgdsActionDialog.Button) CollectionsKt.m123365x0(priceDisplay.getDisclaimer().getDialog().getEgdsActionDialog().getFooter().m87943a(), 0);
            if (button != null && (egdsButton = button.getEgdsButton()) != null) {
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
            m64364a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXOfferPriceDetailCardNew.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: di1.n0$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ActivityDisclaimerDialogObject.Content> f75867d;

        public e(List<ActivityDisclaimerDialogObject.Content> list) {
            this.f75867d = list;
        }

        /* renamed from: a */
        public final void m64365a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1730225102, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.ShowPriceInfoDialogViewNew.<anonymous> (LXOfferPriceDetailCardNew.kt:380)");
            }
            Iterator<T> it = this.f75867d.iterator();
            while (it.hasNext()) {
                EgdsHeading egdsHeading = ((ActivityDisclaimerDialogObject.Content) it.next()).getEgdsHeading();
                interfaceC3048a.mo12271u(686889051);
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
            m64365a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXOfferPriceDetailCardNew.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: di1.n0$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ActivityDisclaimerDialogObject.Content> f75868d;

        public f(List<ActivityDisclaimerDialogObject.Content> list) {
            this.f75868d = list;
        }

        /* renamed from: a */
        public final void m64366a(InterfaceC3048a interfaceC3048a, int i14) {
            String text;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2090684813, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.ShowPriceInfoDialogViewNew.<anonymous> (LXOfferPriceDetailCardNew.kt:390)");
            }
            for (ActivityDisclaimerDialogObject.Content content : this.f75868d) {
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
            m64366a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m64318A(String str, final List<LineItem> list, InterfaceC3048a interfaceC3048a, final int i14) {
        final String str2;
        InterfaceC3048a interfaceC3048a2;
        Object obj;
        float f14;
        InterfaceC3048a interfaceC3048a3;
        InterfaceC3048a interfaceC3048a4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1019678449);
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
                C3049b.m12472S(1019678449, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.PriceDetailHeaderViewNew (LXOfferPriceDetailCardNew.kt:82)");
            }
            interfaceC3048aMo12172C.mo12271u(42405246);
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
                for (LineItem lineItem : list) {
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
                    interfaceC3048a2.mo12271u(1160203846);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C21928n0.m64319B(str2, list, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m64319B(String str, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64318A(str, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m64320C(final PriceDetails priceDetails, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        List<Footer> listM33688c;
        Footer footer;
        EgdsPlainText egdsPlainText;
        List<Footer> listM33688c2;
        Footer footer2;
        ActivityDisclaimerDialogObject disclaimer;
        ActivityDisclaimerDialogObject.Trigger trigger;
        List<Footer> listM33688c3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1373760818);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(priceDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1373760818, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.PriceDetailViewNew (LXOfferPriceDetailCardNew.kt:174)");
            }
            interfaceC3048aMo12172C.mo12271u(-507126659);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-507125245);
            if (m64321D(interfaceC53449i1) && priceDetails != null && (listM33688c3 = priceDetails.m33688c()) != null && (!listM33688c3.isEmpty())) {
                Footer footer3 = (Footer) CollectionsKt.m123361v0(priceDetails.m33688c());
                interfaceC3048aMo12172C.mo12271u(-507120658);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: di1.h0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21928n0.m64323F(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m64331N(footer3, (Function0) objMo12199O2, interfaceC3048aMo12172C, 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12807j = companion3.m12807j();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12807j, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m64359y(priceDetails, interfaceC3048aMo12172C, i15 & 14);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7422c(), companion3.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            ActivityLinkDialogTrigger activityLinkDialogTrigger = (priceDetails == null || (listM33688c2 = priceDetails.m33688c()) == null || (footer2 = (Footer) CollectionsKt.m123365x0(listM33688c2, 0)) == null || (disclaimer = footer2.getDisclaimer()) == null || (trigger = disclaimer.getTrigger()) == null) ? null : trigger.getActivityLinkDialogTrigger();
            interfaceC3048aMo12172C.mo12271u(381561262);
            if (activityLinkDialogTrigger == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                int i17 = C18515R.drawable.icon__info_outline;
                EnumC59867a enumC59867a = EnumC59867a.f237976g;
                int color = EnumC52075c.f208134e.getColor();
                interfaceC3048aMo12172C.mo12271u(1284645234);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: di1.i0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21928n0.m64324G(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18470y.m46500a(i17, enumC59867a, C3519q2.m15206a(C2258n.m8471d(companion2, false, null, null, (Function0) objMo12199O3, 7, null), "Free cancellation icon"), activityLinkDialogTrigger.getAccessibility(), Integer.valueOf(color), interfaceC3048aMo12172C, 48, 0);
                C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48517z5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                C18465v0.m46468a(activityLinkDialogTrigger.getLabel(), new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99526b(), null, 11, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            String text = (priceDetails == null || (listM33688c = priceDetails.m33688c()) == null || (footer = (Footer) CollectionsKt.m123365x0(listM33688c, 1)) == null || (egdsPlainText = footer.getEgdsPlainText()) == null) ? null : egdsPlainText.getText();
            interfaceC3048a2.mo12271u(1933001909);
            if (text != null) {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C18465v0.m46468a(text, new AbstractC52073a.b(null, null, C33519j.INSTANCE.m99526b(), null, 11, null), C1998d1.m7352o(companion2, 0.0f, c18518c.m48517z5(interfaceC3048a2, i16), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048a3, AbstractC52073a.b.f208126f << 3, 56);
                interfaceC3048a2 = interfaceC3048a3;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21928n0.m64325H(priceDetails, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final boolean m64321D(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: E */
    public static final void m64322E(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: F */
    public static final Unit m64323F(InterfaceC53449i1 interfaceC53449i1) {
        m64322E(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m64324G(InterfaceC53449i1 interfaceC53449i1) {
        m64322E(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m64325H(PriceDetails priceDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64320C(priceDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m64326I(final String str, final PriceDisplay priceDisplay, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-114660188);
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
                C3049b.m12472S(-114660188, i17, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.PriceDisplayViewNew (LXOfferPriceDetailCardNew.kt:127)");
            }
            if (priceDisplay == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.f0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C21928n0.m64328K(str, priceDisplay, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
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
            interfaceC3048aMo12172C.mo12271u(710300433);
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
            m64350p(priceDisplay, interfaceC3048a2, (i17 >> 3) & 14);
            interfaceC3048a2.mo12244l();
            EgdsPriceLockup priceLockup = priceDisplay.getPriceLockup();
            List<String> listM88148g = priceLockup != null ? priceLockup.m88148g() : null;
            interfaceC3048a2.mo12271u(403290814);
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
            EgdsPriceLockup priceLockup2 = priceDisplay.getPriceLockup();
            m64329L(priceLockup2 != null ? priceLockup2.m88149h() : null, interfaceC3048a2, i16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: di1.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21928n0.m64327J(str2, priceDisplay, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m64327J(String str, PriceDisplay priceDisplay, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64326I(str, priceDisplay, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m64328K(String str, PriceDisplay priceDisplay, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64326I(str, priceDisplay, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m64329L(final List<String> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1108694705);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1108694705, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.PriceSubtextStandardNew (LXOfferPriceDetailCardNew.kt:158)");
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21928n0.m64330M(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m64330M(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64329L(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m64331N(final Footer footer, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ActivityDisclaimerDialogObject disclaimer;
        ActivityDisclaimerDialogObject disclaimer2;
        ActivityDisclaimerDialogObject.Trigger trigger;
        ActivityLinkDialogTrigger activityLinkDialogTrigger;
        ActivityLinkDialogTrigger.Analytics analytics;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(169917556);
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
                C3049b.m12472S(169917556, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.ShowFooterInfoDialogViewNew (LXOfferPriceDetailCardNew.kt:306)");
            }
            List<ActivityDisclaimerDialogObject.Content> listM252052a = null;
            C68042r.m213549l(((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking(), (footer == null || (disclaimer2 = footer.getDisclaimer()) == null || (trigger = disclaimer2.getTrigger()) == null || (activityLinkDialogTrigger = trigger.getActivityLinkDialogTrigger()) == null || (analytics = activityLinkDialogTrigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
            if (footer != null && (disclaimer = footer.getDisclaimer()) != null) {
                listM252052a = disclaimer.m252052a();
            }
            if (listM252052a != null && !listM252052a.isEmpty()) {
                C2724d.m10749a(onDismiss, C76975c.m241308e(484830114, true, new a(footer, onDismiss), interfaceC3048aMo12172C, 54), null, C76975c.m241308e(-387580448, true, new b(listM252052a), interfaceC3048aMo12172C, 54), C76975c.m241308e(1323697919, true, new c(listM252052a), interfaceC3048aMo12172C, 54), null, C71323b.m223039a(C18515R.color.view__primary__background_color, interfaceC3048aMo12172C, 0), 0L, null, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 27696, 420);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21928n0.m64332O(footer, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m64332O(Footer footer, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64331N(footer, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m64333P(@NotNull final PriceDisplay priceDisplay, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ActivityDisclaimerDialogObject.Trigger trigger;
        ActivityLinkDialogTrigger activityLinkDialogTrigger;
        ActivityLinkDialogTrigger.Analytics analytics;
        Intrinsics.checkNotNullParameter(priceDisplay, "priceDisplay");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1631066654);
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
                C3049b.m12472S(1631066654, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.ShowPriceInfoDialogViewNew (LXOfferPriceDetailCardNew.kt:365)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            ActivityDisclaimerDialogObject disclaimer = priceDisplay.getDisclaimer();
            C68042r.m213549l(tracking, (disclaimer == null || (trigger = disclaimer.getTrigger()) == null || (activityLinkDialogTrigger = trigger.getActivityLinkDialogTrigger()) == null || (analytics = activityLinkDialogTrigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
            ActivityDisclaimerDialogObject disclaimer2 = priceDisplay.getDisclaimer();
            List<ActivityDisclaimerDialogObject.Content> listM252052a = disclaimer2 != null ? disclaimer2.m252052a() : null;
            if (listM252052a != null && !listM252052a.isEmpty()) {
                C2724d.m10749a(onDismiss, C76975c.m241308e(-1009305680, true, new d(priceDisplay, onDismiss), interfaceC3048aMo12172C, 54), null, C76975c.m241308e(-1730225102, true, new e(listM252052a), interfaceC3048aMo12172C, 54), C76975c.m241308e(-2090684813, true, new f(listM252052a), interfaceC3048aMo12172C, 54), null, C71323b.m223039a(C18515R.color.view__primary__background_color, interfaceC3048aMo12172C, 0), 0L, null, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 27696, 420);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21928n0.m64334Q(priceDisplay, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m64334Q(PriceDisplay priceDisplay, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64333P(priceDisplay, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m64350p(@NotNull final PriceDisplay priceDisplay, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String accessibilityStrikeThroughDialogTrigger;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        Intrinsics.checkNotNullParameter(priceDisplay, "priceDisplay");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2053476828);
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
                C3049b.m12472S(2053476828, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.FooterPriceDisplayViewNew (LXOfferPriceDetailCardNew.kt:245)");
            }
            interfaceC3048aMo12172C.mo12271u(-1498794385);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1498793023);
            if (m64351q(interfaceC53449i1)) {
                interfaceC3048aMo12172C.mo12271u(-1498790271);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: di1.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21928n0.m64353s(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m64333P(priceDisplay, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i15 & 14) | 48);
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
            ActivityDisclaimerDialogObject disclaimer = priceDisplay.getDisclaimer();
            List<ActivityDisclaimerDialogObject.Content> listM252052a = disclaimer != null ? disclaimer.m252052a() : null;
            interfaceC3048aMo12172C.mo12271u(-137605819);
            if (listM252052a == null) {
                i16 = 0;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                int i17 = C18515R.drawable.icon__info_outline;
                EnumC59867a enumC59867a = EnumC59867a.f237976g;
                int color = EnumC52075c.f208134e.getColor();
                Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(-626155178);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: di1.b0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21928n0.m64354t(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8471d(modifierM7352o, false, null, null, (Function0) objMo12199O3, 7, null), "InfoIcon");
                EgdsPriceLockup priceLockup = priceDisplay.getPriceLockup();
                if (priceLockup == null || (accessibilityStrikeThroughDialogTrigger = priceLockup.getAccessibilityStrikeThroughDialogTrigger()) == null) {
                    accessibilityStrikeThroughDialogTrigger = "";
                }
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = 0;
                C18470y.m46500a(i17, enumC59867a, modifierM15206a, accessibilityStrikeThroughDialogTrigger, Integer.valueOf(color), interfaceC3048a2, 48, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            final EgdsPriceLockup priceLockup2 = priceDisplay.getPriceLockup();
            interfaceC3048a2.mo12271u(-137584627);
            if (priceLockup2 != null) {
                interfaceC3048a2.mo12271u(-626141398);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(priceLockup2);
                Object objMo12199O4 = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: di1.c0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C21928n0.m64355u(priceLockup2, (InterfaceC77038w) obj);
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
                String strikeThroughPrice = priceLockup2.getStrikeThroughPrice();
                interfaceC3048a2.mo12271u(381949793);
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
                String lockupPrice = priceLockup2.getLockupPrice();
                interfaceC3048a2.mo12271u(381972263);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21928n0.m64356v(priceDisplay, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final boolean m64351q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final void m64352r(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: s */
    public static final Unit m64353s(InterfaceC53449i1 interfaceC53449i1) {
        m64352r(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m64354t(InterfaceC53449i1 interfaceC53449i1) {
        m64352r(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m64355u(EgdsPriceLockup egdsPriceLockup, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, egdsPriceLockup.getAccessibilityPrice());
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m64356v(PriceDisplay priceDisplay, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64350p(priceDisplay, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m64357w(final PriceDetails priceDetails, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1423868690);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(priceDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1423868690, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.OfferPriceDetailViewNew (LXOfferPriceDetailCardNew.kt:57)");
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
            m64318A(priceDetails != null ? priceDetails.getDetailsTitle() : null, priceDetails != null ? priceDetails.m33689d() : null, interfaceC3048aMo12172C, 0);
            C18452r.m46347a(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48143E4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
            m64326I(priceDetails != null ? priceDetails.getTotalTitle() : null, priceDetails != null ? priceDetails.getPriceDisplay() : null, interfaceC3048aMo12172C, 0);
            m64320C(priceDetails, interfaceC3048aMo12172C, i15 & 14);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21928n0.m64358x(priceDetails, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m64358x(PriceDetails priceDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64357w(priceDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m64359y(final PriceDetails priceDetails, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-400400823);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(priceDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-400400823, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.PriceBadgeDisplayNew (LXOfferPriceDetailCardNew.kt:228)");
            }
            EgdsStandardBadge badge = priceDetails != null ? priceDetails.getBadge() : null;
            if (badge != null) {
                AbstractC77610d abstractC77610dM213522b = C68039o.m213522b(badge.getTheme(), EnumC77608b.f316456j);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C7810a.m32195a(abstractC77610dM213522b, C3080h.m12843a(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), C2329e.m8720d(c18518c.m48407m(interfaceC3048aMo12172C, i16))), badge.getText(), C35325f.m105610h(badge, interfaceC3048aMo12172C, 0), null, interfaceC3048aMo12172C, AbstractC77610d.f316499b | (AbstractC79166b.f326105c << 9), 16);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21928n0.m64360z(priceDetails, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m64360z(PriceDetails priceDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64359y(priceDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
