package com.google.android.play.core.appupdate.internal;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.internal.j */
/* loaded from: classes10.dex */
public abstract class AbstractBinderC19139j extends BinderC19136g implements InterfaceC19140k {
    /* renamed from: T */
    public static InterfaceC19140k m52174T(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC19140k ? (InterfaceC19140k) iInterfaceQueryLocalInterface : new C19138i(iBinder);
    }
}
