package tq3;

import android.net.Uri;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.squareup.picasso.Downloader;
import com.squareup.picasso.EnumC20380p;
import java.io.IOException;
import okhttp3.Cache;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: OkHttp3Downloader.java */
/* renamed from: tq3.a */
/* loaded from: classes11.dex */
public final class C74021a implements Downloader {

    /* renamed from: a */
    public final Call.Factory f299064a;

    /* renamed from: b */
    public final Cache f299065b;

    public C74021a(OkHttpClient okHttpClient) {
        this.f299064a = okHttpClient;
        this.f299065b = okHttpClient.cache();
    }

    @Override // com.squareup.picasso.Downloader
    /* renamed from: a */
    public Downloader.C20359a mo59118a(Uri uri, int i14) throws IOException {
        CacheControl cacheControlBuild;
        if (i14 == 0) {
            cacheControlBuild = null;
        } else if (EnumC20380p.m59218a(i14)) {
            cacheControlBuild = CacheControl.FORCE_CACHE;
        } else {
            CacheControl.Builder builder = new CacheControl.Builder();
            if (!EnumC20380p.m59219b(i14)) {
                builder.noCache();
            }
            if (!EnumC20380p.m59220i(i14)) {
                builder.noStore();
            }
            cacheControlBuild = builder.build();
        }
        Request.Builder builderUrl = new Request.Builder().url(uri.toString());
        if (cacheControlBuild != null) {
            builderUrl.cacheControl(cacheControlBuild);
        }
        Response responseExecute = FirebasePerfOkHttpClient.execute(this.f299064a.newCall(builderUrl.build()));
        int iCode = responseExecute.code();
        if (iCode < 300) {
            boolean z14 = responseExecute.cacheResponse() != null;
            ResponseBody responseBodyBody = responseExecute.body();
            return new Downloader.C20359a(responseBodyBody.byteStream(), z14, responseBodyBody.getContentLength());
        }
        responseExecute.body().close();
        throw new Downloader.ResponseException(iCode + " " + responseExecute.message(), i14, iCode);
    }
}
