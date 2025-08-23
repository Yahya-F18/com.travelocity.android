package om3;

import java.util.Objects;

/* compiled from: Platform.java */
/* renamed from: om3.g */
/* loaded from: classes10.dex */
public final class C57963g {

    /* renamed from: a */
    public static final ThreadLocal<char[]> f230492a = new a();

    /* compiled from: Platform.java */
    /* renamed from: om3.g$a */
    public class a extends ThreadLocal<char[]> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public char[] initialValue() {
            return new char[1024];
        }
    }

    /* renamed from: a */
    public static char[] m181265a() {
        char[] cArr = f230492a.get();
        Objects.requireNonNull(cArr);
        return cArr;
    }
}
