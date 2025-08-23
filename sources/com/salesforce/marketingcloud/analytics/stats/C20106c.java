package com.salesforce.marketingcloud.analytics.stats;

import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.alarms.AbstractC20062a;
import com.salesforce.marketingcloud.alarms.C20063b;
import com.salesforce.marketingcloud.analytics.AbstractC20086i;
import com.salesforce.marketingcloud.analytics.C20076c;
import com.salesforce.marketingcloud.analytics.C20078e;
import com.salesforce.marketingcloud.analytics.InterfaceC20089l;
import com.salesforce.marketingcloud.config.C20116a;
import com.salesforce.marketingcloud.config.C20117b;
import com.salesforce.marketingcloud.http.C20147b;
import com.salesforce.marketingcloud.http.C20148c;
import com.salesforce.marketingcloud.http.C20149d;
import com.salesforce.marketingcloud.http.EnumC20146a;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.internal.C20152a;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;
import com.salesforce.marketingcloud.sfmcsdk.components.events.Event;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.storage.InterfaceC20302c;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.analytics.stats.c */
/* loaded from: classes11.dex */
public class C20106c extends AbstractC20086i implements C20148c.c, C20063b.b {

    /* renamed from: k */
    static final String f68391k = C20144g.m57918a("DeviceStats");

    /* renamed from: l */
    private static final int f68392l = 1000;

    /* renamed from: m */
    private static final int f68393m = 1;

    /* renamed from: d */
    final String f68394d;

    /* renamed from: e */
    final C20335h f68395e;

    /* renamed from: f */
    final C20148c f68396f;

    /* renamed from: g */
    final MarketingCloudConfig f68397g;

    /* renamed from: h */
    final C20063b f68398h;

    /* renamed from: i */
    protected final C20163l f68399i;

    /* renamed from: j */
    public final boolean f68400j;

    /* renamed from: com.salesforce.marketingcloud.analytics.stats.c$a */
    public class a extends AbstractRunnableC20158g {
        public a(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            InterfaceC20302c interfaceC20302cM58981i = C20106c.this.f68395e.m58981i();
            Crypto cryptoMo58975b = C20106c.this.f68395e.mo58975b();
            List<C20105b> listMo58745j = interfaceC20302cM58981i.mo58745j(cryptoMo58975b);
            if (!listMo58745j.isEmpty()) {
                Date date = new Date();
                for (C20105b c20105b : listMo58745j) {
                    try {
                        c20105b.m57706a(date);
                        interfaceC20302cM58981i.mo58741a(c20105b, cryptoMo58975b);
                    } catch (Exception e14) {
                        C20144g.m57928b(C20106c.f68391k, e14, "Unable to update sync event analytic [%s]", Integer.valueOf(c20105b.m57710d()));
                    }
                }
            }
            C20144g.m57931c(C20106c.f68391k, "Handling app close and sending stats.", new Object[0]);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.stats.c$b */
    public class b extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ InAppMessage f68402b;

        /* renamed from: c */
        final /* synthetic */ JSONObject f68403c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Object[] objArr, InAppMessage inAppMessage, JSONObject jSONObject) {
            super(str, objArr);
            this.f68402b = inAppMessage;
            this.f68403c = jSONObject;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            if (C20116a.m57787e() == null || C20116a.m57787e().m57795h()) {
                C20144g.m57931c(C20106c.f68391k, "InAppMessage throttled event stat for message id %s", this.f68402b.m58415id());
                Date date = new Date();
                try {
                    C20106c.this.f68399i.m58122b().execute(new C20104a(C20106c.this.f68395e.m58981i(), C20106c.this.f68395e.mo58975b(), C20105b.m57704a(106, date, C20107d.m57721a(C20106c.this.f68397g.applicationId(), C20106c.this.f68394d, date, this.f68402b.m58415id(), C20152a.m58046a(this.f68402b), this.f68403c), true)));
                } catch (JSONException e14) {
                    C20144g.m57928b(C20106c.f68391k, e14, "Failed to record iam throttled event stat.", new Object[0]);
                }
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.stats.c$c */
    public class c extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ JSONObject f68405b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Object[] objArr, JSONObject jSONObject) {
            super(str, objArr);
            this.f68405b = jSONObject;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            if (C20116a.m57787e() == null || C20116a.m57787e().m57795h()) {
                try {
                    Date date = new Date();
                    C20106c.this.f68399i.m58122b().execute(new C20104a(C20106c.this.f68395e.m58981i(), C20106c.this.f68395e.mo58975b(), C20105b.m57704a(106, date, C20107d.m57721a(C20106c.this.f68397g.applicationId(), C20106c.this.f68394d, date, (String) null, (String) null, this.f68405b), true)));
                } catch (Exception e14) {
                    C20144g.m57928b(C20106c.f68391k, e14, "Failed to record syncGateTimeOut Event stat.", new Object[0]);
                }
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.stats.c$d */
    public class d extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ JSONObject f68407b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Object[] objArr, JSONObject jSONObject) {
            super(str, objArr);
            this.f68407b = jSONObject;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            if (C20116a.m57787e() == null || C20116a.m57787e().m57795h()) {
                try {
                    Date date = new Date();
                    C20106c.this.f68399i.m58122b().execute(new C20104a(C20106c.this.f68395e.m58981i(), C20106c.this.f68395e.mo58975b(), C20105b.m57704a(106, date, C20107d.m57721a(C20106c.this.f68397g.applicationId(), C20106c.this.f68394d, date, (String) null, (String) null, this.f68407b), true)));
                } catch (JSONException e14) {
                    C20144g.m57928b(C20106c.f68391k, e14, "Failed to record onInvalidConfig Event stat.", new Object[0]);
                }
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.stats.c$e */
    public class e extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ JSONObject f68409b;

        /* renamed from: c */
        final /* synthetic */ InterfaceC20089l.a f68410c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Object[] objArr, JSONObject jSONObject, InterfaceC20089l.a aVar) {
            super(str, objArr);
            this.f68409b = jSONObject;
            this.f68410c = aVar;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            try {
                if (C20116a.m57787e() == null || C20116a.m57787e().m57799l()) {
                    Date date = new Date();
                    C20106c.this.f68399i.m58122b().execute(new C20104a(C20106c.this.f68395e.m58981i(), C20106c.this.f68395e.mo58975b(), C20105b.m57704a(107, date, C20107d.m57723a(C20106c.this.f68397g.applicationId(), C20106c.this.f68394d, date, this.f68409b), true)));
                }
            } catch (Exception e14) {
                C20144g.m57928b(C20106c.f68391k, e14, "Failed to record onTelemetryEvent stat. %s", this.f68410c.name());
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.stats.c$f */
    public class f extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ Event[] f68412b;

        /* renamed from: c */
        final /* synthetic */ Date f68413c;

        /* renamed from: d */
        final /* synthetic */ C20078e f68414d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Object[] objArr, Event[] eventArr, Date date, C20078e c20078e) {
            super(str, objArr);
            this.f68412b = eventArr;
            this.f68413c = date;
            this.f68414d = c20078e;
        }

        /* JADX WARN: Removed duplicated region for block: B:42:0x0089 A[Catch: Exception -> 0x0048, PHI: r5 r6 r7 r8
  0x0089: PHI (r5v6 java.lang.Boolean) = 
  (r5v4 java.lang.Boolean)
  (r5v2 java.lang.Boolean)
  (r5v2 java.lang.Boolean)
  (r5v2 java.lang.Boolean)
  (r5v2 java.lang.Boolean)
 binds: [B:40:0x0085, B:35:0x0073, B:30:0x0061, B:25:0x004f, B:19:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0089: PHI (r6v3 java.lang.Boolean) = 
  (r6v1 java.lang.Boolean)
  (r6v4 java.lang.Boolean)
  (r6v1 java.lang.Boolean)
  (r6v1 java.lang.Boolean)
  (r6v1 java.lang.Boolean)
 binds: [B:40:0x0085, B:35:0x0073, B:30:0x0061, B:25:0x004f, B:19:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0089: PHI (r7v3 java.lang.Boolean) = 
  (r7v1 java.lang.Boolean)
  (r7v1 java.lang.Boolean)
  (r7v4 java.lang.Boolean)
  (r7v1 java.lang.Boolean)
  (r7v1 java.lang.Boolean)
 binds: [B:40:0x0085, B:35:0x0073, B:30:0x0061, B:25:0x004f, B:19:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0089: PHI (r8v3 java.lang.Boolean) = 
  (r8v1 java.lang.Boolean)
  (r8v1 java.lang.Boolean)
  (r8v1 java.lang.Boolean)
  (r8v4 java.lang.Boolean)
  (r8v1 java.lang.Boolean)
 binds: [B:40:0x0085, B:35:0x0073, B:30:0x0061, B:25:0x004f, B:19:0x003c] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {Exception -> 0x0048, blocks: (B:8:0x0018, B:11:0x0024, B:42:0x0089, B:21:0x003f, B:24:0x004b, B:28:0x0055, B:29:0x005d, B:33:0x0067, B:34:0x006f, B:38:0x0079, B:39:0x0081), top: B:47:0x0018 }] */
        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void mo57602a() {
            /*
                Method dump skipped, instructions count: 276
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.analytics.stats.C20106c.f.mo57602a():void");
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.stats.c$g */
    public class g extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ EnumC20146a f68416b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, Object[] objArr, EnumC20146a enumC20146a) {
            super(str, objArr);
            this.f68416b = enumC20146a;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() throws JSONException {
            EnumC20146a enumC20146a = this.f68416b;
            EnumC20146a enumC20146a2 = EnumC20146a.f68704r;
            if (enumC20146a == enumC20146a2 && !EnumC20146a.m57963a(C20106c.this.f68395e)) {
                C20106c.this.f68398h.m57587d(AbstractC20062a.a.f68202j);
                return;
            }
            EnumC20146a enumC20146a3 = this.f68416b;
            EnumC20146a enumC20146a4 = EnumC20146a.f68703q;
            List<C20105b> listMo58746k = enumC20146a3 == enumC20146a4 ? C20106c.this.f68395e.m58981i().mo58746k(C20106c.this.f68395e.mo58975b()) : C20106c.this.f68395e.m58981i().mo58747p(C20106c.this.f68395e.mo58975b());
            if (listMo58746k.isEmpty()) {
                EnumC20146a enumC20146a5 = this.f68416b;
                if (enumC20146a5 == enumC20146a4) {
                    C20106c.this.f68398h.m57587d(AbstractC20062a.a.f68201i);
                    return;
                } else {
                    if (enumC20146a5 == enumC20146a2) {
                        C20106c.this.f68398h.m57587d(AbstractC20062a.a.f68202j);
                        return;
                    }
                    return;
                }
            }
            C20144g.m57931c(C20106c.f68391k, "Preparing payload for device statistics.", new Object[0]);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("applicationId", C20106c.this.f68397g.applicationId());
                jSONObject.put("deviceId", C20106c.this.f68394d);
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject2 = new JSONObject();
                jSONArray.put(jSONObject2);
                jSONObject.put("nodes", jSONArray);
                jSONObject2.put("version", 1);
                jSONObject2.put("name", "event");
                Integer numM57820e = 1000;
                String strM57821f = null;
                if (this.f68416b == enumC20146a2) {
                    C20117b c20117bM57789a = C20116a.m57787e() != null ? C20116a.m57787e().m57789a(C20106c.this.f68395e, C20117b.b.f68573a.name()) : null;
                    if (c20117bM57789a != null) {
                        strM57821f = c20117bM57789a.m57821f();
                        if (c20117bM57789a.m57820e() != null) {
                            numM57820e = c20117bM57789a.m57820e();
                        }
                    }
                }
                for (Map.Entry<String, JSONArray> entry : C20106c.this.m57713a(listMo58746k, numM57820e.intValue()).entrySet()) {
                    jSONObject2.put("items", entry.getValue());
                    EnumC20146a enumC20146a6 = this.f68416b;
                    C20106c c20106c = C20106c.this;
                    C20147b c20147bM57972a = enumC20146a6.m57972a(c20106c.f68397g, c20106c.f68395e.mo58976c(), jSONObject.toString(), strM57821f);
                    c20147bM57972a.m57985a(entry.getKey());
                    C20106c.this.f68396f.m58019a(c20147bM57972a);
                }
            } catch (Exception e14) {
                C20144g.m57928b(C20106c.f68391k, e14, "Failed to start sync events request.", new Object[0]);
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.stats.c$h */
    public static /* synthetic */ class h {

        /* renamed from: a */
        static final /* synthetic */ int[] f68418a;

        static {
            int[] iArr = new int[Event.Category.values().length];
            f68418a = iArr;
            try {
                iArr[Event.Category.APPLICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68418a[Event.Category.ENGAGEMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f68418a[Event.Category.IDENTITY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f68418a[Event.Category.SYSTEM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C20106c(@NonNull MarketingCloudConfig marketingCloudConfig, @NonNull String str, boolean z14, @NonNull C20335h c20335h, @NonNull C20148c c20148c, @NonNull C20063b c20063b, @NonNull C20163l c20163l) {
        this.f68397g = marketingCloudConfig;
        this.f68394d = str;
        this.f68400j = z14;
        this.f68395e = c20335h;
        this.f68396f = c20148c;
        this.f68398h = c20063b;
        this.f68399i = c20163l;
        c20148c.m58018a(EnumC20146a.f68703q, this);
        c20148c.m58018a(EnumC20146a.f68704r, this);
        c20063b.m57580a(this, AbstractC20062a.a.f68201i, AbstractC20062a.a.f68202j);
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i
    /* renamed from: a */
    public void mo57644a(long j14) {
        this.f68399i.m58122b().execute(new a("stats_app_close", new Object[0]));
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20083f
    /* renamed from: b */
    public void mo57658b(@NonNull InAppMessage inAppMessage) {
        if (!this.f68400j) {
            C20144g.m57923a(f68391k, "Track user is false.  Ignoring onInAppMessageDownloaded event.", new Object[0]);
            return;
        }
        try {
            C20144g.m57931c(f68391k, "Creating download event stat for message id %s", inAppMessage.m58415id());
            Date date = new Date();
            this.f68399i.m58122b().execute(new C20104a(this.f68395e.m58981i(), this.f68395e.mo58975b(), C20105b.m57704a(101, date, C20107d.m57727b(this.f68397g.applicationId(), this.f68394d, date, inAppMessage.m58415id(), C20152a.m58046a(inAppMessage)), true)));
        } catch (Exception e14) {
            C20144g.m57928b(f68391k, e14, "Failed to record analytic event for In App Message Downloaded", new Object[0]);
        }
    }

    @Override // com.salesforce.marketingcloud.alarms.C20063b.b
    /* renamed from: a */
    public void mo57589a(@NonNull AbstractC20062a.a aVar) {
        if (aVar == AbstractC20062a.a.f68201i) {
            C20144g.m57931c(f68391k, "Handling alarm to send stats", new Object[0]);
        } else if (aVar != AbstractC20062a.a.f68202j) {
            return;
        } else {
            C20144g.m57931c(f68391k, "Handling alarm to send stats", new Object[0]);
        }
        m57714a();
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20090m
    /* renamed from: b */
    public void mo57669b(@NonNull JSONObject jSONObject) {
        try {
            this.f68399i.m58122b().execute(new c("onSyncGateTimedOutEvent", new Object[0], jSONObject));
        } catch (Exception e14) {
            C20144g.m57928b(f68391k, e14, "Failed to track syncGateTimeOut Event stat.", new Object[0]);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20091n
    /* renamed from: a */
    public void mo57664a(@NonNull C20078e c20078e, @NonNull Event... eventArr) {
        try {
            this.f68399i.m58122b().execute(new f("track_events", new Object[0], eventArr, new Date(), c20078e));
        } catch (Exception e14) {
            C20144g.m57928b(f68391k, e14, "Failed to record iam displayed event stat.", new Object[0]);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20083f
    /* renamed from: a */
    public void mo57654a(@NonNull InAppMessage inAppMessage) {
        try {
            C20144g.m57931c(f68391k, "InAppMessage displayed event stat for message id %s", inAppMessage.m58415id());
            Date date = new Date();
            this.f68399i.m58122b().execute(new C20104a(this.f68395e.m58981i(), this.f68395e.mo58975b(), C20105b.m57704a(104, date, C20107d.m57717a(this.f68397g.applicationId(), this.f68394d, date, inAppMessage.m58415id(), C20152a.m58046a(inAppMessage)), true)));
        } catch (Exception e14) {
            C20144g.m57928b(f68391k, e14, "Failed to record iam displayed event stat.", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20083f
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo57655a(@androidx.annotation.NonNull com.salesforce.marketingcloud.messages.iam.InAppMessage r17, @androidx.annotation.NonNull com.salesforce.marketingcloud.messages.iam.C20236j r18) {
        /*
            r16 = this;
            r0 = r16
            boolean r1 = r0.f68400j
            r2 = 0
            if (r1 != 0) goto L11
            java.lang.String r0 = com.salesforce.marketingcloud.analytics.stats.C20106c.f68391k
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.String r2 = "Track user is false.  Ignoring onInAppMessageCompleted event."
            com.salesforce.marketingcloud.C20144g.m57923a(r0, r2, r1)
            return
        L11:
            java.lang.String r1 = com.salesforce.marketingcloud.analytics.stats.C20106c.f68391k     // Catch: java.lang.Exception -> L42
            java.lang.String r3 = "Creating display event stat for message id %s"
            java.lang.String r4 = r17.m58415id()     // Catch: java.lang.Exception -> L42
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Exception -> L42
            com.salesforce.marketingcloud.C20144g.m57931c(r1, r3, r4)     // Catch: java.lang.Exception -> L42
            com.salesforce.marketingcloud.messages.iam.InAppMessage$Button r1 = r18.m58484a()     // Catch: java.lang.Exception -> L42
            java.lang.String r3 = r18.m58487d()     // Catch: java.lang.Exception -> L42
            int r4 = r3.hashCode()     // Catch: java.lang.Exception -> L42
            r5 = -935167046(0xffffffffc8427bba, float:-199150.9)
            r6 = 1
            if (r4 == r5) goto L45
            r5 = 2117198997(0x7e31e495, float:5.9115055E37)
            if (r4 == r5) goto L38
            goto L4f
        L38:
            java.lang.String r4 = "buttonClicked"
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Exception -> L42
            if (r3 == 0) goto L4f
            r3 = r6
            goto L50
        L42:
            r0 = move-exception
            goto Lb8
        L45:
            java.lang.String r4 = "autoDismissed"
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Exception -> L42
            if (r3 == 0) goto L4f
            r3 = r2
            goto L50
        L4f:
            r3 = -1
        L50:
            r4 = 0
            if (r3 == 0) goto L56
            if (r3 == r6) goto L59
            r6 = 3
        L56:
            r15 = r4
            r14 = r6
            goto L61
        L59:
            if (r1 == 0) goto L5f
            java.lang.String r4 = r1.m58416id()     // Catch: java.lang.Exception -> L42
        L5f:
            r6 = 2
            goto L56
        L61:
            java.util.Date r9 = new java.util.Date     // Catch: java.lang.Exception -> L42
            java.util.Date r1 = r18.m58486c()     // Catch: java.lang.Exception -> L42
            long r3 = r1.getTime()     // Catch: java.lang.Exception -> L42
            long r5 = r18.m58485b()     // Catch: java.lang.Exception -> L42
            long r3 = r3 + r5
            r9.<init>(r3)     // Catch: java.lang.Exception -> L42
            com.salesforce.marketingcloud.MarketingCloudConfig r1 = r0.f68397g     // Catch: java.lang.Exception -> L42
            java.lang.String r7 = r1.applicationId()     // Catch: java.lang.Exception -> L42
            java.lang.String r8 = r0.f68394d     // Catch: java.lang.Exception -> L42
            java.lang.String r10 = r17.m58415id()     // Catch: java.lang.Exception -> L42
            java.lang.String r11 = com.salesforce.marketingcloud.internal.C20152a.m58046a(r17)     // Catch: java.lang.Exception -> L42
            long r3 = r18.m58485b()     // Catch: java.lang.Exception -> L42
            double r3 = (double) r3     // Catch: java.lang.Exception -> L42
            r5 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r3 = r3 / r5
            double r3 = java.lang.Math.ceil(r3)     // Catch: java.lang.Exception -> L42
            long r12 = (long) r3     // Catch: java.lang.Exception -> L42
            com.salesforce.marketingcloud.analytics.stats.d r1 = com.salesforce.marketingcloud.analytics.stats.C20107d.m57718a(r7, r8, r9, r10, r11, r12, r14, r15)     // Catch: java.lang.Exception -> L42
            com.salesforce.marketingcloud.internal.l r3 = r0.f68399i     // Catch: java.lang.Exception -> L42
            java.util.concurrent.ExecutorService r3 = r3.m58122b()     // Catch: java.lang.Exception -> L42
            com.salesforce.marketingcloud.analytics.stats.a r4 = new com.salesforce.marketingcloud.analytics.stats.a     // Catch: java.lang.Exception -> L42
            com.salesforce.marketingcloud.storage.h r5 = r0.f68395e     // Catch: java.lang.Exception -> L42
            com.salesforce.marketingcloud.storage.c r5 = r5.m58981i()     // Catch: java.lang.Exception -> L42
            com.salesforce.marketingcloud.storage.h r0 = r0.f68395e     // Catch: java.lang.Exception -> L42
            com.salesforce.marketingcloud.util.Crypto r0 = r0.mo58975b()     // Catch: java.lang.Exception -> L42
            r6 = 100
            com.salesforce.marketingcloud.analytics.stats.b r1 = com.salesforce.marketingcloud.analytics.stats.C20105b.m57704a(r6, r9, r1, r2)     // Catch: java.lang.Exception -> L42
            r4.<init>(r5, r0, r1)     // Catch: java.lang.Exception -> L42
            r3.execute(r4)     // Catch: java.lang.Exception -> L42
            return
        Lb8:
            java.lang.String r1 = com.salesforce.marketingcloud.analytics.stats.C20106c.f68391k
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "Failed to record analytic event for In App Message Displayed"
            com.salesforce.marketingcloud.C20144g.m57928b(r1, r0, r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.analytics.stats.C20106c.mo57655a(com.salesforce.marketingcloud.messages.iam.InAppMessage, com.salesforce.marketingcloud.messages.iam.j):void");
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20083f
    /* renamed from: a */
    public void mo57656a(@NonNull InAppMessage inAppMessage, @NonNull JSONObject jSONObject) {
        try {
            this.f68399i.m58122b().execute(new b("onInAppMessageThrottled", new Object[0], inAppMessage, jSONObject));
        } catch (Exception e14) {
            C20144g.m57928b(f68391k, e14, "Failed to track iam throttled event stat.", new Object[0]);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20083f
    /* renamed from: a */
    public void mo57657a(@NonNull String str, @NonNull String str2, @NonNull List<String> list) {
        C20144g.m57931c(f68391k, "Creating message validation error event stat for message id %s", str);
        try {
            Date date = new Date();
            this.f68399i.m58122b().execute(new C20104a(this.f68395e.m58981i(), this.f68395e.mo58975b(), C20105b.m57704a(103, date, C20107d.m57720a(this.f68397g.applicationId(), this.f68394d, date, str, str2, list), true)));
        } catch (Exception e14) {
            C20144g.m57928b(f68391k, e14, "Failed to record validation event stat.", new Object[0]);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20090m
    /* renamed from: a */
    public void mo57667a(@NonNull JSONObject jSONObject) {
        try {
            this.f68399i.m58122b().execute(new d("onInvalidConfigEvent", new Object[0], jSONObject));
        } catch (Exception e14) {
            C20144g.m57928b(f68391k, e14, "Failed to track onInvalidConfig Event stat.", new Object[0]);
        }
    }

    @Override // com.salesforce.marketingcloud.http.C20148c.c
    /* renamed from: a */
    public void mo57652a(@NonNull C20147b c20147b, @NonNull C20149d c20149d) {
        if (c20149d.m58028g()) {
            if (c20147b.m57999p() == EnumC20146a.f68703q) {
                this.f68398h.m57585c(AbstractC20062a.a.f68201i);
            } else if (c20147b.m57999p() == EnumC20146a.f68704r) {
                this.f68398h.m57585c(AbstractC20062a.a.f68202j);
            }
            if (c20147b.m58000q() != null) {
                String[] strArrM57626a = C20076c.m57626a(c20147b.m58000q());
                C20144g.m57931c(f68391k, "Removing events %s from DB", Arrays.toString(strArrM57626a));
                this.f68395e.m58981i().mo58742c(strArrM57626a);
                return;
            }
            return;
        }
        C20144g.m57931c(f68391k, "Request failed: %d - %s", Integer.valueOf(c20149d.m58023b()), c20149d.m58026e());
        if (c20147b.m57999p() == EnumC20146a.f68703q) {
            this.f68398h.m57584b(AbstractC20062a.a.f68201i);
        } else if (c20147b.m57999p() == EnumC20146a.f68704r) {
            this.f68398h.m57584b(AbstractC20062a.a.f68202j);
        }
        if (c20147b.m58000q() != null) {
            this.f68395e.m58981i().mo58743d(C20076c.m57626a(c20147b.m58000q()));
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20089l
    /* renamed from: a */
    public void mo57665a(@NonNull InterfaceC20089l.a aVar, @NonNull JSONObject jSONObject) {
        InterfaceC20089l.a aVar2;
        try {
            aVar2 = aVar;
        } catch (Exception e14) {
            e = e14;
            aVar2 = aVar;
        }
        try {
            this.f68399i.m58122b().execute(new e("onTelemetryEvent", new Object[0], jSONObject, aVar2));
        } catch (Exception e15) {
            e = e15;
            C20144g.m57928b(f68391k, e, "Failed to track onTelemetryEvent stat. %s", aVar2.name());
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20090m
    /* renamed from: a */
    public void mo57666a(@NonNull String str, @NonNull String str2, @NonNull String str3, String str4) {
        if (!this.f68400j) {
            C20144g.m57923a(f68391k, "Track user is false.  Ignoring onTriggerSuccessEvent event.", new Object[0]);
            return;
        }
        C20144g.m57931c(f68391k, "Creating trigger event stat for message id %s", str);
        try {
            Date date = new Date();
            this.f68399i.m58122b().execute(new C20104a(this.f68395e.m58981i(), this.f68395e.mo58975b(), C20105b.m57704a(102, date, C20107d.m57719a(this.f68397g.applicationId(), this.f68394d, date, str2, str4, str, str3), true)));
        } catch (Exception e14) {
            C20144g.m57928b(f68391k, e14, "Failed to record device stat for successful trigger event", new Object[0]);
        }
    }

    /* renamed from: a */
    public Map<String, JSONArray> m57713a(List<C20105b> list, int i14) throws JSONException {
        int size = list.size();
        int iCeil = (int) Math.ceil(size / i14);
        C1737a c1737a = new C1737a(iCeil);
        for (int i15 = 0; i15 < iCeil; i15++) {
            StringBuilder sb4 = new StringBuilder();
            JSONArray jSONArray = new JSONArray();
            int i16 = i15 * i14;
            boolean z14 = true;
            for (int i17 = i16; i17 < size && i17 < i16 + i14; i17++) {
                C20105b c20105b = list.get(i17);
                if (z14) {
                    z14 = false;
                } else {
                    sb4.append(',');
                }
                sb4.append(c20105b.m57708b());
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(ProductTemplateFailureEventKeys.EVENT_TYPE, c20105b.m57710d());
                    jSONObject.put("event", c20105b.m57709c().f68419a);
                    jSONArray.put(jSONObject);
                } catch (JSONException e14) {
                    C20144g.m57928b(f68391k, e14, "Unable to add device stats to payload.", new Object[0]);
                }
            }
            c1737a.put(sb4.toString(), jSONArray);
        }
        return c1737a;
    }

    /* renamed from: a */
    public void m57714a() {
        m57715a(EnumC20146a.f68703q);
        m57715a(EnumC20146a.f68704r);
    }

    /* renamed from: a */
    public void m57715a(EnumC20146a enumC20146a) {
        this.f68399i.m58122b().execute(new g("send_stats", new Object[0], enumC20146a));
    }

    /* renamed from: a */
    public static void m57712a(@NonNull C20335h c20335h, boolean z14) {
        if (z14) {
            c20335h.m58981i().mo58744f();
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i
    /* renamed from: a */
    public void mo57638a(boolean z14) {
        this.f68396f.m58017a(EnumC20146a.f68703q);
        this.f68396f.m58017a(EnumC20146a.f68704r);
        C20063b c20063b = this.f68398h;
        AbstractC20062a.a aVar = AbstractC20062a.a.f68201i;
        AbstractC20062a.a aVar2 = AbstractC20062a.a.f68202j;
        c20063b.m57588e(aVar, aVar2);
        if (z14) {
            this.f68398h.m57587d(aVar, aVar2);
        }
    }
}
