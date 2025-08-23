package com.google.firebase.perf.session;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import cp3.EnumC20431d;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import qo3.AbstractC62836b;
import qo3.C62835a;
import yo3.InterfaceC85863a;

@Keep
/* loaded from: classes10.dex */
public class SessionManager extends AbstractC62836b {

    @SuppressLint({"StaticFieldLeak"})
    private static final SessionManager instance = new SessionManager();
    private final C62835a appStateMonitor;
    private final Set<WeakReference<InterfaceC85863a>> clients;
    private final GaugeManager gaugeManager;
    private PerfSession perfSession;
    private Future syncInitFuture;

    private SessionManager() {
        this(GaugeManager.getInstance(), PerfSession.m53698c(UUID.randomUUID().toString()), C62835a.m195689b());
    }

    /* renamed from: b */
    public static /* synthetic */ void m53709b(SessionManager sessionManager, Context context, PerfSession perfSession) {
        sessionManager.gaugeManager.initializeGaugeMetadataManager(context);
        if (perfSession.m53702e()) {
            sessionManager.gaugeManager.logGaugeMetadata(perfSession.m53705h(), EnumC20431d.FOREGROUND);
        }
    }

    public static SessionManager getInstance() {
        return instance;
    }

    private void logGaugeMetadataIfCollectionEnabled(EnumC20431d enumC20431d) {
        if (this.perfSession.m53702e()) {
            this.gaugeManager.logGaugeMetadata(this.perfSession.m53705h(), enumC20431d);
        }
    }

    private void startOrStopCollectingGauges(EnumC20431d enumC20431d) {
        if (this.perfSession.m53702e()) {
            this.gaugeManager.startCollectingGauges(this.perfSession, enumC20431d);
        } else {
            this.gaugeManager.stopCollectingGauges();
        }
    }

    public Future getSyncInitFuture() {
        return this.syncInitFuture;
    }

    public void initializeGaugeCollection() {
        EnumC20431d enumC20431d = EnumC20431d.FOREGROUND;
        logGaugeMetadataIfCollectionEnabled(enumC20431d);
        startOrStopCollectingGauges(enumC20431d);
    }

    @Override // qo3.AbstractC62836b, qo3.C62835a.b
    public void onUpdateAppState(EnumC20431d enumC20431d) {
        super.onUpdateAppState(enumC20431d);
        if (this.appStateMonitor.m195695f()) {
            return;
        }
        if (enumC20431d == EnumC20431d.FOREGROUND) {
            updatePerfSession(PerfSession.m53698c(UUID.randomUUID().toString()));
        } else if (this.perfSession.m53703f()) {
            updatePerfSession(PerfSession.m53698c(UUID.randomUUID().toString()));
        } else {
            startOrStopCollectingGauges(enumC20431d);
        }
    }

    public final PerfSession perfSession() {
        return this.perfSession;
    }

    public void registerForSessionUpdates(WeakReference<InterfaceC85863a> weakReference) {
        synchronized (this.clients) {
            this.clients.add(weakReference);
        }
    }

    public void setApplicationContext(final Context context) {
        final PerfSession perfSession = this.perfSession;
        this.syncInitFuture = Executors.newSingleThreadExecutor().submit(new Runnable() { // from class: yo3.b
            @Override // java.lang.Runnable
            public final void run() {
                SessionManager.m53709b(this.f354105d, context, perfSession);
            }
        });
    }

    public void setPerfSession(PerfSession perfSession) {
        this.perfSession = perfSession;
    }

    public void stopGaugeCollectionIfSessionRunningTooLong() {
        if (this.perfSession.m53703f()) {
            this.gaugeManager.stopCollectingGauges();
        }
    }

    public void unregisterForSessionUpdates(WeakReference<InterfaceC85863a> weakReference) {
        synchronized (this.clients) {
            this.clients.remove(weakReference);
        }
    }

    public void updatePerfSession(PerfSession perfSession) {
        if (perfSession.m53705h() == this.perfSession.m53705h()) {
            return;
        }
        this.perfSession = perfSession;
        synchronized (this.clients) {
            try {
                Iterator<WeakReference<InterfaceC85863a>> it = this.clients.iterator();
                while (it.hasNext()) {
                    InterfaceC85863a interfaceC85863a = it.next().get();
                    if (interfaceC85863a != null) {
                        interfaceC85863a.mo53668a(perfSession);
                    } else {
                        it.remove();
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        logGaugeMetadataIfCollectionEnabled(this.appStateMonitor.m195692a());
        startOrStopCollectingGauges(this.appStateMonitor.m195692a());
    }

    public SessionManager(GaugeManager gaugeManager, PerfSession perfSession, C62835a c62835a) {
        this.clients = new HashSet();
        this.gaugeManager = gaugeManager;
        this.perfSession = perfSession;
        this.appStateMonitor = c62835a;
        registerForAppState();
    }
}
