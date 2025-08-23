package rw1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsExpandoCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C88661h;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rw1.InterfaceC66098b0;
import tm.UniversalProfileLegal;
import tm.UniversalProfileLegalContent;

/* compiled from: Legal.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ltm/q9;", "legal", "Lrw1/c0;", "handler", "Landroidx/compose/ui/Modifier;", "modifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltm/q9;Lrw1/c0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw1.e */
/* loaded from: classes18.dex */
public final class C66103e {
    /* renamed from: c */
    public static final void m207322c(@NotNull final UniversalProfileLegal legal, @NotNull final InterfaceC66100c0 handler, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List listM123527n;
        final Modifier modifier2;
        List<UniversalProfileLegalContent.Link> listM231804a;
        Intrinsics.checkNotNullParameter(legal, "legal");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1989606982);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(legal) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(handler) : interfaceC3048aMo12172C.mo12203Q(handler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1989606982, i15, -1, "com.eg.shareduicomponents.customerprofile.settings.Legal (Legal.kt:12)");
            }
            UniversalProfileLegalContent universalProfileLegalContent = legal.getContent().getUniversalProfileLegalContent();
            EgdsExpandoCard egdsExpandoCard = legal.getContainer().getEgdsExpandoCard();
            if (universalProfileLegalContent == null || (listM231804a = universalProfileLegalContent.m231804a()) == null) {
                listM123527n = null;
            } else {
                List<UniversalProfileLegalContent.Link> list = listM231804a;
                listM123527n = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    listM123527n.add(((UniversalProfileLegalContent.Link) it.next()).getUniversalProfileStandardLink());
                }
            }
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            interfaceC3048aMo12172C.mo12271u(877880592);
            boolean z14 = (i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(handler));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: rw1.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C66103e.m207323d(handler, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            List list2 = listM123527n;
            modifier2 = modifier;
            C88661h.m278558g(egdsExpandoCard, list2, modifier2, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, i15 & 896, 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66103e.m207324e(legal, handler, modifier2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m207323d(InterfaceC66100c0 interfaceC66100c0, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC66100c0.handle(new InterfaceC66098b0.Redirect(it));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m207324e(UniversalProfileLegal universalProfileLegal, InterfaceC66100c0 interfaceC66100c0, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207322c(universalProfileLegal, interfaceC66100c0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
