package bj3;

import com.salesforce.marketingcloud.storage.InterfaceC20301b;

/* compiled from: JsonToken.java */
/* renamed from: bj3.j */
/* loaded from: classes9.dex */
public enum EnumC6659j {
    NOT_AVAILABLE(null, -1),
    START_OBJECT("{", 1),
    END_OBJECT("}", 2),
    START_ARRAY("[", 3),
    END_ARRAY("]", 4),
    FIELD_NAME(null, 5),
    VALUE_EMBEDDED_OBJECT(null, 12),
    VALUE_STRING(null, 6),
    VALUE_NUMBER_INT(null, 7),
    VALUE_NUMBER_FLOAT(null, 8),
    VALUE_TRUE(InterfaceC20301b.a.f69438p, 9),
    VALUE_FALSE("false", 10),
    VALUE_NULL("null", 11);


    /* renamed from: d */
    public final String f34991d;

    /* renamed from: e */
    public final char[] f34992e;

    /* renamed from: f */
    public final byte[] f34993f;

    /* renamed from: g */
    public final int f34994g;

    /* renamed from: h */
    public final boolean f34995h;

    /* renamed from: i */
    public final boolean f34996i;

    /* renamed from: j */
    public final boolean f34997j;

    /* renamed from: k */
    public final boolean f34998k;

    /* renamed from: l */
    public final boolean f34999l;

    EnumC6659j(String str, int i14) {
        boolean z14 = false;
        if (str == null) {
            this.f34991d = null;
            this.f34992e = null;
            this.f34993f = null;
        } else {
            this.f34991d = str;
            char[] charArray = str.toCharArray();
            this.f34992e = charArray;
            int length = charArray.length;
            this.f34993f = new byte[length];
            for (int i15 = 0; i15 < length; i15++) {
                this.f34993f[i15] = (byte) this.f34992e[i15];
            }
        }
        this.f34994g = i14;
        this.f34998k = i14 == 10 || i14 == 9;
        this.f34997j = i14 == 7 || i14 == 8;
        boolean z15 = i14 == 1 || i14 == 3;
        this.f34995h = z15;
        boolean z16 = i14 == 2 || i14 == 4;
        this.f34996i = z16;
        if (!z15 && !z16 && i14 != 5 && i14 != -1) {
            z14 = true;
        }
        this.f34999l = z14;
    }

    /* renamed from: a */
    public final char[] m28957a() {
        return this.f34992e;
    }

    /* renamed from: b */
    public final String m28958b() {
        return this.f34991d;
    }

    /* renamed from: i */
    public final int m28959i() {
        return this.f34994g;
    }

    /* renamed from: l */
    public final boolean m28960l() {
        return this.f34997j;
    }

    /* renamed from: m */
    public final boolean m28961m() {
        return this.f34999l;
    }

    /* renamed from: p */
    public final boolean m28962p() {
        return this.f34996i;
    }

    /* renamed from: q */
    public final boolean m28963q() {
        return this.f34995h;
    }
}
