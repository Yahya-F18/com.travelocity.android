package kotlin;

import ak1.C1245a;
import ak1.InterfaceC1248d;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import db3.C21570a;
import db3.C21571b;
import db3.C21575f;
import db3.EGDSColorTheme;
import ge.EgdsHeading;
import java.util.List;
import kb3.EnumC39133a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesGetTravelerShopsSuccessResponse;
import p237fc.AffiliatesInwardLinkAction;
import p237fc.AffiliatesTravelerShopCard;
import p307i2.C33529t;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesText;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qq1.C62931l;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;

/* compiled from: AffiliatesViewMoreShopsList.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"", "Lfc/q0$g;", "shops", "", PhoneLaunchActivity.TAG, "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lfc/s3$b;", "creatorBio", "", "creatorShopName", "d", "(ILjava/util/List;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tj1.w */
/* loaded from: classes18.dex */
public final class C72715w {

    /* compiled from: AffiliatesViewMoreShopsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tj1.w$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f293602d;

        /* renamed from: e */
        public final /* synthetic */ int f293603e;

        public a(String str, int i14) {
            this.f293602d = str;
            this.f293603e = i14;
        }

        /* renamed from: a */
        public final void m229052a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1830762678, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.ActionAreaContent.<anonymous>.<anonymous> (AffiliatesViewMoreShopsList.kt:168)");
            }
            C62931l.m195906b(C2043r1.m7561E(C3519q2.m15206a(Modifier.INSTANCE, "affiliatesViewMoreShopsCardHeading_" + this.f293603e), null, false, 3, null), new EgdsHeading(this.f293602d, um0.f202305l), EnumC39133a.f151749g, null, 0, interfaceC3048a, 384, 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m229052a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesViewMoreShopsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tj1.w$b */
    public static final class b implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesGetTravelerShopsSuccessResponse.Shop f293604d;

        public b(AffiliatesGetTravelerShopsSuccessResponse.Shop shop) {
            this.f293604d = shop;
        }

        /* renamed from: a */
        public final void m229053a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f293604d.getAffiliatesTravelerShopCard().getAccessibility());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m229053a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesViewMoreShopsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tj1.w$c */
    public static final class c implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesGetTravelerShopsSuccessResponse.Shop f293605d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f293606e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC1248d<String> f293607f;

        public c(AffiliatesGetTravelerShopsSuccessResponse.Shop shop, InterfaceC74590v interfaceC74590v, InterfaceC1248d<String> interfaceC1248d) {
            this.f293605d = shop;
            this.f293606e = interfaceC74590v;
            this.f293607f = interfaceC1248d;
        }

        /* renamed from: a */
        public final void m229054a() {
            AffiliatesInwardLinkAction affiliatesInwardLinkAction = this.f293605d.getAffiliatesTravelerShopCard().getCardLinkAction().getAffiliatesInwardLinkAction();
            if (affiliatesInwardLinkAction != null) {
                InterfaceC74590v interfaceC74590v = this.f293606e;
                this.f293607f.mo3800a(new Regex("https?:\\/\\/(www\\.)?([^\\/]+)(\\.com|\\.net)").replace(affiliatesInwardLinkAction.getUrl(), ""));
                C75879b.m237804h(interfaceC74590v, affiliatesInwardLinkAction, "Explore Travel Shops");
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m229054a();
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesViewMoreShopsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tj1.w$d */
    public static final class d implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f293608d;

        /* renamed from: e */
        public final /* synthetic */ List<AffiliatesTravelerShopCard.CreatorBio> f293609e;

        /* renamed from: f */
        public final /* synthetic */ String f293610f;

        public d(int i14, List<AffiliatesTravelerShopCard.CreatorBio> list, String str) {
            this.f293608d = i14;
            this.f293609e = list;
            this.f293610f = str;
        }

        /* renamed from: a */
        public final void m229055a(InterfaceC2035o1 EGDSCard, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSCard, "$this$EGDSCard");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1211813516, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.AffiliateViewMoreShopsList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AffiliatesViewMoreShopsList.kt:109)");
            }
            C72715w.m229046d(this.f293608d, this.f293609e, this.f293610f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m229055a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesViewMoreShopsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tj1.w$e */
    public static final class e implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f293611d;

        /* renamed from: e */
        public final /* synthetic */ String f293612e;

        public e(int i14, String str) {
            this.f293611d = i14;
            this.f293612e = str;
        }

        /* renamed from: a */
        public final void m229056a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1048061655, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.AffiliateViewMoreShopsList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AffiliatesViewMoreShopsList.kt:133)");
            }
            C18399a0.m45666b(new AbstractC62206h.Remote(this.f293612e, false, null, false, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "affiliatesViewMoreShopsCardImage_" + this.f293611d), "", null, EnumC62199a.f247572i, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a, 1597824, 0, 8104);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m229056a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: tj1.w$f */
    public static final class f extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f293613d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List list) {
            super(1);
            this.f293613d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            this.f293613d.get(i14);
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: tj1.w$g */
    public static final class g extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f293614d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC1248d f293615e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f293616f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(List list, InterfaceC1248d interfaceC1248d, InterfaceC74590v interfaceC74590v) {
            super(4);
            this.f293614d = list;
            this.f293615e = interfaceC1248d;
            this.f293616f = interfaceC74590v;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1091073711, i16, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            AffiliatesGetTravelerShopsSuccessResponse.Shop shop = (AffiliatesGetTravelerShopsSuccessResponse.Shop) this.f293614d.get(i14);
            interfaceC3048a.mo12271u(-974940822);
            String strM120543g = shop.getAffiliatesTravelerShopCard().getCreatorImage().getImage().m120543g();
            List<AffiliatesTravelerShopCard.CreatorBio> listM79888c = shop.getAffiliatesTravelerShopCard().m79888c();
            String shopName = shop.getAffiliatesTravelerShopCard().getShopName();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "affiliatesViewMoreShopsCard_" + i14);
            interfaceC3048a.mo12271u(1076941287);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(shop);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(shop);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7561E = C2043r1.m7561E(C1882e.m6777c(C2043r1.m7573h(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), 0.0f, 1, null), C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b), C2329e.m8720d(C18518c.f60317a.m48215N4(interfaceC3048a, C18518c.f60318b))), null, false, 3, null);
            interfaceC3048a.mo12271u(1076964309);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(shop) | interfaceC3048a.mo12203Q(this.f293615e) | interfaceC3048a.mo12203Q(this.f293616f);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new c(shop, this.f293616f, this.f293615e);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18436j.m46020j(false, modifierM7561E, (Function0) objMo12199O2, null, null, false, false, false, null, C76975c.m241308e(1211813516, true, new d(i14, listM79888c, shopName), interfaceC3048a, 54), C76975c.m241308e(-1048061655, true, new e(i14, strM120543g), interfaceC3048a, 54), interfaceC3048a, 805306374, 6, 504);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: d */
    public static final void m229046d(final int i14, final List<AffiliatesTravelerShopCard.CreatorBio> list, final String str, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        EGDSColorTheme eGDSColorThemeM63344a;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1876281332);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1876281332, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.ActionAreaContent (AffiliatesViewMoreShopsList.kt:155)");
            }
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(2094676650);
                eGDSColorThemeM63344a = C21571b.m63344a(interfaceC3048aMo12172C, 0);
            } else {
                interfaceC3048aMo12172C.mo12271u(2094675852);
                eGDSColorThemeM63344a = C21570a.m63343a(interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48128C5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48128C5(interfaceC3048aMo12172C, i17));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i17)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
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
            C21575f.m63405d(eGDSColorThemeM63344a, C76975c.m241308e(1830762678, true, new a(str, i14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            AffiliatesTravelerShopCard.CreatorBio creatorBio = (AffiliatesTravelerShopCard.CreatorBio) CollectionsKt.firstOrNull(list);
            String text = (creatorBio == null || (affiliatesSpannableText = creatorBio.getAffiliatesSpannableText()) == null || (listM119443b = affiliatesSpannableText.m119443b()) == null || (inlineContent = (AffiliatesSpannableText.InlineContent) CollectionsKt.firstOrNull(listM119443b)) == null || (affiliatesText = inlineContent.getAffiliatesText()) == null) ? null : affiliatesText.getText();
            if (text == null) {
                text = "";
            }
            C18465v0.m46468a(text, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208142m, 0, null, 12, null), C2043r1.m7561E(C3519q2.m15206a(companion, "affiliatesViewMoreShopsCardDescription_" + i14), null, false, 3, null), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 27648, 32);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tj1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72715w.m229047e(i14, list, str, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m229047e(int i14, List list, String str, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m229046d(i14, list, str, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m229048f(final List<AffiliatesGetTravelerShopsSuccessResponse.Shop> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1109074102);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1109074102, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.AffiliateViewMoreShopsList (AffiliatesViewMoreShopsList.kt:58)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Resources resources = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources();
            final InterfaceC1248d<String> interfaceC1248dM3799a = C1245a.m3799a(interfaceC3048aMo12172C, 0);
            int size = list != null ? list.size() : 0;
            float fMo6764w = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6764w(resources.getDisplayMetrics().widthPixels);
            float fontScale = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).getFontScale();
            interfaceC3048aMo12172C.mo12271u(275991010);
            boolean zMo12277w = interfaceC3048aMo12172C.mo12277w(fontScale);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                if (fontScale > 1.6d) {
                    fontScale = 1.6f;
                }
                objMo12199O = Float.valueOf(fontScale);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            float fFloatValue = ((Number) objMo12199O).floatValue();
            interfaceC3048aMo12172C.mo12262r();
            float f14 = (size * (((int) fMo6764w) + (70 * fFloatValue) + 24)) + 32;
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48144E5(interfaceC3048aMo12172C, i16));
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(C1998d1.m7351n(C3519q2.m15206a(Modifier.INSTANCE, "affiliatesViewMoreShopsList"), c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16)), 0.0f, 1, null), C42759h.m134762p(f14));
            interfaceC3048aMo12172C.mo12271u(276020027);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(list) | interfaceC3048aMo12172C.mo12203Q(interfaceC1248dM3799a) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: tj1.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C72715w.m229049g(list, interfaceC1248dM3799a, interfaceC74590vM234673a, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(modifierM7574i, null, null, false, fVarM7434o, null, null, false, (Function1) objMo12199O2, interfaceC3048aMo12172C, 12582912, 110);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tj1.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72715w.m229050h(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m229049g(List list, InterfaceC1248d interfaceC1248d, InterfaceC74590v interfaceC74590v, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (list != null) {
            LazyColumn.mo7967j(list.size(), null, new f(list), C76975c.m241306c(-1091073711, true, new g(list, interfaceC1248d, interfaceC74590v)));
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m229050h(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m229048f(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
