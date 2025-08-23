package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import androidx.collection.C1737a;
import com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler;
import com.expedia.bookings.utils.Constants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzgf;
import com.google.android.gms.internal.measurement.zzkg;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzjj;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* loaded from: classes10.dex */
final class zzar extends zzot {
    private final zzaz zzm;
    private final zzoh zzn;
    private static final String[] zzb = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    static final String[] zza = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;"};
    private static final String[] zzc = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    private static final String[] zzd = {C20314k.a.f69545q, "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;"};
    private static final String[] zze = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    private static final String[] zzf = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", GoogleEngageErrorHandler.RETRY_COUNT, "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    private static final String[] zzh = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] zzi = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] zzj = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    private static final String[] zzk = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};
    private static final String[] zzl = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    public zzar(zzou zzouVar) {
        super(zzouVar);
        this.zzn = new zzoh(zzb());
        this.zzm = new zzaz(this, zza(), "google_app_measurement.db");
    }

    private final String zzap() {
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        Locale locale = Locale.US;
        zzlu zzluVar = zzlu.GOOGLE_SIGNAL;
        Integer numValueOf = Integer.valueOf(zzluVar.zza());
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        Long lZza = zzbn.zzan.zza(null);
        lZza.longValue();
        return "(" + String.format(locale, "(upload_type = %d AND ABS(creation_timestamp - %d) > %d)", numValueOf, lValueOf, lZza) + " OR " + String.format(locale, "(upload_type != %d AND ABS(creation_timestamp - %d) > %d)", Integer.valueOf(zzluVar.zza()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(zzai.zzm())) + ")";
    }

    private final int zzr(String str) throws IllegalStateException {
        Preconditions.checkNotEmpty(str);
        zzv();
        zzam();
        try {
            int iZzb = zze().zzb(str, zzbn.zzv);
            if (iZzb <= 0) {
                return 0;
            }
            return m49783f_().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(iZzb)});
        } catch (SQLiteException e14) {
            this.zzj().zzg().zza("Error deleting over the limit queued batches. appId", zzgo.zza(str), e14);
            return 0;
        }
    }

    /* renamed from: c_ */
    public final long m49780c_() {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = m49783f_().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return -1L;
                }
                long j14 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j14;
            } catch (SQLiteException e14) {
                zzj().zzg().zza("Error querying raw events", e14);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return -1L;
            }
        } catch (Throwable th4) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th4;
        }
    }

    /* renamed from: d_ */
    public final long m49781d_() {
        return zza("select max(bundle_end_timestamp) from queue", (String[]) null, 0L);
    }

    /* renamed from: e_ */
    public final long m49782e_() {
        return zza("select max(timestamp) from raw_events", (String[]) null, 0L);
    }

    /* renamed from: f_ */
    public final SQLiteDatabase m49783f_() {
        zzv();
        try {
            return this.zzm.getWritableDatabase();
        } catch (SQLiteException e14) {
            this.zzj().zzr().zza("Error opening database", e14);
            throw e14;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* renamed from: g_ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m49784g_() throws java.lang.Throwable {
        /*
            r4 = this;
            android.database.sqlite.SQLiteDatabase r0 = r4.m49783f_()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L23 android.database.sqlite.SQLiteException -> L25
            boolean r2 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1d
            if (r2 == 0) goto L1f
            r2 = 0
            java.lang.String r4 = r0.getString(r2)     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1d
            r0.close()
            return r4
        L1a:
            r4 = move-exception
            r1 = r0
            goto L3a
        L1d:
            r2 = move-exception
            goto L27
        L1f:
            r0.close()
            return r1
        L23:
            r4 = move-exception
            goto L3a
        L25:
            r2 = move-exception
            r0 = r1
        L27:
            com.google.android.gms.measurement.internal.zzgo r4 = r4.zzj()     // Catch: java.lang.Throwable -> L1a
            com.google.android.gms.measurement.internal.zzgq r4 = r4.zzg()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r3 = "Database error getting next bundle app id"
            r4.zza(r3, r2)     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L39
            r0.close()
        L39:
            return r1
        L3a:
            if (r1 == 0) goto L3f
            r1.close()
        L3f:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.m49784g_():java.lang.String");
    }

    public final boolean zzaa() {
        return zzb("select count(1) > 0 from raw_events where realtime = 1", (String[]) null) != 0;
    }

    public final boolean zzab() {
        return zza().getDatabasePath("google_app_measurement.db").exists();
    }

    public final long zzb(String str, String str2) {
        long jZza;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzv();
        zzam();
        SQLiteDatabase sQLiteDatabaseM49783f_ = m49783f_();
        sQLiteDatabaseM49783f_.beginTransaction();
        long j14 = 0;
        try {
            try {
                jZza = zza("select " + str2 + " from app2 where app_id=?", new String[]{str}, -1L);
                if (jZza == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseM49783f_.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        zzj().zzg().zza("Failed to insert column (got -1). appId", zzgo.zza(str), str2);
                        return -1L;
                    }
                    jZza = 0;
                }
            } finally {
                sQLiteDatabaseM49783f_.endTransaction();
            }
        } catch (SQLiteException e14) {
            e = e14;
        }
        try {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("app_id", str);
            contentValues2.put(str2, Long.valueOf(1 + jZza));
            if (sQLiteDatabaseM49783f_.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                zzj().zzg().zza("Failed to update column (got 0). appId", zzgo.zza(str), str2);
                return -1L;
            }
            sQLiteDatabaseM49783f_.setTransactionSuccessful();
            return jZza;
        } catch (SQLiteException e15) {
            e = e15;
            j14 = jZza;
            zzj().zzg().zza("Error inserting column. appId", zzgo.zza(str), str2, e);
            return j14;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzot
    public final boolean zzc() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x0323  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzh zzd(java.lang.String r52) {
        /*
            Method dump skipped, instructions count: 807
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.zzd(java.lang.String):com.google.android.gms.measurement.internal.zzh");
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x005a: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:14:0x0059 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzat zze(java.lang.String r11) throws java.lang.Throwable {
        /*
            r10 = this;
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r11)
            r10.zzv()
            r10.zzam()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r10.m49783f_()     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L70
            java.lang.String r3 = "apps"
            java.lang.String r0 = "remote_config"
            java.lang.String r4 = "config_last_modified_time"
            java.lang.String r5 = "e_tag"
            java.lang.String[] r4 = new java.lang.String[]{r0, r4, r5}     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L70
            java.lang.String r5 = "app_id=?"
            java.lang.String[] r6 = new java.lang.String[]{r11}     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L70
            r8 = 0
            r9 = 0
            r7 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L70
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L58 android.database.sqlite.SQLiteException -> L5c
            if (r0 != 0) goto L31
            r2.close()
            return r1
        L31:
            r0 = 0
            byte[] r0 = r2.getBlob(r0)     // Catch: java.lang.Throwable -> L58 android.database.sqlite.SQLiteException -> L5c
            r3 = 1
            java.lang.String r3 = r2.getString(r3)     // Catch: java.lang.Throwable -> L58 android.database.sqlite.SQLiteException -> L5c
            r4 = 2
            java.lang.String r4 = r2.getString(r4)     // Catch: java.lang.Throwable -> L58 android.database.sqlite.SQLiteException -> L5c
            boolean r5 = r2.moveToNext()     // Catch: java.lang.Throwable -> L58 android.database.sqlite.SQLiteException -> L5c
            if (r5 == 0) goto L5e
            com.google.android.gms.measurement.internal.zzgo r5 = r10.zzj()     // Catch: java.lang.Throwable -> L58 android.database.sqlite.SQLiteException -> L5c
            com.google.android.gms.measurement.internal.zzgq r5 = r5.zzg()     // Catch: java.lang.Throwable -> L58 android.database.sqlite.SQLiteException -> L5c
            java.lang.String r6 = "Got multiple records for app config, expected one. appId"
            java.lang.Object r7 = com.google.android.gms.measurement.internal.zzgo.zza(r11)     // Catch: java.lang.Throwable -> L58 android.database.sqlite.SQLiteException -> L5c
            r5.zza(r6, r7)     // Catch: java.lang.Throwable -> L58 android.database.sqlite.SQLiteException -> L5c
            goto L5e
        L58:
            r0 = move-exception
            r10 = r0
            r1 = r2
            goto L89
        L5c:
            r0 = move-exception
            goto L72
        L5e:
            if (r0 != 0) goto L64
            r2.close()
            return r1
        L64:
            com.google.android.gms.measurement.internal.zzat r5 = new com.google.android.gms.measurement.internal.zzat     // Catch: java.lang.Throwable -> L58 android.database.sqlite.SQLiteException -> L5c
            r5.<init>(r0, r3, r4)     // Catch: java.lang.Throwable -> L58 android.database.sqlite.SQLiteException -> L5c
            r2.close()
            return r5
        L6d:
            r0 = move-exception
            r10 = r0
            goto L89
        L70:
            r0 = move-exception
            r2 = r1
        L72:
            com.google.android.gms.measurement.internal.zzgo r10 = r10.zzj()     // Catch: java.lang.Throwable -> L58
            com.google.android.gms.measurement.internal.zzgq r10 = r10.zzg()     // Catch: java.lang.Throwable -> L58
            java.lang.String r3 = "Error querying remote config. appId"
            java.lang.Object r11 = com.google.android.gms.measurement.internal.zzgo.zza(r11)     // Catch: java.lang.Throwable -> L58
            r10.zza(r3, r11, r0)     // Catch: java.lang.Throwable -> L58
            if (r2 == 0) goto L88
            r2.close()
        L88:
            return r1
        L89:
            if (r1 == 0) goto L8e
            r1.close()
        L8e:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.zze(java.lang.String):com.google.android.gms.measurement.internal.zzat");
    }

    public final zzbd zzf(String str) {
        Preconditions.checkNotNull(str);
        zzv();
        zzam();
        return zzbd.zza(zza("select dma_consent_settings from consent_settings where app_id=? limit 1;", new String[]{str}, ""));
    }

    public final zzjj zzg(String str) {
        Preconditions.checkNotNull(str);
        zzv();
        zzam();
        return zzjj.zzb(zza("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}, ""));
    }

    public final zzjj zzh(String str) {
        Preconditions.checkNotNull(str);
        zzv();
        zzam();
        zzjj zzjjVar = (zzjj) zza("select consent_state, consent_source from consent_settings where app_id=? limit 1;", new String[]{str}, new zzaw() { // from class: com.google.android.gms.measurement.internal.zzaq
            @Override // com.google.android.gms.measurement.internal.zzaw
            public final Object zza(Cursor cursor) {
                return zzjj.zza(cursor.getString(0), cursor.getInt(1));
            }
        });
        return zzjjVar == null ? zzjj.zza : zzjjVar;
    }

    /* JADX WARN: Not initialized variable reg: 15, insn: 0x00c3: MOVE (r14 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]), block:B:22:0x00c3 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzpi zzi(java.lang.String r27) throws java.lang.Throwable {
        /*
            r26 = this;
            r2 = r27
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r2)
            r26.zzv()
            r26.zzam()
            com.google.android.gms.measurement.internal.zzai r0 = r26.zze()
            com.google.android.gms.measurement.internal.zzfx<java.lang.Boolean> r1 = com.google.android.gms.measurement.internal.zzbn.zzch
            boolean r0 = r0.zza(r1)
            r14 = 0
            if (r0 != 0) goto L19
            return r14
        L19:
            com.google.android.gms.measurement.internal.zzai r0 = r26.zze()
            com.google.android.gms.measurement.internal.zzfx<java.lang.Boolean> r1 = com.google.android.gms.measurement.internal.zzbn.zzcj
            boolean r0 = r0.zza(r1)
            r1 = 0
            if (r0 == 0) goto L45
            com.google.android.gms.measurement.internal.zzlu r0 = com.google.android.gms.measurement.internal.zzlu.GOOGLE_SIGNAL
            com.google.android.gms.measurement.internal.zzlu[] r0 = new com.google.android.gms.measurement.internal.zzlu[]{r0}
            com.google.android.gms.measurement.internal.zzop r0 = com.google.android.gms.measurement.internal.zzop.zza(r0)
            r3 = 1
            r4 = r26
            java.util.List r0 = r4.zza(r2, r0, r3)
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L3e
            return r14
        L3e:
            java.lang.Object r0 = r0.get(r1)
            com.google.android.gms.measurement.internal.zzpi r0 = (com.google.android.gms.measurement.internal.zzpi) r0
            return r0
        L45:
            r4 = r26
            android.database.sqlite.SQLiteDatabase r5 = r4.m49783f_()     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            java.lang.String r6 = "upload_queue"
            java.lang.String r15 = "rowId"
            java.lang.String r16 = "app_id"
            java.lang.String r17 = "measurement_batch"
            java.lang.String r18 = "upload_uri"
            java.lang.String r19 = "upload_headers"
            java.lang.String r20 = "upload_type"
            java.lang.String r21 = "retry_count"
            java.lang.String r22 = "creation_timestamp"
            java.lang.String r23 = "associated_row_id"
            java.lang.String[] r7 = new java.lang.String[]{r15, r16, r17, r18, r19, r20, r21, r22, r23}     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            java.lang.String r0 = r4.zzap()     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            java.lang.String r8 = "app_id=? AND NOT "
            r3.<init>(r8)     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            r3.append(r0)     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            java.lang.String r8 = r3.toString()     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            java.lang.String[] r9 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            java.lang.String r12 = "creation_timestamp ASC"
            java.lang.String r13 = "1"
            r10 = 0
            r11 = 0
            android.database.Cursor r15 = r5.query(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> Lc7 android.database.sqlite.SQLiteException -> Lc9
            boolean r0 = r15.moveToFirst()     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            if (r0 != 0) goto L8d
            r15.close()
            return r14
        L8d:
            long r0 = r15.getLong(r1)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r3 = 2
            byte[] r5 = r15.getBlob(r3)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r3 = 3
            java.lang.String r6 = r15.getString(r3)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r3 = 4
            java.lang.String r7 = r15.getString(r3)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r3 = 5
            int r8 = r15.getInt(r3)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r3 = 6
            int r9 = r15.getInt(r3)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r3 = 7
            long r10 = r15.getLong(r3)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r3 = 8
            long r12 = r15.getLong(r3)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r24 = r0
            r1 = r4
            r3 = r24
            com.google.android.gms.measurement.internal.zzpi r0 = r1.zza(r2, r3, r5, r6, r7, r8, r9, r10, r12)     // Catch: java.lang.Throwable -> Lc2 android.database.sqlite.SQLiteException -> Lc5
            r15.close()
            return r0
        Lc2:
            r0 = move-exception
            r14 = r15
            goto Lde
        Lc5:
            r0 = move-exception
            goto Lcb
        Lc7:
            r0 = move-exception
            goto Lde
        Lc9:
            r0 = move-exception
            r15 = r14
        Lcb:
            com.google.android.gms.measurement.internal.zzgo r1 = r26.zzj()     // Catch: java.lang.Throwable -> Lc2
            com.google.android.gms.measurement.internal.zzgq r1 = r1.zzg()     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r3 = "Error to querying MeasurementBatch from upload_queue. appId"
            r1.zza(r3, r2, r0)     // Catch: java.lang.Throwable -> Lc2
            if (r15 == 0) goto Ldd
            r15.close()
        Ldd:
            return r14
        Lde:
            if (r14 == 0) goto Le3
            r14.close()
        Le3:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.zzi(java.lang.String):com.google.android.gms.measurement.internal.zzpi");
    }

    public final List<zzog> zzj(String str) {
        Preconditions.checkNotEmpty(str);
        zzv();
        zzam();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m49783f_().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{str}, null, null, "rowid", null);
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                do {
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    arrayList.add(new zzog(string, cursorQuery.getLong(1), cursorQuery.getInt(2)));
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e14) {
                zzj().zzg().zza("Error querying trigger uris. appId", zzgo.zza(str), e14);
                List<zzog> list = Collections.EMPTY_LIST;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return list;
            }
        } finally {
        }
    }

    public final List<zzpo> zzk(String str) {
        String str2;
        Preconditions.checkNotEmpty(str);
        zzv();
        zzam();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m49783f_().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (true) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str3 = string2;
                    long j14 = cursorQuery.getLong(2);
                    Object objZza = zza(cursorQuery, 3);
                    if (objZza == null) {
                        zzj().zzg().zza("Read invalid user property value, ignoring it. appId", zzgo.zza(str));
                        str2 = str;
                    } else {
                        str2 = str;
                        try {
                            arrayList.add(new zzpo(str2, str3, string, j14, objZza));
                        } catch (SQLiteException e14) {
                            e = e14;
                            zzj().zzg().zza("Error querying user properties. appId", zzgo.zza(str2), e);
                            List<zzpo> list = Collections.EMPTY_LIST;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return list;
                        }
                    }
                    if (!cursorQuery.moveToNext()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                    str = str2;
                }
            } finally {
            }
        } catch (SQLiteException e15) {
            e = e15;
            str2 = str;
        }
    }

    public final Map<Integer, zzgf.zzm> zzl(String str) {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = m49783f_().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map<Integer, zzgf.zzm> map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                C1737a c1737a = new C1737a();
                do {
                    int i14 = cursorQuery.getInt(0);
                    try {
                        c1737a.put(Integer.valueOf(i14), (zzgf.zzm) ((com.google.android.gms.internal.measurement.zzkg) ((zzgf.zzm.zza) zzpj.zza(zzgf.zzm.zze(), cursorQuery.getBlob(1))).zzaj()));
                    } catch (IOException e14) {
                        zzj().zzg().zza("Failed to merge filter results. appId, audienceId, error", zzgo.zza(str), Integer.valueOf(i14), e14);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return c1737a;
            } catch (SQLiteException e15) {
                zzj().zzg().zza("Database error querying filter results. appId", zzgo.zza(str), e15);
                Map<Integer, zzgf.zzm> map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } finally {
        }
    }

    public final Map<Integer, List<zzfw.zzb>> zzm(String str) {
        Preconditions.checkNotEmpty(str);
        C1737a c1737a = new C1737a();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = m49783f_().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map<Integer, List<zzfw.zzb>> map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        zzfw.zzb zzbVar = (zzfw.zzb) ((com.google.android.gms.internal.measurement.zzkg) ((zzfw.zzb.zza) zzpj.zza(zzfw.zzb.zzc(), cursorQuery.getBlob(1))).zzaj());
                        if (zzbVar.zzk()) {
                            int i14 = cursorQuery.getInt(0);
                            List arrayList = (List) c1737a.get(Integer.valueOf(i14));
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                c1737a.put(Integer.valueOf(i14), arrayList);
                            }
                            arrayList.add(zzbVar);
                        }
                    } catch (IOException e14) {
                        zzj().zzg().zza("Failed to merge filter. appId", zzgo.zza(str), e14);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return c1737a;
            } catch (SQLiteException e15) {
                zzj().zzg().zza("Database error querying filters. appId", zzgo.zza(str), e15);
                Map<Integer, List<zzfw.zzb>> map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } finally {
        }
    }

    public final Map<Integer, List<Integer>> zzn(String str) {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        C1737a c1737a = new C1737a();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = m49783f_().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str, str});
                if (!cursorRawQuery.moveToFirst()) {
                    Map<Integer, List<Integer>> map = Collections.EMPTY_MAP;
                    cursorRawQuery.close();
                    return map;
                }
                do {
                    int i14 = cursorRawQuery.getInt(0);
                    List arrayList = (List) c1737a.get(Integer.valueOf(i14));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        c1737a.put(Integer.valueOf(i14), arrayList);
                    }
                    arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                } while (cursorRawQuery.moveToNext());
                cursorRawQuery.close();
                return c1737a;
            } catch (SQLiteException e14) {
                zzj().zzg().zza("Database error querying scoped filters. appId", zzgo.zza(str), e14);
                Map<Integer, List<Integer>> map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } catch (Throwable th4) {
            if (0 != 0) {
                cursor.close();
            }
            throw th4;
        }
    }

    public final void zzo(String str) throws IllegalStateException {
        zzbh zzbhVarZzd;
        zzj("events_snapshot", str);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m49783f_().query(Key.EVENTS, (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return;
                }
                do {
                    String string = cursorQuery.getString(0);
                    if (string != null && (zzbhVarZzd = zzd(str, string)) != null) {
                        zza("events_snapshot", zzbhVarZzd);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
            } catch (SQLiteException e14) {
                zzj().zzg().zza("Error creating snapshot. appId", zzgo.zza(str), e14);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzp(java.lang.String r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.zzp(java.lang.String):void");
    }

    public final void zzq() {
        zzam();
        m49783f_().beginTransaction();
    }

    public final void zzw() {
        int iDelete;
        zzv();
        zzam();
        if (zzab()) {
            long jZza = zzo().zza.zza();
            long jElapsedRealtime = zzb().elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jZza) > zzai.zzo()) {
                zzo().zza.zza(jElapsedRealtime);
                zzv();
                zzam();
                if (!zzab() || (iDelete = m49783f_().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(zzb().currentTimeMillis()), String.valueOf(zzai.zzm())})) <= 0) {
                    return;
                }
                zzj().zzq().zza("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
            }
        }
    }

    public final void zzx() {
        zzam();
        m49783f_().setTransactionSuccessful();
    }

    public final boolean zzy() {
        return zzb("select count(1) > 0 from raw_events", (String[]) null) != 0;
    }

    public final boolean zzz() {
        return zzb("select count(1) > 0 from queue where has_realtime = 1", (String[]) null) != 0;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x002d: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:10:0x002d */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle zzc(java.lang.String r6) throws java.lang.Throwable {
        /*
            r5 = this;
            r5.zzv()
            r5.zzam()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r5.m49783f_()     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String r2 = "select parameters from default_event_params where app_id=?"
            java.lang.String[] r3 = new java.lang.String[]{r6}     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            android.database.Cursor r1 = r1.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            if (r2 != 0) goto L31
            com.google.android.gms.measurement.internal.zzgo r6 = r5.zzj()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            com.google.android.gms.measurement.internal.zzgq r6 = r6.zzq()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            java.lang.String r2 = "Default event parameters not found"
            r6.zza(r2)     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            r1.close()
            return r0
        L2c:
            r5 = move-exception
            r0 = r1
            goto L84
        L2f:
            r6 = move-exception
            goto L71
        L31:
            r2 = 0
            byte[] r2 = r1.getBlob(r2)     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            com.google.android.gms.internal.measurement.zzgf$zzf$zza r3 = com.google.android.gms.internal.measurement.zzgf.zzf.zze()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f java.io.IOException -> L57
            com.google.android.gms.internal.measurement.zzlp r2 = com.google.android.gms.measurement.internal.zzpj.zza(r3, r2)     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f java.io.IOException -> L57
            com.google.android.gms.internal.measurement.zzgf$zzf$zza r2 = (com.google.android.gms.internal.measurement.zzgf.zzf.zza) r2     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f java.io.IOException -> L57
            com.google.android.gms.internal.measurement.zzlm r2 = r2.zzaj()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f java.io.IOException -> L57
            com.google.android.gms.internal.measurement.zzkg r2 = (com.google.android.gms.internal.measurement.zzkg) r2     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f java.io.IOException -> L57
            com.google.android.gms.internal.measurement.zzgf$zzf r2 = (com.google.android.gms.internal.measurement.zzgf.zzf) r2     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f java.io.IOException -> L57
            r5.mo49785h_()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            java.util.List r6 = r2.zzh()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            android.os.Bundle r5 = com.google.android.gms.measurement.internal.zzpj.zza(r6)     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            r1.close()
            return r5
        L57:
            r2 = move-exception
            com.google.android.gms.measurement.internal.zzgo r3 = r5.zzj()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            com.google.android.gms.measurement.internal.zzgq r3 = r3.zzg()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            java.lang.String r4 = "Failed to retrieve default event parameters. appId"
            java.lang.Object r6 = com.google.android.gms.measurement.internal.zzgo.zza(r6)     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            r3.zza(r4, r6, r2)     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            r1.close()
            return r0
        L6d:
            r5 = move-exception
            goto L84
        L6f:
            r6 = move-exception
            r1 = r0
        L71:
            com.google.android.gms.measurement.internal.zzgo r5 = r5.zzj()     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.measurement.internal.zzgq r5 = r5.zzg()     // Catch: java.lang.Throwable -> L2c
            java.lang.String r2 = "Error selecting default event parameters"
            r5.zza(r2, r6)     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L83
            r1.close()
        L83:
            return r0
        L84:
            if (r0 == 0) goto L89
            r0.close()
        L89:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.zzc(java.lang.String):android.os.Bundle");
    }

    public final int zza(String str, String str2) throws IllegalStateException {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzv();
        zzam();
        try {
            return m49783f_().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e14) {
            this.zzj().zzg().zza("Error deleting conditional property", zzgo.zza(str), this.zzi().zzc(str2), e14);
            return 0;
        }
    }

    public final boolean zzq(String str) {
        if (!zze().zza(zzbn.zzch)) {
            return false;
        }
        if (zze().zza(zzbn.zzcj)) {
            zzlu[] zzluVarArr = {zzlu.GOOGLE_SIGNAL};
            ArrayList arrayList = new ArrayList(1);
            for (int i14 = 0; i14 <= 0; i14++) {
                arrayList.add(Integer.valueOf(zzluVarArr[0].zza()));
            }
            String strZzb = zzb(arrayList);
            String strZzap = zzap();
            StringBuilder sb4 = new StringBuilder("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?");
            sb4.append(strZzb);
            sb4.append(" AND NOT ");
            sb4.append(strZzap);
            return zzb(sb4.toString(), new String[]{str}) != 0;
        }
        String strZzap2 = zzap();
        StringBuilder sb5 = new StringBuilder("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=? AND NOT ");
        sb5.append(strZzap2);
        return zzb(sb5.toString(), new String[]{str}) != 0;
    }

    public final Map<Integer, List<zzfw.zzb>> zzf(String str, String str2) {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        C1737a c1737a = new C1737a();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = m49783f_().query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{str, str2}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map<Integer, List<zzfw.zzb>> map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        zzfw.zzb zzbVar = (zzfw.zzb) ((com.google.android.gms.internal.measurement.zzkg) ((zzfw.zzb.zza) zzpj.zza(zzfw.zzb.zzc(), cursorQuery.getBlob(1))).zzaj());
                        int i14 = cursorQuery.getInt(0);
                        List arrayList = (List) c1737a.get(Integer.valueOf(i14));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            c1737a.put(Integer.valueOf(i14), arrayList);
                        }
                        arrayList.add(zzbVar);
                    } catch (IOException e14) {
                        zzj().zzg().zza("Failed to merge filter. appId", zzgo.zza(str), e14);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return c1737a;
            } catch (SQLiteException e15) {
                zzj().zzg().zza("Database error querying filters. appId", zzgo.zza(str), e15);
                Map<Integer, List<zzfw.zzb>> map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } finally {
        }
    }

    public final Map<Integer, List<zzfw.zze>> zzg(String str, String str2) {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        C1737a c1737a = new C1737a();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = m49783f_().query("property_filters", new String[]{"audience_id", "data"}, "app_id=? AND property_name=?", new String[]{str, str2}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map<Integer, List<zzfw.zze>> map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        zzfw.zze zzeVar = (zzfw.zze) ((com.google.android.gms.internal.measurement.zzkg) ((zzfw.zze.zza) zzpj.zza(zzfw.zze.zzc(), cursorQuery.getBlob(1))).zzaj());
                        int i14 = cursorQuery.getInt(0);
                        List arrayList = (List) c1737a.get(Integer.valueOf(i14));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            c1737a.put(Integer.valueOf(i14), arrayList);
                        }
                        arrayList.add(zzeVar);
                    } catch (IOException e14) {
                        zzj().zzg().zza("Failed to merge filter", zzgo.zza(str), e14);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return c1737a;
            } catch (SQLiteException e15) {
                zzj().zzg().zza("Database error querying filters. appId", zzgo.zza(str), e15);
                Map<Integer, List<zzfw.zze>> map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } finally {
        }
    }

    public final void zzh(String str, String str2) throws IllegalStateException {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzv();
        zzam();
        try {
            m49783f_().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Error deleting user property. appId", zzgo.zza(str), zzi().zzc(str2), e14);
        }
    }

    public final void zzr() {
        zzam();
        m49783f_().endTransaction();
    }

    public final long zza(String str) throws IllegalStateException {
        Preconditions.checkNotEmpty(str);
        zzv();
        zzam();
        try {
            return m49783f_().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, zze().zzb(str, zzbn.zzp))))});
        } catch (SQLiteException e14) {
            this.zzj().zzg().zza("Error deleting over the limit events. appId", zzgo.zza(str), e14);
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzag zzc(java.lang.String r24, java.lang.String r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.zzc(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.zzag");
    }

    private final void zzj(String str, String str2) throws IllegalStateException {
        Preconditions.checkNotEmpty(str2);
        zzv();
        zzam();
        try {
            m49783f_().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Error deleting snapshot. appId", zzgo.zza(str2), e14);
        }
    }

    public final zzpo zze(String str, String str2) {
        Throwable th4;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzv();
        zzam();
        Cursor cursor = null;
        try {
            cursorQuery = m49783f_().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j14 = cursorQuery.getLong(0);
                    Object objZza = zza(cursorQuery, 1);
                    if (objZza == null) {
                        cursorQuery.close();
                        return null;
                    }
                    str3 = str;
                    str4 = str2;
                    try {
                        zzpo zzpoVar = new zzpo(str3, cursorQuery.getString(2), str4, j14, objZza);
                        if (cursorQuery.moveToNext()) {
                            zzj().zzg().zza("Got multiple records for user property, expected one. appId", zzgo.zza(str3));
                        }
                        cursorQuery.close();
                        return zzpoVar;
                    } catch (SQLiteException e14) {
                        e = e14;
                        sQLiteException = e;
                        zzj().zzg().zza("Error querying user property. appId", zzgo.zza(str3), zzi().zzc(str4), sQLiteException);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                } catch (SQLiteException e15) {
                    e = e15;
                    str3 = str;
                    str4 = str2;
                }
            } catch (Throwable th5) {
                th4 = th5;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                    throw th4;
                }
                throw th4;
            }
        } catch (SQLiteException e16) {
            str3 = str;
            str4 = str2;
            sQLiteException = e16;
            cursorQuery = null;
        } catch (Throwable th6) {
            th4 = th6;
        }
    }

    public final long zza(zzgf.zzk zzkVar) throws IllegalStateException, IOException {
        zzv();
        zzam();
        Preconditions.checkNotNull(zzkVar);
        Preconditions.checkNotEmpty(zzkVar.zzab());
        byte[] bArrZzce = zzkVar.zzce();
        long jZza = mo49785h_().zza(bArrZzce);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzkVar.zzab());
        contentValues.put("metadata_fingerprint", Long.valueOf(jZza));
        contentValues.put(Key.METADATA, bArrZzce);
        try {
            m49783f_().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return jZza;
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Error storing raw event metadata. appId", zzgo.zza(zzkVar.zzab()), e14);
            throw e14;
        }
    }

    public final boolean zzi(String str, String str2) {
        return zzb("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    public final long zzb(String str) {
        Preconditions.checkNotEmpty(str);
        return zza("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    private final long zzb(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = m49783f_().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    long j14 = cursorRawQuery.getLong(0);
                    cursorRawQuery.close();
                    return j14;
                }
                throw new SQLiteException("Database returned empty set");
            } catch (SQLiteException e14) {
                zzj().zzg().zza("Database error", str, e14);
                throw e14;
            }
        } catch (Throwable th4) {
            if (0 != 0) {
                cursor.close();
            }
            throw th4;
        }
    }

    public final long zza(String str, zzgf.zzj zzjVar, String str2, Map<String, String> map, zzlu zzluVar, Long l14) throws IllegalStateException {
        int iDelete;
        zzv();
        zzam();
        Preconditions.checkNotNull(zzjVar);
        Preconditions.checkNotEmpty(str);
        if (!zze().zza(zzbn.zzch)) {
            return -1L;
        }
        zzv();
        zzam();
        if (zzab()) {
            long jZza = zzo().zzb.zza();
            long jElapsedRealtime = zzb().elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jZza) > zzai.zzo()) {
                zzo().zzb.zza(jElapsedRealtime);
                zzv();
                zzam();
                if (zzab() && (iDelete = m49783f_().delete("upload_queue", zzap(), new String[0])) > 0) {
                    zzj().zzq().zza("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(iDelete));
                }
                if (zze().zza(zzbn.zzcj)) {
                    zzr(str);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(entry.getKey() + "=" + entry.getValue());
        }
        byte[] bArrZzce = zzjVar.zzce();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("measurement_batch", bArrZzce);
        contentValues.put("upload_uri", str2);
        StringBuilder sb4 = new StringBuilder();
        int size = arrayList.size();
        if (size > 0) {
            sb4.append((CharSequence) arrayList.get(0));
            int i14 = 1;
            while (i14 < size) {
                sb4.append((CharSequence) "\r\n");
                Object obj = arrayList.get(i14);
                i14++;
                sb4.append((CharSequence) obj);
            }
        }
        contentValues.put("upload_headers", sb4.toString());
        contentValues.put("upload_type", Integer.valueOf(zzluVar.zza()));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.valueOf(zzb().currentTimeMillis()));
        contentValues.put(GoogleEngageErrorHandler.RETRY_COUNT, (Integer) 0);
        if (l14 != null) {
            contentValues.put("associated_row_id", l14);
        }
        try {
            long jInsert = m49783f_().insert("upload_queue", null, contentValues);
            if (jInsert != -1) {
                return jInsert;
            }
            zzj().zzg().zza("Failed to insert MeasurementBatch (got -1) to upload_queue. appId", str);
            return jInsert;
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Error storing MeasurementBatch to upload_queue. appId", str, e14);
            return -1L;
        }
    }

    private final zzgf.zzk zzb(String str, long j14) throws Throwable {
        SQLiteException sQLiteException;
        zzgf.zzk zzkVar;
        Throwable th4;
        Cursor cursorQuery;
        Cursor cursor = null;
        try {
            try {
                cursorQuery = m49783f_().query("raw_events_metadata", new String[]{Key.METADATA}, "app_id = ? and metadata_fingerprint = ?", new String[]{str, Long.toString(j14)}, null, null, "rowid", "2");
            } catch (Throwable th5) {
                th4 = th5;
            }
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        zzj().zzg().zza("Raw event metadata record is missing. appId", zzgo.zza(str));
                        cursorQuery.close();
                        return null;
                    }
                    try {
                        zzgf.zzk zzkVar2 = (zzgf.zzk) ((com.google.android.gms.internal.measurement.zzkg) ((zzgf.zzk.zza) zzpj.zza(zzgf.zzk.zzx(), cursorQuery.getBlob(0))).zzaj());
                        try {
                            if (cursorQuery.moveToNext()) {
                                zzj().zzr().zza("Get multiple raw event metadata records, expected one. appId", zzgo.zza(str));
                            }
                            cursorQuery.close();
                            cursorQuery.close();
                            return zzkVar2;
                        } catch (SQLiteException e14) {
                            cursor = cursorQuery;
                            zzkVar = zzkVar2;
                            sQLiteException = e14;
                            zzj().zzg().zza("Data loss. Error selecting raw event. appId", zzgo.zza(str), sQLiteException);
                            if (cursor != null) {
                                cursor.close();
                            }
                            return zzkVar;
                        }
                    } catch (IOException e15) {
                        zzj().zzg().zza("Data loss. Failed to merge raw event metadata. appId", zzgo.zza(str), e15);
                        cursorQuery.close();
                        return null;
                    }
                } catch (SQLiteException e16) {
                    sQLiteException = e16;
                    cursor = cursorQuery;
                    zzkVar = null;
                }
            } catch (Throwable th6) {
                th4 = th6;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                    throw th4;
                }
                throw th4;
            }
        } catch (SQLiteException e17) {
            sQLiteException = e17;
            zzkVar = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.google.android.gms.measurement.internal.zzbh zzc(java.lang.String r29, java.lang.String r30, java.lang.String r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.zzc(java.lang.String, java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.zzbh");
    }

    public final zzbh zzd(String str, String str2) {
        return zzc(Key.EVENTS, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String zzb(long r4) throws java.lang.Throwable {
        /*
            r3 = this;
            r3.zzv()
            r3.zzam()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r3.m49783f_()     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L40
            java.lang.String r2 = "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;"
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L40
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L40
            android.database.Cursor r4 = r1.rawQuery(r2, r4)     // Catch: java.lang.Throwable -> L3e android.database.sqlite.SQLiteException -> L40
            boolean r5 = r4.moveToFirst()     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            if (r5 != 0) goto L35
            com.google.android.gms.measurement.internal.zzgo r5 = r3.zzj()     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            com.google.android.gms.measurement.internal.zzgq r5 = r5.zzq()     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            java.lang.String r1 = "No expired configs for apps with pending events"
            r5.zza(r1)     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            r4.close()
            return r0
        L30:
            r3 = move-exception
            r0 = r4
            goto L55
        L33:
            r5 = move-exception
            goto L42
        L35:
            r5 = 0
            java.lang.String r3 = r4.getString(r5)     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            r4.close()
            return r3
        L3e:
            r3 = move-exception
            goto L55
        L40:
            r5 = move-exception
            r4 = r0
        L42:
            com.google.android.gms.measurement.internal.zzgo r3 = r3.zzj()     // Catch: java.lang.Throwable -> L30
            com.google.android.gms.measurement.internal.zzgq r3 = r3.zzg()     // Catch: java.lang.Throwable -> L30
            java.lang.String r1 = "Error selecting expired configs"
            r3.zza(r1, r5)     // Catch: java.lang.Throwable -> L30
            if (r4 == 0) goto L54
            r4.close()
        L54:
            return r0
        L55:
            if (r0 == 0) goto L5a
            r0.close()
        L5a:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.zzb(long):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zza(String str, String[] strArr, long j14) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = m49783f_().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    long j15 = cursorRawQuery.getLong(0);
                    cursorRawQuery.close();
                    return j15;
                }
                cursorRawQuery.close();
                return j14;
            } catch (SQLiteException e14) {
                this.zzj().zzg().zza("Database error", str, e14);
                throw e14;
            }
        } catch (Throwable th4) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th4;
        }
    }

    private static String zzb(List<Integer> list) {
        if (list.isEmpty()) {
            return "";
        }
        return String.format(" AND (upload_type IN (%s))", TextUtils.join(", ", list));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x009c, code lost:
    
        zzj().zzg().zza("Read more than the max allowed user properties, ignoring excess", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.google.android.gms.measurement.internal.zzpo> zzb(java.lang.String r18, java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.zzb(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0031: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:10:0x0031 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair<com.google.android.gms.internal.measurement.zzgf.zzf, java.lang.Long> zza(java.lang.String r6, java.lang.Long r7) throws java.lang.Throwable {
        /*
            r5 = this;
            r5.zzv()
            r5.zzam()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r5.m49783f_()     // Catch: java.lang.Throwable -> L73 android.database.sqlite.SQLiteException -> L75
            java.lang.String r2 = "select main_event, children_to_process from main_event_params where app_id=? and event_id=?"
            java.lang.String r3 = java.lang.String.valueOf(r7)     // Catch: java.lang.Throwable -> L73 android.database.sqlite.SQLiteException -> L75
            java.lang.String[] r3 = new java.lang.String[]{r6, r3}     // Catch: java.lang.Throwable -> L73 android.database.sqlite.SQLiteException -> L75
            android.database.Cursor r1 = r1.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> L73 android.database.sqlite.SQLiteException -> L75
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            if (r2 != 0) goto L35
            com.google.android.gms.measurement.internal.zzgo r6 = r5.zzj()     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            com.google.android.gms.measurement.internal.zzgq r6 = r6.zzq()     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            java.lang.String r7 = "Main event not found"
            r6.zza(r7)     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            r1.close()
            return r0
        L30:
            r5 = move-exception
            r0 = r1
            goto L8a
        L33:
            r6 = move-exception
            goto L77
        L35:
            r2 = 0
            byte[] r2 = r1.getBlob(r2)     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            r3 = 1
            long r3 = r1.getLong(r3)     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            com.google.android.gms.internal.measurement.zzgf$zzf$zza r4 = com.google.android.gms.internal.measurement.zzgf.zzf.zze()     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33 java.io.IOException -> L5d
            com.google.android.gms.internal.measurement.zzlp r2 = com.google.android.gms.measurement.internal.zzpj.zza(r4, r2)     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33 java.io.IOException -> L5d
            com.google.android.gms.internal.measurement.zzgf$zzf$zza r2 = (com.google.android.gms.internal.measurement.zzgf.zzf.zza) r2     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33 java.io.IOException -> L5d
            com.google.android.gms.internal.measurement.zzlm r2 = r2.zzaj()     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33 java.io.IOException -> L5d
            com.google.android.gms.internal.measurement.zzkg r2 = (com.google.android.gms.internal.measurement.zzkg) r2     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33 java.io.IOException -> L5d
            com.google.android.gms.internal.measurement.zzgf$zzf r2 = (com.google.android.gms.internal.measurement.zzgf.zzf) r2     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33 java.io.IOException -> L5d
            android.util.Pair r5 = android.util.Pair.create(r2, r3)     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            r1.close()
            return r5
        L5d:
            r2 = move-exception
            com.google.android.gms.measurement.internal.zzgo r3 = r5.zzj()     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            com.google.android.gms.measurement.internal.zzgq r3 = r3.zzg()     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            java.lang.String r4 = "Failed to merge main event. appId, eventId"
            java.lang.Object r6 = com.google.android.gms.measurement.internal.zzgo.zza(r6)     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            r3.zza(r4, r6, r7, r2)     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            r1.close()
            return r0
        L73:
            r5 = move-exception
            goto L8a
        L75:
            r6 = move-exception
            r1 = r0
        L77:
            com.google.android.gms.measurement.internal.zzgo r5 = r5.zzj()     // Catch: java.lang.Throwable -> L30
            com.google.android.gms.measurement.internal.zzgq r5 = r5.zzg()     // Catch: java.lang.Throwable -> L30
            java.lang.String r7 = "Error selecting main event"
            r5.zza(r7, r6)     // Catch: java.lang.Throwable -> L30
            if (r1 == 0) goto L89
            r1.close()
        L89:
            return r0
        L8a:
            if (r0 == 0) goto L8f
            r0.close()
        L8f:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.zza(java.lang.String, java.lang.Long):android.util.Pair");
    }

    public final zzas zza(long j14, String str, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24) {
        return zza(j14, str, 1L, false, false, z16, false, z18, z19, z24);
    }

    public final zzas zza(long j14, String str, long j15, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24) {
        Preconditions.checkNotEmpty(str);
        zzv();
        zzam();
        String[] strArr = {str};
        zzas zzasVar = new zzas();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM49783f_ = m49783f_();
                Cursor cursorQuery = sQLiteDatabaseM49783f_.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    zzj().zzr().zza("Not updating daily counts, app is not known. appId", zzgo.zza(str));
                    cursorQuery.close();
                    return zzasVar;
                }
                if (cursorQuery.getLong(0) == j14) {
                    zzasVar.zzb = cursorQuery.getLong(1);
                    zzasVar.zza = cursorQuery.getLong(2);
                    zzasVar.zzc = cursorQuery.getLong(3);
                    zzasVar.zzd = cursorQuery.getLong(4);
                    zzasVar.zze = cursorQuery.getLong(5);
                    zzasVar.zzf = cursorQuery.getLong(6);
                    zzasVar.zzg = cursorQuery.getLong(7);
                }
                if (z14) {
                    zzasVar.zzb += j15;
                }
                if (z15) {
                    zzasVar.zza += j15;
                }
                if (z16) {
                    zzasVar.zzc += j15;
                }
                if (z17) {
                    zzasVar.zzd += j15;
                }
                if (z18) {
                    zzasVar.zze += j15;
                }
                if (z19) {
                    zzasVar.zzf += j15;
                }
                if (z24) {
                    zzasVar.zzg += j15;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j14));
                contentValues.put("daily_public_events_count", Long.valueOf(zzasVar.zza));
                contentValues.put("daily_events_count", Long.valueOf(zzasVar.zzb));
                contentValues.put("daily_conversions_count", Long.valueOf(zzasVar.zzc));
                contentValues.put("daily_error_events_count", Long.valueOf(zzasVar.zzd));
                contentValues.put("daily_realtime_events_count", Long.valueOf(zzasVar.zze));
                contentValues.put("daily_realtime_dcu_count", Long.valueOf(zzasVar.zzf));
                contentValues.put("daily_registered_triggers_count", Long.valueOf(zzasVar.zzg));
                sQLiteDatabaseM49783f_.update("apps", contentValues, "app_id=?", strArr);
                cursorQuery.close();
                return zzasVar;
            } catch (SQLiteException e14) {
                zzj().zzg().zza("Error updating daily counts. appId", zzgo.zza(str), e14);
                if (0 != 0) {
                    cursor.close();
                }
                return zzasVar;
            }
        } finally {
        }
    }

    public final void zzb(Long l14) throws IllegalStateException, SQLException {
        zzv();
        zzam();
        Preconditions.checkNotNull(l14);
        if (zze().zza(zzbn.zzch) && zzab()) {
            if (zzb("SELECT COUNT(1) FROM upload_queue WHERE rowid = " + l14 + " AND retry_count =  2147483647 LIMIT 1", (String[]) null) > 0) {
                zzj().zzr().zza("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                m49783f_().execSQL("UPDATE upload_queue SET retry_count = retry_count + 1 WHERE rowid = " + l14 + " AND retry_count < 2147483647");
            } catch (SQLiteException e14) {
                zzj().zzg().zza("Error incrementing retry count. error", e14);
            }
        }
    }

    public final void zzb(String str, zzjj zzjjVar) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(zzjjVar);
        zzv();
        zzam();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", zzjjVar.zzf());
        contentValues.put("consent_source", Integer.valueOf(zzjjVar.zza()));
        zza("consent_settings", "app_id", contentValues);
    }

    private final boolean zzb(String str, List<Integer> list) throws IllegalStateException {
        Preconditions.checkNotEmpty(str);
        zzam();
        zzv();
        SQLiteDatabase sQLiteDatabaseM49783f_ = m49783f_();
        try {
            long jZzb = zzb("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int iMax = Math.max(0, Math.min(2000, zze().zzb(str, zzbn.zzap)));
            if (jZzb <= iMax) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (int i14 = 0; i14 < list.size(); i14++) {
                Integer num = list.get(i14);
                if (num == null) {
                    return false;
                }
                arrayList.add(Integer.toString(num.intValue()));
            }
            String str2 = "(" + TextUtils.join(",", arrayList) + ")";
            StringBuilder sb4 = new StringBuilder("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
            sb4.append(str2);
            sb4.append(" order by rowid desc limit -1 offset ?)");
            return sQLiteDatabaseM49783f_.delete("audience_filter_values", sb4.toString(), new String[]{str, Integer.toString(iMax)}) > 0;
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Database error querying filters. appId", zzgo.zza(str), e14);
            return false;
        }
    }

    private final zzpi zza(String str, long j14, byte[] bArr, String str2, String str3, int i14, int i15, long j15, long j16) throws IllegalStateException {
        zzlu zzluVar;
        if (TextUtils.isEmpty(str2)) {
            zzj().zzc().zza("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            zzgf.zzj.zzb zzbVar = (zzgf.zzj.zzb) zzpj.zza(zzgf.zzj.zzb(), bArr);
            zzlu[] zzluVarArrValues = zzlu.values();
            int length = zzluVarArrValues.length;
            int i16 = 0;
            while (true) {
                if (i16 < length) {
                    zzluVar = zzluVarArrValues[i16];
                    if (zzluVar.zza() == i14) {
                        break;
                    }
                    i16++;
                } else {
                    zzluVar = zzlu.UNKNOWN;
                    break;
                }
            }
            if (zzluVar != zzlu.GOOGLE_SIGNAL && zzluVar != zzlu.GOOGLE_SIGNAL_PENDING && i15 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator<zzgf.zzk> it = zzbVar.zzd().iterator();
                while (it.hasNext()) {
                    zzgf.zzk.zza zzaVarZzch = it.next().zzch();
                    zzaVarZzch.zzi(i15);
                    arrayList.add((zzgf.zzk) ((com.google.android.gms.internal.measurement.zzkg) zzaVarZzch.zzaj()));
                }
                zzbVar.zzb();
                zzbVar.zza(arrayList);
            }
            HashMap map = new HashMap();
            if (str3 != null) {
                String[] strArrSplit = str3.split("\r\n");
                int length2 = strArrSplit.length;
                int i17 = 0;
                while (true) {
                    if (i17 >= length2) {
                        break;
                    }
                    String str4 = strArrSplit[i17];
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] strArrSplit2 = str4.split("=", 2);
                    if (strArrSplit2.length != 2) {
                        zzj().zzg().zza("Invalid upload header: ", str4);
                        break;
                    }
                    map.put(strArrSplit2[0], strArrSplit2[1]);
                    i17++;
                }
            }
            return new zzph().zzc(j14).zza((zzgf.zzj) ((com.google.android.gms.internal.measurement.zzkg) zzbVar.zzaj())).zza(str2).zza(map).zza(zzluVar).zzb(j15).zza(j16).zza();
        } catch (IOException e14) {
            this.zzj().zzg().zza("Failed to queued MeasurementBatch from upload_queue. appId", str, e14);
            return null;
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x008a: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:16:0x008a */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzpi zza(long r17) throws java.lang.Throwable {
        /*
            r16 = this;
            com.google.android.gms.measurement.internal.zzai r0 = r16.zze()
            com.google.android.gms.measurement.internal.zzfx<java.lang.Boolean> r1 = com.google.android.gms.measurement.internal.zzbn.zzcj
            boolean r0 = r0.zza(r1)
            r1 = 0
            if (r0 != 0) goto Le
            return r1
        Le:
            r16.zzv()
            r16.zzam()
            android.database.sqlite.SQLiteDatabase r2 = r16.m49783f_()     // Catch: java.lang.Throwable -> L8e android.database.sqlite.SQLiteException -> L90
            java.lang.String r3 = "upload_queue"
            java.lang.String r4 = "rowId"
            java.lang.String r5 = "app_id"
            java.lang.String r6 = "measurement_batch"
            java.lang.String r7 = "upload_uri"
            java.lang.String r8 = "upload_headers"
            java.lang.String r9 = "upload_type"
            java.lang.String r10 = "retry_count"
            java.lang.String r11 = "creation_timestamp"
            java.lang.String r12 = "associated_row_id"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7, r8, r9, r10, r11, r12}     // Catch: java.lang.Throwable -> L8e android.database.sqlite.SQLiteException -> L90
            java.lang.String r5 = "rowId=?"
            java.lang.String r0 = java.lang.String.valueOf(r17)     // Catch: java.lang.Throwable -> L8e android.database.sqlite.SQLiteException -> L90
            java.lang.String[] r6 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L8e android.database.sqlite.SQLiteException -> L90
            java.lang.String r10 = "1"
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L8e android.database.sqlite.SQLiteException -> L90
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L89 android.database.sqlite.SQLiteException -> L8c
            if (r0 != 0) goto L4d
            r2.close()
            return r1
        L4d:
            r0 = 1
            java.lang.String r0 = r2.getString(r0)     // Catch: java.lang.Throwable -> L89 android.database.sqlite.SQLiteException -> L8c
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)     // Catch: java.lang.Throwable -> L89 android.database.sqlite.SQLiteException -> L8c
            r4 = r0
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L89 android.database.sqlite.SQLiteException -> L8c
            r0 = 2
            byte[] r7 = r2.getBlob(r0)     // Catch: java.lang.Throwable -> L89 android.database.sqlite.SQLiteException -> L8c
            r0 = 3
            java.lang.String r8 = r2.getString(r0)     // Catch: java.lang.Throwable -> L89 android.database.sqlite.SQLiteException -> L8c
            r0 = 4
            java.lang.String r9 = r2.getString(r0)     // Catch: java.lang.Throwable -> L89 android.database.sqlite.SQLiteException -> L8c
            r0 = 5
            int r10 = r2.getInt(r0)     // Catch: java.lang.Throwable -> L89 android.database.sqlite.SQLiteException -> L8c
            r0 = 6
            int r11 = r2.getInt(r0)     // Catch: java.lang.Throwable -> L89 android.database.sqlite.SQLiteException -> L8c
            r0 = 7
            long r12 = r2.getLong(r0)     // Catch: java.lang.Throwable -> L89 android.database.sqlite.SQLiteException -> L8c
            r0 = 8
            long r14 = r2.getLong(r0)     // Catch: java.lang.Throwable -> L89 android.database.sqlite.SQLiteException -> L8c
            r3 = r16
            r5 = r17
            com.google.android.gms.measurement.internal.zzpi r0 = r3.zza(r4, r5, r7, r8, r9, r10, r11, r12, r14)     // Catch: java.lang.Throwable -> L89 android.database.sqlite.SQLiteException -> L8c
            r2.close()
            return r0
        L89:
            r0 = move-exception
            r1 = r2
            goto La9
        L8c:
            r0 = move-exception
            goto L92
        L8e:
            r0 = move-exception
            goto La9
        L90:
            r0 = move-exception
            r2 = r1
        L92:
            com.google.android.gms.measurement.internal.zzgo r3 = r16.zzj()     // Catch: java.lang.Throwable -> L89
            com.google.android.gms.measurement.internal.zzgq r3 = r3.zzg()     // Catch: java.lang.Throwable -> L89
            java.lang.String r4 = "Error to querying MeasurementBatch from upload_queue. rowId"
            java.lang.Long r5 = java.lang.Long.valueOf(r17)     // Catch: java.lang.Throwable -> L89
            r3.zza(r4, r5, r0)     // Catch: java.lang.Throwable -> L89
            if (r2 == 0) goto La8
            r2.close()
        La8:
            return r1
        La9:
            if (r1 == 0) goto Lae
            r1.close()
        Lae:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.zza(long):com.google.android.gms.measurement.internal.zzpi");
    }

    private final Object zza(Cursor cursor, int i14) throws IllegalStateException {
        int type = cursor.getType(i14);
        if (type == 0) {
            zzj().zzg().zza("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i14));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i14));
        }
        if (type == 3) {
            return cursor.getString(i14);
        }
        if (type != 4) {
            zzj().zzg().zza("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        zzj().zzg().zza("Loaded invalid blob type value, ignoring it");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final <T> T zza(java.lang.String r3, java.lang.String[] r4, com.google.android.gms.measurement.internal.zzaw<T> r5) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r2.m49783f_()     // Catch: java.lang.Throwable -> L2d android.database.sqlite.SQLiteException -> L2f
            android.database.Cursor r3 = r1.rawQuery(r3, r4)     // Catch: java.lang.Throwable -> L2d android.database.sqlite.SQLiteException -> L2f
            boolean r4 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L23
            if (r4 != 0) goto L25
            com.google.android.gms.measurement.internal.zzgo r4 = r2.zzj()     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L23
            com.google.android.gms.measurement.internal.zzgq r4 = r4.zzq()     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L23
            java.lang.String r5 = "No data found"
            r4.zza(r5)     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L23
            r3.close()
            return r0
        L20:
            r2 = move-exception
            r0 = r3
            goto L44
        L23:
            r4 = move-exception
            goto L31
        L25:
            java.lang.Object r2 = r5.zza(r3)     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L23
            r3.close()
            return r2
        L2d:
            r2 = move-exception
            goto L44
        L2f:
            r4 = move-exception
            r3 = r0
        L31:
            com.google.android.gms.measurement.internal.zzgo r2 = r2.zzj()     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.measurement.internal.zzgq r2 = r2.zzg()     // Catch: java.lang.Throwable -> L20
            java.lang.String r5 = "Error querying database."
            r2.zza(r5, r4)     // Catch: java.lang.Throwable -> L20
            if (r3 == 0) goto L43
            r3.close()
        L43:
            return r0
        L44:
            if (r0 == 0) goto L49
            r0.close()
        L49:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.zza(java.lang.String, java.lang.String[], com.google.android.gms.measurement.internal.zzaw):java.lang.Object");
    }

    private final String zza(String str, String[] strArr, String str2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = m49783f_().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    String string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                    return string;
                }
                cursorRawQuery.close();
                return str2;
            } catch (SQLiteException e14) {
                this.zzj().zzg().zza("Database error", str, e14);
                throw e14;
            }
        } catch (Throwable th4) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th4;
        }
    }

    public final List<Pair<zzgf.zzk, Long>> zza(String str, int i14, int i15) {
        byte[] bArrZzc;
        long jZzc;
        long jZzc2;
        zzv();
        zzam();
        int i16 = 1;
        Preconditions.checkArgument(i14 > 0);
        Preconditions.checkArgument(i15 > 0);
        Preconditions.checkNotEmpty(str);
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = m49783f_().query("queue", new String[]{"rowid", "data", GoogleEngageErrorHandler.RETRY_COUNT}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i14));
                if (!cursorQuery.moveToFirst()) {
                    List<Pair<zzgf.zzk, Long>> list = Collections.EMPTY_LIST;
                    cursorQuery.close();
                    return list;
                }
                ArrayList arrayList = new ArrayList();
                int length = 0;
                while (true) {
                    long j14 = cursorQuery.getLong(0);
                    try {
                        bArrZzc = mo49785h_().zzc(cursorQuery.getBlob(i16));
                    } catch (IOException e14) {
                        zzj().zzg().zza("Failed to unzip queued bundle. appId", zzgo.zza(str), e14);
                    }
                    if (!arrayList.isEmpty() && bArrZzc.length + length > i15) {
                        break;
                    }
                    try {
                        zzgf.zzk.zza zzaVar = (zzgf.zzk.zza) zzpj.zza(zzgf.zzk.zzx(), bArrZzc);
                        if (!arrayList.isEmpty()) {
                            zzgf.zzk zzkVar = (zzgf.zzk) ((Pair) arrayList.get(0)).first;
                            zzgf.zzk zzkVar2 = (zzgf.zzk) ((com.google.android.gms.internal.measurement.zzkg) zzaVar.zzaj());
                            if (!zzkVar.zzag().equals(zzkVar2.zzag()) || !zzkVar.zzaf().equals(zzkVar2.zzaf()) || zzkVar.zzaw() != zzkVar2.zzaw() || !zzkVar.zzah().equals(zzkVar2.zzah())) {
                                break;
                            }
                            Iterator<zzgf.zzp> it = zzkVar.zzau().iterator();
                            while (true) {
                                jZzc = -1;
                                if (!it.hasNext()) {
                                    jZzc2 = -1;
                                    break;
                                }
                                zzgf.zzp next = it.next();
                                if ("_npa".equals(next.zzg())) {
                                    jZzc2 = next.zzc();
                                    break;
                                }
                            }
                            Iterator<zzgf.zzp> it4 = zzkVar2.zzau().iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    break;
                                }
                                zzgf.zzp next2 = it4.next();
                                if ("_npa".equals(next2.zzg())) {
                                    jZzc = next2.zzc();
                                    break;
                                }
                            }
                            if (jZzc2 != jZzc) {
                                break;
                            }
                        }
                        if (!cursorQuery.isNull(2)) {
                            zzaVar.zzi(cursorQuery.getInt(2));
                        }
                        length += bArrZzc.length;
                        arrayList.add(Pair.create((zzgf.zzk) ((com.google.android.gms.internal.measurement.zzkg) zzaVar.zzaj()), Long.valueOf(j14)));
                    } catch (IOException e15) {
                        zzj().zzg().zza("Failed to merge queued bundle. appId", zzgo.zza(str), e15);
                    }
                    if (!cursorQuery.moveToNext() || length > i15) {
                        break;
                    }
                    i16 = 1;
                }
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e16) {
                zzj().zzg().zza("Error querying bundles. appId", zzgo.zza(str), e16);
                List<Pair<zzgf.zzk, Long>> list2 = Collections.EMPTY_LIST;
                if (0 != 0) {
                    cursor.close();
                }
                return list2;
            }
        } catch (Throwable th4) {
            if (0 != 0) {
                cursor.close();
            }
            throw th4;
        }
    }

    public final List<zzag> zza(String str, String str2, String str3) {
        Preconditions.checkNotEmpty(str);
        zzv();
        zzam();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb4 = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb4.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(str3 + "*");
            sb4.append(" and name glob ?");
        }
        return zza(sb4.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0050, code lost:
    
        zzj().zzg().zza("Read more than the max allowed conditional properties, ignoring extra", 1000);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.google.android.gms.measurement.internal.zzag> zza(java.lang.String r21, java.lang.String[] r22) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzar.zza(java.lang.String, java.lang.String[]):java.util.List");
    }

    public final List<zzpi> zza(String str, zzop zzopVar, int i14) {
        if (!zze().zza(zzbn.zzcj)) {
            return Collections.EMPTY_LIST;
        }
        Preconditions.checkNotEmpty(str);
        zzv();
        zzam();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m49783f_().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", GoogleEngageErrorHandler.RETRY_COUNT, AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, "associated_row_id"}, "app_id=?" + zzb(zzopVar.zza) + " AND NOT " + zzap(), new String[]{str}, null, null, "creation_timestamp ASC", i14 > 0 ? String.valueOf(i14) : null);
                ArrayList arrayList = new ArrayList();
                while (cursorQuery.moveToNext()) {
                    zzpi zzpiVarZza = zza(str, cursorQuery.getLong(0), cursorQuery.getBlob(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getInt(5), cursorQuery.getInt(6), cursorQuery.getLong(7), cursorQuery.getLong(8));
                    if (zzpiVarZza != null) {
                        arrayList.add(zzpiVarZza);
                    }
                }
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e14) {
                zzj().zzg().zza("Error to querying MeasurementBatch from upload_queue. appId", str, e14);
                List<zzpi> list = Collections.EMPTY_LIST;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return list;
            }
        } catch (Throwable th4) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th4;
        }
    }

    public final void zza(String str, Long l14, String str2, Bundle bundle) {
        zzax zzaxVar;
        zzgf.zzk zzkVarZzb;
        zzar zzarVar = this;
        String str3 = str;
        Preconditions.checkNotNull(bundle);
        zzarVar.zzv();
        zzarVar.zzam();
        if (zzarVar.zze().zza(zzbn.zzcz) && l14 != null) {
            zzaxVar = new zzax(zzarVar, str3, l14.longValue());
        } else {
            zzaxVar = new zzax(zzarVar, str3);
        }
        zzax zzaxVar2 = zzaxVar;
        List<zzav> listZza = zzaxVar2.zza();
        while (!listZza.isEmpty()) {
            for (zzav zzavVar : listZza) {
                if (!TextUtils.isEmpty(str2) && (zzkVarZzb = zzarVar.zzb(str3, zzavVar.zzb)) != null) {
                    Iterator<zzgf.zzp> it = zzkVarZzb.zzau().iterator();
                    while (it.hasNext()) {
                        if (it.next().zzg().equals(str2)) {
                            break;
                        }
                    }
                }
                zzpj zzpjVarMo49785h_ = zzarVar.mo49785h_();
                zzgf.zzf zzfVar = zzavVar.zzd;
                Bundle bundle2 = new Bundle();
                for (zzgf.zzh zzhVar : zzfVar.zzh()) {
                    if (zzhVar.zzj()) {
                        bundle2.putDouble(zzhVar.zzg(), zzhVar.zza());
                    } else if (zzhVar.zzk()) {
                        bundle2.putFloat(zzhVar.zzg(), zzhVar.zzb());
                    } else if (zzhVar.zzl()) {
                        bundle2.putLong(zzhVar.zzg(), zzhVar.zzd());
                    } else if (zzhVar.zzn()) {
                        bundle2.putString(zzhVar.zzg(), zzhVar.zzh());
                    } else if (!zzhVar.zzi().isEmpty()) {
                        bundle2.putParcelableArray(zzhVar.zzg(), zzpj.zzb(zzhVar.zzi()));
                    } else {
                        zzpjVarMo49785h_.zzj().zzg().zza("Unexpected parameter type for parameter", zzhVar);
                    }
                }
                String string = bundle2.getString("_o");
                bundle2.remove("_o");
                String strZzg = zzfVar.zzg();
                if (string == null) {
                    string = "";
                }
                zzgs zzgsVar = new zzgs(strZzg, string, bundle2, zzfVar.zzd());
                zzarVar.zzs().zza(zzgsVar.zzc, bundle);
                zzarVar.zza(zzavVar.zza, new zzbe(zzarVar.zzu, zzgsVar.zzb, str3, zzavVar.zzd.zzg(), zzavVar.zzd.zzd(), zzavVar.zzd.zzc(), zzgsVar.zzc), zzavVar.zzb, zzavVar.zzc);
                zzarVar = this;
                str3 = str;
            }
            listZza = zzaxVar2.zza();
            zzarVar = this;
            str3 = str;
        }
    }

    public final void zza(Long l14) throws IllegalStateException {
        zzv();
        zzam();
        Preconditions.checkNotNull(l14);
        if (zze().zza(zzbn.zzch)) {
            try {
                if (m49783f_().delete("upload_queue", "rowid=?", new String[]{String.valueOf(l14)}) != 1) {
                    zzj().zzr().zza("Deleted fewer rows from upload_queue than expected");
                }
            } catch (SQLiteException e14) {
                zzj().zzg().zza("Failed to delete a MeasurementBatch in a upload_queue table", e14);
                throw e14;
            }
        }
    }

    public final void zza(List<Long> list) throws IllegalStateException, SQLException {
        zzv();
        zzam();
        Preconditions.checkNotNull(list);
        Preconditions.checkNotZero(list.size());
        if (zzab()) {
            String str = "(" + TextUtils.join(",", list) + ")";
            if (zzb("SELECT COUNT(1) FROM queue WHERE rowid IN " + str + " AND retry_count =  2147483647 LIMIT 1", (String[]) null) > 0) {
                zzj().zzr().zza("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                m49783f_().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + str + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e14) {
                zzj().zzg().zza("Error incrementing retry count. error", e14);
            }
        }
    }

    private static void zza(ContentValues contentValues, String str, Object obj) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(obj);
        if (obj instanceof String) {
            contentValues.put(str, (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put(str, (Long) obj);
        } else {
            if (obj instanceof Double) {
                contentValues.put(str, (Double) obj);
                return;
            }
            throw new IllegalArgumentException("Invalid value type");
        }
    }

    public final void zza(String str, List<zzfw.zza> list) {
        boolean z14;
        boolean z15;
        Preconditions.checkNotNull(list);
        for (int i14 = 0; i14 < list.size(); i14++) {
            zzfw.zza.C89590zza c89590zzaZzch = list.get(i14).zzch();
            if (c89590zzaZzch.zza() != 0) {
                for (int i15 = 0; i15 < c89590zzaZzch.zza(); i15++) {
                    zzfw.zzb.zza zzaVarZzch = c89590zzaZzch.zza(i15).zzch();
                    zzfw.zzb.zza zzaVar = (zzfw.zzb.zza) ((zzkg.zza) zzaVarZzch.clone());
                    String strZzb = zzjp.zzb(zzaVarZzch.zzb());
                    if (strZzb != null) {
                        zzaVar.zza(strZzb);
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    for (int i16 = 0; i16 < zzaVarZzch.zza(); i16++) {
                        zzfw.zzc zzcVarZza = zzaVarZzch.zza(i16);
                        String strZza = zzjo.zza(zzcVarZza.zze());
                        if (strZza != null) {
                            zzaVar.zza(i16, (zzfw.zzc) ((com.google.android.gms.internal.measurement.zzkg) zzcVarZza.zzch().zza(strZza).zzaj()));
                            z15 = true;
                        }
                    }
                    if (z15) {
                        zzfw.zza.C89590zza c89590zzaZza = c89590zzaZzch.zza(i15, zzaVar);
                        list.set(i14, (zzfw.zza) ((com.google.android.gms.internal.measurement.zzkg) c89590zzaZza.zzaj()));
                        c89590zzaZzch = c89590zzaZza;
                    }
                }
            }
            if (c89590zzaZzch.zzb() != 0) {
                for (int i17 = 0; i17 < c89590zzaZzch.zzb(); i17++) {
                    zzfw.zze zzeVarZzb = c89590zzaZzch.zzb(i17);
                    String strZza2 = zzjr.zza(zzeVarZzb.zze());
                    if (strZza2 != null) {
                        c89590zzaZzch = c89590zzaZzch.zza(i17, zzeVarZzb.zzch().zza(strZza2));
                        list.set(i14, (zzfw.zza) ((com.google.android.gms.internal.measurement.zzkg) c89590zzaZzch.zzaj()));
                    }
                }
            }
        }
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        SQLiteDatabase sQLiteDatabaseM49783f_ = m49783f_();
        sQLiteDatabaseM49783f_.beginTransaction();
        try {
            zzam();
            zzv();
            Preconditions.checkNotEmpty(str);
            SQLiteDatabase sQLiteDatabaseM49783f_2 = m49783f_();
            sQLiteDatabaseM49783f_2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseM49783f_2.delete("event_filters", "app_id=?", new String[]{str});
            for (zzfw.zza zzaVar2 : list) {
                zzam();
                zzv();
                Preconditions.checkNotEmpty(str);
                Preconditions.checkNotNull(zzaVar2);
                if (!zzaVar2.zzg()) {
                    zzj().zzr().zza("Audience with no ID. appId", zzgo.zza(str));
                } else {
                    int iZza = zzaVar2.zza();
                    Iterator<zzfw.zzb> it = zzaVar2.zze().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!it.next().zzl()) {
                                zzj().zzr().zza("Event filter with no ID. Audience definition ignored. appId, audienceId", zzgo.zza(str), Integer.valueOf(iZza));
                                break;
                            }
                        } else {
                            Iterator<zzfw.zze> it4 = zzaVar2.zzf().iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    if (!it4.next().zzi()) {
                                        zzj().zzr().zza("Property filter with no ID. Audience definition ignored. appId, audienceId", zzgo.zza(str), Integer.valueOf(iZza));
                                        break;
                                    }
                                } else {
                                    Iterator<zzfw.zzb> it5 = zzaVar2.zze().iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            if (!zza(str, iZza, it5.next())) {
                                                z14 = false;
                                                break;
                                            }
                                        } else {
                                            z14 = true;
                                            break;
                                        }
                                    }
                                    if (z14) {
                                        Iterator<zzfw.zze> it6 = zzaVar2.zzf().iterator();
                                        while (true) {
                                            if (it6.hasNext()) {
                                                if (!zza(str, iZza, it6.next())) {
                                                    z14 = false;
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                    if (!z14) {
                                        zzam();
                                        zzv();
                                        Preconditions.checkNotEmpty(str);
                                        SQLiteDatabase sQLiteDatabaseM49783f_3 = m49783f_();
                                        sQLiteDatabaseM49783f_3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iZza)});
                                        sQLiteDatabaseM49783f_3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iZza)});
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (zzfw.zza zzaVar3 : list) {
                arrayList.add(zzaVar3.zzg() ? Integer.valueOf(zzaVar3.zza()) : null);
            }
            zzb(str, arrayList);
            sQLiteDatabaseM49783f_.setTransactionSuccessful();
            sQLiteDatabaseM49783f_.endTransaction();
        } catch (Throwable th4) {
            sQLiteDatabaseM49783f_.endTransaction();
            throw th4;
        }
    }

    public final void zza(zzh zzhVar, boolean z14, boolean z15) {
        Preconditions.checkNotNull(zzhVar);
        zzv();
        zzam();
        String strZzac = zzhVar.zzac();
        Preconditions.checkNotNull(strZzac);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strZzac);
        if (z14) {
            contentValues.put(Constants.FIREBASE_APPINSTANCE_COOKIE, (String) null);
        } else if (this.zzg.zzb(strZzac).zza(zzjj.zza.ANALYTICS_STORAGE)) {
            contentValues.put(Constants.FIREBASE_APPINSTANCE_COOKIE, zzhVar.zzad());
        }
        contentValues.put("gmp_app_id", zzhVar.zzah());
        if (this.zzg.zzb(strZzac).zza(zzjj.zza.AD_STORAGE)) {
            contentValues.put("resettable_device_id_hash", zzhVar.zzaj());
        }
        contentValues.put("last_bundle_index", Long.valueOf(zzhVar.zzt()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(zzhVar.zzu()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(zzhVar.zzs()));
        contentValues.put(C20314k.a.f69545q, zzhVar.zzaf());
        contentValues.put("app_store", zzhVar.zzae());
        contentValues.put("gmp_version", Long.valueOf(zzhVar.zzq()));
        contentValues.put("dev_cert_hash", Long.valueOf(zzhVar.zzn()));
        contentValues.put("measurement_enabled", Boolean.valueOf(zzhVar.zzar()));
        contentValues.put("day", Long.valueOf(zzhVar.zzm()));
        contentValues.put("daily_public_events_count", Long.valueOf(zzhVar.zzk()));
        contentValues.put("daily_events_count", Long.valueOf(zzhVar.zzj()));
        contentValues.put("daily_conversions_count", Long.valueOf(zzhVar.zzh()));
        contentValues.put("config_fetched_time", Long.valueOf(zzhVar.zzg()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(zzhVar.zzp()));
        contentValues.put("app_version_int", Long.valueOf(zzhVar.zze()));
        contentValues.put("firebase_instance_id", zzhVar.zzag());
        contentValues.put("daily_error_events_count", Long.valueOf(zzhVar.zzi()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(zzhVar.zzl()));
        contentValues.put("health_monitor_sample", zzhVar.zzai());
        contentValues.put("android_id", (Long) 0L);
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(zzhVar.zzaq()));
        contentValues.put("admob_app_id", zzhVar.zzaa());
        contentValues.put("dynamite_version", Long.valueOf(zzhVar.zzo()));
        if (this.zzg.zzb(strZzac).zza(zzjj.zza.ANALYTICS_STORAGE)) {
            contentValues.put("session_stitching_token", zzhVar.zzal());
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(zzhVar.zzat()));
        contentValues.put("target_os_version", Long.valueOf(zzhVar.zzw()));
        contentValues.put("session_stitching_token_hash", Long.valueOf(zzhVar.zzv()));
        if (com.google.android.gms.internal.measurement.zzoy.zza() && zze().zze(strZzac, zzbn.zzcp)) {
            contentValues.put("ad_services_version", Integer.valueOf(zzhVar.zza()));
            contentValues.put("attribution_eligibility_status", Long.valueOf(zzhVar.zzf()));
        }
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(zzhVar.zzau()));
        contentValues.put("npa_metadata_value", zzhVar.zzx());
        contentValues.put("bundle_delivery_index", Long.valueOf(zzhVar.zzr()));
        contentValues.put("sgtm_preview_key", zzhVar.zzam());
        contentValues.put("dma_consent_state", Integer.valueOf(zzhVar.zzd()));
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(zzhVar.zzc()));
        contentValues.put("serialized_npa_metadata", zzhVar.zzak());
        if (zze().zze(strZzac, zzbn.zzcj)) {
            contentValues.put("client_upload_eligibility", Integer.valueOf(zzhVar.zzb()));
        }
        List<String> listZzan = zzhVar.zzan();
        if (listZzan != null) {
            if (listZzan.isEmpty()) {
                zzj().zzr().zza("Safelisted events should not be an empty list. appId", strZzac);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", listZzan));
            }
        }
        if (com.google.android.gms.internal.measurement.zzog.zza() && zze().zza(zzbn.zzce) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        contentValues.put("unmatched_pfo", zzhVar.zzy());
        contentValues.put("unmatched_uwa", zzhVar.zzz());
        contentValues.put("ad_campaign_info", zzhVar.zzav());
        try {
            SQLiteDatabase sQLiteDatabaseM49783f_ = m49783f_();
            if (sQLiteDatabaseM49783f_.update("apps", contentValues, "app_id = ?", new String[]{strZzac}) == 0 && sQLiteDatabaseM49783f_.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                zzj().zzg().zza("Failed to insert/update app (got -1). appId", zzgo.zza(strZzac));
            }
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Error storing app. appId", zzgo.zza(strZzac), e14);
        }
    }

    public final void zza(String str, zzbd zzbdVar) throws IllegalStateException {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(zzbdVar);
        zzv();
        zzam();
        zzjj zzjjVarZzh = zzh(str);
        zzjj zzjjVar = zzjj.zza;
        if (zzjjVarZzh == zzjjVar) {
            zzb(str, zzjjVar);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("dma_consent_settings", zzbdVar.zzf());
        zza("consent_settings", "app_id", contentValues);
    }

    public final void zza(zzbh zzbhVar) throws IllegalStateException {
        zza(Key.EVENTS, zzbhVar);
    }

    private final void zza(String str, zzbh zzbhVar) throws IllegalStateException {
        Preconditions.checkNotNull(zzbhVar);
        zzv();
        zzam();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzbhVar.zza);
        contentValues.put("name", zzbhVar.zzb);
        contentValues.put("lifetime_count", Long.valueOf(zzbhVar.zzc));
        contentValues.put("current_bundle_count", Long.valueOf(zzbhVar.zzd));
        contentValues.put("last_fire_timestamp", Long.valueOf(zzbhVar.zzf));
        contentValues.put("last_bundled_timestamp", Long.valueOf(zzbhVar.zzg));
        contentValues.put("last_bundled_day", zzbhVar.zzh);
        contentValues.put("last_sampled_complex_event_id", zzbhVar.zzi);
        contentValues.put("last_sampling_rate", zzbhVar.zzj);
        contentValues.put("current_session_count", Long.valueOf(zzbhVar.zze));
        Boolean bool = zzbhVar.zzk;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (m49783f_().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                zzj().zzg().zza("Failed to insert/update event aggregates (got -1). appId", zzgo.zza(zzbhVar.zza));
            }
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Error storing event aggregates. appId", zzgo.zza(zzbhVar.zza), e14);
        }
    }

    private final void zza(String str, String str2, ContentValues contentValues) throws IllegalStateException {
        try {
            SQLiteDatabase sQLiteDatabaseM49783f_ = m49783f_();
            if (contentValues.getAsString(str2) == null) {
                zzj().zzm().zza("Value of the primary key is not set.", zzgo.zza(str2));
                return;
            }
            if (sQLiteDatabaseM49783f_.update(str, contentValues, str2 + " = ?", new String[]{r1}) == 0 && sQLiteDatabaseM49783f_.insertWithOnConflict(str, null, contentValues, 5) == -1) {
                zzj().zzg().zza("Failed to insert/update table (got -1). key", zzgo.zza(str), zzgo.zza(str2));
            }
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Error storing into table. key", zzgo.zza(str), zzgo.zza(str2), e14);
        }
    }

    public final void zza(String str, zzjj zzjjVar) throws IllegalStateException {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(zzjjVar);
        zzv();
        zzam();
        zzb(str, zzh(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", zzjjVar.zzf());
        zza("consent_settings", "app_id", contentValues);
    }

    public final boolean zza(zzgf.zzk zzkVar, boolean z14) throws IllegalStateException {
        zzv();
        zzam();
        Preconditions.checkNotNull(zzkVar);
        Preconditions.checkNotEmpty(zzkVar.zzab());
        Preconditions.checkState(zzkVar.zzbm());
        zzw();
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        if (zzkVar.zzn() < jCurrentTimeMillis - zzai.zzm() || zzkVar.zzn() > zzai.zzm() + jCurrentTimeMillis) {
            zzj().zzr().zza("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzgo.zza(zzkVar.zzab()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(zzkVar.zzn()));
        }
        try {
            byte[] bArrZzb = mo49785h_().zzb(zzkVar.zzce());
            zzj().zzq().zza("Saving bundle, size", Integer.valueOf(bArrZzb.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", zzkVar.zzab());
            contentValues.put("bundle_end_timestamp", Long.valueOf(zzkVar.zzn()));
            contentValues.put("data", bArrZzb);
            contentValues.put("has_realtime", Integer.valueOf(z14 ? 1 : 0));
            if (zzkVar.zzbt()) {
                contentValues.put(GoogleEngageErrorHandler.RETRY_COUNT, Integer.valueOf(zzkVar.zzg()));
            }
            try {
                if (m49783f_().insert("queue", null, contentValues) != -1) {
                    return true;
                }
                zzj().zzg().zza("Failed to insert bundle (got -1). appId", zzgo.zza(zzkVar.zzab()));
                return false;
            } catch (SQLiteException e14) {
                zzj().zzg().zza("Error storing bundle. appId", zzgo.zza(zzkVar.zzab()), e14);
                return false;
            }
        } catch (IOException e15) {
            zzj().zzg().zza("Data loss. Failed to serialize bundle. appId", zzgo.zza(zzkVar.zzab()), e15);
            return false;
        }
    }

    private final boolean zza(String str, int i14, zzfw.zzb zzbVar) throws IllegalStateException {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzbVar);
        if (zzbVar.zzf().isEmpty()) {
            zzj().zzr().zza("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", zzgo.zza(str), Integer.valueOf(i14), String.valueOf(zzbVar.zzl() ? Integer.valueOf(zzbVar.zzb()) : null));
            return false;
        }
        byte[] bArrZzce = zzbVar.zzce();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i14));
        contentValues.put("filter_id", zzbVar.zzl() ? Integer.valueOf(zzbVar.zzb()) : null);
        contentValues.put(Key.EVENT_NAME, zzbVar.zzf());
        contentValues.put("session_scoped", zzbVar.zzm() ? Boolean.valueOf(zzbVar.zzj()) : null);
        contentValues.put("data", bArrZzce);
        try {
            if (m49783f_().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert event filter (got -1). appId", zzgo.zza(str));
            return true;
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Error storing event filter. appId", zzgo.zza(str), e14);
            return false;
        }
    }

    private final boolean zza(String str, int i14, zzfw.zze zzeVar) throws IllegalStateException {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzeVar);
        if (zzeVar.zze().isEmpty()) {
            zzj().zzr().zza("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", zzgo.zza(str), Integer.valueOf(i14), String.valueOf(zzeVar.zzi() ? Integer.valueOf(zzeVar.zza()) : null));
            return false;
        }
        byte[] bArrZzce = zzeVar.zzce();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i14));
        contentValues.put("filter_id", zzeVar.zzi() ? Integer.valueOf(zzeVar.zza()) : null);
        contentValues.put("property_name", zzeVar.zze());
        contentValues.put("session_scoped", zzeVar.zzj() ? Boolean.valueOf(zzeVar.zzh()) : null);
        contentValues.put("data", bArrZzce);
        try {
            if (m49783f_().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert property filter (got -1). appId", zzgo.zza(str));
            return false;
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Error storing property filter. appId", zzgo.zza(str), e14);
            return false;
        }
    }

    public final boolean zza(zzbe zzbeVar, long j14, boolean z14) throws IllegalStateException {
        zzv();
        zzam();
        Preconditions.checkNotNull(zzbeVar);
        Preconditions.checkNotEmpty(zzbeVar.zza);
        byte[] bArrZzce = mo49785h_().zza(zzbeVar).zzce();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzbeVar.zza);
        contentValues.put("name", zzbeVar.zzb);
        contentValues.put("timestamp", Long.valueOf(zzbeVar.zzd));
        contentValues.put("metadata_fingerprint", Long.valueOf(j14));
        contentValues.put("data", bArrZzce);
        contentValues.put("realtime", Integer.valueOf(z14 ? 1 : 0));
        try {
            if (m49783f_().insert("raw_events", null, contentValues) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert raw event (got -1). appId", zzgo.zza(zzbeVar.zza));
            return false;
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Error storing raw event. appId", zzgo.zza(zzbeVar.zza), e14);
            return false;
        }
    }

    public final boolean zza(String str, zzog zzogVar) throws IllegalStateException {
        zzv();
        zzam();
        Preconditions.checkNotNull(zzogVar);
        Preconditions.checkNotEmpty(str);
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        long j14 = zzogVar.zzb;
        zzfx<Long> zzfxVar = zzbn.zzbp;
        if (j14 < jCurrentTimeMillis - zzfxVar.zza(null).longValue() || zzogVar.zzb > zzfxVar.zza(null).longValue() + jCurrentTimeMillis) {
            zzj().zzr().zza("Storing trigger URI outside of the max retention time span. appId, now, timestamp", zzgo.zza(str), Long.valueOf(jCurrentTimeMillis), Long.valueOf(zzogVar.zzb));
        }
        zzj().zzq().zza("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", zzogVar.zza);
        contentValues.put("source", Integer.valueOf(zzogVar.zzc));
        contentValues.put("timestamp_millis", Long.valueOf(zzogVar.zzb));
        try {
            if (m49783f_().insert("trigger_uris", null, contentValues) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert trigger URI (got -1). appId", zzgo.zza(str));
            return false;
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Error storing trigger URI. appId", zzgo.zza(str), e14);
            return false;
        }
    }

    public final boolean zza(String str, Long l14, long j14, zzgf.zzf zzfVar) throws IllegalStateException {
        zzv();
        zzam();
        Preconditions.checkNotNull(zzfVar);
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(l14);
        byte[] bArrZzce = zzfVar.zzce();
        zzj().zzq().zza("Saving complex main event, appId, data size", zzi().zza(str), Integer.valueOf(bArrZzce.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l14);
        contentValues.put("children_to_process", Long.valueOf(j14));
        contentValues.put("main_event", bArrZzce);
        try {
            if (m49783f_().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert complex main event (got -1). appId", zzgo.zza(str));
            return false;
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Error storing complex main event. appId", zzgo.zza(str), e14);
            return false;
        }
    }

    public final boolean zza(String str, long j14) throws IllegalStateException {
        if (!zze().zza(zzbn.zzcz) && zzb().currentTimeMillis() > 15000 + j14) {
            return false;
        }
        try {
            if (zza("select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;", new String[]{str, String.valueOf(j14)}, 0L) > 0) {
                return false;
            }
            return zza("select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;", new String[]{str, String.valueOf(j14)}, 0L) > 0;
        } catch (SQLiteException e14) {
            this.zzj().zzg().zza("Error checking backfill conditions", e14);
            return false;
        }
    }

    public final boolean zza(zzag zzagVar) throws IllegalStateException {
        Preconditions.checkNotNull(zzagVar);
        zzv();
        zzam();
        String str = zzagVar.zza;
        Preconditions.checkNotNull(str);
        if (zze(str, zzagVar.zzc.zza) == null && zzb("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", zzagVar.zzb);
        contentValues.put("name", zzagVar.zzc.zza);
        zza(contentValues, "value", Preconditions.checkNotNull(zzagVar.zzc.zza()));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, Boolean.valueOf(zzagVar.zze));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, zzagVar.zzf);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.valueOf(zzagVar.zzh));
        zzs();
        contentValues.put("timed_out_event", zzpn.zza((Parcelable) zzagVar.zzg));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.valueOf(zzagVar.zzd));
        zzs();
        contentValues.put("triggered_event", zzpn.zza((Parcelable) zzagVar.zzi));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, Long.valueOf(zzagVar.zzc.zzb));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.valueOf(zzagVar.zzj));
        zzs();
        contentValues.put("expired_event", zzpn.zza((Parcelable) zzagVar.zzk));
        try {
            if (m49783f_().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert/update conditional user property (got -1)", zzgo.zza(str));
            return true;
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Error storing conditional user property", zzgo.zza(str), e14);
            return true;
        }
    }

    public final boolean zza(String str, Bundle bundle) {
        zzv();
        zzam();
        byte[] bArrZzce = mo49785h_().zza(new zzbe(this.zzu, "", str, "dep", 0L, 0L, bundle)).zzce();
        zzj().zzq().zza("Saving default event parameters, appId, data size", zzi().zza(str), Integer.valueOf(bArrZzce.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrZzce);
        try {
            if (m49783f_().insertWithOnConflict("default_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert default event parameters (got -1). appId", zzgo.zza(str));
            return false;
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Error storing default event parameters. appId", zzgo.zza(str), e14);
            return false;
        }
    }

    private final boolean zza(long j14, zzbe zzbeVar, long j15, boolean z14) throws IllegalStateException {
        zzv();
        zzam();
        Preconditions.checkNotNull(zzbeVar);
        Preconditions.checkNotEmpty(zzbeVar.zza);
        byte[] bArrZzce = mo49785h_().zza(zzbeVar).zzce();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzbeVar.zza);
        contentValues.put("name", zzbeVar.zzb);
        contentValues.put("timestamp", Long.valueOf(zzbeVar.zzd));
        contentValues.put("metadata_fingerprint", Long.valueOf(j15));
        contentValues.put("data", bArrZzce);
        contentValues.put("realtime", Integer.valueOf(z14 ? 1 : 0));
        try {
            long jUpdate = m49783f_().update("raw_events", contentValues, "rowid = ?", new String[]{String.valueOf(j14)});
            if (jUpdate == 1) {
                return true;
            }
            zzj().zzg().zza("Failed to update raw event. appId, updatedRows", zzgo.zza(zzbeVar.zza), Long.valueOf(jUpdate));
            return false;
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Error updating raw event. appId", zzgo.zza(zzbeVar.zza), e14);
            return false;
        }
    }

    public final boolean zza(zzpo zzpoVar) {
        Preconditions.checkNotNull(zzpoVar);
        zzv();
        zzam();
        if (zze(zzpoVar.zza, zzpoVar.zzc) == null) {
            if (zzpn.zzg(zzpoVar.zzc)) {
                if (zzb("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{zzpoVar.zza}) >= zze().zza(zzpoVar.zza, zzbn.zzaq, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(zzpoVar.zzc) && zzb("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{zzpoVar.zza, zzpoVar.zzb}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzpoVar.zza);
        contentValues.put("origin", zzpoVar.zzb);
        contentValues.put("name", zzpoVar.zzc);
        contentValues.put("set_timestamp", Long.valueOf(zzpoVar.zzd));
        zza(contentValues, "value", zzpoVar.zze);
        try {
            if (m49783f_().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert/update user property (got -1). appId", zzgo.zza(zzpoVar.zza));
            return true;
        } catch (SQLiteException e14) {
            zzj().zzg().zza("Error storing user property. appId", zzgo.zza(zzpoVar.zza), e14);
            return true;
        }
    }
}
