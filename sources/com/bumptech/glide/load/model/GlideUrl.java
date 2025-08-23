package com.bumptech.glide.load.model;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import ce0.InterfaceC8013e;
import ie0.InterfaceC34156h;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;
import xe0.C82587k;

/* loaded from: classes17.dex */
public class GlideUrl implements InterfaceC8013e {

    /* renamed from: b */
    public final InterfaceC34156h f44112b;

    /* renamed from: c */
    public final URL f44113c;

    /* renamed from: d */
    public String f44114d;

    /* renamed from: e */
    public URL f44115e;

    /* renamed from: f */
    public volatile byte[] f44116f;

    /* renamed from: g */
    public int f44117g;
    private final String stringUrl;

    public GlideUrl(URL url) {
        this(url, InterfaceC34156h.f129705b);
    }

    @Override // ce0.InterfaceC8013e
    /* renamed from: a */
    public void mo33010a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(m35307d());
    }

    /* renamed from: c */
    public String m35306c() {
        String str = this.stringUrl;
        return str != null ? str : ((URL) C82587k.m260876d(this.f44113c)).toString();
    }

    /* renamed from: d */
    public final byte[] m35307d() {
        if (this.f44116f == null) {
            this.f44116f = m35306c().getBytes(InterfaceC8013e.f41267a);
        }
        return this.f44116f;
    }

    /* renamed from: e */
    public Map<String, String> m35308e() {
        return this.f44112b.mo101778a();
    }

    @Override // ce0.InterfaceC8013e
    public boolean equals(Object obj) {
        if (obj instanceof GlideUrl) {
            GlideUrl glideUrl = (GlideUrl) obj;
            if (m35306c().equals(glideUrl.m35306c()) && this.f44112b.equals(glideUrl.f44112b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final String m35309f() {
        if (TextUtils.isEmpty(this.f44114d)) {
            String string = this.stringUrl;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) C82587k.m260876d(this.f44113c)).toString();
            }
            this.f44114d = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f44114d;
    }

    /* renamed from: g */
    public final URL m35310g() throws MalformedURLException {
        if (this.f44115e == null) {
            this.f44115e = new URL(m35309f());
        }
        return this.f44115e;
    }

    /* renamed from: h */
    public URL m35311h() throws MalformedURLException {
        return m35310g();
    }

    @Override // ce0.InterfaceC8013e
    public int hashCode() {
        if (this.f44117g == 0) {
            int iHashCode = m35306c().hashCode();
            this.f44117g = iHashCode;
            this.f44117g = (iHashCode * 31) + this.f44112b.hashCode();
        }
        return this.f44117g;
    }

    public String toString() {
        return m35306c();
    }

    public GlideUrl(String str) {
        this(str, InterfaceC34156h.f129705b);
    }

    public GlideUrl(URL url, InterfaceC34156h interfaceC34156h) {
        this.f44113c = (URL) C82587k.m260876d(url);
        this.stringUrl = null;
        this.f44112b = (InterfaceC34156h) C82587k.m260876d(interfaceC34156h);
    }

    public GlideUrl(String str, InterfaceC34156h interfaceC34156h) {
        this.f44113c = null;
        this.stringUrl = C82587k.m260874b(str);
        this.f44112b = (InterfaceC34156h) C82587k.m260876d(interfaceC34156h);
    }
}
