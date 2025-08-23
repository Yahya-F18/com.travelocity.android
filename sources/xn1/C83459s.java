package xn1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import gd3.EGDSIconSpotlightAttributes;
import ge.EgdsStandardMessagingCard;
import java.util.List;
import ke.Illustration;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.vh1;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.p482ws.WebSocketProtocol;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.SpanStyle;
import pc3.EnumC59868b;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import qr1.C62963h;
import s72.C68032h;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;

/* compiled from: StandardMessagingCard.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0080\u0001\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001aL\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001aD\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a<\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070\tH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0003¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lge/b8;", "standardMessagingCard", "Ll2/h;", "bottomSpacing", "Lkotlin/Function0;", "", "onCardClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "linkAction", "topSpacing", "Lmd3/c;", "textTheme", "", "withContentPadding", "combineHeadingAndMessage", "q", "(Landroidx/compose/ui/Modifier;Lge/b8;FLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;FLmd3/c;ZZLandroidx/compose/runtime/a;II)V", "r", "(Lge/b8;Lkotlin/jvm/functions/Function1;Lmd3/c;ZLandroidx/compose/runtime/a;I)V", "t", "(Lge/b8;Lkotlin/jvm/functions/Function1;Lmd3/c;Landroidx/compose/runtime/a;I)V", "y", "(Lge/b8;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "l", "(Lge/b8;Landroidx/compose/runtime/a;I)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "n", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xn1.s */
/* loaded from: classes18.dex */
public final class C83459s {

    /* compiled from: StandardMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xn1.s$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f344099d;

        /* renamed from: e */
        public final /* synthetic */ EgdsStandardMessagingCard f344100e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f344101f;

        /* renamed from: g */
        public final /* synthetic */ EnumC52075c f344102g;

        /* renamed from: h */
        public final /* synthetic */ boolean f344103h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(float f14, EgdsStandardMessagingCard egdsStandardMessagingCard, Function1<? super String, Unit> function1, EnumC52075c enumC52075c, boolean z14) {
            this.f344099d = f14;
            this.f344100e = egdsStandardMessagingCard;
            this.f344101f = function1;
            this.f344102g = enumC52075c;
            this.f344103h = z14;
        }

        /* renamed from: a */
        public final void m263078a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(it) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1752114695, i14, -1, "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.StandardMessagingCard.<anonymous>.<anonymous> (StandardMessagingCard.kt:73)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion, this.f344099d), interfaceC3048a, 0);
            Modifier modifierM7347j = C1998d1.m7347j(companion, it);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            EgdsStandardMessagingCard egdsStandardMessagingCard = this.f344100e;
            Function1<String, Unit> function1 = this.f344101f;
            EnumC52075c enumC52075c = this.f344102g;
            boolean z14 = this.f344103h;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C83459s.m263063l(egdsStandardMessagingCard, interfaceC3048a, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), companion2.m12808k(), interfaceC3048a, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C83459s.m263069r(egdsStandardMessagingCard, function1, enumC52075c, z14, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m263078a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m263048A(EgdsStandardMessagingCard egdsStandardMessagingCard, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263076y(egdsStandardMessagingCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m263049B(Modifier modifier, EgdsStandardMessagingCard egdsStandardMessagingCard, float f14, Function0 function0, Function1 function1, float f15, EnumC52075c enumC52075c, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263068q(modifier, egdsStandardMessagingCard, f14, function0, function1, f15, enumC52075c, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m263063l(final EgdsStandardMessagingCard egdsStandardMessagingCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsStandardMessagingCard.OnIllustration onIllustration;
        Illustration illustration;
        EgdsStandardMessagingCard.OnIllustration onIllustration2;
        Illustration illustration2;
        EgdsStandardMessagingCard.OnIcon onIcon;
        EgdsStandardMessagingCard.OnIcon onIcon2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(533926992);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(egdsStandardMessagingCard) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(533926992, i15, -1, "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.MessagingCardIcon (StandardMessagingCard.kt:197)");
            }
            EgdsStandardMessagingCard.Graphic graphic = egdsStandardMessagingCard.getGraphic();
            Icon icon = null;
            if (((graphic == null || (onIcon2 = graphic.getOnIcon()) == null) ? null : onIcon2.getIcon()) != null) {
                interfaceC3048aMo12172C.mo12271u(-113664778);
                EgdsStandardMessagingCard.Graphic graphic2 = egdsStandardMessagingCard.getGraphic();
                if (graphic2 != null && (onIcon = graphic2.getOnIcon()) != null) {
                    icon = onIcon.getIcon();
                }
                m263065n(icon, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                EgdsStandardMessagingCard.Graphic graphic3 = egdsStandardMessagingCard.getGraphic();
                if (((graphic3 == null || (onIllustration2 = graphic3.getOnIllustration()) == null || (illustration2 = onIllustration2.getIllustration()) == null) ? null : illustration2.getUrl()) != null) {
                    interfaceC3048aMo12172C.mo12271u(1936002400);
                    EgdsStandardMessagingCard.Graphic graphic4 = egdsStandardMessagingCard.getGraphic();
                    String url = (graphic4 == null || (onIllustration = graphic4.getOnIllustration()) == null || (illustration = onIllustration.getIllustration()) == null) ? null : illustration.getUrl();
                    if (url != null) {
                        AbstractC62206h.Remote remote = new AbstractC62206h.Remote(url, false, null, false, 14, null);
                        C18518c c18518c = C18518c.f60317a;
                        int i16 = C18518c.f60318b;
                        AbstractC62205g.SizeValue sizeValue = new AbstractC62205g.SizeValue(c18518c.m48354f2(interfaceC3048aMo12172C, i16), c18518c.m48354f2(interfaceC3048aMo12172C, i16), null);
                        EnumC62201c enumC62201c = EnumC62201c.f247589g;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        C18399a0.m45666b(remote, C3519q2.m15206a(companion, "SharedUIMessagingCardIllustrationIconRemote"), null, sizeValue, null, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1572912, 0, 8116);
                        interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                        C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-112828491);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83459s.m263064m(egdsStandardMessagingCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m263064m(EgdsStandardMessagingCard egdsStandardMessagingCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263063l(egdsStandardMessagingCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m263065n(final Icon icon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1608998515);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1608998515, i15, -1, "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.MessagingCardSpotlightIcon (StandardMessagingCard.kt:221)");
            }
            String token = icon != null ? icon.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(-391130190);
            Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                EnumC59868b enumC59868bM213510a = C68032h.m213510a(icon.getSpotLight());
                if (enumC59868bM213510a == null) {
                    enumC59868bM213510a = EnumC59868b.f237984f;
                }
                EGDSIconSpotlightAttributes eGDSIconSpotlightAttributes = new EGDSIconSpotlightAttributes(iIntValue, icon.getSpotLight() != null, null, enumC59868bM213510a, 4, null);
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "MessageModuleStandardMessagingCardSpotlightIcon");
                interfaceC3048aMo12172C.mo12271u(730395771);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: xn1.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C83459s.m263066o((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18472z.m46564b(eGDSIconSpotlightAttributes, C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), interfaceC3048aMo12172C, 0, 0);
                vh1 spotLight = icon.getSpotLight();
                interfaceC3048aMo12172C.mo12271u(-391113491);
                if (spotLight != null) {
                    C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83459s.m263067p(icon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m263066o(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m263067p(Icon icon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263065n(icon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263068q(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final ge.EgdsStandardMessagingCard r29, final float r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r32, final float r33, md3.EnumC52075c r34, final boolean r35, final boolean r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xn1.C83459s.m263068q(androidx.compose.ui.Modifier, ge.b8, float, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, float, md3.c, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final void m263069r(final EgdsStandardMessagingCard egdsStandardMessagingCard, final Function1<? super String, Unit> function1, final EnumC52075c enumC52075c, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1374661540);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStandardMessagingCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC52075c) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1374661540, i15, -1, "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.StandardMessagingCardBody (StandardMessagingCard.kt:99)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1520940826);
                m263076y(egdsStandardMessagingCard, function1, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1520772341);
                m263071t(egdsStandardMessagingCard, function1, enumC52075c, interfaceC3048aMo12172C, i15 & 1022);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83459s.m263070s(egdsStandardMessagingCard, function1, enumC52075c, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m263070s(EgdsStandardMessagingCard egdsStandardMessagingCard, Function1 function1, EnumC52075c enumC52075c, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263069r(egdsStandardMessagingCard, function1, enumC52075c, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m263071t(final EgdsStandardMessagingCard egdsStandardMessagingCard, final Function1<? super String, Unit> function1, final EnumC52075c enumC52075c, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        final String str;
        int i17;
        boolean z14;
        boolean z15;
        InterfaceC3048a interfaceC3048a2;
        EgdsStandardMessagingCard.Link link;
        EgdsStandardMessagingCard.Action action;
        EgdsStandardMessagingCard.Resource resource;
        EgdsStandardMessagingCard.Link link2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1935764373);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStandardMessagingCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC52075c) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1935764373, i15, -1, "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.StandardMessagingCardBodyContent (StandardMessagingCard.kt:119)");
            }
            final String heading = egdsStandardMessagingCard.getHeading();
            final String message = egdsStandardMessagingCard.getMessage();
            List<EgdsStandardMessagingCard.Link> listM87340g = egdsStandardMessagingCard.m87340g();
            String text = (listM87340g == null || (link2 = (EgdsStandardMessagingCard.Link) CollectionsKt.firstOrNull(listM87340g)) == null) ? null : link2.getText();
            List<EgdsStandardMessagingCard.Link> listM87340g2 = egdsStandardMessagingCard.m87340g();
            String value = (listM87340g2 == null || (link = (EgdsStandardMessagingCard.Link) CollectionsKt.firstOrNull(listM87340g2)) == null || (action = link.getAction()) == null || (resource = action.getResource()) == null) ? null : resource.getValue();
            interfaceC3048aMo12172C.mo12271u(-1513175918);
            if (heading != null && !StringsKt.m130339n0(heading)) {
                Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "MessageModuleStandardMessagingCardHeading"), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                interfaceC3048aMo12172C.mo12271u(-1513168636);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(heading);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: xn1.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C83459s.m263072u(heading, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(heading, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1513161982);
            if (StringsKt.m130339n0(message)) {
                i16 = i15;
                str = value;
                i17 = 32;
                z14 = true;
                z15 = false;
            } else {
                String str2 = value;
                i16 = i15;
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, enumC52075c, 0, null, 13, null);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "MessageModuleStandardMessagingCardMessage");
                interfaceC3048aMo12172C.mo12271u(-1513153536);
                boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(message);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: xn1.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C83459s.m263073v(message, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                z15 = false;
                i17 = 32;
                InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                str = str2;
                z14 = true;
                C18465v0.m46468a(message, cVar, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O2, 1, null), 0, 0, null, interfaceC3048a3, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048aMo12172C = interfaceC3048a3;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (text != null && !StringsKt.m130339n0(text)) {
                AbstractC72106j.c cVar2 = new AbstractC72106j.c(text, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
                Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "MessageModuleStandardMessagingCardLink");
                interfaceC3048aMo12172C.mo12271u(-1513142793);
                boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(str) | ((i16 & 112) == i17 ? z14 : z15);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: xn1.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C83459s.m263074w(function1, str);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(cVar2, modifierM15206a2, (Function0) objMo12199O3, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83459s.m263075x(egdsStandardMessagingCard, function1, enumC52075c, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m263072u(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m263073v(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m263074w(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m263075x(EgdsStandardMessagingCard egdsStandardMessagingCard, Function1 function1, EnumC52075c enumC52075c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263071t(egdsStandardMessagingCard, function1, enumC52075c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m263076y(final EgdsStandardMessagingCard egdsStandardMessagingCard, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z14;
        boolean z15;
        InterfaceC3048a interfaceC3048a2;
        EgdsStandardMessagingCard.Link link;
        EgdsStandardMessagingCard.Action action;
        EgdsStandardMessagingCard.Resource resource;
        EgdsStandardMessagingCard.Link link2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1863176999);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStandardMessagingCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1863176999, i16, -1, "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.StandardMessagingCardCombinedBodyContent (StandardMessagingCard.kt:161)");
            }
            String heading = egdsStandardMessagingCard.getHeading();
            String message = egdsStandardMessagingCard.getMessage();
            List<EgdsStandardMessagingCard.Link> listM87340g = egdsStandardMessagingCard.m87340g();
            String text = (listM87340g == null || (link2 = (EgdsStandardMessagingCard.Link) CollectionsKt.firstOrNull(listM87340g)) == null) ? null : link2.getText();
            List<EgdsStandardMessagingCard.Link> listM87340g2 = egdsStandardMessagingCard.m87340g();
            String value = (listM87340g2 == null || (link = (EgdsStandardMessagingCard.Link) CollectionsKt.firstOrNull(listM87340g2)) == null || (action = link.getAction()) == null || (resource = action.getResource()) == null) ? null : resource.getValue();
            interfaceC3048aMo12172C.mo12271u(1294712726);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C81400d.a aVar = new C81400d.a(0, 1, null);
                int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, EnumC52076d.f208150g.getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                try {
                    aVar.append(heading);
                    aVar.m257448g(" ");
                    Unit unit = Unit.f159932a;
                    aVar.m257453l(iM257456o);
                    iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, EnumC52076d.f208148e.getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                    try {
                        aVar.m257448g(message);
                        aVar.m257453l(iM257456o);
                        objMo12199O = aVar.m257458q();
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    } finally {
                    }
                } finally {
                }
            }
            C81400d c81400d = (C81400d) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1294723931);
            if ((heading == null || heading.length() == 0) && message.length() <= 0) {
                z14 = true;
                z15 = false;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                z15 = false;
                z14 = true;
                C18465v0.m46469b(c81400d, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "StandardMessagingCardCombinedTexts"), 0, 0, null, interfaceC3048a2, (AbstractC52073a.c.f208127f << 3) | 390, 56);
            }
            interfaceC3048a2.mo12262r();
            if (text != null && !StringsKt.m130339n0(text)) {
                final String str = value;
                AbstractC72106j.c cVar = new AbstractC72106j.c(text, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null), "MessageModuleStandardMessagingCardLink");
                interfaceC3048a2.mo12271u(1294741074);
                boolean zMo12268t = interfaceC3048a2.mo12268t(str) | ((i16 & 112) == 32 ? z14 : z15);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: xn1.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C83459s.m263077z(function1, str);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O2, false, interfaceC3048a3, AbstractC72106j.c.f289105k, 8);
                interfaceC3048a2 = interfaceC3048a3;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83459s.m263048A(egdsStandardMessagingCard, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m263077z(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.f159932a;
    }
}
