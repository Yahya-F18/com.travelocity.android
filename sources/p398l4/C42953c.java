package p398l4;

import java.nio.ByteBuffer;

/* compiled from: Table.java */
/* renamed from: l4.c */
/* loaded from: classes.dex */
public class C42953c {

    /* renamed from: a */
    public int f171229a;

    /* renamed from: b */
    public ByteBuffer f171230b;

    /* renamed from: c */
    public int f171231c;

    /* renamed from: d */
    public int f171232d;

    /* renamed from: e */
    public AbstractC42954d f171233e = AbstractC42954d.m135514a();

    /* renamed from: a */
    public int m135509a(int i14) {
        return i14 + this.f171230b.getInt(i14);
    }

    /* renamed from: b */
    public int m135510b(int i14) {
        if (i14 < this.f171232d) {
            return this.f171230b.getShort(this.f171231c + i14);
        }
        return 0;
    }

    /* renamed from: c */
    public void m135511c(int i14, ByteBuffer byteBuffer) {
        this.f171230b = byteBuffer;
        if (byteBuffer == null) {
            this.f171229a = 0;
            this.f171231c = 0;
            this.f171232d = 0;
        } else {
            this.f171229a = i14;
            int i15 = i14 - byteBuffer.getInt(i14);
            this.f171231c = i15;
            this.f171232d = this.f171230b.getShort(i15);
        }
    }

    /* renamed from: d */
    public int m135512d(int i14) {
        int i15 = i14 + this.f171229a;
        return i15 + this.f171230b.getInt(i15) + 4;
    }

    /* renamed from: e */
    public int m135513e(int i14) {
        int i15 = i14 + this.f171229a;
        return this.f171230b.getInt(i15 + this.f171230b.getInt(i15));
    }
}
