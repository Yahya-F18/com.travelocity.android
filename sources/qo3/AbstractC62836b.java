package qo3;

import androidx.annotation.NonNull;
import cp3.EnumC20431d;
import java.lang.ref.WeakReference;
import qo3.C62835a;

/* compiled from: AppStateUpdateHandler.java */
/* renamed from: qo3.b */
/* loaded from: classes10.dex */
public abstract class AbstractC62836b implements C62835a.b {
    private final WeakReference<C62835a.b> appStateCallback;
    private final C62835a appStateMonitor;
    private EnumC20431d currentAppState;
    private boolean isRegisteredForAppState;

    public AbstractC62836b() {
        this(C62835a.m195689b());
    }

    public EnumC20431d getAppState() {
        return this.currentAppState;
    }

    public WeakReference<C62835a.b> getAppStateCallback() {
        return this.appStateCallback;
    }

    public void incrementTsnsCount(int i14) {
        this.appStateMonitor.m195694e(i14);
    }

    @Override // qo3.C62835a.b
    public void onUpdateAppState(EnumC20431d enumC20431d) {
        EnumC20431d enumC20431d2 = this.currentAppState;
        EnumC20431d enumC20431d3 = EnumC20431d.APPLICATION_PROCESS_STATE_UNKNOWN;
        if (enumC20431d2 == enumC20431d3) {
            this.currentAppState = enumC20431d;
        } else {
            if (enumC20431d2 == enumC20431d || enumC20431d == enumC20431d3) {
                return;
            }
            this.currentAppState = EnumC20431d.FOREGROUND_BACKGROUND;
        }
    }

    public void registerForAppState() {
        if (this.isRegisteredForAppState) {
            return;
        }
        this.currentAppState = this.appStateMonitor.m195692a();
        this.appStateMonitor.m195699k(this.appStateCallback);
        this.isRegisteredForAppState = true;
    }

    public void unregisterForAppState() {
        if (this.isRegisteredForAppState) {
            this.appStateMonitor.m195704p(this.appStateCallback);
            this.isRegisteredForAppState = false;
        }
    }

    public AbstractC62836b(@NonNull C62835a c62835a) {
        this.isRegisteredForAppState = false;
        this.currentAppState = EnumC20431d.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.appStateMonitor = c62835a;
        this.appStateCallback = new WeakReference<>(this);
    }
}
