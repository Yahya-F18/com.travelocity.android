package com.google.android.libraries.places.internal;

import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.GuestsPickerUtils;
import javax.security.auth.x500.X500Principal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbme {
    private final String zza;
    private final int zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private char[] zzg;

    public zzbme(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.zza = name;
        this.zzb = name.length();
    }

    private final String zzb() {
        int i14;
        int i15;
        int i16;
        int i17;
        char c14;
        char c15;
        char c16;
        int i18;
        char c17;
        char c18;
        while (true) {
            i14 = this.zzc;
            i15 = this.zzb;
            if (i14 >= i15 || this.zzg[i14] != ' ') {
                break;
            }
            this.zzc = i14 + 1;
        }
        if (i14 == i15) {
            return null;
        }
        this.zzd = i14;
        this.zzc = i14 + 1;
        while (true) {
            i16 = this.zzc;
            i17 = this.zzb;
            if (i16 >= i17 || (c18 = this.zzg[i16]) == '=' || c18 == ' ') {
                break;
            }
            this.zzc = i16 + 1;
        }
        if (i16 >= i17) {
            throw new IllegalStateException("Unexpected end of DN: ".concat(String.valueOf(this.zza)));
        }
        this.zze = i16;
        if (this.zzg[i16] == ' ') {
            while (true) {
                i16 = this.zzc;
                i18 = this.zzb;
                if (i16 >= i18 || (c17 = this.zzg[i16]) == '=' || c17 != ' ') {
                    break;
                }
                this.zzc = i16 + 1;
            }
            if (this.zzg[i16] != '=' || i16 == i18) {
                throw new IllegalStateException("Unexpected end of DN: ".concat(String.valueOf(this.zza)));
            }
        }
        this.zzc = i16 + 1;
        while (true) {
            int i19 = this.zzc;
            if (i19 >= this.zzb || this.zzg[i19] != ' ') {
                break;
            }
            this.zzc = i19 + 1;
        }
        int i24 = this.zze;
        int i25 = this.zzd;
        if (i24 - i25 > 4) {
            char[] cArr = this.zzg;
            if (cArr[i25 + 3] == '.' && (((c14 = cArr[i25]) == 'O' || c14 == 'o') && (((c15 = cArr[i25 + 1]) == 'I' || c15 == 'i') && ((c16 = cArr[i25 + 2]) == 'D' || c16 == 'd')))) {
                i25 += 4;
                this.zzd = i25;
            }
        }
        return new String(this.zzg, i25, i24 - i25);
    }

    private final char zzc() {
        int i14;
        int i15;
        int i16 = this.zzc + 1;
        this.zzc = i16;
        if (i16 == this.zzb) {
            throw new IllegalStateException("Unexpected end of DN: ".concat(String.valueOf(this.zza)));
        }
        char c14 = this.zzg[i16];
        if (c14 != ' ' && c14 != '%' && c14 != '\\' && c14 != '_' && c14 != '\"' && c14 != '#') {
            switch (c14) {
                default:
                    switch (c14) {
                        case ';':
                        case '<':
                        case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                        case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                            break;
                        default:
                            int iZzd = zzd(i16);
                            this.zzc++;
                            if (iZzd >= 128) {
                                if (iZzd < 192 || iZzd > 247) {
                                    iZzd = 63;
                                } else {
                                    if (iZzd <= 223) {
                                        i14 = iZzd & 31;
                                        i15 = 1;
                                    } else if (iZzd <= 239) {
                                        i14 = iZzd & 15;
                                        i15 = 2;
                                    } else {
                                        i14 = iZzd & 7;
                                        i15 = 3;
                                    }
                                    for (int i17 = 0; i17 < i15; i17++) {
                                        int i18 = this.zzc;
                                        int i19 = i18 + 1;
                                        this.zzc = i19;
                                        if (i19 != this.zzb && this.zzg[i19] == '\\') {
                                            int i24 = i18 + 2;
                                            this.zzc = i24;
                                            int iZzd2 = zzd(i24);
                                            this.zzc++;
                                            if ((iZzd2 & 192) == 128) {
                                                i14 = (i14 << 6) + (iZzd2 & 63);
                                            }
                                        }
                                        iZzd = 63;
                                    }
                                    iZzd = (char) i14;
                                }
                            }
                            return (char) iZzd;
                    }
                case '*':
                case '+':
                case ',':
                    return c14;
            }
        }
        return c14;
    }

    private final int zzd(int i14) {
        int i15;
        int i16;
        int i17 = i14 + 1;
        if (i17 >= this.zzb) {
            throw new IllegalStateException("Malformed DN: ".concat(String.valueOf(this.zza)));
        }
        char[] cArr = this.zzg;
        char c14 = cArr[i14];
        if (c14 >= '0' && c14 <= '9') {
            i15 = c14 - '0';
        } else if (c14 >= 'a' && c14 <= 'f') {
            i15 = c14 - 'W';
        } else {
            if (c14 < 'A' || c14 > 'F') {
                throw new IllegalStateException("Malformed DN: ".concat(String.valueOf(this.zza)));
            }
            i15 = c14 - '7';
        }
        char c15 = cArr[i17];
        if (c15 >= '0' && c15 <= '9') {
            i16 = c15 - '0';
        } else if (c15 >= 'a' && c15 <= 'f') {
            i16 = c15 - 'W';
        } else {
            if (c15 < 'A' || c15 > 'F') {
                throw new IllegalStateException("Malformed DN: ".concat(String.valueOf(this.zza)));
            }
            i16 = c15 - '7';
        }
        return (i15 << 4) + i16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0083, code lost:
    
        r4 = r12.zzd;
        r2 = new java.lang.String(r3, r4, r12.zze - r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0118, code lost:
    
        r12.zze = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String zza(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzbme.zza(java.lang.String):java.lang.String");
    }
}
