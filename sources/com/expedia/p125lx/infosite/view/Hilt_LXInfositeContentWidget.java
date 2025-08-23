package com.expedia.p125lx.infosite.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.widget.NestedScrollView;
import ur3.C76323j;
import xr3.C83897f;
import xr3.InterfaceC83894c;

/* loaded from: classes5.dex */
public abstract class Hilt_LXInfositeContentWidget extends NestedScrollView implements InterfaceC83894c {
    private C76323j componentManager;
    private boolean injected;

    public Hilt_LXInfositeContentWidget(Context context) {
        super(context);
        inject();
    }

    public C76323j createComponentManager() {
        return new C76323j(this, false);
    }

    @Override // xr3.InterfaceC83893b
    public final Object generatedComponent() {
        return componentManager().generatedComponent();
    }

    public void inject() {
        if (this.injected) {
            return;
        }
        this.injected = true;
        ((LXInfositeContentWidget_GeneratedInjector) generatedComponent()).injectLXInfositeContentWidget((LXInfositeContentWidget) C83897f.m264099a(this));
    }

    @Override // xr3.InterfaceC83894c
    public final C76323j componentManager() {
        if (this.componentManager == null) {
            this.componentManager = createComponentManager();
        }
        return this.componentManager;
    }

    public Hilt_LXInfositeContentWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        inject();
    }

    public Hilt_LXInfositeContentWidget(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        inject();
    }
}
