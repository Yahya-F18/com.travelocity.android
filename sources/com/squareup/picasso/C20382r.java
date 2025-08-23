package com.squareup.picasso;

import android.content.Context;
import android.net.Uri;
import com.squareup.picasso.Downloader;
import cr3.AbstractC20581x;
import cr3.C20560c;
import cr3.C20561d;
import cr3.C20576s;
import cr3.C20578u;
import cr3.C20580w;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: OkHttpDownloader.java */
/* renamed from: com.squareup.picasso.r */
/* loaded from: classes11.dex */
public class C20382r implements Downloader {

    /* renamed from: a */
    public final C20576s f69825a;

    public C20382r(Context context) {
        this(C20369e0.m59180g(context));
    }

    /* renamed from: b */
    public static C20576s m59224b() {
        C20576s c20576s = new C20576s();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c20576s.m60241D(15000L, timeUnit);
        c20576s.m60242E(20000L, timeUnit);
        c20576s.m60243F(20000L, timeUnit);
        return c20576s;
    }

    @Override // com.squareup.picasso.Downloader
    /* renamed from: a */
    public Downloader.C20359a mo59118a(Uri uri, int i14) throws IOException {
        C20561d c20561dM60104a;
        if (i14 == 0) {
            c20561dM60104a = null;
        } else if (EnumC20380p.m59218a(i14)) {
            c20561dM60104a = C20561d.f70656n;
        } else {
            C20561d.b bVar = new C20561d.b();
            if (!EnumC20380p.m59219b(i14)) {
                bVar.m60106c();
            }
            if (!EnumC20380p.m59220i(i14)) {
                bVar.m60107d();
            }
            c20561dM60104a = bVar.m60104a();
        }
        C20578u.b bVarM60305n = new C20578u.b().m60305n(uri.toString());
        if (c20561dM60104a != null) {
            bVarM60305n.m60299h(c20561dM60104a);
        }
        C20580w c20580wM60110b = this.f69825a.m60239B(bVarM60305n.m60298g()).m60110b();
        int iM60320o = c20580wM60110b.m60320o();
        if (iM60320o < 300) {
            boolean z14 = c20580wM60110b.m60318m() != null;
            AbstractC20581x abstractC20581xM60316k = c20580wM60110b.m60316k();
            return new Downloader.C20359a(abstractC20581xM60316k.m60355a(), z14, abstractC20581xM60316k.mo60085b());
        }
        c20580wM60110b.m60316k().close();
        throw new Downloader.ResponseException(iM60320o + " " + c20580wM60110b.m60325t(), i14, iM60320o);
    }

    public C20382r(File file) {
        this(file, C20369e0.m59174a(file));
    }

    public C20382r(File file, long j14) {
        this(m59224b());
        try {
            this.f69825a.m60240C(new C20560c(file, j14));
        } catch (IOException unused) {
        }
    }

    public C20382r(C20576s c20576s) {
        this.f69825a = c20576s;
    }
}
