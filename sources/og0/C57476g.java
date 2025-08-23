package og0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GlobalBenchmark.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Log0/g;", "", "<init>", "()V", "Log0/d;", "b", "()Log0/d;", "", "track", "Log0/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Log0/f;", "Log0/c;", "Log0/c;", "benchmarkProfiler", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Log0/d;", "benchmarkSdkUploads", "dd-sdk-android-internal_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: og0.g */
/* loaded from: classes17.dex */
public final class C57476g {

    /* renamed from: a */
    @NotNull
    public static final C57476g f228413a = new C57476g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static InterfaceC57472c benchmarkProfiler = new C57479j();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static InterfaceC57473d benchmarkSdkUploads = new C57480k();

    @NotNull
    /* renamed from: a */
    public final InterfaceC57475f m179545a(@NotNull String track) {
        Intrinsics.checkNotNullParameter(track, "track");
        return benchmarkSdkUploads instanceof C57480k ? new C57481l() : new C57474e(track, null, 2, null);
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC57473d m179546b() {
        return benchmarkSdkUploads;
    }
}
