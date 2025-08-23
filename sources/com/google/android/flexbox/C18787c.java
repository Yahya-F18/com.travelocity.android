package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.core.widget.C3772c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p423m3.C46100w;

/* compiled from: FlexboxHelper.java */
/* renamed from: com.google.android.flexbox.c */
/* loaded from: classes10.dex */
public class C18787c {

    /* renamed from: a */
    public final InterfaceC18785a f61253a;

    /* renamed from: b */
    public boolean[] f61254b;

    /* renamed from: c */
    public int[] f61255c;

    /* renamed from: d */
    public long[] f61256d;

    /* renamed from: e */
    public long[] f61257e;

    /* compiled from: FlexboxHelper.java */
    /* renamed from: com.google.android.flexbox.c$b */
    public static class b {

        /* renamed from: a */
        public List<C18786b> f61258a;

        /* renamed from: b */
        public int f61259b;

        /* renamed from: a */
        public void m49740a() {
            this.f61258a = null;
            this.f61259b = 0;
        }
    }

    /* compiled from: FlexboxHelper.java */
    /* renamed from: com.google.android.flexbox.c$c */
    public static class c implements Comparable<c> {

        /* renamed from: d */
        public int f61260d;

        /* renamed from: e */
        public int f61261e;

        public c() {
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NonNull c cVar) {
            int i14 = this.f61261e;
            int i15 = cVar.f61261e;
            return i14 != i15 ? i14 - i15 : this.f61260d - cVar.f61260d;
        }

        @NonNull
        public String toString() {
            return "Order{order=" + this.f61261e + ", index=" + this.f61260d + '}';
        }
    }

    public C18787c(InterfaceC18785a interfaceC18785a) {
        this.f61253a = interfaceC18785a;
    }

    /* renamed from: A */
    public final int m49688A(int i14, FlexItem flexItem, int i15) {
        InterfaceC18785a interfaceC18785a = this.f61253a;
        int iMo49552h = interfaceC18785a.mo49552h(i14, interfaceC18785a.getPaddingLeft() + this.f61253a.getPaddingRight() + flexItem.mo49531K0() + flexItem.mo49533W0() + i15, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(iMo49552h);
        return size > flexItem.mo49542w0() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo49542w0(), View.MeasureSpec.getMode(iMo49552h)) : size < flexItem.mo49537m() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo49537m(), View.MeasureSpec.getMode(iMo49552h)) : iMo49552h;
    }

    /* renamed from: B */
    public final int m49689B(FlexItem flexItem, boolean z14) {
        return z14 ? flexItem.mo49543y() : flexItem.mo49533W0();
    }

    /* renamed from: C */
    public final int m49690C(FlexItem flexItem, boolean z14) {
        return z14 ? flexItem.mo49533W0() : flexItem.mo49543y();
    }

    /* renamed from: D */
    public final int m49691D(FlexItem flexItem, boolean z14) {
        return z14 ? flexItem.mo49541v() : flexItem.mo49531K0();
    }

    /* renamed from: E */
    public final int m49692E(FlexItem flexItem, boolean z14) {
        return z14 ? flexItem.mo49531K0() : flexItem.mo49541v();
    }

    /* renamed from: F */
    public final int m49693F(FlexItem flexItem, boolean z14) {
        return z14 ? flexItem.getHeight() : flexItem.getWidth();
    }

    /* renamed from: G */
    public final int m49694G(FlexItem flexItem, boolean z14) {
        return z14 ? flexItem.getWidth() : flexItem.getHeight();
    }

    /* renamed from: H */
    public final int m49695H(boolean z14) {
        return z14 ? this.f61253a.getPaddingBottom() : this.f61253a.getPaddingEnd();
    }

    /* renamed from: I */
    public final int m49696I(boolean z14) {
        return z14 ? this.f61253a.getPaddingEnd() : this.f61253a.getPaddingBottom();
    }

    /* renamed from: J */
    public final int m49697J(boolean z14) {
        return z14 ? this.f61253a.getPaddingTop() : this.f61253a.getPaddingStart();
    }

    /* renamed from: K */
    public final int m49698K(boolean z14) {
        return z14 ? this.f61253a.getPaddingStart() : this.f61253a.getPaddingTop();
    }

    /* renamed from: L */
    public final int m49699L(View view, boolean z14) {
        return z14 ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    /* renamed from: M */
    public final int m49700M(View view, boolean z14) {
        return z14 ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    /* renamed from: N */
    public final boolean m49701N(int i14, int i15, C18786b c18786b) {
        return i14 == i15 - 1 && c18786b.m49686c() != 0;
    }

    /* renamed from: O */
    public boolean m49702O(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f61253a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i14 = 0; i14 < flexItemCount; i14++) {
            View viewMo49546b = this.f61253a.mo49546b(i14);
            if (viewMo49546b != null && ((FlexItem) viewMo49546b.getLayoutParams()).getOrder() != sparseIntArray.get(i14)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: P */
    public final boolean m49703P(View view, int i14, int i15, int i16, int i17, FlexItem flexItem, int i18, int i19, int i24) {
        if (this.f61253a.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.mo49540q0()) {
            return true;
        }
        if (i14 == 0) {
            return false;
        }
        int maxLine = this.f61253a.getMaxLine();
        if (maxLine != -1 && maxLine <= i24 + 1) {
            return false;
        }
        int iMo49550f = this.f61253a.mo49550f(view, i18, i19);
        if (iMo49550f > 0) {
            i17 += iMo49550f;
        }
        return i15 < i16 + i17;
    }

    /* renamed from: Q */
    public void m49704Q(View view, C18786b c18786b, int i14, int i15, int i16, int i17) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f61253a.getAlignItems();
        if (flexItem.mo49532Q() != -1) {
            alignItems = flexItem.mo49532Q();
        }
        int i18 = c18786b.f61241g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.f61253a.getFlexWrap() == 2) {
                    view.layout(i14, (i15 - i18) + view.getMeasuredHeight() + flexItem.mo49541v(), i16, (i17 - i18) + view.getMeasuredHeight() + flexItem.mo49541v());
                    return;
                } else {
                    int i19 = i15 + i18;
                    view.layout(i14, (i19 - view.getMeasuredHeight()) - flexItem.mo49543y(), i16, i19 - flexItem.mo49543y());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i18 - view.getMeasuredHeight()) + flexItem.mo49541v()) - flexItem.mo49543y()) / 2;
                if (this.f61253a.getFlexWrap() != 2) {
                    int i24 = i15 + measuredHeight;
                    view.layout(i14, i24, i16, view.getMeasuredHeight() + i24);
                    return;
                } else {
                    int i25 = i15 - measuredHeight;
                    view.layout(i14, i25, i16, view.getMeasuredHeight() + i25);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.f61253a.getFlexWrap() != 2) {
                    int iMax = Math.max(c18786b.f61246l - view.getBaseline(), flexItem.mo49541v());
                    view.layout(i14, i15 + iMax, i16, i17 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((c18786b.f61246l - view.getMeasuredHeight()) + view.getBaseline(), flexItem.mo49543y());
                    view.layout(i14, i15 - iMax2, i16, i17 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.f61253a.getFlexWrap() != 2) {
            view.layout(i14, i15 + flexItem.mo49541v(), i16, i17 + flexItem.mo49541v());
        } else {
            view.layout(i14, i15 - flexItem.mo49543y(), i16, i17 - flexItem.mo49543y());
        }
    }

    /* renamed from: R */
    public void m49705R(View view, C18786b c18786b, boolean z14, int i14, int i15, int i16, int i17) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f61253a.getAlignItems();
        if (flexItem.mo49532Q() != -1) {
            alignItems = flexItem.mo49532Q();
        }
        int i18 = c18786b.f61241g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (z14) {
                    view.layout((i14 - i18) + view.getMeasuredWidth() + flexItem.mo49531K0(), i15, (i16 - i18) + view.getMeasuredWidth() + flexItem.mo49531K0(), i17);
                    return;
                } else {
                    view.layout(((i14 + i18) - view.getMeasuredWidth()) - flexItem.mo49533W0(), i15, ((i16 + i18) - view.getMeasuredWidth()) - flexItem.mo49533W0(), i17);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i18 - view.getMeasuredWidth()) + C46100w.m145459b(marginLayoutParams)) - C46100w.m145458a(marginLayoutParams)) / 2;
                if (z14) {
                    view.layout(i14 - measuredWidth, i15, i16 - measuredWidth, i17);
                    return;
                } else {
                    view.layout(i14 + measuredWidth, i15, i16 + measuredWidth, i17);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z14) {
            view.layout(i14 - flexItem.mo49533W0(), i15, i16 - flexItem.mo49533W0(), i17);
        } else {
            view.layout(i14 + flexItem.mo49531K0(), i15, i16 + flexItem.mo49531K0(), i17);
        }
    }

    /* renamed from: S */
    public long m49706S(int i14, int i15) {
        return (i14 & 4294967295L) | (i15 << 32);
    }

    /* renamed from: T */
    public final void m49707T(int i14, int i15, C18786b c18786b, int i16, int i17, boolean z14) {
        float f14;
        float f15;
        int iMax;
        int i18 = c18786b.f61239e;
        float f16 = c18786b.f61245k;
        float f17 = 0.0f;
        if (f16 <= 0.0f || i16 > i18) {
            return;
        }
        float f18 = (i18 - i16) / f16;
        c18786b.f61239e = i17 + c18786b.f61240f;
        if (!z14) {
            c18786b.f61241g = Integer.MIN_VALUE;
        }
        int i19 = 0;
        boolean z15 = false;
        int i24 = 0;
        float f19 = 0.0f;
        while (i19 < c18786b.f61242h) {
            int i25 = c18786b.f61249o + i19;
            View viewMo49549e = this.f61253a.mo49549e(i25);
            if (viewMo49549e == null || viewMo49549e.getVisibility() == 8) {
                f14 = f17;
                f15 = f18;
                z15 = z15;
            } else {
                FlexItem flexItem = (FlexItem) viewMo49549e.getLayoutParams();
                int flexDirection = this.f61253a.getFlexDirection();
                f14 = f17;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewMo49549e.getMeasuredWidth();
                    long[] jArr = this.f61257e;
                    if (jArr != null) {
                        measuredWidth = m49738y(jArr[i25]);
                    }
                    int measuredHeight = viewMo49549e.getMeasuredHeight();
                    long[] jArr2 = this.f61257e;
                    f15 = f18;
                    boolean z16 = z15;
                    if (jArr2 != null) {
                        measuredHeight = m49737x(jArr2[i25]);
                    }
                    if (this.f61254b[i25] || flexItem.mo49534Y() <= f14) {
                        z15 = z16;
                    } else {
                        float fMo49534Y = measuredWidth - (f15 * flexItem.mo49534Y());
                        if (i19 == c18786b.f61242h - 1) {
                            fMo49534Y += f19;
                            f19 = f14;
                        }
                        int iRound = Math.round(fMo49534Y);
                        if (iRound < flexItem.mo49537m()) {
                            iRound = flexItem.mo49537m();
                            this.f61254b[i25] = true;
                            c18786b.f61245k -= flexItem.mo49534Y();
                            z15 = true;
                        } else {
                            f19 += fMo49534Y - iRound;
                            double d14 = f19;
                            if (d14 > 1.0d) {
                                iRound++;
                                f19 -= 1.0f;
                            } else if (d14 < -1.0d) {
                                iRound--;
                                f19 += 1.0f;
                            }
                            z15 = z16;
                        }
                        int iM49739z = m49739z(i15, flexItem, c18786b.f61247m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewMo49549e.measure(iMakeMeasureSpec, iM49739z);
                        int measuredWidth2 = viewMo49549e.getMeasuredWidth();
                        int measuredHeight2 = viewMo49549e.getMeasuredHeight();
                        m49713Z(i25, iMakeMeasureSpec, iM49739z, viewMo49549e);
                        this.f61253a.mo49554j(i25, viewMo49549e);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i24, measuredHeight + flexItem.mo49541v() + flexItem.mo49543y() + this.f61253a.mo49548d(viewMo49549e));
                    c18786b.f61239e += measuredWidth + flexItem.mo49531K0() + flexItem.mo49533W0();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMo49549e.getMeasuredHeight();
                    long[] jArr3 = this.f61257e;
                    if (jArr3 != null) {
                        measuredHeight3 = m49737x(jArr3[i25]);
                    }
                    int measuredWidth3 = viewMo49549e.getMeasuredWidth();
                    long[] jArr4 = this.f61257e;
                    if (jArr4 != null) {
                        measuredWidth3 = m49738y(jArr4[i25]);
                    }
                    if (!this.f61254b[i25] && flexItem.mo49534Y() > f14) {
                        float fMo49534Y2 = measuredHeight3 - (flexItem.mo49534Y() * f18);
                        if (i19 == c18786b.f61242h - 1) {
                            fMo49534Y2 += f19;
                            f19 = f14;
                        }
                        int iRound2 = Math.round(fMo49534Y2);
                        if (iRound2 < flexItem.getMinHeight()) {
                            iRound2 = flexItem.getMinHeight();
                            this.f61254b[i25] = true;
                            c18786b.f61245k -= flexItem.mo49534Y();
                            z15 = true;
                        } else {
                            f19 += fMo49534Y2 - iRound2;
                            double d15 = f19;
                            if (d15 > 1.0d) {
                                iRound2++;
                                f19 -= 1.0f;
                            } else if (d15 < -1.0d) {
                                iRound2--;
                                f19 += 1.0f;
                            }
                        }
                        int iM49688A = m49688A(i14, flexItem, c18786b.f61247m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewMo49549e.measure(iM49688A, iMakeMeasureSpec2);
                        int measuredWidth4 = viewMo49549e.getMeasuredWidth();
                        int measuredHeight4 = viewMo49549e.getMeasuredHeight();
                        m49713Z(i25, iM49688A, iMakeMeasureSpec2, viewMo49549e);
                        this.f61253a.mo49554j(i25, viewMo49549e);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i24, measuredWidth3 + flexItem.mo49531K0() + flexItem.mo49533W0() + this.f61253a.mo49548d(viewMo49549e));
                    c18786b.f61239e += measuredHeight3 + flexItem.mo49541v() + flexItem.mo49543y();
                    f15 = f18;
                }
                c18786b.f61241g = Math.max(c18786b.f61241g, iMax);
                i24 = iMax;
            }
            i19++;
            f18 = f15;
            f17 = f14;
        }
        if (!z15 || i18 == c18786b.f61239e) {
            return;
        }
        m49707T(i14, i15, c18786b, i16, i17, true);
    }

    /* renamed from: U */
    public final int[] m49708U(int i14, List<c> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i14];
        int i15 = 0;
        for (c cVar : list) {
            int i16 = cVar.f61260d;
            iArr[i15] = i16;
            sparseIntArray.append(i16, cVar.f61261e);
            i15++;
        }
        return iArr;
    }

    /* renamed from: V */
    public final void m49709V(View view, int i14, int i15) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i14 - flexItem.mo49531K0()) - flexItem.mo49533W0()) - this.f61253a.mo49548d(view), flexItem.mo49537m()), flexItem.mo49542w0());
        long[] jArr = this.f61257e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? m49737x(jArr[i15]) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        m49713Z(i15, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        this.f61253a.mo49554j(i15, view);
    }

    /* renamed from: W */
    public final void m49710W(View view, int i14, int i15) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i14 - flexItem.mo49541v()) - flexItem.mo49543y()) - this.f61253a.mo49548d(view), flexItem.getMinHeight()), flexItem.mo49535Z0());
        long[] jArr = this.f61257e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? m49738y(jArr[i15]) : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        m49713Z(i15, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        this.f61253a.mo49554j(i15, view);
    }

    /* renamed from: X */
    public void m49711X() {
        m49712Y(0);
    }

    /* renamed from: Y */
    public void m49712Y(int i14) {
        View viewMo49549e;
        if (i14 >= this.f61253a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f61253a.getFlexDirection();
        if (this.f61253a.getAlignItems() != 4) {
            for (C18786b c18786b : this.f61253a.getFlexLinesInternal()) {
                for (Integer num : c18786b.f61248n) {
                    View viewMo49549e2 = this.f61253a.mo49549e(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        m49710W(viewMo49549e2, c18786b.f61241g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                        m49709V(viewMo49549e2, c18786b.f61241g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f61255c;
        List<C18786b> flexLinesInternal = this.f61253a.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i15 = iArr != null ? iArr[i14] : 0; i15 < size; i15++) {
            C18786b c18786b2 = flexLinesInternal.get(i15);
            int i16 = c18786b2.f61242h;
            for (int i17 = 0; i17 < i16; i17++) {
                int i18 = c18786b2.f61249o + i17;
                if (i17 < this.f61253a.getFlexItemCount() && (viewMo49549e = this.f61253a.mo49549e(i18)) != null && viewMo49549e.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) viewMo49549e.getLayoutParams();
                    if (flexItem.mo49532Q() == -1 || flexItem.mo49532Q() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            m49710W(viewMo49549e, c18786b2.f61241g, i18);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                            }
                            m49709V(viewMo49549e, c18786b2.f61241g, i18);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: Z */
    public final void m49713Z(int i14, int i15, int i16, View view) {
        long[] jArr = this.f61256d;
        if (jArr != null) {
            jArr[i14] = m49706S(i15, i16);
        }
        long[] jArr2 = this.f61257e;
        if (jArr2 != null) {
            jArr2[i14] = m49706S(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    /* renamed from: a */
    public final void m49714a(List<C18786b> list, C18786b c18786b, int i14, int i15) {
        c18786b.f61247m = i15;
        this.f61253a.mo49553i(c18786b);
        c18786b.f61250p = i14;
        list.add(c18786b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public void m49715b(b bVar, int i14, int i15, int i16, int i17, int i18, List<C18786b> list) {
        int i19;
        b bVar2;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int iMo49552h;
        int i29;
        int i34;
        int i35;
        C18786b c18786b;
        int i36;
        int i37;
        boolean z14;
        int i38;
        boolean z15;
        int i39;
        int i44 = i14;
        boolean zMo49555k = this.f61253a.mo49555k();
        int mode = View.MeasureSpec.getMode(i44);
        int size = View.MeasureSpec.getSize(i44);
        List<C18786b> arrayList = list == null ? new ArrayList() : list;
        bVar.f61258a = arrayList;
        boolean z16 = i18 == -1;
        int iM49698K = m49698K(zMo49555k);
        int iM49696I = m49696I(zMo49555k);
        int iM49697J = m49697J(zMo49555k);
        int iM49695H = m49695H(zMo49555k);
        C18786b c18786b2 = new C18786b();
        int i45 = i17;
        c18786b2.f61249o = i45;
        int i46 = iM49698K + iM49696I;
        c18786b2.f61239e = i46;
        int flexItemCount = this.f61253a.getFlexItemCount();
        boolean z17 = z16;
        C18786b c18786b3 = c18786b2;
        int i47 = Integer.MIN_VALUE;
        int i48 = 0;
        int iCombineMeasuredStates = 0;
        int i49 = 0;
        while (true) {
            if (i45 >= flexItemCount) {
                i19 = iCombineMeasuredStates;
                bVar2 = bVar;
                break;
            }
            View viewMo49549e = this.f61253a.mo49549e(i45);
            if (viewMo49549e == null) {
                if (m49701N(i45, flexItemCount, c18786b3)) {
                    m49714a(arrayList, c18786b3, i45, i48);
                }
                i24 = i46;
            } else {
                i24 = i46;
                if (viewMo49549e.getVisibility() == 8) {
                    c18786b3.f61243i++;
                    c18786b3.f61242h++;
                    if (m49701N(i45, flexItemCount, c18786b3)) {
                        m49714a(arrayList, c18786b3, i45, i48);
                    }
                } else {
                    if (viewMo49549e instanceof CompoundButton) {
                        m49735v((CompoundButton) viewMo49549e);
                    }
                    FlexItem flexItem = (FlexItem) viewMo49549e.getLayoutParams();
                    int i54 = flexItemCount;
                    if (flexItem.mo49532Q() == 4) {
                        c18786b3.f61248n.add(Integer.valueOf(i45));
                    }
                    int iM49694G = m49694G(flexItem, zMo49555k);
                    if (flexItem.mo49539n0() != -1.0f && mode == 1073741824) {
                        iM49694G = Math.round(size * flexItem.mo49539n0());
                    }
                    if (zMo49555k) {
                        i26 = mode;
                        iMo49552h = this.f61253a.mo49552h(i44, i24 + m49692E(flexItem, true) + m49690C(flexItem, true), iM49694G);
                        i25 = size;
                        i27 = i48;
                        int iMo49547c = this.f61253a.mo49547c(i15, iM49697J + iM49695H + m49691D(flexItem, true) + m49689B(flexItem, true) + i48, m49693F(flexItem, true));
                        viewMo49549e.measure(iMo49552h, iMo49547c);
                        m49713Z(i45, iMo49552h, iMo49547c, viewMo49549e);
                        i28 = 0;
                    } else {
                        i25 = size;
                        i26 = mode;
                        i27 = i48;
                        i28 = 0;
                        int iMo49552h2 = this.f61253a.mo49552h(i15, iM49697J + iM49695H + m49691D(flexItem, false) + m49689B(flexItem, false) + i27, m49693F(flexItem, false));
                        int iMo49547c2 = this.f61253a.mo49547c(i44, i24 + m49692E(flexItem, false) + m49690C(flexItem, false), iM49694G);
                        viewMo49549e.measure(iMo49552h2, iMo49547c2);
                        m49713Z(i45, iMo49552h2, iMo49547c2, viewMo49549e);
                        iMo49552h = iMo49547c2;
                    }
                    this.f61253a.mo49554j(i45, viewMo49549e);
                    m49722i(viewMo49549e, i45);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewMo49549e.getMeasuredState());
                    int i55 = i28;
                    i29 = i45;
                    int i56 = iMo49552h;
                    C18786b c18786b4 = c18786b3;
                    int i57 = i49;
                    i34 = i24;
                    i35 = i27;
                    boolean z18 = zMo49555k;
                    size = i25;
                    if (m49703P(viewMo49549e, i26, size, c18786b3.f61239e, m49700M(viewMo49549e, zMo49555k) + m49692E(flexItem, zMo49555k) + m49690C(flexItem, zMo49555k), flexItem, i29, i57, arrayList.size())) {
                        if (c18786b4.m49686c() > 0) {
                            m49714a(arrayList, c18786b4, i29 > 0 ? i29 - 1 : i55, i35);
                            i39 = i35 + c18786b4.f61241g;
                        } else {
                            i39 = i35;
                        }
                        if (z18) {
                            if (flexItem.getHeight() == -1) {
                                InterfaceC18785a interfaceC18785a = this.f61253a;
                                viewMo49549e.measure(i56, interfaceC18785a.mo49547c(i15, interfaceC18785a.getPaddingTop() + this.f61253a.getPaddingBottom() + flexItem.mo49541v() + flexItem.mo49543y() + i39, flexItem.getHeight()));
                                m49722i(viewMo49549e, i29);
                            }
                        } else if (flexItem.getWidth() == -1) {
                            InterfaceC18785a interfaceC18785a2 = this.f61253a;
                            viewMo49549e.measure(interfaceC18785a2.mo49552h(i15, interfaceC18785a2.getPaddingLeft() + this.f61253a.getPaddingRight() + flexItem.mo49531K0() + flexItem.mo49533W0() + i39, flexItem.getWidth()), i56);
                            m49722i(viewMo49549e, i29);
                        }
                        C18786b c18786b5 = new C18786b();
                        c18786b5.f61242h = 1;
                        c18786b5.f61239e = i34;
                        c18786b5.f61249o = i29;
                        i35 = i39;
                        i36 = i55;
                        c18786b = c18786b5;
                        i37 = Integer.MIN_VALUE;
                    } else {
                        c18786b = c18786b4;
                        c18786b.f61242h++;
                        i36 = i57 + 1;
                        i37 = i47;
                    }
                    c18786b.f61251q = (c18786b.f61251q ? 1 : 0) | (flexItem.mo49538m0() != 0.0f ? 1 : i55);
                    c18786b.f61252r = (c18786b.f61252r ? 1 : 0) | (flexItem.mo49534Y() != 0.0f ? 1 : i55);
                    int[] iArr = this.f61255c;
                    if (iArr != null) {
                        iArr[i29] = arrayList.size();
                    }
                    z14 = z18;
                    c18786b.f61239e += m49700M(viewMo49549e, z14) + m49692E(flexItem, z14) + m49690C(flexItem, z14);
                    c18786b.f61244j += flexItem.mo49538m0();
                    c18786b.f61245k += flexItem.mo49534Y();
                    this.f61253a.mo49545a(viewMo49549e, i29, i36, c18786b);
                    int iMax = Math.max(i37, m49699L(viewMo49549e, z14) + m49691D(flexItem, z14) + m49689B(flexItem, z14) + this.f61253a.mo49548d(viewMo49549e));
                    c18786b.f61241g = Math.max(c18786b.f61241g, iMax);
                    if (z14) {
                        if (this.f61253a.getFlexWrap() != 2) {
                            c18786b.f61246l = Math.max(c18786b.f61246l, viewMo49549e.getBaseline() + flexItem.mo49541v());
                        } else {
                            c18786b.f61246l = Math.max(c18786b.f61246l, (viewMo49549e.getMeasuredHeight() - viewMo49549e.getBaseline()) + flexItem.mo49543y());
                        }
                    }
                    i38 = i54;
                    if (m49701N(i29, i38, c18786b)) {
                        m49714a(arrayList, c18786b, i29, i35);
                        i35 += c18786b.f61241g;
                    }
                    if (i18 != -1 && arrayList.size() > 0) {
                        if (arrayList.get(arrayList.size() - 1).f61250p >= i18 && i29 >= i18 && !z17) {
                            i35 = -c18786b.m49684a();
                            z15 = true;
                        }
                        if (i35 <= i16 && z15) {
                            bVar2 = bVar;
                            i19 = iCombineMeasuredStates;
                            break;
                        }
                        i47 = iMax;
                        z17 = z15;
                        i49 = i36;
                        int i58 = i29 + 1;
                        zMo49555k = z14;
                        c18786b3 = c18786b;
                        i46 = i34;
                        i48 = i35;
                        i44 = i14;
                        flexItemCount = i38;
                        i45 = i58;
                        mode = i26;
                    }
                    z15 = z17;
                    if (i35 <= i16) {
                    }
                    i47 = iMax;
                    z17 = z15;
                    i49 = i36;
                    int i582 = i29 + 1;
                    zMo49555k = z14;
                    c18786b3 = c18786b;
                    i46 = i34;
                    i48 = i35;
                    i44 = i14;
                    flexItemCount = i38;
                    i45 = i582;
                    mode = i26;
                }
            }
            i29 = i45;
            i26 = mode;
            i38 = flexItemCount;
            i35 = i48;
            z14 = zMo49555k;
            i34 = i24;
            c18786b = c18786b3;
            int i5822 = i29 + 1;
            zMo49555k = z14;
            c18786b3 = c18786b;
            i46 = i34;
            i48 = i35;
            i44 = i14;
            flexItemCount = i38;
            i45 = i5822;
            mode = i26;
        }
        bVar2.f61259b = i19;
    }

    /* renamed from: c */
    public void m49716c(b bVar, int i14, int i15) {
        m49715b(bVar, i14, i15, Integer.MAX_VALUE, 0, -1, null);
    }

    /* renamed from: d */
    public void m49717d(b bVar, int i14, int i15, int i16, int i17, List<C18786b> list) {
        m49715b(bVar, i14, i15, i16, i17, -1, list);
    }

    /* renamed from: e */
    public void m49718e(b bVar, int i14, int i15, int i16, int i17, List<C18786b> list) {
        m49715b(bVar, i14, i15, i16, 0, i17, list);
    }

    /* renamed from: f */
    public void m49719f(b bVar, int i14, int i15) {
        m49715b(bVar, i15, i14, Integer.MAX_VALUE, 0, -1, null);
    }

    /* renamed from: g */
    public void m49720g(b bVar, int i14, int i15, int i16, int i17, List<C18786b> list) {
        m49715b(bVar, i15, i14, i16, i17, -1, list);
    }

    /* renamed from: h */
    public void m49721h(b bVar, int i14, int i15, int i16, int i17, List<C18786b> list) {
        m49715b(bVar, i15, i14, i16, 0, i17, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m49722i(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.google.android.flexbox.FlexItem r0 = (com.google.android.flexbox.FlexItem) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.mo49537m()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.mo49537m()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.mo49542w0()
            if (r1 <= r3) goto L26
            int r1 = r0.mo49542w0()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.getMinHeight()
            if (r2 >= r5) goto L32
            int r2 = r0.getMinHeight()
            goto L3e
        L32:
            int r5 = r0.mo49535Z0()
            if (r2 <= r5) goto L3d
            int r2 = r0.mo49535Z0()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L55
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.m49713Z(r8, r1, r0, r7)
            com.google.android.flexbox.a r6 = r6.f61253a
            r6.mo49554j(r8, r7)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.C18787c.m49722i(android.view.View, int):void");
    }

    /* renamed from: j */
    public void m49723j(List<C18786b> list, int i14) {
        int i15 = this.f61255c[i14];
        if (i15 == -1) {
            i15 = 0;
        }
        if (list.size() > i15) {
            list.subList(i15, list.size()).clear();
        }
        int[] iArr = this.f61255c;
        int length = iArr.length - 1;
        if (i14 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i14, length, -1);
        }
        long[] jArr = this.f61256d;
        int length2 = jArr.length - 1;
        if (i14 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i14, length2, 0L);
        }
    }

    /* renamed from: k */
    public final List<C18786b> m49724k(List<C18786b> list, int i14, int i15) {
        int i16 = (i14 - i15) / 2;
        ArrayList arrayList = new ArrayList();
        C18786b c18786b = new C18786b();
        c18786b.f61241g = i16;
        int size = list.size();
        for (int i17 = 0; i17 < size; i17++) {
            if (i17 == 0) {
                arrayList.add(c18786b);
            }
            arrayList.add(list.get(i17));
            if (i17 == list.size() - 1) {
                arrayList.add(c18786b);
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: l */
    public final List<c> m49725l(int i14) {
        ArrayList arrayList = new ArrayList(i14);
        for (int i15 = 0; i15 < i14; i15++) {
            FlexItem flexItem = (FlexItem) this.f61253a.mo49546b(i15).getLayoutParams();
            c cVar = new c();
            cVar.f61261e = flexItem.getOrder();
            cVar.f61260d = i15;
            arrayList.add(cVar);
        }
        return arrayList;
    }

    /* renamed from: m */
    public int[] m49726m(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f61253a.getFlexItemCount();
        return m49708U(flexItemCount, m49725l(flexItemCount), sparseIntArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public int[] m49727n(View view, int i14, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f61253a.getFlexItemCount();
        List<c> listM49725l = m49725l(flexItemCount);
        c cVar = new c();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            cVar.f61261e = 1;
        } else {
            cVar.f61261e = ((FlexItem) layoutParams).getOrder();
        }
        if (i14 == -1 || i14 == flexItemCount || i14 >= this.f61253a.getFlexItemCount()) {
            cVar.f61260d = flexItemCount;
        } else {
            cVar.f61260d = i14;
            while (i14 < flexItemCount) {
                listM49725l.get(i14).f61260d++;
                i14++;
            }
        }
        listM49725l.add(cVar);
        return m49708U(flexItemCount + 1, listM49725l, sparseIntArray);
    }

    /* renamed from: o */
    public void m49728o(int i14, int i15, int i16) {
        int mode;
        int size;
        int flexDirection = this.f61253a.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i15);
            int size2 = View.MeasureSpec.getSize(i15);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            mode = View.MeasureSpec.getMode(i14);
            size = View.MeasureSpec.getSize(i14);
        }
        List<C18786b> flexLinesInternal = this.f61253a.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.f61253a.getSumOfCrossSize() + i16;
            int i17 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f61241g = size - i16;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f61253a.getAlignContent();
                if (alignContent == 1) {
                    C18786b c18786b = new C18786b();
                    c18786b.f61241g = size - sumOfCrossSize;
                    flexLinesInternal.add(0, c18786b);
                    return;
                }
                if (alignContent == 2) {
                    this.f61253a.setFlexLines(m49724k(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f14 = 0.0f;
                    while (i17 < size4) {
                        arrayList.add(flexLinesInternal.get(i17));
                        if (i17 != flexLinesInternal.size() - 1) {
                            C18786b c18786b2 = new C18786b();
                            if (i17 == flexLinesInternal.size() - 2) {
                                c18786b2.f61241g = Math.round(f14 + size3);
                                f14 = 0.0f;
                            } else {
                                c18786b2.f61241g = Math.round(size3);
                            }
                            int i18 = c18786b2.f61241g;
                            f14 += size3 - i18;
                            if (f14 > 1.0f) {
                                c18786b2.f61241g = i18 + 1;
                                f14 -= 1.0f;
                            } else if (f14 < -1.0f) {
                                c18786b2.f61241g = i18 - 1;
                                f14 += 1.0f;
                            }
                            arrayList.add(c18786b2);
                        }
                        i17++;
                    }
                    this.f61253a.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.f61253a.setFlexLines(m49724k(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    C18786b c18786b3 = new C18786b();
                    c18786b3.f61241g = size5;
                    for (C18786b c18786b4 : flexLinesInternal) {
                        arrayList2.add(c18786b3);
                        arrayList2.add(c18786b4);
                        arrayList2.add(c18786b3);
                    }
                    this.f61253a.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f15 = 0.0f;
                    while (i17 < size7) {
                        C18786b c18786b5 = flexLinesInternal.get(i17);
                        float f16 = c18786b5.f61241g + size6;
                        if (i17 == flexLinesInternal.size() - 1) {
                            f16 += f15;
                            f15 = 0.0f;
                        }
                        int iRound = Math.round(f16);
                        f15 += f16 - iRound;
                        if (f15 > 1.0f) {
                            iRound++;
                            f15 -= 1.0f;
                        } else if (f15 < -1.0f) {
                            iRound--;
                            f15 += 1.0f;
                        }
                        c18786b5.f61241g = iRound;
                        i17++;
                    }
                }
            }
        }
    }

    /* renamed from: p */
    public void m49729p(int i14, int i15) {
        m49730q(i14, i15, 0);
    }

    /* renamed from: q */
    public void m49730q(int i14, int i15, int i16) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i17;
        int i18;
        C18787c c18787c;
        m49731r(this.f61253a.getFlexItemCount());
        if (i16 >= this.f61253a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f61253a.getFlexDirection();
        int flexDirection2 = this.f61253a.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i14);
            size = View.MeasureSpec.getSize(i14);
            int largestMainSize = this.f61253a.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.f61253a.getPaddingLeft();
            paddingRight = this.f61253a.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int mode2 = View.MeasureSpec.getMode(i15);
            size = View.MeasureSpec.getSize(i15);
            if (mode2 != 1073741824) {
                size = this.f61253a.getLargestMainSize();
            }
            paddingLeft = this.f61253a.getPaddingTop();
            paddingRight = this.f61253a.getPaddingBottom();
        }
        int i19 = paddingLeft + paddingRight;
        int i24 = size;
        int[] iArr = this.f61255c;
        int i25 = iArr != null ? iArr[i16] : 0;
        List<C18786b> flexLinesInternal = this.f61253a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i25 < size2) {
            C18786b c18786b = flexLinesInternal.get(i25);
            int i26 = c18786b.f61239e;
            if (i26 >= i24 || !c18786b.f61251q) {
                i17 = i14;
                i18 = i15;
                if (i26 <= i24 || !c18786b.f61252r) {
                    c18787c = this;
                } else {
                    c18787c = this;
                    c18787c.m49707T(i17, i18, c18786b, i24, i19, false);
                }
            } else {
                c18787c = this;
                i17 = i14;
                i18 = i15;
                c18787c.m49736w(i17, i18, c18786b, i24, i19, false);
            }
            i25++;
            this = c18787c;
            i14 = i17;
            i15 = i18;
        }
    }

    /* renamed from: r */
    public final void m49731r(int i14) {
        boolean[] zArr = this.f61254b;
        if (zArr == null) {
            this.f61254b = new boolean[Math.max(i14, 10)];
        } else if (zArr.length < i14) {
            this.f61254b = new boolean[Math.max(zArr.length * 2, i14)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    /* renamed from: s */
    public void m49732s(int i14) {
        int[] iArr = this.f61255c;
        if (iArr == null) {
            this.f61255c = new int[Math.max(i14, 10)];
        } else if (iArr.length < i14) {
            this.f61255c = Arrays.copyOf(this.f61255c, Math.max(iArr.length * 2, i14));
        }
    }

    /* renamed from: t */
    public void m49733t(int i14) {
        long[] jArr = this.f61256d;
        if (jArr == null) {
            this.f61256d = new long[Math.max(i14, 10)];
        } else if (jArr.length < i14) {
            this.f61256d = Arrays.copyOf(this.f61256d, Math.max(jArr.length * 2, i14));
        }
    }

    /* renamed from: u */
    public void m49734u(int i14) {
        long[] jArr = this.f61257e;
        if (jArr == null) {
            this.f61257e = new long[Math.max(i14, 10)];
        } else if (jArr.length < i14) {
            this.f61257e = Arrays.copyOf(this.f61257e, Math.max(jArr.length * 2, i14));
        }
    }

    /* renamed from: v */
    public final void m49735v(CompoundButton compoundButton) {
        FlexItem flexItem = (FlexItem) compoundButton.getLayoutParams();
        int iMo49537m = flexItem.mo49537m();
        int minHeight = flexItem.getMinHeight();
        Drawable drawableM16591a = C3772c.m16591a(compoundButton);
        int minimumWidth = drawableM16591a == null ? 0 : drawableM16591a.getMinimumWidth();
        int minimumHeight = drawableM16591a != null ? drawableM16591a.getMinimumHeight() : 0;
        if (iMo49537m == -1) {
            iMo49537m = minimumWidth;
        }
        flexItem.mo49530J0(iMo49537m);
        if (minHeight == -1) {
            minHeight = minimumHeight;
        }
        flexItem.mo49536k0(minHeight);
    }

    /* renamed from: w */
    public final void m49736w(int i14, int i15, C18786b c18786b, int i16, int i17, boolean z14) {
        int i18;
        float f14;
        float f15;
        boolean z15;
        int i19;
        int iMax;
        double d14;
        double d15;
        float f16 = c18786b.f61244j;
        float f17 = 0.0f;
        if (f16 <= 0.0f || i16 < (i18 = c18786b.f61239e)) {
            return;
        }
        float f18 = (i16 - i18) / f16;
        c18786b.f61239e = i17 + c18786b.f61240f;
        if (!z14) {
            c18786b.f61241g = Integer.MIN_VALUE;
        }
        int i24 = 0;
        boolean z16 = false;
        int i25 = 0;
        float f19 = 0.0f;
        while (i24 < c18786b.f61242h) {
            int i26 = c18786b.f61249o + i24;
            View viewMo49549e = this.f61253a.mo49549e(i26);
            if (viewMo49549e == null || viewMo49549e.getVisibility() == 8) {
                f14 = f17;
                f15 = f18;
                z15 = z16;
                i19 = i24;
            } else {
                FlexItem flexItem = (FlexItem) viewMo49549e.getLayoutParams();
                int flexDirection = this.f61253a.getFlexDirection();
                f14 = f17;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewMo49549e.getMeasuredWidth();
                    long[] jArr = this.f61257e;
                    f15 = f18;
                    z15 = z16;
                    if (jArr != null) {
                        measuredWidth = m49738y(jArr[i26]);
                    }
                    int measuredHeight = viewMo49549e.getMeasuredHeight();
                    long[] jArr2 = this.f61257e;
                    if (jArr2 != null) {
                        measuredHeight = m49737x(jArr2[i26]);
                    }
                    if (this.f61254b[i26] || flexItem.mo49538m0() <= f14) {
                        i19 = i24;
                    } else {
                        float fMo49538m0 = measuredWidth + (flexItem.mo49538m0() * f15);
                        if (i24 == c18786b.f61242h - 1) {
                            fMo49538m0 += f19;
                            f19 = f14;
                        }
                        int iRound = Math.round(fMo49538m0);
                        if (iRound > flexItem.mo49542w0()) {
                            iRound = flexItem.mo49542w0();
                            this.f61254b[i26] = true;
                            c18786b.f61244j -= flexItem.mo49538m0();
                            z15 = true;
                            i19 = i24;
                        } else {
                            f19 += fMo49538m0 - iRound;
                            i19 = i24;
                            double d16 = f19;
                            if (d16 > 1.0d) {
                                iRound++;
                                d14 = d16 - 1.0d;
                            } else if (d16 < -1.0d) {
                                iRound--;
                                d14 = d16 + 1.0d;
                            }
                            f19 = (float) d14;
                        }
                        int iM49739z = m49739z(i15, flexItem, c18786b.f61247m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewMo49549e.measure(iMakeMeasureSpec, iM49739z);
                        int measuredWidth2 = viewMo49549e.getMeasuredWidth();
                        int measuredHeight2 = viewMo49549e.getMeasuredHeight();
                        m49713Z(i26, iMakeMeasureSpec, iM49739z, viewMo49549e);
                        this.f61253a.mo49554j(i26, viewMo49549e);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i25, measuredHeight + flexItem.mo49541v() + flexItem.mo49543y() + this.f61253a.mo49548d(viewMo49549e));
                    c18786b.f61239e += measuredWidth + flexItem.mo49531K0() + flexItem.mo49533W0();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMo49549e.getMeasuredHeight();
                    long[] jArr3 = this.f61257e;
                    if (jArr3 != null) {
                        measuredHeight3 = m49737x(jArr3[i26]);
                    }
                    int measuredWidth3 = viewMo49549e.getMeasuredWidth();
                    long[] jArr4 = this.f61257e;
                    if (jArr4 != null) {
                        measuredWidth3 = m49738y(jArr4[i26]);
                    }
                    if (!this.f61254b[i26] && flexItem.mo49538m0() > f14) {
                        float fMo49538m02 = measuredHeight3 + (flexItem.mo49538m0() * f18);
                        if (i24 == c18786b.f61242h - 1) {
                            fMo49538m02 += f19;
                            f19 = f14;
                        }
                        int iRound2 = Math.round(fMo49538m02);
                        if (iRound2 > flexItem.mo49535Z0()) {
                            iRound2 = flexItem.mo49535Z0();
                            this.f61254b[i26] = true;
                            c18786b.f61244j -= flexItem.mo49538m0();
                            z16 = true;
                        } else {
                            f19 += fMo49538m02 - iRound2;
                            double d17 = f19;
                            if (d17 > 1.0d) {
                                iRound2++;
                                d15 = d17 - 1.0d;
                            } else if (d17 < -1.0d) {
                                iRound2--;
                                d15 = d17 + 1.0d;
                            }
                            f19 = (float) d15;
                        }
                        int iM49688A = m49688A(i14, flexItem, c18786b.f61247m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewMo49549e.measure(iM49688A, iMakeMeasureSpec2);
                        int measuredWidth4 = viewMo49549e.getMeasuredWidth();
                        int measuredHeight4 = viewMo49549e.getMeasuredHeight();
                        m49713Z(i26, iM49688A, iMakeMeasureSpec2, viewMo49549e);
                        this.f61253a.mo49554j(i26, viewMo49549e);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i25, measuredWidth3 + flexItem.mo49531K0() + flexItem.mo49533W0() + this.f61253a.mo49548d(viewMo49549e));
                    c18786b.f61239e += measuredHeight3 + flexItem.mo49541v() + flexItem.mo49543y();
                    f15 = f18;
                    z15 = z16;
                    i19 = i24;
                }
                c18786b.f61241g = Math.max(c18786b.f61241g, iMax);
                i25 = iMax;
            }
            i24 = i19 + 1;
            f18 = f15;
            z16 = z15;
            f17 = f14;
        }
        if (!z16 || i18 == c18786b.f61239e) {
            return;
        }
        m49736w(i14, i15, c18786b, i16, i17, true);
    }

    /* renamed from: x */
    public int m49737x(long j14) {
        return (int) (j14 >> 32);
    }

    /* renamed from: y */
    public int m49738y(long j14) {
        return (int) j14;
    }

    /* renamed from: z */
    public final int m49739z(int i14, FlexItem flexItem, int i15) {
        InterfaceC18785a interfaceC18785a = this.f61253a;
        int iMo49547c = interfaceC18785a.mo49547c(i14, interfaceC18785a.getPaddingTop() + this.f61253a.getPaddingBottom() + flexItem.mo49541v() + flexItem.mo49543y() + i15, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(iMo49547c);
        return size > flexItem.mo49535Z0() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo49535Z0(), View.MeasureSpec.getMode(iMo49547c)) : size < flexItem.getMinHeight() ? View.MeasureSpec.makeMeasureSpec(flexItem.getMinHeight(), View.MeasureSpec.getMode(iMo49547c)) : iMo49547c;
    }
}
