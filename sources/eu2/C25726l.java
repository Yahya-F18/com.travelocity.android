package eu2;

import android.content.res.Configuration;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsStandardBadge;
import iq1.C35325f;
import java.util.List;
import k60.TripsEducationCardImpressionEventAnalytics;
import k60.TripsEducationCardUILinkAction;
import k60.TripsUIEducationCard;
import k60.TripsUIEducationCardLabel;
import k60.TripsUIEducationCardsCarousel;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lu3.C45420c;
import ma3.C46540c;
import md3.AbstractC52073a;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollVisibleItemStyle;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p396l2.C42759h;
import p396l2.C42769r;
import p607t1.C71326e;
import p658v0.C76975c;
import p724x1.C81402e;
import p724x1.SpanStyle;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68031g;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78233p;
import vq1.ComposableSize;
import wt2.InterfaceC80868c;
import xv2.C84037a;

/* compiled from: TripsEducationCardCarousel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a;\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0007¢\u0006\u0004\b\t\u0010\n\u001a=\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u000f\u0010\u0016\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0015\u001a\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d²\u0006\u000e\u0010\u001b\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Lk60/c0$a;", "educationCards", "Lkotlin/Function1;", "Lwt2/c;", "", "navHandler", "h", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lk60/s;", "educationCard", "l", "(Landroidx/compose/ui/Modifier;ILk60/s;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "u", "(ILk60/s;Landroidx/compose/runtime/a;I)V", "Lmd3/a;", "x", "(Landroidx/compose/runtime/a;I)Lmd3/a;", "y", "Lk60/s$e;", PillElement.JSON_PROPERTY_LABEL, "j", "(Landroidx/compose/ui/Modifier;Lk60/s$e;Landroidx/compose/runtime/a;I)V", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eu2.l */
/* loaded from: classes2.dex */
public final class C25726l {

    /* compiled from: TripsEducationCardCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eu2.l$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<TripsUIEducationCardsCarousel.Content> f93014d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC80868c, Unit> f93015e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<TripsUIEducationCardsCarousel.Content> list, Function1<? super InterfaceC80868c, Unit> function1) {
            this.f93014d = list;
            this.f93015e = function1;
        }

        /* renamed from: a */
        public final void m76440a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1788668572, i15, -1, "com.eg.shareduicomponents.trips.educationCard.TripEducationCardCarousel.<anonymous> (TripsEducationCardCarousel.kt:87)");
            }
            C25726l.m76426l(C2043r1.m7571f(C2043r1.m7574i(Modifier.INSTANCE, C25714e0.f92983a.m76395a()), 0.0f, 1, null), i14, this.f93014d.get(i14).getTripsUIEducationCard(), this.f93015e, interfaceC3048a, (i15 & 112) | 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m76440a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m76422h(Modifier modifier, @NotNull final List<TripsUIEducationCardsCarousel.Content> educationCards, @NotNull final Function1<? super InterfaceC80868c, Unit> navHandler, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(educationCards, "educationCards");
        Intrinsics.checkNotNullParameter(navHandler, "navHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1125411501);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(educationCards) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(navHandler) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1125411501, i16, -1, "com.eg.shareduicomponents.trips.educationCard.TripEducationCardCarousel (TripsEducationCardCarousel.kt:71)");
            }
            Modifier modifier5 = modifier4;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C46540c.m146582g(educationCards.size(), modifier5, C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 6, 2), null, new CarouselFreeScrollVisibleItemStyle(1, 2, 3), null, new AbstractC53901a.a(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), null), null, false, false, null, null, null, null, C76975c.m241308e(1788668572, true, new a(educationCards, navHandler), interfaceC3048aMo12172C, 54), interfaceC3048a2, ((i16 << 3) & 112) | 100663296 | (CarouselFreeScrollVisibleItemStyle.f216068d << 12) | (AbstractC53901a.a.f216054e << 18), 24576, 16040);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eu2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25726l.m76423i(modifier3, educationCards, navHandler, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m76423i(Modifier modifier, List list, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76422h(modifier, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m76424j(Modifier modifier, final TripsUIEducationCard.Label label, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier2 = modifier;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-397758770);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(label) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-397758770, i16, -1, "com.eg.shareduicomponents.trips.educationCard.TripEducationCarouselCardLabel (TripsEducationCardCarousel.kt:223)");
            }
            TripsUIEducationCardLabel tripsUIEducationCardLabel = label.getTripsUIEducationCardLabel();
            TripsUIEducationCardLabel.OnEGDSPlainText onEGDSPlainText = tripsUIEducationCardLabel.getOnEGDSPlainText();
            interfaceC3048aMo12172C.mo12271u(-829629382);
            if (onEGDSPlainText == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18465v0.m46469b(C81402e.m257540b(onEGDSPlainText.getPlainText(), new SpanStyle(C18516a.f60310a.m46990Jl(interfaceC3048aMo12172C, C18516a.f60311b), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null), null, 4, null), m76439y(interfaceC3048aMo12172C, 0), modifier2, 0, 0, null, interfaceC3048a2, (AbstractC52073a.f208120e << 3) | ((i16 << 6) & 896), 56);
            }
            interfaceC3048a2.mo12262r();
            EgdsStandardBadge egdsStandardBadge = tripsUIEducationCardLabel.getEgdsStandardBadge();
            interfaceC3048a2.mo12271u(-829621326);
            if (egdsStandardBadge == null) {
                modifier2 = modifier;
            } else {
                modifier2 = modifier;
                C35325f.m105605c(modifier2, egdsStandardBadge, null, interfaceC3048a2, i16 & 14, 4);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eu2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25726l.m76425k(modifier2, label, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m76425k(Modifier modifier, TripsUIEducationCard.Label label, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m76424j(modifier, label, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m76426l(Modifier modifier, int i14, TripsUIEducationCard tripsUIEducationCard, final Function1<? super InterfaceC80868c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        Modifier modifier2;
        int i17;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        final int i18 = i14;
        final TripsUIEducationCard tripsUIEducationCard2 = tripsUIEducationCard;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(500281783);
        int i19 = i16 & 1;
        if (i19 != 0) {
            i17 = i15 | 6;
            modifier2 = modifier;
        } else if ((i15 & 6) == 0) {
            modifier2 = modifier;
            i17 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i15;
        } else {
            modifier2 = modifier;
            i17 = i15;
        }
        if ((i16 & 2) != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i18) ? 32 : 16;
        }
        if ((i16 & 4) != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(tripsUIEducationCard2) ? 256 : 128;
        }
        if ((i16 & 8) != 0) {
            i17 |= 3072;
        } else if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i19 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(500281783, i17, -1, "com.eg.shareduicomponents.trips.educationCard.TripEducationCarouselContentCard (TripsEducationCardCarousel.kt:105)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            InterfaceC25712d0 interfaceC25712d0 = (InterfaceC25712d0) interfaceC3048aMo12172C.mo12231e(C25718g0.m76401f());
            interfaceC3048aMo12172C.mo12271u(-409998947);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-409997283);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            Modifier modifierM12843a = C3080h.m12843a(modifier4, C2329e.m8720d(c18518c.m48377i1(interfaceC3048aMo12172C, i24)));
            boolean z14 = C25718g0.m76402g(tripsUIEducationCard2) != null;
            interfaceC3048aMo12172C.mo12271u(-409989884);
            boolean zMo12203Q = ((i17 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(tripsUIEducationCard2) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: eu2.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25726l.m76434t(tripsUIEducationCard2, interfaceC74590vM234673a, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM12843a, z14, null, null, (Function0) objMo12199O3, 6, null);
            interfaceC3048aMo12172C.mo12271u(-409976468);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: eu2.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25726l.m76427m(interfaceC53434f12, interfaceC53434f1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM8471d, (Function1) objMo12199O4);
            String str = "TripEducationCarouselCard" + i18;
            ComposableSize composableSize = new ComposableSize(m76432r(interfaceC53434f12), m76430p(interfaceC53434f1));
            interfaceC3048aMo12172C.mo12271u(-409964175);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tripsUIEducationCard2) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: eu2.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25726l.m76428n(tripsUIEducationCard2, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C78233p.m245735z(modifierM14150a, str, composableSize, false, false, true, null, (Function0) objMo12199O5, 44, null), "TripEducationCarouselCard" + i18);
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C2043r1.m7571f(companion4, 0.0f, 1, null), 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i25 = i17;
            Modifier modifier5 = modifier4;
            C18399a0.m45666b(new AbstractC62206h.Remote(C25718g0.m76399d(tripsUIEducationCard2), false, null, false, 14, null), C3519q2.m15206a(companion4, "TripEducationCarouselCardImage" + i18), C25718g0.m76398c(tripsUIEducationCard2), new AbstractC62205g.FillMaximumSize(0.0f, 1, null), EnumC62199a.f247576m, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1597440, 0, 8096);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            Modifier modifierM7348k = C1998d1.m7348k(InterfaceC2035o1.m7538e(c2038p1, C1882e.m6778d(C2043r1.m7571f(companion4, 0.0f, 1, null), interfaceC25712d0.mo76393b(interfaceC3048a2, 0), null, 2, null), 1.0f, false, 2, null), c18518c.m48120B5(interfaceC3048a2, i24));
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7424e(), companion2.m12808k(), interfaceC3048a2, 6);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM7348k);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            i18 = i14;
            tripsUIEducationCard2 = tripsUIEducationCard;
            m76435u(i18, tripsUIEducationCard2, interfaceC3048a2, (i25 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eu2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25726l.m76429o(modifier3, i18, tripsUIEducationCard2, function1, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m76427m(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m76433s(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m76431q(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m76428n(TripsUIEducationCard tripsUIEducationCard, InterfaceC74590v interfaceC74590v) {
        TripsEducationCardImpressionEventAnalytics tripsEducationCardImpressionEventAnalyticsM76400e = C25718g0.m76400e(tripsUIEducationCard);
        if (tripsEducationCardImpressionEventAnalyticsM76400e != null) {
            interfaceC74590v.trackEvent(tripsEducationCardImpressionEventAnalyticsM76400e.getReferrerId(), tripsEducationCardImpressionEventAnalyticsM76400e.getLinkName(), tripsEducationCardImpressionEventAnalyticsM76400e.getEvent(), C25718g0.m76405j(tripsEducationCardImpressionEventAnalyticsM76400e.m115859d()));
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m76429o(Modifier modifier, int i14, TripsUIEducationCard tripsUIEducationCard, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m76426l(modifier, i14, tripsUIEducationCard, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final int m76430p(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: q */
    public static final void m76431q(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: r */
    public static final int m76432r(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: s */
    public static final void m76433s(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: t */
    public static final Unit m76434t(TripsUIEducationCard tripsUIEducationCard, InterfaceC74590v interfaceC74590v, Function1 function1) {
        TripsEducationCardUILinkAction tripsEducationCardUILinkActionM76402g = C25718g0.m76402g(tripsUIEducationCard);
        if (tripsEducationCardUILinkActionM76402g != null) {
            C84037a.m264407d(interfaceC74590v, tripsEducationCardUILinkActionM76402g.getAnalytics().getTripsEducationCardAnalytics().getUisPrimeClientSideAnalytics(), C25718g0.m76403h(tripsEducationCardUILinkActionM76402g.getAnalytics().getTripsEducationCardAnalytics()), null, 4, null);
            function1.invoke(C25718g0.m76404i(tripsEducationCardUILinkActionM76402g));
        }
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m76435u(final int i14, final TripsUIEducationCard tripsUIEducationCard, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1191651536);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tripsUIEducationCard) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1191651536, i16, -1, "com.eg.shareduicomponents.trips.educationCard.TripsEducationCarouselCardContent (TripsEducationCardCarousel.kt:169)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            Modifier modifierM15206a = C3519q2.m15206a(companion, "TripEducationCarouselCardLabel" + i14);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            m76424j(C1998d1.m7350m(modifierM15206a, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i17), 1, null), tripsUIEducationCard.getLabel(), interfaceC3048aMo12172C, 0);
            String heading = tripsUIEducationCard.getHeading();
            C18516a c18516a = C18516a.f60310a;
            int i18 = C18516a.f60311b;
            C18465v0.m46469b(C81402e.m257540b(heading, new SpanStyle(c18516a.m47433am(interfaceC3048aMo12172C, i18), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null), null, 4, null), m76438x(interfaceC3048aMo12172C, 0), C2066z0.m7644e(C3519q2.m15206a(companion, "TripEducationCarouselCardHeading" + i14), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 1, null), C33529t.INSTANCE.m99604b(), 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 3072, 48);
            interfaceC3048aMo12172C.mo12244l();
            TripsUIEducationCard.FooterIcon footerIcon = tripsUIEducationCard.getFooterIcon();
            Icon icon = footerIcon != null ? footerIcon.getIcon() : null;
            if (icon != null) {
                Integer numM195972m = C62963h.m195972m(icon.getId(), "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12271u(322724950);
                if (numM195972m != null) {
                    int iIntValue = numM195972m.intValue();
                    Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "TripEducationCarouselCardFooterIcon" + i14);
                    InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12807j(), interfaceC3048aMo12172C, 48);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
                    Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                    C18470y.m46502c(C71326e.m223049c(iIntValue, interfaceC3048aMo12172C, 0), C68031g.m213507b(icon.getSize()), c18516a.m47433am(interfaceC3048aMo12172C, i18), null, null, interfaceC3048aMo12172C, 0, 24);
                    interfaceC3048aMo12172C.mo12244l();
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eu2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25726l.m76436v(i14, tripsUIEducationCard, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m76436v(int i14, TripsUIEducationCard tripsUIEducationCard, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76435u(i14, tripsUIEducationCard, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: x */
    public static final AbstractC52073a m76438x(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(738740065);
        if (C3049b.m12463J()) {
            C3049b.m12472S(738740065, i14, -1, "com.eg.shareduicomponents.trips.educationCard.getDescriptionTextStyle (TripsEducationCardCarousel.kt:206)");
        }
        AbstractC52073a dVar = C45420c.m143231d(C42759h.m134760k(C42759h.m134762p((float) 0)), C42759h.m134760k(C42759h.m134762p((float) 400))).mo123922b(C42759h.m134760k(C42759h.m134762p((float) ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp))) ? new AbstractC52073a.d(null, null, 0, null, 15, null) : new AbstractC52073a.e(null, null, 0, null, 15, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return dVar;
    }

    @NotNull
    /* renamed from: y */
    public static final AbstractC52073a m76439y(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(758145819);
        if (C3049b.m12463J()) {
            C3049b.m12472S(758145819, i14, -1, "com.eg.shareduicomponents.trips.educationCard.getHeadingTextStyle (TripsEducationCardCarousel.kt:215)");
        }
        AbstractC52073a aVar = C45420c.m143231d(C42759h.m134760k(C42759h.m134762p((float) 0)), C42759h.m134760k(C42759h.m134762p((float) 400))).mo123922b(C42759h.m134760k(C42759h.m134762p((float) ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp))) ? new AbstractC52073a.a(null, null, 0, null, 15, null) : new AbstractC52073a.b(null, null, 0, null, 15, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
