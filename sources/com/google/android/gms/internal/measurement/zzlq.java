package com.google.android.gms.internal.measurement;

import com.appsflyer.attribution.RequestError;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.maps.model.PinConfig;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
final class zzlq<T> implements zzme<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzmz.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzlm zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzlu zzn;
    private final zzkw zzo;
    private final zzmu<?, ?> zzp;
    private final zzjv<?> zzq;
    private final zzlj zzr;

    private zzlq(int[] iArr, Object[] objArr, int i14, int i15, zzlm zzlmVar, boolean z14, int[] iArr2, int i16, int i17, zzlu zzluVar, zzkw zzkwVar, zzmu<?, ?> zzmuVar, zzjv<?> zzjvVar, zzlj zzljVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i14;
        this.zzf = i15;
        this.zzi = zzlmVar instanceof zzkg;
        this.zzh = zzjvVar != null && zzjvVar.zza(zzlmVar);
        this.zzj = false;
        this.zzk = iArr2;
        this.zzl = i16;
        this.zzm = i17;
        this.zzn = zzluVar;
        this.zzo = zzkwVar;
        this.zzp = zzmuVar;
        this.zzq = zzjvVar;
        this.zzg = zzlmVar;
        this.zzr = zzljVar;
    }

    private static <T> double zza(T t14, long j14) {
        return ((Double) zzmz.zze(t14, j14)).doubleValue();
    }

    private static <T> float zzb(T t14, long j14) {
        return ((Float) zzmz.zze(t14, j14)).floatValue();
    }

    private static <T> int zzc(T t14, long j14) {
        return ((Integer) zzmz.zze(t14, j14)).intValue();
    }

    private static <T> long zzd(T t14, long j14) {
        return ((Long) zzmz.zze(t14, j14)).longValue();
    }

    private final zzme zze(int i14) {
        int i15 = (i14 / 3) << 1;
        zzme zzmeVar = (zzme) this.zzd[i15];
        if (zzmeVar != null) {
            return zzmeVar;
        }
        zzme<T> zzmeVarZza = zzma.zza().zza((Class) this.zzd[i15 + 1]);
        this.zzd[i15] = zzmeVarZza;
        return zzmeVarZza;
    }

    private final Object zzf(int i14) {
        return this.zzd[(i14 / 3) << 1];
    }

    private static boolean zzg(int i14) {
        return (i14 & 536870912) != 0;
    }

    private static int zza(byte[] bArr, int i14, int i15, zzng zzngVar, Class<?> cls, zzit zzitVar) throws IOException {
        switch (zzlt.zza[zzngVar.ordinal()]) {
            case 1:
                int iZzd = zziu.zzd(bArr, i14, zzitVar);
                zzitVar.zzc = Boolean.valueOf(zzitVar.zzb != 0);
                return iZzd;
            case 2:
                return zziu.zza(bArr, i14, zzitVar);
            case 3:
                zzitVar.zzc = Double.valueOf(zziu.zza(bArr, i14));
                return i14 + 8;
            case 4:
            case 5:
                zzitVar.zzc = Integer.valueOf(zziu.zzc(bArr, i14));
                return i14 + 4;
            case 6:
            case 7:
                zzitVar.zzc = Long.valueOf(zziu.zzd(bArr, i14));
                return i14 + 8;
            case 8:
                zzitVar.zzc = Float.valueOf(zziu.zzb(bArr, i14));
                return i14 + 4;
            case 9:
            case 10:
            case 11:
                int iZzc = zziu.zzc(bArr, i14, zzitVar);
                zzitVar.zzc = Integer.valueOf(zzitVar.zza);
                return iZzc;
            case 12:
            case 13:
                int iZzd2 = zziu.zzd(bArr, i14, zzitVar);
                zzitVar.zzc = Long.valueOf(zzitVar.zzb);
                return iZzd2;
            case 14:
                return zziu.zza(zzma.zza().zza((Class) cls), bArr, i14, i15, zzitVar);
            case 15:
                int iZzc2 = zziu.zzc(bArr, i14, zzitVar);
                zzitVar.zzc = Integer.valueOf(zzjk.zze(zzitVar.zza));
                return iZzc2;
            case 16:
                int iZzd3 = zziu.zzd(bArr, i14, zzitVar);
                zzitVar.zzc = Long.valueOf(zzjk.zza(zzitVar.zzb));
                return iZzd3;
            case 17:
                return zziu.zzb(bArr, i14, zzitVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private final int zzc(int i14) {
        return this.zzc[i14 + 1];
    }

    private final zzkl zzd(int i14) {
        return (zzkl) this.zzd[((i14 / 3) << 1) + 1];
    }

    private static void zzf(Object obj) {
        if (zzg(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + String.valueOf(obj));
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzkg) {
            return ((zzkg) obj).zzcq();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final int zzb(T t14) {
        int i14;
        int iZza;
        int length = this.zzc.length;
        int i15 = 0;
        for (int i16 = 0; i16 < length; i16 += 3) {
            int iZzc = zzc(i16);
            int i17 = this.zzc[i16];
            long j14 = 1048575 & iZzc;
            int iHashCode = 37;
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    i14 = i15 * 53;
                    iZza = zzkj.zza(Double.doubleToLongBits(zzmz.zza(t14, j14)));
                    i15 = i14 + iZza;
                    break;
                case 1:
                    i14 = i15 * 53;
                    iZza = Float.floatToIntBits(zzmz.zzb(t14, j14));
                    i15 = i14 + iZza;
                    break;
                case 2:
                    i14 = i15 * 53;
                    iZza = zzkj.zza(zzmz.zzd(t14, j14));
                    i15 = i14 + iZza;
                    break;
                case 3:
                    i14 = i15 * 53;
                    iZza = zzkj.zza(zzmz.zzd(t14, j14));
                    i15 = i14 + iZza;
                    break;
                case 4:
                    i14 = i15 * 53;
                    iZza = zzmz.zzc(t14, j14);
                    i15 = i14 + iZza;
                    break;
                case 5:
                    i14 = i15 * 53;
                    iZza = zzkj.zza(zzmz.zzd(t14, j14));
                    i15 = i14 + iZza;
                    break;
                case 6:
                    i14 = i15 * 53;
                    iZza = zzmz.zzc(t14, j14);
                    i15 = i14 + iZza;
                    break;
                case 7:
                    i14 = i15 * 53;
                    iZza = zzkj.zza(zzmz.zzh(t14, j14));
                    i15 = i14 + iZza;
                    break;
                case 8:
                    i14 = i15 * 53;
                    iZza = ((String) zzmz.zze(t14, j14)).hashCode();
                    i15 = i14 + iZza;
                    break;
                case 9:
                    Object objZze = zzmz.zze(t14, j14);
                    if (objZze != null) {
                        iHashCode = objZze.hashCode();
                    }
                    i15 = (i15 * 53) + iHashCode;
                    break;
                case 10:
                    i14 = i15 * 53;
                    iZza = zzmz.zze(t14, j14).hashCode();
                    i15 = i14 + iZza;
                    break;
                case 11:
                    i14 = i15 * 53;
                    iZza = zzmz.zzc(t14, j14);
                    i15 = i14 + iZza;
                    break;
                case 12:
                    i14 = i15 * 53;
                    iZza = zzmz.zzc(t14, j14);
                    i15 = i14 + iZza;
                    break;
                case 13:
                    i14 = i15 * 53;
                    iZza = zzmz.zzc(t14, j14);
                    i15 = i14 + iZza;
                    break;
                case 14:
                    i14 = i15 * 53;
                    iZza = zzkj.zza(zzmz.zzd(t14, j14));
                    i15 = i14 + iZza;
                    break;
                case 15:
                    i14 = i15 * 53;
                    iZza = zzmz.zzc(t14, j14);
                    i15 = i14 + iZza;
                    break;
                case 16:
                    i14 = i15 * 53;
                    iZza = zzkj.zza(zzmz.zzd(t14, j14));
                    i15 = i14 + iZza;
                    break;
                case 17:
                    Object objZze2 = zzmz.zze(t14, j14);
                    if (objZze2 != null) {
                        iHashCode = objZze2.hashCode();
                    }
                    i15 = (i15 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case ConnectionResult.API_DISABLED /* 23 */:
                case 24:
                case 25:
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                case 27:
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                case 29:
                case 30:
                case 31:
                case 32:
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                case 36:
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                case 38:
                case 39:
                case 40:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                case 43:
                case 44:
                case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                case 46:
                case 47:
                case 48:
                case 49:
                    i14 = i15 * 53;
                    iZza = zzmz.zze(t14, j14).hashCode();
                    i15 = i14 + iZza;
                    break;
                case 50:
                    i14 = i15 * 53;
                    iZza = zzmz.zze(t14, j14).hashCode();
                    i15 = i14 + iZza;
                    break;
                case 51:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = zzkj.zza(Double.doubleToLongBits(zza(t14, j14)));
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = Float.floatToIntBits(zzb(t14, j14));
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = zzkj.zza(zzd(t14, j14));
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = zzkj.zza(zzd(t14, j14));
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = zzc(t14, j14);
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = zzkj.zza(zzd(t14, j14));
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = zzc(t14, j14);
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = zzkj.zza(zze(t14, j14));
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = ((String) zzmz.zze(t14, j14)).hashCode();
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = zzmz.zze(t14, j14).hashCode();
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = zzmz.zze(t14, j14).hashCode();
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = zzc(t14, j14);
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = zzc(t14, j14);
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = zzc(t14, j14);
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = zzkj.zza(zzd(t14, j14));
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = zzc(t14, j14);
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = zzkj.zza(zzd(t14, j14));
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzc((zzlq<T>) t14, i17, i16)) {
                        i14 = i15 * 53;
                        iZza = zzmz.zze(t14, j14).hashCode();
                        i15 = i14 + iZza;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode2 = (i15 * 53) + this.zzp.zzd(t14).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzq.zza(t14).hashCode() : iHashCode2;
    }

    public static zzmx zzc(Object obj) {
        zzkg zzkgVar = (zzkg) obj;
        zzmx zzmxVar = zzkgVar.zzb;
        if (zzmxVar != zzmx.zzc()) {
            return zzmxVar;
        }
        zzmx zzmxVarZzd = zzmx.zzd();
        zzkgVar.zzb = zzmxVarZzd;
        return zzmxVarZzd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    @Override // com.google.android.gms.internal.measurement.zzme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzd(T r8) {
        /*
            r7 = this;
            boolean r0 = zzg(r8)
            if (r0 != 0) goto L8
            goto L92
        L8:
            boolean r0 = r8 instanceof com.google.android.gms.internal.measurement.zzkg
            r1 = 0
            if (r0 == 0) goto L1b
            r0 = r8
            com.google.android.gms.internal.measurement.zzkg r0 = (com.google.android.gms.internal.measurement.zzkg) r0
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0.zzc(r2)
            r0.zza = r1
            r0.zzcp()
        L1b:
            int[] r0 = r7.zzc
            int r0 = r0.length
        L1e:
            if (r1 >= r0) goto L84
            int r2 = r7.zzc(r1)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r2
            long r3 = (long) r3
            r5 = 267386880(0xff00000, float:2.3665827E-29)
            r2 = r2 & r5
            int r2 = r2 >>> 20
            r5 = 9
            if (r2 == r5) goto L6e
            r5 = 60
            if (r2 == r5) goto L56
            r5 = 68
            if (r2 == r5) goto L56
            switch(r2) {
                case 17: goto L6e;
                case 18: goto L50;
                case 19: goto L50;
                case 20: goto L50;
                case 21: goto L50;
                case 22: goto L50;
                case 23: goto L50;
                case 24: goto L50;
                case 25: goto L50;
                case 26: goto L50;
                case 27: goto L50;
                case 28: goto L50;
                case 29: goto L50;
                case 30: goto L50;
                case 31: goto L50;
                case 32: goto L50;
                case 33: goto L50;
                case 34: goto L50;
                case 35: goto L50;
                case 36: goto L50;
                case 37: goto L50;
                case 38: goto L50;
                case 39: goto L50;
                case 40: goto L50;
                case 41: goto L50;
                case 42: goto L50;
                case 43: goto L50;
                case 44: goto L50;
                case 45: goto L50;
                case 46: goto L50;
                case 47: goto L50;
                case 48: goto L50;
                case 49: goto L50;
                case 50: goto L3e;
                default: goto L3d;
            }
        L3d:
            goto L81
        L3e:
            sun.misc.Unsafe r2 = com.google.android.gms.internal.measurement.zzlq.zzb
            java.lang.Object r5 = r2.getObject(r8, r3)
            if (r5 == 0) goto L81
            com.google.android.gms.internal.measurement.zzlj r6 = r7.zzr
            java.lang.Object r5 = r6.zzc(r5)
            r2.putObject(r8, r3, r5)
            goto L81
        L50:
            com.google.android.gms.internal.measurement.zzkw r2 = r7.zzo
            r2.zzb(r8, r3)
            goto L81
        L56:
            int[] r2 = r7.zzc
            r2 = r2[r1]
            boolean r2 = r7.zzc(r8, r2, r1)
            if (r2 == 0) goto L81
            com.google.android.gms.internal.measurement.zzme r2 = r7.zze(r1)
            sun.misc.Unsafe r5 = com.google.android.gms.internal.measurement.zzlq.zzb
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.zzd(r3)
            goto L81
        L6e:
            boolean r2 = r7.zzc(r8, r1)
            if (r2 == 0) goto L81
            com.google.android.gms.internal.measurement.zzme r2 = r7.zze(r1)
            sun.misc.Unsafe r5 = com.google.android.gms.internal.measurement.zzlq.zzb
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.zzd(r3)
        L81:
            int r1 = r1 + 3
            goto L1e
        L84:
            com.google.android.gms.internal.measurement.zzmu<?, ?> r0 = r7.zzp
            r0.zzf(r8)
            boolean r0 = r7.zzh
            if (r0 == 0) goto L92
            com.google.android.gms.internal.measurement.zzjv<?> r7 = r7.zzq
            r7.zzc(r8)
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlq.zzd(java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c7  */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21, types: [com.google.android.gms.internal.measurement.zzme] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v7, types: [com.google.android.gms.internal.measurement.zzme] */
    @Override // com.google.android.gms.internal.measurement.zzme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zze(T r15) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlq.zze(java.lang.Object):boolean");
    }

    private final boolean zzc(T t14, T t15, int i14) {
        return zzc((zzlq<T>) t14, i14) == zzc((zzlq<T>) t15, i14);
    }

    private final boolean zzc(T t14, int i14) {
        int iZzb = zzb(i14);
        long j14 = iZzb & 1048575;
        if (j14 != 1048575) {
            return ((1 << (iZzb >>> 20)) & zzmz.zzc(t14, j14)) != 0;
        }
        int iZzc = zzc(i14);
        long j15 = iZzc & 1048575;
        switch ((iZzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzmz.zza(t14, j15)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzmz.zzb(t14, j15)) != 0;
            case 2:
                return zzmz.zzd(t14, j15) != 0;
            case 3:
                return zzmz.zzd(t14, j15) != 0;
            case 4:
                return zzmz.zzc(t14, j15) != 0;
            case 5:
                return zzmz.zzd(t14, j15) != 0;
            case 6:
                return zzmz.zzc(t14, j15) != 0;
            case 7:
                return zzmz.zzh(t14, j15);
            case 8:
                Object objZze = zzmz.zze(t14, j15);
                if (objZze instanceof String) {
                    return !((String) objZze).isEmpty();
                }
                if (objZze instanceof zziy) {
                    return !zziy.zza.equals(objZze);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzmz.zze(t14, j15) != null;
            case 10:
                return !zziy.zza.equals(zzmz.zze(t14, j15));
            case 11:
                return zzmz.zzc(t14, j15) != 0;
            case 12:
                return zzmz.zzc(t14, j15) != 0;
            case 13:
                return zzmz.zzc(t14, j15) != 0;
            case 14:
                return zzmz.zzd(t14, j15) != 0;
            case 15:
                return zzmz.zzc(t14, j15) != 0;
            case 16:
                return zzmz.zzd(t14, j15) != 0;
            case 17:
                return zzmz.zze(t14, j15) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.measurement.zzme
    public final int zza(T t14) {
        int i14;
        int iZza;
        int iZza2;
        int iZzb;
        int iZzd;
        int iZzf;
        int iZzg;
        zzlq<T> zzlqVar = this;
        T t15 = t14;
        Unsafe unsafe = zzb;
        int i15 = 1048575;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 1048575;
        while (i16 < zzlqVar.zzc.length) {
            int iZzc = zzlqVar.zzc(i16);
            int i24 = (267386880 & iZzc) >>> 20;
            int[] iArr = zzlqVar.zzc;
            int i25 = iArr[i16];
            int i26 = iArr[i16 + 2];
            int i27 = i26 & i15;
            if (i24 <= 17) {
                if (i27 != i19) {
                    i17 = i27 == i15 ? 0 : unsafe.getInt(t15, i27);
                    i19 = i27;
                }
                i14 = 1 << (i26 >>> 20);
            } else {
                i14 = 0;
            }
            long j14 = iZzc & i15;
            if (i24 >= zzkb.zza.zza()) {
                zzkb.zzb.zza();
            }
            int i28 = i18;
            switch (i24) {
                case 0:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZza = zzjn.zza(i25, MapConstants.DEFAULT_COORDINATE);
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case 1:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZza2 = zzjn.zza(i25, 0.0f);
                        i18 = i28 + iZza2;
                        zzlqVar = this;
                        t15 = t14;
                        break;
                    }
                    zzlqVar = this;
                    t15 = t14;
                    i18 = i28;
                    break;
                case 2:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZzb = zzjn.zzb(i25, unsafe.getLong(t15, j14));
                        i18 = i28 + iZzb;
                        zzlqVar = this;
                        break;
                    }
                    zzlqVar = this;
                    i18 = i28;
                    break;
                case 3:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZzb = zzjn.zze(i25, unsafe.getLong(t15, j14));
                        i18 = i28 + iZzb;
                        zzlqVar = this;
                        break;
                    }
                    zzlqVar = this;
                    i18 = i28;
                    break;
                case 4:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZzb = zzjn.zzc(i25, unsafe.getInt(t15, j14));
                        i18 = i28 + iZzb;
                        zzlqVar = this;
                        break;
                    }
                    zzlqVar = this;
                    i18 = i28;
                    break;
                case 5:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZza2 = zzjn.zza(i25, 0L);
                        i18 = i28 + iZza2;
                        zzlqVar = this;
                        t15 = t14;
                        break;
                    }
                    zzlqVar = this;
                    t15 = t14;
                    i18 = i28;
                    break;
                case 6:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZza2 = zzjn.zzb(i25, 0);
                        i18 = i28 + iZza2;
                        zzlqVar = this;
                        t15 = t14;
                        break;
                    }
                    zzlqVar = this;
                    t15 = t14;
                    i18 = i28;
                    break;
                case 7:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZza2 = zzjn.zza(i25, true);
                        i18 = i28 + iZza2;
                        zzlqVar = this;
                        t15 = t14;
                        break;
                    }
                    zzlqVar = this;
                    t15 = t14;
                    i18 = i28;
                    break;
                case 8:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        Object object = unsafe.getObject(t15, j14);
                        if (object instanceof zziy) {
                            iZzb = zzjn.zza(i25, (zziy) object);
                        } else {
                            iZzb = zzjn.zza(i25, (String) object);
                        }
                        i18 = i28 + iZzb;
                        zzlqVar = this;
                        break;
                    }
                    zzlqVar = this;
                    i18 = i28;
                    break;
                case 9:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZza = zzmg.zza(i25, unsafe.getObject(t15, j14), (zzme<?>) zzlqVar.zze(i16));
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case 10:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZzb = zzjn.zza(i25, (zziy) unsafe.getObject(t15, j14));
                        i18 = i28 + iZzb;
                        zzlqVar = this;
                        break;
                    }
                    zzlqVar = this;
                    i18 = i28;
                    break;
                case 11:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZzb = zzjn.zzf(i25, unsafe.getInt(t15, j14));
                        i18 = i28 + iZzb;
                        zzlqVar = this;
                        break;
                    }
                    zzlqVar = this;
                    i18 = i28;
                    break;
                case 12:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZzb = zzjn.zza(i25, unsafe.getInt(t15, j14));
                        i18 = i28 + iZzb;
                        zzlqVar = this;
                        break;
                    }
                    zzlqVar = this;
                    i18 = i28;
                    break;
                case 13:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZza2 = zzjn.zzd(i25, 0);
                        i18 = i28 + iZza2;
                        zzlqVar = this;
                        t15 = t14;
                        break;
                    }
                    zzlqVar = this;
                    t15 = t14;
                    i18 = i28;
                    break;
                case 14:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZza2 = zzjn.zzc(i25, 0L);
                        i18 = i28 + iZza2;
                        zzlqVar = this;
                        t15 = t14;
                        break;
                    }
                    zzlqVar = this;
                    t15 = t14;
                    i18 = i28;
                    break;
                case 15:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZzb = zzjn.zze(i25, unsafe.getInt(t15, j14));
                        i18 = i28 + iZzb;
                        zzlqVar = this;
                        break;
                    }
                    zzlqVar = this;
                    i18 = i28;
                    break;
                case 16:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZzb = zzjn.zzd(i25, unsafe.getLong(t15, j14));
                        i18 = i28 + iZzb;
                        zzlqVar = this;
                        break;
                    }
                    zzlqVar = this;
                    i18 = i28;
                    break;
                case 17:
                    if (zzlqVar.zza((zzlq<T>) t15, i16, i19, i17, i14)) {
                        iZza = zzjn.zza(i25, (zzlm) unsafe.getObject(t15, j14), zzlqVar.zze(i16));
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case 18:
                    iZza = zzmg.zzd(i25, (List) unsafe.getObject(t15, j14), false);
                    i18 = i28 + iZza;
                    break;
                case 19:
                    iZza = zzmg.zzc(i25, (List) unsafe.getObject(t15, j14), false);
                    i18 = i28 + iZza;
                    break;
                case 20:
                    iZza = zzmg.zzf(i25, (List) unsafe.getObject(t15, j14), false);
                    i18 = i28 + iZza;
                    break;
                case 21:
                    iZza = zzmg.zzj(i25, (List) unsafe.getObject(t15, j14), false);
                    i18 = i28 + iZza;
                    break;
                case 22:
                    iZza = zzmg.zze(i25, (List) unsafe.getObject(t15, j14), false);
                    i18 = i28 + iZza;
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    iZza = zzmg.zzd(i25, (List) unsafe.getObject(t15, j14), false);
                    i18 = i28 + iZza;
                    break;
                case 24:
                    iZza = zzmg.zzc(i25, (List) unsafe.getObject(t15, j14), false);
                    i18 = i28 + iZza;
                    break;
                case 25:
                    iZza = zzmg.zza(i25, (List<?>) unsafe.getObject(t15, j14), false);
                    i18 = i28 + iZza;
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    iZza = zzmg.zzb(i25, (List) unsafe.getObject(t15, j14));
                    i18 = i28 + iZza;
                    break;
                case 27:
                    iZza = zzmg.zzb(i25, (List<?>) unsafe.getObject(t15, j14), (zzme<?>) zzlqVar.zze(i16));
                    i18 = i28 + iZza;
                    break;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    iZza = zzmg.zza(i25, (List<zziy>) unsafe.getObject(t15, j14));
                    i18 = i28 + iZza;
                    break;
                case 29:
                    iZza = zzmg.zzi(i25, (List) unsafe.getObject(t15, j14), false);
                    i18 = i28 + iZza;
                    break;
                case 30:
                    iZza = zzmg.zzb(i25, (List<Integer>) unsafe.getObject(t15, j14), false);
                    i18 = i28 + iZza;
                    break;
                case 31:
                    iZza = zzmg.zzc(i25, (List) unsafe.getObject(t15, j14), false);
                    i18 = i28 + iZza;
                    break;
                case 32:
                    iZza = zzmg.zzd(i25, (List) unsafe.getObject(t15, j14), false);
                    i18 = i28 + iZza;
                    break;
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                    iZza = zzmg.zzg(i25, (List) unsafe.getObject(t15, j14), false);
                    i18 = i28 + iZza;
                    break;
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                    iZza = zzmg.zzh(i25, (List) unsafe.getObject(t15, j14), false);
                    i18 = i28 + iZza;
                    break;
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                    iZzd = zzmg.zzd((List) unsafe.getObject(t15, j14));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i25);
                        iZzg = zzjn.zzg(iZzd);
                        i18 = i28 + iZzf + iZzg + iZzd;
                        break;
                    }
                    i18 = i28;
                    break;
                case 36:
                    iZzd = zzmg.zzc((List) unsafe.getObject(t15, j14));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i25);
                        iZzg = zzjn.zzg(iZzd);
                        i18 = i28 + iZzf + iZzg + iZzd;
                        break;
                    }
                    i18 = i28;
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    iZzd = zzmg.zzf((List) unsafe.getObject(t15, j14));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i25);
                        iZzg = zzjn.zzg(iZzd);
                        i18 = i28 + iZzf + iZzg + iZzd;
                        break;
                    }
                    i18 = i28;
                    break;
                case 38:
                    iZzd = zzmg.zzj((List) unsafe.getObject(t15, j14));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i25);
                        iZzg = zzjn.zzg(iZzd);
                        i18 = i28 + iZzf + iZzg + iZzd;
                        break;
                    }
                    i18 = i28;
                    break;
                case 39:
                    iZzd = zzmg.zze((List) unsafe.getObject(t15, j14));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i25);
                        iZzg = zzjn.zzg(iZzd);
                        i18 = i28 + iZzf + iZzg + iZzd;
                        break;
                    }
                    i18 = i28;
                    break;
                case 40:
                    iZzd = zzmg.zzd((List) unsafe.getObject(t15, j14));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i25);
                        iZzg = zzjn.zzg(iZzd);
                        i18 = i28 + iZzf + iZzg + iZzd;
                        break;
                    }
                    i18 = i28;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    iZzd = zzmg.zzc((List) unsafe.getObject(t15, j14));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i25);
                        iZzg = zzjn.zzg(iZzd);
                        i18 = i28 + iZzf + iZzg + iZzd;
                        break;
                    }
                    i18 = i28;
                    break;
                case 42:
                    iZzd = zzmg.zza((List<?>) unsafe.getObject(t15, j14));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i25);
                        iZzg = zzjn.zzg(iZzd);
                        i18 = i28 + iZzf + iZzg + iZzd;
                        break;
                    }
                    i18 = i28;
                    break;
                case 43:
                    iZzd = zzmg.zzi((List) unsafe.getObject(t15, j14));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i25);
                        iZzg = zzjn.zzg(iZzd);
                        i18 = i28 + iZzf + iZzg + iZzd;
                        break;
                    }
                    i18 = i28;
                    break;
                case 44:
                    iZzd = zzmg.zzb((List) unsafe.getObject(t15, j14));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i25);
                        iZzg = zzjn.zzg(iZzd);
                        i18 = i28 + iZzf + iZzg + iZzd;
                        break;
                    }
                    i18 = i28;
                    break;
                case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                    iZzd = zzmg.zzc((List) unsafe.getObject(t15, j14));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i25);
                        iZzg = zzjn.zzg(iZzd);
                        i18 = i28 + iZzf + iZzg + iZzd;
                        break;
                    }
                    i18 = i28;
                    break;
                case 46:
                    iZzd = zzmg.zzd((List) unsafe.getObject(t15, j14));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i25);
                        iZzg = zzjn.zzg(iZzd);
                        i18 = i28 + iZzf + iZzg + iZzd;
                        break;
                    }
                    i18 = i28;
                    break;
                case 47:
                    iZzd = zzmg.zzg((List) unsafe.getObject(t15, j14));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i25);
                        iZzg = zzjn.zzg(iZzd);
                        i18 = i28 + iZzf + iZzg + iZzd;
                        break;
                    }
                    i18 = i28;
                    break;
                case 48:
                    iZzd = zzmg.zzh((List) unsafe.getObject(t15, j14));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i25);
                        iZzg = zzjn.zzg(iZzd);
                        i18 = i28 + iZzf + iZzg + iZzd;
                        break;
                    }
                    i18 = i28;
                    break;
                case 49:
                    iZza = zzmg.zza(i25, (List<zzlm>) unsafe.getObject(t15, j14), (zzme<?>) zzlqVar.zze(i16));
                    i18 = i28 + iZza;
                    break;
                case 50:
                    iZza = zzlqVar.zzr.zza(i25, unsafe.getObject(t15, j14), zzlqVar.zzf(i16));
                    i18 = i28 + iZza;
                    break;
                case 51:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzjn.zza(i25, MapConstants.DEFAULT_COORDINATE);
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case 52:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzjn.zza(i25, 0.0f);
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case 53:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzjn.zzb(i25, zzd(t15, j14));
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case 54:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzjn.zze(i25, zzd(t15, j14));
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case 55:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzjn.zzc(i25, zzc(t15, j14));
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case 56:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzjn.zza(i25, 0L);
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case 57:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzjn.zzb(i25, 0);
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case 58:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzjn.zza(i25, true);
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case 59:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        Object object2 = unsafe.getObject(t15, j14);
                        if (object2 instanceof zziy) {
                            iZza = zzjn.zza(i25, (zziy) object2);
                        } else {
                            iZza = zzjn.zza(i25, (String) object2);
                        }
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case 60:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzmg.zza(i25, unsafe.getObject(t15, j14), (zzme<?>) zzlqVar.zze(i16));
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzjn.zza(i25, (zziy) unsafe.getObject(t15, j14));
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzjn.zzf(i25, zzc(t15, j14));
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzjn.zza(i25, zzc(t15, j14));
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case 64:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzjn.zzd(i25, 0);
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzjn.zzc(i25, 0L);
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case 66:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzjn.zze(i25, zzc(t15, j14));
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case 67:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzjn.zzd(i25, zzd(t15, j14));
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                case 68:
                    if (zzlqVar.zzc((zzlq<T>) t15, i25, i16)) {
                        iZza = zzjn.zza(i25, (zzlm) unsafe.getObject(t15, j14), zzlqVar.zze(i16));
                        i18 = i28 + iZza;
                        break;
                    }
                    i18 = i28;
                    break;
                default:
                    i18 = i28;
                    break;
            }
            i16 += 3;
            i15 = 1048575;
        }
        zzmu<?, ?> zzmuVar = zzlqVar.zzp;
        int iZza3 = i18 + zzmuVar.zza((zzmu<?, ?>) zzmuVar.zzd(t15));
        if (!zzlqVar.zzh) {
            return iZza3;
        }
        zzjw<T> zzjwVarZza = zzlqVar.zzq.zza(t15);
        int iZzb2 = zzjwVarZza.zza.zzb();
        int iZza4 = 0;
        for (int i29 = 0; i29 < iZzb2; i29++) {
            Map.Entry entryZza = zzjwVarZza.zza.zza(i29);
            iZza4 += zzjw.zza((zzjy<?>) entryZza.getKey(), entryZza.getValue());
        }
        for (Map.Entry entry : zzjwVarZza.zza.zzc()) {
            iZza4 += zzjw.zza((zzjy<?>) entry.getKey(), entry.getValue());
        }
        return iZza3 + iZza4;
    }

    private static <T> boolean zze(T t14, long j14) {
        return ((Boolean) zzmz.zze(t14, j14)).booleanValue();
    }

    private final boolean zzc(T t14, int i14, int i15) {
        return zzmz.zzc(t14, (long) (zzb(i15) & 1048575)) == i14;
    }

    private final int zzb(int i14) {
        return this.zzc[i14 + 2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzb(T t14, T t15, int i14) {
        int i15 = this.zzc[i14];
        if (zzc((zzlq<T>) t15, i15, i14)) {
            long jZzc = zzc(i14) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t15, jZzc);
            if (object != null) {
                zzme zzmeVarZze = zze(i14);
                if (!zzc((zzlq<T>) t14, i15, i14)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t14, jZzc, object);
                    } else {
                        Object objZza = zzmeVarZze.zza();
                        zzmeVarZze.zza(objZza, object);
                        unsafe.putObject(t14, jZzc, objZza);
                    }
                    zzb((zzlq<T>) t14, i15, i14);
                    return;
                }
                Object object2 = unsafe.getObject(t14, jZzc);
                if (!zzg(object2)) {
                    Object objZza2 = zzmeVarZze.zza();
                    zzmeVarZze.zza(objZza2, object2);
                    unsafe.putObject(t14, jZzc, objZza2);
                    object2 = objZza2;
                }
                zzmeVarZze.zza(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.zzc[i14] + " is present but null: " + String.valueOf(t15));
        }
    }

    private final void zzb(T t14, int i14) {
        int iZzb = zzb(i14);
        long j14 = 1048575 & iZzb;
        if (j14 == 1048575) {
            return;
        }
        zzmz.zza((Object) t14, j14, (1 << (iZzb >>> 20)) | zzmz.zzc(t14, j14));
    }

    private final void zzb(T t14, int i14, int i15) {
        zzmz.zza((Object) t14, zzb(i15) & 1048575, i14);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    @Override // com.google.android.gms.internal.measurement.zzme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzb(T r10, T r11) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlq.zzb(java.lang.Object, java.lang.Object):boolean");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int zza(T r30, byte[] r31, int r32, int r33, int r34, com.google.android.gms.internal.measurement.zzit r35) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 3628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlq.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzit):int");
    }

    private final int zza(int i14) {
        if (i14 < this.zze || i14 > this.zzf) {
            return -1;
        }
        return zza(i14, 0);
    }

    private final int zza(int i14, int i15) {
        int length = (this.zzc.length / 3) - 1;
        while (i15 <= length) {
            int i16 = (length + i15) >>> 1;
            int i17 = i16 * 3;
            int i18 = this.zzc[i17];
            if (i14 == i18) {
                return i17;
            }
            if (i14 < i18) {
                length = i16 - 1;
            } else {
                i15 = i16 + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x028a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> com.google.android.gms.internal.measurement.zzlq<T> zza(java.lang.Class<T> r32, com.google.android.gms.internal.measurement.zzlk r33, com.google.android.gms.internal.measurement.zzlu r34, com.google.android.gms.internal.measurement.zzkw r35, com.google.android.gms.internal.measurement.zzmu<?, ?> r36, com.google.android.gms.internal.measurement.zzjv<?> r37, com.google.android.gms.internal.measurement.zzlj r38) {
        /*
            Method dump skipped, instructions count: 1028
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlq.zza(java.lang.Class, com.google.android.gms.internal.measurement.zzlk, com.google.android.gms.internal.measurement.zzlu, com.google.android.gms.internal.measurement.zzkw, com.google.android.gms.internal.measurement.zzmu, com.google.android.gms.internal.measurement.zzjv, com.google.android.gms.internal.measurement.zzlj):com.google.android.gms.internal.measurement.zzlq");
    }

    private final <UT, UB> UB zza(Object obj, int i14, UB ub4, zzmu<UT, UB> zzmuVar, Object obj2) {
        zzkl zzklVarZzd;
        int i15 = this.zzc[i14];
        Object objZze = zzmz.zze(obj, zzc(i14) & 1048575);
        return (objZze == null || (zzklVarZzd = zzd(i14)) == null) ? ub4 : (UB) zza(i14, i15, this.zzr.zze(objZze), zzklVarZzd, (zzkl) ub4, (zzmu<UT, zzkl>) zzmuVar, obj2);
    }

    private final <K, V, UT, UB> UB zza(int i14, int i15, Map<K, V> map, zzkl zzklVar, UB ub4, zzmu<UT, UB> zzmuVar, Object obj) {
        zzlh<?, ?> zzlhVarZza = this.zzr.zza(zzf(i14));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzklVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub4 == null) {
                    ub4 = zzmuVar.zzc(obj);
                }
                zzjd zzjdVarZzc = zziy.zzc(zzle.zza(zzlhVarZza, next.getKey(), next.getValue()));
                try {
                    zzle.zza(zzjdVarZzc.zzb(), zzlhVarZza, next.getKey(), next.getValue());
                    zzmuVar.zza((zzmu<UT, UB>) ub4, i15, zzjdVarZzc.zza());
                    it.remove();
                } catch (IOException e14) {
                    throw new RuntimeException(e14);
                }
            }
        }
        return ub4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t14, int i14) {
        zzme zzmeVarZze = zze(i14);
        long jZzc = zzc(i14) & 1048575;
        if (!zzc((zzlq<T>) t14, i14)) {
            return zzmeVarZze.zza();
        }
        Object object = zzb.getObject(t14, jZzc);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzmeVarZze.zza();
        if (object != null) {
            zzmeVarZze.zza(objZza, object);
        }
        return objZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t14, int i14, int i15) {
        zzme zzmeVarZze = zze(i15);
        if (!zzc((zzlq<T>) t14, i14, i15)) {
            return zzmeVarZze.zza();
        }
        Object object = zzb.getObject(t14, zzc(i15) & 1048575);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzmeVarZze.zza();
        if (object != null) {
            zzmeVarZze.zza(objZza, object);
        }
        return objZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final T zza() {
        return (T) this.zzn.zza(this.zzg);
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(T t14, T t15) {
        zzf(t14);
        t15.getClass();
        for (int i14 = 0; i14 < this.zzc.length; i14 += 3) {
            int iZzc = zzc(i14);
            long j14 = 1048575 & iZzc;
            int i15 = this.zzc[i14];
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((zzlq<T>) t15, i14)) {
                        zzmz.zza(t14, j14, zzmz.zza(t15, j14));
                        zzb((zzlq<T>) t14, i14);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzc((zzlq<T>) t15, i14)) {
                        zzmz.zza((Object) t14, j14, zzmz.zzb(t15, j14));
                        zzb((zzlq<T>) t14, i14);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzc((zzlq<T>) t15, i14)) {
                        zzmz.zza((Object) t14, j14, zzmz.zzd(t15, j14));
                        zzb((zzlq<T>) t14, i14);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzc((zzlq<T>) t15, i14)) {
                        zzmz.zza((Object) t14, j14, zzmz.zzd(t15, j14));
                        zzb((zzlq<T>) t14, i14);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzc((zzlq<T>) t15, i14)) {
                        zzmz.zza((Object) t14, j14, zzmz.zzc(t15, j14));
                        zzb((zzlq<T>) t14, i14);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzc((zzlq<T>) t15, i14)) {
                        zzmz.zza((Object) t14, j14, zzmz.zzd(t15, j14));
                        zzb((zzlq<T>) t14, i14);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzc((zzlq<T>) t15, i14)) {
                        zzmz.zza((Object) t14, j14, zzmz.zzc(t15, j14));
                        zzb((zzlq<T>) t14, i14);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzc((zzlq<T>) t15, i14)) {
                        zzmz.zzc(t14, j14, zzmz.zzh(t15, j14));
                        zzb((zzlq<T>) t14, i14);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzc((zzlq<T>) t15, i14)) {
                        zzmz.zza(t14, j14, zzmz.zze(t15, j14));
                        zzb((zzlq<T>) t14, i14);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zza(t14, t15, i14);
                    break;
                case 10:
                    if (zzc((zzlq<T>) t15, i14)) {
                        zzmz.zza(t14, j14, zzmz.zze(t15, j14));
                        zzb((zzlq<T>) t14, i14);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzc((zzlq<T>) t15, i14)) {
                        zzmz.zza((Object) t14, j14, zzmz.zzc(t15, j14));
                        zzb((zzlq<T>) t14, i14);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzc((zzlq<T>) t15, i14)) {
                        zzmz.zza((Object) t14, j14, zzmz.zzc(t15, j14));
                        zzb((zzlq<T>) t14, i14);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzc((zzlq<T>) t15, i14)) {
                        zzmz.zza((Object) t14, j14, zzmz.zzc(t15, j14));
                        zzb((zzlq<T>) t14, i14);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzc((zzlq<T>) t15, i14)) {
                        zzmz.zza((Object) t14, j14, zzmz.zzd(t15, j14));
                        zzb((zzlq<T>) t14, i14);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzc((zzlq<T>) t15, i14)) {
                        zzmz.zza((Object) t14, j14, zzmz.zzc(t15, j14));
                        zzb((zzlq<T>) t14, i14);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzc((zzlq<T>) t15, i14)) {
                        zzmz.zza((Object) t14, j14, zzmz.zzd(t15, j14));
                        zzb((zzlq<T>) t14, i14);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zza(t14, t15, i14);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case ConnectionResult.API_DISABLED /* 23 */:
                case 24:
                case 25:
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                case 27:
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                case 29:
                case 30:
                case 31:
                case 32:
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                case 36:
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                case 38:
                case 39:
                case 40:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                case 43:
                case 44:
                case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzo.zza(t14, t15, j14);
                    break;
                case 50:
                    zzmg.zza(this.zzr, t14, t15, j14);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzc((zzlq<T>) t15, i15, i14)) {
                        zzmz.zza(t14, j14, zzmz.zze(t15, j14));
                        zzb((zzlq<T>) t14, i15, i14);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzb(t14, t15, i14);
                    break;
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                case 64:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                    if (zzc((zzlq<T>) t15, i15, i14)) {
                        zzmz.zza(t14, j14, zzmz.zze(t15, j14));
                        zzb((zzlq<T>) t14, i15, i14);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzb(t14, t15, i14);
                    break;
            }
        }
        zzmg.zza(this.zzp, t14, t15);
        if (this.zzh) {
            zzmg.zza(this.zzq, t14, t15);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:187:0x076e A[Catch: all -> 0x0060, TryCatch #1 {all -> 0x0060, blocks: (B:23:0x0056, B:185:0x0769, B:187:0x076e, B:188:0x0773, B:82:0x0133, B:83:0x0145, B:84:0x015d, B:85:0x0175, B:86:0x018d, B:87:0x01a5, B:89:0x01b5, B:92:0x01bc, B:93:0x01c2, B:94:0x01d0, B:95:0x01e8, B:96:0x01fc, B:97:0x0214, B:98:0x0222, B:99:0x023a, B:100:0x0252, B:101:0x026a, B:102:0x0282, B:103:0x029a, B:104:0x02b2, B:105:0x02ca, B:106:0x02e2, B:108:0x02f8, B:112:0x0319, B:109:0x0302, B:111:0x030a, B:113:0x032a, B:114:0x0342, B:115:0x0356, B:116:0x036a, B:117:0x037e, B:118:0x0392, B:127:0x03c5, B:128:0x03d3, B:129:0x03e7, B:130:0x03fb, B:131:0x040f, B:132:0x0423, B:133:0x0437, B:134:0x044b, B:135:0x045f, B:136:0x0473, B:137:0x0487, B:138:0x049b, B:139:0x04af, B:140:0x04c3, B:145:0x04ea, B:146:0x04f8, B:147:0x050c, B:148:0x0524, B:150:0x0530, B:151:0x053e, B:152:0x054c, B:153:0x0560, B:154:0x0574, B:155:0x0588, B:156:0x059c, B:157:0x05b0, B:158:0x05c4, B:159:0x05d8, B:160:0x05ec, B:161:0x0604, B:162:0x0619, B:163:0x062d, B:164:0x0641, B:165:0x0655, B:167:0x0664, B:170:0x066b, B:171:0x0671, B:172:0x067b, B:173:0x068f, B:174:0x06a3, B:175:0x06bb, B:176:0x06c9, B:177:0x06dd, B:178:0x06f1, B:179:0x0705, B:180:0x0719, B:181:0x072d, B:182:0x0741, B:183:0x0755), top: B:212:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x07a6 A[LOOP:1: B:202:0x07a2->B:204:0x07a6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x077a A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(T r19, com.google.android.gms.internal.measurement.zzmf r20, com.google.android.gms.internal.measurement.zzjt r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2124
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlq.zza(java.lang.Object, com.google.android.gms.internal.measurement.zzmf, com.google.android.gms.internal.measurement.zzjt):void");
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(T t14, byte[] bArr, int i14, int i15, zzit zzitVar) throws IOException {
        zza((zzlq<T>) t14, bArr, i14, i15, 0, zzitVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t14, T t15, int i14) {
        if (zzc((zzlq<T>) t15, i14)) {
            long jZzc = zzc(i14) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t15, jZzc);
            if (object != null) {
                zzme zzmeVarZze = zze(i14);
                if (!zzc((zzlq<T>) t14, i14)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t14, jZzc, object);
                    } else {
                        Object objZza = zzmeVarZze.zza();
                        zzmeVarZze.zza(objZza, object);
                        unsafe.putObject(t14, jZzc, objZza);
                    }
                    zzb((zzlq<T>) t14, i14);
                    return;
                }
                Object object2 = unsafe.getObject(t14, jZzc);
                if (!zzg(object2)) {
                    Object objZza2 = zzmeVarZze.zza();
                    zzmeVarZze.zza(objZza2, object2);
                    unsafe.putObject(t14, jZzc, objZza2);
                    object2 = objZza2;
                }
                zzmeVarZze.zza(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.zzc[i14] + " is present but null: " + String.valueOf(t15));
        }
    }

    private final void zza(Object obj, int i14, zzmf zzmfVar) throws IOException {
        if (zzg(i14)) {
            zzmz.zza(obj, i14 & 1048575, zzmfVar.zzr());
        } else if (this.zzi) {
            zzmz.zza(obj, i14 & 1048575, zzmfVar.zzq());
        } else {
            zzmz.zza(obj, i14 & 1048575, zzmfVar.zzp());
        }
    }

    private final void zza(T t14, int i14, Object obj) {
        zzb.putObject(t14, zzc(i14) & 1048575, obj);
        zzb((zzlq<T>) t14, i14);
    }

    private final void zza(T t14, int i14, int i15, Object obj) {
        zzb.putObject(t14, zzc(i15) & 1048575, obj);
        zzb((zzlq<T>) t14, i14, i15);
    }

    private final <K, V> void zza(zznl zznlVar, int i14, Object obj, int i15) throws IOException {
        if (obj != null) {
            zznlVar.zza(i14, this.zzr.zza(zzf(i15)), this.zzr.zzd(obj));
        }
    }

    private static void zza(int i14, Object obj, zznl zznlVar) throws IOException {
        if (obj instanceof String) {
            zznlVar.zza(i14, (String) obj);
        } else {
            zznlVar.zza(i14, (zziy) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:176:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    @Override // com.google.android.gms.internal.measurement.zzme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(T r21, com.google.android.gms.internal.measurement.zznl r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2968
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlq.zza(java.lang.Object, com.google.android.gms.internal.measurement.zznl):void");
    }

    private static <UT, UB> void zza(zzmu<UT, UB> zzmuVar, T t14, zznl zznlVar) throws IOException {
        zzmuVar.zzb((zzmu<UT, UB>) zzmuVar.zzd(t14), zznlVar);
    }

    private final boolean zza(T t14, int i14, int i15, int i16, int i17) {
        if (i15 == 1048575) {
            return zzc((zzlq<T>) t14, i14);
        }
        return (i16 & i17) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i14, zzme zzmeVar) {
        return zzmeVar.zze(zzmz.zze(obj, i14 & 1048575));
    }
}
