package com.salesforce.marketingcloud.location;

import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.salesforce.marketingcloud.C20144g;
import java.util.List;

/* renamed from: com.salesforce.marketingcloud.location.d */
/* loaded from: classes11.dex */
class C20174d implements OnFailureListener {

    /* renamed from: e */
    static final String f68858e = C20144g.m57918a("GmsLocationProvider");

    /* renamed from: a */
    private final Context f68859a;

    /* renamed from: b */
    volatile boolean f68860b;

    /* renamed from: c */
    int f68861c;

    /* renamed from: d */
    String f68862d;

    /* renamed from: com.salesforce.marketingcloud.location.d$a */
    public class a implements OnCompleteListener<Void> {
        public a() {
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(@NonNull Task<Void> task) {
            C20144g.m57934d(C20174d.f68858e, "Location request completed.", new Object[0]);
            C20174d.this.f68860b = false;
        }
    }

    /* renamed from: com.salesforce.marketingcloud.location.d$b */
    public class b implements OnCompleteListener<Void> {
        public b() {
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(@NonNull Task<Void> task) {
            C20144g.m57934d(C20174d.f68858e, "Add Geofences request completed.", new Object[0]);
        }
    }

    public C20174d(Context context) throws IllegalStateException {
        this.f68859a = context;
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        int iIsGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(context);
        this.f68861c = iIsGooglePlayServicesAvailable;
        this.f68862d = googleApiAvailability.getErrorString(iIsGooglePlayServicesAvailable);
        int i14 = this.f68861c;
        if (i14 == 0 || googleApiAvailability.isUserResolvableError(i14)) {
            return;
        }
        int i15 = this.f68861c;
        throw new C20177g(i15, googleApiAvailability.getErrorString(i15));
    }

    /* renamed from: a */
    public void m58205a(C20172b... c20172bArr) throws SecurityException {
        if (c20172bArr == null || c20172bArr.length == 0) {
            C20144g.m57934d(f68858e, "No GeofenceRegions provided", new Object[0]);
            return;
        }
        PendingIntent pendingIntentM58179b = LocationReceiver.m58179b(this.f68859a);
        GeofencingRequest.Builder initialTrigger = new GeofencingRequest.Builder().setInitialTrigger(1);
        for (C20172b c20172b : c20172bArr) {
            C20144g.m57934d(f68858e, "Adding %s to geofence request", c20172b.m58195f());
            initialTrigger.addGeofence(m58202a(c20172b));
        }
        try {
            LocationServices.getGeofencingClient(this.f68859a).addGeofences(initialTrigger.build(), pendingIntentM58179b).addOnFailureListener(this).addOnCompleteListener(new b());
        } catch (SecurityException e14) {
            C20144g.m57928b(f68858e, e14, "ACCESS_FINE_LOCATION needed to request location.", new Object[0]);
            throw e14;
        }
    }

    /* renamed from: b */
    public String m58206b() {
        return this.f68862d;
    }

    /* renamed from: c */
    public int m58207c() {
        return this.f68861c;
    }

    /* renamed from: d */
    public boolean m58208d() {
        return this.f68861c == 0;
    }

    /* renamed from: e */
    public void m58209e() throws SecurityException {
        synchronized (this) {
            try {
                if (this.f68860b) {
                    C20144g.m57934d(f68858e, "Location request already being made.", new Object[0]);
                } else {
                    this.f68860b = true;
                    try {
                        LocationServices.getFusedLocationProviderClient(this.f68859a).requestLocationUpdates(LocationRequest.create().setNumUpdates(1).setPriority(100), LocationReceiver.m58180c(this.f68859a)).addOnFailureListener(this).addOnCompleteListener(new a());
                    } catch (SecurityException e14) {
                        C20144g.m57928b(f68858e, e14, "ACCESS_FINE_LOCATION needed to request location.", new Object[0]);
                        this.f68860b = false;
                        throw e14;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(@NonNull Exception exc) {
        C20144g.m57928b(f68858e, exc, "LocationServices failure", new Object[0]);
    }

    /* renamed from: a */
    public void m58203a() {
        LocationServices.getGeofencingClient(this.f68859a).removeGeofences(LocationReceiver.m58179b(this.f68859a)).addOnFailureListener(this);
    }

    /* renamed from: a */
    public void m58204a(List<String> list) {
        if (list == null || list.size() == 0) {
            C20144g.m57934d(f68858e, "No GeofenceRegions provided", new Object[0]);
        } else {
            LocationServices.getGeofencingClient(this.f68859a).removeGeofences(list).addOnFailureListener(this);
        }
    }

    /* renamed from: a */
    private static Geofence m58202a(@NonNull C20172b c20172b) {
        int i14 = (c20172b.m58199j() & 1) != 1 ? 0 : 1;
        if ((c20172b.m58199j() & 2) == 2) {
            i14 |= 2;
        }
        if ((c20172b.m58199j() & 4) == 4) {
            i14 |= 4;
        }
        return new Geofence.Builder().setRequestId(c20172b.m58195f()).setCircularRegion(c20172b.m58196g(), c20172b.m58197h(), c20172b.m58198i()).setTransitionTypes(i14).setExpirationDuration(-1L).build();
    }
}
