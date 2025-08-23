package com.salesforce.marketingcloud.messages.inbox;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20109b;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.InterfaceC20120e;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.alarms.AbstractC20062a;
import com.salesforce.marketingcloud.alarms.C20063b;
import com.salesforce.marketingcloud.analytics.InterfaceC20084g;
import com.salesforce.marketingcloud.behaviors.C20112c;
import com.salesforce.marketingcloud.behaviors.EnumC20110a;
import com.salesforce.marketingcloud.behaviors.InterfaceC20111b;
import com.salesforce.marketingcloud.http.C20147b;
import com.salesforce.marketingcloud.http.C20148c;
import com.salesforce.marketingcloud.http.C20149d;
import com.salesforce.marketingcloud.http.EnumC20146a;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.messages.inbox.InboxMessageManager;
import com.salesforce.marketingcloud.notifications.C20250a;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.toggles.EnumC20342a;
import com.salesforce.marketingcloud.util.C20351g;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.messages.inbox.a */
/* loaded from: classes11.dex */
public class C20240a implements InterfaceC20120e, InboxMessageManager, InterfaceC20111b, C20148c.c, C20063b.b {

    /* renamed from: n */
    private static final String f69176n = "InboxMessagingEnabled";

    /* renamed from: o */
    private static final String f69177o = "8";

    /* renamed from: p */
    private static final Object f69178p = new Object();

    /* renamed from: d */
    private final MarketingCloudConfig f69179d;

    /* renamed from: e */
    private final C20335h f69180e;

    /* renamed from: f */
    private final String f69181f;

    /* renamed from: g */
    private final C20112c f69182g;

    /* renamed from: h */
    private final C20063b f69183h;

    /* renamed from: i */
    private final C20148c f69184i;

    /* renamed from: j */
    private final InterfaceC20084g f69185j;

    /* renamed from: k */
    private C20242c f69186k;

    /* renamed from: l */
    private C20163l f69187l;

    /* renamed from: m */
    private EnumC20342a f69188m;

    /* renamed from: com.salesforce.marketingcloud.messages.inbox.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f69189a;

        /* renamed from: b */
        static final /* synthetic */ int[] f69190b;

        /* renamed from: c */
        static final /* synthetic */ int[] f69191c;

        static {
            int[] iArr = new int[AbstractC20062a.a.values().length];
            f69191c = iArr;
            try {
                iArr[AbstractC20062a.a.f68198f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            int[] iArr2 = new int[EnumC20146a.values().length];
            f69190b = iArr2;
            try {
                iArr2[EnumC20146a.f68696j.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69190b[EnumC20146a.f68697k.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f69190b[EnumC20146a.f68698l.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr3 = new int[EnumC20110a.values().length];
            f69189a = iArr3;
            try {
                iArr3[EnumC20110a.BEHAVIOR_APP_FOREGROUNDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f69189a[EnumC20110a.BEHAVIOR_APP_BACKGROUNDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f69189a[EnumC20110a.BEHAVIOR_SDK_PUSH_RECEIVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f69189a[EnumC20110a.BEHAVIOR_SDK_NOTIFICATION_OPENED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public C20240a(MarketingCloudConfig marketingCloudConfig, C20335h c20335h, String str, C20112c c20112c, C20063b c20063b, C20148c c20148c, C20163l c20163l, InterfaceC20084g interfaceC20084g) {
        this.f69179d = (MarketingCloudConfig) C20351g.m59061a(marketingCloudConfig, "MarketingCloudConfig is null.");
        this.f69180e = (C20335h) C20351g.m59061a(c20335h, "Storage is null.");
        this.f69181f = (String) C20351g.m59060a(str, "You must provide the Device ID.");
        this.f69182g = (C20112c) C20351g.m59061a(c20112c, "BehaviorManager is null.");
        this.f69183h = (C20063b) C20351g.m59061a(c20063b, "AlarmScheduler is null.");
        this.f69184i = (C20148c) C20351g.m59061a(c20148c, "RequestManager is null.");
        this.f69185j = (InterfaceC20084g) C20351g.m59061a(interfaceC20084g, "InboxAnalyticEventListener is null.");
        this.f69187l = c20163l;
    }

    /* renamed from: a */
    private void m58521a() {
        this.f69186k = new C20242c(this.f69179d, this.f69180e, this.f69181f, this.f69183h, this.f69184i, this.f69185j, this.f69187l);
        this.f69184i.m58018a(EnumC20146a.f68696j, this);
        this.f69184i.m58018a(EnumC20146a.f68697k, this);
        this.f69184i.m58018a(EnumC20146a.f68698l, this);
        this.f69183h.m57580a(this, AbstractC20062a.a.f68198f);
        this.f69182g.m57756a(this, EnumSet.of(EnumC20110a.BEHAVIOR_APP_FOREGROUNDED, EnumC20110a.BEHAVIOR_SDK_PUSH_RECEIVED, EnumC20110a.BEHAVIOR_APP_BACKGROUNDED, EnumC20110a.BEHAVIOR_SDK_NOTIFICATION_OPENED));
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NonNull
    public final String componentName() {
        return "InboxMessageManager";
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public JSONObject componentState() throws JSONException {
        try {
            C20242c c20242c = this.f69186k;
            JSONObject jSONObjectM58540c = c20242c != null ? c20242c.m58540c() : new JSONObject();
            jSONObjectM58540c.put("inboxEnabled", isInboxEnabled());
            return jSONObjectM58540c;
        } catch (JSONException e14) {
            throw new RuntimeException(e14);
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20120e
    public void controlChannelInit(int i14) {
        if (!C20109b.m57744a(i14, 128)) {
            if (this.f69186k == null && isInboxEnabled()) {
                m58521a();
                return;
            }
            return;
        }
        this.f69186k = null;
        C20242c.m58527a(this.f69180e, this.f69183h, this.f69187l, C20109b.m57747c(i14, 128));
        this.f69182g.m57755a(this);
        this.f69183h.m57588e(AbstractC20062a.a.f68198f);
        this.f69184i.m58017a(EnumC20146a.f68696j);
        this.f69184i.m58017a(EnumC20146a.f68697k);
        this.f69184i.m58017a(EnumC20146a.f68698l);
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void deleteMessage(@NonNull InboxMessage inboxMessage) {
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            c20242c.deleteMessage(inboxMessage);
        } else {
            C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to deleteMessage() was ignored.", new Object[0]);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void disableInbox() {
        synchronized (f69178p) {
            EnumC20342a enumC20342a = EnumC20342a.f69626c;
            this.f69188m = enumC20342a;
            this.f69180e.mo58978e().edit().putString(f69176n, this.f69188m.name()).apply();
            C20144g.m57923a(InboxMessageManager.TAG, "Inbox runtime toggle set to " + enumC20342a.name(), new Object[0]);
            this.f69186k = null;
            tearDown(false);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void enableInbox() {
        synchronized (f69178p) {
            try {
                if (!C20109b.m57744a(C20109b.m57742a(this.f69180e.m58982j()), 128)) {
                    String str = InboxMessageManager.TAG;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Inbox runtime toggle set to ");
                    EnumC20342a enumC20342a = EnumC20342a.f69625b;
                    sb4.append(enumC20342a.name());
                    C20144g.m57923a(str, sb4.toString(), new Object[0]);
                    this.f69188m = enumC20342a;
                    this.f69180e.mo58978e().edit().putString(f69176n, this.f69188m.name()).apply();
                    m58521a();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public int getDeletedMessageCount() {
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            return c20242c.getDeletedMessageCount();
        }
        C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to getDeletedMessageCount() was ignored.", new Object[0]);
        return 0;
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    @NonNull
    public List<InboxMessage> getDeletedMessages() {
        List<InboxMessage> list = Collections.EMPTY_LIST;
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            return c20242c.getDeletedMessages();
        }
        C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to getDeletedMessages() was ignored.", new Object[0]);
        return list;
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public int getMessageCount() {
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            return c20242c.getMessageCount();
        }
        C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to getMessageCount() was ignored.", new Object[0]);
        return 0;
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    @NonNull
    public List<InboxMessage> getMessages() {
        List<InboxMessage> list = Collections.EMPTY_LIST;
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            return c20242c.getMessages();
        }
        C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to getMessages() was ignored.", new Object[0]);
        return list;
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public int getReadMessageCount() {
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            return c20242c.getReadMessageCount();
        }
        C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to getReadMessageCount() was ignored.", new Object[0]);
        return 0;
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    @NonNull
    public List<InboxMessage> getReadMessages() {
        List<InboxMessage> list = Collections.EMPTY_LIST;
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            return c20242c.getReadMessages();
        }
        C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to getReadMessages() was ignored.", new Object[0]);
        return list;
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public int getUnreadMessageCount() {
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            return c20242c.getUnreadMessageCount();
        }
        C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to getUnreadMessageCount() was ignored.", new Object[0]);
        return 0;
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    @NonNull
    public List<InboxMessage> getUnreadMessages() {
        List<InboxMessage> list = Collections.EMPTY_LIST;
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            return c20242c.getUnreadMessages();
        }
        C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to getUnreadMessages() was ignored.", new Object[0]);
        return list;
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20120e
    public void init(@NonNull InitializationStatus.C20051a c20051a, int i14) {
        if (m58522a(i14)) {
            m58521a();
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public boolean isInboxEnabled() {
        return m58522a(C20109b.m57742a(this.f69180e.m58982j()));
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void markAllMessagesDeleted() {
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            c20242c.markAllMessagesDeleted();
        } else {
            C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to markAllMessagesDeleted() was ignored.", new Object[0]);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void markAllMessagesRead() {
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            c20242c.markAllMessagesRead();
        } else {
            C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to markAllMessagesRead() was ignored.", new Object[0]);
        }
    }

    @Override // com.salesforce.marketingcloud.behaviors.InterfaceC20111b
    public void onBehavior(@NonNull EnumC20110a enumC20110a, @NonNull Bundle bundle) {
        NotificationMessage notificationMessage;
        if (this.f69186k != null) {
            int i14 = a.f69189a[enumC20110a.ordinal()];
            if (i14 == 1) {
                this.f69186k.m58536b();
                return;
            }
            if (i14 == 2) {
                this.f69186k.m58529a();
                return;
            }
            if (i14 != 3) {
                if (i14 == 4 && (notificationMessage = (NotificationMessage) bundle.get(C20250a.f69276p)) != null) {
                    this.f69186k.m58534a(notificationMessage);
                    return;
                }
                return;
            }
            if (m58523a(bundle)) {
                try {
                    this.f69186k.m58533a(new InboxMessage(bundle));
                } catch (Exception e14) {
                    C20144g.m57928b(InboxMessageManager.TAG, e14, "Failed to seed inbox_messages table with message: %s.", bundle.getString(NotificationMessage.NOTIF_KEY_ID));
                }
            }
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void refreshInbox(InboxMessageManager.InboxRefreshListener inboxRefreshListener) {
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            c20242c.refreshInbox(inboxRefreshListener);
            return;
        }
        C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to refreshInbox() was ignored.", new Object[0]);
        if (inboxRefreshListener != null) {
            try {
                inboxRefreshListener.onRefreshComplete(false);
            } catch (Exception unused) {
                C20144g.m57927b(InboxMessageManager.TAG, "InboxRefreshListener threw an exception.", new Object[0]);
            }
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void registerInboxResponseListener(@NonNull InboxMessageManager.InboxResponseListener inboxResponseListener) {
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            c20242c.registerInboxResponseListener(inboxResponseListener);
        } else {
            C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to registerInboxResponseListener() was ignored.", new Object[0]);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void setMessageRead(@NonNull InboxMessage inboxMessage) {
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            c20242c.setMessageRead(inboxMessage);
        } else {
            C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to setMessageRead() was ignored.", new Object[0]);
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public void tearDown(boolean z14) {
        C20063b c20063b = this.f69183h;
        if (c20063b != null) {
            c20063b.m57588e(AbstractC20062a.a.f68198f);
        }
        C20112c c20112c = this.f69182g;
        if (c20112c != null) {
            c20112c.m57755a(this);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void unregisterInboxResponseListener(@NonNull InboxMessageManager.InboxResponseListener inboxResponseListener) {
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            c20242c.unregisterInboxResponseListener(inboxResponseListener);
        } else {
            C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to unregisterInboxResponseListener() was ignored.", new Object[0]);
        }
    }

    public C20240a(C20242c c20242c) {
        this.f69179d = null;
        this.f69180e = null;
        this.f69181f = null;
        this.f69182g = null;
        this.f69183h = null;
        this.f69184i = null;
        this.f69185j = null;
        this.f69186k = c20242c;
    }

    /* renamed from: a */
    private EnumC20342a m58520a(EnumC20342a enumC20342a) {
        if (enumC20342a != null) {
            return enumC20342a;
        }
        String string = this.f69180e.mo58978e().getString(f69176n, null);
        return string == null ? EnumC20342a.f69624a : EnumC20342a.valueOf(string);
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void deleteMessage(@NonNull String str) {
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            c20242c.deleteMessage(str);
        } else {
            C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to deleteMessage() was ignored.", new Object[0]);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.inbox.InboxMessageManager
    public void setMessageRead(@NonNull String str) {
        C20242c c20242c = this.f69186k;
        if (c20242c != null) {
            c20242c.setMessageRead(str);
        } else {
            C20144g.m57937e(InboxMessageManager.TAG, "Inbox messaging is disabled.  Call to setMessageRead() was ignored.", new Object[0]);
        }
    }

    /* renamed from: a */
    private boolean m58522a(int i14) {
        if (C20109b.m57744a(i14, 128)) {
            return false;
        }
        if (this.f69188m == null) {
            this.f69188m = m58520a((EnumC20342a) null);
        }
        EnumC20342a enumC20342a = this.f69188m;
        if (enumC20342a != EnumC20342a.f69625b) {
            return enumC20342a == EnumC20342a.f69624a && this.f69179d.inboxEnabled();
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m58523a(@NonNull Bundle bundle) {
        return f69177o.equals(bundle.getString(NotificationMessage.NOTIF_KEY_MESSAGE_TYPE));
    }

    /* renamed from: a */
    public static boolean m58524a(@NonNull Map<String, String> map) {
        return f69177o.equals(map.get(NotificationMessage.NOTIF_KEY_MESSAGE_TYPE));
    }

    @Override // com.salesforce.marketingcloud.alarms.C20063b.b
    /* renamed from: a */
    public void mo57589a(@NonNull AbstractC20062a.a aVar) {
        if (this.f69186k == null || a.f69191c[aVar.ordinal()] != 1) {
            return;
        }
        this.f69186k.m58541d();
    }

    @Override // com.salesforce.marketingcloud.http.C20148c.c
    /* renamed from: a */
    public void mo57652a(C20147b c20147b, C20149d c20149d) {
        if (this.f69186k != null) {
            int i14 = a.f69190b[c20147b.m57999p().ordinal()];
            if (i14 == 1 || i14 == 2) {
                boolean zM58028g = c20149d.m58028g();
                C20242c c20242c = this.f69186k;
                if (zM58028g) {
                    c20242c.m58532a(c20149d);
                    return;
                } else {
                    c20242c.m58530a(c20149d.m58023b(), c20149d.m58026e());
                    return;
                }
            }
            if (i14 != 3) {
                return;
            }
            boolean zM58028g2 = c20149d.m58028g();
            C20242c c20242c2 = this.f69186k;
            if (zM58028g2) {
                c20242c2.m58531a(c20147b);
            } else {
                c20242c2.m58537b(c20149d.m58023b(), c20149d.m58026e());
            }
        }
    }
}
