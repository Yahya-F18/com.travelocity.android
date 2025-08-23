package ii2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import db3.EGDSColorTheme;
import ge.EgdsPlainText;
import ii2.C34672n0;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C73886t0;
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
import p307i2.C33510a;
import p307i2.C33519j;
import p396l2.C42774w;
import p658v0.C76975c;
import p724x1.C81400d;
import p724x1.SpanStyle;
import p813zj.LoyaltyAccountBadge;
import re.LoyaltyIconAndDescription;
import re.LoyaltyProgramTitle;
import re.LoyaltyRewardsValueSection;
import re.LoyaltyUniversalPopUpDialog;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;

/* compiled from: AccountSummarySlimComposable.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aQ\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aO\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0003¢\u0006\u0004\b\u0010\u0010\u000f\u001a!\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a5\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a!\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000bH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001e²\u0006\u000e\u0010\u001d\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lzj/n1;", "badge", "Lre/j10;", "loyaltyRewardsValueSection", "Ltz2/v;", "tracking", "Ldb3/c;", "theme", "Lkotlin/Function1;", "", "", "linkClick", "k", "(Landroidx/compose/ui/Modifier;Lzj/n1;Lre/j10;Ltz2/v;Ldb3/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "n", TextNodeElement.JSON_PROPERTY_TEXT, "s", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "w", "(Lre/j10;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "normalText", "superText", "u", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "q", "(Lre/j10;Landroidx/compose/runtime/a;I)V", "", "showSummaryInfo", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ii2.n0 */
/* loaded from: classes18.dex */
public final class C34672n0 {

    /* compiled from: AccountSummarySlimComposable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ii2.n0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f131896d;

        /* renamed from: e */
        public final /* synthetic */ LoyaltyAccountBadge f131897e;

        /* renamed from: f */
        public final /* synthetic */ LoyaltyRewardsValueSection f131898f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f131899g;

        /* renamed from: h */
        public final /* synthetic */ EGDSColorTheme f131900h;

        /* renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f131901i;

        /* compiled from: AccountSummarySlimComposable.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ii2.n0$a$a, reason: collision with other inner class name */
        public static final class C89803a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f131902d;

            /* renamed from: e */
            public final /* synthetic */ LoyaltyAccountBadge f131903e;

            /* renamed from: f */
            public final /* synthetic */ LoyaltyRewardsValueSection f131904f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC74590v f131905g;

            /* renamed from: h */
            public final /* synthetic */ EGDSColorTheme f131906h;

            /* renamed from: i */
            public final /* synthetic */ Function1<String, Unit> f131907i;

            /* JADX WARN: Multi-variable type inference failed */
            public C89803a(Modifier modifier, LoyaltyAccountBadge loyaltyAccountBadge, LoyaltyRewardsValueSection loyaltyRewardsValueSection, InterfaceC74590v interfaceC74590v, EGDSColorTheme eGDSColorTheme, Function1<? super String, Unit> function1) {
                this.f131902d = modifier;
                this.f131903e = loyaltyAccountBadge;
                this.f131904f = loyaltyRewardsValueSection;
                this.f131905g = interfaceC74590v;
                this.f131906h = eGDSColorTheme;
                this.f131907i = function1;
            }

            /* renamed from: a */
            public final void m103365a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-934560128, i14, -1, "com.eg.shareduicomponents.loyaltyaccountsummary.AccountSummarySlim.<anonymous>.<anonymous> (AccountSummarySlimComposable.kt:72)");
                }
                C34672n0.m103351n(this.f131902d, this.f131903e, this.f131904f, this.f131905g, this.f131906h, this.f131907i, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m103365a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, LoyaltyAccountBadge loyaltyAccountBadge, LoyaltyRewardsValueSection loyaltyRewardsValueSection, InterfaceC74590v interfaceC74590v, EGDSColorTheme eGDSColorTheme, Function1<? super String, Unit> function1) {
            this.f131896d = modifier;
            this.f131897e = loyaltyAccountBadge;
            this.f131898f = loyaltyRewardsValueSection;
            this.f131899g = interfaceC74590v;
            this.f131900h = eGDSColorTheme;
            this.f131901i = function1;
        }

        /* renamed from: a */
        public final void m103364a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-184302737, i14, -1, "com.eg.shareduicomponents.loyaltyaccountsummary.AccountSummarySlim.<anonymous> (AccountSummarySlimComposable.kt:63)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-934560128, true, new C89803a(this.f131896d, this.f131897e, this.f131898f, this.f131899g, this.f131900h, this.f131901i), interfaceC3048a, 54), 2, null), null, null, null, EnumC68178c.f272727d, true, false, 78, null), C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), "AccountSummarySlimVisibility"), null, interfaceC3048a, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m103364a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AccountSummarySlimComposable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ii2.n0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f131908d;

        /* renamed from: e */
        public final /* synthetic */ LoyaltyAccountBadge f131909e;

        /* renamed from: f */
        public final /* synthetic */ LoyaltyRewardsValueSection f131910f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f131911g;

        /* renamed from: h */
        public final /* synthetic */ Function1<String, Unit> f131912h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, LoyaltyAccountBadge loyaltyAccountBadge, LoyaltyRewardsValueSection loyaltyRewardsValueSection, InterfaceC74590v interfaceC74590v, Function1<? super String, Unit> function1) {
            this.f131908d = modifier;
            this.f131909e = loyaltyAccountBadge;
            this.f131910f = loyaltyRewardsValueSection;
            this.f131911g = interfaceC74590v;
            this.f131912h = function1;
        }

        /* renamed from: a */
        public final void m103366a(InterfaceC3048a interfaceC3048a, int i14) {
            String text;
            LoyaltyRewardsValueSection.SupportingMessage supportingMessage;
            EgdsPlainText egdsPlainText;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1181232083, i14, -1, "com.eg.shareduicomponents.loyaltyaccountsummary.AccountSummarySlimContent.<anonymous> (AccountSummarySlimComposable.kt:126)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(this.f131908d, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48247R4(interfaceC3048a, i15), 5, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion.m12804g();
            LoyaltyAccountBadge loyaltyAccountBadge = this.f131909e;
            LoyaltyRewardsValueSection loyaltyRewardsValueSection = this.f131910f;
            InterfaceC74590v interfaceC74590v = this.f131911g;
            Function1<String, Unit> function1 = this.f131912h;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12804g, interfaceC3048a, 48);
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
            C34635b.m103251b(null, loyaltyAccountBadge, interfaceC3048a, 0, 1);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48128C5(interfaceC3048a, i15)), interfaceC3048a, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12804g(), interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion3);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            loyaltyRewardsValueSection.m200995b();
            C34672n0.m103360w(loyaltyRewardsValueSection, interfaceC74590v, function1, interfaceC3048a, 0, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48517z5(interfaceC3048a, i15)), interfaceC3048a, 0);
            C34672n0.m103354q(loyaltyRewardsValueSection, interfaceC3048a, 0);
            List<LoyaltyRewardsValueSection.SupportingMessage> listM200995b = loyaltyRewardsValueSection.m200995b();
            int size = listM200995b != null ? listM200995b.size() : 0;
            interfaceC3048a.mo12271u(1063611549);
            if (size > 0) {
                if (listM200995b == null || (supportingMessage = (LoyaltyRewardsValueSection.SupportingMessage) CollectionsKt.m123365x0(listM200995b, 0)) == null || (egdsPlainText = supportingMessage.getEgdsPlainText()) == null || (text = egdsPlainText.getText()) == null) {
                    text = "";
                }
                if (text.length() > 0) {
                    C34672n0.m103356s(null, text, interfaceC3048a, 0, 1);
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m103366a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AccountSummarySlimComposable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ii2.n0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyRewardsValueSection f131913d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f131914e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f131915f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(LoyaltyRewardsValueSection loyaltyRewardsValueSection, Function1<? super String, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f131913d = loyaltyRewardsValueSection;
            this.f131914e = function1;
            this.f131915f = interfaceC53449i1;
        }

        /* renamed from: i */
        public static final Unit m103369i(Function1 function1, String link) {
            Intrinsics.checkNotNullParameter(link, "link");
            function1.invoke(link);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m103370k(InterfaceC53449i1 interfaceC53449i1) {
            C34672n0.m103363z(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m103371h(InterfaceC3048a interfaceC3048a, int i14) {
            LoyaltyIconAndDescription loyaltyIconAndDescription;
            LoyaltyIconAndDescription.Dialog dialog;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1483889998, i14, -1, "com.eg.shareduicomponents.loyaltyaccountsummary.RewardsTextAndIcon.<anonymous> (AccountSummarySlimComposable.kt:193)");
            }
            LoyaltyProgramTitle.InfoIconAndDescription infoIconAndDescription = this.f131913d.getTitle().getLoyaltyProgramTitle().getInfoIconAndDescription();
            LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog = (infoIconAndDescription == null || (loyaltyIconAndDescription = infoIconAndDescription.getLoyaltyIconAndDescription()) == null || (dialog = loyaltyIconAndDescription.getDialog()) == null) ? null : dialog.getLoyaltyUniversalPopUpDialog();
            if (loyaltyUniversalPopUpDialog != null) {
                final Function1<String, Unit> function1 = this.f131914e;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f131915f;
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "AccountSummaryLoyaltyUniversalPopUpDialog");
                interfaceC3048a.mo12271u(-131976926);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ii2.o0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34672n0.c.m103369i(function1, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function1 function12 = (Function1) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-131973029);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: ii2.p0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C34672n0.c.m103370k(interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C73886t0.m232988I(loyaltyUniversalPopUpDialog, modifierM15206a, function12, (Function0) objMo12199O2, interfaceC3048a, 3120, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m103371h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m103331A(InterfaceC53449i1 interfaceC53449i1) {
        m103363z(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m103332B(LoyaltyRewardsValueSection loyaltyRewardsValueSection, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m103360w(loyaltyRewardsValueSection, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0134  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m103348k(androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull final p813zj.LoyaltyAccountBadge r20, @org.jetbrains.annotations.NotNull re.LoyaltyRewardsValueSection r21, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r22, db3.EGDSColorTheme r23, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ii2.C34672n0.m103348k(androidx.compose.ui.Modifier, zj.n1, re.j10, tz2.v, db3.c, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m103349l(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m103350m(Modifier modifier, LoyaltyAccountBadge loyaltyAccountBadge, LoyaltyRewardsValueSection loyaltyRewardsValueSection, InterfaceC74590v interfaceC74590v, EGDSColorTheme eGDSColorTheme, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m103348k(modifier, loyaltyAccountBadge, loyaltyRewardsValueSection, interfaceC74590v, eGDSColorTheme, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m103351n(final androidx.compose.p019ui.Modifier r14, final p813zj.LoyaltyAccountBadge r15, final re.LoyaltyRewardsValueSection r16, final tz2.InterfaceC74590v r17, final db3.EGDSColorTheme r18, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ii2.C34672n0.m103351n(androidx.compose.ui.Modifier, zj.n1, re.j10, tz2.v, db3.c, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m103352o(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m103353p(Modifier modifier, LoyaltyAccountBadge loyaltyAccountBadge, LoyaltyRewardsValueSection loyaltyRewardsValueSection, InterfaceC74590v interfaceC74590v, EGDSColorTheme eGDSColorTheme, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m103351n(modifier, loyaltyAccountBadge, loyaltyRewardsValueSection, interfaceC74590v, eGDSColorTheme, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m103354q(final LoyaltyRewardsValueSection loyaltyRewardsValueSection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(833367106);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyRewardsValueSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(833367106, i15, -1, "com.eg.shareduicomponents.loyaltyaccountsummary.RewardsAmount (AccountSummarySlimComposable.kt:261)");
            }
            C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, "RewardsAmount"), new EGDSTypographyAttributes(loyaltyRewardsValueSection.getRewardsAmount(), null, true, null, null, 0, 58, null), AbstractC52077e.e.f208193b, interfaceC3048aMo12172C, (AbstractC52077e.e.f208202k << 6) | (EGDSTypographyAttributes.f58720g << 3) | 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ii2.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34672n0.m103355r(loyaltyRewardsValueSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m103355r(LoyaltyRewardsValueSection loyaltyRewardsValueSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103354q(loyaltyRewardsValueSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m103356s(Modifier modifier, final String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(169063054);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(169063054, i16, -1, "com.eg.shareduicomponents.loyaltyaccountsummary.RewardsExpiringSoonText (AccountSummarySlimComposable.kt:164)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "rewardsExpiringSoonText");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C18465v0.m46468a(str, new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99525a(), null, 11, null), null, 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | (AbstractC52073a.c.f208127f << 3), 60);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ii2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34672n0.m103357t(modifier3, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m103357t(Modifier modifier, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m103356s(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m103358u(final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(82744189);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(82744189, i15, -1, "com.eg.shareduicomponents.loyaltyaccountsummary.RewardsText (AccountSummarySlimComposable.kt:234)");
            }
            C81400d.a aVar = new C81400d.a(0, 1, null);
            C33510a.Companion companion = C33510a.INSTANCE;
            int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, C33510a.m99412c(companion.m99419a()), null, null, 0L, null, null, null, null, 65279, null));
            try {
                aVar.m257448g(str);
                Unit unit = Unit.f159932a;
                aVar.m257453l(iM257456o);
                iM257456o = aVar.m257456o(new SpanStyle(0L, C42774w.m134876f(8), null, null, null, null, null, 0L, C33510a.m99412c(companion.m99420b()), null, null, 0L, null, null, null, null, 65277, null));
                try {
                    aVar.m257448g(str2 == null ? "" : str2);
                    aVar.m257453l(iM257456o);
                    C18465v0.m46469b(aVar.m257458q(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), "rewardsTextRewardsActivity"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            } finally {
                aVar.m257453l(iM257456o);
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ii2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34672n0.m103359v(str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m103359v(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103358u(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f8  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m103360w(final re.LoyaltyRewardsValueSection r20, final tz2.InterfaceC74590v r21, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ii2.C34672n0.m103360w(re.j10, tz2.v, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m103361x(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final boolean m103362y(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: z */
    public static final void m103363z(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
