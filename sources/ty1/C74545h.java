package ty1;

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
import org.jetbrains.annotations.NotNull;
import p709wm.DestinationRecommendationHeadingTipQuery;
import uz2.AbstractC76863d;

/* compiled from: DestinationRecommendationHeadingTip.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwm/f$d;", "state", "Lly1/f0;", "externalAnalyticsData", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln0/d3;Lly1/f0;Landroidx/compose/runtime/a;I)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty1.h */
/* loaded from: classes18.dex */
public final class C74545h {
    /* renamed from: c */
    public static final void m234600c(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<DestinationRecommendationHeadingTipQuery.Data>> state, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        DestinationRecommendationHeadingTipQuery.DestinationHeadingTip destinationHeadingTip;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-591911533);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-591911533, i15, -1, "com.eg.shareduicomponents.destination.headingtip.DestinationRecommendationHeadingTip (DestinationRecommendationHeadingTip.kt:17)");
            }
            AbstractC76863d<DestinationRecommendationHeadingTipQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(853893294);
                DestinationRecommendationHeadingTipQuery.Data dataMo240752a = state.getValue().mo240752a();
                if (dataMo240752a == null || (destinationHeadingTip = dataMo240752a.getDestinationHeadingTip()) == null) {
                    interfaceC3048aMo12172C.mo12262r();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F != null) {
                        interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ty1.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C74545h.m234601d(state, externalDestinationAnalyticsData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                C74542e.m234592c(destinationHeadingTip, externalDestinationAnalyticsData, interfaceC3048aMo12172C, i15 & 112);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(854120307);
                C74547j.m234604b(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-942287854);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(854215477);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ty1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74545h.m234602e(state, externalDestinationAnalyticsData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m234601d(InterfaceC53426d3 interfaceC53426d3, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234600c(interfaceC53426d3, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m234602e(InterfaceC53426d3 interfaceC53426d3, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234600c(interfaceC53426d3, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
