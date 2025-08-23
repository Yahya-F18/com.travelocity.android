package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
/* loaded from: classes10.dex */
public interface IGmsCallbacks extends IInterface {
    void onPostInitComplete(int i14, @NonNull IBinder iBinder, @NonNull Bundle bundle) throws RemoteException;

    void zzb(int i14, @NonNull Bundle bundle) throws RemoteException;

    void zzc(int i14, IBinder iBinder, zzk zzkVar) throws RemoteException;
}
