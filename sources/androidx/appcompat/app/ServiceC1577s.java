package androidx.appcompat.app;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import androidx.annotation.NonNull;

/* compiled from: AppLocalesMetadataHolderService.java */
/* renamed from: androidx.appcompat.app.s */
/* loaded from: classes.dex */
public final class ServiceC1577s extends Service {

    /* compiled from: AppLocalesMetadataHolderService.java */
    /* renamed from: androidx.appcompat.app.s$a */
    public static class a {
        /* renamed from: a */
        public static int m5090a() {
            return 512;
        }
    }

    @NonNull
    /* renamed from: a */
    public static ServiceInfo m5089a(@NonNull Context context) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) ServiceC1577s.class), a.m5090a() | 128);
    }

    @Override // android.app.Service
    @NonNull
    public IBinder onBind(@NonNull Intent intent) {
        throw new UnsupportedOperationException();
    }
}
