package zl3;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.customview.widget.C3858c;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* compiled from: RightSheetDelegate.java */
/* renamed from: zl3.a */
/* loaded from: classes10.dex */
public final class C87987a extends AbstractC87989c {

    /* renamed from: a */
    public final SideSheetBehavior<? extends View> f364127a;

    public C87987a(@NonNull SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f364127a = sideSheetBehavior;
    }

    @Override // zl3.AbstractC87989c
    /* renamed from: a */
    public int mo276741a(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // zl3.AbstractC87989c
    /* renamed from: b */
    public float mo276742b(int i14) {
        float fMo276745e = mo276745e();
        return (fMo276745e - i14) / (fMo276745e - mo276744d());
    }

    @Override // zl3.AbstractC87989c
    /* renamed from: c */
    public int mo276743c(@NonNull View view, float f14, float f15) {
        if (f14 < 0.0f) {
            return 3;
        }
        if (m276752l(view, f14)) {
            return (m276751k(f14, f15) || m276750j(view)) ? 5 : 3;
        }
        if (f14 != 0.0f && C87990d.m276755a(f14, f15)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - mo276744d()) < Math.abs(left - mo276745e()) ? 3 : 5;
    }

    @Override // zl3.AbstractC87989c
    /* renamed from: d */
    public int mo276744d() {
        return Math.max(0, (mo276745e() - this.f364127a.m51479s()) - this.f364127a.m51485y());
    }

    @Override // zl3.AbstractC87989c
    /* renamed from: e */
    public int mo276745e() {
        return this.f364127a.m51459A();
    }

    @Override // zl3.AbstractC87989c
    /* renamed from: f */
    public <V extends View> int mo276746f(@NonNull V v14) {
        return v14.getLeft() - this.f364127a.m51485y();
    }

    @Override // zl3.AbstractC87989c
    /* renamed from: g */
    public int mo276747g() {
        return 0;
    }

    @Override // zl3.AbstractC87989c
    /* renamed from: h */
    public boolean mo276748h(View view, int i14, boolean z14) {
        int iM51486z = this.f364127a.m51486z(i14);
        C3858c c3858cM51461C = this.f364127a.m51461C();
        if (c3858cM51461C != null) {
            return z14 ? c3858cM51461C.m16908L(iM51486z, view.getTop()) : c3858cM51461C.m16910N(view, iM51486z, view.getTop());
        }
        return false;
    }

    @Override // zl3.AbstractC87989c
    /* renamed from: i */
    public void mo276749i(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams, int i14, int i15) {
        int iM51459A = this.f364127a.m51459A();
        if (i14 <= iM51459A) {
            marginLayoutParams.rightMargin = iM51459A - i14;
        }
    }

    /* renamed from: j */
    public final boolean m276750j(@NonNull View view) {
        return view.getLeft() > (mo276745e() - mo276744d()) / 2;
    }

    /* renamed from: k */
    public final boolean m276751k(float f14, float f15) {
        return C87990d.m276755a(f14, f15) && f15 > ((float) this.f364127a.m51460B());
    }

    /* renamed from: l */
    public boolean m276752l(@NonNull View view, float f14) {
        return Math.abs(((float) view.getRight()) + (f14 * this.f364127a.m51483w())) > this.f364127a.m51484x();
    }
}
