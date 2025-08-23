package com.salesforce.marketingcloud.behaviors;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import com.salesforce.marketingcloud.AbstractC20143f;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.util.C20351g;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONObject;
import p005a3.C0149a;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.behaviors.c */
/* loaded from: classes11.dex */
public class C20112c extends AbstractC20143f {

    /* renamed from: i */
    public static final String f68466i = "timestamp";

    /* renamed from: j */
    static final int f68467j = 1;

    /* renamed from: k */
    static final String f68468k = C20144g.m57918a("BehaviorManager");

    /* renamed from: d */
    private final ExecutorService f68469d;

    /* renamed from: e */
    private final C1737a<EnumC20110a, Set<InterfaceC20111b>> f68470e = new C1737a<>();

    /* renamed from: f */
    private final Map<EnumC20110a, Bundle> f68471f = new C1737a(1);

    /* renamed from: g */
    private final Context f68472g;

    /* renamed from: h */
    private BroadcastReceiver f68473h;

    /* renamed from: com.salesforce.marketingcloud.behaviors.c$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                C20144g.m57934d(C20112c.f68468k, "Received null intent", new Object[0]);
                return;
            }
            String action = intent.getAction();
            if (action == null) {
                C20144g.m57934d(C20112c.f68468k, "Received null action", new Object[0]);
                return;
            }
            EnumC20110a enumC20110aM57752a = EnumC20110a.m57752a(action);
            if (enumC20110aM57752a != null) {
                C20112c.this.onBehavior(enumC20110aM57752a, intent.getExtras());
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.behaviors.c$b */
    public static class b implements Runnable {

        /* renamed from: a */
        final Set<InterfaceC20111b> f68475a;

        /* renamed from: b */
        final EnumC20110a f68476b;

        /* renamed from: c */
        final Bundle f68477c;

        public b(Set<InterfaceC20111b> set, EnumC20110a enumC20110a, Bundle bundle) {
            this.f68475a = set;
            this.f68476b = enumC20110a;
            this.f68477c = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (InterfaceC20111b interfaceC20111b : this.f68475a) {
                if (interfaceC20111b != null) {
                    try {
                        interfaceC20111b.onBehavior(this.f68476b, this.f68477c);
                    } catch (Exception e14) {
                        C20144g.m57928b(C20112c.f68468k, e14, "Failure delivering behavior %s to %s", this.f68476b.f68463a, interfaceC20111b.getClass().getName());
                    }
                }
            }
        }
    }

    public C20112c(@NonNull Context context, @NonNull ExecutorService executorService) {
        this.f68472g = context;
        this.f68469d = executorService;
    }

    @Override // com.salesforce.marketingcloud.AbstractC20143f
    /* renamed from: a */
    public void mo57578a(@NonNull InitializationStatus.C20051a c20051a) {
        this.f68473h = new a();
        IntentFilter intentFilter = new IntentFilter();
        for (EnumC20110a enumC20110a : EnumC20110a.values()) {
            intentFilter.addAction(enumC20110a.f68463a);
        }
        C0149a.registerReceiver(this.f68472g, this.f68473h, intentFilter, 4);
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NonNull
    public final String componentName() {
        return "BehaviorManager";
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public final JSONObject componentState() {
        return null;
    }

    public void onBehavior(@NonNull EnumC20110a enumC20110a, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putLong("timestamp", System.currentTimeMillis());
        C20144g.m57923a(f68468k, "Behavior found: %s", enumC20110a.name());
        synchronized (this.f68470e) {
            Set<InterfaceC20111b> set = this.f68470e.get(enumC20110a);
            if (set != null && !set.isEmpty()) {
                try {
                    this.f68469d.submit(new b(Collections.unmodifiableSet(set), enumC20110a, bundle));
                } catch (RejectedExecutionException e14) {
                    C20144g.m57928b(f68468k, e14, "Unable to deliver behavior %s.", enumC20110a.f68463a);
                }
            }
        }
        synchronized (this.f68471f) {
            try {
                if (enumC20110a.f68464b) {
                    this.f68471f.put(enumC20110a, bundle);
                }
                EnumC20110a enumC20110a2 = enumC20110a.f68465c;
                if (enumC20110a2 != null) {
                    this.f68471f.put(enumC20110a2, null);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.AbstractC20143f, com.salesforce.marketingcloud.InterfaceC20119d
    public final void tearDown(boolean z14) {
        Context context = this.f68472g;
        if (context != null) {
            context.unregisterReceiver(this.f68473h);
        }
    }

    /* renamed from: a */
    public static void m57754a(@NonNull Context context, @NonNull EnumC20110a enumC20110a, Bundle bundle) {
        C20351g.m59061a(context, "Context is null");
        C20351g.m59061a(enumC20110a, "Behavior is null");
        Intent intent = new Intent(enumC20110a.f68463a);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        context.sendBroadcast(intent.setPackage(context.getPackageName()));
    }

    @SuppressLint({"LambdaLast"})
    /* renamed from: a */
    public void m57756a(@NonNull InterfaceC20111b interfaceC20111b, @NonNull EnumSet<EnumC20110a> enumSet) {
        C20351g.m59061a(interfaceC20111b, "BehaviorListener is null");
        C20351g.m59061a(enumSet, "Behavior set is null");
        synchronized (this.f68470e) {
            try {
                C20144g.m57923a(f68468k, "Registering %s for behaviors: %s", interfaceC20111b.getClass().getName(), enumSet.toString());
                Iterator<EnumC20110a> it = enumSet.iterator();
                while (it.hasNext()) {
                    EnumC20110a next = it.next();
                    Set<InterfaceC20111b> hashSet = this.f68470e.get(next);
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                        this.f68470e.put(next, hashSet);
                    }
                    hashSet.add(interfaceC20111b);
                }
            } finally {
            }
        }
        synchronized (this.f68471f) {
            try {
                Iterator<EnumC20110a> it4 = enumSet.iterator();
                while (it4.hasNext()) {
                    EnumC20110a next2 = it4.next();
                    if (next2.f68464b && this.f68471f.containsKey(next2)) {
                        this.f68469d.submit(new b(Collections.singleton(interfaceC20111b), next2, this.f68471f.get(next2)));
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: a */
    public void m57755a(@NonNull InterfaceC20111b interfaceC20111b) {
        synchronized (this.f68470e) {
            try {
                Iterator<Map.Entry<EnumC20110a, Set<InterfaceC20111b>>> it = this.f68470e.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().remove(interfaceC20111b);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
