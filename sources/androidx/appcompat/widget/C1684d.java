package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.widget.C1714w;
import p052c3.C7441b;
import p273h.C31123a;

/* compiled from: AppCompatDrawableManager.java */
/* renamed from: androidx.appcompat.widget.d */
/* loaded from: classes.dex */
public final class C1684d {

    /* renamed from: b */
    public static final PorterDuff.Mode f8274b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    public static C1684d f8275c;

    /* renamed from: a */
    public C1714w f8276a;

    /* compiled from: AppCompatDrawableManager.java */
    /* renamed from: androidx.appcompat.widget.d$a */
    public class a implements C1714w.c {

        /* renamed from: a */
        public final int[] f8277a = {C1533R.drawable.abc_textfield_search_default_mtrl_alpha, C1533R.drawable.abc_textfield_default_mtrl_alpha, C1533R.drawable.abc_ab_share_pack_mtrl_alpha};

        /* renamed from: b */
        public final int[] f8278b = {C1533R.drawable.abc_ic_commit_search_api_mtrl_alpha, C1533R.drawable.abc_seekbar_tick_mark_material, C1533R.drawable.abc_ic_menu_share_mtrl_alpha, C1533R.drawable.abc_ic_menu_copy_mtrl_am_alpha, C1533R.drawable.abc_ic_menu_cut_mtrl_alpha, C1533R.drawable.abc_ic_menu_selectall_mtrl_alpha, C1533R.drawable.abc_ic_menu_paste_mtrl_am_alpha};

        /* renamed from: c */
        public final int[] f8279c = {C1533R.drawable.abc_textfield_activated_mtrl_alpha, C1533R.drawable.abc_textfield_search_activated_mtrl_alpha, C1533R.drawable.abc_cab_background_top_mtrl_alpha, C1533R.drawable.abc_text_cursor_material, C1533R.drawable.abc_text_select_handle_left_mtrl, C1533R.drawable.abc_text_select_handle_middle_mtrl, C1533R.drawable.abc_text_select_handle_right_mtrl};

        /* renamed from: d */
        public final int[] f8280d = {C1533R.drawable.abc_popup_background_mtrl_mult, C1533R.drawable.abc_cab_background_internal_bg, C1533R.drawable.abc_menu_hardkey_panel_mtrl_mult};

        /* renamed from: e */
        public final int[] f8281e = {C1533R.drawable.abc_tab_indicator_material, C1533R.drawable.abc_textfield_search_material};

        /* renamed from: f */
        public final int[] f8282f = {C1533R.drawable.abc_btn_check_material, C1533R.drawable.abc_btn_radio_material, C1533R.drawable.abc_btn_check_material_anim, C1533R.drawable.abc_btn_radio_material_anim};

        @Override // androidx.appcompat.widget.C1714w.c
        /* renamed from: a */
        public Drawable mo5629a(@NonNull C1714w c1714w, @NonNull Context context, int i14) {
            if (i14 == C1533R.drawable.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{c1714w.m5885i(context, C1533R.drawable.abc_cab_background_internal_bg), c1714w.m5885i(context, C1533R.drawable.abc_cab_background_top_mtrl_alpha)});
            }
            if (i14 == C1533R.drawable.abc_ratingbar_material) {
                return m5640l(c1714w, context, C1533R.dimen.abc_star_big);
            }
            if (i14 == C1533R.drawable.abc_ratingbar_indicator_material) {
                return m5640l(c1714w, context, C1533R.dimen.abc_star_medium);
            }
            if (i14 == C1533R.drawable.abc_ratingbar_small_material) {
                return m5640l(c1714w, context, C1533R.dimen.abc_star_small);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C1714w.c
        /* renamed from: b */
        public ColorStateList mo5630b(@NonNull Context context, int i14) {
            if (i14 == C1533R.drawable.abc_edit_text_material) {
                return C31123a.m92801a(context, C1533R.color.abc_tint_edittext);
            }
            if (i14 == C1533R.drawable.abc_switch_track_mtrl_alpha) {
                return C31123a.m92801a(context, C1533R.color.abc_tint_switch_track);
            }
            if (i14 == C1533R.drawable.abc_switch_thumb_material) {
                return m5639k(context);
            }
            if (i14 == C1533R.drawable.abc_btn_default_mtrl_shape) {
                return m5638j(context);
            }
            if (i14 == C1533R.drawable.abc_btn_borderless_material) {
                return m5635g(context);
            }
            if (i14 == C1533R.drawable.abc_btn_colored_material) {
                return m5637i(context);
            }
            if (i14 == C1533R.drawable.abc_spinner_mtrl_am_alpha || i14 == C1533R.drawable.abc_spinner_textfield_background_material) {
                return C31123a.m92801a(context, C1533R.color.abc_tint_spinner);
            }
            if (m5634f(this.f8278b, i14)) {
                return C1679a0.m5602e(context, C1533R.attr.colorControlNormal);
            }
            if (m5634f(this.f8281e, i14)) {
                return C31123a.m92801a(context, C1533R.color.abc_tint_default);
            }
            if (m5634f(this.f8282f, i14)) {
                return C31123a.m92801a(context, C1533R.color.abc_tint_btn_checkable);
            }
            if (i14 == C1533R.drawable.abc_seekbar_thumb_material) {
                return C31123a.m92801a(context, C1533R.color.abc_tint_seek_thumb);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C1714w.c
        /* renamed from: c */
        public PorterDuff.Mode mo5631c(int i14) {
            if (i14 == C1533R.drawable.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C1714w.c
        /* renamed from: d */
        public boolean mo5632d(@NonNull Context context, int i14, @NonNull Drawable drawable) {
            if (i14 == C1533R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m5641m(layerDrawable.findDrawableByLayerId(R.id.background), C1679a0.m5600c(context, C1533R.attr.colorControlNormal), C1684d.f8274b);
                m5641m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), C1679a0.m5600c(context, C1533R.attr.colorControlNormal), C1684d.f8274b);
                m5641m(layerDrawable.findDrawableByLayerId(R.id.progress), C1679a0.m5600c(context, C1533R.attr.colorControlActivated), C1684d.f8274b);
                return true;
            }
            if (i14 != C1533R.drawable.abc_ratingbar_material && i14 != C1533R.drawable.abc_ratingbar_indicator_material && i14 != C1533R.drawable.abc_ratingbar_small_material) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m5641m(layerDrawable2.findDrawableByLayerId(R.id.background), C1679a0.m5599b(context, C1533R.attr.colorControlNormal), C1684d.f8274b);
            m5641m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), C1679a0.m5600c(context, C1533R.attr.colorControlActivated), C1684d.f8274b);
            m5641m(layerDrawable2.findDrawableByLayerId(R.id.progress), C1679a0.m5600c(context, C1533R.attr.colorControlActivated), C1684d.f8274b);
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0060 A[RETURN] */
        @Override // androidx.appcompat.widget.C1714w.c
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean mo5633e(@androidx.annotation.NonNull android.content.Context r6, int r7, @androidx.annotation.NonNull android.graphics.drawable.Drawable r8) {
            /*
                r5 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.C1684d.m5620a()
                int[] r1 = r5.f8277a
                boolean r1 = r5.m5634f(r1, r7)
                r2 = 1
                r3 = 0
                r4 = -1
                if (r1 == 0) goto L14
                int r5 = androidx.appcompat.C1533R.attr.colorControlNormal
            L11:
                r1 = r2
            L12:
                r7 = r4
                goto L49
            L14:
                int[] r1 = r5.f8279c
                boolean r1 = r5.m5634f(r1, r7)
                if (r1 == 0) goto L1f
                int r5 = androidx.appcompat.C1533R.attr.colorControlActivated
                goto L11
            L1f:
                int[] r1 = r5.f8280d
                boolean r5 = r5.m5634f(r1, r7)
                r1 = 16842801(0x1010031, float:2.3693695E-38)
                if (r5 == 0) goto L2e
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            L2c:
                r5 = r1
                goto L11
            L2e:
                int r5 = androidx.appcompat.C1533R.drawable.abc_list_divider_mtrl_alpha
                if (r7 != r5) goto L41
                r5 = 1109603123(0x42233333, float:40.8)
                int r5 = java.lang.Math.round(r5)
                r7 = 16842800(0x1010030, float:2.3693693E-38)
                r1 = r7
                r7 = r5
                r5 = r1
                r1 = r2
                goto L49
            L41:
                int r5 = androidx.appcompat.C1533R.drawable.abc_dialog_material_background
                if (r7 != r5) goto L46
                goto L2c
            L46:
                r5 = r3
                r1 = r5
                goto L12
            L49:
                if (r1 == 0) goto L60
                android.graphics.drawable.Drawable r8 = r8.mutate()
                int r5 = androidx.appcompat.widget.C1679a0.m5600c(r6, r5)
                android.graphics.PorterDuffColorFilter r5 = androidx.appcompat.widget.C1684d.m5622e(r5, r0)
                r8.setColorFilter(r5)
                if (r7 == r4) goto L5f
                r8.setAlpha(r7)
            L5f:
                return r2
            L60:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C1684d.a.mo5633e(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        /* renamed from: f */
        public final boolean m5634f(int[] iArr, int i14) {
            for (int i15 : iArr) {
                if (i15 == i14) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: g */
        public final ColorStateList m5635g(@NonNull Context context) {
            return m5636h(context, 0);
        }

        /* renamed from: h */
        public final ColorStateList m5636h(@NonNull Context context, int i14) {
            int iM5600c = C1679a0.m5600c(context, C1533R.attr.colorControlHighlight);
            return new ColorStateList(new int[][]{C1679a0.f8249b, C1679a0.f8252e, C1679a0.f8250c, C1679a0.f8256i}, new int[]{C1679a0.m5599b(context, C1533R.attr.colorButtonNormal), C7441b.m31274l(iM5600c, i14), C7441b.m31274l(iM5600c, i14), i14});
        }

        /* renamed from: i */
        public final ColorStateList m5637i(@NonNull Context context) {
            return m5636h(context, C1679a0.m5600c(context, C1533R.attr.colorAccent));
        }

        /* renamed from: j */
        public final ColorStateList m5638j(@NonNull Context context) {
            return m5636h(context, C1679a0.m5600c(context, C1533R.attr.colorButtonNormal));
        }

        /* renamed from: k */
        public final ColorStateList m5639k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListM5602e = C1679a0.m5602e(context, C1533R.attr.colorSwitchThumbNormal);
            if (colorStateListM5602e == null || !colorStateListM5602e.isStateful()) {
                iArr[0] = C1679a0.f8249b;
                iArr2[0] = C1679a0.m5599b(context, C1533R.attr.colorSwitchThumbNormal);
                iArr[1] = C1679a0.f8253f;
                iArr2[1] = C1679a0.m5600c(context, C1533R.attr.colorControlActivated);
                iArr[2] = C1679a0.f8256i;
                iArr2[2] = C1679a0.m5600c(context, C1533R.attr.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = C1679a0.f8249b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListM5602e.getColorForState(iArr3, 0);
                iArr[1] = C1679a0.f8253f;
                iArr2[1] = C1679a0.m5600c(context, C1533R.attr.colorControlActivated);
                iArr[2] = C1679a0.f8256i;
                iArr2[2] = colorStateListM5602e.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        /* renamed from: l */
        public final LayerDrawable m5640l(@NonNull C1714w c1714w, @NonNull Context context, int i14) throws Resources.NotFoundException {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i14);
            Drawable drawableM5885i = c1714w.m5885i(context, C1533R.drawable.abc_star_black_48dp);
            Drawable drawableM5885i2 = c1714w.m5885i(context, C1533R.drawable.abc_star_half_black_48dp);
            if ((drawableM5885i instanceof BitmapDrawable) && drawableM5885i.getIntrinsicWidth() == dimensionPixelSize && drawableM5885i.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableM5885i;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableM5885i.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableM5885i.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableM5885i2 instanceof BitmapDrawable) && drawableM5885i2.getIntrinsicWidth() == dimensionPixelSize && drawableM5885i2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableM5885i2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableM5885i2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableM5885i2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        /* renamed from: m */
        public final void m5641m(Drawable drawable, int i14, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = C1684d.f8274b;
            }
            drawableMutate.setColorFilter(C1684d.m5622e(i14, mode));
        }
    }

    /* renamed from: b */
    public static synchronized C1684d m5621b() {
        try {
            if (f8275c == null) {
                m5623h();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f8275c;
    }

    /* renamed from: e */
    public static synchronized PorterDuffColorFilter m5622e(int i14, PorterDuff.Mode mode) {
        return C1714w.m5876k(i14, mode);
    }

    /* renamed from: h */
    public static synchronized void m5623h() {
        if (f8275c == null) {
            C1684d c1684d = new C1684d();
            f8275c = c1684d;
            c1684d.f8276a = C1714w.m5875g();
            f8275c.f8276a.m5893t(new a());
        }
    }

    /* renamed from: i */
    public static void m5624i(Drawable drawable, C1685d0 c1685d0, int[] iArr) {
        C1714w.m5879v(drawable, c1685d0, iArr);
    }

    /* renamed from: c */
    public synchronized Drawable m5625c(@NonNull Context context, int i14) {
        return this.f8276a.m5885i(context, i14);
    }

    /* renamed from: d */
    public synchronized Drawable m5626d(@NonNull Context context, int i14, boolean z14) {
        return this.f8276a.m5886j(context, i14, z14);
    }

    /* renamed from: f */
    public synchronized ColorStateList m5627f(@NonNull Context context, int i14) {
        return this.f8276a.m5887l(context, i14);
    }

    /* renamed from: g */
    public synchronized void m5628g(@NonNull Context context) {
        this.f8276a.m5891r(context);
    }
}
