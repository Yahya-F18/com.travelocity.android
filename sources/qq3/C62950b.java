package qq3;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Handler;
import android.os.Looper;
import pq3.C60886j;
import pq3.InterfaceC60879c;
import rq3.C65892a;

/* renamed from: qq3.b */
/* loaded from: classes11.dex */
public class C62950b implements InterfaceC60879c {

    /* renamed from: d */
    public static Location f251082d;

    /* renamed from: a */
    public Context f251083a;

    /* renamed from: b */
    public int f251084b = 0;

    /* renamed from: c */
    public LocationListener f251085c;

    /* renamed from: qq3.b$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ LocationManager f251086d;

        public a(LocationManager locationManager) {
            this.f251086d = locationManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f251086d.removeUpdates(C62950b.this.f251085c);
            } catch (Exception unused) {
            }
        }
    }

    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "a0535d";
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo55079b(android.content.Context r8, pq3.C60886j r9) {
        /*
            r7 = this;
            java.lang.String r0 = "network"
            java.lang.String r1 = "gps"
            java.lang.String r2 = "android.permission.ACCESS_FINE_LOCATION"
            int r2 = r8.checkCallingOrSelfPermission(r2)
            java.lang.String r3 = "LSEN"
            if (r2 != 0) goto Lcc
            java.lang.String r2 = "location"
            java.lang.Object r8 = r8.getSystemService(r2)
            android.location.LocationManager r8 = (android.location.LocationManager) r8
            r2 = 0
            boolean r4 = r8.isProviderEnabled(r1)     // Catch: java.lang.Exception -> L1c
            goto L1d
        L1c:
            r4 = r2
        L1d:
            boolean r2 = r8.isProviderEnabled(r0)     // Catch: java.lang.Exception -> L21
        L21:
            java.lang.String r5 = "TRUE"
            java.util.Map<java.lang.String, java.lang.String> r6 = r9.f242406a
            r6.put(r3, r5)
            java.lang.String r3 = "LSG"
            if (r4 == 0) goto L31
            if (r2 != 0) goto L31
            java.lang.String r2 = "GPS"
            goto L50
        L31:
            if (r4 != 0) goto L3e
            if (r2 == 0) goto L3e
            java.lang.String r1 = "NET"
            java.util.Map<java.lang.String, java.lang.String> r2 = r9.f242406a
            r2.put(r3, r1)
            r1 = r0
            goto L55
        L3e:
            if (r4 != 0) goto L4a
            if (r2 != 0) goto L4a
            java.lang.String r2 = "NONE"
            java.util.Map<java.lang.String, java.lang.String> r4 = r9.f242406a
            r4.put(r3, r2)
            goto L55
        L4a:
            if (r4 == 0) goto L55
            if (r2 == 0) goto L55
            java.lang.String r2 = "BOTH"
        L50:
            java.util.Map<java.lang.String, java.lang.String> r4 = r9.f242406a
            r4.put(r3, r2)
        L55:
            android.location.Location r2 = qq3.C62950b.f251082d
            if (r2 != 0) goto L5f
            android.location.Location r1 = r8.getLastKnownLocation(r1)     // Catch: java.lang.Exception -> L5f
            qq3.C62950b.f251082d = r1     // Catch: java.lang.Exception -> L5f
        L5f:
            android.location.Location r1 = qq3.C62950b.f251082d
            if (r1 != 0) goto L6e
            android.location.Location r8 = r8.getLastKnownLocation(r0)     // Catch: java.lang.Exception -> L69
            qq3.C62950b.f251082d = r8     // Catch: java.lang.Exception -> L69
        L69:
            android.location.Location r8 = qq3.C62950b.f251082d
            if (r8 != 0) goto L6e
            return
        L6e:
            android.location.Location r8 = qq3.C62950b.f251082d
            double r0 = r8.getLatitude()
            java.lang.String r8 = java.lang.Double.toString(r0)
            java.util.Map<java.lang.String, java.lang.String> r0 = r9.f242406a
            java.lang.String r1 = "LAT"
            r0.put(r1, r8)
            android.location.Location r8 = qq3.C62950b.f251082d
            double r0 = r8.getLongitude()
            java.lang.String r8 = java.lang.Double.toString(r0)
            java.util.Map<java.lang.String, java.lang.String> r0 = r9.f242406a
            java.lang.String r1 = "LON"
            r0.put(r1, r8)
            android.location.Location r8 = qq3.C62950b.f251082d
            double r0 = r8.getAltitude()
            java.lang.String r8 = java.lang.Double.toString(r0)
            java.util.Map<java.lang.String, java.lang.String> r0 = r9.f242406a
            java.lang.String r1 = "ALT"
            r0.put(r1, r8)
            android.location.Location r8 = qq3.C62950b.f251082d
            float r8 = r8.getAccuracy()
            java.lang.String r8 = java.lang.Float.toString(r8)
            java.util.Map<java.lang.String, java.lang.String> r0 = r9.f242406a
            java.lang.String r1 = "GLA"
            r0.put(r1, r8)
            android.location.Location r8 = qq3.C62950b.f251082d
            long r0 = r8.getTime()
            java.lang.String r8 = java.lang.Long.toString(r0)
            java.util.Map<java.lang.String, java.lang.String> r0 = r9.f242406a
            java.lang.String r1 = "GLD"
            r0.put(r1, r8)
            int r7 = r7.f251084b
            java.lang.String r7 = java.lang.Integer.toString(r7)
            java.lang.String r3 = "NMEA"
            goto Lce
        Lcc:
            java.lang.String r7 = "FALSE"
        Lce:
            java.util.Map<java.lang.String, java.lang.String> r8 = r9.f242406a
            r8.put(r3, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qq3.C62950b.mo55079b(android.content.Context, pq3.j):void");
    }

    /* renamed from: c */
    public void m195938c(Location location) {
        f251082d = location;
        if (location.getAccuracy() <= 100.0f) {
            LocationManager locationManager = (LocationManager) this.f251083a.getSystemService("location");
            try {
                LocationListener locationListener = this.f251085c;
                if (locationListener != null) {
                    locationManager.removeUpdates(locationListener);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // pq3.InterfaceC60879c
    /* renamed from: a */
    public void mo190255a(Context context, C60886j c60886j) {
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
            if (this.f251085c == null) {
                this.f251085c = new C65892a(this);
            }
            this.f251084b = 0;
            this.f251083a = context;
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null) {
                if (locationManager.isProviderEnabled("network")) {
                    try {
                        locationManager.requestLocationUpdates("network", 1000L, 100.0f, this.f251085c, looperMyLooper);
                    } catch (Exception unused) {
                    }
                }
                if (locationManager.isProviderEnabled("gps")) {
                    try {
                        locationManager.requestLocationUpdates("gps", 1000L, 100.0f, this.f251085c, looperMyLooper);
                    } catch (Exception unused2) {
                    }
                    LocationListener locationListener = this.f251085c;
                    if (locationListener instanceof OnNmeaMessageListener) {
                        try {
                            locationManager.addNmeaListener((OnNmeaMessageListener) locationListener);
                        } catch (Exception unused3) {
                        }
                    }
                }
                new Handler(looperMyLooper).postDelayed(new a(locationManager), 15000L);
            }
        }
    }
}
