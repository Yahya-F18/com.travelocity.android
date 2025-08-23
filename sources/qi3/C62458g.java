package qi3;

import com.facebook.C18749v;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import oi3.C57570l;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import ri3.C65488e;
import si3.C68782c;
import ti3.C72602a;
import ui3.C75792e;
import vi3.C77830a;

/* compiled from: InstrumentManager.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lqi3/g;", "", "<init>", "()V", "", "d", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: qi3.g */
/* loaded from: classes8.dex */
public final class C62458g {

    /* renamed from: a */
    @NotNull
    public static final C62458g f248854a = new C62458g();

    @JvmStatic
    /* renamed from: d */
    public static final void m194563d() {
        if (C18749v.m49446p()) {
            C57570l c57570l = C57570l.f228827a;
            C57570l.m179979a(C57570l.b.CrashReport, new C57570l.a() { // from class: qi3.d
                @Override // oi3.C57570l.a
                /* renamed from: a */
                public final void mo49002a(boolean z14) throws JSONException {
                    C62458g.m194564e(z14);
                }
            });
            C57570l.m179979a(C57570l.b.ErrorReport, new C57570l.a() { // from class: qi3.e
                @Override // oi3.C57570l.a
                /* renamed from: a */
                public final void mo49002a(boolean z14) {
                    C62458g.m194565f(z14);
                }
            });
            C57570l.m179979a(C57570l.b.AnrReport, new C57570l.a() { // from class: qi3.f
                @Override // oi3.C57570l.a
                /* renamed from: a */
                public final void mo49002a(boolean z14) {
                    C62458g.m194566g(z14);
                }
            });
        }
    }

    /* renamed from: e */
    public static final void m194564e(boolean z14) throws JSONException {
        if (z14) {
            C68782c.INSTANCE.m214987c();
            C57570l c57570l = C57570l.f228827a;
            if (C57570l.m179982g(C57570l.b.CrashShield)) {
                C62453b.m194540b();
                C72602a.m228780a();
            }
            if (C57570l.m179982g(C57570l.b.ThreadCheck)) {
                C77830a.m244733a();
            }
        }
    }

    /* renamed from: f */
    public static final void m194565f(boolean z14) {
        if (z14) {
            C75792e.m237439d();
        }
    }

    /* renamed from: g */
    public static final void m194566g(boolean z14) {
        if (z14) {
            C65488e.m204839c();
        }
    }
}
