package rj2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ck2.C8324b;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsBadge;
import ge.EgdsStandardBadge;
import kotlin.AbstractC21841u;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.PackageSearchCardAction;
import kotlin.PackageSearchCardMediaSection;
import kotlin.PackageSearchCardMerchandisingHeader;
import kotlin.PackageSearchCardPriceSection;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sj2.C68904k;
import zj2.AbstractC87886a;

/* compiled from: PackageSearchCard.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001aF\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aD\u0010\f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\f\u0010\u000b\u001a\u000f\u0010\r\u001a\u00020\tH\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010²\u0006\f\u0010\u000f\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ldh1/u$a;", "packageSearchCard", "Lkotlin/Function1;", "Lzj2/a;", "Lkotlin/ParameterName;", "name", "interaction", "", "r", "(Landroidx/compose/ui/Modifier;Ldh1/u$a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "j", "u", "(Landroidx/compose/runtime/a;I)V", "cardData", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rj2.q */
/* loaded from: classes2.dex */
public final class C65633q {

    /* compiled from: PackageSearchCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: rj2.q$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<AbstractC21841u.PackageSearchCard> f262887d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC87886a, Unit> f262888e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53449i1<AbstractC21841u.PackageSearchCard> interfaceC53449i1, Function1<? super AbstractC87886a, Unit> function1) {
            this.f262887d = interfaceC53449i1;
            this.f262888e = function1;
        }

        /* renamed from: a */
        public final void m205265a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            long jM47433am;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(967353559, i14, -1, "com.eg.shareduicomponents.packages.packageSearch.card.LoadPackageSearchCard.<anonymous> (PackageSearchCard.kt:93)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12808k = companion.m12808k();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2008g.m mVarM7436q = c2008g.m7436q(c18518c.m48461s5(interfaceC3048a, i15), companion.m12809l());
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM12843a = C3080h.m12843a(C2043r1.m7573h(C2042r0.m7555a(companion2, EnumC2048t0.Min), 0.0f, 1, null), C2329e.m8720d(c18518c.m48112A5(interfaceC3048a, i15)));
            if (C2654u.m10476a(interfaceC3048a, 0)) {
                interfaceC3048a.mo12271u(-738121722);
                jM47433am = C18516a.f60310a.m47406Zl(interfaceC3048a, C18516a.f60311b);
            } else {
                interfaceC3048a.mo12271u(-738120794);
                jM47433am = C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM6778d = C1882e.m6778d(modifierM12843a, jM47433am, null, 2, null);
            InterfaceC53449i1<AbstractC21841u.PackageSearchCard> interfaceC53449i1 = this.f262887d;
            Function1<AbstractC87886a, Unit> function1 = this.f262888e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7436q, bVarM12808k, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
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
            interfaceC3048a.mo12271u(-1292194357);
            if (C65633q.m205256p(interfaceC53449i1).getIsPreviouslySelected()) {
                C65633q.m205261u(interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            PackageSearchCardMerchandisingHeader packageSearchCardMerchandisingHeader = C65633q.m205256p(interfaceC53449i1).getPackageSearchCardMerchandisingHeader();
            interfaceC3048a.mo12271u(-1292189806);
            if (packageSearchCardMerchandisingHeader != null) {
                C8324b.m34132b(null, packageSearchCardMerchandisingHeader, interfaceC3048a, PackageSearchCardMerchandisingHeader.f75546f << 3, 1);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            InterfaceC3070c.c cVarM12809l = companion.m12809l();
            C2008g.e eVarM7435p = c2008g.m7435p(c18518c.m48380i4(interfaceC3048a, i15), companion.m12808k());
            Modifier modifierM12843a2 = C3080h.m12843a(companion2, C2329e.m8722f(0.0f, 0.0f, c18518c.m48112A5(interfaceC3048a, i15), c18518c.m48112A5(interfaceC3048a, i15), 3, null));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7435p, cVarM12809l, interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM12843a2);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C65620g.m205195m(C65633q.m205256p(interfaceC53449i1).getPackageSearchCardMediaSection(), interfaceC3048a, PackageSearchCardMediaSection.f75541f);
            Modifier modifierM7348k = C1998d1.m7348k(companion2, c18518c.m48120B5(interfaceC3048a, i15));
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7436q(c18518c.m48461s5(interfaceC3048a, i15), companion.m12809l()), companion.m12808k(), interfaceC3048a, 48);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7348k);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C68904k.m215265i(C65633q.m205256p(interfaceC53449i1).m64132e(), interfaceC3048a, 0);
            C65625i0.m205218o(C65633q.m205256p(interfaceC53449i1).getPackageSearchCardPriceSection(), function1, interfaceC3048a, PackageSearchCardPriceSection.f75551g);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m205265a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m205250j(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final kotlin.AbstractC21841u.PackageSearchCard r21, kotlin.jvm.functions.Function1<? super zj2.AbstractC87886a, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rj2.C65633q.m205250j(androidx.compose.ui.Modifier, dh1.u$a, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Modifier m205251k(final InterfaceC53449i1 interfaceC53449i1, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C77028m.m241495c(conditional, new Function1() { // from class: rj2.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65633q.m205252l(interfaceC53449i1, (InterfaceC77038w) obj);
            }
        });
    }

    /* renamed from: l */
    public static final Unit m205252l(InterfaceC53449i1 interfaceC53449i1, InterfaceC77038w clearAndSetSemantics) {
        EgdsBadge badge;
        EgdsStandardBadge egdsStandardBadge;
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        PackageSearchCardMerchandisingHeader packageSearchCardMerchandisingHeader = m205256p(interfaceC53449i1).getPackageSearchCardMerchandisingHeader();
        String text = (packageSearchCardMerchandisingHeader == null || (badge = packageSearchCardMerchandisingHeader.getBadge()) == null || (egdsStandardBadge = badge.getEgdsStandardBadge()) == null) ? null : egdsStandardBadge.getText();
        PackageSearchCardMerchandisingHeader packageSearchCardMerchandisingHeader2 = m205256p(interfaceC53449i1).getPackageSearchCardMerchandisingHeader();
        String text2 = packageSearchCardMerchandisingHeader2 != null ? packageSearchCardMerchandisingHeader2.getText() : null;
        String accessibility = m205256p(interfaceC53449i1).getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, CollectionsKt.m123302E0(C41063f.m123532s(text, text2, accessibility), ". ", null, null, 0, null, null, 62, null));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m205253m(InterfaceC53449i1 interfaceC53449i1, Function1 function1) {
        PackageSearchCardAction packageSearchCardAction = m205256p(interfaceC53449i1).getPackageSearchCardAction();
        if (packageSearchCardAction != null) {
            function1.invoke(new AbstractC87886a.c(packageSearchCardAction));
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m205254n(Modifier modifier, AbstractC21841u.PackageSearchCard packageSearchCard, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m205250j(modifier, packageSearchCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m205255o(AbstractC87886a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final AbstractC21841u.PackageSearchCard m205256p(InterfaceC53449i1<AbstractC21841u.PackageSearchCard> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: q */
    public static final Unit m205257q(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
        function1.invoke(new AbstractC87886a.e(m205256p(interfaceC53449i1).getPackageSearchCardImpressionAnalytics()));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m205258r(Modifier modifier, @NotNull final AbstractC21841u.PackageSearchCard packageSearchCard, Function1<? super AbstractC87886a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Function1<? super AbstractC87886a, Unit> function12;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048a2;
        final Function1<? super AbstractC87886a, Unit> function13;
        Intrinsics.checkNotNullParameter(packageSearchCard, "packageSearchCard");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1015543333);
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
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(packageSearchCard) : interfaceC3048aMo12172C.mo12203Q(packageSearchCard) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            function13 = function1;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1614279068);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: rj2.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C65633q.m205259s((AbstractC87886a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function12 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                function12 = function1;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1015543333, i16, -1, "com.eg.shareduicomponents.packages.packageSearch.card.PackageSearchCard (PackageSearchCard.kt:47)");
            }
            Function1<? super AbstractC87886a, Unit> function14 = function12;
            Modifier modifier4 = modifier3;
            m205250j(modifier4, packageSearchCard, function14, interfaceC3048aMo12172C, (i16 & 14) | (AbstractC21841u.PackageSearchCard.f75557o << 3) | (i16 & 112) | (i16 & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            function13 = function14;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65633q.m205260t(modifier2, packageSearchCard, function13, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m205259s(AbstractC87886a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m205260t(Modifier modifier, AbstractC21841u.PackageSearchCard packageSearchCard, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m205258r(modifier, packageSearchCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m205261u(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1270848223);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1270848223, i14, -1, "com.eg.shareduicomponents.packages.packageSearch.card.PinnedPackage (PackageSearchCard.kt:139)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12808k = companion.m12808k();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2008g.m mVarM7436q = c2008g.m7436q(c18518c.m48461s5(interfaceC3048aMo12172C, i15), companion.m12809l());
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7349l = C1998d1.m7349l(C1882e.m6778d(C2043r1.m7574i(C2043r1.m7573h(companion2, 0.0f, 1, null), c18518c.m48295X4(interfaceC3048aMo12172C, i15)), C18516a.f60310a.m47571g(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), c18518c.m48120B5(interfaceC3048aMo12172C, i15), c18518c.m48112A5(interfaceC3048aMo12172C, i15));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7436q, bVarM12808k, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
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
            C18465v0.m46468a("You selected this package", new AbstractC52073a.c(EnumC52076d.f208150g, EnumC52075c.f208141l, C33519j.INSTANCE.m99530f(), null, 8, null), C2042r0.m7555a(companion2, EnumC2048t0.Min), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 390, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65633q.m205262v(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m205262v(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205261u(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
