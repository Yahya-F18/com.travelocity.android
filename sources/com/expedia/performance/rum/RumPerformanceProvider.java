package com.expedia.performance.rum;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.performance.rum.utils.RumPerformanceTrackerConstants;
import com.expedia.performance.rum.utils.RumPerformanceTrackerWarnLoggerEvent;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tj0.EnumC72668w;
import tj0.InterfaceC72636a0;
import tj0.InterfaceC72669x;

/* compiled from: RumPerformanceProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JK\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/performance/rum/RumPerformanceProvider;", "Ltj0/a0;", "Lcom/expedia/performance/rum/RumPerformanceTrackerProvider;", "rumPerformanceTrackerProvider", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lcom/expedia/performance/rum/RumPerformanceTrackerProvider;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "Ltj0/w;", "event", "", "pageName", "", "", "eventContext", C20314k.a.f69536h, "", "trackEvent", "(Ltj0/w;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "Lcom/expedia/performance/rum/RumPerformanceTrackerProvider;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RumPerformanceProvider implements InterfaceC72636a0 {

    @NotNull
    private final RumPerformanceTrackerProvider rumPerformanceTrackerProvider;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    public RumPerformanceProvider(@NotNull RumPerformanceTrackerProvider rumPerformanceTrackerProvider, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(rumPerformanceTrackerProvider, "rumPerformanceTrackerProvider");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.rumPerformanceTrackerProvider = rumPerformanceTrackerProvider;
        this.systemEventLogger = systemEventLogger;
    }

    @Override // tj0.InterfaceC72636a0
    @Deprecated
    public void trackEvent(@NotNull EnumC72668w event, @NotNull String pageName, @NotNull Map<String, ? extends Object> eventContext, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(eventContext, "eventContext");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        InterfaceC72669x interfaceC72669xCreateEvent = RumPerformanceEventFactory.INSTANCE.createEvent(event, pageName, eventContext, attributes);
        if (interfaceC72669xCreateEvent != null) {
            this.rumPerformanceTrackerProvider.trackEvent(interfaceC72669xCreateEvent);
            return;
        }
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, RumPerformanceTrackerWarnLoggerEvent.INSTANCE, C41077t.m123594n(TuplesKt.m122991a(RumPerformanceTrackerConstants.VIEW_NAME, pageName), TuplesKt.m122991a("Message", "[RumPerformanceTracker]: Failed to create event with type '" + event + "', eventContext '" + eventContext + "' and attributes '" + attributes + "'")), null, 4, null);
    }
}
