package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import vl3.C78027b;
import vl3.C78028c;

/* compiled from: CalendarStyle.java */
/* renamed from: com.google.android.material.datepicker.b */
/* loaded from: classes10.dex */
public final class C18925b {

    /* renamed from: a */
    @NonNull
    public final C18924a f61988a;

    /* renamed from: b */
    @NonNull
    public final C18924a f61989b;

    /* renamed from: c */
    @NonNull
    public final C18924a f61990c;

    /* renamed from: d */
    @NonNull
    public final C18924a f61991d;

    /* renamed from: e */
    @NonNull
    public final C18924a f61992e;

    /* renamed from: f */
    @NonNull
    public final C18924a f61993f;

    /* renamed from: g */
    @NonNull
    public final C18924a f61994g;

    /* renamed from: h */
    @NonNull
    public final Paint f61995h;

    public C18925b(@NonNull Context context) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C78027b.m245187d(context, C18818R.attr.materialCalendarStyle, C18932i.class.getCanonicalName()), C18818R.styleable.MaterialCalendar);
        this.f61988a = C18924a.m50693a(context, typedArrayObtainStyledAttributes.getResourceId(C18818R.styleable.MaterialCalendar_dayStyle, 0));
        this.f61994g = C18924a.m50693a(context, typedArrayObtainStyledAttributes.getResourceId(C18818R.styleable.MaterialCalendar_dayInvalidStyle, 0));
        this.f61989b = C18924a.m50693a(context, typedArrayObtainStyledAttributes.getResourceId(C18818R.styleable.MaterialCalendar_daySelectedStyle, 0));
        this.f61990c = C18924a.m50693a(context, typedArrayObtainStyledAttributes.getResourceId(C18818R.styleable.MaterialCalendar_dayTodayStyle, 0));
        ColorStateList colorStateListM245190a = C78028c.m245190a(context, typedArrayObtainStyledAttributes, C18818R.styleable.MaterialCalendar_rangeFillColor);
        this.f61991d = C18924a.m50693a(context, typedArrayObtainStyledAttributes.getResourceId(C18818R.styleable.MaterialCalendar_yearStyle, 0));
        this.f61992e = C18924a.m50693a(context, typedArrayObtainStyledAttributes.getResourceId(C18818R.styleable.MaterialCalendar_yearSelectedStyle, 0));
        this.f61993f = C18924a.m50693a(context, typedArrayObtainStyledAttributes.getResourceId(C18818R.styleable.MaterialCalendar_yearTodayStyle, 0));
        Paint paint = new Paint();
        this.f61995h = paint;
        paint.setColor(colorStateListM245190a.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
