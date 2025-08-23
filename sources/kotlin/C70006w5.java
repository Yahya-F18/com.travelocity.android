package kotlin;

import ac.AffiliatesCuratedTripItineraryItemCardFragment;
import ac.AffiliatesCuratedTripSuccessResponseFragment;
import ac.AffiliatesStubTripsSaveItemFragment;
import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2813t;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C70006w5;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p307i2.C33519j;
import p378kc.AffiliatesDialog;
import p378kc.AffiliatesShareLinkAction;
import p378kc.AffiliatesText;
import p396l2.C42759h;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qr1.C62963h;
import tz2.InterfaceC74590v;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: StubTripsSaveItemView.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u000f\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0017\u0010\u0016\u001a%\u0010\u0018\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001d\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006\"²\u0006\u000e\u0010!\u001a\u00020 8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010!\u001a\u00020 8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lac/w0;", "tripsSaveItemFragment", "Lac/s5;", "stubTripsSaveItemFragment", "", "u", "(Landroidx/compose/ui/Modifier;Lac/w0;Lac/s5;Landroidx/compose/runtime/a;II)V", "Lkc/ra;", "affiliatesDialog", "Lkotlin/Function0;", "onDismiss", "Lac/o2;", "affiliatesCuratedTripSuccessResponseFragment", "q", "(Lac/w0;Lkc/ra;Lkotlin/jvm/functions/Function0;Lac/o2;Landroidx/compose/runtime/a;II)V", "onClose", "onPrimaryButtonClick", "k", "(Lkc/ra;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "o", "(Lkc/ra;Landroidx/compose/runtime/a;I)V", "i", "m", "(Lkc/ra;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "shareUrl", "Landroid/content/Context;", "context", "B", "(Ljava/lang/String;Landroid/content/Context;)V", "", "showDialog", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sv1.w5 */
/* loaded from: classes18.dex */
public final class C70006w5 {

    /* compiled from: StubTripsSaveItemView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.w5$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f280281d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesDialog f280282e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f280283f;

        public a(Function0<Unit> function0, AffiliatesDialog affiliatesDialog, Function0<Unit> function02) {
            this.f280281d = function0;
            this.f280282e = affiliatesDialog;
            this.f280283f = function02;
        }

        /* renamed from: a */
        public final void m218501a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1765313650, i14, -1, "com.eg.shareduicomponents.curatedtrips.StubTripsSaveDialogContent.<anonymous> (StubTripsSaveItemView.kt:152)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion.m12804g();
            Function0<Unit> function0 = this.f280281d;
            AffiliatesDialog affiliatesDialog = this.f280282e;
            Function0<Unit> function02 = this.f280283f;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340257k, null, 2, null), new AbstractC82436f.IconOnly(C18515R.drawable.icon__close, null, 2, null), null, false, false, false, null, 124, null), function0, C3519q2.m15206a(C2044s.f10280a.mo7548c(companion2, companion.m12808k()), "affiliatesViewMoreShopsLoadingCloseNavButton"), null, interfaceC3048a, 0, 8);
            C70006w5.m218489o(affiliatesDialog, interfaceC3048a, 0);
            C70006w5.m218483i(affiliatesDialog, interfaceC3048a, 0);
            C70006w5.m218487m(affiliatesDialog, function02, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m218501a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: StubTripsSaveItemView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.w5$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesDialog f280284d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesCuratedTripItineraryItemCardFragment f280285e;

        /* renamed from: f */
        public final /* synthetic */ AffiliatesCuratedTripSuccessResponseFragment f280286f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f280287g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f280288h;

        /* renamed from: i */
        public final /* synthetic */ Context f280289i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f280290j;

        public b(AffiliatesDialog affiliatesDialog, AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC74590v interfaceC74590v, Function0<Unit> function0, Context context, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f280284d = affiliatesDialog;
            this.f280285e = affiliatesCuratedTripItineraryItemCardFragment;
            this.f280286f = affiliatesCuratedTripSuccessResponseFragment;
            this.f280287g = interfaceC74590v;
            this.f280288h = function0;
            this.f280289i = context;
            this.f280290j = interfaceC53449i1;
        }

        /* renamed from: i */
        public static final Unit m218504i(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, AffiliatesDialog affiliatesDialog, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC74590v interfaceC74590v, Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
            C69881f.m218015h(affiliatesCuratedTripItineraryItemCardFragment, affiliatesDialog, affiliatesCuratedTripSuccessResponseFragment, interfaceC74590v);
            C70006w5.m218493s(interfaceC53449i1, false);
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m218505k(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, AffiliatesDialog affiliatesDialog, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC74590v interfaceC74590v, Context context, Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
            String url;
            C69881f.m218016i(affiliatesCuratedTripItineraryItemCardFragment, affiliatesDialog, affiliatesCuratedTripSuccessResponseFragment, interfaceC74590v, context);
            C70006w5.m218493s(interfaceC53449i1, false);
            function0.invoke();
            AffiliatesShareLinkAction affiliatesShareLinkAction = affiliatesDialog.getPrimaryButton().getAffiliateButton().getAction().getAffiliatesButtonAction().getAffiliatesShareLinkAction();
            if (affiliatesShareLinkAction != null && (url = affiliatesShareLinkAction.getUrl()) != null) {
                C70006w5.m218474B(url, context);
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m218506h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1967907699, i14, -1, "com.eg.shareduicomponents.curatedtrips.StubTripsSaveDialogView.<anonymous> (StubTripsSaveItemView.kt:111)");
            }
            AffiliatesDialog affiliatesDialog = this.f280284d;
            interfaceC3048a.mo12271u(1712326715);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f280285e) | interfaceC3048a.mo12203Q(this.f280284d) | interfaceC3048a.mo12203Q(this.f280286f) | interfaceC3048a.mo12203Q(this.f280287g) | interfaceC3048a.mo12268t(this.f280288h);
            final AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment = this.f280285e;
            final AffiliatesDialog affiliatesDialog2 = this.f280284d;
            final AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment = this.f280286f;
            final InterfaceC74590v interfaceC74590v = this.f280287g;
            final Function0<Unit> function0 = this.f280288h;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f280290j;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sv1.x5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C70006w5.b.m218504i(affiliatesCuratedTripItineraryItemCardFragment, affiliatesDialog2, affiliatesCuratedTripSuccessResponseFragment, interfaceC74590v, function0, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function02 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1712338164);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f280285e) | interfaceC3048a.mo12203Q(this.f280284d) | interfaceC3048a.mo12203Q(this.f280286f) | interfaceC3048a.mo12203Q(this.f280287g) | interfaceC3048a.mo12203Q(this.f280289i) | interfaceC3048a.mo12268t(this.f280288h);
            final AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment2 = this.f280285e;
            final AffiliatesDialog affiliatesDialog3 = this.f280284d;
            final AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment2 = this.f280286f;
            final InterfaceC74590v interfaceC74590v2 = this.f280287g;
            final Context context = this.f280289i;
            final Function0<Unit> function03 = this.f280288h;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f280290j;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function04 = new Function0() { // from class: sv1.y5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C70006w5.b.m218505k(affiliatesCuratedTripItineraryItemCardFragment2, affiliatesDialog3, affiliatesCuratedTripSuccessResponseFragment2, interfaceC74590v2, context, function03, interfaceC53449i12);
                    }
                };
                interfaceC3048a.mo12187I(function04);
                objMo12199O2 = function04;
            }
            interfaceC3048a.mo12262r();
            C70006w5.m218485k(affiliatesDialog, function02, (Function0) objMo12199O2, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m218506h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: B */
    public static final void m218474B(@NotNull String shareUrl, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(shareUrl, "shareUrl");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", shareUrl);
        intent.setType("text/plain");
        intent.setFlags(268435456);
        C0149a.startActivity(context, Intent.createChooser(intent, null), null);
    }

    /* renamed from: i */
    public static final void m218483i(@NotNull final AffiliatesDialog affiliatesDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(affiliatesDialog, "affiliatesDialog");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1820927520);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1820927520, i15, -1, "com.eg.shareduicomponents.curatedtrips.StubTripsSaveDialogBody (StubTripsSaveItemView.kt:189)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "tag_stub_trip_save_item_dialog_title");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, c18518c.m48136D5(interfaceC3048aMo12172C, i16), c18518c.m48152F5(interfaceC3048aMo12172C, i16), c18518c.m48136D5(interfaceC3048aMo12172C, i16), 0.0f, 8, null);
            String strValueOf = String.valueOf(affiliatesDialog.getTitle());
            EnumC52076d enumC52076d = EnumC52076d.f208150g;
            EnumC52075c enumC52075c = EnumC52075c.f208135f;
            C18465v0.m46468a(strValueOf, new AbstractC52073a.f(enumC52076d, enumC52075c, 0, null, 12, null), modifierM7352o, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 56);
            Modifier modifierM7352o2 = C1998d1.m7352o(C3519q2.m15206a(companion, "tag_stub_trip_save_item_dialog_content"), c18518c.m48136D5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48136D5(interfaceC3048aMo12172C, i16), 0.0f, 8, null);
            AffiliatesText affiliatesText = affiliatesDialog.m119130b().get(0).getAffiliatesSpannableText().m119443b().get(0).getAffiliatesText();
            C18465v0.m46468a(String.valueOf(affiliatesText != null ? affiliatesText.getText() : null), new AbstractC52073a.d(EnumC52076d.f208149f, enumC52075c, C33519j.INSTANCE.m99525a(), null, 8, null), modifierM7352o2, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.r5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70006w5.m218484j(affiliatesDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m218484j(AffiliatesDialog affiliatesDialog, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218483i(affiliatesDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m218485k(@NotNull final AffiliatesDialog affiliatesDialog, @NotNull final Function0<Unit> onClose, @NotNull final Function0<Unit> onPrimaryButtonClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(affiliatesDialog, "affiliatesDialog");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onPrimaryButtonClick, "onPrimaryButtonClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(817744399);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onPrimaryButtonClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(817744399, i15, -1, "com.eg.shareduicomponents.curatedtrips.StubTripsSaveDialogContent (StubTripsSaveItemView.kt:145)");
            }
            C2813t.m11183a(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "tag_stub_trip_save_item_dialog_card"), C2329e.m8720d(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), 0L, 0L, null, 0.0f, C76975c.m241308e(1765313650, true, new a(onClose, affiliatesDialog, onPrimaryButtonClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.o5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70006w5.m218486l(affiliatesDialog, onClose, onPrimaryButtonClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m218486l(AffiliatesDialog affiliatesDialog, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218485k(affiliatesDialog, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m218487m(@NotNull final AffiliatesDialog affiliatesDialog, @NotNull final Function0<Unit> onPrimaryButtonClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(affiliatesDialog, "affiliatesDialog");
        Intrinsics.checkNotNullParameter(onPrimaryButtonClick, "onPrimaryButtonClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1531660525);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onPrimaryButtonClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1531660525, i15, -1, "com.eg.shareduicomponents.curatedtrips.StubTripsSaveDialogFooter (StubTripsSaveItemView.kt:220)");
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), null, String.valueOf(affiliatesDialog.getPrimaryButton().getAffiliateButton().getButton().getEgdsButton().getPrimary()), false, false, false, null, 122, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, onPrimaryButtonClick, C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(c18518c.m48144E5(interfaceC3048aMo12172C, i16) + c18518c.m48144E5(interfaceC3048aMo12172C, i16)) + c18518c.m48517z5(interfaceC3048aMo12172C, i16)) + c18518c.m48469t5(interfaceC3048aMo12172C, i16)), 5, null), "tag_stub_trip_save_item_dialog_save"), null, interfaceC3048aMo12172C, i15 & 112, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.p5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70006w5.m218488n(affiliatesDialog, onPrimaryButtonClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m218488n(AffiliatesDialog affiliatesDialog, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218487m(affiliatesDialog, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m218489o(@NotNull final AffiliatesDialog affiliatesDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Icon icon;
        Intrinsics.checkNotNullParameter(affiliatesDialog, "affiliatesDialog");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(163175765);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(163175765, i15, -1, "com.eg.shareduicomponents.curatedtrips.StubTripsSaveDialogHeader (StubTripsSaveItemView.kt:174)");
            }
            AffiliatesDialog.Graphic graphic = affiliatesDialog.getGraphic();
            String token = (graphic == null || (icon = graphic.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(329000793);
            Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                C18470y.m46503d(numM195972m.intValue(), EnumC59867a.f237980k, C3519q2.m15206a(Modifier.INSTANCE, "tag_stub_trip_save_item_dialog_header"), null, C18516a.f60310a.m47931tg(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, 432, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.q5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70006w5.m218490p(affiliatesDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m218490p(AffiliatesDialog affiliatesDialog, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218489o(affiliatesDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m218491q(final ac.AffiliatesCuratedTripItineraryItemCardFragment r13, @org.jetbrains.annotations.NotNull final p378kc.AffiliatesDialog r14, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r15, ac.AffiliatesCuratedTripSuccessResponseFragment r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C70006w5.m218491q(ac.w0, kc.ra, kotlin.jvm.functions.Function0, ac.o2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final boolean m218492r(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: s */
    public static final void m218493s(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t */
    public static final Unit m218494t(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, AffiliatesDialog affiliatesDialog, Function0 function0, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218491q(affiliatesCuratedTripItineraryItemCardFragment, affiliatesDialog, function0, affiliatesCuratedTripSuccessResponseFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m218495u(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r22, ac.AffiliatesCuratedTripItineraryItemCardFragment r23, @org.jetbrains.annotations.NotNull final ac.AffiliatesStubTripsSaveItemFragment r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C70006w5.m218495u(androidx.compose.ui.Modifier, ac.w0, ac.s5, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final boolean m218496v(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: w */
    public static final Unit m218497w(Modifier modifier, AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, AffiliatesStubTripsSaveItemFragment affiliatesStubTripsSaveItemFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218495u(modifier, affiliatesCuratedTripItineraryItemCardFragment, affiliatesStubTripsSaveItemFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m218498x(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: y */
    public static final Unit m218499y(InterfaceC53449i1 interfaceC53449i1) {
        m218498x(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m218500z(InterfaceC53449i1 interfaceC53449i1) {
        m218498x(interfaceC53449i1, false);
        return Unit.f159932a;
    }
}
