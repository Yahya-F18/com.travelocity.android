package org.apache.commons.net.telnet;

/* loaded from: classes11.dex */
public class InvalidTelnetOptionException extends Exception {
    private static final long serialVersionUID = -2516777155928793597L;

    /* renamed from: d */
    public final int f231915d;

    /* renamed from: e */
    public final String f231916e;

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f231916e + ": " + this.f231915d;
    }
}
