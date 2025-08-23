package of0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import if0.InterfaceC34193h;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nf0.DataUploadConfiguration;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultUploadSchedulerStrategy.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Lof0/e;", "Lif0/h;", "Lnf0/a;", "uploadConfiguration", "<init>", "(Lnf0/a;)V", "", "featureName", "", "uploadAttempts", "lastStatusCode", "", "throwable", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Throwable;)J", "previousDelay", "b", "(JLjava/lang/Throwable;)J", "Lnf0/a;", "getUploadConfiguration$dd_sdk_android_core_release", "()Lnf0/a;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "currentDelays", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: of0.e */
/* loaded from: classes17.dex */
public final class C57455e implements InterfaceC34193h {

    /* renamed from: d */
    public static final long f228327d = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final DataUploadConfiguration uploadConfiguration;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, Long> currentDelays;

    public C57455e(@NotNull DataUploadConfiguration uploadConfiguration) {
        Intrinsics.checkNotNullParameter(uploadConfiguration, "uploadConfiguration");
        this.uploadConfiguration = uploadConfiguration;
        this.currentDelays = new ConcurrentHashMap<>();
    }

    @Override // if0.InterfaceC34193h
    /* renamed from: a */
    public long mo101898a(@NotNull String featureName, int uploadAttempts, Integer lastStatusCode, Throwable throwable) {
        long jM179484b;
        Long lPutIfAbsent;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        ConcurrentHashMap<String, Long> concurrentHashMap = this.currentDelays;
        Long lValueOf = concurrentHashMap.get(featureName);
        if (lValueOf == null && (lPutIfAbsent = concurrentHashMap.putIfAbsent(featureName, (lValueOf = Long.valueOf(this.uploadConfiguration.getDefaultDelayMs())))) != null) {
            lValueOf = lPutIfAbsent;
        }
        Long previousDelay = lValueOf;
        if (uploadAttempts <= 0 || throwable != null || lastStatusCode == null || lastStatusCode.intValue() != 202) {
            Intrinsics.checkNotNullExpressionValue(previousDelay, "previousDelay");
            jM179484b = m179484b(previousDelay.longValue(), throwable);
        } else {
            jM179484b = this.uploadConfiguration.getMinDelayMs();
        }
        this.currentDelays.put(featureName, Long.valueOf(jM179484b));
        return jM179484b;
    }

    /* renamed from: b */
    public final long m179484b(long previousDelay, Throwable throwable) {
        return throwable instanceof IOException ? f228327d : Math.min(this.uploadConfiguration.getMaxDelayMs(), C38171b.m114356e(previousDelay * 1.1d));
    }
}
