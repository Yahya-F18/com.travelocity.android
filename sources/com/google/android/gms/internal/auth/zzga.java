package com.google.android.gms.internal.auth;

import com.appsflyer.attribution.RequestError;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.expedia.bookings.webview.WebViewConstants;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.maps.model.PinConfig;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* loaded from: classes10.dex */
final class zzga<T> implements zzgi<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhj.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfx zzg;
    private final int[] zzh;
    private final int zzi;
    private final int zzj;
    private final zzfl zzk;
    private final zzgz zzl;
    private final zzem zzm;
    private final zzgc zzn;
    private final zzfs zzo;

    private zzga(int[] iArr, Object[] objArr, int i14, int i15, zzfx zzfxVar, int i16, boolean z14, int[] iArr2, int i17, int i18, zzgc zzgcVar, zzfl zzflVar, zzgz zzgzVar, zzem zzemVar, zzfs zzfsVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i14;
        this.zzf = i15;
        this.zzh = iArr2;
        this.zzi = i17;
        this.zzj = i18;
        this.zzn = zzgcVar;
        this.zzk = zzflVar;
        this.zzl = zzgzVar;
        this.zzm = zzemVar;
        this.zzg = zzfxVar;
        this.zzo = zzfsVar;
    }

    private final void zzA(Object obj, int i14, int i15) {
        zzhj.zzn(obj, zzl(i15) & 1048575, i14);
    }

    private final void zzB(Object obj, int i14, Object obj2) {
        zzb.putObject(obj, zzo(i14) & 1048575, obj2);
        zzz(obj, i14);
    }

    private final void zzC(Object obj, int i14, int i15, Object obj2) {
        zzb.putObject(obj, zzo(i15) & 1048575, obj2);
        zzA(obj, i14, i15);
    }

    private final boolean zzD(Object obj, Object obj2, int i14) {
        return zzE(obj, i14) == zzE(obj2, i14);
    }

    private final boolean zzE(Object obj, int i14) {
        int iZzl = zzl(i14);
        long j14 = iZzl & 1048575;
        if (j14 != 1048575) {
            return ((1 << (iZzl >>> 20)) & zzhj.zzc(obj, j14)) != 0;
        }
        int iZzo = zzo(i14);
        long j15 = iZzo & 1048575;
        switch (zzn(iZzo)) {
            case 0:
                return Double.doubleToRawLongBits(zzhj.zza(obj, j15)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzhj.zzb(obj, j15)) != 0;
            case 2:
                return zzhj.zzd(obj, j15) != 0;
            case 3:
                return zzhj.zzd(obj, j15) != 0;
            case 4:
                return zzhj.zzc(obj, j15) != 0;
            case 5:
                return zzhj.zzd(obj, j15) != 0;
            case 6:
                return zzhj.zzc(obj, j15) != 0;
            case 7:
                return zzhj.zzt(obj, j15);
            case 8:
                Object objZzf = zzhj.zzf(obj, j15);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzef) {
                    return !zzef.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzhj.zzf(obj, j15) != null;
            case 10:
                return !zzef.zzb.equals(zzhj.zzf(obj, j15));
            case 11:
                return zzhj.zzc(obj, j15) != 0;
            case 12:
                return zzhj.zzc(obj, j15) != 0;
            case 13:
                return zzhj.zzc(obj, j15) != 0;
            case 14:
                return zzhj.zzd(obj, j15) != 0;
            case 15:
                return zzhj.zzc(obj, j15) != 0;
            case 16:
                return zzhj.zzd(obj, j15) != 0;
            case 17:
                return zzhj.zzf(obj, j15) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzF(Object obj, int i14, int i15, int i16, int i17) {
        return i15 == 1048575 ? zzE(obj, i14) : (i16 & i17) != 0;
    }

    private static boolean zzG(Object obj, int i14, zzgi zzgiVar) {
        return zzgiVar.zzi(zzhj.zzf(obj, i14 & 1048575));
    }

    private static boolean zzH(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzev) {
            return ((zzev) obj).zzm();
        }
        return true;
    }

    private final boolean zzI(Object obj, int i14, int i15) {
        return zzhj.zzc(obj, (long) (zzl(i15) & 1048575)) == i14;
    }

    public static zzha zzc(Object obj) {
        zzev zzevVar = (zzev) obj;
        zzha zzhaVar = zzevVar.zzc;
        if (zzhaVar != zzha.zza()) {
            return zzhaVar;
        }
        zzha zzhaVarZzd = zzha.zzd();
        zzevVar.zzc = zzhaVarZzd;
        return zzhaVarZzd;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0273  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.auth.zzga zzj(java.lang.Class r31, com.google.android.gms.internal.auth.zzfu r32, com.google.android.gms.internal.auth.zzgc r33, com.google.android.gms.internal.auth.zzfl r34, com.google.android.gms.internal.auth.zzgz r35, com.google.android.gms.internal.auth.zzem r36, com.google.android.gms.internal.auth.zzfs r37) {
        /*
            Method dump skipped, instructions count: 997
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzga.zzj(java.lang.Class, com.google.android.gms.internal.auth.zzfu, com.google.android.gms.internal.auth.zzgc, com.google.android.gms.internal.auth.zzfl, com.google.android.gms.internal.auth.zzgz, com.google.android.gms.internal.auth.zzem, com.google.android.gms.internal.auth.zzfs):com.google.android.gms.internal.auth.zzga");
    }

    private static int zzk(Object obj, long j14) {
        return ((Integer) zzhj.zzf(obj, j14)).intValue();
    }

    private final int zzl(int i14) {
        return this.zzc[i14 + 2];
    }

    private final int zzm(int i14, int i15) {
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

    private static int zzn(int i14) {
        return (i14 >>> 20) & SuggestionResultType.REGION;
    }

    private final int zzo(int i14) {
        return this.zzc[i14 + 1];
    }

    private static long zzp(Object obj, long j14) {
        return ((Long) zzhj.zzf(obj, j14)).longValue();
    }

    private final zzey zzq(int i14) {
        int i15 = i14 / 3;
        return (zzey) this.zzd[i15 + i15 + 1];
    }

    private final zzgi zzr(int i14) {
        int i15 = i14 / 3;
        int i16 = i15 + i15;
        zzgi zzgiVar = (zzgi) this.zzd[i16];
        if (zzgiVar != null) {
            return zzgiVar;
        }
        zzgi zzgiVarZzb = zzgf.zza().zzb((Class) this.zzd[i16 + 1]);
        this.zzd[i16] = zzgiVarZzb;
        return zzgiVarZzb;
    }

    private final Object zzs(int i14) {
        int i15 = i14 / 3;
        return this.zzd[i15 + i15];
    }

    private final Object zzt(Object obj, int i14) {
        zzgi zzgiVarZzr = zzr(i14);
        int iZzo = zzo(i14) & 1048575;
        if (!zzE(obj, i14)) {
            return zzgiVarZzr.zzd();
        }
        Object object = zzb.getObject(obj, iZzo);
        if (zzH(object)) {
            return object;
        }
        Object objZzd = zzgiVarZzr.zzd();
        if (object != null) {
            zzgiVarZzr.zzf(objZzd, object);
        }
        return objZzd;
    }

    private final Object zzu(Object obj, int i14, int i15) {
        zzgi zzgiVarZzr = zzr(i15);
        if (!zzI(obj, i14, i15)) {
            return zzgiVarZzr.zzd();
        }
        Object object = zzb.getObject(obj, zzo(i15) & 1048575);
        if (zzH(object)) {
            return object;
        }
        Object objZzd = zzgiVarZzr.zzd();
        if (object != null) {
            zzgiVarZzr.zzf(objZzd, object);
        }
        return objZzd;
    }

    private static Field zzv(Class cls, String str) {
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

    private static void zzw(Object obj) {
        if (!zzH(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzx(Object obj, Object obj2, int i14) {
        if (zzE(obj2, i14)) {
            int iZzo = zzo(i14) & 1048575;
            Unsafe unsafe = zzb;
            long j14 = iZzo;
            Object object = unsafe.getObject(obj2, j14);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i14] + " is present but null: " + obj2.toString());
            }
            zzgi zzgiVarZzr = zzr(i14);
            if (!zzE(obj, i14)) {
                if (zzH(object)) {
                    Object objZzd = zzgiVarZzr.zzd();
                    zzgiVarZzr.zzf(objZzd, object);
                    unsafe.putObject(obj, j14, objZzd);
                } else {
                    unsafe.putObject(obj, j14, object);
                }
                zzz(obj, i14);
                return;
            }
            Object object2 = unsafe.getObject(obj, j14);
            if (!zzH(object2)) {
                Object objZzd2 = zzgiVarZzr.zzd();
                zzgiVarZzr.zzf(objZzd2, object2);
                unsafe.putObject(obj, j14, objZzd2);
                object2 = objZzd2;
            }
            zzgiVarZzr.zzf(object2, object);
        }
    }

    private final void zzy(Object obj, Object obj2, int i14) {
        int i15 = this.zzc[i14];
        if (zzI(obj2, i15, i14)) {
            int iZzo = zzo(i14) & 1048575;
            Unsafe unsafe = zzb;
            long j14 = iZzo;
            Object object = unsafe.getObject(obj2, j14);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i14] + " is present but null: " + obj2.toString());
            }
            zzgi zzgiVarZzr = zzr(i14);
            if (!zzI(obj, i15, i14)) {
                if (zzH(object)) {
                    Object objZzd = zzgiVarZzr.zzd();
                    zzgiVarZzr.zzf(objZzd, object);
                    unsafe.putObject(obj, j14, objZzd);
                } else {
                    unsafe.putObject(obj, j14, object);
                }
                zzA(obj, i15, i14);
                return;
            }
            Object object2 = unsafe.getObject(obj, j14);
            if (!zzH(object2)) {
                Object objZzd2 = zzgiVarZzr.zzd();
                zzgiVarZzr.zzf(objZzd2, object2);
                unsafe.putObject(obj, j14, objZzd2);
                object2 = objZzd2;
            }
            zzgiVarZzr.zzf(object2, object);
        }
    }

    private final void zzz(Object obj, int i14) {
        int iZzl = zzl(i14);
        long j14 = 1048575 & iZzl;
        if (j14 == 1048575) {
            return;
        }
        zzhj.zzn(obj, j14, (1 << (iZzl >>> 20)) | zzhj.zzc(obj, j14));
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final int zza(Object obj) {
        int i14;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int length = this.zzc.length;
        int i15 = 0;
        for (int i16 = 0; i16 < length; i16 += 3) {
            int iZzo = zzo(i16);
            int i17 = this.zzc[i16];
            long j14 = 1048575 & iZzo;
            int iHashCode = 37;
            switch (zzn(iZzo)) {
                case 0:
                    i14 = i15 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzhj.zza(obj, j14));
                    byte[] bArr = zzfa.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 1:
                    i14 = i15 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzhj.zzb(obj, j14));
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 2:
                    i14 = i15 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j14);
                    byte[] bArr2 = zzfa.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 3:
                    i14 = i15 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j14);
                    byte[] bArr3 = zzfa.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 4:
                    i14 = i15 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j14);
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 5:
                    i14 = i15 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j14);
                    byte[] bArr4 = zzfa.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 6:
                    i14 = i15 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j14);
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 7:
                    i14 = i15 * 53;
                    iFloatToIntBits = zzfa.zza(zzhj.zzt(obj, j14));
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 8:
                    i14 = i15 * 53;
                    iFloatToIntBits = ((String) zzhj.zzf(obj, j14)).hashCode();
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 9:
                    Object objZzf = zzhj.zzf(obj, j14);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i15 = (i15 * 53) + iHashCode;
                    break;
                case 10:
                    i14 = i15 * 53;
                    iFloatToIntBits = zzhj.zzf(obj, j14).hashCode();
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 11:
                    i14 = i15 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j14);
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 12:
                    i14 = i15 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j14);
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 13:
                    i14 = i15 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j14);
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 14:
                    i14 = i15 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j14);
                    byte[] bArr5 = zzfa.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 15:
                    i14 = i15 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j14);
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 16:
                    i14 = i15 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j14);
                    byte[] bArr6 = zzfa.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 17:
                    Object objZzf2 = zzhj.zzf(obj, j14);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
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
                    iFloatToIntBits = zzhj.zzf(obj, j14).hashCode();
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 50:
                    i14 = i15 * 53;
                    iFloatToIntBits = zzhj.zzf(obj, j14).hashCode();
                    i15 = i14 + iFloatToIntBits;
                    break;
                case 51:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) zzhj.zzf(obj, j14)).doubleValue());
                        byte[] bArr7 = zzfa.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) zzhj.zzf(obj, j14)).floatValue());
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        jDoubleToLongBits = zzp(obj, j14);
                        byte[] bArr8 = zzfa.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        jDoubleToLongBits = zzp(obj, j14);
                        byte[] bArr9 = zzfa.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        iFloatToIntBits = zzk(obj, j14);
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        jDoubleToLongBits = zzp(obj, j14);
                        byte[] bArr10 = zzfa.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        iFloatToIntBits = zzk(obj, j14);
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        iFloatToIntBits = zzfa.zza(((Boolean) zzhj.zzf(obj, j14)).booleanValue());
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        iFloatToIntBits = ((String) zzhj.zzf(obj, j14)).hashCode();
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        iFloatToIntBits = zzhj.zzf(obj, j14).hashCode();
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        iFloatToIntBits = zzhj.zzf(obj, j14).hashCode();
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        iFloatToIntBits = zzk(obj, j14);
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        iFloatToIntBits = zzk(obj, j14);
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        iFloatToIntBits = zzk(obj, j14);
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        jDoubleToLongBits = zzp(obj, j14);
                        byte[] bArr11 = zzfa.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        iFloatToIntBits = zzk(obj, j14);
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        jDoubleToLongBits = zzp(obj, j14);
                        byte[] bArr12 = zzfa.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzI(obj, i17, i16)) {
                        i14 = i15 * 53;
                        iFloatToIntBits = zzhj.zzf(obj, j14).hashCode();
                        i15 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
            }
        }
        return (i15 * 53) + this.zzl.zzb(obj).hashCode();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int zzb(java.lang.Object r36, byte[] r37, int r38, int r39, int r40, com.google.android.gms.internal.auth.zzdt r41) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 3684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzga.zzb(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.auth.zzdt):int");
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final Object zzd() {
        return ((zzev) this.zzg).zzc();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    @Override // com.google.android.gms.internal.auth.zzgi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zze(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = zzH(r8)
            if (r0 != 0) goto L7
            return
        L7:
            boolean r0 = r8 instanceof com.google.android.gms.internal.auth.zzev
            r1 = 0
            if (r0 == 0) goto L1a
            r0 = r8
            com.google.android.gms.internal.auth.zzev r0 = (com.google.android.gms.internal.auth.zzev) r0
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0.zzl(r2)
            r0.zza = r1
            r0.zzj()
        L1a:
            int[] r0 = r7.zzc
            int r0 = r0.length
        L1d:
            if (r1 >= r0) goto L82
            int r2 = r7.zzo(r1)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r2
            int r2 = zzn(r2)
            long r3 = (long) r3
            r5 = 9
            if (r2 == r5) goto L6c
            r5 = 60
            if (r2 == r5) goto L54
            r5 = 68
            if (r2 == r5) goto L54
            switch(r2) {
                case 17: goto L6c;
                case 18: goto L4e;
                case 19: goto L4e;
                case 20: goto L4e;
                case 21: goto L4e;
                case 22: goto L4e;
                case 23: goto L4e;
                case 24: goto L4e;
                case 25: goto L4e;
                case 26: goto L4e;
                case 27: goto L4e;
                case 28: goto L4e;
                case 29: goto L4e;
                case 30: goto L4e;
                case 31: goto L4e;
                case 32: goto L4e;
                case 33: goto L4e;
                case 34: goto L4e;
                case 35: goto L4e;
                case 36: goto L4e;
                case 37: goto L4e;
                case 38: goto L4e;
                case 39: goto L4e;
                case 40: goto L4e;
                case 41: goto L4e;
                case 42: goto L4e;
                case 43: goto L4e;
                case 44: goto L4e;
                case 45: goto L4e;
                case 46: goto L4e;
                case 47: goto L4e;
                case 48: goto L4e;
                case 49: goto L4e;
                case 50: goto L3c;
                default: goto L3b;
            }
        L3b:
            goto L7f
        L3c:
            sun.misc.Unsafe r2 = com.google.android.gms.internal.auth.zzga.zzb
            java.lang.Object r5 = r2.getObject(r8, r3)
            if (r5 == 0) goto L7f
            r6 = r5
            com.google.android.gms.internal.auth.zzfr r6 = (com.google.android.gms.internal.auth.zzfr) r6
            r6.zzc()
            r2.putObject(r8, r3, r5)
            goto L7f
        L4e:
            com.google.android.gms.internal.auth.zzfl r2 = r7.zzk
            r2.zza(r8, r3)
            goto L7f
        L54:
            int[] r2 = r7.zzc
            r2 = r2[r1]
            boolean r2 = r7.zzI(r8, r2, r1)
            if (r2 == 0) goto L7f
            com.google.android.gms.internal.auth.zzgi r2 = r7.zzr(r1)
            sun.misc.Unsafe r5 = com.google.android.gms.internal.auth.zzga.zzb
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.zze(r3)
            goto L7f
        L6c:
            boolean r2 = r7.zzE(r8, r1)
            if (r2 == 0) goto L7f
            com.google.android.gms.internal.auth.zzgi r2 = r7.zzr(r1)
            sun.misc.Unsafe r5 = com.google.android.gms.internal.auth.zzga.zzb
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.zze(r3)
        L7f:
            int r1 = r1 + 3
            goto L1d
        L82:
            com.google.android.gms.internal.auth.zzgz r7 = r7.zzl
            r7.zze(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzga.zze(java.lang.Object):void");
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzf(Object obj, Object obj2) {
        zzw(obj);
        obj2.getClass();
        for (int i14 = 0; i14 < this.zzc.length; i14 += 3) {
            int iZzo = zzo(i14);
            int i15 = this.zzc[i14];
            long j14 = 1048575 & iZzo;
            switch (zzn(iZzo)) {
                case 0:
                    if (zzE(obj2, i14)) {
                        zzhj.zzl(obj, j14, zzhj.zza(obj2, j14));
                        zzz(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzE(obj2, i14)) {
                        zzhj.zzm(obj, j14, zzhj.zzb(obj2, j14));
                        zzz(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzE(obj2, i14)) {
                        zzhj.zzo(obj, j14, zzhj.zzd(obj2, j14));
                        zzz(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzE(obj2, i14)) {
                        zzhj.zzo(obj, j14, zzhj.zzd(obj2, j14));
                        zzz(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzE(obj2, i14)) {
                        zzhj.zzn(obj, j14, zzhj.zzc(obj2, j14));
                        zzz(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzE(obj2, i14)) {
                        zzhj.zzo(obj, j14, zzhj.zzd(obj2, j14));
                        zzz(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzE(obj2, i14)) {
                        zzhj.zzn(obj, j14, zzhj.zzc(obj2, j14));
                        zzz(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzE(obj2, i14)) {
                        zzhj.zzk(obj, j14, zzhj.zzt(obj2, j14));
                        zzz(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzE(obj2, i14)) {
                        zzhj.zzp(obj, j14, zzhj.zzf(obj2, j14));
                        zzz(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzx(obj, obj2, i14);
                    break;
                case 10:
                    if (zzE(obj2, i14)) {
                        zzhj.zzp(obj, j14, zzhj.zzf(obj2, j14));
                        zzz(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzE(obj2, i14)) {
                        zzhj.zzn(obj, j14, zzhj.zzc(obj2, j14));
                        zzz(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzE(obj2, i14)) {
                        zzhj.zzn(obj, j14, zzhj.zzc(obj2, j14));
                        zzz(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzE(obj2, i14)) {
                        zzhj.zzn(obj, j14, zzhj.zzc(obj2, j14));
                        zzz(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzE(obj2, i14)) {
                        zzhj.zzo(obj, j14, zzhj.zzd(obj2, j14));
                        zzz(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzE(obj2, i14)) {
                        zzhj.zzn(obj, j14, zzhj.zzc(obj2, j14));
                        zzz(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzE(obj2, i14)) {
                        zzhj.zzo(obj, j14, zzhj.zzd(obj2, j14));
                        zzz(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzx(obj, obj2, i14);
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
                    this.zzk.zzb(obj, obj2, j14);
                    break;
                case 50:
                    int i16 = zzgk.zza;
                    zzhj.zzp(obj, j14, zzfs.zza(zzhj.zzf(obj, j14), zzhj.zzf(obj2, j14)));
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
                    if (zzI(obj2, i15, i14)) {
                        zzhj.zzp(obj, j14, zzhj.zzf(obj2, j14));
                        zzA(obj, i15, i14);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzy(obj, obj2, i14);
                    break;
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                case 64:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                    if (zzI(obj2, i15, i14)) {
                        zzhj.zzp(obj, j14, zzhj.zzf(obj2, j14));
                        zzA(obj, i15, i14);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzy(obj, obj2, i14);
                    break;
            }
        }
        zzgk.zzd(this.zzl, obj, obj2);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzg(Object obj, byte[] bArr, int i14, int i15, zzdt zzdtVar) throws IOException {
        zzb(obj, bArr, i14, i15, 0, zzdtVar);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzh(Object obj, Object obj2) {
        boolean zZzf;
        int length = this.zzc.length;
        for (int i14 = 0; i14 < length; i14 += 3) {
            int iZzo = zzo(i14);
            long j14 = iZzo & 1048575;
            switch (zzn(iZzo)) {
                case 0:
                    if (!zzD(obj, obj2, i14) || Double.doubleToLongBits(zzhj.zza(obj, j14)) != Double.doubleToLongBits(zzhj.zza(obj2, j14))) {
                        return false;
                    }
                    continue;
                    break;
                case 1:
                    if (!zzD(obj, obj2, i14) || Float.floatToIntBits(zzhj.zzb(obj, j14)) != Float.floatToIntBits(zzhj.zzb(obj2, j14))) {
                        return false;
                    }
                    continue;
                    break;
                case 2:
                    if (!zzD(obj, obj2, i14) || zzhj.zzd(obj, j14) != zzhj.zzd(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 3:
                    if (!zzD(obj, obj2, i14) || zzhj.zzd(obj, j14) != zzhj.zzd(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 4:
                    if (!zzD(obj, obj2, i14) || zzhj.zzc(obj, j14) != zzhj.zzc(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 5:
                    if (!zzD(obj, obj2, i14) || zzhj.zzd(obj, j14) != zzhj.zzd(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 6:
                    if (!zzD(obj, obj2, i14) || zzhj.zzc(obj, j14) != zzhj.zzc(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 7:
                    if (!zzD(obj, obj2, i14) || zzhj.zzt(obj, j14) != zzhj.zzt(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 8:
                    if (!zzD(obj, obj2, i14) || !zzgk.zzf(zzhj.zzf(obj, j14), zzhj.zzf(obj2, j14))) {
                        return false;
                    }
                    continue;
                    break;
                case 9:
                    if (!zzD(obj, obj2, i14) || !zzgk.zzf(zzhj.zzf(obj, j14), zzhj.zzf(obj2, j14))) {
                        return false;
                    }
                    continue;
                    break;
                case 10:
                    if (!zzD(obj, obj2, i14) || !zzgk.zzf(zzhj.zzf(obj, j14), zzhj.zzf(obj2, j14))) {
                        return false;
                    }
                    continue;
                    break;
                case 11:
                    if (!zzD(obj, obj2, i14) || zzhj.zzc(obj, j14) != zzhj.zzc(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 12:
                    if (!zzD(obj, obj2, i14) || zzhj.zzc(obj, j14) != zzhj.zzc(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 13:
                    if (!zzD(obj, obj2, i14) || zzhj.zzc(obj, j14) != zzhj.zzc(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 14:
                    if (!zzD(obj, obj2, i14) || zzhj.zzd(obj, j14) != zzhj.zzd(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 15:
                    if (!zzD(obj, obj2, i14) || zzhj.zzc(obj, j14) != zzhj.zzc(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 16:
                    if (!zzD(obj, obj2, i14) || zzhj.zzd(obj, j14) != zzhj.zzd(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 17:
                    if (!zzD(obj, obj2, i14) || !zzgk.zzf(zzhj.zzf(obj, j14), zzhj.zzf(obj2, j14))) {
                        return false;
                    }
                    continue;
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
                    zZzf = zzgk.zzf(zzhj.zzf(obj, j14), zzhj.zzf(obj2, j14));
                    break;
                case 50:
                    zZzf = zzgk.zzf(zzhj.zzf(obj, j14), zzhj.zzf(obj2, j14));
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
                case 60:
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                case 64:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                case 68:
                    long jZzl = zzl(i14) & 1048575;
                    if (zzhj.zzc(obj, jZzl) != zzhj.zzc(obj2, jZzl) || !zzgk.zzf(zzhj.zzf(obj, j14), zzhj.zzf(obj2, j14))) {
                        return false;
                    }
                    continue;
                    break;
                default:
            }
            if (!zZzf) {
                return false;
            }
        }
        return this.zzl.zzb(obj).equals(this.zzl.zzb(obj2));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008d  */
    @Override // com.google.android.gms.internal.auth.zzgi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzi(java.lang.Object r15) {
        /*
            r14 = this;
            r0 = 0
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r0
            r4 = r2
            r3 = r1
        L7:
            int r5 = r14.zzi
            r6 = 1
            if (r2 >= r5) goto Lce
            int[] r5 = r14.zzh
            r9 = r5[r2]
            int[] r5 = r14.zzc
            r5 = r5[r9]
            int r13 = r14.zzo(r9)
            int[] r7 = r14.zzc
            int r8 = r9 + 2
            r7 = r7[r8]
            r8 = r7 & r1
            int r7 = r7 >>> 20
            int r12 = r6 << r7
            if (r8 == r3) goto L32
            if (r8 == r1) goto L2f
            long r3 = (long) r8
            sun.misc.Unsafe r6 = com.google.android.gms.internal.auth.zzga.zzb
            int r4 = r6.getInt(r15, r3)
        L2f:
            r11 = r4
            r10 = r8
            goto L34
        L32:
            r10 = r3
            r11 = r4
        L34:
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            r3 = r3 & r13
            r7 = r14
            r8 = r15
            if (r3 == 0) goto L43
            boolean r14 = r7.zzF(r8, r9, r10, r11, r12)
            if (r14 == 0) goto L42
            goto L43
        L42:
            return r0
        L43:
            int r14 = zzn(r13)
            r15 = 9
            if (r14 == r15) goto Lb5
            r15 = 17
            if (r14 == r15) goto Lb5
            r15 = 27
            if (r14 == r15) goto L8d
            r15 = 60
            if (r14 == r15) goto L7c
            r15 = 68
            if (r14 == r15) goto L7c
            r15 = 49
            if (r14 == r15) goto L8d
            r15 = 50
            if (r14 == r15) goto L64
            goto Lc6
        L64:
            r14 = r13 & r1
            long r14 = (long) r14
            java.lang.Object r14 = com.google.android.gms.internal.auth.zzhj.zzf(r8, r14)
            com.google.android.gms.internal.auth.zzfr r14 = (com.google.android.gms.internal.auth.zzfr) r14
            boolean r14 = r14.isEmpty()
            if (r14 == 0) goto L74
            goto Lc6
        L74:
            java.lang.Object r14 = r7.zzs(r9)
            com.google.android.gms.internal.auth.zzfq r14 = (com.google.android.gms.internal.auth.zzfq) r14
            r14 = 0
            throw r14
        L7c:
            boolean r14 = r7.zzI(r8, r5, r9)
            if (r14 == 0) goto Lc6
            com.google.android.gms.internal.auth.zzgi r14 = r7.zzr(r9)
            boolean r14 = zzG(r8, r13, r14)
            if (r14 != 0) goto Lc6
            return r0
        L8d:
            r14 = r13 & r1
            long r14 = (long) r14
            java.lang.Object r14 = com.google.android.gms.internal.auth.zzhj.zzf(r8, r14)
            java.util.List r14 = (java.util.List) r14
            boolean r15 = r14.isEmpty()
            if (r15 != 0) goto Lc6
            com.google.android.gms.internal.auth.zzgi r15 = r7.zzr(r9)
            r3 = r0
        La1:
            int r4 = r14.size()
            if (r3 >= r4) goto Lc6
            java.lang.Object r4 = r14.get(r3)
            boolean r4 = r15.zzi(r4)
            if (r4 != 0) goto Lb2
            return r0
        Lb2:
            int r3 = r3 + 1
            goto La1
        Lb5:
            boolean r14 = r7.zzF(r8, r9, r10, r11, r12)
            if (r14 == 0) goto Lc6
            com.google.android.gms.internal.auth.zzgi r14 = r7.zzr(r9)
            boolean r14 = zzG(r8, r13, r14)
            if (r14 != 0) goto Lc6
            return r0
        Lc6:
            int r2 = r2 + 1
            r14 = r7
            r15 = r8
            r3 = r10
            r4 = r11
            goto L7
        Lce:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzga.zzi(java.lang.Object):boolean");
    }
}
