package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.C4945l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import p011a9.InterfaceC0345b;
import p567r8.C63848p0;
import p567r8.InterfaceC63827f;
import p635u8.AbstractC75055b;
import p635u8.C75058e;
import p635u8.C75059f;
import p635u8.InterfaceC75057d;
import p731x8.C81815u;
import p731x8.C81818x;
import p731x8.WorkGenerationalId;
import xv3.InterfaceC84046b2;

/* compiled from: SystemForegroundDispatcher.java */
/* renamed from: androidx.work.impl.foreground.a */
/* loaded from: classes12.dex */
public class C4940a implements InterfaceC75057d, InterfaceC63827f {

    /* renamed from: n */
    public static final String f27006n = AbstractC4957v.m23600i("SystemFgDispatcher");

    /* renamed from: d */
    public Context f27007d;

    /* renamed from: e */
    public C63848p0 f27008e;

    /* renamed from: f */
    public final InterfaceC0345b f27009f;

    /* renamed from: g */
    public final Object f27010g = new Object();

    /* renamed from: h */
    public WorkGenerationalId f27011h;

    /* renamed from: i */
    public final Map<WorkGenerationalId, C4945l> f27012i;

    /* renamed from: j */
    public final Map<WorkGenerationalId, C81815u> f27013j;

    /* renamed from: k */
    public final Map<WorkGenerationalId, InterfaceC84046b2> f27014k;

    /* renamed from: l */
    public final C75058e f27015l;

    /* renamed from: m */
    public b f27016m;

    /* compiled from: SystemForegroundDispatcher.java */
    /* renamed from: androidx.work.impl.foreground.a$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ String f27017d;

        public a(String str) {
            this.f27017d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C81815u c81815uM198634g = C4940a.this.f27008e.m198611v().m198634g(this.f27017d);
            if (c81815uM198634g == null || !c81815uM198634g.m259147k()) {
                return;
            }
            synchronized (C4940a.this.f27010g) {
                C4940a.this.f27013j.put(C81818x.m259199a(c81815uM198634g), c81815uM198634g);
                C4940a c4940a = C4940a.this;
                C4940a.this.f27014k.put(C81818x.m259199a(c81815uM198634g), C75059f.m235302b(c4940a.f27015l, c81815uM198634g, c4940a.f27009f.mo952a(), C4940a.this));
            }
        }
    }

    /* compiled from: SystemForegroundDispatcher.java */
    /* renamed from: androidx.work.impl.foreground.a$b */
    public interface b {
        /* renamed from: a */
        void mo23547a(int i14, @NonNull Notification notification);

        /* renamed from: c */
        void mo23548c(int i14, int i15, @NonNull Notification notification);

        /* renamed from: d */
        void mo23549d(int i14);

        void stop();
    }

    public C4940a(@NonNull Context context) {
        this.f27007d = context;
        C63848p0 c63848p0M198601t = C63848p0.m198601t(context);
        this.f27008e = c63848p0M198601t;
        this.f27009f = c63848p0M198601t.m198615z();
        this.f27011h = null;
        this.f27012i = new LinkedHashMap();
        this.f27014k = new HashMap();
        this.f27013j = new HashMap();
        this.f27015l = new C75058e(this.f27008e.m198613x());
        this.f27008e.m198611v().m198632e(this);
    }

    @NonNull
    /* renamed from: d */
    public static Intent m23554d(@NonNull Context context, @NonNull WorkGenerationalId workGenerationalId, @NonNull C4945l c4945l) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", c4945l.m23584c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c4945l.m23582a());
        intent.putExtra("KEY_NOTIFICATION", c4945l.m23583b());
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.getWorkSpecId());
        intent.putExtra("KEY_GENERATION", workGenerationalId.getGeneration());
        return intent;
    }

    @NonNull
    /* renamed from: f */
    public static Intent m23555f(@NonNull Context context, @NonNull WorkGenerationalId workGenerationalId, @NonNull C4945l c4945l) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.getWorkSpecId());
        intent.putExtra("KEY_GENERATION", workGenerationalId.getGeneration());
        intent.putExtra("KEY_NOTIFICATION_ID", c4945l.m23584c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c4945l.m23582a());
        intent.putExtra("KEY_NOTIFICATION", c4945l.m23583b());
        return intent;
    }

    @NonNull
    /* renamed from: g */
    public static Intent m23556g(@NonNull Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    @Override // p635u8.InterfaceC75057d
    /* renamed from: b */
    public void mo23491b(@NonNull C81815u c81815u, @NonNull AbstractC75055b abstractC75055b) {
        if (abstractC75055b instanceof AbstractC75055b.ConstraintsNotMet) {
            String str = c81815u.id;
            AbstractC4957v.m23598e().mo23601a(f27006n, "Constraints unmet for WorkSpec " + str);
            this.f27008e.m198605D(C81818x.m259199a(c81815u));
        }
    }

    @Override // p567r8.InterfaceC63827f
    /* renamed from: e */
    public void mo23478e(@NonNull WorkGenerationalId workGenerationalId, boolean z14) {
        Map.Entry<WorkGenerationalId, C4945l> entry;
        synchronized (this.f27010g) {
            try {
                InterfaceC84046b2 interfaceC84046b2Remove = this.f27013j.remove(workGenerationalId) != null ? this.f27014k.remove(workGenerationalId) : null;
                if (interfaceC84046b2Remove != null) {
                    interfaceC84046b2Remove.mo264434d(null);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        C4945l c4945lRemove = this.f27012i.remove(workGenerationalId);
        if (workGenerationalId.equals(this.f27011h)) {
            if (this.f27012i.size() > 0) {
                Iterator<Map.Entry<WorkGenerationalId, C4945l>> it = this.f27012i.entrySet().iterator();
                Map.Entry<WorkGenerationalId, C4945l> next = it.next();
                while (true) {
                    entry = next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f27011h = entry.getKey();
                if (this.f27016m != null) {
                    C4945l value = entry.getValue();
                    this.f27016m.mo23548c(value.m23584c(), value.m23582a(), value.m23583b());
                    this.f27016m.mo23549d(value.m23584c());
                }
            } else {
                this.f27011h = null;
            }
        }
        b bVar = this.f27016m;
        if (c4945lRemove == null || bVar == null) {
            return;
        }
        AbstractC4957v.m23598e().mo23601a(f27006n, "Removing Notification (id: " + c4945lRemove.m23584c() + ", workSpecId: " + workGenerationalId + ", notificationType: " + c4945lRemove.m23582a());
        bVar.mo23549d(c4945lRemove.m23584c());
    }

    /* renamed from: h */
    public final void m23557h(@NonNull Intent intent) {
        AbstractC4957v.m23598e().mo23605f(f27006n, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f27008e.m198606o(UUID.fromString(stringExtra));
    }

    /* renamed from: i */
    public final void m23558i(@NonNull Intent intent) {
        int iM23582a = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        WorkGenerationalId workGenerationalId = new WorkGenerationalId(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        AbstractC4957v.m23598e().mo23601a(f27006n, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null || this.f27016m == null) {
            return;
        }
        this.f27012i.put(workGenerationalId, new C4945l(intExtra, notification, intExtra2));
        if (this.f27011h == null) {
            this.f27011h = workGenerationalId;
            this.f27016m.mo23548c(intExtra, intExtra2, notification);
            return;
        }
        this.f27016m.mo23547a(intExtra, notification);
        if (intExtra2 != 0) {
            Iterator<Map.Entry<WorkGenerationalId, C4945l>> it = this.f27012i.entrySet().iterator();
            while (it.hasNext()) {
                iM23582a |= it.next().getValue().m23582a();
            }
            C4945l c4945l = this.f27012i.get(this.f27011h);
            if (c4945l != null) {
                this.f27016m.mo23548c(c4945l.m23584c(), iM23582a, c4945l.m23583b());
            }
        }
    }

    /* renamed from: j */
    public final void m23559j(@NonNull Intent intent) {
        AbstractC4957v.m23598e().mo23605f(f27006n, "Started foreground service " + intent);
        this.f27009f.m953b(new a(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    /* renamed from: k */
    public void m23560k(@NonNull Intent intent) {
        AbstractC4957v.m23598e().mo23605f(f27006n, "Stopping foreground service");
        b bVar = this.f27016m;
        if (bVar != null) {
            bVar.stop();
        }
    }

    /* renamed from: l */
    public void m23561l() {
        this.f27016m = null;
        synchronized (this.f27010g) {
            try {
                Iterator<InterfaceC84046b2> it = this.f27014k.values().iterator();
                while (it.hasNext()) {
                    it.next().mo264434d(null);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.f27008e.m198611v().m198639m(this);
    }

    /* renamed from: m */
    public void m23562m(@NonNull Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            m23559j(intent);
            m23558i(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            m23558i(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            m23557h(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            m23560k(intent);
        }
    }

    /* renamed from: n */
    public void m23563n(@NonNull b bVar) {
        if (this.f27016m != null) {
            AbstractC4957v.m23598e().mo23603c(f27006n, "A callback already exists.");
        } else {
            this.f27016m = bVar;
        }
    }
}
