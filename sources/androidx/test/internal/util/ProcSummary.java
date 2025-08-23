package androidx.test.internal.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes12.dex */
public final class ProcSummary {

    /* renamed from: a */
    public final String f26398a;

    /* renamed from: b */
    public final String f26399b;

    /* renamed from: c */
    public final String f26400c;

    /* renamed from: d */
    public final String f26401d;

    /* renamed from: e */
    public final String f26402e;

    /* renamed from: f */
    public final long f26403f;

    public static class Builder {

        /* renamed from: a */
        public String f26404a;

        /* renamed from: b */
        public String f26405b;

        /* renamed from: c */
        public String f26406c;

        /* renamed from: d */
        public String f26407d;

        /* renamed from: e */
        public long f26408e;

        /* renamed from: f */
        public String f26409f;

        /* renamed from: g */
        public ProcSummary m22936g() {
            return new ProcSummary(this);
        }

        /* renamed from: h */
        public Builder m22937h(String str) {
            this.f26407d = str;
            return this;
        }

        /* renamed from: i */
        public Builder m22938i(String str) {
            this.f26404a = str;
            return this;
        }

        /* renamed from: j */
        public Builder m22939j(String str) throws NumberFormatException {
            try {
                Integer.parseInt(str);
                this.f26409f = str;
                return this;
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException("not a pid: " + str);
            }
        }

        /* renamed from: k */
        public Builder m22940k(String str) throws NumberFormatException {
            try {
                Integer.parseInt(str);
                this.f26405b = str;
                return this;
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException("not a pid: " + str);
            }
        }

        /* renamed from: l */
        public Builder m22941l(String str) throws NumberFormatException {
            try {
                Integer.parseInt(str);
                this.f26406c = str;
                return this;
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException("not a uid: " + str);
            }
        }

        /* renamed from: m */
        public Builder m22942m(long j14) {
            this.f26408e = j14;
            return this;
        }
    }

    public static class SummaryException extends RuntimeException {
        public SummaryException(String str, Throwable th4) {
            super(str, th4);
        }
    }

    /* renamed from: a */
    public static ProcSummary m22927a(String str, String str2, String str3) {
        String[] strArrSplit = str.substring(str.lastIndexOf(41) + 2).split(" ", -1);
        String strSubstring = str2.substring(str2.indexOf("\nUid:") + 1);
        return new Builder().m22940k(str.substring(0, str.indexOf(32))).m22938i(str.substring(str.indexOf(40) + 1, str.lastIndexOf(41))).m22939j(strArrSplit[1]).m22941l(strSubstring.substring(0, strSubstring.indexOf(10)).split("\\s", -1)[1]).m22937h(str3.trim().replace((char) 0, ' ')).m22942m(Long.parseLong(strArrSplit[19])).m22936g();
    }

    /* renamed from: b */
    public static final String m22928b(File file) throws Throwable {
        StringBuilder sb4 = new StringBuilder();
        char[] cArr = new char[1024];
        InputStreamReader inputStreamReader = null;
        try {
            try {
                InputStreamReader inputStreamReader2 = new InputStreamReader(new FileInputStream(file));
                while (true) {
                    try {
                        int i14 = inputStreamReader2.read(cArr, 0, 1024);
                        if (i14 == -1) {
                            break;
                        }
                        sb4.append(cArr, 0, i14);
                    } catch (IOException e14) {
                        e = e14;
                        throw new SummaryException("Could not read: " + String.valueOf(file), e);
                    } catch (RuntimeException e15) {
                        e = e15;
                        throw new SummaryException("Error reading: " + String.valueOf(file), e);
                    } catch (Throwable th4) {
                        th = th4;
                        inputStreamReader = inputStreamReader2;
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                }
                String string = sb4.toString();
                try {
                    inputStreamReader2.close();
                } catch (IOException unused2) {
                }
                return string;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (IOException e16) {
            e = e16;
        } catch (RuntimeException e17) {
            e = e17;
        }
    }

    /* renamed from: c */
    public static ProcSummary m22929c(String str) {
        return m22927a(m22928b(new File(new File("/proc", str), "stat")), m22928b(new File(new File("/proc", str), "status")), m22928b(new File(new File("/proc", str), "cmdline")));
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ProcSummary)) {
            return false;
        }
        ProcSummary procSummary = (ProcSummary) obj;
        return procSummary.f26398a.equals(this.f26398a) && procSummary.f26399b.equals(this.f26399b) && procSummary.f26400c.equals(this.f26400c) && procSummary.f26401d.equals(this.f26401d) && procSummary.f26402e.equals(this.f26402e) && procSummary.f26403f == this.f26403f;
    }

    public int hashCode() {
        return this.f26399b.hashCode();
    }

    public String toString() {
        return String.format("ProcSummary(name: '%s', cmdline: '%s', pid: '%s', parent: '%s', realUid: '%s', startTime: %d)", this.f26398a, this.f26402e, this.f26399b, this.f26400c, this.f26401d, Long.valueOf(this.f26403f));
    }

    public ProcSummary(Builder builder) {
        this.f26398a = (String) Checks.m22918a(builder.f26404a);
        this.f26399b = (String) Checks.m22918a(builder.f26405b);
        this.f26401d = (String) Checks.m22918a(builder.f26406c);
        this.f26400c = (String) Checks.m22918a(builder.f26409f);
        this.f26402e = (String) Checks.m22918a(builder.f26407d);
        this.f26403f = builder.f26408e;
    }
}
