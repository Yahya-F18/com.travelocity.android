package com.salesforce.marketingcloud.analytics.etanalytics;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.analytics.AbstractC20086i;
import com.salesforce.marketingcloud.analytics.C20074a;
import com.salesforce.marketingcloud.analytics.C20075b;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.internal.C20153b;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.messages.Region;
import com.salesforce.marketingcloud.messages.inbox.InboxMessage;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import com.salesforce.marketingcloud.storage.C20335h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.analytics.etanalytics.a */
/* loaded from: classes11.dex */
public class C20079a extends AbstractC20086i {

    /* renamed from: f */
    private static final int f68272f = 0;

    /* renamed from: d */
    private final C20335h f68273d;

    /* renamed from: e */
    private final C20163l f68274e;

    /* renamed from: com.salesforce.marketingcloud.analytics.etanalytics.a$a */
    public class a extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ C20335h f68275b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Object[] objArr, C20335h c20335h) {
            super(str, objArr);
            this.f68275b = c20335h;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            this.f68275b.m58980h().mo58721b(0);
        }
    }

    public C20079a(@NonNull C20335h c20335h, @NonNull C20163l c20163l) {
        this.f68273d = c20335h;
        this.f68274e = c20163l;
    }

    /* renamed from: a */
    private static void m57634a(C20163l c20163l, C20335h c20335h) {
        c20163l.m58122b().execute(new a("delete_analytics", new Object[0], c20335h));
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20087j
    /* renamed from: b */
    public void mo57639b(@NonNull NotificationMessage notificationMessage) {
        Region region = notificationMessage.region();
        if (TextUtils.isEmpty(notificationMessage.m58570id()) || region == null) {
            return;
        }
        this.f68274e.m58122b().execute(new C20074a(this.f68273d.m58980h(), this.f68273d.mo58975b(), C20075b.m57605a(new Date(), 0, 3, Arrays.asList(notificationMessage.m58570id(), region.m58355id()), notificationMessage.requestId(), true)));
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20084g
    /* renamed from: a */
    public void mo57636a(@NonNull InboxMessage inboxMessage) {
        this.f68274e.m58122b().execute(new C20074a(this.f68273d.m58980h(), this.f68273d.mo58975b(), C20075b.m57605a(new Date(), 0, 14, Collections.singletonList(inboxMessage.m58519id()), C20153b.m58053b(inboxMessage), true)));
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20087j
    /* renamed from: a */
    public void mo57637a(@NonNull NotificationMessage notificationMessage, boolean z14) {
        if (notificationMessage.region() != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(notificationMessage.m58570id());
            arrayList.add(notificationMessage.region().m58355id());
            C20075b c20075bM57605a = C20075b.m57605a(new Date(), 0, 17, arrayList, notificationMessage.requestId(), true);
            c20075bM57605a.m57612b(z14 ? 1 : 0);
            this.f68274e.m58122b().execute(new C20074a(this.f68273d.m58980h(), this.f68273d.mo58975b(), c20075bM57605a));
        }
    }

    /* renamed from: a */
    public static void m57635a(C20335h c20335h, C20163l c20163l, boolean z14) {
        if (z14) {
            m57634a(c20163l, c20335h);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i
    /* renamed from: a */
    public void mo57638a(boolean z14) {
        if (z14) {
            m57634a(this.f68274e, this.f68273d);
        }
    }
}
