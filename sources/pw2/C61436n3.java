package pw2;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import tv2.C74268v;
import tz2.InterfaceC74590v;
import u90.TripsUIItineraryFailureResponse;
import xv2.C84037a;
import xv3.InterfaceC84103o0;

/* compiled from: TripsItineraryFailureComponent.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aW\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\f\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\t\u0012\u0004\u0012\u00020\u000b0\bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\\\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062+\u0010\f\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\t¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000b0\bH\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "isFullScreen", "Lu90/q4;", "tripsUIItineraryFailureResponse", "Ltz2/v;", "tracking", "Lkotlin/Function1;", "", "Ltv2/l0;", "", "onRefreshButtonClick", "i", "(Landroidx/compose/ui/Modifier;ZLu90/q4;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lu90/q4$d;", "retryButton", "Lkotlin/ParameterName;", "name", "signals", "e", "(Landroidx/compose/ui/Modifier;Lu90/q4$d;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.n3 */
/* loaded from: classes2.dex */
public final class C61436n3 {

    /* compiled from: TripsItineraryFailureComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItinerary.TripsItineraryFailureComponentKt$TripsItineraryFailureComponent$1$1", m123675f = "TripsItineraryFailureComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pw2.n3$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244330d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f244331e;

        /* renamed from: f */
        public final /* synthetic */ TripsUIItineraryFailureResponse f244332f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, TripsUIItineraryFailureResponse tripsUIItineraryFailureResponse, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f244331e = interfaceC74590v;
            this.f244332f = tripsUIItineraryFailureResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f244331e, this.f244332f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TripsUIItineraryFailureResponse.ImpressionAnalytics impressionAnalytics;
            C23268a.m68194g();
            if (this.f244330d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f244331e;
            TripsUIItineraryFailureResponse tripsUIItineraryFailureResponse = this.f244332f;
            C84037a.m264406c(interfaceC74590v, (tripsUIItineraryFailureResponse == null || (impressionAnalytics = tripsUIItineraryFailureResponse.getImpressionAnalytics()) == null) ? null : impressionAnalytics.getClientSideImpressionEventAnalytics(), null, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191964e(androidx.compose.p019ui.Modifier r23, u90.TripsUIItineraryFailureResponse.RetryButton r24, tz2.InterfaceC74590v r25, final kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61436n3.m191964e(androidx.compose.ui.Modifier, u90.q4$d, tz2.v, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m191965f(InterfaceC74590v interfaceC74590v, TripsUIItineraryFailureResponse.RetryButton retryButton, Function1 function1) {
        TripsUIItineraryFailureResponse.Button button;
        TripsUIItineraryFailureResponse.Analytics analytics;
        C84037a.m264407d(interfaceC74590v, (retryButton == null || (button = retryButton.getButton()) == null || (analytics = button.getAnalytics()) == null) ? null : analytics.getUisPrimeClientSideAnalytics(), null, null, 6, null);
        function1.invoke(C41062e.m123518e(new C74268v()));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m191966g(TripsUIItineraryFailureResponse.RetryButton retryButton, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String strM191737a = C61364d1.m191737a(retryButton);
        if (strM191737a == null) {
            strM191737a = "";
        }
        C77035t.m241632d0(semantics, strM191737a);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m191967h(Modifier modifier, TripsUIItineraryFailureResponse.RetryButton retryButton, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m191964e(modifier, retryButton, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0185  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191968i(androidx.compose.p019ui.Modifier r25, boolean r26, u90.TripsUIItineraryFailureResponse r27, tz2.InterfaceC74590v r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61436n3.m191968i(androidx.compose.ui.Modifier, boolean, u90.q4, tz2.v, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m191969j(Modifier modifier, boolean z14, TripsUIItineraryFailureResponse tripsUIItineraryFailureResponse, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191968i(modifier, z14, tripsUIItineraryFailureResponse, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
