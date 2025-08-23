package com.google.android.libraries.places.internal;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Arrays;
import java.util.List;
import mm3.C52603k;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzavp {
    private final List zza;
    private final zzatc zzb;
    private final Object[][] zzc;

    public /* synthetic */ zzavp(List list, zzatc zzatcVar, Object[][] objArr, byte[] bArr) {
        this.zza = (List) C52609q.m165297r(list, "addresses are not set");
        this.zzb = (zzatc) C52609q.m165297r(zzatcVar, "attrs");
        this.zzc = (Object[][]) C52609q.m165297r(objArr, "customOptions");
    }

    public static zzavn zzd() {
        return new zzavn();
    }

    public final String toString() {
        return C52603k.m165256c(this).m165261d("addrs", this.zza).m165261d("attrs", this.zzb).m165261d("customOptions", Arrays.deepToString(this.zzc)).toString();
    }

    public final List zza() {
        return this.zza;
    }

    public final zzatc zzb() {
        return this.zzb;
    }

    public final Object zzc(zzavo zzavoVar) {
        C52609q.m165297r(zzavoVar, Element.JSON_PROPERTY_KEY);
        int i14 = 0;
        while (true) {
            Object[][] objArr = this.zzc;
            if (i14 >= objArr.length) {
                return zzavoVar.zzc();
            }
            if (zzavoVar.equals(objArr[i14][0])) {
                return this.zzc[i14][1];
            }
            i14++;
        }
    }
}
