package dh0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Time.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"", "Ldh0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: dh0.e */
/* loaded from: classes17.dex */
public final class C21819e {
    @NotNull
    /* renamed from: a */
    public static final Time m64084a(long j14) {
        Time time = new Time(0L, 0L, 3, null);
        return new Time(j14, TimeUnit.MILLISECONDS.toNanos(j14 - time.getTimestamp()) + time.getNanoTime());
    }
}
