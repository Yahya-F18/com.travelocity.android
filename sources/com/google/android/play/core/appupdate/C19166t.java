package com.google.android.play.core.appupdate;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.appupdate.internal.C19130b0;
import com.google.android.play.core.appupdate.internal.C19131c;
import com.google.android.play.core.appupdate.internal.C19132c0;
import com.google.android.play.core.appupdate.internal.C19143n;
import com.google.android.play.core.appupdate.internal.C19146q;
import com.google.android.play.core.install.InstallException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.t */
/* loaded from: classes10.dex */
public final class C19166t {

    /* renamed from: e */
    public static final C19146q f63311e = new C19146q("AppUpdateService");

    /* renamed from: f */
    public static final Intent f63312f = new Intent("com.google.android.play.core.install.BIND_UPDATE_SERVICE").setPackage("com.android.vending");

    /* renamed from: a */
    public C19130b0 f63313a;

    /* renamed from: b */
    public final String f63314b;

    /* renamed from: c */
    public final Context f63315c;

    /* renamed from: d */
    public final C19168v f63316d;

    public C19166t(Context context, C19168v c19168v) {
        this.f63314b = context.getPackageName();
        this.f63315c = context;
        this.f63316d = c19168v;
        if (C19131c.m52165a(context)) {
            this.f63313a = new C19130b0(C19132c0.m52166a(context), f63311e, "AppUpdateService", f63312f, C19162p.f63302a, null);
        }
    }

    /* renamed from: b */
    public static /* bridge */ /* synthetic */ Bundle m52191b(C19166t c19166t, String str) {
        Integer numValueOf;
        Bundle bundle = new Bundle();
        bundle.putAll(m52195g());
        bundle.putString("package.name", str);
        try {
            numValueOf = Integer.valueOf(c19166t.f63315c.getPackageManager().getPackageInfo(c19166t.f63315c.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            f63311e.m52181b("The current version of the app could not be retrieved", new Object[0]);
            numValueOf = null;
        }
        if (numValueOf != null) {
            bundle.putInt("app.version.code", numValueOf.intValue());
        }
        return bundle;
    }

    /* renamed from: d */
    public static /* bridge */ /* synthetic */ C19116a m52192d(C19166t c19166t, Bundle bundle, String str) {
        int i14 = bundle.getInt("version.code", -1);
        int i15 = bundle.getInt("update.availability");
        int i16 = bundle.getInt("install.status", 0);
        Integer numValueOf = bundle.getInt("client.version.staleness", -1) == -1 ? null : Integer.valueOf(bundle.getInt("client.version.staleness"));
        int i17 = bundle.getInt("in.app.update.priority", 0);
        long j14 = bundle.getLong("bytes.downloaded");
        long j15 = bundle.getLong("total.bytes.to.download");
        long j16 = bundle.getLong("additional.size.required");
        long jM52200a = c19166t.f63316d.m52200a();
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("blocking.intent");
        PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("nonblocking.intent");
        PendingIntent pendingIntent3 = (PendingIntent) bundle.getParcelable("blocking.destructive.intent");
        PendingIntent pendingIntent4 = (PendingIntent) bundle.getParcelable("nonblocking.destructive.intent");
        HashMap map = new HashMap();
        map.put("blocking.destructive.intent", m52197i(bundle.getIntegerArrayList("update.precondition.failures:blocking.destructive.intent")));
        map.put("nonblocking.destructive.intent", m52197i(bundle.getIntegerArrayList("update.precondition.failures:nonblocking.destructive.intent")));
        map.put("blocking.intent", m52197i(bundle.getIntegerArrayList("update.precondition.failures:blocking.intent")));
        map.put("nonblocking.intent", m52197i(bundle.getIntegerArrayList("update.precondition.failures:nonblocking.intent")));
        return C19116a.m52118e(str, i14, i15, i16, numValueOf, i17, j14, j15, j16, jM52200a, pendingIntent, pendingIntent2, pendingIntent3, pendingIntent4, map);
    }

    /* renamed from: g */
    public static Bundle m52195g() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        Map mapM52177a = C19143n.m52177a("app_update");
        bundle2.putInt("playcore_version_code", ((Integer) mapM52177a.get("java")).intValue());
        if (mapM52177a.containsKey("native")) {
            bundle2.putInt("playcore_native_version", ((Integer) mapM52177a.get("native")).intValue());
        }
        if (mapM52177a.containsKey("unity")) {
            bundle2.putInt("playcore_unity_version", ((Integer) mapM52177a.get("unity")).intValue());
        }
        bundle.putAll(bundle2);
        bundle.putInt("playcore.version.code", 11004);
        return bundle;
    }

    /* renamed from: h */
    public static Task m52196h() {
        f63311e.m52181b("onError(%d)", -9);
        return Tasks.forException(new InstallException(-9));
    }

    /* renamed from: i */
    public static HashSet m52197i(ArrayList arrayList) {
        HashSet hashSet = new HashSet();
        if (arrayList != null) {
            hashSet.addAll(arrayList);
        }
        return hashSet;
    }

    /* renamed from: c */
    public final Task m52198c(String str) {
        if (this.f63313a == null) {
            return m52196h();
        }
        f63311e.m52183d("requestUpdateInfo(%s)", str);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f63313a.m52160s(new C19163q(this, taskCompletionSource, str, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
