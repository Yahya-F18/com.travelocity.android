package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.IUiSettingsDelegate;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* compiled from: com.google.android.gms:play-services-maps@@18.2.0 */
/* loaded from: classes10.dex */
public final class UiSettings {
    private final IUiSettingsDelegate zza;

    public UiSettings(IUiSettingsDelegate iUiSettingsDelegate) {
        this.zza = iUiSettingsDelegate;
    }

    public boolean isCompassEnabled() {
        try {
            return this.zza.isCompassEnabled();
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public boolean isIndoorLevelPickerEnabled() {
        try {
            return this.zza.isIndoorLevelPickerEnabled();
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public boolean isMapToolbarEnabled() {
        try {
            return this.zza.isMapToolbarEnabled();
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public boolean isMyLocationButtonEnabled() {
        try {
            return this.zza.isMyLocationButtonEnabled();
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public boolean isRotateGesturesEnabled() {
        try {
            return this.zza.isRotateGesturesEnabled();
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public boolean isScrollGesturesEnabled() {
        try {
            return this.zza.isScrollGesturesEnabled();
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public boolean isScrollGesturesEnabledDuringRotateOrZoom() {
        try {
            return this.zza.isScrollGesturesEnabled();
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public boolean isTiltGesturesEnabled() {
        try {
            return this.zza.isTiltGesturesEnabled();
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public boolean isZoomControlsEnabled() {
        try {
            return this.zza.isZoomControlsEnabled();
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public boolean isZoomGesturesEnabled() {
        try {
            return this.zza.isZoomGesturesEnabled();
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public void setAllGesturesEnabled(boolean z14) {
        try {
            this.zza.setAllGesturesEnabled(z14);
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public void setCompassEnabled(boolean z14) {
        try {
            this.zza.setCompassEnabled(z14);
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public void setIndoorLevelPickerEnabled(boolean z14) {
        try {
            this.zza.setIndoorLevelPickerEnabled(z14);
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public void setMapToolbarEnabled(boolean z14) {
        try {
            this.zza.setMapToolbarEnabled(z14);
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public void setMyLocationButtonEnabled(boolean z14) {
        try {
            this.zza.setMyLocationButtonEnabled(z14);
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public void setRotateGesturesEnabled(boolean z14) {
        try {
            this.zza.setRotateGesturesEnabled(z14);
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public void setScrollGesturesEnabled(boolean z14) {
        try {
            this.zza.setScrollGesturesEnabled(z14);
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public void setScrollGesturesEnabledDuringRotateOrZoom(boolean z14) {
        try {
            this.zza.setScrollGesturesEnabledDuringRotateOrZoom(z14);
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public void setTiltGesturesEnabled(boolean z14) {
        try {
            this.zza.setTiltGesturesEnabled(z14);
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public void setZoomControlsEnabled(boolean z14) {
        try {
            this.zza.setZoomControlsEnabled(z14);
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }

    public void setZoomGesturesEnabled(boolean z14) {
        try {
            this.zza.setZoomGesturesEnabled(z14);
        } catch (RemoteException e14) {
            throw new RuntimeRemoteException(e14);
        }
    }
}
