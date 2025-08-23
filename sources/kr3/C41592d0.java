package kr3;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Process;

/* compiled from: TestManager.java */
/* renamed from: kr3.d0 */
/* loaded from: classes11.dex */
public class C41592d0 {

    /* renamed from: a */
    public final Context f165326a;

    /* renamed from: b */
    public final InterfaceC41599i f165327b;

    /* renamed from: c */
    public final a f165328c;

    /* compiled from: TestManager.java */
    /* renamed from: kr3.d0$a */
    public static class a {
        /* renamed from: a */
        public void m131094a() {
            Process.killProcess(Process.myPid());
        }
    }

    public C41592d0(Context context, InterfaceC41599i interfaceC41599i, a aVar) {
        this.f165326a = context;
        this.f165327b = interfaceC41599i;
        this.f165328c = aVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m131088a(android.content.Intent r7) {
        /*
            r6 = this;
            android.net.Uri r7 = r7.getData()
            if (r7 != 0) goto L8
            goto L86
        L8:
            java.lang.String r0 = "btn_test_echo"
            java.lang.String r0 = r7.getQueryParameter(r0)
            java.util.List r7 = r7.getPathSegments()
            if (r7 == 0) goto L79
            int r1 = r7.size()
            r2 = 2
            if (r1 != r2) goto L79
            java.lang.String r1 = "action"
            r3 = 0
            java.lang.Object r4 = r7.get(r3)
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L79
            r0 = 1
            java.lang.Object r7 = r7.get(r0)
            java.lang.String r7 = (java.lang.String) r7
            r7.getClass()
            int r1 = r7.hashCode()
            java.lang.String r4 = "get-token"
            r5 = -1
            switch(r1) {
                case -1094558007: goto L5b;
                case -283966270: goto L52;
                case 3482191: goto L49;
                case 351608024: goto L3e;
                default: goto L3c;
            }
        L3c:
            r2 = r5
            goto L65
        L3e:
            java.lang.String r0 = "version"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L47
            goto L3c
        L47:
            r2 = 3
            goto L65
        L49:
            java.lang.String r0 = "quit"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L65
            goto L3c
        L52:
            boolean r7 = r7.equals(r4)
            if (r7 != 0) goto L59
            goto L3c
        L59:
            r2 = r0
            goto L65
        L5b:
            java.lang.String r0 = "test-post-install"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L64
            goto L3c
        L64:
            r2 = r3
        L65:
            switch(r2) {
                case 0: goto L75;
                case 1: goto L71;
                case 2: goto L6d;
                case 3: goto L69;
                default: goto L68;
            }
        L68:
            goto L86
        L69:
            r6.m131090c()
            return
        L6d:
            r6.m131089b()
            return
        L71:
            r6.m131092e(r4)
            return
        L75:
            r6.m131091d()
            return
        L79:
            java.lang.String r7 = "true"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L86
            java.lang.String r7 = "echo"
            r6.m131092e(r7)
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kr3.C41592d0.m131088a(android.content.Intent):void");
    }

    /* renamed from: b */
    public final void m131089b() {
        if (m131093f(new Uri.Builder().scheme("button-brand-test").authority("action-response").appendPath("quit").build())) {
            this.f165328c.m131094a();
        }
    }

    /* renamed from: c */
    public final void m131090c() {
        m131093f(new Uri.Builder().scheme("button-brand-test").authority("action-response").appendPath("version").appendQueryParameter("version", "1.6.1").build());
    }

    /* renamed from: d */
    public final void m131091d() {
        m131093f(new Uri.Builder().scheme("button-brand-test").authority("action-response").appendPath("test-post-install").appendQueryParameter("success", String.valueOf(this.f165327b.mo131123e())).build());
    }

    /* renamed from: e */
    public final void m131092e(String str) {
        m131093f(new Uri.Builder().scheme("button-brand-test").authority("action-response").appendPath(str).appendQueryParameter("btn_ref", this.f165327b.mo131124f()).build());
    }

    /* renamed from: f */
    public final boolean m131093f(Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.setPackage("com.usebutton.brandtest");
        intent.setFlags(536870912);
        try {
            this.f165326a.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }
}
