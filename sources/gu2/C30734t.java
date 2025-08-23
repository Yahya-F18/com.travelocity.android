package gu2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import t50.TripsUIButton;
import t50.TripsUIPrimaryButton;
import t50.TripsUISecondaryButton;
import t50.TripsUITertiaryButton;
import tz2.InterfaceC74590v;
import xb3.AbstractC82436f;
import xb3.EnumC82438h;
import xv2.C84037a;

/* compiled from: TripExternalRecommendationButton.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001ai\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lt50/c4;", "tripsUIPrimaryButton", "Lt50/e4;", "tripsUISecondaryButton", "Lt50/p4;", "tripsUITertiaryButton", "Lxb3/h;", "size", "Lxb3/f;", "iconType", "Lkotlin/Function1;", "Lke/m4;", "", "onClick", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lt50/c4;Lt50/e4;Lt50/p4;Lxb3/h;Lxb3/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gu2.t */
/* loaded from: classes2.dex */
public final class C30734t {
    /* JADX WARN: Removed duplicated region for block: B:100:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010a  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m91702f(androidx.compose.p019ui.Modifier r18, t50.TripsUIPrimaryButton r19, t50.TripsUISecondaryButton r20, t50.TripsUITertiaryButton r21, xb3.EnumC82438h r22, xb3.AbstractC82436f r23, kotlin.jvm.functions.Function1<? super ke.UisPrimeClientSideAnalytics, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gu2.C30734t.m91702f(androidx.compose.ui.Modifier, t50.c4, t50.e4, t50.p4, xb3.h, xb3.f, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m91703g(UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m91704h(InterfaceC74590v interfaceC74590v, TripsUIPrimaryButton tripsUIPrimaryButton, Function1 function1, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUIPrimaryButton.getTripsUIButton().getClickAnalytics();
        C84037a.m264407d(interfaceC74590v, clickAnalytics != null ? clickAnalytics.getUisPrimeClientSideAnalytics() : null, null, null, 6, null);
        function1.invoke(uisPrimeClientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m91705i(InterfaceC74590v interfaceC74590v, TripsUISecondaryButton tripsUISecondaryButton, Function1 function1, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUISecondaryButton.getTripsUIButton().getClickAnalytics();
        C84037a.m264407d(interfaceC74590v, clickAnalytics != null ? clickAnalytics.getUisPrimeClientSideAnalytics() : null, null, null, 6, null);
        function1.invoke(uisPrimeClientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m91706j(InterfaceC74590v interfaceC74590v, TripsUITertiaryButton tripsUITertiaryButton, Function1 function1, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUITertiaryButton.getTripsUIButton().getClickAnalytics();
        C84037a.m264407d(interfaceC74590v, clickAnalytics != null ? clickAnalytics.getUisPrimeClientSideAnalytics() : null, null, null, 6, null);
        function1.invoke(uisPrimeClientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m91707k(Modifier modifier, TripsUIPrimaryButton tripsUIPrimaryButton, TripsUISecondaryButton tripsUISecondaryButton, TripsUITertiaryButton tripsUITertiaryButton, EnumC82438h enumC82438h, AbstractC82436f abstractC82436f, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m91702f(modifier, tripsUIPrimaryButton, tripsUISecondaryButton, tripsUITertiaryButton, enumC82438h, abstractC82436f, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
