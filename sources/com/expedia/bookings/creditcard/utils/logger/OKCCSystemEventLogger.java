package com.expedia.bookings.creditcard.utils.logger;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.creditcard.wallet.common.logging.DigitalWalletSystemEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;

/* compiled from: OKCCSessionTokenLogger.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/utils/logger/OKCCSystemEventLogger;", "Lcom/expedia/bookings/creditcard/utils/logger/OKCCEventLogger;", "Lmr3/a;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lmr3/a;)V", "", GrowthMobileProviderImpl.MESSAGE, "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "", "logDigitalWalletError", "(Ljava/lang/String;Ljava/lang/Exception;)V", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "event", "", "data", "", "error", "log", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;Ljava/util/Map;Ljava/lang/Throwable;)V", "Lmr3/a;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OKCCSystemEventLogger implements OKCCEventLogger {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> systemEventLogger;

    public OKCCSystemEventLogger(@NotNull InterfaceC53109a<SystemEventLogger> systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.systemEventLogger = systemEventLogger;
    }

    @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger
    public void log(@NotNull SystemEvent event, @NotNull Map<String, String> data, Throwable error) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        this.systemEventLogger.get().log(event, data, error);
    }

    @Override // com.expedia.bookings.creditcard.utils.logger.OKCCEventLogger
    public void logDigitalWalletError(@NotNull String message, Exception e14) {
        Intrinsics.checkNotNullParameter(message, "message");
        log(DigitalWalletSystemEvent.INSTANCE, C41076s.m123584f(TuplesKt.m122991a("Digital Wallet error: ", message)), e14);
    }
}
