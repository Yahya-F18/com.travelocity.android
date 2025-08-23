package com.expedia.android.maps.common;

import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4110l0;
import androidx.view.InterfaceC4147w;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGMapLogger;
import com.expedia.android.maps.logger.LogEventsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapObserver.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/android/maps/common/MapObserver;", "Landroidx/lifecycle/w;", "Lcom/expedia/android/maps/common/EGMapProviderLifecycle;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/expedia/android/maps/api/EGMapLogger;", "egMapLogger", "<init>", "(Lcom/expedia/android/maps/common/EGMapProviderLifecycle;Lcom/expedia/android/maps/api/EGMapLogger;)V", "", "onCreate", "()V", "onStart", "onResume", "onPause", "onStop", "onDestroy", "Lcom/expedia/android/maps/common/EGMapProviderLifecycle;", "Lcom/expedia/android/maps/api/EGMapLogger;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MapObserver implements InterfaceC4147w {
    public static final int $stable = 0;
    private final EGMapLogger egMapLogger;

    @NotNull
    private final EGMapProviderLifecycle listener;

    public MapObserver(@NotNull EGMapProviderLifecycle listener, EGMapLogger eGMapLogger) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        this.egMapLogger = eGMapLogger;
    }

    @InterfaceC4110l0(AbstractC4126q.a.ON_CREATE)
    public final void onCreate() {
        try {
            EGMapLogger eGMapLogger = this.egMapLogger;
            if (eGMapLogger != null) {
                LogEventsKt.mapObserverOnCreate(eGMapLogger);
            }
            this.listener.onCreate();
        } catch (Exception e14) {
            EGMapLogger eGMapLogger2 = this.egMapLogger;
            if (eGMapLogger2 != null) {
                String message = e14.getMessage();
                if (message == null) {
                    message = "";
                }
                LogEventsKt.mapObserverOnError(eGMapLogger2, "On Create", message);
            }
        }
    }

    @InterfaceC4110l0(AbstractC4126q.a.ON_DESTROY)
    public final void onDestroy() {
        try {
            EGMapLogger eGMapLogger = this.egMapLogger;
            if (eGMapLogger != null) {
                LogEventsKt.mapObserverOnDestroy(eGMapLogger);
            }
            this.listener.onDestroy();
        } catch (Exception e14) {
            EGMapLogger eGMapLogger2 = this.egMapLogger;
            if (eGMapLogger2 != null) {
                String message = e14.getMessage();
                if (message == null) {
                    message = "";
                }
                LogEventsKt.mapObserverOnError(eGMapLogger2, "On Destroy", message);
            }
        }
    }

    @InterfaceC4110l0(AbstractC4126q.a.ON_PAUSE)
    public final void onPause() {
        try {
            EGMapLogger eGMapLogger = this.egMapLogger;
            if (eGMapLogger != null) {
                LogEventsKt.mapObserverOnPause(eGMapLogger);
            }
            this.listener.onPause();
        } catch (Exception e14) {
            EGMapLogger eGMapLogger2 = this.egMapLogger;
            if (eGMapLogger2 != null) {
                String message = e14.getMessage();
                if (message == null) {
                    message = "";
                }
                LogEventsKt.mapObserverOnError(eGMapLogger2, "On Pause", message);
            }
        }
    }

    @InterfaceC4110l0(AbstractC4126q.a.ON_RESUME)
    public final void onResume() {
        try {
            EGMapLogger eGMapLogger = this.egMapLogger;
            if (eGMapLogger != null) {
                LogEventsKt.mapObserverOnResume(eGMapLogger);
            }
            this.listener.onResume();
        } catch (Exception e14) {
            EGMapLogger eGMapLogger2 = this.egMapLogger;
            if (eGMapLogger2 != null) {
                String message = e14.getMessage();
                if (message == null) {
                    message = "";
                }
                LogEventsKt.mapObserverOnError(eGMapLogger2, "On Resume", message);
            }
        }
    }

    @InterfaceC4110l0(AbstractC4126q.a.ON_START)
    public final void onStart() {
        try {
            EGMapLogger eGMapLogger = this.egMapLogger;
            if (eGMapLogger != null) {
                LogEventsKt.mapObserverOnStart(eGMapLogger);
            }
            this.listener.onStart();
        } catch (Exception e14) {
            EGMapLogger eGMapLogger2 = this.egMapLogger;
            if (eGMapLogger2 != null) {
                String message = e14.getMessage();
                if (message == null) {
                    message = "";
                }
                LogEventsKt.mapObserverOnError(eGMapLogger2, "On Start", message);
            }
        }
    }

    @InterfaceC4110l0(AbstractC4126q.a.ON_STOP)
    public final void onStop() {
        try {
            EGMapLogger eGMapLogger = this.egMapLogger;
            if (eGMapLogger != null) {
                LogEventsKt.mapObserverOnStop(eGMapLogger);
            }
            this.listener.onStop();
        } catch (Exception e14) {
            EGMapLogger eGMapLogger2 = this.egMapLogger;
            if (eGMapLogger2 != null) {
                String message = e14.getMessage();
                if (message == null) {
                    message = "";
                }
                LogEventsKt.mapObserverOnError(eGMapLogger2, "On Stop", message);
            }
        }
    }
}
