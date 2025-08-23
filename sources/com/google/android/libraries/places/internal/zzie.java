package com.google.android.libraries.places.internal;

import nm3.AbstractC55507l0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzie {
    private String description;
    private Integer distanceMeters;
    private zzb[] matchedSubstrings;
    private String placeId;
    private zza structuredFormatting;
    private String[] types;

    /* compiled from: com.google.android.libraries.places:places@@4.1.0 */
    class zza {
        private String mainText;
        private zzb[] mainTextMatchedSubstrings;
        private String secondaryText;
        private zzb[] secondaryTextMatchedSubstrings;

        public final String zza() {
            return this.mainText;
        }

        public final String zzb() {
            return this.secondaryText;
        }

        public final AbstractC55507l0 zzc() {
            zzb[] zzbVarArr = this.mainTextMatchedSubstrings;
            return zzbVarArr != null ? AbstractC55507l0.m172901v(zzbVarArr) : AbstractC55507l0.m172888A();
        }

        public final AbstractC55507l0 zzd() {
            zzb[] zzbVarArr = this.secondaryTextMatchedSubstrings;
            return zzbVarArr != null ? AbstractC55507l0.m172901v(zzbVarArr) : AbstractC55507l0.m172888A();
        }
    }

    /* compiled from: com.google.android.libraries.places:places@@4.1.0 */
    class zzb {
        Integer length;
        Integer offset;
    }

    public final String zza() {
        return this.description;
    }

    public final Integer zzb() {
        return this.distanceMeters;
    }

    public final String zzc() {
        return this.placeId;
    }

    public final zza zzd() {
        return this.structuredFormatting;
    }

    public final AbstractC55507l0 zze() {
        String[] strArr = this.types;
        return strArr != null ? AbstractC55507l0.m172901v(strArr) : AbstractC55507l0.m172888A();
    }

    public final AbstractC55507l0 zzf() {
        zzb[] zzbVarArr = this.matchedSubstrings;
        return zzbVarArr != null ? AbstractC55507l0.m172901v(zzbVarArr) : AbstractC55507l0.m172888A();
    }
}
