package com.salesforce.marketingcloud.location;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.collection.C1740b;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import p005a3.C0149a;

/* renamed from: com.salesforce.marketingcloud.location.h */
/* loaded from: classes11.dex */
class C20178h extends AbstractC20176f {

    /* renamed from: q */
    final C20174d f68879q;

    /* renamed from: r */
    final Set<InterfaceC20175e> f68880r = new C1740b();

    /* renamed from: s */
    private final Set<InterfaceC20173c> f68881s = new C1740b();

    /* renamed from: t */
    private MarketingCloudConfig f68882t;

    /* renamed from: u */
    private int f68883u;

    /* renamed from: v */
    private int f68884v;

    /* renamed from: w */
    private String f68885w;

    /* renamed from: x */
    private int f68886x;

    /* renamed from: y */
    private Context f68887y;

    /* renamed from: z */
    private BroadcastReceiver f68888z;

    /* renamed from: com.salesforce.marketingcloud.location.h$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
        @Override // android.content.BroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onReceive(android.content.Context r5, android.content.Intent r6) {
            /*
                r4 = this;
                r5 = 0
                if (r6 != 0) goto Ld
                java.lang.String r4 = com.salesforce.marketingcloud.location.AbstractC20176f.f68869h
                java.lang.Object[] r5 = new java.lang.Object[r5]
                java.lang.String r6 = "Received null intent"
                com.salesforce.marketingcloud.C20144g.m57934d(r4, r6, r5)
                return
            Ld:
                java.lang.String r0 = r6.getAction()
                if (r0 != 0) goto L1d
                java.lang.String r4 = com.salesforce.marketingcloud.location.AbstractC20176f.f68869h
                java.lang.Object[] r5 = new java.lang.Object[r5]
                java.lang.String r6 = "Received null action"
                com.salesforce.marketingcloud.C20144g.m57934d(r4, r6, r5)
                return
            L1d:
                int r1 = r0.hashCode()
                r2 = -1
                switch(r1) {
                    case -284548713: goto L3d;
                    case 557677285: goto L32;
                    case 557783927: goto L27;
                    default: goto L25;
                }
            L25:
                r1 = r2
                goto L47
            L27:
                java.lang.String r1 = "com.salesforce.marketingcloud.location.GEOFENCE_EVENT"
                boolean r1 = r0.equals(r1)
                if (r1 != 0) goto L30
                goto L25
            L30:
                r1 = 2
                goto L47
            L32:
                java.lang.String r1 = "com.salesforce.marketingcloud.location.GEOFENCE_ERROR"
                boolean r1 = r0.equals(r1)
                if (r1 != 0) goto L3b
                goto L25
            L3b:
                r1 = 1
                goto L47
            L3d:
                java.lang.String r1 = "com.salesforce.marketingcloud.location.LOCATION_UPDATE"
                boolean r1 = r0.equals(r1)
                if (r1 != 0) goto L46
                goto L25
            L46:
                r1 = r5
            L47:
                java.lang.String r3 = "extra_location"
                switch(r1) {
                    case 0: goto L98;
                    case 1: goto L82;
                    case 2: goto L58;
                    default: goto L4c;
                }
            L4c:
                java.lang.String r4 = com.salesforce.marketingcloud.location.AbstractC20176f.f68869h
                java.lang.Object[] r5 = new java.lang.Object[]{r0}
                java.lang.String r6 = "Received unknown action: %s"
                com.salesforce.marketingcloud.C20144g.m57923a(r4, r6, r5)
                return
            L58:
                java.lang.String r5 = "extra_transition"
                int r5 = r6.getIntExtra(r5, r2)
                if (r5 != r2) goto L61
                goto L97
            L61:
                java.lang.String r0 = com.salesforce.marketingcloud.location.AbstractC20176f.f68869h
                java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
                java.lang.Object[] r1 = new java.lang.Object[]{r1}
                java.lang.String r2 = "Received geofence transition %d"
                com.salesforce.marketingcloud.C20144g.m57923a(r0, r2, r1)
                com.salesforce.marketingcloud.location.h r4 = com.salesforce.marketingcloud.location.C20178h.this
                java.lang.String r0 = "extra_fence_ids"
                java.util.ArrayList r0 = r6.getStringArrayListExtra(r0)
                android.os.Parcelable r6 = r6.getParcelableExtra(r3)
                android.location.Location r6 = (android.location.Location) r6
                r4.m58221b(r5, r0, r6)
                return
            L82:
                java.lang.String r5 = "extra_error_code"
                int r5 = r6.getIntExtra(r5, r2)
                java.lang.String r0 = "extra_error_message"
                java.lang.String r6 = r6.getStringExtra(r0)
                if (r5 == r2) goto L97
                if (r6 == 0) goto L97
                com.salesforce.marketingcloud.location.h r4 = com.salesforce.marketingcloud.location.C20178h.this
                r4.m58220b(r5, r6)
            L97:
                return
            L98:
                java.lang.String r0 = com.salesforce.marketingcloud.location.AbstractC20176f.f68869h
                java.lang.Object[] r5 = new java.lang.Object[r5]
                java.lang.String r1 = "Received location update."
                com.salesforce.marketingcloud.C20144g.m57923a(r0, r1, r5)
                com.salesforce.marketingcloud.location.h r4 = com.salesforce.marketingcloud.location.C20178h.this
                android.os.Parcelable r5 = r6.getParcelableExtra(r3)
                android.location.Location r5 = (android.location.Location) r5
                r4.m58222b(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.location.C20178h.a.onReceive(android.content.Context, android.content.Intent):void");
        }
    }

    public C20178h(@NonNull Context context, MarketingCloudConfig marketingCloudConfig) throws IllegalStateException {
        this.f68887y = context;
        this.f68879q = new C20174d(context);
        this.f68882t = marketingCloudConfig;
    }

    @Override // com.salesforce.marketingcloud.AbstractC20143f
    /* renamed from: a */
    public void mo57578a(@NonNull InitializationStatus.C20051a c20051a) {
        this.f68888z = new a();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.salesforce.marketingcloud.location.LOCATION_UPDATE");
        intentFilter.addAction("com.salesforce.marketingcloud.location.GEOFENCE_EVENT");
        intentFilter.addAction("com.salesforce.marketingcloud.location.GEOFENCE_ERROR");
        C0149a.registerReceiver(this.f68887y, this.f68888z, intentFilter, 4);
        c20051a.m57515a(this.f68879q.m58207c());
        c20051a.m57517a(this.f68879q.m58206b());
        c20051a.m57520b(!this.f68879q.m58208d());
    }

    /* renamed from: b */
    public void m58220b(int i14, String str) {
        synchronized (this.f68881s) {
            try {
                if (!this.f68881s.isEmpty()) {
                    for (InterfaceC20173c interfaceC20173c : this.f68881s) {
                        if (interfaceC20173c != null) {
                            interfaceC20173c.mo58200a(i14, str);
                        }
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public JSONObject componentState() throws JSONException {
        JSONObject jSONObjectM58216a = AbstractC20176f.m58216a(this.f68882t, this.f68879q.m58207c(), this.f68879q.m58206b());
        try {
            jSONObjectM58216a.put("locationRequests", this.f68883u);
            jSONObjectM58216a.put("locationsReceived", this.f68884v);
            jSONObjectM58216a.put("lastLocationRequester", this.f68885w);
            jSONObjectM58216a.put("geofenceEvents", this.f68886x);
            return jSONObjectM58216a;
        } catch (JSONException e14) {
            C20144g.m57928b(AbstractC20176f.f68869h, e14, "Error creating state for RealLocationManager.", new Object[0]);
            return jSONObjectM58216a;
        }
    }

    @Override // com.salesforce.marketingcloud.AbstractC20143f, com.salesforce.marketingcloud.InterfaceC20119d
    public void tearDown(boolean z14) {
        BroadcastReceiver broadcastReceiver;
        C20174d c20174d = this.f68879q;
        if (c20174d != null && z14) {
            c20174d.m58203a();
        }
        Context context = this.f68887y;
        if (context == null || (broadcastReceiver = this.f68888z) == null) {
            return;
        }
        context.unregisterReceiver(broadcastReceiver);
    }

    public C20178h(Context context, C20174d c20174d) {
        this.f68887y = context;
        this.f68879q = c20174d;
    }

    @Override // com.salesforce.marketingcloud.location.AbstractC20176f
    /* renamed from: a */
    public boolean mo58218a() {
        return this.f68879q.m58208d();
    }

    /* renamed from: b */
    public void m58221b(int i14, @NonNull List<String> list, Location location) {
        String str = AbstractC20176f.f68869h;
        C20144g.m57934d(str, "onGeofenceRegionEvent", new Object[0]);
        if (list == null || list.isEmpty()) {
            C20144g.m57931c(str, "No fenceIds were provided.", new Object[0]);
            return;
        }
        this.f68886x++;
        synchronized (this.f68881s) {
            try {
                if (this.f68881s.isEmpty()) {
                    C20144g.m57931c(str, "Geofence region event occured with no one listening.", new Object[0]);
                } else {
                    for (InterfaceC20173c interfaceC20173c : this.f68881s) {
                        if (interfaceC20173c != null) {
                            for (String str2 : list) {
                                C20144g.m57923a(AbstractC20176f.f68869h, "Notifiying %s of geofence [%s] region event [d]", interfaceC20173c.getClass().getName(), str2, Integer.valueOf(i14));
                                interfaceC20173c.mo58201a(str2, i14, location);
                            }
                        }
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.location.AbstractC20176f
    /* renamed from: a */
    public void mo58184a(C20172b... c20172bArr) throws SecurityException {
        if (c20172bArr == null || c20172bArr.length == 0) {
            C20144g.m57923a(AbstractC20176f.f68869h, "monitorGeofences - No geofenceRegions provided.", new Object[0]);
        } else {
            C20144g.m57934d(AbstractC20176f.f68869h, "Monitoring %s fence(s).", Integer.valueOf(c20172bArr.length));
            this.f68879q.m58205a(c20172bArr);
        }
    }

    /* renamed from: b */
    public void m58222b(Location location) {
        if (location == null) {
            return;
        }
        this.f68884v++;
        synchronized (this.f68880r) {
            try {
                if (!this.f68880r.isEmpty()) {
                    for (InterfaceC20175e interfaceC20175e : this.f68880r) {
                        if (interfaceC20175e != null) {
                            interfaceC20175e.mo58210a(location);
                        }
                    }
                    this.f68880r.clear();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.location.AbstractC20176f
    /* renamed from: a */
    public void mo58181a(@NonNull InterfaceC20173c interfaceC20173c) {
        C20144g.m57934d(AbstractC20176f.f68869h, "registerForGeofenceRegionEvents(%s)", interfaceC20173c.getClass().getName());
        synchronized (this.f68881s) {
            this.f68881s.add(interfaceC20173c);
        }
    }

    @Override // com.salesforce.marketingcloud.location.AbstractC20176f
    /* renamed from: b */
    public void mo58185b() {
        this.f68879q.m58203a();
    }

    @Override // com.salesforce.marketingcloud.location.AbstractC20176f
    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public void mo58182a(@NonNull InterfaceC20175e interfaceC20175e) throws SecurityException {
        boolean z14;
        if (interfaceC20175e == null) {
            return;
        }
        synchronized (this.f68880r) {
            try {
                z14 = this.f68880r.add(interfaceC20175e) && this.f68880r.size() == 1;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (z14) {
            this.f68883u++;
            this.f68885w = interfaceC20175e.getClass().getName();
            this.f68879q.m58209e();
        }
    }

    @Override // com.salesforce.marketingcloud.location.AbstractC20176f
    /* renamed from: b */
    public void mo58186b(@NonNull InterfaceC20173c interfaceC20173c) {
        if (interfaceC20173c != null) {
            synchronized (this.f68881s) {
                this.f68881s.remove(interfaceC20173c);
            }
        }
    }

    @Override // com.salesforce.marketingcloud.location.AbstractC20176f
    /* renamed from: a */
    public void mo58183a(List<String> list) {
        if (list == null || list.size() == 0) {
            C20144g.m57931c(AbstractC20176f.f68869h, "unmonitorGeofences - No geofenceRegionIds provided.", new Object[0]);
        } else {
            this.f68879q.m58204a(list);
        }
    }

    @Override // com.salesforce.marketingcloud.location.AbstractC20176f
    /* renamed from: b */
    public void mo58187b(@NonNull InterfaceC20175e interfaceC20175e) {
        synchronized (this.f68880r) {
            this.f68880r.remove(interfaceC20175e);
        }
    }
}
