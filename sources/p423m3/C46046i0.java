package p423m3;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* compiled from: NestedScrollingParentHelper.java */
/* renamed from: m3.i0 */
/* loaded from: classes.dex */
public class C46046i0 {

    /* renamed from: a */
    public int f185009a;

    /* renamed from: b */
    public int f185010b;

    public C46046i0(@NonNull ViewGroup viewGroup) {
    }

    /* renamed from: a */
    public int m145293a() {
        return this.f185010b | this.f185009a;
    }

    /* renamed from: b */
    public void m145294b(@NonNull View view, @NonNull View view2, int i14) {
        m145295c(view, view2, i14, 0);
    }

    /* renamed from: c */
    public void m145295c(@NonNull View view, @NonNull View view2, int i14, int i15) {
        if (i15 == 1) {
            this.f185010b = i14;
        } else {
            this.f185009a = i14;
        }
    }

    /* renamed from: d */
    public void m145296d(@NonNull View view) {
        m145297e(view, 0);
    }

    /* renamed from: e */
    public void m145297e(@NonNull View view, int i14) {
        if (i14 == 1) {
            this.f185010b = 0;
        } else {
            this.f185009a = 0;
        }
    }
}
