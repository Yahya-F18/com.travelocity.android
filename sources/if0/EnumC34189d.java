package if0;

import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.bookings.growth.p077vm.ScreenshotDetectorImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;

/* compiled from: BatchSize.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\t\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lif0/d;", "", "", "windowDurationMs", "<init>", "(Ljava/lang/String;IJ)V", "d", "J", "b", "()J", "e", PhoneLaunchActivity.TAG, "g", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: if0.d */
/* loaded from: classes17.dex */
public enum EnumC34189d {
    SMALL(ScreenshotDetectorImpl.WAIT_TIME_TO_DETECT_SCREENSHOT_AGAIN),
    MEDIUM(ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY),
    LARGE(35000);


    /* renamed from: d, reason: from kotlin metadata */
    public final long windowDurationMs;

    EnumC34189d(long j14) {
        this.windowDurationMs = j14;
    }

    /* renamed from: b, reason: from getter */
    public final long getWindowDurationMs() {
        return this.windowDurationMs;
    }
}
