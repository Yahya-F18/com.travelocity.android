package com.expedia.bookings.log;

import com.expedia.bookings.androidcommon.startup.EntryPointTracker;
import com.expedia.bookings.androidcommon.utils.StartupTimeProvider;
import com.expedia.bookings.services.telemetry.ExternalTelemetryService;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LoggingActivityLifecycleCallbacks_Factory implements InterfaceC86007c<LoggingActivityLifecycleCallbacks> {
    private final InterfaceC83974a<CheckIfShouldLogFragmentLifeCycleUseCase> checkIfShouldLogFragmentLifeCycleUseCaseProvider;
    private final InterfaceC83974a<EntryPointTracker> entryPointTrackerProvider;
    private final InterfaceC83974a<LogStateUseCase> logStateUseCaseProvider;
    private final InterfaceC83974a<LoggingFragmentLifecycleCallbacks> loggingFragmentLifecycleCallbacksProvider;
    private final InterfaceC83974a<StartupTimeProvider> startupTimeProvider;
    private final InterfaceC83974a<ExternalTelemetryService> telemetryServiceProvider;

    public LoggingActivityLifecycleCallbacks_Factory(InterfaceC83974a<LogStateUseCase> interfaceC83974a, InterfaceC83974a<LoggingFragmentLifecycleCallbacks> interfaceC83974a2, InterfaceC83974a<CheckIfShouldLogFragmentLifeCycleUseCase> interfaceC83974a3, InterfaceC83974a<ExternalTelemetryService> interfaceC83974a4, InterfaceC83974a<StartupTimeProvider> interfaceC83974a5, InterfaceC83974a<EntryPointTracker> interfaceC83974a6) {
        this.logStateUseCaseProvider = interfaceC83974a;
        this.loggingFragmentLifecycleCallbacksProvider = interfaceC83974a2;
        this.checkIfShouldLogFragmentLifeCycleUseCaseProvider = interfaceC83974a3;
        this.telemetryServiceProvider = interfaceC83974a4;
        this.startupTimeProvider = interfaceC83974a5;
        this.entryPointTrackerProvider = interfaceC83974a6;
    }

    public static LoggingActivityLifecycleCallbacks_Factory create(InterfaceC83974a<LogStateUseCase> interfaceC83974a, InterfaceC83974a<LoggingFragmentLifecycleCallbacks> interfaceC83974a2, InterfaceC83974a<CheckIfShouldLogFragmentLifeCycleUseCase> interfaceC83974a3, InterfaceC83974a<ExternalTelemetryService> interfaceC83974a4, InterfaceC83974a<StartupTimeProvider> interfaceC83974a5, InterfaceC83974a<EntryPointTracker> interfaceC83974a6) {
        return new LoggingActivityLifecycleCallbacks_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static LoggingActivityLifecycleCallbacks newInstance(LogStateUseCase logStateUseCase, LoggingFragmentLifecycleCallbacks loggingFragmentLifecycleCallbacks, CheckIfShouldLogFragmentLifeCycleUseCase checkIfShouldLogFragmentLifeCycleUseCase, ExternalTelemetryService externalTelemetryService, StartupTimeProvider startupTimeProvider, EntryPointTracker entryPointTracker) {
        return new LoggingActivityLifecycleCallbacks(logStateUseCase, loggingFragmentLifecycleCallbacks, checkIfShouldLogFragmentLifeCycleUseCase, externalTelemetryService, startupTimeProvider, entryPointTracker);
    }

    @Override // xt3.InterfaceC83974a
    public LoggingActivityLifecycleCallbacks get() {
        return newInstance(this.logStateUseCaseProvider.get(), this.loggingFragmentLifecycleCallbacksProvider.get(), this.checkIfShouldLogFragmentLifeCycleUseCaseProvider.get(), this.telemetryServiceProvider.get(), this.startupTimeProvider.get(), this.entryPointTrackerProvider.get());
    }
}
