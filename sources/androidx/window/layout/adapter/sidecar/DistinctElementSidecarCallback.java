package androidx.window.layout.adapter.sidecar;

import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.Map;
import java.util.WeakHashMap;
import p468o8.C57119a;

/* loaded from: classes12.dex */
public class DistinctElementSidecarCallback implements SidecarInterface.SidecarCallback {

    /* renamed from: b */
    public SidecarDeviceState f26749b;

    /* renamed from: d */
    public final C57119a f26751d;

    /* renamed from: e */
    public final SidecarInterface.SidecarCallback f26752e;

    /* renamed from: a */
    public final Object f26748a = new Object();

    /* renamed from: c */
    public final Map<IBinder, SidecarWindowLayoutInfo> f26750c = new WeakHashMap();

    public DistinctElementSidecarCallback(@NonNull C57119a c57119a, @NonNull SidecarInterface.SidecarCallback sidecarCallback) {
        this.f26751d = c57119a;
        this.f26752e = sidecarCallback;
    }

    public void onDeviceStateChanged(@NonNull SidecarDeviceState sidecarDeviceState) {
        if (sidecarDeviceState == null) {
            return;
        }
        synchronized (this.f26748a) {
            try {
                if (this.f26751d.m178029a(this.f26749b, sidecarDeviceState)) {
                    return;
                }
                this.f26749b = sidecarDeviceState;
                this.f26752e.onDeviceStateChanged(sidecarDeviceState);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public void onWindowLayoutChanged(@NonNull IBinder iBinder, @NonNull SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
        synchronized (this.f26748a) {
            try {
                if (this.f26751d.m178032d(this.f26750c.get(iBinder), sidecarWindowLayoutInfo)) {
                    return;
                }
                this.f26750c.put(iBinder, sidecarWindowLayoutInfo);
                this.f26752e.onWindowLayoutChanged(iBinder, sidecarWindowLayoutInfo);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
