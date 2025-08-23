package com.salesforce.marketingcloud.location;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofenceStatusCodes;
import com.google.android.gms.location.GeofencingEvent;
import com.google.android.gms.location.LocationResult;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.util.C20350f;
import com.salesforce.marketingcloud.util.C20354j;
import java.util.ArrayList;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes11.dex */
public class LocationReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private static final String f68841a = "com.salesforce.marketingcloud.LOCATION_UPDATE";

    /* renamed from: b */
    private static final String f68842b = "com.salesforce.marketingcloud.GEOFENCE_TRIGGERED";

    /* renamed from: c */
    private static final String f68843c = C20144g.m57918a("LocationReceiver");

    /* renamed from: a */
    public static boolean m58178a(Context context) {
        return C20350f.m59056a(context.getPackageManager(), new Intent(context, (Class<?>) LocationReceiver.class));
    }

    /* renamed from: b */
    public static PendingIntent m58179b(Context context) {
        return PendingIntent.getBroadcast(context, 1, new Intent(context, (Class<?>) LocationReceiver.class).setAction(f68842b), C20354j.m59080b(134217728));
    }

    /* renamed from: c */
    public static PendingIntent m58180c(Context context) {
        return PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) LocationReceiver.class).setAction(f68841a), C20354j.m59080b(134217728));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || intent.getAction() == null) {
            return;
        }
        String str = f68843c;
        C20144g.m57934d(str, "onReceive - %s", intent.getAction());
        if (!C20354j.m59077a(500L, 50L) || MarketingCloudSdk.getInstance() == null) {
            C20144g.m57937e(str, "MarketingCloudSdk#init must be called in your application's onCreate", new Object[0]);
            return;
        }
        String action = intent.getAction();
        action.getClass();
        if (action.equals(f68842b)) {
            m58176a(context, GeofencingEvent.fromIntent(intent));
        } else if (action.equals(f68841a)) {
            m58177a(context, LocationResult.extractResult(intent));
        }
    }

    /* renamed from: a */
    private static void m58176a(Context context, GeofencingEvent geofencingEvent) {
        if (geofencingEvent == null) {
            C20144g.m57934d(f68843c, "Geofencing event was null.", new Object[0]);
            return;
        }
        if (geofencingEvent.hasError()) {
            String statusCodeString = GeofenceStatusCodes.getStatusCodeString(geofencingEvent.getErrorCode());
            C20144g.m57923a(f68843c, "Geofencing event contained error: %s", statusCodeString);
            context.sendBroadcast(AbstractC20176f.m58211a(geofencingEvent.getErrorCode(), statusCodeString).setPackage(context.getPackageName()));
        } else {
            if (geofencingEvent.getTriggeringGeofences() == null || geofencingEvent.getTriggeringGeofences().isEmpty()) {
                C20144g.m57923a(f68843c, "GeofencingEvent without triggering geofences.", new Object[0]);
                return;
            }
            int geofenceTransition = geofencingEvent.getGeofenceTransition();
            C20144g.m57934d(f68843c, "Geofencing event transition: %d", Integer.valueOf(geofenceTransition));
            ArrayList arrayList = new ArrayList();
            for (Geofence geofence : geofencingEvent.getTriggeringGeofences()) {
                C20144g.m57934d(f68843c, "Triggered fence id: %s", geofence.getRequestId());
                arrayList.add(geofence.getRequestId());
            }
            context.sendBroadcast(AbstractC20176f.m58212a(m58175a(geofenceTransition), arrayList, geofencingEvent.getTriggeringLocation()).setPackage(context.getPackageName()));
        }
    }

    /* renamed from: a */
    private static void m58177a(Context context, LocationResult locationResult) {
        if (locationResult == null) {
            C20144g.m57934d(f68843c, "LocationResult was null.", new Object[0]);
            return;
        }
        Location lastLocation = locationResult.getLastLocation();
        if (lastLocation == null) {
            C20144g.m57934d(f68843c, "LastLocation was null.", new Object[0]);
        } else {
            context.sendBroadcast(AbstractC20176f.m58213a(lastLocation).setPackage(context.getPackageName()));
        }
    }

    /* renamed from: a */
    private static int m58175a(int i14) {
        int i15 = 1;
        if (i14 != 1) {
            i15 = 2;
            if (i14 != 2) {
                i15 = 4;
                if (i14 != 4) {
                    C20144g.m57934d(f68843c, "Unknown geofence transition %d", Integer.valueOf(i14));
                    return -1;
                }
            }
        }
        return i15;
    }
}
