package kotlin;

import ak1.C1246b;
import ak1.InterfaceC1248d;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vm0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import ok1.C57833a;
import p307i2.C33519j;
import p378kc.AffiliatesAnalyticEvent;
import p378kc.AffiliatesInitiateAccountLinkFailureResponse;
import p378kc.AffiliatesInlineLink;
import p378kc.AffiliatesInteractionAnalyticEvent;
import p378kc.AffiliatesNavigateAction;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesStandardLink;
import p378kc.AffiliatesText;
import p378kc.AffiliatesTravelerErrorViewFragment;
import pc3.EnumC59867a;
import qr1.C62963h;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import uk1.C75878a;
import uk1.C75879b;
import uk1.InterfaceC75880c;

/* compiled from: AffiliateErrorResponseHandler.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u001aC\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001aU\u0010 \u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"", "heading", GrowthMobileProviderImpl.MESSAGE, "Lkotlin/Function0;", "", "onDismiss", "onCloseAction", "M", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lkc/bf;", "data", "z", "(Lkc/bf;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lkc/zt;", "affiliatesTravelerCollectionErrorView", "", "isGenericError", "s", "(Lkc/zt;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "w", "(Lkc/zt;Landroidx/compose/runtime/a;I)V", "Lkc/yo;", "affiliatesStandardLink", "Ltc3/j;", "R", "(Lkc/yo;Landroidx/compose/runtime/a;I)Ltc3/j;", "Lkc/zt$c;", C20312i.f69494e, "J", "(Lkc/zt$c;Landroidx/compose/runtime/a;I)V", "", "errorIcon", "D", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;II)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jj1.a2 */
/* loaded from: classes18.dex */
public final class C36709a2 {

    /* compiled from: AffiliateErrorResponseHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jj1.a2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesTravelerErrorViewFragment f140979d;

        public a(AffiliatesTravelerErrorViewFragment affiliatesTravelerErrorViewFragment) {
            this.f140979d = affiliatesTravelerErrorViewFragment;
        }

        /* renamed from: a */
        public final void m109733a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1490379566, i14, -1, "com.eg.shareduicomponents.affiliate.AffiliatesTravelerErrorView.<anonymous> (AffiliateErrorResponseHandler.kt:117)");
            }
            C36709a2.m109729w(this.f140979d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m109733a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateErrorResponseHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.a2$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Integer f140980d;

        /* renamed from: e */
        public final /* synthetic */ String f140981e;

        /* renamed from: f */
        public final /* synthetic */ String f140982f;

        public b(Integer num, String str, String str2) {
            this.f140980d = num;
            this.f140981e = str;
            this.f140982f = str2;
        }

        /* renamed from: a */
        public final void m109734a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1099146507, i14, -1, "com.eg.shareduicomponents.affiliate.ErrorView.<anonymous> (AffiliateErrorResponseHandler.kt:284)");
            }
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(C3519q2.m15206a(companion, "affiliateErrorComponent"), 0.0f, 1, null);
            Integer num = this.f140980d;
            String str = this.f140981e;
            String str2 = this.f140982f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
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
            C18470y.m46500a(num != null ? num.intValue() : C18515R.drawable.icon__error, EnumC59867a.f237979j, C2043r1.m7573h(companion, 0.0f, 1, null), null, Integer.valueOf(EnumC52075c.f208137h.getColor()), interfaceC3048a, 432, 8);
            EnumC52076d enumC52076d = EnumC52076d.f208149f;
            C33519j.Companion companion3 = C33519j.INSTANCE;
            C18465v0.m46468a(str, new AbstractC52073a.f(enumC52076d, null, companion3.m99525a(), null, 10, null), C2043r1.m7573h(companion, 0.0f, 1, null), 0, 0, null, interfaceC3048a, (AbstractC52073a.f.f208130f << 3) | 384, 56);
            C18465v0.m46468a(str2, new AbstractC52073a.d(enumC52076d, null, companion3.m99525a(), null, 10, null), C2043r1.m7573h(companion, 0.0f, 1, null), 0, 0, null, interfaceC3048a, (AbstractC52073a.d.f208128f << 3) | 384, 56);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m109734a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m109689A() {
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m109690B() {
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m109691C(AffiliatesInitiateAccountLinkFailureResponse affiliatesInitiateAccountLinkFailureResponse, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m109732z(affiliatesInitiateAccountLinkFailureResponse, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0141  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m109692D(final java.lang.String r28, final java.lang.String r29, java.lang.Integer r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, boolean r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36709a2.m109692D(java.lang.String, java.lang.String, java.lang.Integer, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final Unit m109693E() {
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m109694F() {
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m109695G(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m109696H(Function0 function0, Function0 function02, boolean z14, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        function02.invoke();
        if (z14) {
            C75879b.m237827m2(interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m109697I(String str, String str2, Integer num, Function0 function0, Function0 function02, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m109692D(str, str2, num, function0, function02, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m109698J(final AffiliatesTravelerErrorViewFragment.Message message, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1378896597);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(message) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1378896597, i15, -1, "com.eg.shareduicomponents.affiliate.ErrorViewInlineContent (AffiliateErrorResponseHandler.kt:210)");
            }
            final InterfaceC1248d<AffiliatesNavigateAction> interfaceC1248dM3806a = C1246b.m3806a(interfaceC3048aMo12172C, 0);
            final InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880cM237693a = C75878a.m237693a("Travel Shop", interfaceC3048aMo12172C, 6, 0);
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            interfaceC3048aMo12172C.mo12271u(-1209570901);
            for (AffiliatesSpannableText.InlineContent inlineContent : message.getAffiliatesSpannableText().m119443b()) {
                AffiliatesText affiliatesText = inlineContent.getAffiliatesText();
                interfaceC3048aMo12172C.mo12271u(-1209570371);
                if (affiliatesText == null) {
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                } else {
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                    C18465v0.m46468a(affiliatesText.getText(), new AbstractC52073a.d(null, null, C33519j.INSTANCE.m99525a(), null, 11, null), null, 0, 0, null, interfaceC3048a3, AbstractC52073a.d.f208128f << 3, 60);
                }
                interfaceC3048a3.mo12262r();
                final AffiliatesInlineLink affiliatesInlineLink = inlineContent.getAffiliatesInlineLink();
                interfaceC3048a3.mo12271u(-1209560526);
                if (affiliatesInlineLink != null) {
                    List<AffiliatesInlineLink.TrailingIcon> listM118483d = affiliatesInlineLink.m118483d();
                    interfaceC3048a3.mo12271u(-976092330);
                    Integer numM195972m = listM118483d == null ? null : C62963h.m195972m(listM118483d.get(0).getIcon().getToken(), "icon__", interfaceC3048a3, 48, 0);
                    interfaceC3048a3.mo12262r();
                    AbstractC72106j dVar = numM195972m != null ? new AbstractC72106j.d(affiliatesInlineLink.getText(), EnumC72105i.f289076g, false, false, numM195972m.intValue(), null, 44, null) : new AbstractC72106j.c(affiliatesInlineLink.getText(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
                    interfaceC3048a3.mo12271u(1635875296);
                    boolean zMo12203Q = interfaceC3048a3.mo12203Q(affiliatesInlineLink) | interfaceC3048a3.mo12203Q(interfaceC75880cM237693a) | interfaceC3048a3.mo12203Q(interfaceC1248dM3806a);
                    Object objMo12199O = interfaceC3048a3.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: jj1.p1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C36709a2.m109699K(affiliatesInlineLink, interfaceC75880cM237693a, interfaceC1248dM3806a);
                            }
                        };
                        interfaceC3048a3.mo12187I(objMo12199O);
                    }
                    interfaceC3048a3.mo12262r();
                    InterfaceC3048a interfaceC3048a4 = interfaceC3048a3;
                    C18409b0.m45711a(dVar, null, (Function0) objMo12199O, false, interfaceC3048a4, AbstractC72106j.f289082j, 10);
                    interfaceC3048a3 = interfaceC3048a4;
                }
                interfaceC3048a3.mo12262r();
                interfaceC3048aMo12172C = interfaceC3048a3;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.q1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36709a2.m109700L(message, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m109699K(AffiliatesInlineLink affiliatesInlineLink, InterfaceC75880c interfaceC75880c, InterfaceC1248d interfaceC1248d) {
        List<AffiliatesNavigateAction.Analytic> listM117574a;
        AffiliatesNavigateAction affiliatesNavigateAction = affiliatesInlineLink.getAction().getAffiliatesNavigateAction();
        ArrayList arrayList = null;
        if (affiliatesNavigateAction != null && (listM117574a = affiliatesNavigateAction.m117574a()) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = listM117574a.iterator();
            while (it.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesNavigateAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                AffiliatesAnalyticEvent affiliatesAnalyticEventM180933j = affiliatesInteractionAnalyticEvent != null ? C57833a.m180933j(affiliatesInteractionAnalyticEvent) : null;
                if (affiliatesAnalyticEventM180933j != null) {
                    arrayList2.add(affiliatesAnalyticEventM180933j);
                }
            }
            arrayList = arrayList2;
        }
        interfaceC75880c.mo237696a(arrayList);
        interfaceC1248d.mo3800a(affiliatesInlineLink.getAction().getAffiliatesNavigateAction());
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m109700L(AffiliatesTravelerErrorViewFragment.Message message, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m109698J(message, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m109701M(java.lang.String r15, java.lang.String r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36709a2.m109701M(java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: N */
    public static final Unit m109702N(String str, String str2, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m109701M(str, str2, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m109703O() {
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m109704P() {
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final AbstractC72106j m109706R(AffiliatesStandardLink affiliatesStandardLink, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC72106j cVar;
        Icon icon;
        interfaceC3048a.mo12271u(2073617885);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2073617885, i14, -1, "com.eg.shareduicomponents.affiliate.createLinkStyle (AffiliateErrorResponseHandler.kt:185)");
        }
        AffiliatesStandardLink.Icon icon2 = affiliatesStandardLink.getIcon();
        String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
        Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048a, 48, 0) : null;
        if (numM195972m != null) {
            int iIntValue = numM195972m.intValue();
            cVar = affiliatesStandardLink.getIconPosition() == vm0.f204870h ? new AbstractC72106j.d(affiliatesStandardLink.getText(), EnumC72105i.f289076g, false, false, iIntValue, null, 44, null) : new AbstractC72106j.b(affiliatesStandardLink.getText(), EnumC72105i.f289076g, false, false, iIntValue, null, 44, null);
        } else {
            cVar = new AbstractC72106j.c(affiliatesStandardLink.getText(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m109725s(@org.jetbrains.annotations.NotNull final p378kc.AffiliatesTravelerErrorViewFragment r26, boolean r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36709a2.m109725s(kc.zt, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m109726t(Function0 function0, boolean z14, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        if (z14) {
            C75879b.m237827m2(interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m109727u(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m109728v(AffiliatesTravelerErrorViewFragment affiliatesTravelerErrorViewFragment, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m109725s(affiliatesTravelerErrorViewFragment, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m109729w(final AffiliatesTravelerErrorViewFragment affiliatesTravelerErrorViewFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-230933754);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(affiliatesTravelerErrorViewFragment) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-230933754, i15, -1, "com.eg.shareduicomponents.affiliate.AffiliatesTravelerErrorViewContent (AffiliateErrorResponseHandler.kt:126)");
            }
            String heading = affiliatesTravelerErrorViewFragment.getHeading();
            Integer numM195972m = C62963h.m195972m(affiliatesTravelerErrorViewFragment.getIcon().getIcon().getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
            int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__error;
            AffiliatesTravelerErrorViewFragment.Link link = affiliatesTravelerErrorViewFragment.getLink();
            final InterfaceC1248d<AffiliatesNavigateAction> interfaceC1248dM3806a = C1246b.m3806a(interfaceC3048aMo12172C, 0);
            final InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880cM237693a = C75878a.m237693a("Travel Shop", interfaceC3048aMo12172C, 6, 0);
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(C3519q2.m15206a(companion, "affiliateErrorComponent"), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            EnumC59867a enumC59867a = EnumC59867a.f237979j;
            int color = EnumC52075c.f208137h.getColor();
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18470y.m46500a(iIntValue, enumC59867a, C1998d1.m7352o(modifierM7573h, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 7, null), null, Integer.valueOf(color), interfaceC3048aMo12172C, 48, 8);
            C18465v0.m46468a(heading, new AbstractC52073a.f(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null), C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 7, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12271u(-1455253501);
            Iterator<T> it = affiliatesTravelerErrorViewFragment.m120354d().iterator();
            while (it.hasNext()) {
                m109698J((AffiliatesTravelerErrorViewFragment.Message) it.next(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1455249930);
            if (link != null) {
                final AffiliatesStandardLink affiliatesStandardLink = link.getAffiliatesStandardLink();
                AbstractC72106j abstractC72106jM109706R = m109706R(link.getAffiliatesStandardLink(), interfaceC3048aMo12172C, 0);
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(-636990085);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliatesStandardLink) | interfaceC3048aMo12172C.mo12203Q(interfaceC75880cM237693a) | interfaceC3048aMo12172C.mo12203Q(interfaceC1248dM3806a);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: jj1.k1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C36709a2.m109730x(affiliatesStandardLink, interfaceC75880cM237693a, interfaceC1248dM3806a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(abstractC72106jM109706R, modifierM7352o, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.f289082j, 8);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.l1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36709a2.m109731y(affiliatesTravelerErrorViewFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m109730x(AffiliatesStandardLink affiliatesStandardLink, InterfaceC75880c interfaceC75880c, InterfaceC1248d interfaceC1248d) {
        List<AffiliatesNavigateAction.Analytic> listM117574a;
        AffiliatesNavigateAction affiliatesNavigateAction = affiliatesStandardLink.getAction().getAffiliatesNavigateAction();
        ArrayList arrayList = null;
        if (affiliatesNavigateAction != null && (listM117574a = affiliatesNavigateAction.m117574a()) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = listM117574a.iterator();
            while (it.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesNavigateAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                AffiliatesAnalyticEvent affiliatesAnalyticEventM180933j = affiliatesInteractionAnalyticEvent != null ? C57833a.m180933j(affiliatesInteractionAnalyticEvent) : null;
                if (affiliatesAnalyticEventM180933j != null) {
                    arrayList2.add(affiliatesAnalyticEventM180933j);
                }
            }
            arrayList = arrayList2;
        }
        interfaceC75880c.mo237696a(arrayList);
        interfaceC1248d.mo3800a(affiliatesStandardLink.getAction().getAffiliatesNavigateAction());
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m109731y(AffiliatesTravelerErrorViewFragment affiliatesTravelerErrorViewFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m109729w(affiliatesTravelerErrorViewFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m109732z(@org.jetbrains.annotations.NotNull final p378kc.AffiliatesInitiateAccountLinkFailureResponse r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15, kotlin.jvm.functions.Function0<kotlin.Unit> r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36709a2.m109732z(kc.bf, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }
}
