package com.google.firebase.messaging;

import android.os.Bundle;
import androidx.collection.C1737a;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.concurrent.TimeUnit;

/* compiled from: Constants.java */
/* renamed from: com.google.firebase.messaging.d */
/* loaded from: classes10.dex */
public final class C19347d {

    /* renamed from: a */
    public static final long f63954a = TimeUnit.MINUTES.toMillis(3);

    /* compiled from: Constants.java */
    /* renamed from: com.google.firebase.messaging.d$a */
    public static final class a {
        /* renamed from: a */
        public static C1737a<String, String> m53460a(Bundle bundle) {
            C1737a<String, String> c1737a = new C1737a<>();
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals(UrlParamsAndKeys.originKey) && !str.equals(C20312i.a.f69507j) && !str.equals("collapse_key")) {
                        c1737a.put(str, str2);
                    }
                }
            }
            return c1737a;
        }
    }
}
