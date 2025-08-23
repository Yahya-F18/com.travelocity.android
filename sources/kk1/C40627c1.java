package kk1;

import androidx.compose.animation.C1811f;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import ke.UiSecondaryButton;
import kk1.C40627c1;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C36723b4;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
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
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesDownloadImages;
import p378kc.AffiliatesDownloadImagesGalleryForm;
import p378kc.AffiliatesShowDownloadImagesGalleryFormAction;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesText;
import p607t1.C71326e;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qr1.C62963h;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: ImageDownloadSection.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a/\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\n¨\u0006\u0015"}, m122960d2 = {"Ljj1/b4;", "viewModel", "", Constants.HOTEL_FILTER_HOTEL_NAME, "Lkc/bb;", "affiliatesDownloadImages", "Lkc/cb;", "affiliatesDownloadImagesGalleryForm", "", "n", "(Ljj1/b4;Ljava/lang/String;Lkc/bb;Lkc/cb;Landroidx/compose/runtime/a;I)V", "title", "Landroidx/compose/ui/Modifier;", "modifier", "l", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lkc/bb$a;", "description", "q", "(Lkc/bb$a;Landroidx/compose/runtime/a;I)V", "h", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kk1.c1 */
/* loaded from: classes18.dex */
public final class C40627c1 {

    /* compiled from: ImageDownloadSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kk1.c1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C36723b4 f158144d;

        /* renamed from: e */
        public final /* synthetic */ String f158145e;

        /* renamed from: f */
        public final /* synthetic */ AffiliatesDownloadImagesGalleryForm f158146f;

        /* renamed from: g */
        public final /* synthetic */ C20475j f158147g;

        public a(C36723b4 c36723b4, String str, AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm, C20475j c20475j) {
            this.f158144d = c36723b4;
            this.f158145e = str;
            this.f158146f = affiliatesDownloadImagesGalleryForm;
            this.f158147g = c20475j;
        }

        /* renamed from: h */
        public static final Unit m122082h(C36723b4 c36723b4, C20475j c20475j) {
            c36723b4.m109800r4(false);
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m122083g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1138823884, i14, -1, "com.eg.shareduicomponents.affiliate.downloadImage.DownloadPhoto.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ImageDownloadSection.kt:157)");
            }
            this.f158144d.m109800r4(true);
            String str = this.f158145e;
            AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm = this.f158146f;
            interfaceC3048a.mo12271u(857725070);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f158144d) | interfaceC3048a.mo12203Q(this.f158147g);
            final C36723b4 c36723b4 = this.f158144d;
            final C20475j c20475j = this.f158147g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: kk1.b1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40627c1.a.m122082h(c36723b4, c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C40652o0.m122131J(str, affiliatesDownloadImagesGalleryForm, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m122083g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ImageDownloadSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kk1.c1$b */
    public static final class b implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesDownloadImages f158148d;

        /* renamed from: e */
        public final /* synthetic */ C36723b4 f158149e;

        /* renamed from: f */
        public final /* synthetic */ String f158150f;

        /* renamed from: g */
        public final /* synthetic */ AffiliatesDownloadImagesGalleryForm f158151g;

        public b(AffiliatesDownloadImages affiliatesDownloadImages, C36723b4 c36723b4, String str, AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm) {
            this.f158148d = affiliatesDownloadImages;
            this.f158149e = c36723b4;
            this.f158150f = str;
            this.f158151g = affiliatesDownloadImagesGalleryForm;
        }

        /* renamed from: a */
        public final void m122084a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-549559974, i14, -1, "com.eg.shareduicomponents.affiliate.downloadImage.ImageDownloadSection.<anonymous>.<anonymous> (ImageDownloadSection.kt:79)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            AffiliatesDownloadImages affiliatesDownloadImages = this.f158148d;
            C36723b4 c36723b4 = this.f158149e;
            String str = this.f158150f;
            AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm = this.f158151g;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
            C40627c1.m122077q(affiliatesDownloadImages.getDescription(), interfaceC3048a, 0);
            C40627c1.m122068h(c36723b4, str, affiliatesDownloadImages, affiliatesDownloadImagesGalleryForm, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m122084a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m122068h(final C36723b4 c36723b4, final String str, final AffiliatesDownloadImages affiliatesDownloadImages, final AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        UiSecondaryButton.Icon icon;
        Icon icon2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(316505472);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c36723b4) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesDownloadImages) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesDownloadImagesGalleryForm) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(316505472, i15, -1, "com.eg.shareduicomponents.affiliate.downloadImage.DownloadPhoto (ImageDownloadSection.kt:125)");
            }
            interfaceC3048aMo12172C.mo12271u(550223488);
            int i16 = i15;
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            final AffiliatesDownloadImages.OpenDownloadImagesGalleryFormButton openDownloadImagesGalleryFormButton = affiliatesDownloadImages.getOpenDownloadImagesGalleryFormButton();
            UiSecondaryButton uiSecondaryButton = openDownloadImagesGalleryFormButton.getAffiliatesButton().getButton().getUiSecondaryButton();
            String token = (uiSecondaryButton == null || (icon = uiSecondaryButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
            UiSecondaryButton uiSecondaryButton2 = openDownloadImagesGalleryFormButton.getAffiliatesButton().getButton().getUiSecondaryButton();
            String primary = uiSecondaryButton2 != null ? uiSecondaryButton2.getPrimary() : null;
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(550234023);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            AbstractC82436f leading = numM195972m != null ? new AbstractC82436f.Leading(numM195972m.intValue(), null, 2, null) : AbstractC82436f.d.f340245d;
            if (primary != null) {
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340252f), leading, primary, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
                interfaceC3048aMo12172C.mo12271u(1523384157);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(openDownloadImagesGalleryFormButton) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(c20475j) | interfaceC3048aMo12172C.mo12203Q(c36723b4) | ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(affiliatesDownloadImagesGalleryForm);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Object obj = new Function0() { // from class: kk1.w0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40627c1.m122069i(openDownloadImagesGalleryFormButton, c20475j, interfaceC74590vM234673a, c36723b4, str2, affiliatesDownloadImagesGalleryForm);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(obj);
                    objMo12199O = obj;
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "imageDownloadSectionSelectPhoto"), null, interfaceC3048aMo12172C, 0, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kk1.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C40627c1.m122071k(c36723b4, str, affiliatesDownloadImages, affiliatesDownloadImagesGalleryForm, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m122069i(AffiliatesDownloadImages.OpenDownloadImagesGalleryFormButton openDownloadImagesGalleryFormButton, C20475j c20475j, InterfaceC74590v interfaceC74590v, final C36723b4 c36723b4, String str, AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm) {
        AffiliatesShowDownloadImagesGalleryFormAction affiliatesShowDownloadImagesGalleryFormAction = openDownloadImagesGalleryFormButton.getAffiliatesButton().getAction().getAffiliatesButtonAction().getAffiliatesShowDownloadImagesGalleryFormAction();
        if (affiliatesShowDownloadImagesGalleryFormAction != null) {
            C75879b.m237706C1(interfaceC74590v, affiliatesShowDownloadImagesGalleryFormAction, "Create Link Panel");
        }
        C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: kk1.a1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C40627c1.m122070j(c36723b4);
            }
        }, C76975c.m241306c(-1138823884, true, new a(c36723b4, str, affiliatesDownloadImagesGalleryForm, c20475j)), 0, 4, null), false, false, 2, null);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m122070j(C36723b4 c36723b4) {
        c36723b4.m109800r4(false);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m122071k(C36723b4 c36723b4, String str, AffiliatesDownloadImages affiliatesDownloadImages, AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122068h(c36723b4, str, affiliatesDownloadImages, affiliatesDownloadImagesGalleryForm, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m122072l(final String str, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(319325643);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(319325643, i15, -1, "com.eg.shareduicomponents.affiliate.downloadImage.HeaderTitle (ImageDownloadSection.kt:91)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null), modifier, 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3) | ((i15 << 3) & 896), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kk1.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40627c1.m122073m(str, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m122073m(String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122072l(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m122074n(@NotNull final C36723b4 viewModel, @NotNull final String hotelName, @NotNull final AffiliatesDownloadImages affiliatesDownloadImages, @NotNull final AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(hotelName, "hotelName");
        Intrinsics.checkNotNullParameter(affiliatesDownloadImages, "affiliatesDownloadImages");
        Intrinsics.checkNotNullParameter(affiliatesDownloadImagesGalleryForm, "affiliatesDownloadImagesGalleryForm");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1798078580);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(hotelName) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesDownloadImages) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesDownloadImagesGalleryForm) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1798078580, i15, -1, "com.eg.shareduicomponents.affiliate.downloadImage.ImageDownloadSection (ImageDownloadSection.kt:47)");
            }
            String title = affiliatesDownloadImages.getTitle();
            interfaceC3048aMo12172C.mo12271u(1842071967);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
            interfaceC3048aMo12172C.mo12271u(1842073986);
            boolean zMo12274v = interfaceC3048aMo12172C.mo12274v(zBooleanValue);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(((Boolean) interfaceC53449i1.getValue()).booleanValue() ? C18376R.drawable.icon__expand_less : C18376R.drawable.icon__expand_more);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "propertyImageCollectionSection");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            InterfaceC3070c.c cVarM12806i = companion3.m12806i();
            Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "propertyImageCollectionExpand");
            interfaceC3048aMo12172C.mo12271u(-845874175);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: kk1.u0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40627c1.m122075o(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM15206a2, false, null, null, (Function0) objMo12199O3, 7, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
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
            m122072l(title, C3519q2.m15206a(InterfaceC2035o1.m7538e(C2038p1.f10238a, companion2, 1.0f, false, 2, null), "imageDownloadSectionHeading"), interfaceC3048aMo12172C, 0);
            C18470y.m46501b(C71326e.m223049c(interfaceC53434f1.getIntValue(), interfaceC3048aMo12172C, 0), EnumC59867a.f237977h, null, null, null, interfaceC3048aMo12172C, 48, 28);
            interfaceC3048aMo12172C.mo12244l();
            C1811f.m6364d(c2044s, ((Boolean) interfaceC53449i1.getValue()).booleanValue(), null, null, null, null, C76975c.m241308e(-549559974, true, new b(affiliatesDownloadImages, viewModel, hotelName, affiliatesDownloadImagesGalleryForm), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 30);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kk1.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40627c1.m122076p(viewModel, hotelName, affiliatesDownloadImages, affiliatesDownloadImagesGalleryForm, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m122075o(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m122076p(C36723b4 c36723b4, String str, AffiliatesDownloadImages affiliatesDownloadImages, AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122074n(c36723b4, str, affiliatesDownloadImages, affiliatesDownloadImagesGalleryForm, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m122077q(final AffiliatesDownloadImages.Description description, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1639408815);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(description) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1639408815, i15, -1, "com.eg.shareduicomponents.affiliate.downloadImage.Message (ImageDownloadSection.kt:103)");
            }
            StringBuilder sb4 = new StringBuilder();
            Iterator<T> it = description.getAffiliatesSpannableText().m119443b().iterator();
            while (it.hasNext()) {
                AffiliatesText affiliatesText = ((AffiliatesSpannableText.InlineContent) it.next()).getAffiliatesText();
                String text = affiliatesText != null ? affiliatesText.getText() : null;
                if (text == null) {
                    text = "";
                }
                sb4.append(text);
            }
            String string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C18465v0.m46468a(string, new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "imageDownloadSectionMessage"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kk1.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40627c1.m122078r(description, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m122078r(AffiliatesDownloadImages.Description description, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122077q(description, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
