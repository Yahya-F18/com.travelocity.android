package rf0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import og0.C57476g;
import og0.InterfaceC57473d;
import org.jetbrains.annotations.NotNull;

/* compiled from: BenchmarkUploads.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\u000fB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrf0/c;", "", "Log0/d;", "benchmarkSdkUploads", "<init>", "(Log0/d;)V", "", "featureName", "", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;J)V", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)V", "metricName", "e", "(Ljava/lang/String;Ljava/lang/String;J)V", "Log0/d;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: rf0.c */
/* loaded from: classes17.dex */
public final class C65343c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC57473d benchmarkSdkUploads;

    public C65343c(@NotNull InterfaceC57473d benchmarkSdkUploads) {
        Intrinsics.checkNotNullParameter(benchmarkSdkUploads, "benchmarkSdkUploads");
        this.benchmarkSdkUploads = benchmarkSdkUploads;
    }

    /* renamed from: a */
    public final void m204457a(@NotNull String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        m204461e(featureName, "android.benchmark.upload_count", 1L);
    }

    /* renamed from: b */
    public final void m204458b(@NotNull String featureName, long value) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        m204461e(featureName, "android.benchmark.bytes_deleted", value);
    }

    /* renamed from: c */
    public final void m204459c(@NotNull String featureName, long value) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        m204461e(featureName, "android.benchmark.bytes_uploaded", value);
    }

    /* renamed from: d */
    public final void m204460d(@NotNull String featureName, long value) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        m204461e(featureName, "android.benchmark.bytes_written", value);
    }

    /* renamed from: e */
    public final void m204461e(String featureName, String metricName, long value) {
        this.benchmarkSdkUploads.mo179541a("dd-sdk-android").mo179539a(metricName).mo179538a(value, C41076s.m123584f(TuplesKt.m122991a("track", featureName)));
    }

    public /* synthetic */ C65343c(InterfaceC57473d interfaceC57473d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C57476g.f228413a.m179546b() : interfaceC57473d);
    }
}
