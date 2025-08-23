package com.iovation.mobile.android.details;

import android.content.Context;
import oq3.C58250b;
import pq3.C60886j;
import pq3.InterfaceC60885i;

/* renamed from: com.iovation.mobile.android.details.RP */
/* loaded from: classes11.dex */
public class C19537RP implements InterfaceC60885i {

    /* renamed from: a */
    public C58250b f64771a;

    /* renamed from: b */
    public String[] f64772b = null;

    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "2aaec7";
    }

    /* renamed from: a */
    public native String m55077a(String[] strArr);

    /* renamed from: b */
    public native String m55078b(String[] strArr);

    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    public void mo55079b(Context context, C60886j c60886j) {
        if (this.f64771a == null) {
            this.f64771a = C58250b.m182215a();
        }
        String[] strArr = this.f64771a.f231721b.f231722a;
        if (strArr != null) {
            this.f64772b = strArr;
        }
        try {
            System.loadLibrary("are-detection");
            c60886j.f242406a.put("ROOT", m55077a(this.f64772b));
            c60886j.f242406a.put("SULOC", m55078b(this.f64772b));
        } catch (UnsatisfiedLinkError unused) {
            c60886j.f242406a.put("RTCLK", "1");
        }
    }
}
