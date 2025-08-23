package com.salesforce.marketingcloud.messages.inbox;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.collection.C1740b;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.alarms.AbstractC20062a;
import com.salesforce.marketingcloud.alarms.C20063b;
import com.salesforce.marketingcloud.analytics.InterfaceC20084g;
import com.salesforce.marketingcloud.http.C20147b;
import com.salesforce.marketingcloud.http.C20148c;
import com.salesforce.marketingcloud.http.C20149d;
import com.salesforce.marketingcloud.http.EnumC20146a;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.internal.C20153b;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.messages.inbox.InboxMessageManager;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.storage.InterfaceC20333f;
import com.salesforce.marketingcloud.storage.p158db.C20310g;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import com.salesforce.marketingcloud.util.C20354j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.messages.inbox.c */
/* loaded from: classes11.dex */
class C20242c implements InboxMessageManager {

    /* renamed from: d */
    final C20335h f69192d;

    /* renamed from: e */
    final InterfaceC20084g f69193e;

    /* renamed from: f */
    final C20148c f69194f;

    /* renamed from: g */
    final MarketingCloudConfig f69195g;

    /* renamed from: h */
    final String f69196h;

    /* renamed from: j */
    private final C20063b f69198j;

    /* renamed from: k */
    private final C20163l f69199k;

    /* renamed from: m */
    private InboxMessageManager.InboxRefreshListener f69201m;

    /* renamed from: n */
    private boolean f69202n;

    /* renamed from: i */
    private final Set<InboxMessageManager.InboxResponseListener> f69197i = new C1740b();

    /* renamed from: l */
    private final Object f69200l = new Object();

    /* renamed from: com.salesforce.marketingcloud.messages.inbox.c$a */
    public class a extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ String f69203b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Object[] objArr, String str2) {
            super(str, objArr);
            this.f69203b = str2;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            C20242c.this.f69192d.m58984l().mo58839b(TextUtils.split(this.f69203b, ","));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.inbox.c$b */
    public class b implements MarketingCloudSdk.WhenReadyListener {

        /* renamed from: a */
        final /* synthetic */ EnumC20146a f69205a;

        public b(EnumC20146a enumC20146a) {
            this.f69205a = enumC20146a;
        }

        @Override // com.salesforce.marketingcloud.MarketingCloudSdk.WhenReadyListener
        public void ready(@NonNull MarketingCloudSdk marketingCloudSdk) {
            C20242c c20242c = C20242c.this;
            c20242c.f69194f.m58019a(this.f69205a.m57973a(c20242c.f69195g, c20242c.f69192d.mo58976c(), EnumC20146a.m57968b(C20242c.this.f69195g.applicationId(), C20242c.this.f69196h)));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.inbox.c$c */
    public class c extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ InterfaceC20333f f69207b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Object[] objArr, InterfaceC20333f interfaceC20333f) {
            super(str, objArr);
            this.f69207b = interfaceC20333f;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            this.f69207b.mo58844h();
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.inbox.c$d */
    public class d extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ InboxMessage f69208b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Object[] objArr, InboxMessage inboxMessage) {
            super(str, objArr);
            this.f69208b = inboxMessage;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            C20242c.this.f69192d.m58984l().mo58837a(this.f69208b, C20242c.this.f69192d.mo58975b());
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.inbox.c$e */
    public class e extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ String f69210b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Object[] objArr, String str2) {
            super(str, objArr);
            this.f69210b = str2;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            C20242c.this.setMessageRead(this.f69210b);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.inbox.c$f */
    public class f extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ String f69212b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Object[] objArr, String str2) {
            super(str, objArr);
            this.f69212b = str2;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            C20242c.this.f69192d.m58984l().mo58840c(this.f69212b);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.inbox.c$g */
    public class g extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ String f69214b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, Object[] objArr, String str2) {
            super(str, objArr);
            this.f69214b = str2;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            C20242c.this.f69192d.m58984l().mo58841d(this.f69214b);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.inbox.c$h */
    public class h extends AbstractRunnableC20158g {
        public h(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            C20242c.this.f69192d.m58984l().mo58846j();
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.inbox.c$i */
    public class i extends AbstractRunnableC20158g {
        public i(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            C20242c.this.f69192d.m58984l().mo58838b();
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.inbox.c$j */
    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C20242c.this.m58539b(false);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.inbox.c$k */
    public class k extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ List f69219b;

        /* renamed from: com.salesforce.marketingcloud.messages.inbox.c$k$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                k kVar = k.this;
                C20242c.this.m58535a(kVar.f69219b);
                C20242c.this.m58539b(true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, Object[] objArr, List list) {
            super(str, objArr);
            this.f69219b = list;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void mo57602a() {
            /*
                r9 = this;
                com.salesforce.marketingcloud.messages.inbox.c r0 = com.salesforce.marketingcloud.messages.inbox.C20242c.this
                com.salesforce.marketingcloud.storage.h r0 = r0.f69192d
                com.salesforce.marketingcloud.storage.f r0 = r0.m58984l()
                com.salesforce.marketingcloud.messages.inbox.c r1 = com.salesforce.marketingcloud.messages.inbox.C20242c.this
                com.salesforce.marketingcloud.storage.h r1 = r1.f69192d
                com.salesforce.marketingcloud.util.Crypto r1 = r1.mo58975b()
                java.util.ArrayList r2 = new java.util.ArrayList
                java.util.List r3 = r9.f69219b
                int r3 = r3.size()
                r2.<init>(r3)
                java.util.List r3 = r9.f69219b
                boolean r3 = r3.isEmpty()
                if (r3 != 0) goto L9e
                java.util.List r3 = r9.f69219b
                java.util.Iterator r3 = r3.iterator()
            L29:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L9e
                java.lang.Object r4 = r3.next()
                com.salesforce.marketingcloud.messages.inbox.InboxMessage r4 = (com.salesforce.marketingcloud.messages.inbox.InboxMessage) r4
                java.lang.String r5 = r4.m58519id()
                r2.add(r5)
                java.lang.String r5 = r4.m58519id()
                com.salesforce.marketingcloud.storage.f$b r5 = r0.mo58843f(r5)
                r6 = 1
                if (r5 == 0) goto L91
                java.lang.String r7 = r5.f69596b
                if (r7 != 0) goto L56
                boolean r7 = r5.f69599e
                com.salesforce.marketingcloud.internal.C20153b.m58052a(r4, r7)
                boolean r7 = r5.f69598d
                com.salesforce.marketingcloud.internal.C20153b.m58056c(r4, r7)
                goto L6e
            L56:
                java.lang.String r8 = com.salesforce.marketingcloud.internal.C20153b.m58051a(r4)
                boolean r7 = r7.equals(r8)
                if (r7 == 0) goto L6e
                boolean r7 = r5.f69599e
                com.salesforce.marketingcloud.internal.C20153b.m58052a(r4, r7)
                boolean r7 = r5.f69598d
                com.salesforce.marketingcloud.internal.C20153b.m58056c(r4, r7)
                java.util.Date r7 = r5.f69597c
                if (r7 != 0) goto L70
            L6e:
                r7 = r6
                goto L71
            L70:
                r7 = 0
            L71:
                boolean r8 = r5.f69600f
                com.salesforce.marketingcloud.internal.C20153b.m58054b(r4, r8)
                int r8 = com.salesforce.marketingcloud.internal.C20153b.m58055c(r4)
                if (r8 <= 0) goto L7f
                com.salesforce.marketingcloud.internal.C20153b.m58056c(r4, r6)
            L7f:
                boolean r8 = r5.f69599e
                if (r8 != 0) goto L8d
                boolean r5 = r5.f69598d
                if (r5 == 0) goto L90
                int r5 = com.salesforce.marketingcloud.internal.C20153b.m58055c(r4)
                if (r5 != 0) goto L90
            L8d:
                com.salesforce.marketingcloud.internal.C20153b.m58054b(r4, r6)
            L90:
                r6 = r7
            L91:
                r0.mo58837a(r4, r1)
                if (r6 == 0) goto L29
                com.salesforce.marketingcloud.messages.inbox.c r5 = com.salesforce.marketingcloud.messages.inbox.C20242c.this
                com.salesforce.marketingcloud.analytics.g r5 = r5.f69193e
                r5.mo57636a(r4)
                goto L29
            L9e:
                r0.mo58834a(r2)
                android.os.Handler r0 = new android.os.Handler
                android.os.Looper r1 = android.os.Looper.getMainLooper()
                r0.<init>(r1)
                com.salesforce.marketingcloud.messages.inbox.c$k$a r1 = new com.salesforce.marketingcloud.messages.inbox.c$k$a
                r1.<init>()
                r0.post(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.messages.inbox.C20242c.k.mo57602a():void");
        }
    }

    public C20242c(MarketingCloudConfig marketingCloudConfig, C20335h c20335h, String str, C20063b c20063b, C20148c c20148c, InterfaceC20084g interfaceC20084g, C20163l c20163l) {
        this.f69195g = marketingCloudConfig;
        this.f69192d = c20335h;
        this.f69196h = str;
        this.f69198j = c20063b;
        this.f69194f = c20148c;
        this.f69193e = interfaceC20084g;
        this.f69199k = c20163l;
    }

    /* renamed from: a */
    public void m58529a() {
        this.f69202n = false;
        m58541d();
    }

    /* renamed from: b */
    public void m58536b() {
        this.f69202n = true;
        m58528a(false);
    }

    /* renamed from: c */
    public JSONObject m58540c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C20310g.f69482e, this.f69192d.m58984l().mo58847n(this.f69192d.mo58975b()));
            return jSONObject;
        } catch (JSONException e14) {
            C20144g.m57928b(InboxMessageManager.TAG, e14, "Failed to create our component state JSONObject.", new Object[0]);
            return null;
        }
    }

    /* renamed from: d */
    public void m58541d() {
        List<InterfaceC20333f.b> listMo58845i = this.f69192d.m58984l().mo58845i();
        int size = listMo58845i.size();
        if (size > 0) {
            ArrayList arrayList = new ArrayList(size);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("deviceId", this.f69196h);
                String strM59071a = C20354j.m59071a(new Date());
                for (InterfaceC20333f.b bVar : listMo58845i) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("actionParameters", jSONObject);
                    jSONObject2.put("messageId", bVar.f69595a);
                    jSONObject2.put("actionDate", strM59071a);
                    jSONObject2.put("action", bVar.f69599e ? "Deleted" : "Viewed");
                    jSONArray.put(jSONObject2);
                    arrayList.add(bVar.f69595a);
                }
                C20147b c20147bM57974a = EnumC20146a.f68698l.m57974a(this.f69195g, this.f69192d.mo58976c(), EnumC20146a.m57965a(this.f69195g.applicationId()), jSONArray.toString());
                c20147bM57974a.m57985a(TextUtils.join(",", arrayList));
                this.f69194f.m58019a(c20147bM57974a);
            } catch (JSONException e14) {
                C20144g.m57928b(InboxMessageManager.TAG, e14, "Failed to create Inbox status payload.  Status updates not sent to Marketing Cloud", new Object[0]);
            }
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void deleteMessage(InboxMessage inboxMessage) {
        if (inboxMessage == null) {
            C20144g.m57927b(InboxMessageManager.TAG, "InboxMessage was null and could not be updated.  Call to deleteMessage() ignored.", new Object[0]);
        } else {
            C20153b.m58052a(inboxMessage, true);
            deleteMessage(inboxMessage.m58519id());
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public int getDeletedMessageCount() {
        return this.f69192d.m58984l().mo58833a(InterfaceC20333f.a.DELETED);
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    @NonNull
    public List<InboxMessage> getDeletedMessages() {
        return this.f69192d.m58984l().mo58836a(this.f69192d.mo58975b(), InterfaceC20333f.a.DELETED);
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public int getMessageCount() {
        return this.f69192d.m58984l().mo58833a(InterfaceC20333f.a.NOT_DELETED);
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    @NonNull
    public List<InboxMessage> getMessages() {
        return this.f69192d.m58984l().mo58836a(this.f69192d.mo58975b(), InterfaceC20333f.a.NOT_DELETED);
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public int getReadMessageCount() {
        return this.f69192d.m58984l().mo58833a(InterfaceC20333f.a.READ);
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    @NonNull
    public List<InboxMessage> getReadMessages() {
        return this.f69192d.m58984l().mo58836a(this.f69192d.mo58975b(), InterfaceC20333f.a.READ);
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public int getUnreadMessageCount() {
        return this.f69192d.m58984l().mo58833a(InterfaceC20333f.a.UNREAD);
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    @NonNull
    public List<InboxMessage> getUnreadMessages() {
        return this.f69192d.m58984l().mo58836a(this.f69192d.mo58975b(), InterfaceC20333f.a.UNREAD);
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public boolean isInboxEnabled() {
        return true;
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void markAllMessagesDeleted() {
        this.f69199k.m58122b().execute(new i("delete_all", new Object[0]));
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void markAllMessagesRead() {
        this.f69199k.m58122b().execute(new h("mark_all_read", new Object[0]));
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void refreshInbox(InboxMessageManager.InboxRefreshListener inboxRefreshListener) {
        synchronized (this.f69200l) {
            if (this.f69201m == null) {
                this.f69201m = inboxRefreshListener;
                C20144g.m57934d(InboxMessageManager.TAG, "Refreshing inbox messages", new Object[0]);
                m58528a(true);
            } else {
                C20144g.m57934d(InboxMessageManager.TAG, "Refresh already in progress.", new Object[0]);
                try {
                    inboxRefreshListener.onRefreshComplete(false);
                } catch (Exception e14) {
                    C20144g.m57928b(InboxMessageManager.TAG, e14, "Error delivering Refresh Complete result to %s", inboxRefreshListener.getClass().getName());
                }
            }
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void registerInboxResponseListener(@NonNull InboxMessageManager.InboxResponseListener inboxResponseListener) {
        if (inboxResponseListener != null) {
            synchronized (this.f69197i) {
                this.f69197i.add(inboxResponseListener);
            }
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void setMessageRead(InboxMessage inboxMessage) {
        if (inboxMessage == null) {
            C20144g.m57927b(InboxMessageManager.TAG, "InboxMessage was null and could not be updated.  Call to setMessageRead() ignored.", new Object[0]);
        } else {
            C20153b.m58056c(inboxMessage, true);
            setMessageRead(inboxMessage.m58519id());
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void unregisterInboxResponseListener(@NonNull InboxMessageManager.InboxResponseListener inboxResponseListener) {
        synchronized (this.f69197i) {
            this.f69197i.remove(inboxResponseListener);
        }
    }

    /* renamed from: a */
    private void m58528a(boolean z14) {
        MarketingCloudSdk.requestSdk(new b(z14 ? EnumC20146a.f68697k : EnumC20146a.f68696j));
    }

    /* renamed from: b */
    public void m58539b(boolean z14) {
        synchronized (this.f69200l) {
            InboxMessageManager.InboxRefreshListener inboxRefreshListener = this.f69201m;
            if (inboxRefreshListener != null) {
                try {
                    inboxRefreshListener.onRefreshComplete(z14);
                } catch (Exception e14) {
                    C20144g.m57928b(InboxMessageManager.TAG, e14, "InboxRefreshListener threw an exception", new Object[0]);
                }
                this.f69201m = null;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void deleteMessage(@NonNull String str) {
        this.f69199k.m58122b().execute(new f("inbox_delete", new Object[0], str));
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void setMessageRead(@NonNull String str) {
        this.f69199k.m58122b().execute(new g("mark_read", new Object[0], str));
    }

    /* renamed from: a */
    public void m58533a(InboxMessage inboxMessage) {
        this.f69199k.m58122b().execute(new d("inbox_push_received", new Object[0], inboxMessage));
        if (this.f69202n) {
            m58528a(false);
        }
    }

    /* renamed from: b */
    public void m58538b(@NonNull List<InboxMessage> list) {
        this.f69199k.m58122b().execute(new k("inbox_updated", new Object[0], list));
    }

    /* renamed from: a */
    public void m58534a(@NonNull NotificationMessage notificationMessage) {
        if (this.f69195g.markMessageReadOnInboxNotificationOpen()) {
            this.f69199k.m58122b().execute(new e("inbox_notification_opened", new Object[0], notificationMessage.m58570id()));
        }
    }

    /* renamed from: b */
    public void m58537b(int i14, String str) {
        C20144g.m57931c(InboxMessageManager.TAG, "Request failed: %d - %s", Integer.valueOf(i14), str);
        this.f69198j.m57584b(AbstractC20062a.a.f68198f);
    }

    /* renamed from: a */
    public void m58535a(List<InboxMessage> list) {
        synchronized (this.f69197i) {
            if (!this.f69197i.isEmpty()) {
                for (InboxMessageManager.InboxResponseListener inboxResponseListener : this.f69197i) {
                    if (inboxResponseListener != null) {
                        try {
                            inboxResponseListener.onInboxMessagesChanged(list);
                        } catch (Exception e14) {
                            C20144g.m57928b(InboxMessageManager.TAG, e14, "%s threw an exception while processing the inbox messages response", inboxResponseListener.getClass().getName());
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m58530a(int i14, String str) {
        C20144g.m57931c(InboxMessageManager.TAG, "Request failed: %d - %s", Integer.valueOf(i14), str);
        new Handler(Looper.getMainLooper()).post(new j());
    }

    /* renamed from: a */
    public void m58531a(C20147b c20147b) {
        if (c20147b.m58000q() != null) {
            this.f69198j.m57585c(AbstractC20062a.a.f68198f);
            this.f69199k.m58122b().execute(new a("inbox_status_updated", new Object[0], c20147b.m58000q()));
        }
    }

    /* renamed from: a */
    public void m58532a(C20149d c20149d) {
        int length;
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(c20149d.m58022a()).optJSONArray(C20312i.f69494e);
            List<InboxMessage> arrayList = Collections.EMPTY_LIST;
            if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
                arrayList = new ArrayList<>(length);
                for (int i14 = 0; i14 < length; i14++) {
                    try {
                        arrayList.add(new InboxMessage(jSONArrayOptJSONArray.getJSONObject(i14)));
                    } catch (Exception e14) {
                        C20144g.m57928b(InboxMessageManager.TAG, e14, "Failed to parse inbox message", new Object[0]);
                    }
                }
            }
            m58538b(arrayList);
        } catch (Exception e15) {
            C20144g.m57928b(InboxMessageManager.TAG, e15, "Failed to parse inbox messages response", new Object[0]);
            m58530a(-1, "Failed to parse response");
        }
    }

    /* renamed from: a */
    public static void m58527a(C20335h c20335h, C20063b c20063b, C20163l c20163l, boolean z14) {
        c20063b.m57587d(AbstractC20062a.a.f68198f);
        if (z14) {
            c20163l.m58122b().execute(new c("inbox_shutdown", new Object[0], c20335h.m58984l()));
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void disableInbox() {
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void enableInbox() {
    }
}
