package com.google.android.libraries.places.api.model;

import java.util.Comparator;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final /* synthetic */ class zzeo implements Comparator {
    static final /* synthetic */ zzeo zza = new zzeo();

    private /* synthetic */ zzeo() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        int i14 = zzen.zza;
        return ((LocalDate) C52609q.m165296q(((TimeOfWeek) C52609q.m165296q(((Period) obj).getOpen())).getDate())).compareTo((LocalDate) C52609q.m165296q(((TimeOfWeek) C52609q.m165296q(((Period) obj2).getOpen())).getDate()));
    }
}
