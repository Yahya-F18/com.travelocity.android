package my1;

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
import p781ym.DestinationGuideExpertTipsQuery;
import uz2.AbstractC76863d;

/* compiled from: DestinationExpertTipsComponent.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lym/a$b;", "state", "Lly1/f0;", "externalAnalyticsData", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln0/d3;Lly1/f0;Landroidx/compose/runtime/a;I)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: my1.q */
/* loaded from: classes18.dex */
public final class C53363q {
    /* renamed from: c */
    public static final void m167236c(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<DestinationGuideExpertTipsQuery.Data>> state, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final ExternalDestinationAnalyticsData externalDestinationAnalyticsData2;
        DestinationGuideExpertTipsQuery.DestinationExpertTips destinationExpertTips;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(973347070);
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
            externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(973347070, i15, -1, "com.eg.shareduicomponents.destination.expertips.DestinationExpertTipsComponent (DestinationExpertTipsComponent.kt:17)");
            }
            AbstractC76863d<DestinationGuideExpertTipsQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-343526267);
                DestinationGuideExpertTipsQuery.Data dataMo240752a = state.getValue().mo240752a();
                if (dataMo240752a == null || (destinationExpertTips = dataMo240752a.getDestinationExpertTips()) == null) {
                    interfaceC3048aMo12172C.mo12262r();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F != null) {
                        interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: my1.o
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C53363q.m167237d(state, externalDestinationAnalyticsData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
                C53360n.m167220m(destinationExpertTips, 0, externalDestinationAnalyticsData2, interfaceC3048aMo12172C, (i15 << 3) & 896, 2);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
                if (value instanceof AbstractC76863d.Loading) {
                    interfaceC3048aMo12172C.mo12271u(-343304214);
                    C53366t.m167241c(interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(value instanceof AbstractC76863d.Error)) {
                        interfaceC3048aMo12172C.mo12271u(1651485014);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(-343213849);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: my1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53363q.m167238e(state, externalDestinationAnalyticsData2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m167237d(InterfaceC53426d3 interfaceC53426d3, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167236c(interfaceC53426d3, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m167238e(InterfaceC53426d3 interfaceC53426d3, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167236c(interfaceC53426d3, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
