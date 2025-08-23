package com.google.gson;

import java.math.BigInteger;
import java.util.Objects;
import op3.C58190g;

/* compiled from: JsonPrimitive.java */
/* renamed from: com.google.gson.o */
/* loaded from: classes10.dex */
public final class C19437o extends AbstractC19433k {

    /* renamed from: d */
    public final Object f64293d;

    public C19437o(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f64293d = bool;
    }

    /* renamed from: w */
    public static boolean m53980w(C19437o c19437o) {
        Object obj = c19437o.f64293d;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    /* renamed from: A */
    public boolean m53981A() {
        return this.f64293d instanceof String;
    }

    @Override // com.google.gson.AbstractC19433k
    /* renamed from: b */
    public boolean mo53945b() {
        return m53983v() ? ((Boolean) this.f64293d).booleanValue() : Boolean.parseBoolean(mo53949o());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C19437o.class != obj.getClass()) {
            return false;
        }
        C19437o c19437o = (C19437o) obj;
        if (this.f64293d == null) {
            return c19437o.f64293d == null;
        }
        if (m53980w(this) && m53980w(c19437o)) {
            return mo53948n().longValue() == c19437o.mo53948n().longValue();
        }
        Object obj2 = this.f64293d;
        if (!(obj2 instanceof Number) || !(c19437o.f64293d instanceof Number)) {
            return obj2.equals(c19437o.f64293d);
        }
        double dDoubleValue = mo53948n().doubleValue();
        double dDoubleValue2 = c19437o.mo53948n().doubleValue();
        return dDoubleValue == dDoubleValue2 || (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2));
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f64293d == null) {
            return 31;
        }
        if (m53980w(this)) {
            jDoubleToLongBits = mo53948n().longValue();
        } else {
            Object obj = this.f64293d;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(mo53948n().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    @Override // com.google.gson.AbstractC19433k
    /* renamed from: i */
    public int mo53946i() {
        return m53984y() ? mo53948n().intValue() : Integer.parseInt(mo53949o());
    }

    @Override // com.google.gson.AbstractC19433k
    /* renamed from: m */
    public long mo53947m() {
        return m53984y() ? mo53948n().longValue() : Long.parseLong(mo53949o());
    }

    @Override // com.google.gson.AbstractC19433k
    /* renamed from: n */
    public Number mo53948n() {
        Object obj = this.f64293d;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new C58190g((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    @Override // com.google.gson.AbstractC19433k
    /* renamed from: o */
    public String mo53949o() {
        Object obj = this.f64293d;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (m53984y()) {
            return mo53948n().toString();
        }
        if (m53983v()) {
            return ((Boolean) this.f64293d).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.f64293d.getClass());
    }

    /* renamed from: u */
    public double m53982u() {
        return m53984y() ? mo53948n().doubleValue() : Double.parseDouble(mo53949o());
    }

    /* renamed from: v */
    public boolean m53983v() {
        return this.f64293d instanceof Boolean;
    }

    /* renamed from: y */
    public boolean m53984y() {
        return this.f64293d instanceof Number;
    }

    public C19437o(Number number) {
        Objects.requireNonNull(number);
        this.f64293d = number;
    }

    public C19437o(String str) {
        Objects.requireNonNull(str);
        this.f64293d = str;
    }

    public C19437o(Character ch4) {
        Objects.requireNonNull(ch4);
        this.f64293d = ch4.toString();
    }
}
