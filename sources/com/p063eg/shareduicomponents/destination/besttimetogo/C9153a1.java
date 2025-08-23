package com.p063eg.shareduicomponents.destination.besttimetogo;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.List;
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
import p183dn.BestTimeToGoMonthlyHistoricalForecast;
import p709wm.DestinationBestTimeToGoQuery;
import uz2.AbstractC76863d;

/* compiled from: DestinationBestTimeToGo.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwm/c$c;", "state", "Lly1/m0;", "linkClickListener", "Lly1/f0;", "externalAnalyticsData", "", "isHighLevelLodgingEnabled", "", "b", "(Ln0/d3;Lly1/m0;Lly1/f0;ZLandroidx/compose/runtime/a;II)V", "Lwm/c$a;", "d", "(Lwm/c$c;)Lwm/c$a;", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.destination.besttimetogo.a1 */
/* loaded from: classes18.dex */
public final class C9153a1 {
    /* renamed from: b */
    public static final void m36126b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<DestinationBestTimeToGoQuery.Data>> state, @NotNull InterfaceC45644m0 linkClickListener, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        ExternalDestinationAnalyticsData externalDestinationAnalyticsData2;
        final InterfaceC45644m0 interfaceC45644m0;
        final boolean z15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(linkClickListener, "linkClickListener");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(258537793);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(linkClickListener) : interfaceC3048aMo12172C.mo12203Q(linkClickListener) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
            z15 = z14;
            interfaceC45644m0 = linkClickListener;
        } else {
            boolean z16 = i17 != 0 ? false : z14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(258537793, i16, -1, "com.eg.shareduicomponents.destination.besttimetogo.DestinationBestTimeToGo (DestinationBestTimeToGo.kt:20)");
            }
            AbstractC76863d<DestinationBestTimeToGoQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-1464993666);
                DestinationBestTimeToGoQuery.Data dataMo240752a = state.getValue().mo240752a();
                DestinationBestTimeToGoQuery.BestTimeToGo bestTimeToGoM36128d = dataMo240752a != null ? m36128d(dataMo240752a) : null;
                if (bestTimeToGoM36128d == null) {
                    externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
                    interfaceC45644m0 = linkClickListener;
                } else {
                    externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
                    C9214z.m36169F(bestTimeToGoM36128d, linkClickListener, externalDestinationAnalyticsData2, z16, interfaceC3048aMo12172C, i16 & 8176);
                    interfaceC45644m0 = linkClickListener;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
                interfaceC45644m0 = linkClickListener;
                if (value instanceof AbstractC76863d.Loading) {
                    interfaceC3048aMo12172C.mo12271u(229848648);
                    C9177i1.m36141j(interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(value instanceof AbstractC76863d.Error)) {
                        interfaceC3048aMo12172C.mo12271u(229835294);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(-1464565928);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            z15 = z16;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final ExternalDestinationAnalyticsData externalDestinationAnalyticsData3 = externalDestinationAnalyticsData2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.destination.besttimetogo.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9153a1.m36127c(state, interfaceC45644m0, externalDestinationAnalyticsData3, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m36127c(InterfaceC53426d3 interfaceC53426d3, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36126b(interfaceC53426d3, interfaceC45644m0, externalDestinationAnalyticsData, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final DestinationBestTimeToGoQuery.BestTimeToGo m36128d(DestinationBestTimeToGoQuery.Data data) {
        DestinationBestTimeToGoQuery.BestTimeToGo bestTimeToGo = data.getBestTimeToGo();
        List<BestTimeToGoMonthlyHistoricalForecast.MonthsTab> listM66359c = bestTimeToGo != null ? bestTimeToGo.getMonthlyHistoricalForecast().getBestTimeToGoMonthlyHistoricalForecast().getMonthsForecast().m66359c() : null;
        if (listM66359c == null || listM66359c.isEmpty()) {
            return null;
        }
        return data.getBestTimeToGo();
    }
}
