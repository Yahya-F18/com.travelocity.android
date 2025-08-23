package com.p063eg.shareduicomponents.share.sheet.p067ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import rq2.InterfaceC65890q;
import ur3.C76318e;
import xr3.C83897f;

/* loaded from: classes2.dex */
public abstract class Hilt_TrackSelectionBroadcastReceiver extends BroadcastReceiver {
    private volatile boolean injected = false;
    private final Object injectedLock = new Object();

    public void inject(Context context) {
        if (this.injected) {
            return;
        }
        synchronized (this.injectedLock) {
            try {
                if (!this.injected) {
                    ((InterfaceC65890q) C76318e.m239065a(context)).injectTrackSelectionBroadcastReceiver((TrackSelectionBroadcastReceiver) C83897f.m264099a(this));
                    this.injected = true;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        inject(context);
    }
}
