package p592s1;

import android.os.Bundle;
import android.view.ViewStructure;
import androidx.annotation.NonNull;

/* compiled from: ViewStructureCompat.java */
/* renamed from: s1.d */
/* loaded from: classes.dex */
public class C67015d {

    /* renamed from: a */
    public final Object f268244a;

    /* compiled from: ViewStructureCompat.java */
    /* renamed from: s1.d$a */
    public static class a {
        /* renamed from: a */
        public static Bundle m210103a(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }

        /* renamed from: b */
        public static void m210104b(ViewStructure viewStructure, String str) {
            viewStructure.setClassName(str);
        }

        /* renamed from: c */
        public static void m210105c(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setContentDescription(charSequence);
        }

        /* renamed from: d */
        public static void m210106d(ViewStructure viewStructure, int i14, int i15, int i16, int i17, int i18, int i19) {
            viewStructure.setDimens(i14, i15, i16, i17, i18, i19);
        }

        /* renamed from: e */
        public static void m210107e(ViewStructure viewStructure, int i14, String str, String str2, String str3) {
            viewStructure.setId(i14, str, str2, str3);
        }

        /* renamed from: f */
        public static void m210108f(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setText(charSequence);
        }

        /* renamed from: g */
        public static void m210109g(ViewStructure viewStructure, float f14, int i14, int i15, int i16) {
            viewStructure.setTextStyle(f14, i14, i15, i16);
        }
    }

    public C67015d(@NonNull ViewStructure viewStructure) {
        this.f268244a = viewStructure;
    }

    @NonNull
    /* renamed from: i */
    public static C67015d m210094i(@NonNull ViewStructure viewStructure) {
        return new C67015d(viewStructure);
    }

    /* renamed from: a */
    public Bundle m210095a() {
        return a.m210103a((ViewStructure) this.f268244a);
    }

    /* renamed from: b */
    public void m210096b(@NonNull String str) {
        a.m210104b((ViewStructure) this.f268244a, str);
    }

    /* renamed from: c */
    public void m210097c(@NonNull CharSequence charSequence) {
        a.m210105c((ViewStructure) this.f268244a, charSequence);
    }

    /* renamed from: d */
    public void m210098d(int i14, int i15, int i16, int i17, int i18, int i19) {
        a.m210106d((ViewStructure) this.f268244a, i14, i15, i16, i17, i18, i19);
    }

    /* renamed from: e */
    public void m210099e(int i14, String str, String str2, String str3) {
        a.m210107e((ViewStructure) this.f268244a, i14, str, str2, str3);
    }

    /* renamed from: f */
    public void m210100f(@NonNull CharSequence charSequence) {
        a.m210108f((ViewStructure) this.f268244a, charSequence);
    }

    /* renamed from: g */
    public void m210101g(float f14, int i14, int i15, int i16) {
        a.m210109g((ViewStructure) this.f268244a, f14, i14, i15, i16);
    }

    @NonNull
    /* renamed from: h */
    public ViewStructure m210102h() {
        return (ViewStructure) this.f268244a;
    }
}
