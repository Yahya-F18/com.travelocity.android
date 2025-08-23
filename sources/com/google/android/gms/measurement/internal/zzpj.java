package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.expedia.bookings.utils.Constants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzgf;
import com.p063eg.clickstream.serde.Key;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzpj extends zzot {
    public zzpj(zzou zzouVar) {
        super(zzouVar);
    }

    public static int zza(zzgf.zzk.zza zzaVar, String str) {
        if (zzaVar == null) {
            return -1;
        }
        for (int i14 = 0; i14 < zzaVar.zzd(); i14++) {
            if (str.equals(zzaVar.zzk(i14).zzg())) {
                return i14;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    /* renamed from: h_ */
    public final /* bridge */ /* synthetic */ zzpj mo49785h_() {
        return super.mo49785h_();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzot
    public final boolean zzc() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzaf zzd() {
        return super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzai zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzbf zzf() {
        return super.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzx zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzar zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzgl zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzgo zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzha zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzhv zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzhm zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzlp zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zznp zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzos zzp() {
        return super.zzp();
    }

    public final List<Integer> zzr() throws IllegalStateException, NumberFormatException {
        Map<String, String> mapZza = zzbn.zza(this.zzg.zza());
        if (mapZza == null || mapZza.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iIntValue = zzbn.zzaz.zza(null).intValue();
        for (Map.Entry<String, String> entry : mapZza.entrySet()) {
            if (entry.getKey().startsWith("measurement.id.")) {
                try {
                    int i14 = Integer.parseInt(entry.getValue());
                    if (i14 != 0) {
                        arrayList.add(Integer.valueOf(i14));
                        if (arrayList.size() >= iIntValue) {
                            zzj().zzr().zza("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                            break;
                        }
                        continue;
                    } else {
                        continue;
                    }
                } catch (NumberFormatException e14) {
                    zzj().zzr().zza("Experiment ID NumberFormatException", e14);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzpn zzs() {
        return super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzu() {
        super.zzu();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzv() {
        super.zzv();
    }

    public static Object zzb(zzgf.zzf zzfVar, String str) {
        zzgf.zzh zzhVarZza = zza(zzfVar, str);
        if (zzhVarZza == null) {
            return null;
        }
        if (zzhVarZza.zzn()) {
            return zzhVarZza.zzh();
        }
        if (zzhVarZza.zzl()) {
            return Long.valueOf(zzhVarZza.zzd());
        }
        if (zzhVarZza.zzj()) {
            return Double.valueOf(zzhVarZza.zza());
        }
        if (zzhVarZza.zzc() > 0) {
            return zzb(zzhVarZza.zzi());
        }
        return null;
    }

    public final byte[] zzc(byte[] bArr) throws IllegalStateException, IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i14 = gZIPInputStream.read(bArr2);
                if (i14 <= 0) {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, i14);
            }
        } catch (IOException e14) {
            this.zzj().zzg().zza("Failed to ungzip content", e14);
            throw e14;
        }
    }

    public final long zza(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return zza(str.getBytes(Charset.forName("UTF-8")));
    }

    public final long zza(byte[] bArr) {
        Preconditions.checkNotNull(bArr);
        zzs().zzv();
        MessageDigest messageDigestZzr = zzpn.zzr();
        if (messageDigestZzr == null) {
            zzj().zzg().zza("Failed to get MD5");
            return 0L;
        }
        return zzpn.zza(messageDigestZzr.digest(bArr));
    }

    public static boolean zzb(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    public static Bundle zza(List<zzgf.zzh> list) {
        Bundle bundle = new Bundle();
        for (zzgf.zzh zzhVar : list) {
            String strZzg = zzhVar.zzg();
            if (zzhVar.zzj()) {
                bundle.putDouble(strZzg, zzhVar.zza());
            } else if (zzhVar.zzk()) {
                bundle.putFloat(strZzg, zzhVar.zzb());
            } else if (zzhVar.zzn()) {
                bundle.putString(strZzg, zzhVar.zzh());
            } else if (zzhVar.zzl()) {
                bundle.putLong(strZzg, zzhVar.zzd());
            }
        }
        return bundle;
    }

    public final byte[] zzb(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e14) {
            this.zzj().zzg().zza("Failed to gzip content", e14);
            throw e14;
        }
    }

    public static Bundle[] zzb(List<zzgf.zzh> list) {
        ArrayList arrayList = new ArrayList();
        for (zzgf.zzh zzhVar : list) {
            if (zzhVar != null) {
                Bundle bundle = new Bundle();
                for (zzgf.zzh zzhVar2 : zzhVar.zzi()) {
                    if (zzhVar2.zzn()) {
                        bundle.putString(zzhVar2.zzg(), zzhVar2.zzh());
                    } else if (zzhVar2.zzl()) {
                        bundle.putLong(zzhVar2.zzg(), zzhVar2.zzd());
                    } else if (zzhVar2.zzj()) {
                        bundle.putDouble(zzhVar2.zzg(), zzhVar2.zza());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    private final Bundle zza(Map<String, Object> map, boolean z14) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z14) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i14 = 0;
                while (i14 < size) {
                    Object obj2 = arrayList.get(i14);
                    i14++;
                    arrayList2.add(zza((Map<String, Object>) obj2, false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public final <T extends Parcelable> T zza(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return creator.createFromParcel(parcelObtain);
        } catch (SafeParcelReader.ParseException unused) {
            zzj().zzg().zza("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    public final zzbl zza(com.google.android.gms.internal.measurement.zzad zzadVar) {
        String string;
        Object obj;
        Bundle bundleZza = zza(zzadVar.zzc(), true);
        if (bundleZza.containsKey("_o") && (obj = bundleZza.get("_o")) != null) {
            string = obj.toString();
        } else {
            string = "app";
        }
        String str = string;
        String strZzb = zzjp.zzb(zzadVar.zzb());
        if (strZzb == null) {
            strZzb = zzadVar.zzb();
        }
        return new zzbl(strZzb, new zzbg(bundleZza), str, zzadVar.zza());
    }

    @TargetApi(30)
    public final zzog zza(String str, zzgf.zzk.zza zzaVar, zzgf.zzf.zza zzaVar2, String str2) {
        int iIndexOf;
        if (!com.google.android.gms.internal.measurement.zzoy.zza() || !zze().zze(str, zzbn.zzcp)) {
            return null;
        }
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        String[] strArrSplit = zze().zzd(str, zzbn.zzbo).split(",");
        HashSet hashSet = new HashSet(strArrSplit.length);
        for (String str3 : strArrSplit) {
            Objects.requireNonNull(str3);
            if (!hashSet.add(str3)) {
                throw new IllegalArgumentException("duplicate element: " + ((Object) str3));
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        zzos zzosVarZzp = zzp();
        String strZzf = zzosVarZzp.zzm().zzf(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(zzosVarZzp.zze().zzd(str, zzbn.zzbh));
        if (!TextUtils.isEmpty(strZzf)) {
            builder.authority(strZzf + TypeaheadConstants.DOT_VALUE + zzosVarZzp.zze().zzd(str, zzbn.zzbi));
        } else {
            builder.authority(zzosVarZzp.zze().zzd(str, zzbn.zzbi));
        }
        builder.path(zzosVarZzp.zze().zzd(str, zzbn.zzbj));
        zza(builder, "gmp_app_id", zzaVar.zzy(), (Set<String>) setUnmodifiableSet);
        zza(builder, "gmp_version", "114010", (Set<String>) setUnmodifiableSet);
        String strZzv = zzaVar.zzv();
        zzai zzaiVarZze = zze();
        zzfx<Boolean> zzfxVar = zzbn.zzcs;
        if (zzaiVarZze.zze(str, zzfxVar) && zzm().zzo(str)) {
            strZzv = "";
        }
        zza(builder, Constants.FIREBASE_APPINSTANCE_COOKIE, strZzv, (Set<String>) setUnmodifiableSet);
        zza(builder, "rdid", zzaVar.zzaa(), (Set<String>) setUnmodifiableSet);
        zza(builder, "bundle_id", zzaVar.zzu(), (Set<String>) setUnmodifiableSet);
        String strZze = zzaVar2.zze();
        String strZza = zzjp.zza(strZze);
        if (!TextUtils.isEmpty(strZza)) {
            strZze = strZza;
        }
        zza(builder, "app_event_name", strZze, (Set<String>) setUnmodifiableSet);
        zza(builder, C20314k.a.f69545q, String.valueOf(zzaVar.zzb()), (Set<String>) setUnmodifiableSet);
        String strZzz = zzaVar.zzz();
        if (zze().zze(str, zzfxVar) && zzm().zzs(str) && !TextUtils.isEmpty(strZzz) && (iIndexOf = strZzz.indexOf(TypeaheadConstants.DOT_VALUE)) != -1) {
            strZzz = strZzz.substring(0, iIndexOf);
        }
        zza(builder, "os_version", strZzz, (Set<String>) setUnmodifiableSet);
        zza(builder, "timestamp", String.valueOf(zzaVar2.zzc()), (Set<String>) setUnmodifiableSet);
        if (zzaVar.zzae()) {
            zza(builder, "lat", "1", (Set<String>) setUnmodifiableSet);
        }
        zza(builder, "privacy_sandbox_version", String.valueOf(zzaVar.zza()), (Set<String>) setUnmodifiableSet);
        zza(builder, "trigger_uri_source", "1", (Set<String>) setUnmodifiableSet);
        zza(builder, "trigger_uri_timestamp", String.valueOf(jCurrentTimeMillis), (Set<String>) setUnmodifiableSet);
        zza(builder, "request_uuid", str2, (Set<String>) setUnmodifiableSet);
        List<zzgf.zzh> listZzf = zzaVar2.zzf();
        Bundle bundle = new Bundle();
        for (zzgf.zzh zzhVar : listZzf) {
            String strZzg = zzhVar.zzg();
            if (zzhVar.zzj()) {
                bundle.putString(strZzg, String.valueOf(zzhVar.zza()));
            } else if (zzhVar.zzk()) {
                bundle.putString(strZzg, String.valueOf(zzhVar.zzb()));
            } else if (zzhVar.zzn()) {
                bundle.putString(strZzg, zzhVar.zzh());
            } else if (zzhVar.zzl()) {
                bundle.putString(strZzg, String.valueOf(zzhVar.zzd()));
            }
        }
        zza(builder, zze().zzd(str, zzbn.zzbn).split("\\|"), bundle, (Set<String>) setUnmodifiableSet);
        List<zzgf.zzp> listZzac = zzaVar.zzac();
        Bundle bundle2 = new Bundle();
        for (zzgf.zzp zzpVar : listZzac) {
            String strZzg2 = zzpVar.zzg();
            if (zzpVar.zzi()) {
                bundle2.putString(strZzg2, String.valueOf(zzpVar.zza()));
            } else if (zzpVar.zzj()) {
                bundle2.putString(strZzg2, String.valueOf(zzpVar.zzb()));
            } else if (zzpVar.zzm()) {
                bundle2.putString(strZzg2, zzpVar.zzh());
            } else if (zzpVar.zzk()) {
                bundle2.putString(strZzg2, String.valueOf(zzpVar.zzc()));
            }
        }
        zza(builder, zze().zzd(str, zzbn.zzbm).split("\\|"), bundle2, (Set<String>) setUnmodifiableSet);
        zza(builder, "dma", zzaVar.zzad() ? "1" : "0", (Set<String>) setUnmodifiableSet);
        if (!zzaVar.zzx().isEmpty()) {
            zza(builder, "dma_cps", zzaVar.zzx(), (Set<String>) setUnmodifiableSet);
        }
        if (zze().zza(zzbn.zzcu) && zzaVar.zzaf()) {
            zzgf.zza zzaVarZzg = zzaVar.zzg();
            if (!zzaVarZzg.zzh().isEmpty()) {
                zza(builder, "dl_gclid", zzaVarZzg.zzh(), (Set<String>) setUnmodifiableSet);
            }
            if (!zzaVarZzg.zzg().isEmpty()) {
                zza(builder, "dl_gbraid", zzaVarZzg.zzg(), (Set<String>) setUnmodifiableSet);
            }
            if (!zzaVarZzg.zzf().isEmpty()) {
                zza(builder, "dl_gs", zzaVarZzg.zzf(), (Set<String>) setUnmodifiableSet);
            }
            if (zzaVarZzg.zza() > 0) {
                zza(builder, "dl_ss_ts", String.valueOf(zzaVarZzg.zza()), (Set<String>) setUnmodifiableSet);
            }
            if (!zzaVarZzg.zzk().isEmpty()) {
                zza(builder, "mr_gclid", zzaVarZzg.zzk(), (Set<String>) setUnmodifiableSet);
            }
            if (!zzaVarZzg.zzj().isEmpty()) {
                zza(builder, "mr_gbraid", zzaVarZzg.zzj(), (Set<String>) setUnmodifiableSet);
            }
            if (!zzaVarZzg.zzi().isEmpty()) {
                zza(builder, "mr_gs", zzaVarZzg.zzi(), (Set<String>) setUnmodifiableSet);
            }
            if (zzaVarZzg.zzb() > 0) {
                zza(builder, "mr_click_ts", String.valueOf(zzaVarZzg.zzb()), (Set<String>) setUnmodifiableSet);
            }
        }
        return new zzog(builder.build().toString(), jCurrentTimeMillis, 1);
    }

    public final zzgf.zzf zza(zzbe zzbeVar) throws IllegalStateException {
        zzgf.zzf.zza zzaVarZza = zzgf.zzf.zze().zza(zzbeVar.zze);
        Iterator<String> it = zzbeVar.zzf.iterator();
        while (it.hasNext()) {
            String next = it.next();
            zzgf.zzh.zza zzaVarZza2 = zzgf.zzh.zze().zza(next);
            Object objZzc = zzbeVar.zzf.zzc(next);
            Preconditions.checkNotNull(objZzc);
            zza(zzaVarZza2, objZzc);
            zzaVarZza.zza(zzaVarZza2);
        }
        if (!TextUtils.isEmpty(zzbeVar.zzc) && zzbeVar.zzf.zzc("_o") == null) {
            zzaVarZza.zza((zzgf.zzh) ((com.google.android.gms.internal.measurement.zzkg) zzgf.zzh.zze().zza("_o").zzb(zzbeVar.zzc).zzaj()));
        }
        return (zzgf.zzf) ((com.google.android.gms.internal.measurement.zzkg) zzaVarZza.zzaj());
    }

    public static zzgf.zzh zza(zzgf.zzf zzfVar, String str) {
        for (zzgf.zzh zzhVar : zzfVar.zzh()) {
            if (zzhVar.zzg().equals(str)) {
                return zzhVar;
            }
        }
        return null;
    }

    public static <BuilderT extends com.google.android.gms.internal.measurement.zzlp> BuilderT zza(BuilderT buildert, byte[] bArr) throws com.google.android.gms.internal.measurement.zzkp {
        com.google.android.gms.internal.measurement.zzjt zzjtVarZza = com.google.android.gms.internal.measurement.zzjt.zza();
        if (zzjtVarZza != null) {
            return (BuilderT) buildert.zza(bArr, zzjtVarZza);
        }
        return (BuilderT) buildert.zza(bArr);
    }

    public static Object zza(zzgf.zzf zzfVar, String str, Object obj) {
        Object objZzb = zzb(zzfVar, str);
        return objZzb == null ? obj : objZzb;
    }

    public final String zza(zzgf.zzj zzjVar) {
        zzgf.zzc zzcVarZzw;
        if (zzjVar == null) {
            return "";
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("\nbatch {\n");
        if (zzjVar.zzh()) {
            zza(sb4, 0, "upload_subdomain", zzjVar.zze());
        }
        if (zzjVar.zzg()) {
            zza(sb4, 0, "sgtm_join_id", zzjVar.zzd());
        }
        for (zzgf.zzk zzkVar : zzjVar.zzf()) {
            if (zzkVar != null) {
                zza(sb4, 1);
                sb4.append("bundle {\n");
                if (zzkVar.zzbs()) {
                    zza(sb4, 1, "protocol_version", Integer.valueOf(zzkVar.zzf()));
                }
                if (com.google.android.gms.internal.measurement.zzpf.zza() && zze().zze(zzkVar.zzab(), zzbn.zzcg) && zzkVar.zzbv()) {
                    zza(sb4, 1, "session_stitching_token", zzkVar.zzaq());
                }
                zza(sb4, 1, C20314k.a.f69530b, zzkVar.zzao());
                if (zzkVar.zzbn()) {
                    zza(sb4, 1, "gmp_version", Long.valueOf(zzkVar.zzo()));
                }
                if (zzkVar.zzcb()) {
                    zza(sb4, 1, "uploading_gmp_version", Long.valueOf(zzkVar.zzu()));
                }
                if (zzkVar.zzbl()) {
                    zza(sb4, 1, "dynamite_version", Long.valueOf(zzkVar.zzm()));
                }
                if (zzkVar.zzbe()) {
                    zza(sb4, 1, "config_version", Long.valueOf(zzkVar.zzk()));
                }
                zza(sb4, 1, "gmp_app_id", zzkVar.m49777i_());
                zza(sb4, 1, "admob_app_id", zzkVar.zzaa());
                zza(sb4, 1, "app_id", zzkVar.zzab());
                zza(sb4, 1, C20314k.a.f69545q, zzkVar.zzae());
                if (zzkVar.zzba()) {
                    zza(sb4, 1, "app_version_major", Integer.valueOf(zzkVar.zzb()));
                }
                zza(sb4, 1, "firebase_instance_id", zzkVar.zzak());
                if (zzkVar.zzbj()) {
                    zza(sb4, 1, "dev_cert_hash", Long.valueOf(zzkVar.zzl()));
                }
                zza(sb4, 1, "app_store", zzkVar.zzad());
                if (zzkVar.zzca()) {
                    zza(sb4, 1, "upload_timestamp_millis", Long.valueOf(zzkVar.zzt()));
                }
                if (zzkVar.zzbx()) {
                    zza(sb4, 1, "start_timestamp_millis", Long.valueOf(zzkVar.zzr()));
                }
                if (zzkVar.zzbm()) {
                    zza(sb4, 1, "end_timestamp_millis", Long.valueOf(zzkVar.zzn()));
                }
                if (zzkVar.zzbr()) {
                    zza(sb4, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(zzkVar.zzq()));
                }
                if (zzkVar.zzbq()) {
                    zza(sb4, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(zzkVar.zzp()));
                }
                zza(sb4, 1, Constants.FIREBASE_APPINSTANCE_COOKIE, zzkVar.zzac());
                zza(sb4, 1, "resettable_device_id", zzkVar.zzap());
                zza(sb4, 1, "ds_id", zzkVar.zzaj());
                if (zzkVar.zzbp()) {
                    zza(sb4, 1, "limited_ad_tracking", Boolean.valueOf(zzkVar.zzax()));
                }
                zza(sb4, 1, "os_version", zzkVar.zzan());
                zza(sb4, 1, "device_model", zzkVar.zzai());
                zza(sb4, 1, "user_default_language", zzkVar.zzar());
                if (zzkVar.zzbz()) {
                    zza(sb4, 1, "time_zone_offset_minutes", Integer.valueOf(zzkVar.zzh()));
                }
                if (zzkVar.zzbd()) {
                    zza(sb4, 1, "bundle_sequential_index", Integer.valueOf(zzkVar.zzc()));
                }
                if (zzkVar.zzbi()) {
                    zza(sb4, 1, "delivery_index", Integer.valueOf(zzkVar.zzd()));
                }
                if (zzkVar.zzbu()) {
                    zza(sb4, 1, "service_upload", Boolean.valueOf(zzkVar.zzay()));
                }
                zza(sb4, 1, "health_monitor", zzkVar.zzam());
                if (zzkVar.zzbt()) {
                    zza(sb4, 1, "retry_counter", Integer.valueOf(zzkVar.zzg()));
                }
                if (zzkVar.zzbg()) {
                    zza(sb4, 1, "consent_signals", zzkVar.zzag());
                }
                if (zzkVar.zzbo()) {
                    zza(sb4, 1, "is_dma_region", Boolean.valueOf(zzkVar.zzaw()));
                }
                if (zzkVar.zzbh()) {
                    zza(sb4, 1, "core_platform_services", zzkVar.zzah());
                }
                if (zzkVar.zzbf()) {
                    zza(sb4, 1, "consent_diagnostics", zzkVar.zzaf());
                }
                if (zzkVar.zzby()) {
                    zza(sb4, 1, "target_os_version", Long.valueOf(zzkVar.zzs()));
                }
                if (com.google.android.gms.internal.measurement.zzoy.zza() && zze().zze(zzkVar.zzab(), zzbn.zzcp)) {
                    zza(sb4, 1, "ad_services_version", Integer.valueOf(zzkVar.zza()));
                    if (zzkVar.zzbb() && (zzcVarZzw = zzkVar.zzw()) != null) {
                        zza(sb4, 2);
                        sb4.append("attribution_eligibility_status {\n");
                        zza(sb4, 2, "eligible", Boolean.valueOf(zzcVarZzw.zzf()));
                        zza(sb4, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(zzcVarZzw.zzh()));
                        zza(sb4, 2, "pre_r", Boolean.valueOf(zzcVarZzw.zzi()));
                        zza(sb4, 2, "r_extensions_too_old", Boolean.valueOf(zzcVarZzw.zzj()));
                        zza(sb4, 2, "adservices_extension_too_old", Boolean.valueOf(zzcVarZzw.zze()));
                        zza(sb4, 2, "ad_storage_not_allowed", Boolean.valueOf(zzcVarZzw.zzd()));
                        zza(sb4, 2, "measurement_manager_disabled", Boolean.valueOf(zzcVarZzw.zzg()));
                        zza(sb4, 2);
                        sb4.append("}\n");
                    }
                }
                if (zzkVar.zzaz()) {
                    zzgf.zza zzaVarZzv = zzkVar.zzv();
                    zza(sb4, 2);
                    sb4.append("ad_campaign_info {\n");
                    if (zzaVarZzv.zzn()) {
                        zza(sb4, 2, "deep_link_gclid", zzaVarZzv.zzh());
                    }
                    if (zzaVarZzv.zzm()) {
                        zza(sb4, 2, "deep_link_gbraid", zzaVarZzv.zzg());
                    }
                    if (zzaVarZzv.zzl()) {
                        zza(sb4, 2, "deep_link_gad_source", zzaVarZzv.zzf());
                    }
                    if (zzaVarZzv.zzo()) {
                        zza(sb4, 2, "deep_link_session_millis", Long.valueOf(zzaVarZzv.zza()));
                    }
                    if (zzaVarZzv.zzs()) {
                        zza(sb4, 2, "market_referrer_gclid", zzaVarZzv.zzk());
                    }
                    if (zzaVarZzv.zzr()) {
                        zza(sb4, 2, "market_referrer_gbraid", zzaVarZzv.zzj());
                    }
                    if (zzaVarZzv.zzq()) {
                        zza(sb4, 2, "market_referrer_gad_source", zzaVarZzv.zzi());
                    }
                    if (zzaVarZzv.zzp()) {
                        zza(sb4, 2, "market_referrer_click_millis", Long.valueOf(zzaVarZzv.zzb()));
                    }
                    zza(sb4, 2);
                    sb4.append("}\n");
                }
                if (zzkVar.zzbc()) {
                    zza(sb4, 1, "batching_timestamp_millis", Long.valueOf(zzkVar.zzj()));
                }
                if (zzkVar.zzbw()) {
                    zzgf.zzo zzoVarZzz = zzkVar.zzz();
                    zza(sb4, 2);
                    sb4.append("sgtm_diagnostics {\n");
                    zza(sb4, 2, "upload_type", zzoVarZzz.zzd().name());
                    zza(sb4, 2, "client_upload_eligibility", zzoVarZzz.zzb().name());
                    zza(sb4, 2, "service_upload_eligibility", zzoVarZzz.zzc().name());
                    zza(sb4, 2);
                    sb4.append("}\n");
                }
                List<zzgf.zzp> listZzau = zzkVar.zzau();
                if (listZzau != null) {
                    for (zzgf.zzp zzpVar : listZzau) {
                        if (zzpVar != null) {
                            zza(sb4, 2);
                            sb4.append("user_property {\n");
                            zza(sb4, 2, "set_timestamp_millis", zzpVar.zzl() ? Long.valueOf(zzpVar.zzd()) : null);
                            zza(sb4, 2, "name", zzi().zzc(zzpVar.zzg()));
                            zza(sb4, 2, "string_value", zzpVar.zzh());
                            zza(sb4, 2, "int_value", zzpVar.zzk() ? Long.valueOf(zzpVar.zzc()) : null);
                            zza(sb4, 2, "double_value", zzpVar.zzi() ? Double.valueOf(zzpVar.zza()) : null);
                            zza(sb4, 2);
                            sb4.append("}\n");
                        }
                    }
                }
                List<zzgf.zzd> listZzas = zzkVar.zzas();
                zzkVar.zzab();
                if (listZzas != null) {
                    for (zzgf.zzd zzdVar : listZzas) {
                        if (zzdVar != null) {
                            zza(sb4, 2);
                            sb4.append("audience_membership {\n");
                            if (zzdVar.zzg()) {
                                zza(sb4, 2, "audience_id", Integer.valueOf(zzdVar.zza()));
                            }
                            if (zzdVar.zzh()) {
                                zza(sb4, 2, "new_audience", Boolean.valueOf(zzdVar.zzf()));
                            }
                            zza(sb4, 2, "current_data", zzdVar.zzd());
                            if (zzdVar.zzi()) {
                                zza(sb4, 2, "previous_data", zzdVar.zze());
                            }
                            zza(sb4, 2);
                            sb4.append("}\n");
                        }
                    }
                }
                List<zzgf.zzf> listZzat = zzkVar.zzat();
                if (listZzat != null) {
                    for (zzgf.zzf zzfVar : listZzat) {
                        if (zzfVar != null) {
                            zza(sb4, 2);
                            sb4.append("event {\n");
                            zza(sb4, 2, "name", zzi().zza(zzfVar.zzg()));
                            if (zzfVar.zzk()) {
                                zza(sb4, 2, "timestamp_millis", Long.valueOf(zzfVar.zzd()));
                            }
                            if (zzfVar.zzj()) {
                                zza(sb4, 2, "previous_timestamp_millis", Long.valueOf(zzfVar.zzc()));
                            }
                            if (zzfVar.zzi()) {
                                zza(sb4, 2, "count", Integer.valueOf(zzfVar.zza()));
                            }
                            if (zzfVar.zzb() != 0) {
                                zza(sb4, 2, zzfVar.zzh());
                            }
                            zza(sb4, 2);
                            sb4.append("}\n");
                        }
                    }
                }
                zza(sb4, 1);
                sb4.append("}\n");
            }
        }
        sb4.append("} // End-of-batch\n");
        return sb4.toString();
    }

    public final String zza(zzfw.zzb zzbVar) {
        if (zzbVar == null) {
            return "null";
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("\nevent_filter {\n");
        if (zzbVar.zzl()) {
            zza(sb4, 0, "filter_id", Integer.valueOf(zzbVar.zzb()));
        }
        zza(sb4, 0, Key.EVENT_NAME, zzi().zza(zzbVar.zzf()));
        String strZza = zza(zzbVar.zzh(), zzbVar.zzi(), zzbVar.zzj());
        if (!strZza.isEmpty()) {
            zza(sb4, 0, "filter_type", strZza);
        }
        if (zzbVar.zzk()) {
            zza(sb4, 1, "event_count_filter", zzbVar.zze());
        }
        if (zzbVar.zza() > 0) {
            sb4.append("  filters {\n");
            Iterator<zzfw.zzc> it = zzbVar.zzg().iterator();
            while (it.hasNext()) {
                zza(sb4, 2, it.next());
            }
        }
        zza(sb4, 1);
        sb4.append("}\n}\n");
        return sb4.toString();
    }

    private static String zza(boolean z14, boolean z15, boolean z16) {
        StringBuilder sb4 = new StringBuilder();
        if (z14) {
            sb4.append("Dynamic ");
        }
        if (z15) {
            sb4.append("Sequence ");
        }
        if (z16) {
            sb4.append("Session-Scoped ");
        }
        return sb4.toString();
    }

    public final String zza(zzfw.zze zzeVar) {
        if (zzeVar == null) {
            return "null";
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("\nproperty_filter {\n");
        if (zzeVar.zzi()) {
            zza(sb4, 0, "filter_id", Integer.valueOf(zzeVar.zza()));
        }
        zza(sb4, 0, "property_name", zzi().zzc(zzeVar.zze()));
        String strZza = zza(zzeVar.zzf(), zzeVar.zzg(), zzeVar.zzh());
        if (!strZza.isEmpty()) {
            zza(sb4, 0, "filter_type", strZza);
        }
        zza(sb4, 1, zzeVar.zzb());
        sb4.append("}\n");
        return sb4.toString();
    }

    public final List<Long> zza(List<Long> list, List<Integer> list2) throws IllegalStateException {
        int i14;
        ArrayList arrayList = new ArrayList(list);
        for (Integer num : list2) {
            if (num.intValue() < 0) {
                zzj().zzr().zza("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    zzj().zzr().zza("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i15 = size2;
            i14 = size;
            size = i15;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i14);
    }

    public static List<Long> zza(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i14 = 0; i14 < length; i14++) {
            long j14 = 0;
            for (int i15 = 0; i15 < 64; i15++) {
                int i16 = (i14 << 6) + i15;
                if (i16 < bitSet.length()) {
                    if (bitSet.get(i16)) {
                        j14 |= 1 << i15;
                    }
                }
            }
            arrayList.add(Long.valueOf(j14));
        }
        return arrayList;
    }

    public final Map<String, Object> zza(Bundle bundle, boolean z14) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z15 = obj instanceof Parcelable[];
            if (z15 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z14) {
                    ArrayList arrayList = new ArrayList();
                    if (z15) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(zza((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        int i14 = 0;
                        while (i14 < size) {
                            Object obj2 = arrayList2.get(i14);
                            i14++;
                            if (obj2 instanceof Bundle) {
                                arrayList.add(zza((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(zza((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    public static void zza(zzgf.zzf.zza zzaVar, String str, Object obj) {
        List<zzgf.zzh> listZzf = zzaVar.zzf();
        int i14 = 0;
        while (true) {
            if (i14 >= listZzf.size()) {
                i14 = -1;
                break;
            } else if (str.equals(listZzf.get(i14).zzg())) {
                break;
            } else {
                i14++;
            }
        }
        zzgf.zzh.zza zzaVarZza = zzgf.zzh.zze().zza(str);
        if (obj instanceof Long) {
            zzaVarZza.zza(((Long) obj).longValue());
        } else if (obj instanceof String) {
            zzaVarZza.zzb((String) obj);
        } else if (obj instanceof Double) {
            zzaVarZza.zza(((Double) obj).doubleValue());
        }
        if (i14 >= 0) {
            zzaVar.zza(i14, zzaVarZza);
        } else {
            zzaVar.zza(zzaVarZza);
        }
    }

    private static void zza(Uri.Builder builder, String[] strArr, Bundle bundle, Set<String> set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                zza(builder, str3, string, set);
            }
        }
    }

    private static void zza(StringBuilder sb4, int i14, String str, zzgf.zzm zzmVar) {
        if (zzmVar == null) {
            return;
        }
        zza(sb4, 3);
        sb4.append(str);
        sb4.append(" {\n");
        if (zzmVar.zzb() != 0) {
            zza(sb4, 4);
            sb4.append("results: ");
            int i15 = 0;
            for (Long l14 : zzmVar.zzi()) {
                int i16 = i15 + 1;
                if (i15 != 0) {
                    sb4.append(", ");
                }
                sb4.append(l14);
                i15 = i16;
            }
            sb4.append('\n');
        }
        if (zzmVar.zzd() != 0) {
            zza(sb4, 4);
            sb4.append("status: ");
            int i17 = 0;
            for (Long l15 : zzmVar.zzk()) {
                int i18 = i17 + 1;
                if (i17 != 0) {
                    sb4.append(", ");
                }
                sb4.append(l15);
                i17 = i18;
            }
            sb4.append('\n');
        }
        if (zzmVar.zza() != 0) {
            zza(sb4, 4);
            sb4.append("dynamic_filter_timestamps: {");
            int i19 = 0;
            for (zzgf.zze zzeVar : zzmVar.zzh()) {
                int i24 = i19 + 1;
                if (i19 != 0) {
                    sb4.append(", ");
                }
                sb4.append(zzeVar.zzf() ? Integer.valueOf(zzeVar.zza()) : null);
                sb4.append(":");
                sb4.append(zzeVar.zze() ? Long.valueOf(zzeVar.zzb()) : null);
                i19 = i24;
            }
            sb4.append("}\n");
        }
        if (zzmVar.zzc() != 0) {
            zza(sb4, 4);
            sb4.append("sequence_filter_timestamps: {");
            int i25 = 0;
            for (zzgf.zzn zznVar : zzmVar.zzj()) {
                int i26 = i25 + 1;
                if (i25 != 0) {
                    sb4.append(", ");
                }
                sb4.append(zznVar.zzf() ? Integer.valueOf(zznVar.zzb()) : null);
                sb4.append(": [");
                Iterator<Long> it = zznVar.zze().iterator();
                int i27 = 0;
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    int i28 = i27 + 1;
                    if (i27 != 0) {
                        sb4.append(", ");
                    }
                    sb4.append(jLongValue);
                    i27 = i28;
                }
                sb4.append("]");
                i25 = i26;
            }
            sb4.append("}\n");
        }
        zza(sb4, 3);
        sb4.append("}\n");
    }

    private final void zza(StringBuilder sb4, int i14, List<zzgf.zzh> list) {
        if (list == null) {
            return;
        }
        int i15 = i14 + 1;
        for (zzgf.zzh zzhVar : list) {
            if (zzhVar != null) {
                zza(sb4, i15);
                sb4.append("param {\n");
                zza(sb4, i15, "name", zzhVar.zzm() ? zzi().zzb(zzhVar.zzg()) : null);
                zza(sb4, i15, "string_value", zzhVar.zzn() ? zzhVar.zzh() : null);
                zza(sb4, i15, "int_value", zzhVar.zzl() ? Long.valueOf(zzhVar.zzd()) : null);
                zza(sb4, i15, "double_value", zzhVar.zzj() ? Double.valueOf(zzhVar.zza()) : null);
                if (zzhVar.zzc() > 0) {
                    zza(sb4, i15, zzhVar.zzi());
                }
                zza(sb4, i15);
                sb4.append("}\n");
            }
        }
    }

    private final void zza(StringBuilder sb4, int i14, zzfw.zzc zzcVar) {
        if (zzcVar == null) {
            return;
        }
        zza(sb4, i14);
        sb4.append("filter {\n");
        if (zzcVar.zzg()) {
            zza(sb4, i14, "complement", Boolean.valueOf(zzcVar.zzf()));
        }
        if (zzcVar.zzi()) {
            zza(sb4, i14, "param_name", zzi().zzb(zzcVar.zze()));
        }
        if (zzcVar.zzj()) {
            int i15 = i14 + 1;
            zzfw.zzf zzfVarZzd = zzcVar.zzd();
            if (zzfVarZzd != null) {
                zza(sb4, i15);
                sb4.append("string_filter");
                sb4.append(" {\n");
                if (zzfVarZzd.zzj()) {
                    zza(sb4, i15, "match_type", zzfVarZzd.zzb().name());
                }
                if (zzfVarZzd.zzi()) {
                    zza(sb4, i15, "expression", zzfVarZzd.zze());
                }
                if (zzfVarZzd.zzh()) {
                    zza(sb4, i15, "case_sensitive", Boolean.valueOf(zzfVarZzd.zzg()));
                }
                if (zzfVarZzd.zza() > 0) {
                    zza(sb4, i14 + 2);
                    sb4.append("expression_list {\n");
                    for (String str : zzfVarZzd.zzf()) {
                        zza(sb4, i14 + 3);
                        sb4.append(str);
                        sb4.append("\n");
                    }
                    sb4.append("}\n");
                }
                zza(sb4, i15);
                sb4.append("}\n");
            }
        }
        if (zzcVar.zzh()) {
            zza(sb4, i14 + 1, "number_filter", zzcVar.zzc());
        }
        zza(sb4, i14);
        sb4.append("}\n");
    }

    private static void zza(StringBuilder sb4, int i14) {
        for (int i15 = 0; i15 < i14; i15++) {
            sb4.append("  ");
        }
    }

    private static void zza(StringBuilder sb4, int i14, String str, zzfw.zzd zzdVar) {
        if (zzdVar == null) {
            return;
        }
        zza(sb4, i14);
        sb4.append(str);
        sb4.append(" {\n");
        if (zzdVar.zzh()) {
            zza(sb4, i14, "comparison_type", zzdVar.zza().name());
        }
        if (zzdVar.zzj()) {
            zza(sb4, i14, "match_as_float", Boolean.valueOf(zzdVar.zzg()));
        }
        if (zzdVar.zzi()) {
            zza(sb4, i14, "comparison_value", zzdVar.zzd());
        }
        if (zzdVar.zzl()) {
            zza(sb4, i14, "min_comparison_value", zzdVar.zzf());
        }
        if (zzdVar.zzk()) {
            zza(sb4, i14, "max_comparison_value", zzdVar.zze());
        }
        zza(sb4, i14);
        sb4.append("}\n");
    }

    private static void zza(Uri.Builder builder, String str, String str2, Set<String> set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    private static void zza(StringBuilder sb4, int i14, String str, Object obj) {
        if (obj == null) {
            return;
        }
        zza(sb4, i14 + 1);
        sb4.append(str);
        sb4.append(": ");
        sb4.append(obj);
        sb4.append('\n');
    }

    public final void zza(zzgf.zzh.zza zzaVar, Object obj) throws IllegalStateException {
        Preconditions.checkNotNull(obj);
        zzaVar.zze().zzc().zzb().zzd();
        if (obj instanceof String) {
            zzaVar.zzb((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzaVar.zza(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            zzaVar.zza(((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            ArrayList arrayList = new ArrayList();
            for (Bundle bundle : (Bundle[]) obj) {
                if (bundle != null) {
                    zzgf.zzh.zza zzaVarZze = zzgf.zzh.zze();
                    for (String str : bundle.keySet()) {
                        zzgf.zzh.zza zzaVarZza = zzgf.zzh.zze().zza(str);
                        Object obj2 = bundle.get(str);
                        if (obj2 instanceof Long) {
                            zzaVarZza.zza(((Long) obj2).longValue());
                        } else if (obj2 instanceof String) {
                            zzaVarZza.zzb((String) obj2);
                        } else if (obj2 instanceof Double) {
                            zzaVarZza.zza(((Double) obj2).doubleValue());
                        }
                        zzaVarZze.zza(zzaVarZza);
                    }
                    if (zzaVarZze.zza() > 0) {
                        arrayList.add((zzgf.zzh) ((com.google.android.gms.internal.measurement.zzkg) zzaVarZze.zzaj()));
                    }
                }
            }
            zzaVar.zza(arrayList);
            return;
        }
        zzj().zzg().zza("Ignoring invalid (type) event param value", obj);
    }

    public final void zza(zzgf.zzp.zza zzaVar, Object obj) throws IllegalStateException {
        Preconditions.checkNotNull(obj);
        zzaVar.zzc().zzb().zza();
        if (obj instanceof String) {
            zzaVar.zzb((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzaVar.zza(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            zzaVar.zza(((Double) obj).doubleValue());
        } else {
            zzj().zzg().zza("Ignoring invalid (type) user attribute value", obj);
        }
    }

    public static boolean zza(zzbl zzblVar, zzp zzpVar) {
        Preconditions.checkNotNull(zzblVar);
        Preconditions.checkNotNull(zzpVar);
        return (TextUtils.isEmpty(zzpVar.zzb) && TextUtils.isEmpty(zzpVar.zzp)) ? false : true;
    }

    public static boolean zza(List<Long> list, int i14) {
        if (i14 < (list.size() << 6)) {
            return ((1 << (i14 % 64)) & list.get(i14 / 64).longValue()) != 0;
        }
        return false;
    }

    public final boolean zza(long j14, long j15) {
        return j14 == 0 || j15 <= 0 || Math.abs(zzb().currentTimeMillis() - j14) > j15;
    }
}
