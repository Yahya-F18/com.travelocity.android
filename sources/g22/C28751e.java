package g22;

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
import c22.C7433c;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import e22.C23881b;
import f22.InterfaceC26297a;
import g22.C28751e;
import hq1.C32718a;
import java.util.Iterator;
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
import md0.ku0;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import vq1.C78226i;
import y12.CardConfig;
import y12.ClientSideAnalytics;
import y12.FeaturedImage;
import y12.TemplateComponent;
import z12.C86507d;

/* compiled from: Card.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ly12/u0;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lf22/a;", "viewModel", "", "d", "(Landroidx/compose/ui/Modifier;Ly12/u0;Lf22/a;Landroidx/compose/runtime/a;II)V", "Ly12/c;", "config", "g", "(Landroidx/compose/ui/Modifier;Ly12/c;Ly12/u0;Lf22/a;Landroidx/compose/runtime/a;I)V", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g22.e */
/* loaded from: classes19.dex */
public final class C28751e {

    /* compiled from: Card.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: g22.e$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TemplateComponent f106710d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26297a f106711e;

        /* renamed from: f */
        public final /* synthetic */ CardConfig f106712f;

        /* renamed from: g */
        public final /* synthetic */ C42759h f106713g;

        public a(TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, CardConfig cardConfig, C42759h c42759h) {
            this.f106710d = templateComponent;
            this.f106711e = interfaceC26297a;
            this.f106712f = cardConfig;
            this.f106713g = c42759h;
        }

        /* renamed from: h */
        public static final Unit m85707h(TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a) {
            ClientSideAnalytics impressionAnalytics = templateComponent.getElement().getConfig().getIntersection().getImpressionAnalytics();
            if (impressionAnalytics != null) {
                interfaceC26297a.mo78035q0(impressionAnalytics);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m85708g(InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM245677h;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(457455975, i14, -1, "com.eg.shareduicomponents.fastTrack.ui.views.Card.<anonymous> (Card.kt:46)");
            }
            Modifier modifierM7574i = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-36170576);
            if (this.f106710d.getElement().getConfig().getIntersection() != null) {
                String id4 = this.f106710d.getId();
                boolean trackOnce = this.f106710d.getElement().getConfig().getIntersection().getTrackOnce();
                interfaceC3048a.mo12271u(-36160548);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f106710d) | interfaceC3048a.mo12203Q(this.f106711e);
                final TemplateComponent templateComponent = this.f106710d;
                final InterfaceC26297a interfaceC26297a = this.f106711e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: g22.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C28751e.a.m85707h(templateComponent, interfaceC26297a);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                modifierM245677h = C78226i.m245677h(modifierM7574i, id4, trackOnce, false, (Function0) objMo12199O, 4, null);
            } else {
                modifierM245677h = modifierM7574i;
            }
            interfaceC3048a.mo12262r();
            Modifier modifierThen = modifierM7574i.then(modifierM245677h);
            interfaceC3048a.mo12271u(-36146600);
            Modifier modifierM7348k = this.f106712f.getPadded() ? C1998d1.m7348k(modifierM7574i, C18518c.f60317a.m48163H0(interfaceC3048a, C18518c.f60318b)) : modifierM7574i;
            interfaceC3048a.mo12262r();
            Modifier modifierThen2 = modifierThen.then(modifierM7348k);
            C42759h c42759h = this.f106713g;
            if (c42759h != null) {
                modifierM7574i = C2043r1.m7574i(modifierM7574i, c42759h.m134769v());
            }
            C28751e.m85704g(C2043r1.m7573h(modifierThen2.then(modifierM7574i), 0.0f, 1, null), this.f106712f, this.f106710d, this.f106711e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m85708g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m85701d(Modifier modifier, @NotNull final TemplateComponent element, @NotNull final InterfaceC26297a viewModel, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        TemplateComponent templateComponent;
        InterfaceC26297a interfaceC26297a;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(429751286);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(element) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            templateComponent = element;
            interfaceC26297a = viewModel;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(429751286, i16, -1, "com.eg.shareduicomponents.fastTrack.ui.views.Card (Card.kt:33)");
            }
            CardConfig card = element.getElement().getConfig().getCard();
            if (card == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final Modifier modifier5 = modifier4;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C28751e.m85702e(modifier5, element, viewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            templateComponent = element;
            interfaceC26297a = viewModel;
            Modifier modifier6 = modifier4;
            EnumC68178c enumC68178c = card.getBorder() ? EnumC68178c.f272728e : EnumC68178c.f272727d;
            EnumC68177b enumC68177bM271469c = C86507d.m271469c(card.getBackground());
            ku0 size = card.getSize();
            interfaceC3048aMo12172C.mo12271u(1350774009);
            C42759h c42759hM271470d = size == null ? null : C86507d.m271470d(size, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(457455975, true, new a(templateComponent, interfaceC26297a, card, c42759hM271470d), interfaceC3048aMo12172C, 54), 2, null), enumC68177bM271469c, null, null, enumC68178c, false, false, 108, null), C3519q2.m15206a(C7433c.m31224c(modifier6, templateComponent.getElement().getMetadata().getAccessibilityNode()), "CARD"), null, interfaceC3048a2, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier6;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final TemplateComponent templateComponent2 = templateComponent;
            final InterfaceC26297a interfaceC26297a2 = interfaceC26297a;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: g22.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28751e.m85703f(modifier3, templateComponent2, interfaceC26297a2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m85702e(Modifier modifier, TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85701d(modifier, templateComponent, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m85703f(Modifier modifier, TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85701d(modifier, templateComponent, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m85704g(@NotNull final Modifier modifier, @NotNull final CardConfig config, @NotNull final TemplateComponent element, @NotNull final InterfaceC26297a interfaceC26297a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC26297a viewModel = interfaceC26297a;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1870581167);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(config) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(element) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1870581167, i15, -1, "com.eg.shareduicomponents.fastTrack.ui.views.CardContent (Card.kt:96)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            FeaturedImage featuredImage = config.getFeaturedImage();
            interfaceC3048aMo12172C.mo12271u(-1442138234);
            if (featuredImage == null) {
                i16 = i15;
            } else {
                AbstractC62205g.FillMaxWidth fillMaxWidth = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
                i16 = i15;
                C18399a0.m45666b(new AbstractC62206h.Remote(featuredImage.getUrl(), false, null, false, 14, null), C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "CARD_IMAGE"), featuredImage.getDescription(), fillMaxWidth, C32718a.m96931e(featuredImage.getAspectRatio(), null, 1, null), null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 0, 0, 8160);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1442124345);
            Iterator<T> it = element.m266413c().iterator();
            while (it.hasNext()) {
                TemplateComponent templateComponentResolve = viewModel.resolve((String) it.next());
                interfaceC3048aMo12172C.mo12271u(-1442122464);
                if (templateComponentResolve != null) {
                    C23881b.m70231b(templateComponentResolve, viewModel, null, interfaceC3048aMo12172C, (i16 >> 6) & 112, 4);
                }
                InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                interfaceC3048a3.mo12262r();
                viewModel = interfaceC26297a;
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28751e.m85705h(modifier, config, element, interfaceC26297a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m85705h(Modifier modifier, CardConfig cardConfig, TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85704g(modifier, cardConfig, templateComponent, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
