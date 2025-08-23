package com.expedia.bookings.hmac;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.DateTimeSource;
import java.net.InetAddress;
import java.net.SocketException;
import java.time.Instant;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import yw3.C86322a;

/* compiled from: NTPDateTimeSource.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b!\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010#R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010,\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/hmac/NTPDateTimeSource;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lcom/expedia/bookings/hmac/NTPUDPClientFactory;", "clientFactory", "deviceDateTimeSource", "Lmr3/a;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "eventLogger", "<init>", "(Lcom/expedia/bookings/hmac/NTPUDPClientFactory;Lcom/expedia/bookings/utils/DateTimeSource;Lmr3/a;)V", "Lyw3/a;", "client", "", "server", "", "getNTPTime", "(Lyw3/a;Ljava/lang/String;)J", "offset", "getTrueTimeByOffset", "(J)J", "Lorg/joda/time/DateTimeZone;", "zone", "Lorg/joda/time/DateTime;", "now", "(Lorg/joda/time/DateTimeZone;)Lorg/joda/time/DateTime;", "()Lorg/joda/time/DateTime;", "Ljava/time/Instant;", "instant", "()Ljava/time/Instant;", "dateTime", "", "isInThePast", "(Lorg/joda/time/DateTime;)Z", "isInTheFuture", "Lcom/expedia/bookings/hmac/NTPUDPClientFactory;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lmr3/a;", "", "timeServers", "Ljava/util/List;", "timeOffset$delegate", "Lkotlin/Lazy;", "getTimeOffset", "()J", "timeOffset", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NTPDateTimeSource implements DateTimeSource {

    @NotNull
    private final NTPUDPClientFactory clientFactory;

    @NotNull
    private final DateTimeSource deviceDateTimeSource;

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> eventLogger;

    /* renamed from: timeOffset$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy timeOffset;

    @NotNull
    private final List<String> timeServers;

    public NTPDateTimeSource(@NotNull NTPUDPClientFactory clientFactory, @NotNull DateTimeSource deviceDateTimeSource, @NotNull InterfaceC53109a<SystemEventLogger> eventLogger) {
        Intrinsics.checkNotNullParameter(clientFactory, "clientFactory");
        Intrinsics.checkNotNullParameter(deviceDateTimeSource, "deviceDateTimeSource");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        this.clientFactory = clientFactory;
        this.deviceDateTimeSource = deviceDateTimeSource;
        this.eventLogger = eventLogger;
        this.timeServers = C41063f.m123530q("time.nist.gov", "time-a-g.nist.gov", "time-b-g.nist.gov", "time-c-g.nist.gov", "time-d-g.nist.gov");
        this.timeOffset = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.hmac.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(NTPDateTimeSource.timeOffset_delegate$lambda$0(this.f48421d));
            }
        });
    }

    private final long getNTPTime(C86322a client, String server) {
        return client.m270921e(InetAddress.getByName(server)).m270950b().mo270930f().m270959p();
    }

    private final long getTimeOffset() {
        return ((Number) this.timeOffset.getValue()).longValue();
    }

    private final long getTrueTimeByOffset(long offset) {
        return this.deviceDateTimeSource.now().getMillis() + offset;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long timeOffset_delegate$lambda$0(NTPDateTimeSource nTPDateTimeSource) {
        C86322a c86322aCreateClient = nTPDateTimeSource.clientFactory.createClient();
        long nTPTime = 0;
        try {
            try {
                long millis = nTPDateTimeSource.deviceDateTimeSource.now().getMillis();
                c86322aCreateClient.m265299c();
                for (String str : nTPDateTimeSource.timeServers) {
                    try {
                        nTPTime = nTPDateTimeSource.getNTPTime(c86322aCreateClient, str) - nTPDateTimeSource.deviceDateTimeSource.now().getMillis();
                        SystemEventLogger.DefaultImpls.log$default(nTPDateTimeSource.eventLogger.get(), new NTPResolvedOffset(), C41077t.m123594n(TuplesKt.m122991a("offset", String.valueOf(nTPTime)), TuplesKt.m122991a("timeToResolve", String.valueOf(nTPDateTimeSource.deviceDateTimeSource.now().getMillis() - millis))), null, 4, null);
                        break;
                    } catch (Exception e14) {
                        nTPDateTimeSource.eventLogger.get().log(new NTPServerFailure(), C41076s.m123584f(TuplesKt.m122991a("server", str)), e14);
                    }
                }
            } catch (SocketException e15) {
                SystemEventLogger.DefaultImpls.log$default(nTPDateTimeSource.eventLogger.get(), new NTPSocketFailure(), null, e15, 2, null);
            }
            return nTPTime;
        } finally {
            c86322aCreateClient.m265297a();
        }
    }

    @Override // com.expedia.bookings.utils.DateTimeSource
    @NotNull
    public Instant instant() {
        Instant instantOfEpochMilli = Instant.ofEpochMilli(getTrueTimeByOffset(getTimeOffset()));
        Intrinsics.checkNotNullExpressionValue(instantOfEpochMilli, "ofEpochMilli(...)");
        return instantOfEpochMilli;
    }

    @Override // com.expedia.bookings.utils.DateTimeSource
    public boolean isInTheFuture(@NotNull DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return dateTime.isAfter(now());
    }

    @Override // com.expedia.bookings.utils.DateTimeSource
    public boolean isInThePast(@NotNull DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return dateTime.isBefore(now());
    }

    @Override // com.expedia.bookings.utils.DateTimeSource
    @NotNull
    public DateTime now(@NotNull DateTimeZone zone) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        return new DateTime(getTrueTimeByOffset(getTimeOffset()), zone);
    }

    @Override // com.expedia.bookings.utils.DateTimeSource
    @NotNull
    public DateTime now() {
        return new DateTime(getTrueTimeByOffset(getTimeOffset()), DateTimeZone.getDefault());
    }
}
