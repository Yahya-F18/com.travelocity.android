package qq3;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.AsyncTask;
import com.iovation.mobile.android.FraudForceConfiguration;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import oq3.C58250b;
import pq3.C60886j;
import pq3.InterfaceC60879c;

/* renamed from: qq3.a */
/* loaded from: classes11.dex */
public class C62949a implements InterfaceC60879c {

    /* renamed from: d */
    public static List<Address> f251077d;

    /* renamed from: a */
    public C62950b f251078a;

    /* renamed from: b */
    public C60886j f251079b;

    /* renamed from: c */
    public Geocoder f251080c;

    /* renamed from: qq3.a$a */
    public class a extends AsyncTask<Location, Void, Void> {
        public a() {
        }

        @Override // android.os.AsyncTask
        public Void doInBackground(Location[] locationArr) {
            try {
                C62949a c62949a = C62949a.this;
                Geocoder geocoder = c62949a.f251080c;
                c62949a.f251078a.getClass();
                double latitude = C62950b.f251082d.getLatitude();
                C62949a.this.f251078a.getClass();
                C62949a.f251077d = geocoder.getFromLocation(latitude, C62950b.f251082d.getLongitude(), 1);
                return null;
            } catch (IOException e14) {
                C60886j c60886j = C62949a.this.f251079b;
                c60886j.f242406a.put("RGERR", e14.getMessage());
                return null;
            }
        }
    }

    public C62949a(C62950b c62950b) {
        this.f251078a = c62950b;
    }

    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "220d59";
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo55079b(android.content.Context r3, pq3.C60886j r4) {
        /*
            r2 = this;
            oq3.b r3 = oq3.C58250b.m182215a()
            com.iovation.mobile.android.FraudForceConfiguration r3 = r3.f231720a
            java.lang.String r0 = "RGEN"
            if (r3 == 0) goto L61
            boolean r3 = r3.f64767a
            if (r3 == 0) goto L61
            qq3.b r2 = r2.f251078a
            r2.getClass()
            android.location.Location r2 = qq3.C62950b.f251082d
            if (r2 == 0) goto L61
            java.lang.String r2 = "1"
            java.util.Map<java.lang.String, java.lang.String> r3 = r4.f242406a
            r3.put(r0, r2)
            java.util.List<android.location.Address> r2 = qq3.C62949a.f251077d
            if (r2 == 0) goto L60
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L60
            java.util.List<android.location.Address> r2 = qq3.C62949a.f251077d
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            android.location.Address r2 = (android.location.Address) r2
            java.lang.String r3 = r2.getCountryCode()
            if (r3 == 0) goto L42
            java.lang.String r3 = r2.getCountryCode()
            java.util.Map<java.lang.String, java.lang.String> r0 = r4.f242406a
            java.lang.String r1 = "GCC"
            r0.put(r1, r3)
        L42:
            java.lang.String r3 = r2.getAdminArea()
            if (r3 == 0) goto L53
            java.lang.String r3 = r2.getAdminArea()
            java.util.Map<java.lang.String, java.lang.String> r0 = r4.f242406a
            java.lang.String r1 = "RGST"
            r0.put(r1, r3)
        L53:
            java.lang.String r3 = r2.getLocality()
            if (r3 == 0) goto L60
            java.lang.String r2 = r2.getLocality()
            java.lang.String r0 = "RGCT"
            goto L63
        L60:
            return
        L61:
            java.lang.String r2 = "0"
        L63:
            java.util.Map<java.lang.String, java.lang.String> r3 = r4.f242406a
            r3.put(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qq3.C62949a.mo55079b(android.content.Context, pq3.j):void");
    }

    @Override // pq3.InterfaceC60879c
    /* renamed from: a */
    public void mo190255a(Context context, C60886j c60886j) {
        FraudForceConfiguration fraudForceConfiguration;
        this.f251079b = c60886j;
        this.f251080c = new Geocoder(context, Locale.US);
        C58250b c58250bM182215a = C58250b.m182215a();
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 && Geocoder.isPresent() && (fraudForceConfiguration = c58250bM182215a.f231720a) != null && fraudForceConfiguration.f64767a) {
            this.f251078a.getClass();
            if (C62950b.f251082d != null) {
                a aVar = new a();
                this.f251078a.getClass();
                aVar.execute(C62950b.f251082d);
            }
        }
    }
}
