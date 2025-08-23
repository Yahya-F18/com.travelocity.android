package ot2;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import e60.TripsUIAsset;
import hq1.C32718a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC46996bm;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p396l2.C42759h;
import p607t1.C71326e;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qr1.C62963h;
import s72.C68031g;

/* compiled from: TripsUIAsset.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Le60/x;", "asset", "", "m", "(Le60/x;Landroidx/compose/runtime/a;I)V", "Le60/x$c;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "h", "(Le60/x$c;Landroidx/compose/runtime/a;I)V", "Le60/x$d;", "mark", "k", "(Le60/x$d;Landroidx/compose/runtime/a;I)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, PhoneLaunchActivity.TAG, "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ot2.y */
/* loaded from: classes2.dex */
public final class C58359y {
    /* renamed from: f */
    public static final void m182614f(final Icon icon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1365353246);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1365353246, i15, -1, "com.eg.shareduicomponents.trips.common.ItemCardIcon (TripsUIAsset.kt:74)");
            }
            Integer numM195972m = C62963h.m195972m(icon.getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
            if (numM195972m != null) {
                C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0), C68031g.m213507b(icon.getSize()), C3519q2.m15206a(Modifier.INSTANCE, "TripsUIAsset_Icon"), icon.getDescription(), null, interfaceC3048aMo12172C, 384, 16);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ot2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58359y.m182615g(icon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m182615g(Icon icon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m182614f(icon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m182616h(final TripsUIAsset.OnImage onImage, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EnumC62199a enumC62199aM96931e;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-699340581);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onImage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-699340581, i15, -1, "com.eg.shareduicomponents.trips.common.ItemCardImage (TripsUIAsset.kt:42)");
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(onImage.getImageUrl(), false, null, false, 12, null);
            EnumC62201c enumC62201c = EnumC62201c.f247586d;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-218126469);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(onImage);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ot2.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C58359y.m182617i(onImage, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "TripsUIAsset_Image");
            EnumC46996bm aspectRatio = onImage.getAspectRatio();
            if (aspectRatio == null || (enumC62199aM96931e = C32718a.m96931e(aspectRatio, null, 1, null)) == null) {
                enumC62199aM96931e = EnumC62199a.f247568e;
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, modifierM15206a, null, new AbstractC62205g.SizeValue(c18518c.m48191K4(interfaceC3048aMo12172C, i16), c18518c.m48295X4(interfaceC3048aMo12172C, i16), null), enumC62199aM96931e, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048a2, 1572864, 0, 8100);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ot2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58359y.m182618j(onImage, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m182617i(TripsUIAsset.OnImage onImage, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, onImage.getDescription());
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m182618j(TripsUIAsset.OnImage onImage, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m182616h(onImage, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m182619k(final TripsUIAsset.OnMark onMark, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier modifierM7589x;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2007097405);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onMark) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2007097405, i15, -1, "com.eg.shareduicomponents.trips.common.ItemCardMark (TripsUIAsset.kt:59)");
            }
            String token = onMark != null ? onMark.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(-41567508);
            Integer numM195972m = token != null ? C62963h.m195972m(token, CarConstants.KEY_MARK, interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0);
                String description = onMark.getDescription();
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "TripsUIAsset_Mark");
                interfaceC3048aMo12172C.mo12271u(-41559500);
                if (onMark.getMarkSize() != null) {
                    modifierM7589x = C2043r1.m7587v(companion, C42759h.m134762p(Integer.parseInt(onMark.getMarkSize())));
                } else {
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    modifierM7589x = C2043r1.m7589x(companion, c18518c.m48412m4(interfaceC3048aMo12172C, i16), c18518c.m48239Q4(interfaceC3048aMo12172C, i16));
                }
                interfaceC3048aMo12172C.mo12262r();
                C18430g0.m45933b(abstractC31158cM223049c, modifierM15206a.then(modifierM7589x), description, interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ot2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58359y.m182620l(onMark, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m182620l(TripsUIAsset.OnMark onMark, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m182619k(onMark, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m182621m(@NotNull final TripsUIAsset asset, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(asset, "asset");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-245195745);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(asset) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-245195745, i15, -1, "com.eg.shareduicomponents.trips.common.TripsUIAsset (TripsUIAsset.kt:29)");
            }
            if (asset.getOnImage() != null) {
                interfaceC3048aMo12172C.mo12271u(433648005);
                m182616h(asset.getOnImage(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (asset.getOnMark() != null) {
                interfaceC3048aMo12172C.mo12271u(433723335);
                m182619k(asset.getOnMark(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (asset.getIcon() != null) {
                interfaceC3048aMo12172C.mo12271u(433794697);
                m182614f(asset.getIcon(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(433833137);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ot2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58359y.m182622n(asset, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m182622n(TripsUIAsset tripsUIAsset, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m182621m(tripsUIAsset, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
