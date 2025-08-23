package com.google.android.libraries.places.api.model;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.RecentlyNonNull;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class EncodedPolyline implements Polyline {
    @RecentlyNonNull
    @SuppressLint({"AmbiguousGranuleClass"})
    public static EncodedPolyline newInstance(@RecentlyNonNull String str) {
        C52609q.m165284e(!TextUtils.isEmpty(str), "Encoded polyline must not contain empty values.");
        return new zzck(str);
    }

    @RecentlyNonNull
    public abstract String getEncodedPolyline();
}
