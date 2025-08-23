package com.salesforce.marketingcloud.messages.iam;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.UrlHandler;
import com.salesforce.marketingcloud.alarms.AbstractC20062a;
import com.salesforce.marketingcloud.alarms.C20063b;
import com.salesforce.marketingcloud.analytics.InterfaceC20083f;
import com.salesforce.marketingcloud.config.C20116a;
import com.salesforce.marketingcloud.events.C20125c;
import com.salesforce.marketingcloud.events.InterfaceC20128f;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.media.C20181b;
import com.salesforce.marketingcloud.media.C20194o;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;
import com.salesforce.marketingcloud.messages.iam.InAppMessageManager;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import com.salesforce.marketingcloud.storage.InterfaceC20330e;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import com.salesforce.marketingcloud.util.C20354j;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.messages.iam.m */
/* loaded from: classes11.dex */
class C20239m implements InAppMessageManager, InterfaceC20235i, C20063b.b, C20181b.a, InterfaceC20128f {

    /* renamed from: A */
    private static final String f69142A = "minDurationBetweenMessages";

    /* renamed from: v */
    private static final int f69143v = 1;

    /* renamed from: w */
    private static final int f69144w = 111;

    /* renamed from: x */
    static final String f69145x = C20144g.m57918a("InAppMessageManager");

    /* renamed from: y */
    private static final String f69146y = "messagesAttemptedInSession";

    /* renamed from: z */
    private static final String f69147z = "maxMessagesPerSession";

    /* renamed from: d */
    private final C20063b f69148d;

    /* renamed from: e */
    private final UrlHandler f69149e;

    /* renamed from: f */
    private final C20163l f69150f;

    /* renamed from: g */
    final Context f69151g;

    /* renamed from: h */
    final C20335h f69152h;

    /* renamed from: i */
    final InterfaceC20083f f69153i;

    /* renamed from: j */
    final Object f69154j = new Object();

    /* renamed from: k */
    private final C20116a f69155k;

    /* renamed from: l */
    private Typeface f69156l;

    /* renamed from: m */
    private int f69157m;

    /* renamed from: n */
    private C20181b f69158n;

    /* renamed from: o */
    private InAppMessage f69159o;

    /* renamed from: p */
    private final AtomicInteger f69160p;

    /* renamed from: q */
    final AtomicInteger f69161q;

    /* renamed from: r */
    final Handler f69162r;

    /* renamed from: s */
    private final Handler f69163s;

    /* renamed from: t */
    InAppMessageManager.EventListener f69164t;

    /* renamed from: u */
    C20194o f69165u;

    /* renamed from: com.salesforce.marketingcloud.messages.iam.m$a */
    public class a extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ String f69166b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Object[] objArr, String str2) {
            super(str, objArr);
            this.f69166b = str2;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            InAppMessage inAppMessageMo58820a = C20239m.this.f69152h.m58983k().mo58820a(Collections.singletonList(this.f69166b), C20239m.this.f69152h.mo58975b());
            if (inAppMessageMo58820a != null) {
                C20239m.this.m58518d(inAppMessageMo58820a);
            } else {
                C20144g.m57923a(C20239m.f69145x, "Unable to find InAppMessage for message id [%s]", this.f69166b);
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.iam.m$b */
    public class b extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ InAppMessage f69168b;

        /* renamed from: com.salesforce.marketingcloud.messages.iam.m$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b bVar = b.this;
                C20239m.this.f69164t.didShowMessage(bVar.f69168b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Object[] objArr, InAppMessage inAppMessage) {
            super(str, objArr);
            this.f69168b = inAppMessage;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            C20239m.this.f69152h.m58983k().mo58821a(this.f69168b);
            C20239m.this.f69153i.mo57654a(this.f69168b);
            C20239m.this.m58517d();
            synchronized (C20239m.this.f69154j) {
                if (C20239m.this.f69164t != null) {
                    try {
                        new Handler(Looper.getMainLooper()).post(new a());
                    } catch (Exception e14) {
                        C20144g.m57928b(C20239m.f69145x, e14, "InAppMessage EventListener threw an exception", new Object[0]);
                    }
                }
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.iam.m$c */
    public class c extends AbstractRunnableC20158g {
        public c(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            C20239m c20239m = C20239m.this;
            c20239m.m58508a(c20239m.f69152h.m58983k().mo58824e(C20239m.this.f69152h.mo58975b()));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.iam.m$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InAppMessage f69172a;

        public d(InAppMessage inAppMessage) {
            this.f69172a = inAppMessage;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (C20239m.this.f69154j) {
                try {
                    InAppMessageManager.EventListener eventListener = C20239m.this.f69164t;
                    if (eventListener != null) {
                        try {
                            if (!eventListener.shouldShowMessage(this.f69172a)) {
                                C20144g.m57923a(C20239m.f69145x, "InAppMessage EventListener[%s] returned false for shouldShowMessage [%s]", C20239m.this.f69164t.getClass().getName(), this.f69172a.m58415id());
                                return;
                            }
                        } catch (Exception e14) {
                            C20144g.m57928b(C20239m.f69145x, e14, "InAppMessage EventListener threw exception during shouldShowMessage", new Object[0]);
                        }
                    }
                    try {
                        Class<? extends AbstractViewOnClickListenerC20232f> clsM58506a = C20239m.this.m58506a(this.f69172a);
                        if (clsM58506a != null) {
                            C20239m c20239m = C20239m.this;
                            if (c20239m.m58510a(clsM58506a, this.f69172a, c20239m.f69151g)) {
                                C20239m.this.f69151g.startActivity(new Intent(C20239m.this.f69151g, clsM58506a).setFlags(276889600).putExtra("messageHandler", new C20237k(this.f69172a)));
                            }
                        } else {
                            C20144g.m57923a(C20239m.f69145x, "Not supported", new Object[0]);
                        }
                    } catch (Exception e15) {
                        C20144g.m57928b(C20239m.f69145x, e15, "Failed to display InAppMessage [%s]", this.f69172a.m58415id());
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.iam.m$e */
    public static /* synthetic */ class e {

        /* renamed from: a */
        static final /* synthetic */ int[] f69174a;

        static {
            int[] iArr = new int[InAppMessage.Type.values().length];
            f69174a = iArr;
            try {
                iArr[InAppMessage.Type.bannerTop.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69174a[InAppMessage.Type.bannerBottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69174a[InAppMessage.Type.modal.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f69174a[InAppMessage.Type.fullImageFill.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f69174a[InAppMessage.Type.full.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C20239m(Context context, C20335h c20335h, C20063b c20063b, C20194o c20194o, UrlHandler urlHandler, C20163l c20163l, InterfaceC20083f interfaceC20083f, @NonNull Handler handler, @NonNull C20116a c20116a) {
        this.f69151g = context;
        this.f69152h = c20335h;
        this.f69148d = c20063b;
        this.f69165u = c20194o;
        this.f69149e = urlHandler;
        this.f69153i = interfaceC20083f;
        this.f69150f = c20163l;
        this.f69155k = c20116a;
        c20063b.m57580a(this, AbstractC20062a.a.f68200h);
        this.f69161q = new AtomicInteger();
        this.f69160p = new AtomicInteger();
        this.f69162r = new Handler(Looper.getMainLooper());
        this.f69163s = handler;
    }

    /* renamed from: a */
    public JSONObject m58507a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C20312i.f69494e, this.f69152h.m58983k().mo58823d(this.f69152h.mo58975b()));
            InAppMessageManager.EventListener eventListener = this.f69164t;
            if (eventListener != null) {
                jSONObject.put("eventListener", eventListener.getClass().getName());
            }
            jSONObject.put("subscriberToken", this.f69152h.mo58976c().mo58658b(InterfaceC20301b.f69435j, "null"));
            jSONObject.put("custom_font_set", this.f69156l != null);
            jSONObject.put("status_bar_color", this.f69157m);
            return jSONObject;
        } catch (Exception e14) {
            C20144g.m57928b(f69145x, e14, "Unable to compile componentState for InAppMessageManager", new Object[0]);
            return jSONObject;
        }
    }

    /* renamed from: b */
    public void m58513b(InAppMessage inAppMessage) {
        try {
            this.f69153i.mo57658b(inAppMessage);
        } catch (Exception e14) {
            C20144g.m57928b(f69145x, e14, "Failed to log download analytics for IAM %s", inAppMessage.m58415id());
        }
    }

    /* renamed from: c */
    public void m58515c() {
        this.f69163s.removeCallbacksAndMessages(null);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InterfaceC20235i
    public boolean canDisplay(@NonNull InAppMessage inAppMessage) {
        InAppMessage inAppMessage2 = this.f69159o;
        if (inAppMessage2 == null) {
            this.f69150f.m58122b().execute(new b("can_display", new Object[0], inAppMessage));
            this.f69159o = inAppMessage;
            return true;
        }
        if (inAppMessage == inAppMessage2) {
            return true;
        }
        C20144g.m57923a(f69145x, "In App Message [%s] not displayed because [%s] is currently being displayed", inAppMessage.m58415id(), this.f69159o.m58415id());
        return false;
    }

    /* renamed from: d */
    public void m58518d(InAppMessage inAppMessage) {
        if (inAppMessage == null || m58516c(inAppMessage)) {
            return;
        }
        this.f69163s.postDelayed(new d(inAppMessage), TimeUnit.SECONDS.toMillis(inAppMessage.messageDelaySec()));
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InterfaceC20235i
    public int getStatusBarColor() {
        return this.f69157m;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InterfaceC20235i
    public Typeface getTypeface() {
        return this.f69156l;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InterfaceC20235i
    public void handleMessageFinished(@NonNull InAppMessage inAppMessage, @NonNull C20236j c20236j) {
        InAppMessage inAppMessage2 = this.f69159o;
        if (inAppMessage2 != null && inAppMessage2.m58415id().equals(inAppMessage.m58415id())) {
            InterfaceC20083f interfaceC20083f = this.f69153i;
            if (interfaceC20083f != null) {
                interfaceC20083f.mo57655a(inAppMessage, c20236j);
            }
            synchronized (this.f69154j) {
                InAppMessageManager.EventListener eventListener = this.f69164t;
                if (eventListener != null) {
                    try {
                        eventListener.didCloseMessage(inAppMessage);
                    } catch (Exception e14) {
                        C20144g.m57928b(f69145x, e14, "InAppMessageEventListener threw an exception", new Object[0]);
                    }
                }
            }
        }
        this.f69159o = null;
    }

    @Override // com.salesforce.marketingcloud.events.InterfaceC20128f
    public void handleOutcomes(@NonNull Collection<String> collection) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        String str = f69145x;
        C20144g.m57934d(str, "Resolving IAM from outcomes %s", collection.toString());
        InAppMessage inAppMessageMo58820a = this.f69152h.m58983k().mo58820a(collection, this.f69152h.mo58975b());
        if (inAppMessageMo58820a == null) {
            C20144g.m57934d(str, "No message resolved.", new Object[0]);
        } else {
            C20144g.m57934d(str, "Outcomes resolved to message[%s]", inAppMessageMo58820a.m58415id());
            m58518d(inAppMessageMo58820a);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InterfaceC20235i
    public C20194o imageHandler() {
        return this.f69165u;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InAppMessageManager
    public void setInAppMessageListener(InAppMessageManager.EventListener eventListener) {
        synchronized (this.f69154j) {
            this.f69164t = eventListener;
        }
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InAppMessageManager
    public void setStatusBarColor(int i14) {
        this.f69157m = i14;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InAppMessageManager
    public void setTypeface(Typeface typeface) {
        this.f69156l = typeface;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InAppMessageManager
    public void showMessage(@NonNull String str) {
        if (str == null) {
            return;
        }
        this.f69150f.m58122b().execute(new a("iam_showMessage", new Object[0], str));
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InterfaceC20235i
    public UrlHandler urlHandler() {
        return this.f69149e;
    }

    /* renamed from: a */
    public Class<? extends AbstractViewOnClickListenerC20232f> m58506a(InAppMessage inAppMessage) {
        int i14 = e.f69174a[inAppMessage.type().ordinal()];
        if (i14 == 1 || i14 == 2) {
            return IamBannerActivity.class;
        }
        if (i14 == 3) {
            return IamModalActivity.class;
        }
        if (i14 == 4) {
            return IamFullImageFillActivity.class;
        }
        if (i14 != 5) {
            return null;
        }
        return IamFullscreenActivity.class;
    }

    /* renamed from: b */
    public void m58512b() {
        this.f69161q.set(0);
        this.f69160p.set(0);
        this.f69162r.removeCallbacksAndMessages(null);
    }

    /* renamed from: c */
    public boolean m58516c(@NonNull InAppMessage inAppMessage) throws JSONException {
        AtomicInteger atomicInteger;
        boolean z14 = false;
        if (inAppMessage.displayLimitOverride()) {
            C20144g.m57923a(f69145x, "InAppMessage [%s] has displayLimit Override set. The message will not honour displayLimit settings", inAppMessage.m58415id());
            return false;
        }
        int i14 = this.f69152h.mo58978e().getInt(C20125c.f68582s, Integer.MAX_VALUE);
        try {
            JSONObject jSONObject = new JSONObject();
            int i15 = this.f69161q.get();
            String str = f69147z;
            try {
                if (i15 < i14) {
                    if (this.f69162r.hasMessages(111)) {
                        jSONObject.put(f69142A, this.f69152h.mo58978e().getInt(C20125c.f68583t, 0));
                        atomicInteger = this.f69160p;
                    }
                    if (z14 || !this.f69155k.m57795h()) {
                        return z14;
                    }
                    this.f69153i.mo57656a(inAppMessage, jSONObject);
                    return z14;
                }
                jSONObject.put(f69147z, this.f69152h.mo58978e().getInt(C20125c.f68582s, 0));
                str = f69146y;
                atomicInteger = this.f69160p;
                jSONObject.put(str, atomicInteger.incrementAndGet());
                z14 = true;
                if (z14) {
                }
                return z14;
            } catch (Exception e14) {
                e = e14;
                z14 = true;
                C20144g.m57928b(f69145x, e, "Failed to log message Debug Analytics for IAM %s", inAppMessage.m58415id());
                return z14;
            }
        } catch (Exception e15) {
            e = e15;
        }
    }

    /* renamed from: d */
    public void m58517d() {
        this.f69161q.incrementAndGet();
        int i14 = this.f69152h.mo58978e().getInt(C20125c.f68583t, 0);
        if (i14 > 0) {
            this.f69162r.sendMessageDelayed(this.f69162r.obtainMessage(111), TimeUnit.SECONDS.toMillis(i14));
        }
    }

    /* renamed from: a */
    private boolean m58505a(String str) {
        try {
            C20354j.m59087e(str);
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: b */
    public void m58514b(boolean z14) {
        this.f69148d.m57588e(AbstractC20062a.a.f68200h);
        this.f69162r.removeCallbacksAndMessages(null);
        C20181b c20181b = this.f69158n;
        if (c20181b != null) {
            c20181b.m58236b();
        }
        if (z14) {
            InterfaceC20330e interfaceC20330eM58983k = this.f69152h.m58983k();
            this.f69165u.m58297a((Collection<String>) interfaceC20330eM58983k.mo58824e(this.f69152h.mo58975b()));
            interfaceC20330eM58983k.mo58818a(Collections.EMPTY_LIST);
        }
    }

    @Override // com.salesforce.marketingcloud.alarms.C20063b.b
    /* renamed from: a */
    public void mo57589a(@NonNull AbstractC20062a.a aVar) {
        if (aVar == AbstractC20062a.a.f68200h) {
            this.f69150f.m58122b().execute(new c("iam_image_cache", new Object[0]));
        }
    }

    /* renamed from: b */
    public String m58511b(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("id");
        String strOptString2 = jSONObject.optString("activityInstanceId");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            return "";
        }
        String strOptString3 = jSONObject.optString("endDateUtc", null);
        if (strOptString3 != null) {
            try {
                if (C20354j.m59087e(strOptString3).getTime() < System.currentTimeMillis()) {
                    return "ExpiredMessage";
                }
            } catch (Exception unused) {
                return "InvalidDate";
            }
        }
        String strOptString4 = jSONObject.optString("startDateUtc", null);
        if (strOptString4 != null && m58505a(strOptString4)) {
            return "InvalidDate";
        }
        String strOptString5 = jSONObject.optString("modifiedDateUtc", null);
        if (strOptString5 == null) {
            return "NoModifiedDate";
        }
        if (m58505a(strOptString5)) {
            return "InvalidDate";
        }
        try {
            InAppMessage.Type.valueOf(jSONObject.getString("type"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("media");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("title");
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("body");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(OTUXParamsKeys.OT_UX_BUTTONS);
            if (jSONObjectOptJSONObject == null && jSONObjectOptJSONObject2 == null && jSONObjectOptJSONObject3 == null && (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0)) {
                return "NoContent";
            }
            if (jSONObjectOptJSONObject != null) {
                Object objOpt = jSONObjectOptJSONObject.opt("url");
                if (!(objOpt instanceof String) || TextUtils.isEmpty((String) objOpt)) {
                    return "InvalidMedia";
                }
            }
            if (jSONObjectOptJSONObject2 != null && TextUtils.isEmpty(jSONObjectOptJSONObject2.optString(TextNodeElement.JSON_PROPERTY_TEXT, null))) {
                return "InvalidTitle";
            }
            if (jSONObjectOptJSONObject3 != null && TextUtils.isEmpty(jSONObjectOptJSONObject3.optString(TextNodeElement.JSON_PROPERTY_TEXT, null))) {
                return "InvalidBody";
            }
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i14 = 0; i14 < length; i14++) {
                    JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i14);
                    if (jSONObjectOptJSONObject4 == null || TextUtils.isEmpty(jSONObjectOptJSONObject4.optString("id")) || TextUtils.isEmpty(jSONObjectOptJSONObject4.optString(TextNodeElement.JSON_PROPERTY_TEXT))) {
                        return "InvalidButton";
                    }
                }
            }
            return null;
        } catch (Exception unused2) {
            return "NoMessageType";
        }
    }

    @Override // com.salesforce.marketingcloud.media.C20181b.a
    /* renamed from: a */
    public void mo58237a(boolean z14) {
        C20063b c20063b = this.f69148d;
        if (z14) {
            c20063b.m57587d(AbstractC20062a.a.f68200h);
        } else {
            c20063b.m57584b(AbstractC20062a.a.f68200h);
        }
    }

    /* renamed from: a */
    public void m58509a(JSONObject jSONObject) {
        if (jSONObject.optInt("version") != 1) {
            C20144g.m57927b(f69145x, "Unable to handle sync payload due to version mismatch", new Object[0]);
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("items");
            int length = jSONArray.length();
            C20144g.m57923a(f69145x, "%d in app message(s) received from sync.", Integer.valueOf(length));
            TreeSet treeSet = new TreeSet();
            InterfaceC20330e interfaceC20330eM58983k = this.f69152h.m58983k();
            Crypto cryptoMo58975b = this.f69152h.mo58975b();
            List<String> listMo58824e = interfaceC20330eM58983k.mo58824e(cryptoMo58975b);
            for (int i14 = 0; i14 < length; i14++) {
                try {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
                    String strM58511b = m58511b(jSONObject2);
                    if (strM58511b == null) {
                        InAppMessage inAppMessage = new InAppMessage(jSONObject2);
                        if (interfaceC20330eM58983k.mo58817a(inAppMessage, cryptoMo58975b) == 1) {
                            m58513b(inAppMessage);
                        }
                        interfaceC20330eM58983k.mo58822b(inAppMessage.m58415id(), jSONObject2.optInt("displayCount", 0));
                        treeSet.add(inAppMessage.m58415id());
                    } else if (!strM58511b.isEmpty()) {
                        this.f69153i.mo57657a(jSONObject2.optString("id"), jSONObject2.optString("activityInstanceId"), Collections.singletonList(strM58511b));
                    }
                } catch (Exception e14) {
                    C20144g.m57928b(f69145x, e14, "Unable to parse in app message payload", new Object[0]);
                }
            }
            interfaceC20330eM58983k.mo58818a(treeSet);
            List<String> listMo58824e2 = interfaceC20330eM58983k.mo58824e(cryptoMo58975b);
            m58508a(listMo58824e2);
            TreeSet treeSet2 = new TreeSet(listMo58824e);
            treeSet2.removeAll(listMo58824e2);
            this.f69165u.m58297a((Collection<String>) treeSet2);
        } catch (JSONException e15) {
            C20144g.m57928b(f69145x, e15, "Unable to get InAppMessages from sync payload", new Object[0]);
        }
    }

    /* renamed from: a */
    public boolean m58510a(Class<? extends AbstractViewOnClickListenerC20232f> cls, InAppMessage inAppMessage, Context context) throws ClassNotFoundException {
        return (cls == Class.forName(IamFullscreenActivity.class.getName()) && inAppMessage.type() == InAppMessage.Type.fullImageFill && context.getResources().getConfiguration().orientation != 1) ? false : true;
    }

    /* renamed from: a */
    public void m58508a(@NonNull List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        C20181b c20181b = this.f69158n;
        if (c20181b != null) {
            c20181b.m58236b();
        }
        C20181b c20181bM58290a = this.f69165u.m58290a(list);
        this.f69158n = c20181bM58290a;
        c20181bM58290a.m58234a(this);
    }
}
