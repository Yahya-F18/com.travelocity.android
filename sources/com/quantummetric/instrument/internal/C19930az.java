package com.quantummetric.instrument.internal;

import android.view.View;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.platform.AndroidComposeView;

/* renamed from: com.quantummetric.instrument.internal.az */
/* loaded from: classes11.dex */
public final class C19930az extends C19965ce {
    public C19930az(View view) {
        super(view);
    }

    /* renamed from: a */
    public static LayoutNode m56372a(View view) {
        try {
            if (C20029j.m57357m(view)) {
                return ((AndroidComposeView) view).getRoot();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
