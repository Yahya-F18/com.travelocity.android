package p376ka;

import com.android.volley.VolleyError;

/* compiled from: DefaultRetryPolicy.java */
/* renamed from: ka.c */
/* loaded from: classes12.dex */
public class C38982c implements InterfaceC38992m {

    /* renamed from: a */
    public int f151066a;

    /* renamed from: b */
    public int f151067b;

    /* renamed from: c */
    public final int f151068c;

    /* renamed from: d */
    public final float f151069d;

    public C38982c() {
        this(2500, 1, 1.0f);
    }

    @Override // p376ka.InterfaceC38992m
    /* renamed from: a */
    public int mo116459a() {
        return this.f151067b;
    }

    @Override // p376ka.InterfaceC38992m
    /* renamed from: b */
    public void mo116460b(VolleyError volleyError) throws VolleyError {
        this.f151067b++;
        int i14 = this.f151066a;
        this.f151066a = i14 + ((int) (i14 * this.f151069d));
        if (!m116462d()) {
            throw volleyError;
        }
    }

    @Override // p376ka.InterfaceC38992m
    /* renamed from: c */
    public int mo116461c() {
        return this.f151066a;
    }

    /* renamed from: d */
    public boolean m116462d() {
        return this.f151067b <= this.f151068c;
    }

    public C38982c(int i14, int i15, float f14) {
        this.f151066a = i14;
        this.f151068c = i15;
        this.f151069d = f14;
    }
}
