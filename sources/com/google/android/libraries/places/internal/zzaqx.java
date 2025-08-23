package com.google.android.libraries.places.internal;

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

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaqx<T> implements zzarh<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzasb.zzq();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzaqu zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzaru zzm;
    private final zzapb zzn;

    private zzaqx(int[] iArr, Object[] objArr, int i14, int i15, zzaqu zzaquVar, boolean z14, int[] iArr2, int i16, int i17, zzaqz zzaqzVar, zzaqh zzaqhVar, zzaru zzaruVar, zzapb zzapbVar, zzaqp zzaqpVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i14;
        this.zzf = i15;
        this.zzi = zzaquVar instanceof zzapo;
        boolean z15 = false;
        if (zzapbVar != null && (zzaquVar instanceof zzapl)) {
            z15 = true;
        }
        this.zzh = z15;
        this.zzj = iArr2;
        this.zzk = i16;
        this.zzl = i17;
        this.zzm = zzaruVar;
        this.zzn = zzapbVar;
        this.zzg = zzaquVar;
    }

    private static boolean zzA(int i14) {
        return (i14 & 536870912) != 0;
    }

    private static boolean zzB(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzapo) {
            return ((zzapo) obj).zzba();
        }
        return true;
    }

    private static void zzC(Object obj) {
        if (!zzB(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private static double zzD(Object obj, long j14) {
        return ((Double) zzasb.zzn(obj, j14)).doubleValue();
    }

    private static float zzE(Object obj, long j14) {
        return ((Float) zzasb.zzn(obj, j14)).floatValue();
    }

    private static int zzF(Object obj, long j14) {
        return ((Integer) zzasb.zzn(obj, j14)).intValue();
    }

    private static long zzG(Object obj, long j14) {
        return ((Long) zzasb.zzn(obj, j14)).longValue();
    }

    private static boolean zzH(Object obj, long j14) {
        return ((Boolean) zzasb.zzn(obj, j14)).booleanValue();
    }

    private final boolean zzI(Object obj, Object obj2, int i14) {
        return zzK(obj, i14) == zzK(obj2, i14);
    }

    private final boolean zzJ(Object obj, int i14, int i15, int i16, int i17) {
        return i15 == 1048575 ? zzK(obj, i14) : (i16 & i17) != 0;
    }

    private final boolean zzK(Object obj, int i14) {
        int iZzy = zzy(i14);
        long j14 = iZzy & 1048575;
        if (j14 != 1048575) {
            return ((1 << (iZzy >>> 20)) & zzasb.zzd(obj, j14)) != 0;
        }
        int iZzx = zzx(i14);
        long j15 = iZzx & 1048575;
        switch (zzz(iZzx)) {
            case 0:
                return Double.doubleToRawLongBits(zzasb.zzl(obj, j15)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzasb.zzj(obj, j15)) != 0;
            case 2:
                return zzasb.zzf(obj, j15) != 0;
            case 3:
                return zzasb.zzf(obj, j15) != 0;
            case 4:
                return zzasb.zzd(obj, j15) != 0;
            case 5:
                return zzasb.zzf(obj, j15) != 0;
            case 6:
                return zzasb.zzd(obj, j15) != 0;
            case 7:
                return zzasb.zzh(obj, j15);
            case 8:
                Object objZzn = zzasb.zzn(obj, j15);
                if (objZzn instanceof String) {
                    return !((String) objZzn).isEmpty();
                }
                if (objZzn instanceof zzaok) {
                    return !zzaok.zzb.equals(objZzn);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzasb.zzn(obj, j15) != null;
            case 10:
                return !zzaok.zzb.equals(zzasb.zzn(obj, j15));
            case 11:
                return zzasb.zzd(obj, j15) != 0;
            case 12:
                return zzasb.zzd(obj, j15) != 0;
            case 13:
                return zzasb.zzd(obj, j15) != 0;
            case 14:
                return zzasb.zzf(obj, j15) != 0;
            case 15:
                return zzasb.zzd(obj, j15) != 0;
            case 16:
                return zzasb.zzf(obj, j15) != 0;
            case 17:
                return zzasb.zzn(obj, j15) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzL(Object obj, int i14) {
        int iZzy = zzy(i14);
        long j14 = 1048575 & iZzy;
        if (j14 == 1048575) {
            return;
        }
        zzasb.zze(obj, j14, (1 << (iZzy >>> 20)) | zzasb.zzd(obj, j14));
    }

    private final boolean zzM(Object obj, int i14, int i15) {
        return zzasb.zzd(obj, (long) (zzy(i15) & 1048575)) == i14;
    }

    private final void zzN(Object obj, int i14, int i15) {
        zzasb.zze(obj, zzy(i15) & 1048575, i14);
    }

    private static final void zzO(int i14, Object obj, zzash zzashVar) throws IOException {
        if (obj instanceof String) {
            zzashVar.zzm(i14, (String) obj);
        } else {
            zzashVar.zzn(i14, (zzaok) obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.libraries.places.internal.zzaqx zzj(java.lang.Class r32, com.google.android.libraries.places.internal.zzaqr r33, com.google.android.libraries.places.internal.zzaqz r34, com.google.android.libraries.places.internal.zzaqh r35, com.google.android.libraries.places.internal.zzaru r36, com.google.android.libraries.places.internal.zzapb r37, com.google.android.libraries.places.internal.zzaqp r38) {
        /*
            Method dump skipped, instructions count: 1046
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzaqx.zzj(java.lang.Class, com.google.android.libraries.places.internal.zzaqr, com.google.android.libraries.places.internal.zzaqz, com.google.android.libraries.places.internal.zzaqh, com.google.android.libraries.places.internal.zzaru, com.google.android.libraries.places.internal.zzapb, com.google.android.libraries.places.internal.zzaqp):com.google.android.libraries.places.internal.zzaqx");
    }

    private static Field zzk(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(string).length());
            sb4.append("Field ");
            sb4.append(str);
            sb4.append(" for ");
            sb4.append(name);
            sb4.append(" not found. Known fields are ");
            sb4.append(string);
            throw new RuntimeException(sb4.toString());
        }
    }

    private final void zzl(Object obj, Object obj2, int i14) {
        if (zzK(obj2, i14)) {
            int iZzx = zzx(i14) & 1048575;
            Unsafe unsafe = zzb;
            long j14 = iZzx;
            Object object = unsafe.getObject(obj2, j14);
            if (object == null) {
                int i15 = this.zzc[i14];
                String string = obj2.toString();
                StringBuilder sb4 = new StringBuilder(String.valueOf(i15).length() + 38 + string.length());
                sb4.append("Source subfield ");
                sb4.append(i15);
                sb4.append(" is present but null: ");
                sb4.append(string);
                throw new IllegalStateException(sb4.toString());
            }
            zzarh zzarhVarZzn = zzn(i14);
            if (!zzK(obj, i14)) {
                if (zzB(object)) {
                    Object objZza = zzarhVarZzn.zza();
                    zzarhVarZzn.zzd(objZza, object);
                    unsafe.putObject(obj, j14, objZza);
                } else {
                    unsafe.putObject(obj, j14, object);
                }
                zzL(obj, i14);
                return;
            }
            Object object2 = unsafe.getObject(obj, j14);
            if (!zzB(object2)) {
                Object objZza2 = zzarhVarZzn.zza();
                zzarhVarZzn.zzd(objZza2, object2);
                unsafe.putObject(obj, j14, objZza2);
                object2 = objZza2;
            }
            zzarhVarZzn.zzd(object2, object);
        }
    }

    private final void zzm(Object obj, Object obj2, int i14) {
        int i15 = this.zzc[i14];
        if (zzM(obj2, i15, i14)) {
            int iZzx = zzx(i14) & 1048575;
            Unsafe unsafe = zzb;
            long j14 = iZzx;
            Object object = unsafe.getObject(obj2, j14);
            if (object == null) {
                int i16 = this.zzc[i14];
                String string = obj2.toString();
                StringBuilder sb4 = new StringBuilder(String.valueOf(i16).length() + 38 + string.length());
                sb4.append("Source subfield ");
                sb4.append(i16);
                sb4.append(" is present but null: ");
                sb4.append(string);
                throw new IllegalStateException(sb4.toString());
            }
            zzarh zzarhVarZzn = zzn(i14);
            if (!zzM(obj, i15, i14)) {
                if (zzB(object)) {
                    Object objZza = zzarhVarZzn.zza();
                    zzarhVarZzn.zzd(objZza, object);
                    unsafe.putObject(obj, j14, objZza);
                } else {
                    unsafe.putObject(obj, j14, object);
                }
                zzN(obj, i15, i14);
                return;
            }
            Object object2 = unsafe.getObject(obj, j14);
            if (!zzB(object2)) {
                Object objZza2 = zzarhVarZzn.zza();
                zzarhVarZzn.zzd(objZza2, object2);
                unsafe.putObject(obj, j14, objZza2);
                object2 = objZza2;
            }
            zzarhVarZzn.zzd(object2, object);
        }
    }

    private final zzarh zzn(int i14) {
        Object[] objArr = this.zzd;
        int i15 = i14 / 3;
        int i16 = i15 + i15;
        zzarh zzarhVar = (zzarh) objArr[i16];
        if (zzarhVar != null) {
            return zzarhVar;
        }
        zzarh zzarhVarZzb = zzard.zza().zzb((Class) objArr[i16 + 1]);
        this.zzd[i16] = zzarhVarZzb;
        return zzarhVarZzb;
    }

    private final Object zzo(int i14) {
        int i15 = i14 / 3;
        return this.zzd[i15 + i15];
    }

    private final zzapt zzp(int i14) {
        int i15 = i14 / 3;
        return (zzapt) this.zzd[i15 + i15 + 1];
    }

    private final Object zzq(Object obj, int i14) {
        zzarh zzarhVarZzn = zzn(i14);
        int iZzx = zzx(i14) & 1048575;
        if (!zzK(obj, i14)) {
            return zzarhVarZzn.zza();
        }
        Object object = zzb.getObject(obj, iZzx);
        if (zzB(object)) {
            return object;
        }
        Object objZza = zzarhVarZzn.zza();
        if (object != null) {
            zzarhVarZzn.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzr(Object obj, int i14, Object obj2) {
        zzb.putObject(obj, zzx(i14) & 1048575, obj2);
        zzL(obj, i14);
    }

    private final Object zzs(Object obj, int i14, int i15) {
        zzarh zzarhVarZzn = zzn(i15);
        if (!zzM(obj, i14, i15)) {
            return zzarhVarZzn.zza();
        }
        Object object = zzb.getObject(obj, zzx(i15) & 1048575);
        if (zzB(object)) {
            return object;
        }
        Object objZza = zzarhVarZzn.zza();
        if (object != null) {
            zzarhVarZzn.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzt(Object obj, int i14, int i15, Object obj2) {
        zzb.putObject(obj, zzx(i15) & 1048575, obj2);
        zzN(obj, i14, i15);
    }

    private final Object zzu(Object obj, int i14, Object obj2, zzaru zzaruVar, Object obj3) {
        int i15 = this.zzc[i14];
        Object objZzn = zzasb.zzn(obj, zzx(i14) & 1048575);
        if (objZzn == null || zzp(i14) == null) {
            return obj2;
        }
        throw null;
    }

    private static boolean zzv(Object obj, int i14, zzarh zzarhVar) {
        return zzarhVar.zzi(zzasb.zzn(obj, i14 & 1048575));
    }

    private final void zzw(Object obj, int i14, zzarg zzargVar) throws IOException {
        long j14 = i14 & 1048575;
        if (zzA(i14)) {
            zzasb.zzo(obj, j14, zzargVar.zzm());
        } else if (this.zzi) {
            zzasb.zzo(obj, j14, zzargVar.zzl());
        } else {
            zzasb.zzo(obj, j14, zzargVar.zzp());
        }
    }

    private final int zzx(int i14) {
        return this.zzc[i14 + 1];
    }

    private final int zzy(int i14) {
        return this.zzc[i14 + 2];
    }

    private static int zzz(int i14) {
        return (i14 >>> 20) & SuggestionResultType.REGION;
    }

    @Override // com.google.android.libraries.places.internal.zzarh
    public final Object zza() {
        return ((zzapo) this.zzg).zzbd();
    }

    @Override // com.google.android.libraries.places.internal.zzarh
    public final boolean zzb(Object obj, Object obj2) {
        boolean zZzB;
        for (int i14 = 0; i14 < this.zzc.length; i14 += 3) {
            int iZzx = zzx(i14);
            long j14 = iZzx & 1048575;
            switch (zzz(iZzx)) {
                case 0:
                    if (!zzI(obj, obj2, i14) || Double.doubleToLongBits(zzasb.zzl(obj, j14)) != Double.doubleToLongBits(zzasb.zzl(obj2, j14))) {
                        return false;
                    }
                    continue;
                    break;
                case 1:
                    if (!zzI(obj, obj2, i14) || Float.floatToIntBits(zzasb.zzj(obj, j14)) != Float.floatToIntBits(zzasb.zzj(obj2, j14))) {
                        return false;
                    }
                    continue;
                    break;
                case 2:
                    if (!zzI(obj, obj2, i14) || zzasb.zzf(obj, j14) != zzasb.zzf(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 3:
                    if (!zzI(obj, obj2, i14) || zzasb.zzf(obj, j14) != zzasb.zzf(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 4:
                    if (!zzI(obj, obj2, i14) || zzasb.zzd(obj, j14) != zzasb.zzd(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 5:
                    if (!zzI(obj, obj2, i14) || zzasb.zzf(obj, j14) != zzasb.zzf(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 6:
                    if (!zzI(obj, obj2, i14) || zzasb.zzd(obj, j14) != zzasb.zzd(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 7:
                    if (!zzI(obj, obj2, i14) || zzasb.zzh(obj, j14) != zzasb.zzh(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 8:
                    if (!zzI(obj, obj2, i14) || !zzarj.zzB(zzasb.zzn(obj, j14), zzasb.zzn(obj2, j14))) {
                        return false;
                    }
                    continue;
                    break;
                case 9:
                    if (!zzI(obj, obj2, i14) || !zzarj.zzB(zzasb.zzn(obj, j14), zzasb.zzn(obj2, j14))) {
                        return false;
                    }
                    continue;
                    break;
                case 10:
                    if (!zzI(obj, obj2, i14) || !zzarj.zzB(zzasb.zzn(obj, j14), zzasb.zzn(obj2, j14))) {
                        return false;
                    }
                    continue;
                    break;
                case 11:
                    if (!zzI(obj, obj2, i14) || zzasb.zzd(obj, j14) != zzasb.zzd(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 12:
                    if (!zzI(obj, obj2, i14) || zzasb.zzd(obj, j14) != zzasb.zzd(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 13:
                    if (!zzI(obj, obj2, i14) || zzasb.zzd(obj, j14) != zzasb.zzd(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 14:
                    if (!zzI(obj, obj2, i14) || zzasb.zzf(obj, j14) != zzasb.zzf(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 15:
                    if (!zzI(obj, obj2, i14) || zzasb.zzd(obj, j14) != zzasb.zzd(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 16:
                    if (!zzI(obj, obj2, i14) || zzasb.zzf(obj, j14) != zzasb.zzf(obj2, j14)) {
                        return false;
                    }
                    continue;
                    break;
                case 17:
                    if (!zzI(obj, obj2, i14) || !zzarj.zzB(zzasb.zzn(obj, j14), zzasb.zzn(obj2, j14))) {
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
                    zZzB = zzarj.zzB(zzasb.zzn(obj, j14), zzasb.zzn(obj2, j14));
                    break;
                case 50:
                    zZzB = zzarj.zzB(zzasb.zzn(obj, j14), zzasb.zzn(obj2, j14));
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
                    long jZzy = zzy(i14) & 1048575;
                    if (zzasb.zzd(obj, jZzy) != zzasb.zzd(obj2, jZzy) || !zzarj.zzB(zzasb.zzn(obj, j14), zzasb.zzn(obj2, j14))) {
                        return false;
                    }
                    continue;
                    break;
                default:
            }
            if (!zZzB) {
                return false;
            }
        }
        if (!((zzapo) obj).zzc.equals(((zzapo) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzapl) obj).zzb.equals(((zzapl) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzarh
    public final int zzc(Object obj) {
        int i14;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i15;
        int i16 = 0;
        for (int i17 = 0; i17 < this.zzc.length; i17 += 3) {
            int iZzx = zzx(i17);
            int[] iArr = this.zzc;
            int i18 = 1048575 & iZzx;
            int iZzz = zzz(iZzx);
            int i19 = iArr[i17];
            long j14 = i18;
            int iHashCode = 37;
            switch (iZzz) {
                case 0:
                    i14 = i16 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzasb.zzl(obj, j14));
                    byte[] bArr = zzapy.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 1:
                    i14 = i16 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzasb.zzj(obj, j14));
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 2:
                    i14 = i16 * 53;
                    jDoubleToLongBits = zzasb.zzf(obj, j14);
                    byte[] bArr2 = zzapy.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 3:
                    i14 = i16 * 53;
                    jDoubleToLongBits = zzasb.zzf(obj, j14);
                    byte[] bArr3 = zzapy.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 4:
                    i14 = i16 * 53;
                    iFloatToIntBits = zzasb.zzd(obj, j14);
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 5:
                    i14 = i16 * 53;
                    jDoubleToLongBits = zzasb.zzf(obj, j14);
                    byte[] bArr4 = zzapy.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 6:
                    i14 = i16 * 53;
                    iFloatToIntBits = zzasb.zzd(obj, j14);
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 7:
                    i14 = i16 * 53;
                    iFloatToIntBits = zzapy.zzb(zzasb.zzh(obj, j14));
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 8:
                    i14 = i16 * 53;
                    iFloatToIntBits = ((String) zzasb.zzn(obj, j14)).hashCode();
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 9:
                    i15 = i16 * 53;
                    Object objZzn = zzasb.zzn(obj, j14);
                    if (objZzn != null) {
                        iHashCode = objZzn.hashCode();
                    }
                    i16 = i15 + iHashCode;
                    break;
                case 10:
                    i14 = i16 * 53;
                    iFloatToIntBits = zzasb.zzn(obj, j14).hashCode();
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 11:
                    i14 = i16 * 53;
                    iFloatToIntBits = zzasb.zzd(obj, j14);
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 12:
                    i14 = i16 * 53;
                    iFloatToIntBits = zzasb.zzd(obj, j14);
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 13:
                    i14 = i16 * 53;
                    iFloatToIntBits = zzasb.zzd(obj, j14);
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 14:
                    i14 = i16 * 53;
                    jDoubleToLongBits = zzasb.zzf(obj, j14);
                    byte[] bArr5 = zzapy.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 15:
                    i14 = i16 * 53;
                    iFloatToIntBits = zzasb.zzd(obj, j14);
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 16:
                    i14 = i16 * 53;
                    jDoubleToLongBits = zzasb.zzf(obj, j14);
                    byte[] bArr6 = zzapy.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 17:
                    i15 = i16 * 53;
                    Object objZzn2 = zzasb.zzn(obj, j14);
                    if (objZzn2 != null) {
                        iHashCode = objZzn2.hashCode();
                    }
                    i16 = i15 + iHashCode;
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
                    i14 = i16 * 53;
                    iFloatToIntBits = zzasb.zzn(obj, j14).hashCode();
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 50:
                    i14 = i16 * 53;
                    iFloatToIntBits = zzasb.zzn(obj, j14).hashCode();
                    i16 = i14 + iFloatToIntBits;
                    break;
                case 51:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzD(obj, j14));
                        byte[] bArr7 = zzapy.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzE(obj, j14));
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        jDoubleToLongBits = zzG(obj, j14);
                        byte[] bArr8 = zzapy.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        jDoubleToLongBits = zzG(obj, j14);
                        byte[] bArr9 = zzapy.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        iFloatToIntBits = zzF(obj, j14);
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        jDoubleToLongBits = zzG(obj, j14);
                        byte[] bArr10 = zzapy.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        iFloatToIntBits = zzF(obj, j14);
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        iFloatToIntBits = zzapy.zzb(zzH(obj, j14));
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        iFloatToIntBits = ((String) zzasb.zzn(obj, j14)).hashCode();
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        iFloatToIntBits = zzasb.zzn(obj, j14).hashCode();
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        iFloatToIntBits = zzasb.zzn(obj, j14).hashCode();
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        iFloatToIntBits = zzF(obj, j14);
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        iFloatToIntBits = zzF(obj, j14);
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        iFloatToIntBits = zzF(obj, j14);
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        jDoubleToLongBits = zzG(obj, j14);
                        byte[] bArr11 = zzapy.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        iFloatToIntBits = zzF(obj, j14);
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        jDoubleToLongBits = zzG(obj, j14);
                        byte[] bArr12 = zzapy.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzM(obj, i19, i17)) {
                        i14 = i16 * 53;
                        iFloatToIntBits = zzasb.zzn(obj, j14).hashCode();
                        i16 = i14 + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode2 = (i16 * 53) + ((zzapo) obj).zzc.hashCode();
        return this.zzh ? (iHashCode2 * 53) + ((zzapl) obj).zzb.zza.hashCode() : iHashCode2;
    }

    @Override // com.google.android.libraries.places.internal.zzarh
    public final void zzd(Object obj, Object obj2) {
        zzC(obj);
        obj2.getClass();
        for (int i14 = 0; i14 < this.zzc.length; i14 += 3) {
            int iZzx = zzx(i14);
            int i15 = 1048575 & iZzx;
            int[] iArr = this.zzc;
            int iZzz = zzz(iZzx);
            int i16 = iArr[i14];
            long j14 = i15;
            switch (iZzz) {
                case 0:
                    if (zzK(obj2, i14)) {
                        zzasb.zzm(obj, j14, zzasb.zzl(obj2, j14));
                        zzL(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzK(obj2, i14)) {
                        zzasb.zzk(obj, j14, zzasb.zzj(obj2, j14));
                        zzL(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzK(obj2, i14)) {
                        zzasb.zzg(obj, j14, zzasb.zzf(obj2, j14));
                        zzL(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzK(obj2, i14)) {
                        zzasb.zzg(obj, j14, zzasb.zzf(obj2, j14));
                        zzL(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzK(obj2, i14)) {
                        zzasb.zze(obj, j14, zzasb.zzd(obj2, j14));
                        zzL(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzK(obj2, i14)) {
                        zzasb.zzg(obj, j14, zzasb.zzf(obj2, j14));
                        zzL(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzK(obj2, i14)) {
                        zzasb.zze(obj, j14, zzasb.zzd(obj2, j14));
                        zzL(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzK(obj2, i14)) {
                        zzasb.zzi(obj, j14, zzasb.zzh(obj2, j14));
                        zzL(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzK(obj2, i14)) {
                        zzasb.zzo(obj, j14, zzasb.zzn(obj2, j14));
                        zzL(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzl(obj, obj2, i14);
                    break;
                case 10:
                    if (zzK(obj2, i14)) {
                        zzasb.zzo(obj, j14, zzasb.zzn(obj2, j14));
                        zzL(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzK(obj2, i14)) {
                        zzasb.zze(obj, j14, zzasb.zzd(obj2, j14));
                        zzL(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzK(obj2, i14)) {
                        zzasb.zze(obj, j14, zzasb.zzd(obj2, j14));
                        zzL(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzK(obj2, i14)) {
                        zzasb.zze(obj, j14, zzasb.zzd(obj2, j14));
                        zzL(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzK(obj2, i14)) {
                        zzasb.zzg(obj, j14, zzasb.zzf(obj2, j14));
                        zzL(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzK(obj2, i14)) {
                        zzasb.zze(obj, j14, zzasb.zzd(obj2, j14));
                        zzL(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzK(obj2, i14)) {
                        zzasb.zzg(obj, j14, zzasb.zzf(obj2, j14));
                        zzL(obj, i14);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzl(obj, obj2, i14);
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
                    zzapx zzapxVarZzg = (zzapx) zzasb.zzn(obj, j14);
                    zzapx zzapxVar = (zzapx) zzasb.zzn(obj2, j14);
                    int size = zzapxVarZzg.size();
                    int size2 = zzapxVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzapxVarZzg.zza()) {
                            zzapxVarZzg = zzapxVarZzg.zzg(size2 + size);
                        }
                        zzapxVarZzg.addAll(zzapxVar);
                    }
                    if (size > 0) {
                        zzapxVar = zzapxVarZzg;
                    }
                    zzasb.zzo(obj, j14, zzapxVar);
                    break;
                case 50:
                    int i17 = zzarj.zza;
                    zzasb.zzo(obj, j14, zzaqp.zza(zzasb.zzn(obj, j14), zzasb.zzn(obj2, j14)));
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
                    if (zzM(obj2, i16, i14)) {
                        zzasb.zzo(obj, j14, zzasb.zzn(obj2, j14));
                        zzN(obj, i16, i14);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzm(obj, obj2, i14);
                    break;
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                case 64:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                    if (zzM(obj2, i16, i14)) {
                        zzasb.zzo(obj, j14, zzasb.zzn(obj2, j14));
                        zzN(obj, i16, i14);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzm(obj, obj2, i14);
                    break;
            }
        }
        zzarj.zzD(this.zzm, obj, obj2);
        if (this.zzh) {
            zzarj.zzC(this.zzn, obj, obj2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0714 A[PHI: r0
  0x0714: PHI (r0v9 com.google.android.libraries.places.internal.zzaqx<T>) = 
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v46 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
  (r0v1 com.google.android.libraries.places.internal.zzaqx<T>)
 binds: [B:18:0x004f, B:278:0x0707, B:248:0x0643, B:225:0x05b3, B:218:0x0580, B:138:0x036e, B:135:0x0356, B:132:0x033e, B:129:0x0326, B:126:0x030e, B:123:0x02f6, B:120:0x02de, B:117:0x02c6, B:114:0x02ad, B:111:0x0296, B:108:0x027f, B:105:0x0268, B:102:0x0251, B:97:0x0235, B:83:0x01e1, B:85:0x01ef, B:80:0x01c7, B:77:0x01b9, B:74:0x01a3, B:71:0x018d, B:68:0x0176, B:65:0x0168, B:62:0x015a, B:59:0x014b, B:53:0x0120, B:50:0x010c, B:46:0x00ee, B:43:0x00d9, B:40:0x00c3, B:36:0x00b4, B:32:0x00a5, B:29:0x008b, B:25:0x0070, B:21:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.libraries.places.internal.zzarh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zze(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 2064
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzaqx.zze(java.lang.Object):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    @Override // com.google.android.libraries.places.internal.zzarh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzf(java.lang.Object r19, com.google.android.libraries.places.internal.zzash r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzaqx.zzf(java.lang.Object, com.google.android.libraries.places.internal.zzash):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        r5 = r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x071f A[LOOP:4: B:213:0x071b->B:215:0x071f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x06f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x06fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:268:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v103 */
    /* JADX WARN: Type inference failed for: r11v104, types: [int] */
    /* JADX WARN: Type inference failed for: r11v105 */
    /* JADX WARN: Type inference failed for: r11v106, types: [int] */
    /* JADX WARN: Type inference failed for: r11v108 */
    /* JADX WARN: Type inference failed for: r11v109 */
    /* JADX WARN: Type inference failed for: r11v110 */
    /* JADX WARN: Type inference failed for: r11v111 */
    /* JADX WARN: Type inference failed for: r11v112 */
    /* JADX WARN: Type inference failed for: r11v113 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v157, types: [int] */
    /* JADX WARN: Type inference failed for: r3v161, types: [int] */
    /* JADX WARN: Type inference failed for: r3v162, types: [int] */
    /* JADX WARN: Type inference failed for: r3v163, types: [int] */
    /* JADX WARN: Type inference failed for: r3v164 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [com.google.android.libraries.places.internal.zzaru] */
    @Override // com.google.android.libraries.places.internal.zzarh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzg(java.lang.Object r17, com.google.android.libraries.places.internal.zzarg r18, com.google.android.libraries.places.internal.zzapa r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1986
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzaqx.zzg(java.lang.Object, com.google.android.libraries.places.internal.zzarg, com.google.android.libraries.places.internal.zzapa):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    @Override // com.google.android.libraries.places.internal.zzarh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzh(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = zzB(r8)
            if (r0 != 0) goto L8
            goto L95
        L8:
            boolean r0 = r8 instanceof com.google.android.libraries.places.internal.zzapo
            r1 = 0
            if (r0 == 0) goto L1b
            r0 = r8
            com.google.android.libraries.places.internal.zzapo r0 = (com.google.android.libraries.places.internal.zzapo) r0
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0.zzbh(r2)
            r0.zza = r1
            r0.zzbb()
        L1b:
            int[] r0 = r7.zzc
        L1d:
            int r2 = r0.length
            if (r1 >= r2) goto L87
            int r2 = r7.zzx(r1)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r2
            int r2 = zzz(r2)
            long r3 = (long) r3
            r5 = 9
            if (r2 == r5) goto L71
            r5 = 60
            if (r2 == r5) goto L59
            r5 = 68
            if (r2 == r5) goto L59
            switch(r2) {
                case 17: goto L71;
                case 18: goto L4f;
                case 19: goto L4f;
                case 20: goto L4f;
                case 21: goto L4f;
                case 22: goto L4f;
                case 23: goto L4f;
                case 24: goto L4f;
                case 25: goto L4f;
                case 26: goto L4f;
                case 27: goto L4f;
                case 28: goto L4f;
                case 29: goto L4f;
                case 30: goto L4f;
                case 31: goto L4f;
                case 32: goto L4f;
                case 33: goto L4f;
                case 34: goto L4f;
                case 35: goto L4f;
                case 36: goto L4f;
                case 37: goto L4f;
                case 38: goto L4f;
                case 39: goto L4f;
                case 40: goto L4f;
                case 41: goto L4f;
                case 42: goto L4f;
                case 43: goto L4f;
                case 44: goto L4f;
                case 45: goto L4f;
                case 46: goto L4f;
                case 47: goto L4f;
                case 48: goto L4f;
                case 49: goto L4f;
                case 50: goto L3d;
                default: goto L3c;
            }
        L3c:
            goto L84
        L3d:
            sun.misc.Unsafe r2 = com.google.android.libraries.places.internal.zzaqx.zzb
            java.lang.Object r5 = r2.getObject(r8, r3)
            if (r5 == 0) goto L84
            r6 = r5
            com.google.android.libraries.places.internal.zzaqo r6 = (com.google.android.libraries.places.internal.zzaqo) r6
            r6.zzd()
            r2.putObject(r8, r3, r5)
            goto L84
        L4f:
            java.lang.Object r2 = com.google.android.libraries.places.internal.zzasb.zzn(r8, r3)
            com.google.android.libraries.places.internal.zzapx r2 = (com.google.android.libraries.places.internal.zzapx) r2
            r2.zzb()
            goto L84
        L59:
            int[] r2 = r7.zzc
            r2 = r2[r1]
            boolean r2 = r7.zzM(r8, r2, r1)
            if (r2 == 0) goto L84
            com.google.android.libraries.places.internal.zzarh r2 = r7.zzn(r1)
            sun.misc.Unsafe r5 = com.google.android.libraries.places.internal.zzaqx.zzb
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.zzh(r3)
            goto L84
        L71:
            boolean r2 = r7.zzK(r8, r1)
            if (r2 == 0) goto L84
            com.google.android.libraries.places.internal.zzarh r2 = r7.zzn(r1)
            sun.misc.Unsafe r5 = com.google.android.libraries.places.internal.zzaqx.zzb
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.zzh(r3)
        L84:
            int r1 = r1 + 3
            goto L1d
        L87:
            com.google.android.libraries.places.internal.zzaru r0 = r7.zzm
            r0.zzj(r8)
            boolean r0 = r7.zzh
            if (r0 == 0) goto L95
            com.google.android.libraries.places.internal.zzapb r7 = r7.zzn
            r7.zza(r8)
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzaqx.zzh(java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008d  */
    @Override // com.google.android.libraries.places.internal.zzarh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzi(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzaqx.zzi(java.lang.Object):boolean");
    }
}
