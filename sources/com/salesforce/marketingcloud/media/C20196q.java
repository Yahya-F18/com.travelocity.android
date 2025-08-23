package com.salesforce.marketingcloud.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.media.AbstractC20200u;
import com.salesforce.marketingcloud.media.C20194o;
import com.salesforce.marketingcloud.media.C20198s;
import com.salesforce.marketingcloud.util.C20349e;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.media.q */
/* loaded from: classes11.dex */
public class C20196q extends AbstractC20200u {

    /* renamed from: b */
    private static final String f68980b = C20144g.m57918a("NetworkRequestHandler");

    /* renamed from: a */
    private final C20197r f68981a;

    public C20196q(C20197r c20197r) {
        this.f68981a = c20197r;
    }

    @Override // com.salesforce.marketingcloud.media.AbstractC20200u
    /* renamed from: a */
    public boolean mo58264a(C20198s c20198s) {
        try {
            String lowerCase = c20198s.f68987a.getScheme().toLowerCase(Locale.ENGLISH);
            return "http".equalsIgnoreCase(lowerCase) || CarSearchUrlQueryParams.SCHEME_HTTPS.equalsIgnoreCase(lowerCase);
        } catch (Exception e14) {
            C20144g.m57928b(f68980b, e14, "Unable to get scheme from request.", new Object[0]);
            return false;
        }
    }

    @Override // com.salesforce.marketingcloud.media.AbstractC20200u
    /* renamed from: a */
    public void mo58263a(C20194o c20194o, C20198s c20198s, AbstractC20200u.a aVar) throws Throwable {
        HttpsURLConnection httpsURLConnection;
        String string = c20198s.f68987a.toString();
        Bitmap bitmapM58302a = m58302a(string, c20198s);
        if (bitmapM58302a != null) {
            aVar.mo58285a(new AbstractC20200u.b(bitmapM58302a, C20194o.b.DISK));
            return;
        }
        C20144g.m57923a("IMAGE", "Starting network request for image", new Object[0]);
        HttpURLConnection.setFollowRedirects(true);
        HttpsURLConnection httpsURLConnection2 = null;
        try {
            try {
                httpsURLConnection = (HttpsURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(string).openConnection()));
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e14) {
            e = e14;
        }
        try {
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setConnectTimeout(30000);
            httpsURLConnection.setRequestMethod("GET");
            InputStream inputStream = httpsURLConnection.getInputStream();
            if (C20198s.b.m58325c(c20198s.f68990d)) {
                byte[] bArrM59052a = C20349e.m59052a(inputStream);
                C20349e.m59047a((Closeable) inputStream);
                this.f68981a.m58307a(string, new ByteArrayInputStream(bArrM59052a));
                inputStream = new ByteArrayInputStream(bArrM59052a);
            }
            Bitmap bitmapM58339a = AbstractC20200u.m58339a(inputStream, c20198s);
            C20349e.m59047a((Closeable) inputStream);
            aVar.mo58285a(new AbstractC20200u.b(bitmapM58339a, C20194o.b.NETWORK));
            httpsURLConnection.disconnect();
        } catch (Exception e15) {
            e = e15;
            httpsURLConnection2 = httpsURLConnection;
            C20144g.m57928b("IMAGE", e, "Image network error for URL: %s", string);
            aVar.mo58286a(e);
            if (httpsURLConnection2 != null) {
                httpsURLConnection2.disconnect();
            }
        } catch (Throwable th5) {
            th = th5;
            httpsURLConnection2 = httpsURLConnection;
            if (httpsURLConnection2 != null) {
                httpsURLConnection2.disconnect();
            }
            throw th;
        }
    }

    /* renamed from: a */
    private Bitmap m58302a(String str, C20198s c20198s) throws IOException {
        InputStream inputStreamM58305a = this.f68981a.m58305a(str);
        Bitmap bitmapM58339a = null;
        if (inputStreamM58305a != null) {
            try {
                bitmapM58339a = AbstractC20200u.m58339a(inputStreamM58305a, c20198s);
                C20349e.m59047a((Closeable) inputStreamM58305a);
                return bitmapM58339a;
            } catch (Exception e14) {
                C20144g.m57924a(f68980b, e14, "Failed to decode cache into Bitmap.", new Object[0]);
            }
        }
        return bitmapM58339a;
    }
}
