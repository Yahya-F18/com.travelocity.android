package com.salesforce.marketingcloud.proximity;

import android.app.Application;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.internal.C20159h;
import com.salesforce.marketingcloud.notifications.C20252c;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.altbeacon.beacon.BeaconConsumer;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.BeaconParser;
import org.altbeacon.beacon.Identifier;
import org.altbeacon.beacon.MonitorNotifier;
import org.altbeacon.beacon.Region;
import org.altbeacon.beacon.powersave.BackgroundPowerSaver;

/* renamed from: com.salesforce.marketingcloud.proximity.a */
/* loaded from: classes11.dex */
class C20253a implements BeaconConsumer, MonitorNotifier {

    /* renamed from: j */
    static final String f69300j = "m:0-3=4c000215,i:4-19,i:20-21,i:22-23,p:24-24";

    /* renamed from: k */
    static final int f69301k = 121;

    /* renamed from: l */
    static final String f69302l = "0ahUKEwj";

    /* renamed from: a */
    final Map<String, Region> f69303a;

    /* renamed from: b */
    private final BeaconManager f69304b;

    /* renamed from: c */
    private final Context f69305c;

    /* renamed from: d */
    private final List<C20255c> f69306d;

    /* renamed from: e */
    private boolean f69307e;

    /* renamed from: f */
    private boolean f69308f;

    /* renamed from: g */
    private BackgroundPowerSaver f69309g;

    /* renamed from: h */
    private Intent f69310h;

    /* renamed from: i */
    private final ProximityNotificationCustomizationOptions f69311i;

    public C20253a(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    private void m58611b() {
        this.f69308f = true;
        this.f69304b.bind(this);
        C20144g.m57923a(AbstractC20257e.f69329h, "Waiting for BeaconService connection", new Object[0]);
    }

    /* renamed from: c */
    private void m58613c() {
        C20144g.m57934d(AbstractC20257e.f69329h, "monitorNewRegions", new Object[0]);
        if (this.f69306d.isEmpty()) {
            return;
        }
        for (C20255c c20255c : this.f69306d) {
            if (this.f69303a.containsKey(c20255c.m58632f())) {
                C20144g.m57934d(AbstractC20257e.f69329h, "Region [%s] already monitored by SDK", c20255c);
            } else {
                Region regionM58606a = m58606a(c20255c);
                this.f69303a.put(c20255c.m58632f(), regionM58606a);
                C20144g.m57934d(AbstractC20257e.f69329h, "Now monitoring [%s]", c20255c.toString());
                this.f69304b.startMonitoring(regionM58606a);
            }
        }
        this.f69306d.clear();
    }

    public boolean bindService(Intent intent, ServiceConnection serviceConnection, int i14) {
        this.f69310h = intent;
        this.f69305c.startService(intent);
        return this.f69305c.bindService(intent, serviceConnection, i14);
    }

    /* renamed from: d */
    public void m58616d() {
        C20144g.m57923a(AbstractC20257e.f69329h, "stopMonitoring()", new Object[0]);
        synchronized (this.f69306d) {
            try {
                if (this.f69307e) {
                    m58607a();
                    this.f69304b.unbind(this);
                    this.f69304b.removeMonitorNotifier(this);
                    if (this.f69309g != null) {
                        ((Application) this.f69305c.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f69309g);
                    }
                    this.f69307e = false;
                } else {
                    this.f69306d.clear();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public void didDetermineStateForRegion(int i14, Region region) {
        String str = AbstractC20257e.f69329h;
        C20144g.m57934d(str, "didDetermineStateForRegion(%d, %s)", Integer.valueOf(i14), region);
        if (!MarketingCloudSdk.isReady() && !MarketingCloudSdk.isInitializing()) {
            C20144g.m57937e(str, "MarketingCloudSdk#init must be called in your application's onCreate", new Object[0]);
            return;
        }
        final Intent intentPutExtra = new Intent(i14 == 1 ? AbstractC20257e.f69325d : AbstractC20257e.f69326e).putExtra(AbstractC20257e.f69327f, m58605a(region));
        if (!MarketingCloudSdk.isReady()) {
            MarketingCloudSdk.requestSdk(new MarketingCloudSdk.WhenReadyListener() { // from class: com.salesforce.marketingcloud.proximity.f
                @Override // com.salesforce.marketingcloud.MarketingCloudSdk.WhenReadyListener
                public final void ready(MarketingCloudSdk marketingCloudSdk) {
                    this.f69330a.m58608a(intentPutExtra, marketingCloudSdk);
                }
            });
        } else {
            Context context = this.f69305c;
            context.sendBroadcast(intentPutExtra.setPackage(context.getPackageName()));
        }
    }

    public void didEnterRegion(Region region) {
        C20144g.m57934d(AbstractC20257e.f69329h, "didEnterRegion(%s)", region);
    }

    public void didExitRegion(Region region) {
        C20144g.m57934d(AbstractC20257e.f69329h, "didExitRegion(%s)", region);
    }

    public Context getApplicationContext() {
        return this.f69305c;
    }

    public void onBeaconServiceConnect() {
        C20144g.m57923a(AbstractC20257e.f69329h, "onBeaconServiceConnect", new Object[0]);
        synchronized (this.f69306d) {
            this.f69309g = new BackgroundPowerSaver(this.f69305c);
            this.f69304b.addMonitorNotifier(this);
            this.f69307e = true;
            this.f69308f = false;
            m58613c();
        }
    }

    public void unbindService(ServiceConnection serviceConnection) {
        this.f69305c.unbindService(serviceConnection);
        this.f69305c.stopService(this.f69310h);
        this.f69307e = false;
        this.f69308f = false;
    }

    public C20253a(Context context, ProximityNotificationCustomizationOptions proximityNotificationCustomizationOptions) {
        this.f69303a = new C1737a();
        this.f69306d = new ArrayList();
        this.f69305c = context;
        BeaconManager instanceForApplication = BeaconManager.getInstanceForApplication(context);
        this.f69304b = instanceForApplication;
        this.f69311i = proximityNotificationCustomizationOptions;
        instanceForApplication.getBeaconParsers().add(new BeaconParser("iBeacon").setBeaconLayout(f69300j));
        instanceForApplication.setBackgroundScanPeriod(5000L);
        instanceForApplication.setBackgroundBetweenScanPeriod(ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY);
        instanceForApplication.addMonitorNotifier(this);
    }

    /* renamed from: a */
    private void m58607a() {
        String str = AbstractC20257e.f69329h;
        C20144g.m57934d(str, "clearAllMonitoredRegions", new Object[0]);
        if (this.f69303a.isEmpty()) {
            return;
        }
        C20144g.m57934d(str, "Stop monitoring %d BeaconRegions", Integer.valueOf(this.f69303a.size()));
        for (Region region : this.f69303a.values()) {
            if (region != null) {
                m58612b(region);
            }
        }
        this.f69303a.clear();
    }

    /* renamed from: b */
    public void m58615b(@NonNull List<C20255c> list) {
        C20144g.m57923a(AbstractC20257e.f69329h, "unmonitorBeaconRegions() - [%d regions]", Integer.valueOf(list.size()));
        if (list.isEmpty()) {
            return;
        }
        for (C20255c c20255c : list) {
            this.f69303a.remove(c20255c.m58632f());
            m58612b(m58606a(c20255c));
        }
    }

    /* renamed from: a */
    private void m58609a(ProximityNotificationCustomizationOptions proximityNotificationCustomizationOptions) {
        if (proximityNotificationCustomizationOptions != null) {
            C20252c c20252c = new C20252c(proximityNotificationCustomizationOptions.getSmallIconResId(), proximityNotificationCustomizationOptions.getChannelIdProvider());
            HashMap map = new HashMap();
            map.put("alert", "Searching for available beacons ...");
            map.put(NotificationMessage.NOTIF_KEY_ID, f69302l);
            Notification notificationM16316b = c20252c.setupNotificationBuilder(this.f69305c, C20159h.m58100a(map)).m16316b();
            if (this.f69304b.isAnyConsumerBound()) {
                return;
            }
            this.f69304b.enableForegroundServiceScanning(notificationM16316b, f69301k);
        }
    }

    /* renamed from: b */
    private void m58612b(Region region) {
        try {
            this.f69304b.stopMonitoring(region);
        } catch (Exception e14) {
            C20144g.m57924a(AbstractC20257e.f69329h, e14, "Failed to stop monitoring %s", region);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m58608a(Intent intent, MarketingCloudSdk marketingCloudSdk) {
        Context context = this.f69305c;
        context.sendBroadcast(intent.setPackage(context.getPackageName()));
    }

    /* renamed from: a */
    public void m58614a(@NonNull List<C20255c> list) {
        String str = AbstractC20257e.f69329h;
        C20144g.m57923a(str, "monitorBeaconRegions() - [%d regions]", Integer.valueOf(list.size()));
        m58609a(this.f69311i);
        this.f69304b.addMonitorNotifier(this);
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.f69306d) {
            try {
                this.f69306d.clear();
                this.f69306d.addAll(list);
                if (this.f69307e) {
                    m58613c();
                } else {
                    C20144g.m57934d(str, "Not yet connected.  Will register Beacons once complete.", new Object[0]);
                    if (!this.f69308f) {
                        m58611b();
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: a */
    private static C20255c m58605a(Region region) {
        try {
            return new C20255c(region.getUniqueId(), region.getId1().toString(), region.getId2().toInt(), region.getId3().toInt());
        } catch (Exception e14) {
            C20144g.m57928b(AbstractC20257e.f69329h, e14, "Unable to convert Region to BeaconRegion", new Object[0]);
            return null;
        }
    }

    /* renamed from: a */
    public static Region m58606a(C20255c c20255c) {
        return new Region(c20255c.m58632f(), Identifier.fromUuid(UUID.fromString(c20255c.m58631e())), Identifier.fromInt(c20255c.m58633g()), Identifier.fromInt(c20255c.m58634h()));
    }
}
