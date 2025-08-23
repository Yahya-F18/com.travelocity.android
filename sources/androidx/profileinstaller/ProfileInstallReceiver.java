package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.profileinstaller.C4647c;
import java.io.IOException;
import p594s3.ExecutorC67140i;

/* loaded from: classes12.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {

    @NonNull
    public static final String ACTION_BENCHMARK_OPERATION = "androidx.profileinstaller.action.BENCHMARK_OPERATION";

    @NonNull
    public static final String ACTION_INSTALL_PROFILE = "androidx.profileinstaller.action.INSTALL_PROFILE";

    @NonNull
    public static final String ACTION_SAVE_PROFILE = "androidx.profileinstaller.action.SAVE_PROFILE";

    @NonNull
    public static final String ACTION_SKIP_FILE = "androidx.profileinstaller.action.SKIP_FILE";

    @NonNull
    private static final String EXTRA_BENCHMARK_OPERATION = "EXTRA_BENCHMARK_OPERATION";

    @NonNull
    private static final String EXTRA_BENCHMARK_OPERATION_DROP_SHADER_CACHE = "DROP_SHADER_CACHE";

    @NonNull
    private static final String EXTRA_BENCHMARK_OPERATION_SAVE_PROFILE = "SAVE_PROFILE";

    @NonNull
    private static final String EXTRA_PID = "EXTRA_PID";

    @NonNull
    private static final String EXTRA_SKIP_FILE_OPERATION = "EXTRA_SKIP_FILE_OPERATION";

    @NonNull
    private static final String EXTRA_SKIP_FILE_OPERATION_DELETE = "DELETE_SKIP_FILE";

    @NonNull
    private static final String EXTRA_SKIP_FILE_OPERATION_WRITE = "WRITE_SKIP_FILE";

    /* renamed from: androidx.profileinstaller.ProfileInstallReceiver$a */
    public class C4641a implements C4647c.c {
        public C4641a() {
        }

        @Override // androidx.profileinstaller.C4647c.c
        /* renamed from: a */
        public void mo22113a(int i14, Object obj) {
            C4647c.f25666b.mo22113a(i14, obj);
            ProfileInstallReceiver.this.setResultCode(i14);
        }

        @Override // androidx.profileinstaller.C4647c.c
        /* renamed from: b */
        public void mo22114b(int i14, Object obj) {
            C4647c.f25666b.mo22114b(i14, obj);
        }
    }

    public static void saveProfile(@NonNull C4647c.c cVar) {
        saveProfile(Process.myPid(), cVar);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull Context context, Intent intent) throws PackageManager.NameNotFoundException, IOException {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (ACTION_INSTALL_PROFILE.equals(action)) {
            C4647c.m22148j(context, new ExecutorC67140i(), new C4641a(), true);
            return;
        }
        if (ACTION_SKIP_FILE.equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString(EXTRA_SKIP_FILE_OPERATION);
                if (EXTRA_SKIP_FILE_OPERATION_WRITE.equals(string)) {
                    C4647c.m22149k(context, new ExecutorC67140i(), new C4641a());
                    return;
                } else {
                    if (EXTRA_SKIP_FILE_OPERATION_DELETE.equals(string)) {
                        C4647c.m22141c(context, new ExecutorC67140i(), new C4641a());
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (ACTION_SAVE_PROFILE.equals(action)) {
            saveProfile(new C4641a());
            return;
        }
        if (!ACTION_BENCHMARK_OPERATION.equals(action) || (extras = intent.getExtras()) == null) {
            return;
        }
        String string2 = extras.getString(EXTRA_BENCHMARK_OPERATION);
        C4641a c4641a = new C4641a();
        if (EXTRA_BENCHMARK_OPERATION_DROP_SHADER_CACHE.equals(string2)) {
            C4645a.m22123b(context, c4641a);
        } else if (EXTRA_BENCHMARK_OPERATION_SAVE_PROFILE.equals(string2)) {
            saveProfile(extras.getInt(EXTRA_PID, Process.myPid()), c4641a);
        } else {
            c4641a.mo22113a(16, null);
        }
    }

    public static void saveProfile(int i14, @NonNull C4647c.c cVar) {
        Process.sendSignal(i14, 10);
        cVar.mo22113a(12, null);
    }
}
