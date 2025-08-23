package com.expedia.bookings.utils;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.AbstractC78335e;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: EventLogListener.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/utils/EventLogListener;", "", "Lvt3/e;", "Lcom/expedia/bookings/utils/AppEvent;", "loggerSubject", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lvt3/e;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class EventLogListener {
    public static final int $stable = 0;

    public EventLogListener(@NotNull AbstractC78335e<AppEvent> loggerSubject, @NotNull final SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(loggerSubject, "loggerSubject");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        loggerSubject.subscribe(new InterfaceC80856x<AppEvent>() { // from class: com.expedia.bookings.utils.EventLogListener.1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c d14) {
                Intrinsics.checkNotNullParameter(d14, "d");
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(AppEvent appEvent) {
                Intrinsics.checkNotNullParameter(appEvent, "appEvent");
                systemEventLogger.log(appEvent.getEvent(), appEvent.getData(), null);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        });
    }
}
