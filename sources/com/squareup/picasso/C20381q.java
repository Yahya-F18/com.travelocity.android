package com.squareup.picasso;

import android.graphics.Bitmap;
import android.net.NetworkInfo;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.squareup.picasso.AbstractC20387w;
import com.squareup.picasso.C20383s;
import com.squareup.picasso.Downloader;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: NetworkRequestHandler.java */
/* renamed from: com.squareup.picasso.q */
/* loaded from: classes11.dex */
public class C20381q extends AbstractC20387w {

    /* renamed from: a */
    public final Downloader f69823a;

    /* renamed from: b */
    public final C20389y f69824b;

    /* compiled from: NetworkRequestHandler.java */
    /* renamed from: com.squareup.picasso.q$a */
    public static class a extends IOException {
        public a(String str) {
            super(str);
        }
    }

    public C20381q(Downloader downloader, C20389y c20389y) {
        this.f69823a = downloader;
        this.f69824b = c20389y;
    }

    @Override // com.squareup.picasso.AbstractC20387w
    /* renamed from: c */
    public boolean mo59140c(C20385u c20385u) {
        String scheme = c20385u.f69869d.getScheme();
        return "http".equals(scheme) || CarSearchUrlQueryParams.SCHEME_HTTPS.equals(scheme);
    }

    @Override // com.squareup.picasso.AbstractC20387w
    /* renamed from: e */
    public int mo59221e() {
        return 2;
    }

    @Override // com.squareup.picasso.AbstractC20387w
    /* renamed from: f */
    public AbstractC20387w.a mo59141f(C20385u c20385u, int i14) throws IOException {
        Downloader.C20359a c20359aMo59118a = this.f69823a.mo59118a(c20385u.f69869d, c20385u.f69868c);
        if (c20359aMo59118a == null) {
            return null;
        }
        C20383s.e eVar = c20359aMo59118a.f69730c ? C20383s.e.DISK : C20383s.e.NETWORK;
        Bitmap bitmapM59119a = c20359aMo59118a.m59119a();
        if (bitmapM59119a != null) {
            return new AbstractC20387w.a(bitmapM59119a, eVar);
        }
        InputStream inputStreamM59121c = c20359aMo59118a.m59121c();
        if (inputStreamM59121c == null) {
            return null;
        }
        if (eVar == C20383s.e.DISK && c20359aMo59118a.m59120b() == 0) {
            C20369e0.m59179f(inputStreamM59121c);
            throw new a("Received response with 0 content-length header.");
        }
        if (eVar == C20383s.e.NETWORK && c20359aMo59118a.m59120b() > 0) {
            this.f69824b.m59303f(c20359aMo59118a.m59120b());
        }
        return new AbstractC20387w.a(inputStreamM59121c, eVar);
    }

    @Override // com.squareup.picasso.AbstractC20387w
    /* renamed from: h */
    public boolean mo59222h(boolean z14, NetworkInfo networkInfo) {
        return networkInfo == null || networkInfo.isConnected();
    }

    @Override // com.squareup.picasso.AbstractC20387w
    /* renamed from: i */
    public boolean mo59223i() {
        return true;
    }
}
