package tu2;

import androidx.compose.runtime.InterfaceC3048a;
import b80.TripsUIPriceAndRewardsFailureResponse;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import f90.TripsUIRefreshAction;
import k50.TripsUIClickstreamAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import tz2.InterfaceC74590v;

/* compiled from: TripsPricingAndRewardsErrorComponent.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aU\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lb80/t;", "tripsUIPriceAndRewardsFailureResponse", "", "isRequiredComponent", "", "throwable", "Lkotlin/Function1;", "", "onError", "Lkotlin/Function0;", "onRefreshButtonClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lb80/t;ZLjava/lang/Throwable;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tu2.m */
/* loaded from: classes2.dex */
public final class C74168m {
    /* JADX WARN: Removed duplicated region for block: B:111:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0125  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m233863c(b80.TripsUIPriceAndRewardsFailureResponse r17, boolean r18, java.lang.Throwable r19, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tu2.C74168m.m233863c(b80.t, boolean, java.lang.Throwable, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m233864d(TripsUIPriceAndRewardsFailureResponse tripsUIPriceAndRewardsFailureResponse, Function0 function0, InterfaceC74590v interfaceC74590v) {
        TripsUIPriceAndRewardsFailureResponse.RefreshButton refreshButton;
        TripsUIRefreshAction tripsUIRefreshAction;
        TripsUIRefreshAction.ClickstreamAnalytics clickstreamAnalytics;
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        if (tripsUIPriceAndRewardsFailureResponse != null && (refreshButton = tripsUIPriceAndRewardsFailureResponse.getRefreshButton()) != null && (tripsUIRefreshAction = refreshButton.getTripsUIRefreshAction()) != null && (clickstreamAnalytics = tripsUIRefreshAction.getClickstreamAnalytics()) != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null) {
            interfaceC74590v.track(C74163h0.m233849e(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m233865e(TripsUIPriceAndRewardsFailureResponse tripsUIPriceAndRewardsFailureResponse, boolean z14, Throwable th4, Function3 function3, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233863c(tripsUIPriceAndRewardsFailureResponse, z14, th4, function3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
