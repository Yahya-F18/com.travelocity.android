package qt2;

import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import tz2.InterfaceC74590v;
import xv2.C84037a;
import xv3.InterfaceC84103o0;

/* compiled from: TripsUIAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a-\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lke/n;", "analytics", "", "componentName", "Ltz2/v;", "tracking", "", "b", "(Lke/n;Ljava/lang/String;Ltz2/v;Landroidx/compose/runtime/a;II)V", "d", "()Ljava/lang/String;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qt2.c */
/* loaded from: classes2.dex */
public final class C63078c {

    /* compiled from: TripsUIAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.common.analytics.TripsUIAnalyticsKt$TrackImpression$2$1", m123675f = "TripsUIAnalytics.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qt2.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f251677d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f251678e;

        /* renamed from: f */
        public final /* synthetic */ ClientSideImpressionEventAnalytics f251679f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f251678e = interfaceC74590v;
            this.f251679f = clientSideImpressionEventAnalytics;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f251678e, this.f251679f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f251677d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84037a.m264406c(this.f251678e, this.f251679f, null, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f5  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m196321b(@org.jetbrains.annotations.NotNull final ke.ClientSideImpressionEventAnalytics r11, java.lang.String r12, tz2.InterfaceC74590v r13, androidx.compose.runtime.InterfaceC3048a r14, final int r15, final int r16) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qt2.C63078c.m196321b(ke.n, java.lang.String, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m196322c(ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, String str, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m196321b(clientSideImpressionEventAnalytics, str, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final String m196323d() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt___ArraysKt.m123255f0(stackTrace, 3);
        if (stackTraceElement != null) {
            return stackTraceElement.getMethodName();
        }
        return null;
    }
}
