package lf3;

import com.expedia.bookings.growth.p077vm.ScreenshotDetectorImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserInActivityConfig.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Llf3/s;", "", "", "hasInactivityTimer", "", "controlButtonInactivityTime", "<init>", "(ZJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "J", "()J", "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lf3.s, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class UserInActivityConfig {

    /* renamed from: c */
    public static final int f175770c = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean hasInactivityTimer;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long controlButtonInactivityTime;

    public UserInActivityConfig() {
        this(false, 0L, 3, null);
    }

    /* renamed from: a, reason: from getter */
    public final long getControlButtonInactivityTime() {
        return this.controlButtonInactivityTime;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getHasInactivityTimer() {
        return this.hasInactivityTimer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInActivityConfig)) {
            return false;
        }
        UserInActivityConfig userInActivityConfig = (UserInActivityConfig) other;
        return this.hasInactivityTimer == userInActivityConfig.hasInactivityTimer && this.controlButtonInactivityTime == userInActivityConfig.controlButtonInactivityTime;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.hasInactivityTimer) * 31) + Long.hashCode(this.controlButtonInactivityTime);
    }

    @NotNull
    public String toString() {
        return "UserInActivityConfig(hasInactivityTimer=" + this.hasInactivityTimer + ", controlButtonInactivityTime=" + this.controlButtonInactivityTime + ")";
    }

    public UserInActivityConfig(boolean z14, long j14) {
        this.hasInactivityTimer = z14;
        this.controlButtonInactivityTime = j14;
    }

    public /* synthetic */ UserInActivityConfig(boolean z14, long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? ScreenshotDetectorImpl.WAIT_TIME_TO_DETECT_SCREENSHOT_AGAIN : j14);
    }
}
