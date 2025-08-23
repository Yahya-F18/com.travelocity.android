package com.google.android.gms.internal.engage;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import dl3.C22426z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* loaded from: classes10.dex */
public final class zzo {
    private static final Map zza = new HashMap();
    private final Context zzb;
    private final zzd zzc;
    private boolean zzh;
    private final Intent zzi;
    private ServiceConnection zzm;
    private IInterface zzn;
    private final List zze = new ArrayList();
    private final Set zzf = new HashSet();
    private final Object zzg = new Object();
    private final IBinder.DeathRecipient zzk = new IBinder.DeathRecipient() { // from class: com.google.android.gms.internal.engage.zzf
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            zzo.zzj(this.zza);
        }
    };
    private final AtomicInteger zzl = new AtomicInteger(0);
    private final String zzd = "AppEngageService";
    private final WeakReference zzj = new WeakReference(null);

    public zzo(Context context, zzd zzdVar, String str, Intent intent, C22426z c22426z, zzj zzjVar) {
        this.zzb = context;
        this.zzc = zzdVar;
        this.zzi = intent;
    }

    public static /* synthetic */ void zzj(zzo zzoVar) {
        zzoVar.zzc.zzc("reportBinderDeath", new Object[0]);
        zzj zzjVar = (zzj) zzoVar.zzj.get();
        if (zzjVar != null) {
            zzoVar.zzc.zzc("calling onBinderDied", new Object[0]);
            zzjVar.zza();
        } else {
            zzoVar.zzc.zzc("%s : Binder has died.", zzoVar.zzd);
            Iterator it = zzoVar.zze.iterator();
            while (it.hasNext()) {
                ((zze) it.next()).zzc(zzoVar.zzv());
            }
            zzoVar.zze.clear();
        }
        synchronized (zzoVar.zzg) {
            zzoVar.zzw();
        }
    }

    public static /* synthetic */ void zzk(zzo zzoVar, TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (zzoVar.zzg) {
            zzoVar.zzf.remove(taskCompletionSource);
        }
    }

    public static /* bridge */ /* synthetic */ void zzo(final zzo zzoVar, final TaskCompletionSource taskCompletionSource) {
        zzoVar.zzf.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.gms.internal.engage.zzg
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                zzo.zzk(this.zza, taskCompletionSource, task);
            }
        });
    }

    public static /* bridge */ /* synthetic */ void zzq(zzo zzoVar, zze zzeVar) {
        if (zzoVar.zzn != null || zzoVar.zzh) {
            if (!zzoVar.zzh) {
                zzeVar.run();
                return;
            } else {
                zzoVar.zzc.zzc("Waiting to bind to the service.", new Object[0]);
                zzoVar.zze.add(zzeVar);
                return;
            }
        }
        zzoVar.zzc.zzc("Initiate binding to the service.", new Object[0]);
        zzoVar.zze.add(zzeVar);
        zzm zzmVar = new zzm(zzoVar, null);
        zzoVar.zzm = zzmVar;
        zzoVar.zzh = true;
        if (zzoVar.zzb.bindService(zzoVar.zzi, zzmVar, 1)) {
            return;
        }
        zzoVar.zzc.zzc("Failed to bind to the service.", new Object[0]);
        zzoVar.zzh = false;
        Iterator it = zzoVar.zze.iterator();
        while (it.hasNext()) {
            ((zze) it.next()).zzc(new zzp());
        }
        zzoVar.zze.clear();
    }

    public static /* bridge */ /* synthetic */ void zzr(zzo zzoVar) throws RemoteException {
        zzoVar.zzc.zzc("linkToDeath", new Object[0]);
        try {
            zzoVar.zzn.asBinder().linkToDeath(zzoVar.zzk, 0);
        } catch (RemoteException e14) {
            zzoVar.zzc.zzb(e14, "linkToDeath failed", new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ void zzs(zzo zzoVar) {
        zzoVar.zzc.zzc("unlinkToDeath", new Object[0]);
        zzoVar.zzn.asBinder().unlinkToDeath(zzoVar.zzk, 0);
    }

    private final RemoteException zzv() {
        return new RemoteException(String.valueOf(this.zzd).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzw() {
        Iterator it = this.zzf.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(zzv());
        }
        this.zzf.clear();
    }

    public final Handler zzc() {
        Handler handler;
        Map map = zza;
        synchronized (map) {
            try {
                if (!map.containsKey(this.zzd)) {
                    HandlerThread handlerThread = new HandlerThread(this.zzd, 10);
                    handlerThread.start();
                    map.put(this.zzd, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.zzd);
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return handler;
    }

    public final IInterface zze() {
        return this.zzn;
    }

    public final void zzt(zze zzeVar, TaskCompletionSource taskCompletionSource) {
        zzc().post(new zzh(this, zzeVar.zzb(), taskCompletionSource, zzeVar));
    }

    public final void zzu(TaskCompletionSource taskCompletionSource) {
        synchronized (this.zzg) {
            this.zzf.remove(taskCompletionSource);
        }
        zzc().post(new zzi(this));
    }
}
