package fk1;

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
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStandardMessagingCard;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md3.AbstractC52073a;
import p378kc.AffiliatesMessagingCard;
import p396l2.C42759h;
import pk1.C60483r;
import s72.C68031g;

/* compiled from: AffiliatesMessagingCard.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aC\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lkc/xi;", "affiliatesMessagingCard", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd3/a;", "messageStyle", "headingStyle", "Lkotlin/Function0;", "", "onCardClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkc/xi;Landroidx/compose/ui/Modifier;Lmd3/a;Lmd3/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fk1.g0 */
/* loaded from: classes18.dex */
public final class C27393g0 {

    /* compiled from: AffiliatesMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fk1.g0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f100786d;

        /* renamed from: e */
        public final /* synthetic */ EgdsStandardMessagingCard f100787e;

        /* renamed from: f */
        public final /* synthetic */ EgdsStandardMessagingCard.RightIcon f100788f;

        /* renamed from: g */
        public final /* synthetic */ String f100789g;

        /* renamed from: h */
        public final /* synthetic */ String f100790h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC52073a f100791i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC52073a f100792j;

        public a(Modifier modifier, EgdsStandardMessagingCard egdsStandardMessagingCard, EgdsStandardMessagingCard.RightIcon rightIcon, String str, String str2, AbstractC52073a abstractC52073a, AbstractC52073a abstractC52073a2) {
            this.f100786d = modifier;
            this.f100787e = egdsStandardMessagingCard;
            this.f100788f = rightIcon;
            this.f100789g = str;
            this.f100790h = str2;
            this.f100791i = abstractC52073a;
            this.f100792j = abstractC52073a2;
        }

        /* renamed from: a */
        public final void m81585a(InterfaceC3048a interfaceC3048a, int i14) throws NoSuchFieldException {
            InterfaceC3070c.Companion companion;
            EgdsStandardMessagingCard.RightIcon rightIcon;
            AbstractC52073a abstractC52073a;
            String str;
            AbstractC52073a abstractC52073a2;
            int i15;
            Modifier.Companion companion2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1479454280, i14, -1, "com.eg.shareduicomponents.affiliate.common.ui.AffiliatesMessagingCard.<anonymous> (AffiliatesMessagingCard.kt:55)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM48120B5 = c18518c.m48120B5(interfaceC3048a, i16);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            C2008g.e eVarM7435p = c2008g.m7435p(fM48120B5, companion3.m12808k());
            InterfaceC3070c.c cVarM12806i = companion3.m12806i();
            Modifier modifier = this.f100786d;
            EgdsStandardMessagingCard egdsStandardMessagingCard = this.f100787e;
            EgdsStandardMessagingCard.RightIcon rightIcon2 = this.f100788f;
            String str2 = this.f100789g;
            String str3 = this.f100790h;
            AbstractC52073a abstractC52073a3 = this.f100791i;
            AbstractC52073a abstractC52073a4 = this.f100792j;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7435p, cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifier);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            EgdsStandardMessagingCard.Graphic graphic = egdsStandardMessagingCard.getGraphic();
            EgdsStandardMessagingCard.OnIcon onIcon = graphic != null ? graphic.getOnIcon() : null;
            interfaceC3048a.mo12271u(683807765);
            if (onIcon == null) {
                companion = companion3;
                rightIcon = rightIcon2;
                abstractC52073a = abstractC52073a4;
                i15 = 0;
                str = "affiliatesIconTag";
                abstractC52073a2 = abstractC52073a3;
            } else {
                Integer numM188948j = C60483r.m188948j(onIcon.getIcon().getToken());
                interfaceC3048a.mo12271u(683813106);
                if (numM188948j == null) {
                    companion = companion3;
                    rightIcon = rightIcon2;
                    abstractC52073a = abstractC52073a4;
                    i15 = 0;
                    str = "affiliatesIconTag";
                    abstractC52073a2 = abstractC52073a3;
                } else {
                    companion = companion3;
                    rightIcon = rightIcon2;
                    abstractC52073a = abstractC52073a4;
                    str = "affiliatesIconTag";
                    abstractC52073a2 = abstractC52073a3;
                    i15 = 0;
                    C18470y.m46503d(numM188948j.intValue(), C68031g.m213507b(onIcon.getIcon().getSize()), C3519q2.m15206a(Modifier.INSTANCE, "affiliatesIconTag"), null, C18516a.f60310a.m47682k3(interfaceC3048a, C18516a.f60311b), interfaceC3048a, 384, 8);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            Modifier.Companion companion5 = Modifier.INSTANCE;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion5, 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(C42759h.m134762p(c18518c.m48517z5(interfaceC3048a, i16) + c18518c.m48469t5(interfaceC3048a, i16))), companion.m12808k(), interfaceC3048a, i15);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, i15);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(635836709);
            if (str2 == null) {
                companion2 = companion5;
            } else {
                companion2 = companion5;
                C18465v0.m46468a(str2, abstractC52073a, null, 0, 0, null, interfaceC3048a, AbstractC52073a.f208120e << 3, 60);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(str3, abstractC52073a2, C3519q2.m15206a(companion2, "affiliatesFooterMessageTag"), 0, 0, null, interfaceC3048a, (AbstractC52073a.f208120e << 3) | 384, 56);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12271u(683847406);
            if (rightIcon != null) {
                Integer numM188948j2 = C60483r.m188948j(rightIcon.getIcon().getToken());
                uh1 size = rightIcon.getIcon().getSize();
                interfaceC3048a.mo12271u(683853925);
                if (numM188948j2 != null) {
                    C18470y.m46503d(numM188948j2.intValue(), C68031g.m213507b(size), C3519q2.m15206a(companion2, str), null, C18516a.f60310a.m47682k3(interfaceC3048a, C18516a.f60311b), interfaceC3048a, 384, 8);
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws NoSuchFieldException {
            m81585a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0165  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m81582c(@org.jetbrains.annotations.NotNull final p378kc.AffiliatesMessagingCard r34, androidx.compose.p019ui.Modifier r35, md3.AbstractC52073a r36, md3.AbstractC52073a r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fk1.C27393g0.m81582c(kc.xi, androidx.compose.ui.Modifier, md3.a, md3.a, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m81583d(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m81584e(AffiliatesMessagingCard affiliatesMessagingCard, Modifier modifier, AbstractC52073a abstractC52073a, AbstractC52073a abstractC52073a2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m81582c(affiliatesMessagingCard, modifier, abstractC52073a, abstractC52073a2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
