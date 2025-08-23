package androidx.constraintlayout.core.parser;

import p593s2.C67054c;

/* loaded from: classes.dex */
public class CLParsingException extends Exception {

    /* renamed from: d */
    public final String f20419d;

    /* renamed from: e */
    public final int f20420e;

    /* renamed from: f */
    public final String f20421f;

    public CLParsingException(String str, C67054c c67054c) {
        this.f20419d = str;
        if (c67054c != null) {
            this.f20421f = c67054c.m210235m();
            this.f20420e = c67054c.m210234l();
        } else {
            this.f20421f = "unknown";
            this.f20420e = 0;
        }
    }

    /* renamed from: a */
    public String m15804a() {
        return this.f20419d + " (" + this.f20421f + " at line " + this.f20420e + ")";
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "CLParsingException (" + hashCode() + ") : " + m15804a();
    }
}
