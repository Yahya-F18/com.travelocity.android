package h02;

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
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import db3.C21575f;
import db3.C21585p;
import db3.EGDSColorTheme;
import ge.EgdsGraphicText;
import ge.EgdsSpannableText;
import h02.InterfaceC31153n;
import ke.Mark;
import kotlin.C53447i;
import kotlin.C53451i3;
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
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p189du.CollectionOfferTileOption;
import p415lq.UIGraphicFragment;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62928j;

/* compiled from: FlightJourneyV2.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ldu/a0;", "option", "", "d", "(Landroidx/compose/ui/Modifier;Ldu/a0;Landroidx/compose/runtime/a;II)V", "g", "(Ldu/a0;Landroidx/compose/runtime/a;I)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h02.g */
/* loaded from: classes19.dex */
public final class C31146g {

    /* compiled from: FlightJourneyV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h02.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CollectionOfferTileOption f116712d;

        public a(CollectionOfferTileOption collectionOfferTileOption) {
            this.f116712d = collectionOfferTileOption;
        }

        /* renamed from: a */
        public final void m92885a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2107515496, i14, -1, "com.eg.shareduicomponents.discovery.flightjourney.FlightJourneyV2.<anonymous>.<anonymous> (FlightJourneyV2.kt:56)");
            }
            C31146g.m92882g(this.f116712d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92885a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m92879d(Modifier modifier, @NotNull final CollectionOfferTileOption option, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Modifier modifierM241498f;
        Intrinsics.checkNotNullParameter(option, "option");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-260590554);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(option) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-260590554, i16, -1, "com.eg.shareduicomponents.discovery.flightjourney.FlightJourneyV2 (FlightJourneyV2.kt:40)");
            }
            interfaceC3048aMo12172C.mo12271u(-1753692533);
            Modifier modifierM7573h = C2043r1.m7573h(modifier3, 0.0f, 1, null);
            final String accessibilityLabel = option.getAccessibilityLabel();
            if (accessibilityLabel != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(956692974);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(accessibilityLabel);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: h02.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C31146g.m92880e(accessibilityLabel, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
            } else {
                modifierM241498f = Modifier.INSTANCE;
            }
            Modifier modifierThen = modifierM7573h.then(modifierM241498f);
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierThen);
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
            C21575f.m63405d(EGDSColorTheme.m63345b((EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d()), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, Color.INSTANCE.m13137g(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, -8193, 67108863, null), C76975c.m241308e(2107515496, true, new a(option), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48112A5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            EgdsGraphicText egdsGraphicText = option.getOrigin().getEgdsGraphicText();
            EgdsGraphicText egdsGraphicText2 = option.getDestination().getEgdsGraphicText();
            AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208150g, null, 0, null, 14, null);
            InterfaceC31153n.SeparatorResId separatorResId = new InterfaceC31153n.SeparatorResId(C18515R.drawable.icon__arrow_forward);
            int i19 = AbstractC52073a.b.f208126f;
            C31152m.m92891f(egdsGraphicText, egdsGraphicText2, separatorResId, bVar, interfaceC3048aMo12172C, i19 << 9, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48112A5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            EgdsSpannableText egdsSpannableText = option.getTime().getEgdsSpannableText();
            interfaceC3048aMo12172C.mo12271u(956719233);
            if (egdsSpannableText != null) {
                C9098x.m35887w(egdsSpannableText, null, null, new AbstractC52073a.b(null, null, 0, null, 15, null), null, null, null, interfaceC3048aMo12172C, i19 << 9, 118);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h02.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31146g.m92881f(modifier3, option, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m92880e(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m92881f(Modifier modifier, CollectionOfferTileOption collectionOfferTileOption, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92879d(modifier, collectionOfferTileOption, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m92882g(final CollectionOfferTileOption collectionOfferTileOption, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(583511662);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(collectionOfferTileOption) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(583511662, i15, -1, "com.eg.shareduicomponents.discovery.flightjourney.InfoStops (FlightJourneyV2.kt:76)");
            }
            EgdsGraphicText egdsGraphicText = collectionOfferTileOption.getInfo().getEgdsGraphicText();
            EgdsGraphicText.Graphic graphic = collectionOfferTileOption.getInfo().getEgdsGraphicText().getGraphic();
            UIGraphicFragment uIGraphicFragment = collectionOfferTileOption.getInfo().getEgdsGraphicText().getGraphic().getUIGraphicFragment();
            UIGraphicFragment.OnMark onMark = collectionOfferTileOption.getInfo().getEgdsGraphicText().getGraphic().getUIGraphicFragment().getOnMark();
            EgdsGraphicText egdsGraphicTextM87410b = EgdsGraphicText.m87410b(egdsGraphicText, null, EgdsGraphicText.Graphic.m87415b(graphic, null, UIGraphicFragment.m140724b(uIGraphicFragment, null, null, null, onMark != null ? UIGraphicFragment.OnMark.m140735b(onMark, null, Mark.m120803b(onMark.getMark(), null, null, null, null, "EXTRA_SMALL", 15, null), 1, null) : null, 7, null), 1, null), null, 5, null);
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            CollectionOfferTileOption.Stops stops = null;
            C62928j.m195883j(C2038p1.f10238a.mo7511a(companion, 1.0f, false), 0.0f, egdsGraphicTextM87410b, null, C31140a.f116697a.m92870a(), interfaceC3048aMo12172C, 24576, 10);
            CollectionOfferTileOption.Stops stops2 = collectionOfferTileOption.getStops();
            if (stops2 != null && stops2.getEgdsSpannableText().getText().length() > 0) {
                stops = stops2;
            }
            interfaceC3048aMo12172C.mo12271u(1873920852);
            if (stops != null) {
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                EnumC52076d enumC52076d = EnumC52076d.f208149f;
                C18465v0.m46468a("•", new AbstractC52073a.a(enumC52076d, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.a.f208125f << 3) | 6, 60);
                C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                C9098x.m35887w(stops.getEgdsSpannableText(), null, null, new AbstractC52073a.b(enumC52076d, null, 0, null, 14, null), null, null, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 9, 118);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h02.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31146g.m92883h(collectionOfferTileOption, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m92883h(CollectionOfferTileOption collectionOfferTileOption, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92882g(collectionOfferTileOption, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
