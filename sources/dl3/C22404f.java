package dl3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import cl3.InterfaceC8377a;
import com.google.android.engage.service.AppEngageException;
import com.google.android.engage.service.ClusterMetadata;
import com.google.android.gms.internal.engage.zzd;
import com.google.android.gms.internal.engage.zzo;
import com.google.android.gms.internal.engage.zzp;
import com.google.android.gms.internal.engage.zzq;
import com.google.android.gms.internal.engage.zzs;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.common.util.concurrent.C19208p;
import mm3.AbstractC52606n;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* renamed from: dl3.f */
/* loaded from: classes10.dex */
public final class C22404f {

    /* renamed from: f */
    public static final zzd f77448f = new zzd("AppEngageService");

    /* renamed from: g */
    public static final Intent f77449g = new Intent("com.google.android.engage.BIND_APP_ENGAGE_SERVICE").setPackage("com.android.vending");

    /* renamed from: h */
    public static final Intent f77450h = new Intent("com.google.android.engage.BIND_APP_ENGAGE_SERVICE").setPackage("com.google.android.engage.verifyapp");

    /* renamed from: i */
    public static C22404f f77451i;

    /* renamed from: a */
    public final boolean f77452a;

    /* renamed from: b */
    public final boolean f77453b;

    /* renamed from: c */
    public final String f77454c;

    /* renamed from: d */
    public final String f77455d;

    /* renamed from: e */
    public final zzo f77456e;

    /* JADX WARN: Type inference failed for: r9v0, types: [dl3.z] */
    /* JADX WARN: Type inference failed for: r9v1, types: [dl3.z] */
    public C22404f(Context context) throws PackageManager.NameNotFoundException {
        this.f77454c = context.getPackageName();
        if (C22412l.m65560a(context) - 1 != 0) {
            this.f77455d = "1.5.6-debug";
            this.f77452a = true;
            this.f77453b = true;
            try {
                context.getPackageManager().getPackageInfo("com.google.android.engage.verifyapp", 0);
                this.f77456e = new zzo(zzq.zza(context), f77448f, "AppEngageService", f77450h, new Object() { // from class: dl3.z
                }, null);
                return;
            } catch (PackageManager.NameNotFoundException unused) {
                this.f77456e = null;
                return;
            }
        }
        this.f77455d = "1.5.6";
        if (zzs.zza(context)) {
            this.f77456e = new zzo(zzq.zza(context), f77448f, "AppEngageService", f77449g, new Object() { // from class: dl3.z
            }, null);
            this.f77452a = m65548f(context) >= 83441400;
            this.f77453b = m65548f(context) >= 84080000;
        } else {
            this.f77456e = null;
            this.f77452a = false;
            this.f77453b = false;
        }
    }

    /* renamed from: a */
    public static C22404f m65547a(Context context) {
        if (m65549h(context)) {
            synchronized (C22404f.class) {
                try {
                    if (m65549h(context)) {
                        f77451i = new C22404f(context);
                    }
                } finally {
                }
            }
        }
        return f77451i;
    }

    /* renamed from: f */
    public static int m65548f(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.android.vending", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    /* renamed from: h */
    public static boolean m65549h(Context context) {
        C22404f c22404f = f77451i;
        return c22404f == null || c22404f.f77456e == null || !zzs.zza(context);
    }

    /* renamed from: b */
    public final Task m65550b(C22394a c22394a) {
        final Bundle bundle = new Bundle();
        bundle.putString("engage_sdk_version", this.f77455d);
        bundle.putString("calling_package_name", this.f77454c);
        if (c22394a.m65522b() != 0) {
            bundle.putInt("delete_reason", c22394a.m65522b());
        }
        if (c22394a.m65523c()) {
            bundle.putBoolean("delete_request_sync_across_devices", true);
        }
        c22394a.m65521a();
        AbstractC52606n abstractC52606nM65524d = c22394a.m65524d();
        if (abstractC52606nM65524d.mo165204c()) {
            bundle.putParcelable("cluster_metadata", (Parcelable) abstractC52606nM65524d.mo165203b());
            bundle.putBundle("cluster_metadata_v2", ((ClusterMetadata) abstractC52606nM65524d.mo165203b()).m49529a());
        }
        return m65554g(new InterfaceC22405f0() { // from class: dl3.x
            @Override // dl3.InterfaceC22405f0
            /* renamed from: a */
            public final void mo65555a(InterfaceC8377a interfaceC8377a, TaskCompletionSource taskCompletionSource) throws RemoteException {
                interfaceC8377a.mo34262w(bundle, new BinderC22399c0(this.f77468a, taskCompletionSource, null));
            }
        });
    }

    /* renamed from: c */
    public final Task m65551c() {
        if (!this.f77452a) {
            return Tasks.forResult(Boolean.FALSE);
        }
        final Bundle bundle = new Bundle();
        bundle.putString("engage_sdk_version", this.f77455d);
        bundle.putString("calling_package_name", this.f77454c);
        return m65554g(new InterfaceC22405f0() { // from class: dl3.u
            @Override // dl3.InterfaceC22405f0
            /* renamed from: a */
            public final void mo65555a(InterfaceC8377a interfaceC8377a, TaskCompletionSource taskCompletionSource) throws RemoteException {
                interfaceC8377a.mo34259E(bundle, new BinderC22397b0(this.f77466a, taskCompletionSource, null));
            }
        }).continueWithTask(C19208p.m52277a(), new Continuation() { // from class: dl3.v
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                int iM49526a;
                zzd zzdVar = C22404f.f77448f;
                if (task.isCanceled()) {
                    return Tasks.forException(new AppEngageException(3));
                }
                if (task.isSuccessful()) {
                    return Tasks.forResult(Boolean.valueOf(((Bundle) task.getResult()).getBoolean("availability", false)));
                }
                Exception exception = task.getException();
                return exception != null ? exception instanceof zzp ? Tasks.forResult(Boolean.FALSE) : ((exception instanceof AppEngageException) && ((iM49526a = ((AppEngageException) exception).m49526a()) == 2 || iM49526a == 1)) ? Tasks.forResult(Boolean.FALSE) : Tasks.forException(exception) : Tasks.forException(new AppEngageException(3));
            }
        });
    }

    /* renamed from: d */
    public final Task m65552d(C22408h c22408h) {
        final Bundle bundle = new Bundle();
        bundle.putString("engage_sdk_version", this.f77455d);
        bundle.putString("calling_package_name", this.f77454c);
        bundle.putBundle("clusters_v2", c22408h.m65558a());
        if (this.f77456e == null) {
            return Tasks.forException(new AppEngageException(1));
        }
        if (this.f77453b) {
            return m65554g(new InterfaceC22405f0() { // from class: dl3.y
                @Override // dl3.InterfaceC22405f0
                /* renamed from: a */
                public final void mo65555a(InterfaceC8377a interfaceC8377a, TaskCompletionSource taskCompletionSource) throws RemoteException {
                    interfaceC8377a.mo34260q(bundle, new BinderC22401d0(this.f77470a, taskCompletionSource, null));
                }
            });
        }
        f77448f.zza("Publish clusters skipped. Please upgrade your play store version to 40.8 or above.", new Object[0]);
        return Tasks.forResult(new Bundle());
    }

    /* renamed from: e */
    public final Task m65553e(C22400d c22400d) {
        final Bundle bundle = new Bundle();
        bundle.putString("engage_sdk_version", this.f77455d);
        bundle.putString("calling_package_name", this.f77454c);
        bundle.putInt("publish_status_code", c22400d.m65539a());
        return m65554g(new InterfaceC22405f0() { // from class: dl3.t
            @Override // dl3.InterfaceC22405f0
            /* renamed from: a */
            public final void mo65555a(InterfaceC8377a interfaceC8377a, TaskCompletionSource taskCompletionSource) throws RemoteException {
                interfaceC8377a.mo34261s(bundle, new BinderC22403e0(this.f77464a, taskCompletionSource, null));
            }
        });
    }

    /* renamed from: g */
    public final Task m65554g(InterfaceC22405f0 interfaceC22405f0) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        zzo zzoVar = this.f77456e;
        if (zzoVar == null) {
            return Tasks.forException(new AppEngageException(1));
        }
        zzoVar.zzt(new C22395a0(this, taskCompletionSource, interfaceC22405f0, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask().continueWithTask(C19208p.m52277a(), new Continuation() { // from class: dl3.w
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                zzd zzdVar = C22404f.f77448f;
                if (task.isCanceled()) {
                    return Tasks.forException(new AppEngageException(3));
                }
                if (!task.isSuccessful()) {
                    Exception exception = task.getException();
                    return exception != null ? exception instanceof zzp ? Tasks.forException(new AppEngageException(2)) : Tasks.forException(exception) : Tasks.forException(new AppEngageException(3));
                }
                Bundle bundle = (Bundle) task.getResult();
                int i14 = bundle.getInt("service_error_code", -1);
                String string = bundle.getString("service_error_message", "");
                return i14 > 0 ? !TextUtils.isEmpty(string) ? Tasks.forException(new AppEngageException(i14, string)) : Tasks.forException(new AppEngageException(i14)) : Tasks.forResult(bundle);
            }
        });
    }
}
