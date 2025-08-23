package com.salesforce.marketingcloud.messages;

import android.annotation.SuppressLint;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.location.LatLon;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.messages.c */
/* loaded from: classes11.dex */
public interface InterfaceC20212c {

    /* renamed from: com.salesforce.marketingcloud.messages.c$a */
    public interface a {
        /* renamed from: a */
        void mo58371a(Region region);

        /* renamed from: a */
        void mo58372a(Region region, Message message);

        /* renamed from: b */
        void mo58373b(Region region);
    }

    /* renamed from: com.salesforce.marketingcloud.messages.c$b */
    public interface b {
        /* renamed from: a */
        void mo58374a(MessageResponse messageResponse);
    }

    /* renamed from: a */
    void mo58367a();

    /* renamed from: a */
    void mo58368a(LatLon latLon, String str, MarketingCloudConfig marketingCloudConfig, b bVar);

    /* renamed from: b */
    void mo58369b();

    /* renamed from: c */
    void mo58370c();
}
