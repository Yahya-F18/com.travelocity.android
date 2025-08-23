package rs2;

import a30.SponsoredContentVideoAnalytics;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import ts2.AbstractC74123a;

/* compiled from: VideoPlayerListener.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001JH\u0010\r\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lrs2/n;", "", "La30/i$l;", "videoCompleteAnalytics", "", "videoLoopCompletedCount", "Lkotlin/Function1;", "Lts2/a;", "Lkotlin/ParameterName;", "name", "playerEvents", "", "playerEventsCallback", PhoneLaunchActivity.TAG, "(La30/i$l;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rs2.n */
/* loaded from: classes2.dex */
public interface InterfaceC65939n {

    /* compiled from: VideoPlayerListener.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rs2.n$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m206968a(InterfaceC65939n interfaceC65939n, SponsoredContentVideoAnalytics.VideoCompleteAnalytics videoCompleteAnalytics, Integer num, Function1 function1, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onVideoCompleteViewEvent");
            }
            if ((i14 & 2) != 0) {
                num = 0;
            }
            interfaceC65939n.mo206949f(videoCompleteAnalytics, num, function1);
        }
    }

    /* renamed from: f */
    void mo206949f(SponsoredContentVideoAnalytics.VideoCompleteAnalytics videoCompleteAnalytics, Integer videoLoopCompletedCount, @NotNull Function1<? super AbstractC74123a, Unit> playerEventsCallback);
}
