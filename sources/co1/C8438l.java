package co1;

import androidx.compose.foundation.FocusableKt;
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
import co1.C8438l;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21575f;
import db3.C21585p;
import db3.EGDSColorTheme;
import eo1.C25301b;
import eo1.EnumC25300a;
import ge.EgdsInlineLink;
import ke.HttpURI;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.hn0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p181di.CreditCardApplicationPlacementQuery;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qq1.C62938s;

/* compiled from: CardImage.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aG\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Leo1/a;", "variant", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Ldi/a$c;", "cardFeeLink", "Lkotlin/Function1;", "", "", "onCardFeeLinkClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Leo1/a;Lke/c2;Ldi/a$c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: co1.l */
/* loaded from: classes18.dex */
public final class C8438l {

    /* compiled from: CardImage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: co1.l$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC25300a f43048d;

        /* renamed from: e */
        public final /* synthetic */ EgdsInlineLink f43049e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f43050f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(EnumC25300a enumC25300a, EgdsInlineLink egdsInlineLink, Function1<? super String, Unit> function1) {
            this.f43048d = enumC25300a;
            this.f43049e = egdsInlineLink;
            this.f43050f = function1;
        }

        /* renamed from: i */
        public static final Unit m34375i(EgdsInlineLink egdsInlineLink, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            String accessibility = egdsInlineLink.getLinkAction().getUiLinkAction().getAccessibility();
            if (accessibility != null) {
                C77035t.m241632d0(clearAndSetSemantics, accessibility);
            }
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m34376k(Function1 function1, EgdsInlineLink egdsInlineLink) {
            HttpURI httpURI = egdsInlineLink.getLinkAction().getUiLinkAction().getResource().getUri().getHttpURI();
            function1.invoke(httpURI != null ? httpURI.getValue() : null);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m34377h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(289569135, i14, -1, "com.eg.shareduicomponents.checkout.okcc.composables.common.CardImage.<anonymous>.<anonymous>.<anonymous> (CardImage.kt:74)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C25301b.m75074a(this.f43048d, interfaceC3048a, 0), 0.0f, 0.0f, 13, null), true, null, 2, null), "cardFeeLink");
            interfaceC3048a.mo12271u(1331633297);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f43049e);
            final EgdsInlineLink egdsInlineLink = this.f43049e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: co1.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8438l.a.m34375i(egdsInlineLink, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
            EgdsInlineLink egdsInlineLinkM88491b = EgdsInlineLink.m88491b(this.f43049e, null, false, hn0.f192393i, null, 11, null);
            interfaceC3048a.mo12271u(1331642382);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f43050f) | interfaceC3048a.mo12203Q(this.f43049e);
            final Function1<String, Unit> function1 = this.f43050f;
            final EgdsInlineLink egdsInlineLink2 = this.f43049e;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: co1.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8438l.a.m34376k(function1, egdsInlineLink2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C62938s.m195917d(egdsInlineLinkM88491b, (Function0) objMo12199O2, modifierM241495c, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m34377h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m34370c(Modifier modifier, @NotNull final EnumC25300a variant, @NotNull final Image image, @NotNull final CreditCardApplicationPlacementQuery.CardFeeLink cardFeeLink, @NotNull final Function1<? super String, Unit> onCardFeeLinkClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(cardFeeLink, "cardFeeLink");
        Intrinsics.checkNotNullParameter(onCardFeeLinkClick, "onCardFeeLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1989684459);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(variant) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(image) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(cardFeeLink) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCardFeeLinkClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1989684459, i16, -1, "com.eg.shareduicomponents.checkout.okcc.composables.common.CardImage (CardImage.kt:44)");
            }
            Modifier modifierM7565I = C2043r1.m7565I(modifier4, null, false, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7565I);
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
            int i18 = (i16 >> 3) & 14;
            Modifier modifierMo7548c = C2044s.f10280a.mo7548c(C2043r1.m7574i(C2043r1.m7557A(Modifier.INSTANCE, C25301b.m75077d(variant, interfaceC3048aMo12172C, i18)), C25301b.m75076c(variant, interfaceC3048aMo12172C, i18)), C25301b.m75075b(variant));
            interfaceC3048aMo12172C.mo12271u(800449639);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(image);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: co1.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8438l.m34371d(image, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier5 = modifier4;
            C18399a0.m45666b(new AbstractC62206h.Remote(image.m120543g(), true, null, false, 12, null), C77028m.m241495c(modifierMo7548c, (Function1) objMo12199O), null, new AbstractC62205g.FillMaxHeight(0.0f, 1, null), EnumC62199a.f247576m, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1597440, 0, 8100);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12271u(800471042);
            C53482q.m167585a(C21585p.m63423d().m167645d(EGDSColorTheme.m63345b(C21575f.m63406e(interfaceC3048a2, 0), 0L, 0L, 0L, 0L, 0L, 0L, C18516a.f60310a.m46993Jo(interfaceC3048a2, C18516a.f60311b), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, -65, 67108863, null)), C76975c.m241308e(289569135, true, new a(variant, cardFeeLink.getOnEGDSInlineLink().getEgdsInlineLink(), onCardFeeLinkClick), interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
            Unit unit = Unit.f159932a;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: co1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8438l.m34372e(modifier3, variant, image, cardFeeLink, onCardFeeLinkClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m34371d(Image image, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241666u0(clearAndSetSemantics, "cardImage");
        if (StringsKt.m130339n0(image.m120541e())) {
            C77035t.m241675z(clearAndSetSemantics);
        } else {
            C77035t.m241632d0(clearAndSetSemantics, image.m120541e());
            C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241448d());
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m34372e(Modifier modifier, EnumC25300a enumC25300a, Image image, CreditCardApplicationPlacementQuery.CardFeeLink cardFeeLink, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m34370c(modifier, enumC25300a, image, cardFeeLink, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
