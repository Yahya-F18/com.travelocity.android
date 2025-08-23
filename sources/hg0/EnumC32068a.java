package hg0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;

/* compiled from: MethodCallSamplingRate.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0007\n\u0002\b\u000e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lhg0/a;", "", "", "rate", "<init>", "(Ljava/lang/String;IF)V", "d", "F", "b", "()F", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: hg0.a */
/* loaded from: classes17.dex */
public enum EnumC32068a {
    ALL(100.0f),
    HIGH(10.0f),
    MEDIUM(1.0f),
    LOW(0.1f),
    REDUCED(0.01f),
    RARE(0.001f);


    /* renamed from: d, reason: from kotlin metadata */
    public final float rate;

    EnumC32068a(float f14) {
        this.rate = f14;
    }

    /* renamed from: b, reason: from getter */
    public final float getRate() {
        return this.rate;
    }
}
