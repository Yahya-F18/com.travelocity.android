package com.google.android.gms.internal.auth;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* loaded from: classes10.dex */
final class zzgx {
    public static String zza(zzef zzefVar) {
        StringBuilder sb4 = new StringBuilder(zzefVar.zzd());
        for (int i14 = 0; i14 < zzefVar.zzd(); i14++) {
            byte bZza = zzefVar.zza(i14);
            if (bZza == 34) {
                sb4.append("\\\"");
            } else if (bZza == 39) {
                sb4.append("\\'");
            } else if (bZza != 92) {
                switch (bZza) {
                    case 7:
                        sb4.append("\\a");
                        break;
                    case 8:
                        sb4.append("\\b");
                        break;
                    case 9:
                        sb4.append("\\t");
                        break;
                    case 10:
                        sb4.append("\\n");
                        break;
                    case 11:
                        sb4.append("\\v");
                        break;
                    case 12:
                        sb4.append("\\f");
                        break;
                    case 13:
                        sb4.append("\\r");
                        break;
                    default:
                        if (bZza < 32 || bZza > 126) {
                            sb4.append('\\');
                            sb4.append((char) (((bZza >>> 6) & 3) + 48));
                            sb4.append((char) (((bZza >>> 3) & 7) + 48));
                            sb4.append((char) ((bZza & 7) + 48));
                            break;
                        } else {
                            sb4.append((char) bZza);
                            break;
                        }
                }
            } else {
                sb4.append("\\\\");
            }
        }
        return sb4.toString();
    }
}
