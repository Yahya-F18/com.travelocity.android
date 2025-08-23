package com.google.android.gms.internal.measurement;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzhc implements zzhe {
    @Override // com.google.android.gms.internal.measurement.zzhe
    public final String zza(ContentResolver contentResolver, String str) throws zzhd {
        Uri uri = zzgw.zza;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
        try {
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                throw new zzhd("Unable to acquire ContentProviderClient");
            }
            try {
                Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, new String[]{str}, null);
                try {
                    if (cursorQuery == null) {
                        throw new zzhd("ContentProvider query returned null cursor");
                    }
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return null;
                    }
                    String string = cursorQuery.getString(1);
                    cursorQuery.close();
                    contentProviderClientAcquireUnstableContentProviderClient.release();
                    return string;
                } finally {
                }
            } catch (RemoteException e14) {
                throw new zzhd("ContentProvider query failed", e14);
            }
        } catch (Throwable th4) {
            contentProviderClientAcquireUnstableContentProviderClient.release();
            throw th4;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzhe
    public final <T extends Map<String, String>> T zza(ContentResolver contentResolver, String[] strArr, zzhb<T> zzhbVar) throws zzhd {
        Uri uri = zzgw.zzb;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
            try {
                try {
                    Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, strArr, null);
                    try {
                        if (cursorQuery != null) {
                            T t14 = (T) zzhbVar.zza(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                t14.put(cursorQuery.getString(0), cursorQuery.getString(1));
                            }
                            if (cursorQuery.isAfterLast()) {
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                                return t14;
                            }
                            throw new zzhd("Cursor read incomplete (ContentProvider dead?)");
                        }
                        throw new zzhd("ContentProvider query returned null cursor");
                    } finally {
                    }
                } catch (RemoteException e14) {
                    throw new zzhd("ContentProvider query failed", e14);
                }
            } catch (Throwable th4) {
                contentProviderClientAcquireUnstableContentProviderClient.release();
                throw th4;
            }
        } else {
            throw new zzhd("Unable to acquire ContentProviderClient");
        }
    }
}
