package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import com.google.android.material.shape.C19006a;
import com.google.android.material.shape.MaterialShapeDrawable;
import p397l3.C42826i;
import p423m3.C46023c1;
import vl3.C78028c;

/* compiled from: CalendarItemStyle.java */
/* renamed from: com.google.android.material.datepicker.a */
/* loaded from: classes10.dex */
public final class C18924a {

    /* renamed from: a */
    @NonNull
    public final Rect f61982a;

    /* renamed from: b */
    public final ColorStateList f61983b;

    /* renamed from: c */
    public final ColorStateList f61984c;

    /* renamed from: d */
    public final ColorStateList f61985d;

    /* renamed from: e */
    public final int f61986e;

    /* renamed from: f */
    public final C19006a f61987f;

    public C18924a(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i14, C19006a c19006a, @NonNull Rect rect) {
        C42826i.m135057d(rect.left);
        C42826i.m135057d(rect.top);
        C42826i.m135057d(rect.right);
        C42826i.m135057d(rect.bottom);
        this.f61982a = rect;
        this.f61983b = colorStateList2;
        this.f61984c = colorStateList;
        this.f61985d = colorStateList3;
        this.f61986e = i14;
        this.f61987f = c19006a;
    }

    @NonNull
    /* renamed from: a */
    public static C18924a m50693a(@NonNull Context context, int i14) throws Resources.NotFoundException {
        C42826i.m135055b(i14 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i14, C18818R.styleable.MaterialCalendarItem);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(C18818R.styleable.MaterialCalendarItem_android_insetLeft, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(C18818R.styleable.MaterialCalendarItem_android_insetTop, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(C18818R.styleable.MaterialCalendarItem_android_insetRight, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(C18818R.styleable.MaterialCalendarItem_android_insetBottom, 0));
        ColorStateList colorStateListM245190a = C78028c.m245190a(context, typedArrayObtainStyledAttributes, C18818R.styleable.MaterialCalendarItem_itemFillColor);
        ColorStateList colorStateListM245190a2 = C78028c.m245190a(context, typedArrayObtainStyledAttributes, C18818R.styleable.MaterialCalendarItem_itemTextColor);
        ColorStateList colorStateListM245190a3 = C78028c.m245190a(context, typedArrayObtainStyledAttributes, C18818R.styleable.MaterialCalendarItem_itemStrokeColor);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.MaterialCalendarItem_itemStrokeWidth, 0);
        C19006a c19006aM51365m = C19006a.m51322b(context, typedArrayObtainStyledAttributes.getResourceId(C18818R.styleable.MaterialCalendarItem_itemShapeAppearance, 0), typedArrayObtainStyledAttributes.getResourceId(C18818R.styleable.MaterialCalendarItem_itemShapeAppearanceOverlay, 0)).m51365m();
        typedArrayObtainStyledAttributes.recycle();
        return new C18924a(colorStateListM245190a, colorStateListM245190a2, colorStateListM245190a3, dimensionPixelSize, c19006aM51365m, rect);
    }

    /* renamed from: b */
    public int m50694b() {
        return this.f61982a.bottom;
    }

    /* renamed from: c */
    public int m50695c() {
        return this.f61982a.top;
    }

    /* renamed from: d */
    public void m50696d(@NonNull TextView textView) {
        m50697e(textView, null);
    }

    /* renamed from: e */
    public void m50697e(@NonNull TextView textView, ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable();
        materialShapeDrawable.setShapeAppearanceModel(this.f61987f);
        materialShapeDrawable2.setShapeAppearanceModel(this.f61987f);
        if (colorStateList == null) {
            colorStateList = this.f61984c;
        }
        materialShapeDrawable.m51285b0(colorStateList);
        materialShapeDrawable.m51296i0(this.f61986e, this.f61985d);
        textView.setTextColor(this.f61983b);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f61983b.withAlpha(30), materialShapeDrawable, materialShapeDrawable2);
        Rect rect = this.f61982a;
        C46023c1.m145029r0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
