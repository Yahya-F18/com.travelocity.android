package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import androidx.collection.C1739a1;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import mm3.AbstractC52606n;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzht {

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
    public static class zza {
        private static volatile AbstractC52606n<zzhr> zza;

        private zza() {
        }

        public static AbstractC52606n<zzhr> zza(Context context) {
            AbstractC52606n<zzhr> abstractC52606n;
            AbstractC52606n<zzhr> abstractC52606nZza;
            AbstractC52606n<zzhr> abstractC52606n2 = zza;
            if (abstractC52606n2 != null) {
                return abstractC52606n2;
            }
            synchronized (zza.class) {
                try {
                    abstractC52606n = zza;
                    if (abstractC52606n == null) {
                        new zzht();
                        if (zzhu.zza(Build.TYPE, Build.TAGS)) {
                            if (zzhg.zza() && !context.isDeviceProtectedStorage()) {
                                context = context.createDeviceProtectedStorageContext();
                            }
                            abstractC52606nZza = zzht.zza(context);
                        } else {
                            abstractC52606nZza = AbstractC52606n.m165273a();
                        }
                        abstractC52606n = abstractC52606nZza;
                        zza = abstractC52606n;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return abstractC52606n;
        }
    }

    private static zzhr zza(Context context, File file) throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                C1739a1 c1739a1 = new C1739a1();
                HashMap map = new HashMap();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        Log.w("HermeticFileOverrides", "Parsed " + String.valueOf(file) + " for Android package " + context.getPackageName());
                        zzhm zzhmVar = new zzhm(c1739a1);
                        bufferedReader.close();
                        return zzhmVar;
                    }
                    String[] strArrSplit = line.split(" ", 3);
                    if (strArrSplit.length != 3) {
                        Log.e("HermeticFileOverrides", "Invalid: " + line);
                    } else {
                        String strZza = zza(strArrSplit[0]);
                        String strDecode = Uri.decode(zza(strArrSplit[1]));
                        String strDecode2 = (String) map.get(strArrSplit[2]);
                        if (strDecode2 == null) {
                            String strZza2 = zza(strArrSplit[2]);
                            strDecode2 = Uri.decode(strZza2);
                            if (strDecode2.length() < 1024 || strDecode2 == strZza2) {
                                map.put(strZza2, strDecode2);
                            }
                        }
                        C1739a1 c1739a12 = (C1739a1) c1739a1.get(strZza);
                        if (c1739a12 == null) {
                            c1739a12 = new C1739a1();
                            c1739a1.put(strZza, c1739a12);
                        }
                        c1739a12.put(strDecode, strDecode2);
                    }
                }
            } finally {
            }
        } catch (IOException e14) {
            throw new RuntimeException(e14);
        }
    }

    private static AbstractC52606n<File> zzb(Context context) {
        try {
            File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
            return file.exists() ? AbstractC52606n.m165274d(file) : AbstractC52606n.m165273a();
        } catch (RuntimeException e14) {
            Log.e("HermeticFileOverrides", "no data dir", e14);
            return AbstractC52606n.m165273a();
        }
    }

    public static AbstractC52606n<zzhr> zza(Context context) {
        AbstractC52606n<zzhr> abstractC52606nM165273a;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            StrictMode.allowThreadDiskWrites();
            AbstractC52606n<File> abstractC52606nZzb = zzb(context);
            if (abstractC52606nZzb.mo165204c()) {
                abstractC52606nM165273a = AbstractC52606n.m165274d(zza(context, abstractC52606nZzb.mo165203b()));
            } else {
                abstractC52606nM165273a = AbstractC52606n.m165273a();
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return abstractC52606nM165273a;
        } catch (Throwable th4) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th4;
        }
    }

    private static final String zza(String str) {
        return new String(str);
    }
}
