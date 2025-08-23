package hj3;

import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModelKt;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: BufferRecycler.java */
/* renamed from: hj3.a */
/* loaded from: classes9.dex */
public class C32257a {

    /* renamed from: c */
    public static final int[] f121252c = {SnackbarViewModelKt.EGDS_TOAST_DURATION_LONG, SnackbarViewModelKt.EGDS_TOAST_DURATION_LONG, 2000, 2000};

    /* renamed from: d */
    public static final int[] f121253d = {4000, 4000, 200, 200};

    /* renamed from: a */
    public final AtomicReferenceArray<byte[]> f121254a;

    /* renamed from: b */
    public final AtomicReferenceArray<char[]> f121255b;

    public C32257a() {
        this(4, 4);
    }

    /* renamed from: a */
    public final byte[] m95527a(int i14) {
        return m95528b(i14, 0);
    }

    /* renamed from: b */
    public byte[] m95528b(int i14, int i15) {
        int iM95532f = m95532f(i14);
        if (i15 < iM95532f) {
            i15 = iM95532f;
        }
        byte[] andSet = this.f121254a.getAndSet(i14, null);
        return (andSet == null || andSet.length < i15) ? m95531e(i15) : andSet;
    }

    /* renamed from: c */
    public final char[] m95529c(int i14) {
        return m95530d(i14, 0);
    }

    /* renamed from: d */
    public char[] m95530d(int i14, int i15) {
        int iM95534h = m95534h(i14);
        if (i15 < iM95534h) {
            i15 = iM95534h;
        }
        char[] andSet = this.f121255b.getAndSet(i14, null);
        return (andSet == null || andSet.length < i15) ? m95533g(i15) : andSet;
    }

    /* renamed from: e */
    public byte[] m95531e(int i14) {
        return new byte[i14];
    }

    /* renamed from: f */
    public int m95532f(int i14) {
        return f121252c[i14];
    }

    /* renamed from: g */
    public char[] m95533g(int i14) {
        return new char[i14];
    }

    /* renamed from: h */
    public int m95534h(int i14) {
        return f121253d[i14];
    }

    /* renamed from: i */
    public void m95535i(int i14, byte[] bArr) {
        this.f121254a.set(i14, bArr);
    }

    /* renamed from: j */
    public void m95536j(int i14, char[] cArr) {
        this.f121255b.set(i14, cArr);
    }

    public C32257a(int i14, int i15) {
        this.f121254a = new AtomicReferenceArray<>(i14);
        this.f121255b = new AtomicReferenceArray<>(i15);
    }
}
