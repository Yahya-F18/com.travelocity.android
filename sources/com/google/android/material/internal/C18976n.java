package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: ToolbarUtils.java */
/* renamed from: com.google.android.material.internal.n */
/* loaded from: classes10.dex */
public class C18976n {

    /* renamed from: a */
    public static final Comparator<View> f62405a = new a();

    /* compiled from: ToolbarUtils.java */
    /* renamed from: com.google.android.material.internal.n$a */
    public class a implements Comparator<View> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            return view.getTop() - view2.getTop();
        }
    }

    /* renamed from: a */
    public static ImageView m51110a(@NonNull Toolbar toolbar, Drawable drawable) {
        ImageView imageView;
        Drawable drawable2;
        if (drawable == null) {
            return null;
        }
        for (int i14 = 0; i14 < toolbar.getChildCount(); i14++) {
            View childAt = toolbar.getChildAt(i14);
            if ((childAt instanceof ImageView) && (drawable2 = (imageView = (ImageView) childAt).getDrawable()) != null && drawable2.getConstantState() != null && drawable2.getConstantState().equals(drawable.getConstantState())) {
                return imageView;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static ImageView m51111b(@NonNull Toolbar toolbar) {
        return m51110a(toolbar, toolbar.getLogo());
    }

    /* renamed from: c */
    public static ImageButton m51112c(@NonNull Toolbar toolbar) {
        Drawable navigationIcon = toolbar.getNavigationIcon();
        if (navigationIcon == null) {
            return null;
        }
        for (int i14 = 0; i14 < toolbar.getChildCount(); i14++) {
            View childAt = toolbar.getChildAt(i14);
            if (childAt instanceof ImageButton) {
                ImageButton imageButton = (ImageButton) childAt;
                if (imageButton.getDrawable() == navigationIcon) {
                    return imageButton;
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public static TextView m51113d(@NonNull Toolbar toolbar) {
        List<TextView> listM51114e = m51114e(toolbar, toolbar.getSubtitle());
        if (listM51114e.isEmpty()) {
            return null;
        }
        return (TextView) Collections.max(listM51114e, f62405a);
    }

    /* renamed from: e */
    public static List<TextView> m51114e(@NonNull Toolbar toolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < toolbar.getChildCount(); i14++) {
            View childAt = toolbar.getChildAt(i14);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public static TextView m51115f(@NonNull Toolbar toolbar) {
        List<TextView> listM51114e = m51114e(toolbar, toolbar.getTitle());
        if (listM51114e.isEmpty()) {
            return null;
        }
        return (TextView) Collections.min(listM51114e, f62405a);
    }
}
