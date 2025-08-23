package vy1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ly1.ExternalDestinationAnalyticsData;
import ly1.InterfaceC45644m0;
import org.jetbrains.annotations.NotNull;
import p709wm.DestinationRecommendationNeighborhoodQuery;
import uz2.AbstractC76863d;

/* compiled from: DestinationRecommendationNeighborhoods.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwm/g$c;", "state", "Lly1/m0;", "linkClickListener", "Lly1/f0;", "externalAnalyticsData", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln0/d3;Lly1/m0;Lly1/f0;Landroidx/compose/runtime/a;I)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vy1.o0 */
/* loaded from: classes18.dex */
public final class C78581o0 {
    /* renamed from: c */
    public static final void m246825c(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<DestinationRecommendationNeighborhoodQuery.Data>> state, @NotNull final InterfaceC45644m0 linkClickListener, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        DestinationRecommendationNeighborhoodQuery.DestinationRecommendation destinationRecommendation;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(linkClickListener, "linkClickListener");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(671609566);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(linkClickListener) : interfaceC3048aMo12172C.mo12203Q(linkClickListener) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(671609566, i15, -1, "com.eg.shareduicomponents.destination.neigborhoods.DestinationRecommendationNeighborhoods (DestinationRecommendationNeighborhoods.kt:19)");
            }
            AbstractC76863d<DestinationRecommendationNeighborhoodQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(1281266760);
                DestinationRecommendationNeighborhoodQuery.Data dataMo240752a = state.getValue().mo240752a();
                if (dataMo240752a == null || (destinationRecommendation = dataMo240752a.getDestinationRecommendation()) == null) {
                    interfaceC3048aMo12172C.mo12262r();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F != null) {
                        interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy1.m0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C78581o0.m246826d(state, linkClickListener, externalDestinationAnalyticsData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                C78575l0.m246736J(destinationRecommendation, linkClickListener, externalDestinationAnalyticsData, interfaceC3048aMo12172C, i15 & 1008);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(1281597654);
                C78585q0.m246829b(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(318424379);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1281695707);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: vy1.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78581o0.m246827e(state, linkClickListener, externalDestinationAnalyticsData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m246826d(InterfaceC53426d3 interfaceC53426d3, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246825c(interfaceC53426d3, interfaceC45644m0, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m246827e(InterfaceC53426d3 interfaceC53426d3, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246825c(interfaceC53426d3, interfaceC45644m0, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
