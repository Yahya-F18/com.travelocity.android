package vq3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultParam.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0006\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0015"}, m122960d2 = {"Lvq3/d;", "", "<init>", "()V", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "d", "()Ljava/util/List;", "NTP_HOSTS", "", "b", "J", "()J", "CACHE_EXPIRATION_MS", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "MIN_WAIT_TIME_BETWEEN_SYNC_MS", "e", "TIMEOUT_MS", "MAX_NTP_RESPONSE_TIME_MS", "kronos-java"}, m122961k = 1, m122962mv = {1, 4, 0})
/* renamed from: vq3.d */
/* loaded from: classes11.dex */
public final class C78254d {

    /* renamed from: b, reason: from kotlin metadata */
    public static final long CACHE_EXPIRATION_MS;

    /* renamed from: c, reason: from kotlin metadata */
    public static final long MIN_WAIT_TIME_BETWEEN_SYNC_MS;

    /* renamed from: d, reason: from kotlin metadata */
    public static final long TIMEOUT_MS;

    /* renamed from: e, reason: from kotlin metadata */
    public static final long MAX_NTP_RESPONSE_TIME_MS;

    /* renamed from: f */
    public static final C78254d f320560f = new C78254d();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final List<String> NTP_HOSTS = C41063f.m123530q("0.pool.ntp.org", "1.pool.ntp.org", "2.pool.ntp.org", "3.pool.ntp.org");

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        CACHE_EXPIRATION_MS = timeUnit.toMillis(1L);
        MIN_WAIT_TIME_BETWEEN_SYNC_MS = timeUnit.toMillis(1L);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        TIMEOUT_MS = timeUnit2.toMillis(6L);
        MAX_NTP_RESPONSE_TIME_MS = timeUnit2.toMillis(5L);
    }

    /* renamed from: a */
    public final long m245805a() {
        return CACHE_EXPIRATION_MS;
    }

    /* renamed from: b */
    public final long m245806b() {
        return MAX_NTP_RESPONSE_TIME_MS;
    }

    /* renamed from: c */
    public final long m245807c() {
        return MIN_WAIT_TIME_BETWEEN_SYNC_MS;
    }

    @NotNull
    /* renamed from: d */
    public final List<String> m245808d() {
        return NTP_HOSTS;
    }

    /* renamed from: e */
    public final long m245809e() {
        return TIMEOUT_MS;
    }
}
