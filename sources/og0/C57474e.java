package og0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: DDExecutionTimer.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u000bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Log0/e;", "Log0/f;", "", "track", "Log0/d;", "benchmarkSdkUploads", "<init>", "(Ljava/lang/String;Log0/d;)V", "T", "Lkotlin/Function0;", "action", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "latencySeconds", "", "b", "(DLjava/lang/String;)V", "Ljava/lang/String;", "Log0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-internal_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: og0.e */
/* loaded from: classes17.dex */
public final class C57474e implements InterfaceC57475f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String track;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC57473d benchmarkSdkUploads;

    /* compiled from: DDExecutionTimer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0006\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Double;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: og0.e$b */
    public static final class b extends Lambda implements Function0<Double> {

        /* renamed from: d */
        public final /* synthetic */ double f228412d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(double d14) {
            super(0);
            this.f228412d = d14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Double invoke() {
            return Double.valueOf(this.f228412d);
        }
    }

    public C57474e(@NotNull String track, @NotNull InterfaceC57473d benchmarkSdkUploads) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(benchmarkSdkUploads, "benchmarkSdkUploads");
        this.track = track;
        this.benchmarkSdkUploads = benchmarkSdkUploads;
    }

    @Override // og0.InterfaceC57475f
    /* renamed from: a */
    public <T> T mo179542a(@NotNull Function0<? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (this.track.length() == 0) {
            return action.invoke();
        }
        long jNanoTime = System.nanoTime();
        T tInvoke = action.invoke();
        m179543b((System.nanoTime() - jNanoTime) / 1.0E9d, this.track);
        return tInvoke;
    }

    /* renamed from: b */
    public final void m179543b(double latencySeconds, String track) {
        this.benchmarkSdkUploads.mo179541a("dd-sdk-android").mo179540b("android.benchmark.response_latency", C41076s.m123584f(TuplesKt.m122991a("track", track)), new b(latencySeconds));
    }

    public /* synthetic */ C57474e(String str, InterfaceC57473d interfaceC57473d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? C57476g.f228413a.m179546b() : interfaceC57473d);
    }
}
