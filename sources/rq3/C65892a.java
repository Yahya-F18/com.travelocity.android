package rq3;

import android.location.Location;
import android.location.LocationListener;
import android.location.OnNmeaMessageListener;
import android.os.Bundle;
import qq3.C62950b;

/* renamed from: rq3.a */
/* loaded from: classes11.dex */
public class C65892a implements LocationListener, OnNmeaMessageListener {

    /* renamed from: a */
    public final C62950b f264653a;

    public C65892a(C62950b c62950b) {
        this.f264653a = c62950b;
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        try {
            this.f264653a.m195938c(location);
        } catch (Exception unused) {
        }
    }

    @Override // android.location.OnNmeaMessageListener
    public void onNmeaMessage(String str, long j14) {
        this.f264653a.f251084b = 1;
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i14, Bundle bundle) {
    }
}
