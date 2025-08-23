package yw3;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: TimeStamp.java */
/* renamed from: yw3.e */
/* loaded from: classes11.dex */
public class C86326e implements Serializable, Comparable<C86326e> {
    private static final long serialVersionUID = 8139806907588338737L;

    /* renamed from: d */
    public final long f356239d;

    /* renamed from: e */
    public DateFormat f356240e;

    public C86326e(long j14) {
        this.f356239d = j14;
    }

    /* renamed from: a */
    public static void m270951a(StringBuilder sb4, long j14) {
        String hexString = Long.toHexString(j14);
        for (int length = hexString.length(); length < 8; length++) {
            sb4.append('0');
        }
        sb4.append(hexString);
    }

    /* renamed from: i */
    public static C86326e m270952i() {
        return m270953m(System.currentTimeMillis());
    }

    /* renamed from: m */
    public static C86326e m270953m(long j14) {
        return new C86326e(m270955t(j14));
    }

    /* renamed from: q */
    public static long m270954q(long j14) {
        long j15 = j14 >>> 32;
        return ((j15 & 4294967295L) * 1000) + ((j15 & 2147483648L) == 0 ? 2085978496000L : -2208988800000L) + Math.round(((j14 & 4294967295L) * 1000.0d) / 4.294967296E9d);
    }

    /* renamed from: t */
    public static long m270955t(long j14) {
        boolean z14 = j14 < 2085978496000L;
        long j15 = j14 - (z14 ? -2208988800000L : 2085978496000L);
        long j16 = j15 / 1000;
        long j17 = ((j15 % 1000) * 4294967296L) / 1000;
        if (z14) {
            j16 |= 2147483648L;
        }
        return j17 | (j16 << 32);
    }

    /* renamed from: u */
    public static String m270956u(long j14) {
        StringBuilder sb4 = new StringBuilder();
        m270951a(sb4, (j14 >>> 32) & 4294967295L);
        sb4.append('.');
        m270951a(sb4, j14 & 4294967295L);
        return sb4.toString();
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C86326e c86326e) {
        long j14 = this.f356239d;
        long j15 = c86326e.f356239d;
        if (j14 < j15) {
            return -1;
        }
        return j14 == j15 ? 0 : 1;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C86326e) && this.f356239d == ((C86326e) obj).m270960r();
    }

    public int hashCode() {
        long j14 = this.f356239d;
        return (int) (j14 ^ (j14 >>> 32));
    }

    /* renamed from: l */
    public Date m270958l() {
        return new Date(m270954q(this.f356239d));
    }

    /* renamed from: p */
    public long m270959p() {
        return m270954q(this.f356239d);
    }

    /* renamed from: r */
    public long m270960r() {
        return this.f356239d;
    }

    /* renamed from: s */
    public String m270961s() {
        if (this.f356240e == null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, MMM dd yyyy HH:mm:ss.SSS", Locale.US);
            this.f356240e = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getDefault());
        }
        return this.f356240e.format(m270958l());
    }

    public String toString() {
        return m270956u(this.f356239d);
    }
}
