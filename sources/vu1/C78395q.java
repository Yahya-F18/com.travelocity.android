package vu1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import db3.C21575f;
import ge.EgdsInlineLink;
import ge.EgdsSpannableText;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lt1.C45279l;
import md0.pa0;
import md0.um0;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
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
import re.ApplyButton;
import re.CreditCardApplicationBenefitCardContainer;
import re.CreditCardApplicationBenefitCardInfo;
import re.CreditCardApplicationBenefitDetail;
import re.CreditCardPlainText;
import s72.C68026b;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import su1.C69772m0;
import su1.C69811z0;
import vb3.EnumC77608b;
import vu1.C78395q;

/* compiled from: PillarPageBenefitCardInfo.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001aW\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a5\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u000bH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001aE\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u000bH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\"\u0018\u0010\u001e\u001a\u00020\u001b*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0018\u0010\"\u001a\u00020\u001f*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!\"\u0018\u0010&\u001a\u00020#*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%\"\u0018\u0010)\u001a\u00020\u001f*\u00020\u00048CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\"\u0018\u0010+\u001a\u00020\u001f*\u00020\u00048CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010(¨\u0006,"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/oj$a;", "data", "Lvu1/b;", LocalState.JSON_PROPERTY_PARENT, "Lkotlin/Function2;", "Lke/s3;", "Lmd0/pa0;", "", "onApplyClick", "Lkotlin/Function1;", "onLinkClick", "q", "(Landroidx/compose/ui/Modifier;Lre/oj$a;Lvu1/b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lre/sj$a;", "anniversaryBonus", "i", "(Landroidx/compose/ui/Modifier;Lre/sj$a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lre/sj$f;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lre/sj$g;", "heading", "Lre/sj$e;", "description", "k", "(Lvu1/b;Lre/sj$f;Lre/sj$g;Lre/sj$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lvu1/a;", "t", "(Lvu1/b;)Lvu1/a;", "benefitDetailParent", "Ll2/h;", "w", "(Lvu1/b;)F", "imageHeightDp", "Lmd3/e;", "u", "(Lvu1/b;)Lmd3/e;", "cardInfoHeadingTextStyle", "x", "(Lvu1/b;Landroidx/compose/runtime/a;I)F", "topSpacingDp", Defaults.ABLY_VERSION_PARAM, "cardInfoLinksSpacing", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vu1.q */
/* loaded from: classes18.dex */
public final class C78395q {

    /* compiled from: PillarPageBenefitCardInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vu1.q$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f321145d;

        /* renamed from: e */
        public final /* synthetic */ CreditCardApplicationBenefitCardInfo.AnniversaryBonus f321146e;

        /* renamed from: f */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f321147f;

        /* compiled from: PillarPageBenefitCardInfo.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: vu1.q$a$a, reason: collision with other inner class name */
        public static final class C90263a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ CreditCardApplicationBenefitCardInfo.AnniversaryBonus f321148d;

            /* renamed from: e */
            public final /* synthetic */ Function1<UiLinkAction, Unit> f321149e;

            /* compiled from: PillarPageBenefitCardInfo.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: vu1.q$a$a$a, reason: collision with other inner class name */
            public static final class C90264a implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ CreditCardApplicationBenefitCardInfo.AnniversaryBonus f321150d;

                /* renamed from: e */
                public final /* synthetic */ Function1<UiLinkAction, Unit> f321151e;

                /* JADX WARN: Multi-variable type inference failed */
                public C90264a(CreditCardApplicationBenefitCardInfo.AnniversaryBonus anniversaryBonus, Function1<? super UiLinkAction, Unit> function1) {
                    this.f321150d = anniversaryBonus;
                    this.f321151e = function1;
                }

                /* renamed from: h */
                public static final Unit m246254h(Function1 function1, AbstractC9070a it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (it instanceof AbstractC9070a.a) {
                        function1.invoke(((AbstractC9070a.a) it).getLink());
                    }
                    return Unit.f159932a;
                }

                /* renamed from: g */
                public final void m246255g(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1929340493, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.CardAnniversaryBonus.<anonymous>.<anonymous>.<anonymous> (PillarPageBenefitCardInfo.kt:129)");
                    }
                    Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), "pillarPageBenefitCardInfoAnniversaryBonus");
                    EgdsSpannableText egdsSpannableText = this.f321150d.getEgdsSpannableText();
                    C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
                    interfaceC3048a.mo12271u(570626444);
                    boolean zMo12268t = interfaceC3048a.mo12268t(this.f321151e);
                    final Function1<UiLinkAction, Unit> function1 = this.f321151e;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: vu1.p
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C78395q.a.C90263a.C90264a.m246254h(function1, (AbstractC9070a) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C9098x.m35887w(egdsSpannableText, modifierM15206a, fVarM7421b, null, null, null, (Function1) objMo12199O, interfaceC3048a, 384, 56);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    m246255g(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C90263a(CreditCardApplicationBenefitCardInfo.AnniversaryBonus anniversaryBonus, Function1<? super UiLinkAction, Unit> function1) {
                this.f321148d = anniversaryBonus;
                this.f321149e = function1;
            }

            /* renamed from: a */
            public final void m246252a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(2120986087, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.CardAnniversaryBonus.<anonymous>.<anonymous> (PillarPageBenefitCardInfo.kt:128)");
                }
                C21575f.m63405d(C69811z0.m217926a(interfaceC3048a, 0), C76975c.m241308e(-1929340493, true, new C90264a(this.f321148d, this.f321149e), interfaceC3048a, 54), interfaceC3048a, 48, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m246252a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, CreditCardApplicationBenefitCardInfo.AnniversaryBonus anniversaryBonus, Function1<? super UiLinkAction, Unit> function1) {
            this.f321145d = modifier;
            this.f321146e = anniversaryBonus;
            this.f321147f = function1;
        }

        /* renamed from: a */
        public final void m246251a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-819787815, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.CardAnniversaryBonus.<anonymous> (PillarPageBenefitCardInfo.kt:123)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(2120986087, true, new C90263a(this.f321146e, this.f321147f), interfaceC3048a, 54), 2, null), EnumC68177b.f272714f, null, null, null, false, false, 124, null), this.f321145d, null, interfaceC3048a, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m246251a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PillarPageBenefitCardInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vu1.q$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f321152a;

        static {
            int[] iArr = new int[EnumC78363b.values().length];
            try {
                iArr[EnumC78363b.f320990d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC78363b.f320991e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f321152a = iArr;
        }
    }

    /* renamed from: i */
    public static final void m246235i(Modifier modifier, final CreditCardApplicationBenefitCardInfo.AnniversaryBonus anniversaryBonus, final Function1<? super UiLinkAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2128636403);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(anniversaryBonus) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2128636403, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.CardAnniversaryBonus (PillarPageBenefitCardInfo.kt:121)");
            }
            C21575f.m63404c(null, C76975c.m241308e(-819787815, true, new a(modifier, anniversaryBonus, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 54);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vu1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78395q.m246236j(modifier2, anniversaryBonus, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m246236j(Modifier modifier, CreditCardApplicationBenefitCardInfo.AnniversaryBonus anniversaryBonus, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246235i(modifier, anniversaryBonus, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* renamed from: k */
    public static final void m246237k(final EnumC78363b enumC78363b, final CreditCardApplicationBenefitCardInfo.CardImage cardImage, final CreditCardApplicationBenefitCardInfo.Heading heading, final CreditCardApplicationBenefitCardInfo.CardFeeLink cardFeeLink, final Function1<? super UiLinkAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        EnumC78363b enumC78363b2;
        int i15;
        CreditCardApplicationBenefitCardInfo.CardImage cardImage2;
        int i16;
        Object obj;
        float f14;
        ?? r34;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1545468453);
        if ((i14 & 6) == 0) {
            enumC78363b2 = enumC78363b;
            i15 = (interfaceC3048aMo12172C.mo12268t(enumC78363b2) ? 4 : 2) | i14;
        } else {
            enumC78363b2 = enumC78363b;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            cardImage2 = cardImage;
            i15 |= interfaceC3048aMo12172C.mo12203Q(cardImage2) ? 32 : 16;
        } else {
            cardImage2 = cardImage;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(heading) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(cardFeeLink) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1545468453, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.CardInfoImage (PillarPageBenefitCardInfo.kt:156)");
            }
            interfaceC3048aMo12172C.mo12271u(21601152);
            Image image = cardImage2.getImage();
            interfaceC3048aMo12172C.mo12271u(21601580);
            if (image.m120543g().length() > 0) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7574i(companion, m246249w(enumC78363b2)), "pillarPageBenefitCardInfoImage");
                interfaceC3048aMo12172C.mo12271u(581933260);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: vu1.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C78395q.m246238l((InterfaceC77038w) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = i15;
                f14 = 0.0f;
                obj = null;
                r34 = 1;
                C18399a0.m45666b(new AbstractC62206h.Remote(image.m120543g(), false, null, false, 12, null), C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), null, new AbstractC62205g.FillMaxHeight(0.0f, 1, null), EnumC62199a.f247575l, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1597440, 0, 8100);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            } else {
                i16 = i15;
                obj = null;
                f14 = 0.0f;
                r34 = 1;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12262r();
            final CreditCardPlainText creditCardPlainText = heading.getCreditCardPlainText();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(companion2, "pillarPageBenefitCardInfoImageHeading"), f14, r34, obj);
            interfaceC3048aMo12172C.mo12271u(21631059);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(creditCardPlainText);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: vu1.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C78395q.m246239m(creditCardPlainText, (InterfaceC77038w) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18400a1.m45685a(C77028m.m241495c(modifierM7573h, (Function1) objMo12199O2), C45279l.m142998a(creditCardPlainText.getText(), r34), m246247u(enumC78363b), interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.f208154a << 6), 0);
            if (cardFeeLink != null) {
                final EgdsInlineLink egdsInlineLink = cardFeeLink.getEgdsInlineLink();
                final UiLinkAction uiLinkAction = egdsInlineLink.getLinkAction().getUiLinkAction();
                C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "pillarPageBenefitCardInfoImageDescription");
                interfaceC3048aMo12172C.mo12271u(581976854);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsInlineLink);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: vu1.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C78395q.m246240n(egdsInlineLink, (InterfaceC77038w) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(modifierM15206a2, (Function1) objMo12199O3);
                interfaceC3048aMo12172C.mo12271u(581984592);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(uiLinkAction) | ((i16 & 57344) == 16384 ? r34 : false);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: vu1.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C78395q.m246241o(function1, uiLinkAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62938s.m195917d(egdsInlineLink, (Function0) objMo12199O4, modifierM241495c, interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vu1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C78395q.m246242p(enumC78363b, cardImage, heading, cardFeeLink, function1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m246238l(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m246239m(CreditCardPlainText creditCardPlainText, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241667v(clearAndSetSemantics);
        String accessibility = creditCardPlainText.getAccessibility();
        if (accessibility == null) {
            accessibility = creditCardPlainText.getText();
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        C77035t.m241640h0(clearAndSetSemantics, true);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m246240n(EgdsInlineLink egdsInlineLink, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = egdsInlineLink.getLinkAction().getUiLinkAction().getAccessibility();
        if (accessibility == null) {
            accessibility = egdsInlineLink.getText();
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m246241o(Function1 function1, UiLinkAction uiLinkAction) {
        function1.invoke(uiLinkAction);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m246242p(EnumC78363b enumC78363b, CreditCardApplicationBenefitCardInfo.CardImage cardImage, CreditCardApplicationBenefitCardInfo.Heading heading, CreditCardApplicationBenefitCardInfo.CardFeeLink cardFeeLink, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246237k(enumC78363b, cardImage, heading, cardFeeLink, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m246243q(Modifier modifier, @NotNull final CreditCardApplicationBenefitCardContainer.CardInfo data, @NotNull EnumC78363b parent, @NotNull final Function2<? super UiLinkAction, ? super pa0, Unit> onApplyClick, @NotNull final Function1<? super UiLinkAction, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        C18518c c18518c;
        int i17;
        float f14;
        boolean z14;
        int i18;
        EnumC78363b enumC78363b;
        int i19;
        ArrayList arrayList;
        ArrayList arrayList2;
        InterfaceC3048a interfaceC3048a3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(onApplyClick, "onApplyClick");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1097304608);
        int i24 = i15 & 1;
        if (i24 != 0) {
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(parent) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onApplyClick) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i25 = i16;
        if ((i25 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            enumC78363b = parent;
            modifier3 = modifier2;
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            modifier3 = i24 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1097304608, i25, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.PillarPageBenefitCardInfo (PillarPageBenefitCardInfo.kt:57)");
            }
            final CreditCardApplicationBenefitCardInfo creditCardApplicationBenefitCardInfo = data.getCreditCardApplicationBenefitCardInfo();
            C18518c c18518c2 = C18518c.f60317a;
            int i26 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(modifier3, 0.0f, c18518c2.m48120B5(interfaceC3048aMo12172C, i26), 1, null), "pillarPageBenefitCardInfo");
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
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
            CreditCardApplicationBenefitCardInfo.Badge badge = creditCardApplicationBenefitCardInfo.getBadge();
            interfaceC3048aMo12172C.mo12271u(-47830936);
            if (badge == null) {
                c18518c = c18518c2;
                i17 = i26;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                f14 = 0.0f;
                z14 = true;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                c18518c = c18518c2;
                i17 = i26;
                f14 = 0.0f;
                z14 = true;
                C69772m0.m217853b(null, creditCardApplicationBenefitCardInfo.getBadge().getEgdsBadge().getEgdsStandardBadge(), EnumC77608b.f316457k, interfaceC3048a2, 384, 1);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48112A5(interfaceC3048a2, i17)), interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            int i27 = i25 >> 6;
            int i28 = i27 & 14;
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
            m246237k(parent, creditCardApplicationBenefitCardInfo.getCardImage(), creditCardApplicationBenefitCardInfo.getHeading(), creditCardApplicationBenefitCardInfo.getCardFeeLink(), onLinkClick, interfaceC3048a4, (57344 & i25) | i28);
            InterfaceC3048a interfaceC3048a5 = interfaceC3048a4;
            CreditCardApplicationBenefitCardInfo.BenefitDetails benefitDetails = creditCardApplicationBenefitCardInfo.getBenefitDetails();
            CreditCardApplicationBenefitDetail creditCardApplicationBenefitDetail = benefitDetails != null ? benefitDetails.getCreditCardApplicationBenefitDetail() : null;
            interfaceC3048a5.mo12271u(-47812633);
            if (creditCardApplicationBenefitDetail == null) {
                i18 = i28;
            } else {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048a5, i17)), interfaceC3048a5, 0);
                i18 = i28;
                C78376g0.m246150C(C1998d1.m7350m(companion2, C42759h.m134762p(14), f14, 2, null), creditCardApplicationBenefitDetail, m246246t(parent), onLinkClick, null, interfaceC3048a5, ((i25 >> 3) & 7168) | 6, 16);
                interfaceC3048a5 = interfaceC3048a5;
            }
            interfaceC3048a5.mo12262r();
            if (creditCardApplicationBenefitCardInfo.getAnniversaryBonus() != null) {
                interfaceC3048a5.mo12271u(-1481782762);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                float fM48517z5 = c18518c.m48517z5(interfaceC3048a5, i17);
                arrayList = null;
                Modifier modifierM7350m = C1998d1.m7350m(companion3, fM48517z5, f14, 2, null);
                enumC78363b = parent;
                i19 = i18;
                m246235i(C1998d1.m7352o(modifierM7350m, 0.0f, m246250x(enumC78363b, interfaceC3048a5, i19), 0.0f, 0.0f, 13, null), creditCardApplicationBenefitCardInfo.getAnniversaryBonus(), onLinkClick, interfaceC3048a5, i27 & 896, 0);
                interfaceC3048a5.mo12262r();
            } else {
                enumC78363b = parent;
                i19 = i18;
                arrayList = null;
                interfaceC3048a5.mo12271u(-1481445017);
                C2049t1.m7612a(InterfaceC2039q.m7546b(c2044s, Modifier.INSTANCE, 1.0f, false, 2, null), interfaceC3048a5, 0);
                interfaceC3048a5.mo12262r();
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, m246250x(enumC78363b, interfaceC3048a5, i19), 0.0f, 0.0f, 13, null);
            C2008g.f fVarM7434o = c2008g.m7434o(m246248v(enumC78363b, interfaceC3048a5, i19));
            List<CreditCardApplicationBenefitCardInfo.Link> listM202862i = creditCardApplicationBenefitCardInfo.m202862i();
            if (listM202862i != null) {
                List<CreditCardApplicationBenefitCardInfo.Link> list = listM202862i;
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((CreditCardApplicationBenefitCardInfo.Link) it.next()).getEgdsInlineLink());
                }
                arrayList2 = arrayList3;
            } else {
                arrayList2 = arrayList;
            }
            InterfaceC3048a interfaceC3048a6 = interfaceC3048a5;
            C78406v0.m246270b(modifierM7352o, fVarM7434o, arrayList2, onLinkClick, interfaceC3048a6, (i25 >> 3) & 7168, 0);
            interfaceC3048a3 = interfaceC3048a6;
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, m246250x(enumC78363b, interfaceC3048a3, i19)), interfaceC3048a3, 0);
            ApplyButton applyButton = creditCardApplicationBenefitCardInfo.getApplyButton().getApplyButton();
            interfaceC3048a3.mo12271u(-47770185);
            boolean zMo12203Q = interfaceC3048a3.mo12203Q(creditCardApplicationBenefitCardInfo) | ((i25 & 7168) == 2048 ? z14 : false);
            Object objMo12199O = interfaceC3048a3.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: vu1.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78395q.m246244r(onApplyClick, creditCardApplicationBenefitCardInfo, (UiLinkAction) obj);
                    }
                };
                interfaceC3048a3.mo12187I(objMo12199O);
            }
            interfaceC3048a3.mo12262r();
            C78375g.m246144b(null, applyButton, null, (Function1) objMo12199O, interfaceC3048a3, 0, 5);
            interfaceC3048a3.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final EnumC78363b enumC78363b2 = enumC78363b;
            final Modifier modifier4 = modifier3;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vu1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78395q.m246245s(modifier4, data, enumC78363b2, onApplyClick, onLinkClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m246244r(Function2 function2, CreditCardApplicationBenefitCardInfo creditCardApplicationBenefitCardInfo, UiLinkAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke(it, creditCardApplicationBenefitCardInfo.getCardType());
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m246245s(Modifier modifier, CreditCardApplicationBenefitCardContainer.CardInfo cardInfo, EnumC78363b enumC78363b, Function2 function2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246243q(modifier, cardInfo, enumC78363b, function2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final EnumC78360a m246246t(EnumC78363b enumC78363b) {
        int i14 = b.f321152a[enumC78363b.ordinal()];
        if (i14 == 1) {
            return EnumC78360a.f320978d;
        }
        if (i14 == 2) {
            return EnumC78360a.f320979e;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: u */
    public static final AbstractC52077e m246247u(EnumC78363b enumC78363b) {
        int i14 = b.f321152a[enumC78363b.ordinal()];
        if (i14 == 1 || i14 == 2) {
            return C68026b.m213495a(um0.f202306m);
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmName
    /* renamed from: v */
    public static final float m246248v(EnumC78363b enumC78363b, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1760989853);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1760989853, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.<get-cardInfoLinksSpacing> (PillarPageBenefitCardInfo.kt:234)");
        }
        if (enumC78363b != EnumC78363b.f320990d && enumC78363b != EnumC78363b.f320991e) {
            throw new NoWhenBranchMatchedException();
        }
        float fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48128C5;
    }

    /* renamed from: w */
    public static final float m246249w(EnumC78363b enumC78363b) {
        int i14 = b.f321152a[enumC78363b.ordinal()];
        if (i14 == 1) {
            return C42759h.m134762p(140);
        }
        if (i14 == 2) {
            return C42759h.m134762p(88);
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmName
    /* renamed from: x */
    public static final float m246250x(EnumC78363b enumC78363b, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48112A5;
        interfaceC3048a.mo12271u(-1652721401);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1652721401, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.<get-topSpacingDp> (PillarPageBenefitCardInfo.kt:228)");
        }
        int i15 = b.f321152a[enumC78363b.ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(1295160575);
            fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(1295158386);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(1295162751);
            fM48112A5 = C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48112A5;
    }
}
