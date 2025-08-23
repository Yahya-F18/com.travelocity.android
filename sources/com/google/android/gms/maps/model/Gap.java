package com.google.android.gms.maps.model;

import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-maps@@18.2.0 */
/* loaded from: classes10.dex */
public final class Gap extends PatternItem {
    public final float length;

    public Gap(float f14) {
        super(2, Float.valueOf(Math.max(f14, 0.0f)));
        this.length = Math.max(f14, 0.0f);
    }

    @Override // com.google.android.gms.maps.model.PatternItem
    @NonNull
    public String toString() {
        return "[Gap: length=" + this.length + "]";
    }
}
