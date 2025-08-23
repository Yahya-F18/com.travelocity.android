package wy1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import ly1.ExternalDestinationAnalyticsData;
import ly1.InterfaceC45644m0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p709wm.PropertyRecommendationsQuery;
import s30.TripsSaveItem;
import uz2.AbstractC76863d;

/* compiled from: PropertyRecommendations.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001ai\u0010\u000f\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\r\u001a\u00020\f2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwm/o$c;", "state", "Lly1/m0;", "linkClickListener", "Lly1/f0;", "externalAnalytics", "Lkotlin/Function1;", "Ls30/zj;", "", "tripSaveItem", "", "isVrboApp", "shouldShowModule", "b", "(Ln0/d3;Lly1/m0;Lly1/f0;Lkotlin/jvm/functions/Function3;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wy1.f */
/* loaded from: classes18.dex */
public final class C81092f {
    /* renamed from: b */
    public static final void m256431b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<PropertyRecommendationsQuery.Data>> state, @NotNull final InterfaceC45644m0 linkClickListener, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, @NotNull final Function3<? super TripsSaveItem, ? super InterfaceC3048a, ? super Integer, Unit> tripSaveItem, final boolean z14, Function1<? super Boolean, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Function1<? super Boolean, Unit> function12;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(linkClickListener, "linkClickListener");
        Intrinsics.checkNotNullParameter(tripSaveItem, "tripSaveItem");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1303668882);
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
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tripSaveItem) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i17 = i15 & 32;
        if (i17 != 0) {
            i16 |= 196608;
        } else if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
        } else {
            Unit unit = null;
            Function1<? super Boolean, Unit> function13 = i17 != 0 ? null : function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1303668882, i16, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyRecommendations (PropertyRecommendations.kt:20)");
            }
            AbstractC76863d<PropertyRecommendationsQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(-1070950959);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-1070914565);
                C81106m.m256439g(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Success)) {
                    interfaceC3048aMo12172C.mo12271u(-1974210297);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-1070814838);
                AbstractC76863d.Success success = (AbstractC76863d.Success) value;
                if (((PropertyRecommendationsQuery.Data) success.mo240752a()).getRecommendationsModule() != null) {
                    C81125v0.m256478N0((PropertyRecommendationsQuery.Data) success.mo240752a(), linkClickListener, externalDestinationAnalyticsData, tripSaveItem, z14, interfaceC3048aMo12172C, i16 & 65520);
                    unit = Unit.f159932a;
                }
                if (unit == null && function13 != null) {
                    function13.invoke(Boolean.FALSE);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function12 = function13;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81092f.m256432c(state, linkClickListener, externalDestinationAnalyticsData, tripSaveItem, z14, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m256432c(InterfaceC53426d3 interfaceC53426d3, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function3 function3, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256431b(interfaceC53426d3, interfaceC45644m0, externalDestinationAnalyticsData, function3, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
