package com.android.volley.toolbox;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: ByteArrayPool.java */
/* renamed from: com.android.volley.toolbox.c */
/* loaded from: classes12.dex */
public class C8655c {

    /* renamed from: e */
    public static final Comparator<byte[]> f43769e = new a();

    /* renamed from: a */
    public final List<byte[]> f43770a = new ArrayList();

    /* renamed from: b */
    public final List<byte[]> f43771b = new ArrayList(64);

    /* renamed from: c */
    public int f43772c = 0;

    /* renamed from: d */
    public final int f43773d;

    /* compiled from: ByteArrayPool.java */
    /* renamed from: com.android.volley.toolbox.c$a */
    public class a implements Comparator<byte[]> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    }

    public C8655c(int i14) {
        this.f43773d = i14;
    }

    /* renamed from: a */
    public synchronized byte[] m34934a(int i14) {
        for (int i15 = 0; i15 < this.f43771b.size(); i15++) {
            byte[] bArr = this.f43771b.get(i15);
            if (bArr.length >= i14) {
                this.f43772c -= bArr.length;
                this.f43771b.remove(i15);
                this.f43770a.remove(bArr);
                return bArr;
            }
        }
        return new byte[i14];
    }

    /* renamed from: b */
    public synchronized void m34935b(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f43773d) {
                this.f43770a.add(bArr);
                int iBinarySearch = Collections.binarySearch(this.f43771b, bArr, f43769e);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                this.f43771b.add(iBinarySearch, bArr);
                this.f43772c += bArr.length;
                m34936c();
            }
        }
    }

    /* renamed from: c */
    public final synchronized void m34936c() {
        while (this.f43772c > this.f43773d) {
            byte[] bArrRemove = this.f43770a.remove(0);
            this.f43771b.remove(bArrRemove);
            this.f43772c -= bArrRemove.length;
        }
    }
}
