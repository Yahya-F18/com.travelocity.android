package hu2;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import gu2.AISearchData;
import iz2.InterfaceC35841c;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n60.SharedUIAndroid_ExternalRecommendationsQuery;
import p60.TripUIExternalRecommendationsResponse;
import p60.TripsUIExternalRecommendationsSearchResultsErrorResponse;
import p60.TripsUIExternalRecommendationsSearchResultsSuccessResponse;
import uz2.EnumC76865f;

/* compiled from: ExternalRecommendation.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a_\u0010\u000e\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u0010*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u0014*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\"\u0018\u0010\u001b\u001a\u00020\u0018*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ln60/b$b;", "state", "", "loadingText", "Liz2/c;", "forceRefresh", "Lkotlin/Function1;", "Lgu2/a;", "", "onSearch", "Lkotlin/Function0;", "onEmptyResponse", PhoneLaunchActivity.TAG, "(Ln0/d3;Ljava/lang/String;Liz2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lp60/f2;", "m", "(Ln60/b$b;)Lp60/f2;", "successResponse", "Lp60/a2;", "l", "(Ln60/b$b;)Lp60/a2;", "errorResponse", "Lp60/f;", "n", "(Ln60/b$b;)Lp60/f;", "tripUIExternalRecommendationsResponse", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hu2.n1 */
/* loaded from: classes2.dex */
public final class C33094n1 {
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011f  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98149f(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<n60.SharedUIAndroid_ExternalRecommendationsQuery.Data>> r16, java.lang.String r17, iz2.InterfaceC35841c r18, kotlin.jvm.functions.Function1<? super gu2.AISearchData, kotlin.Unit> r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hu2.C33094n1.m98149f(n0.d3, java.lang.String, iz2.c, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m98150g(AISearchData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m98151h(InterfaceC53426d3 interfaceC53426d3, String str, InterfaceC35841c interfaceC35841c, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98149f(interfaceC53426d3, str, interfaceC35841c, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m98152i() {
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m98153j(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke(EnumC76865f.f311913e);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m98154k(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final TripsUIExternalRecommendationsSearchResultsErrorResponse m98155l(SharedUIAndroid_ExternalRecommendationsQuery.Data data) {
        return data.getTripsExternalRecommendations().getExternalRecommendations().getTripUIExternalRecommendationsResponse().getTripsUIExternalRecommendationsSearchResultsErrorResponse();
    }

    /* renamed from: m */
    public static final TripsUIExternalRecommendationsSearchResultsSuccessResponse m98156m(SharedUIAndroid_ExternalRecommendationsQuery.Data data) {
        return data.getTripsExternalRecommendations().getExternalRecommendations().getTripUIExternalRecommendationsResponse().getTripsUIExternalRecommendationsSearchResultsSuccessResponse();
    }

    /* renamed from: n */
    public static final TripUIExternalRecommendationsResponse m98157n(SharedUIAndroid_ExternalRecommendationsQuery.Data data) {
        return data.getTripsExternalRecommendations().getExternalRecommendations().getTripUIExternalRecommendationsResponse();
    }
}
