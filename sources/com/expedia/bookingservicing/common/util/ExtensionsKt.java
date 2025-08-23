package com.expedia.bookingservicing.common.util;

import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookingservicing.common.action.BookingServicingAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: extensions.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\t\u001a\u00020\b*\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\f\u001a\u00020\b*\u00020\u000b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ltz2/v;", "", "Lcom/expedia/bookingservicing/common/action/BookingServicingAnalytics;", "analytics", "", "logAnalytics", "(Ltz2/v;Ljava/util/List;)V", "Lmd0/vr0;", "", "toEventType", "(Lmd0/vr0;)Ljava/lang/String;", "Lcom/expedia/bookings/data/SuggestionV4;", "getAirportName", "(Lcom/expedia/bookings/data/SuggestionV4;)Ljava/lang/String;", "BookingServicing_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ExtensionsKt {

    /* compiled from: extensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[vr0.values().length];
            try {
                iArr[vr0.f205000g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vr0.f205001h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[vr0.f205002i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final String getAirportName(@NotNull SuggestionV4 suggestionV4) {
        SuggestionV4.Airport airport;
        String str;
        Intrinsics.checkNotNullParameter(suggestionV4, "<this>");
        SuggestionV4.HierarchyInfo hierarchyInfo = suggestionV4.hierarchyInfo;
        if (hierarchyInfo != null && (airport = hierarchyInfo.airport) != null && (str = airport.airportCode) != null) {
            return str;
        }
        SuggestionV4.RegionNames regionNames = suggestionV4.regionNames;
        String str2 = regionNames != null ? regionNames.displayName : null;
        return str2 == null ? "" : str2;
    }

    public static final void logAnalytics(@NotNull InterfaceC74590v interfaceC74590v, List<BookingServicingAnalytics> list) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        if (list != null) {
            for (BookingServicingAnalytics bookingServicingAnalytics : list) {
                InterfaceC74590v.a.m234672f(interfaceC74590v, bookingServicingAnalytics.getLinkName(), bookingServicingAnalytics.getReferrerId(), toEventType(bookingServicingAnalytics.getEventType()), null, 8, null);
            }
        }
    }

    @NotNull
    public static final String toEventType(vr0 vr0Var) {
        int i14 = vr0Var == null ? -1 : WhenMappings.$EnumSwitchMapping$0[vr0Var.ordinal()];
        if (i14 == -1) {
            return "unknown";
        }
        if (i14 == 1) {
            return "click";
        }
        if (i14 == 2) {
            return "impression";
        }
        if (i14 == 3) {
            return "unknown";
        }
        throw new NoWhenBranchMatchedException();
    }
}
