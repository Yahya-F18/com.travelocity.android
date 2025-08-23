package com.expedia.bookings.featureconfig;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: R8$$SyntheticClass */
/* renamed from: com.expedia.bookings.featureconfig.b */
/* loaded from: classes4.dex */
public final /* synthetic */ class C11257b {
    /* renamed from: a */
    public static /* synthetic */ List m41003a(Object[] objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        return Collections.unmodifiableList(arrayList);
    }
}
