package com.salesforce.marketingcloud.proximity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.collection.C1740b;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.proximity.AbstractC20257e;
import com.salesforce.marketingcloud.util.C20350f;
import com.salesforce.marketingcloud.util.C20351g;
import java.util.List;
import java.util.Set;
import org.altbeacon.beacon.service.BeaconService;
import org.json.JSONException;
import org.json.JSONObject;
import p005a3.C0149a;

/* renamed from: com.salesforce.marketingcloud.proximity.b */
/* loaded from: classes11.dex */
class C20254b extends AbstractC20257e {

    /* renamed from: i */
    private final Context f69312i;

    /* renamed from: j */
    private final Set<AbstractC20257e.a> f69313j;

    /* renamed from: k */
    private final C20253a f69314k;

    /* renamed from: l */
    private BroadcastReceiver f69315l;

    /* renamed from: m */
    private int f69316m;

    /* renamed from: n */
    private int f69317n;

    /* renamed from: com.salesforce.marketingcloud.proximity.b$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                C20144g.m57934d(AbstractC20257e.f69329h, "Received null intent.", new Object[0]);
                return;
            }
            String action = intent.getAction();
            if (action == null) {
                C20144g.m57934d(AbstractC20257e.f69329h, "Received null action", new Object[0]);
                return;
            }
            if (action.equals(AbstractC20257e.f69325d)) {
                C20254b.this.m58617a((C20255c) intent.getParcelableExtra(AbstractC20257e.f69327f));
            } else if (action.equals(AbstractC20257e.f69326e)) {
                C20254b.this.m58620b((C20255c) intent.getParcelableExtra(AbstractC20257e.f69327f));
            } else {
                C20144g.m57923a(AbstractC20257e.f69329h, "Received unknown action: ", action);
            }
        }
    }

    public C20254b(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m58617a(C20255c c20255c) {
        synchronized (this.f69313j) {
            try {
                this.f69316m++;
                if (c20255c != null && !this.f69313j.isEmpty()) {
                    C20144g.m57931c(AbstractC20257e.f69329h, "Entered %s", c20255c);
                    for (AbstractC20257e.a aVar : this.f69313j) {
                        if (aVar != null) {
                            aVar.mo58546b(c20255c);
                        }
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.proximity.AbstractC20257e
    /* renamed from: b */
    public boolean mo58623b() {
        return true;
    }

    @Override // com.salesforce.marketingcloud.proximity.AbstractC20257e
    /* renamed from: c */
    public void mo58624c() {
        C20253a c20253a = this.f69314k;
        if (c20253a != null) {
            c20253a.m58616d();
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public JSONObject componentState() throws JSONException {
        JSONObject jSONObjectM58638a;
        try {
            jSONObjectM58638a = AbstractC20257e.m58638a();
            try {
                jSONObjectM58638a.put("enteredEvents", this.f69316m);
                jSONObjectM58638a.put("exitedEvents", this.f69317n);
                return jSONObjectM58638a;
            } catch (JSONException e14) {
                e = e14;
                C20144g.m57928b(AbstractC20257e.f69329h, e, "Failed to create component state.", new Object[0]);
                return jSONObjectM58638a;
            }
        } catch (JSONException e15) {
            e = e15;
            jSONObjectM58638a = null;
        }
    }

    @Override // com.salesforce.marketingcloud.AbstractC20143f, com.salesforce.marketingcloud.InterfaceC20119d
    public void tearDown(boolean z14) {
        BroadcastReceiver broadcastReceiver;
        mo58624c();
        Context context = this.f69312i;
        if (context == null || (broadcastReceiver = this.f69315l) == null) {
            return;
        }
        context.unregisterReceiver(broadcastReceiver);
    }

    public C20254b(@NonNull Context context, ProximityNotificationCustomizationOptions proximityNotificationCustomizationOptions) throws IllegalStateException {
        this.f69313j = new C1740b();
        C20351g.m59061a(context, "Context is null");
        this.f69312i = context;
        if (!C20350f.m59058b(context.getPackageManager(), new Intent(context, (Class<?>) BeaconService.class))) {
            throw new IllegalStateException("AltBeacon service not found");
        }
        this.f69314k = new C20253a(context, proximityNotificationCustomizationOptions);
    }

    @Override // com.salesforce.marketingcloud.AbstractC20143f
    /* renamed from: a */
    public void mo57578a(@NonNull InitializationStatus.C20051a c20051a) {
        c20051a.m57523d(false);
        this.f69315l = new a();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(AbstractC20257e.f69325d);
        intentFilter.addAction(AbstractC20257e.f69326e);
        C0149a.registerReceiver(this.f69312i, this.f69315l, intentFilter, 4);
    }

    /* renamed from: b */
    public void m58620b(C20255c c20255c) {
        synchronized (this.f69313j) {
            try {
                this.f69317n++;
                if (c20255c != null && !this.f69313j.isEmpty()) {
                    C20144g.m57931c(AbstractC20257e.f69329h, "Exited %s", c20255c);
                    for (AbstractC20257e.a aVar : this.f69313j) {
                        if (aVar != null) {
                            aVar.mo58545a(c20255c);
                        }
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.proximity.AbstractC20257e
    /* renamed from: a */
    public void mo58619a(List<C20255c> list) {
        if (list != null) {
            C20144g.m57931c(AbstractC20257e.f69329h, "monitorBeaconRegions(%d region)", Integer.valueOf(list.size()));
            this.f69314k.m58614a(list);
        }
    }

    @Override // com.salesforce.marketingcloud.proximity.AbstractC20257e
    /* renamed from: b */
    public void mo58622b(List<C20255c> list) {
        if (list != null) {
            C20144g.m57931c(AbstractC20257e.f69329h, "unmonitorBeaconRegions(%d region)", Integer.valueOf(list.size()));
            this.f69314k.m58615b(list);
        }
    }

    @Override // com.salesforce.marketingcloud.proximity.AbstractC20257e
    /* renamed from: a */
    public void mo58618a(@NonNull AbstractC20257e.a aVar) {
        synchronized (this.f69313j) {
            if (aVar != null) {
                try {
                    this.f69313j.add(aVar);
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    @Override // com.salesforce.marketingcloud.proximity.AbstractC20257e
    /* renamed from: b */
    public void mo58621b(@NonNull AbstractC20257e.a aVar) {
        synchronized (this.f69313j) {
            this.f69313j.remove(aVar);
        }
    }
}
