package gh2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C20486m1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import qr1.C62963h;
import rr1.IconVO;
import sy.MessagingCardFragment;
import sy.NoResultsMessageFragment;

/* compiled from: ReviewsNoResultItem.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lsy/z9;", "noResultsMessageFragment", "", "d", "(Lsy/z9;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gh2.l4 */
/* loaded from: classes19.dex */
public final class C30043l4 {
    /* renamed from: d */
    public static final void m89632d(final NoResultsMessageFragment noResultsMessageFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        String str;
        MessagingCardFragment.OnIcon onIcon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-4416417);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(noResultsMessageFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-4416417, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewNoResultItem (ReviewsNoResultItem.kt:19)");
            }
            NoResultsMessageFragment.NoResultsMessage noResultsMessage = noResultsMessageFragment != null ? noResultsMessageFragment.getNoResultsMessage() : null;
            if (noResultsMessage == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else if (noResultsMessage.getMessagingCardFragment() != null) {
                interfaceC3048aMo12172C.mo12271u(2075852623);
                MessagingCardFragment messagingCardFragment = noResultsMessage.getMessagingCardFragment();
                MessagingCardFragment.Graphic graphic = messagingCardFragment.getGraphic();
                String token = (graphic == null || (onIcon = graphic.getOnIcon()) == null) ? null : onIcon.getToken();
                interfaceC3048aMo12172C.mo12271u(-764317465);
                Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12262r();
                IconVO iconVO = numM195972m == null ? null : new IconVO(numM195972m.intValue(), null, Integer.valueOf(C18515R.color.icon__spotlight__info__background_color), Integer.valueOf(C18515R.color.icon__spotlight__info__icon__fill_color), null, null, 50, null);
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                String primary = messagingCardFragment.getPrimary();
                List<String> listM222242c = messagingCardFragment.m222242c();
                if (listM222242c == null || (str = (String) CollectionsKt.firstOrNull(listM222242c)) == null) {
                    str = "";
                }
                interfaceC3048aMo12172C.mo12271u(-764295919);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: gh2.i4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C30043l4.m89633e();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C20486m1.m59757z(modifierM7352o, primary, str, iconVO, (Function0) objMo12199O, false, null, null, null, null, null, null, null, null, null, null, null, null, false, interfaceC3048aMo12172C, 24576, 0, 524256);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                if (noResultsMessage.getEmptyStateFragment() != null) {
                    interfaceC3048a2.mo12271u(2076707231);
                    Modifier modifierM7352o2 = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b), 7, null);
                    String heading = noResultsMessage.getEmptyStateFragment().getHeading();
                    String body = noResultsMessage.getEmptyStateFragment().getBody();
                    interfaceC3048a2.mo12271u(-764284719);
                    Object objMo12199O2 = interfaceC3048a2.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: gh2.j4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C30043l4.m89634f();
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a2.mo12262r();
                    C20486m1.m59757z(modifierM7352o2, heading, body, null, (Function0) objMo12199O2, false, null, null, null, null, null, null, null, null, null, null, null, null, false, interfaceC3048a2, 27648, 0, 524256);
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2.mo12271u(2077004180);
                    interfaceC3048a2.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gh2.k4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30043l4.m89635g(noResultsMessageFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m89633e() {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m89634f() {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m89635g(NoResultsMessageFragment noResultsMessageFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89632d(noResultsMessageFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
