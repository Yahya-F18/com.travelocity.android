package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import p423m3.C46023c1;
import rl3.InterfaceC65709a;

@Deprecated
/* loaded from: classes10.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.AbstractC3722c<View> {

    /* renamed from: a */
    public int f63189a;

    /* renamed from: com.google.android.material.transformation.ExpandableBehavior$a */
    public class ViewTreeObserverOnPreDrawListenerC19106a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: d */
        public final /* synthetic */ View f63190d;

        /* renamed from: e */
        public final /* synthetic */ int f63191e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC65709a f63192f;

        public ViewTreeObserverOnPreDrawListenerC19106a(View view, int i14, InterfaceC65709a interfaceC65709a) {
            this.f63190d = view;
            this.f63191e = i14;
            this.f63192f = interfaceC65709a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f63190d.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f63189a == this.f63191e) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                InterfaceC65709a interfaceC65709a = this.f63192f;
                expandableBehavior.mo52091d((View) interfaceC65709a, this.f63190d, interfaceC65709a.mo50845a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f63189a = 0;
    }

    /* renamed from: b */
    public final boolean m52089b(boolean z14) {
        if (!z14) {
            return this.f63189a == 1;
        }
        int i14 = this.f63189a;
        return i14 == 0 || i14 == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public InterfaceC65709a m52090c(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view) {
        List<View> listM16162l = coordinatorLayout.m16162l(view);
        int size = listM16162l.size();
        for (int i14 = 0; i14 < size; i14++) {
            View view2 = listM16162l.get(i14);
            if (layoutDependsOn(coordinatorLayout, view, view2)) {
                return (InterfaceC65709a) view2;
            }
        }
        return null;
    }

    /* renamed from: d */
    public abstract boolean mo52091d(View view, View view2, boolean z14, boolean z15);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public abstract boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
        InterfaceC65709a interfaceC65709a = (InterfaceC65709a) view2;
        if (!m52089b(interfaceC65709a.mo50845a())) {
            return false;
        }
        this.f63189a = interfaceC65709a.mo50845a() ? 1 : 2;
        return mo52091d((View) interfaceC65709a, view, interfaceC65709a.mo50845a(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i14) {
        InterfaceC65709a interfaceC65709aM52090c;
        if (C46023c1.m144986S(view) || (interfaceC65709aM52090c = m52090c(coordinatorLayout, view)) == null || !m52089b(interfaceC65709aM52090c.mo50845a())) {
            return false;
        }
        int i15 = interfaceC65709aM52090c.mo50845a() ? 1 : 2;
        this.f63189a = i15;
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC19106a(view, i15, interfaceC65709aM52090c));
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63189a = 0;
    }
}
