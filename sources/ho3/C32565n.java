package ho3;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import jo3.AbstractC37722d;
import lo3.C44486b;
import lo3.InterfaceC44485a;

/* compiled from: Utils.java */
/* renamed from: ho3.n */
/* loaded from: classes10.dex */
public final class C32565n {

    /* renamed from: b */
    public static final long f122382b = TimeUnit.HOURS.toSeconds(1);

    /* renamed from: c */
    public static final Pattern f122383c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* renamed from: d */
    public static C32565n f122384d;

    /* renamed from: a */
    public final InterfaceC44485a f122385a;

    public C32565n(InterfaceC44485a interfaceC44485a) {
        this.f122385a = interfaceC44485a;
    }

    /* renamed from: c */
    public static C32565n m96415c() {
        return m96416d(C44486b.m139991a());
    }

    /* renamed from: d */
    public static C32565n m96416d(InterfaceC44485a interfaceC44485a) {
        if (f122384d == null) {
            f122384d = new C32565n(interfaceC44485a);
        }
        return f122384d;
    }

    /* renamed from: g */
    public static boolean m96417g(String str) {
        return f122383c.matcher(str).matches();
    }

    /* renamed from: h */
    public static boolean m96418h(String str) {
        return str.contains(":");
    }

    /* renamed from: a */
    public long m96419a() {
        return this.f122385a.currentTimeMillis();
    }

    /* renamed from: b */
    public long m96420b() {
        return TimeUnit.MILLISECONDS.toSeconds(m96419a());
    }

    /* renamed from: e */
    public long m96421e() {
        return (long) (Math.random() * 1000.0d);
    }

    /* renamed from: f */
    public boolean m96422f(@NonNull AbstractC37722d abstractC37722d) {
        return TextUtils.isEmpty(abstractC37722d.mo112882b()) || abstractC37722d.mo112888h() + abstractC37722d.mo112883c() < m96420b() + f122382b;
    }
}
