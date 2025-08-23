package nk3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.google.firebase.encoders.EncodingException;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.http.HttpConstants;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import mk3.C52410c;
import nk3.C55383d;
import ok3.AbstractC57841a;
import ok3.AbstractC57854n;
import ok3.AbstractC57855o;
import ok3.AbstractC57856p;
import ok3.AbstractC57857q;
import ok3.AbstractC57858r;
import ok3.AbstractC57859s;
import ok3.AbstractC57860t;
import ok3.AbstractC57861u;
import ok3.AbstractC57862v;
import ok3.AbstractC57863w;
import ok3.EnumC57864x;
import pk3.AbstractC60505i;
import pk3.C60504h;
import qk3.AbstractC62594f;
import qk3.AbstractC62595g;
import qk3.InterfaceC62601m;
import tk3.C72904a;
import uk3.C75883b;
import uk3.InterfaceC75882a;
import uk3.InterfaceC75884c;
import zk3.InterfaceC87970a;
import zn3.InterfaceC88075a;

/* compiled from: CctTransportBackend.java */
/* renamed from: nk3.d */
/* loaded from: classes10.dex */
public final class C55383d implements InterfaceC62601m {

    /* renamed from: a */
    public final InterfaceC88075a f219267a;

    /* renamed from: b */
    public final ConnectivityManager f219268b;

    /* renamed from: c */
    public final Context f219269c;

    /* renamed from: d */
    public final URL f219270d;

    /* renamed from: e */
    public final InterfaceC87970a f219271e;

    /* renamed from: f */
    public final InterfaceC87970a f219272f;

    /* renamed from: g */
    public final int f219273g;

    /* compiled from: CctTransportBackend.java */
    /* renamed from: nk3.d$a */
    public static final class a {

        /* renamed from: a */
        public final URL f219274a;

        /* renamed from: b */
        public final AbstractC57854n f219275b;

        /* renamed from: c */
        public final String f219276c;

        public a(URL url, AbstractC57854n abstractC57854n, String str) {
            this.f219274a = url;
            this.f219275b = abstractC57854n;
            this.f219276c = str;
        }

        /* renamed from: a */
        public a m172504a(URL url) {
            return new a(url, this.f219275b, this.f219276c);
        }
    }

    /* compiled from: CctTransportBackend.java */
    /* renamed from: nk3.d$b */
    public static final class b {

        /* renamed from: a */
        public final int f219277a;

        /* renamed from: b */
        public final URL f219278b;

        /* renamed from: c */
        public final long f219279c;

        public b(int i14, URL url, long j14) {
            this.f219277a = i14;
            this.f219278b = url;
            this.f219279c = j14;
        }
    }

    public C55383d(Context context, InterfaceC87970a interfaceC87970a, InterfaceC87970a interfaceC87970a2, int i14) {
        this.f219267a = AbstractC57854n.m181054b();
        this.f219269c = context;
        this.f219268b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f219270d = m172499n(C55380a.f219258c);
        this.f219271e = interfaceC87970a2;
        this.f219272f = interfaceC87970a;
        this.f219273g = i14;
    }

    /* renamed from: d */
    public static /* synthetic */ a m172491d(a aVar, b bVar) {
        URL url = bVar.f219278b;
        if (url == null) {
            return null;
        }
        C72904a.m229578a("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.m172504a(bVar.f219278b);
    }

    /* renamed from: f */
    public static String m172492f(Context context) {
        String simOperator = m172496k(context).getSimOperator();
        return simOperator != null ? simOperator : "";
    }

    /* renamed from: g */
    public static int m172493g(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return AbstractC57863w.b.UNKNOWN_MOBILE_SUBTYPE.m181070b();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return AbstractC57863w.b.COMBINED.m181070b();
        }
        if (AbstractC57863w.b.m181069a(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    /* renamed from: h */
    public static int m172494h(NetworkInfo networkInfo) {
        return networkInfo == null ? AbstractC57863w.c.NONE.m181072b() : networkInfo.getType();
    }

    /* renamed from: i */
    public static int m172495i(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e14) {
            C72904a.m229580c("CctTransportBackend", "Unable to find version code for package", e14);
            return -1;
        }
    }

    /* renamed from: k */
    public static TelephonyManager m172496k(Context context) {
        return (TelephonyManager) context.getSystemService(ULScreensKt.PHONE);
    }

    /* renamed from: l */
    public static long m172497l() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    /* renamed from: m */
    public static InputStream m172498m(InputStream inputStream, String str) throws IOException {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    /* renamed from: n */
    public static URL m172499n(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e14) {
            throw new IllegalArgumentException("Invalid url: " + str, e14);
        }
    }

    @Override // qk3.InterfaceC62601m
    /* renamed from: a */
    public AbstractC60505i mo172500a(AbstractC60505i abstractC60505i) {
        NetworkInfo activeNetworkInfo = this.f219268b.getActiveNetworkInfo();
        return abstractC60505i.m189040p().m189041a("sdk-version", Build.VERSION.SDK_INT).m189043c("model", Build.MODEL).m189043c("hardware", Build.HARDWARE).m189043c("device", Build.DEVICE).m189043c("product", Build.PRODUCT).m189043c("os-uild", Build.ID).m189043c("manufacturer", Build.MANUFACTURER).m189043c("fingerprint", Build.FINGERPRINT).m189042b("tz-offset", m172497l()).m189041a("net-type", m172494h(activeNetworkInfo)).m189041a("mobile-subtype", m172493g(activeNetworkInfo)).m189043c("country", Locale.getDefault().getCountry()).m189043c(C20314k.a.f69542n, Locale.getDefault().getLanguage()).m189043c("mcc_mnc", m172492f(this.f219269c)).m189043c("application_build", Integer.toString(m172495i(this.f219269c))).mo188997d();
    }

    @Override // qk3.InterfaceC62601m
    /* renamed from: b */
    public AbstractC62595g mo172501b(AbstractC62594f abstractC62594f) {
        AbstractC57854n abstractC57854nM172503j = m172503j(abstractC62594f);
        URL urlM172499n = this.f219270d;
        if (abstractC62594f.mo194843c() != null) {
            try {
                C55380a c55380aM172484c = C55380a.m172484c(abstractC62594f.mo194843c());
                strM172487d = c55380aM172484c.m172487d() != null ? c55380aM172484c.m172487d() : null;
                if (c55380aM172484c.m172488e() != null) {
                    urlM172499n = m172499n(c55380aM172484c.m172488e());
                }
            } catch (IllegalArgumentException unused) {
                return AbstractC62595g.m194854a();
            }
        }
        try {
            b bVar = (b) C75883b.m237874a(5, new a(urlM172499n, abstractC57854nM172503j, strM172487d), new InterfaceC75882a() { // from class: nk3.b
                @Override // uk3.InterfaceC75882a
                public final Object apply(Object obj) {
                    return this.f219266a.m172502e((C55383d.a) obj);
                }
            }, new InterfaceC75884c() { // from class: nk3.c
                @Override // uk3.InterfaceC75884c
                /* renamed from: a */
                public final Object mo172489a(Object obj, Object obj2) {
                    return C55383d.m172491d((C55383d.a) obj, (C55383d.b) obj2);
                }
            });
            int i14 = bVar.f219277a;
            if (i14 == 200) {
                return AbstractC62595g.m194856e(bVar.f219279c);
            }
            if (i14 < 500 && i14 != 404) {
                return i14 == 400 ? AbstractC62595g.m194855d() : AbstractC62595g.m194854a();
            }
            return AbstractC62595g.m194857f();
        } catch (IOException e14) {
            C72904a.m229580c("CctTransportBackend", "Could not make request to the backend", e14);
            return AbstractC62595g.m194857f();
        }
    }

    /* renamed from: e */
    public final b m172502e(a aVar) throws IOException {
        C72904a.m229582e("CctTransportBackend", "Making request to: %s", aVar.f219274a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f219274a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.f219273g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.3.0"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty(HttpConstants.Headers.CONTENT_TYPE, HttpConstants.ContentTypes.JSON);
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f219276c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f219267a.mo29341a(aVar.f219275b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    C72904a.m229582e("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    C72904a.m229578a("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField(HttpConstants.Headers.CONTENT_TYPE));
                    C72904a.m229578a("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamM172498m = m172498m(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            b bVar = new b(responseCode, null, AbstractC57862v.m181067b(new BufferedReader(new InputStreamReader(inputStreamM172498m))).mo181047c());
                            if (inputStreamM172498m != null) {
                                inputStreamM172498m.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } finally {
                        }
                    } catch (Throwable th4) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                            }
                        }
                        throw th4;
                    }
                } finally {
                }
            } catch (Throwable th6) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        } catch (EncodingException | IOException e14) {
            C72904a.m229580c("CctTransportBackend", "Couldn't encode request, returning with 400", e14);
            return new b(400, null, 0L);
        } catch (ConnectException | UnknownHostException e15) {
            C72904a.m229580c("CctTransportBackend", "Couldn't open connection, returning with 500", e15);
            return new b(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, null, 0L);
        }
    }

    /* renamed from: j */
    public final AbstractC57854n m172503j(AbstractC62594f abstractC62594f) {
        AbstractC57860t.a aVarM181062l;
        HashMap map = new HashMap();
        for (AbstractC60505i abstractC60505i : abstractC62594f.mo194842b()) {
            String strMo188995n = abstractC60505i.mo188995n();
            if (map.containsKey(strMo188995n)) {
                ((List) map.get(strMo188995n)).add(abstractC60505i);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(abstractC60505i);
                map.put(strMo188995n, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            AbstractC60505i abstractC60505i2 = (AbstractC60505i) ((List) entry.getValue()).get(0);
            AbstractC57861u.a aVarMo181040b = AbstractC57861u.m181063a().mo181044f(EnumC57864x.DEFAULT).mo181045g(this.f219272f.mo276702i()).mo181046h(this.f219271e.mo276702i()).mo181040b(AbstractC57855o.m181055a().mo180996c(AbstractC57855o.b.ANDROID_FIREBASE).mo180995b(AbstractC57841a.m180955a().mo180980m(Integer.valueOf(abstractC60505i2.m189037i("sdk-version"))).mo180977j(abstractC60505i2.m189036b("model")).mo180973f(abstractC60505i2.m189036b("hardware")).mo180971d(abstractC60505i2.m189036b("device")).mo180979l(abstractC60505i2.m189036b("product")).mo180978k(abstractC60505i2.m189036b("os-uild")).mo180975h(abstractC60505i2.m189036b("manufacturer")).mo180972e(abstractC60505i2.m189036b("fingerprint")).mo180970c(abstractC60505i2.m189036b("country")).mo180974g(abstractC60505i2.m189036b(C20314k.a.f69542n)).mo180976i(abstractC60505i2.m189036b("mcc_mnc")).mo180969b(abstractC60505i2.m189036b("application_build")).mo180968a()).mo180994a());
            try {
                aVarMo181040b.m181064i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                aVarMo181040b.m181065j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (AbstractC60505i abstractC60505i3 : (List) entry.getValue()) {
                C60504h c60504hMo188989e = abstractC60505i3.mo188989e();
                C52410c c52410cM189034b = c60504hMo188989e.m189034b();
                if (c52410cM189034b.equals(C52410c.m164858b("proto"))) {
                    aVarM181062l = AbstractC57860t.m181062l(c60504hMo188989e.m189033a());
                } else if (c52410cM189034b.equals(C52410c.m164858b(TypeaheadConstants.RESPONSE_FORMAT))) {
                    aVarM181062l = AbstractC57860t.m181061k(new String(c60504hMo188989e.m189033a(), Charset.forName("UTF-8")));
                } else {
                    C72904a.m229583f("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", c52410cM189034b);
                }
                aVarM181062l.mo181025d(abstractC60505i3.mo188990f()).mo181026e(abstractC60505i3.mo188996o()).mo181031j(abstractC60505i3.m189038j("tz-offset")).mo181028g(AbstractC57863w.m181068a().mo181052c(AbstractC57863w.c.m181071a(abstractC60505i3.m189037i("net-type"))).mo181051b(AbstractC57863w.b.m181069a(abstractC60505i3.m189037i("mobile-subtype"))).mo181050a());
                if (abstractC60505i3.mo188988d() != null) {
                    aVarM181062l.mo181024c(abstractC60505i3.mo188988d());
                }
                if (abstractC60505i3.mo188993l() != null) {
                    aVarM181062l.mo181023b(AbstractC57856p.m181056a().mo181000b(AbstractC57859s.m181059a().mo181012b(AbstractC57858r.m181058a().mo181009b(abstractC60505i3.mo188993l()).mo181008a()).mo181011a()).mo181001c(AbstractC57856p.b.EVENT_OVERRIDE).mo180999a());
                }
                if (abstractC60505i3.mo188991g() != null || abstractC60505i3.mo188992h() != null) {
                    AbstractC57857q.a aVarM181057a = AbstractC57857q.m181057a();
                    if (abstractC60505i3.mo188991g() != null) {
                        aVarM181057a.mo181005b(abstractC60505i3.mo188991g());
                    }
                    if (abstractC60505i3.mo188992h() != null) {
                        aVarM181057a.mo181006c(abstractC60505i3.mo188992h());
                    }
                    aVarM181062l.mo181027f(aVarM181057a.mo181004a());
                }
                arrayList3.add(aVarM181062l.mo181022a());
            }
            aVarMo181040b.mo181041c(arrayList3);
            arrayList2.add(aVarMo181040b.mo181039a());
        }
        return AbstractC57854n.m181053a(arrayList2);
    }

    public C55383d(Context context, InterfaceC87970a interfaceC87970a, InterfaceC87970a interfaceC87970a2) {
        this(context, interfaceC87970a, interfaceC87970a2, 130000);
    }
}
