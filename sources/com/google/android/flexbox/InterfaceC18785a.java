package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* compiled from: FlexContainer.java */
/* renamed from: com.google.android.flexbox.a */
/* loaded from: classes10.dex */
public interface InterfaceC18785a {
    /* renamed from: a */
    void mo49545a(View view, int i14, int i15, C18786b c18786b);

    /* renamed from: b */
    View mo49546b(int i14);

    /* renamed from: c */
    int mo49547c(int i14, int i15, int i16);

    /* renamed from: d */
    int mo49548d(View view);

    /* renamed from: e */
    View mo49549e(int i14);

    /* renamed from: f */
    int mo49550f(View view, int i14, int i15);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<C18786b> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    /* renamed from: h */
    int mo49552h(int i14, int i15, int i16);

    /* renamed from: i */
    void mo49553i(C18786b c18786b);

    /* renamed from: j */
    void mo49554j(int i14, View view);

    /* renamed from: k */
    boolean mo49555k();

    void setFlexLines(List<C18786b> list);
}
