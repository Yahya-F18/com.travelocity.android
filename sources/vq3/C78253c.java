package vq3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq3.C80254b;
import xq3.C83604b;
import xq3.C83606d;
import xq3.C83607e;
import xq3.C83609g;
import xq3.C83611i;

/* compiled from: ClockFactory.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jc\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lvq3/c;", "", "<init>", "()V", "Lvq3/b;", "localClock", "Lvq3/h;", "syncResponseCache", "Lvq3/g;", "syncListener", "", "", "ntpHosts", "", "requestTimeoutMs", "minWaitTimeBetweenSyncMs", "cacheExpirationMs", "maxNtpResponseTimeMs", "Lvq3/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lvq3/b;Lvq3/h;Lvq3/g;Ljava/util/List;JJJJ)Lvq3/e;", "kronos-java"}, m122961k = 1, m122962mv = {1, 4, 0})
/* renamed from: vq3.c */
/* loaded from: classes11.dex */
public final class C78253c {

    /* renamed from: a */
    public static final C78253c f320554a = new C78253c();

    @JvmStatic
    @JvmOverloads
    @NotNull
    /* renamed from: a */
    public static final InterfaceC78255e m245804a(@NotNull InterfaceC78252b localClock, @NotNull InterfaceC78258h syncResponseCache, InterfaceC78257g syncListener, @NotNull List<String> ntpHosts, long requestTimeoutMs, long minWaitTimeBetweenSyncMs, long cacheExpirationMs, long maxNtpResponseTimeMs) {
        Intrinsics.checkNotNullParameter(localClock, "localClock");
        Intrinsics.checkNotNullParameter(syncResponseCache, "syncResponseCache");
        Intrinsics.checkNotNullParameter(ntpHosts, "ntpHosts");
        if (localClock instanceof InterfaceC78255e) {
            throw new IllegalArgumentException("Local clock should implement Clock instead of KronosClock");
        }
        return new C80254b(new C83611i(new C83607e(localClock, new C83606d(), new C83604b()), localClock, new C83609g(syncResponseCache, localClock), syncListener, ntpHosts, requestTimeoutMs, minWaitTimeBetweenSyncMs, cacheExpirationMs, maxNtpResponseTimeMs), localClock);
    }
}
