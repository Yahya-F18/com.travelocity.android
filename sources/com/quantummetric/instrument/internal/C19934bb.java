package com.quantummetric.instrument.internal;

import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import android.view.Window;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;

/* renamed from: com.quantummetric.instrument.internal.bb */
/* loaded from: classes11.dex */
public final class C19934bb extends C19965ce {

    /* renamed from: A */
    private int f66931A;

    /* renamed from: B */
    private int f66932B;

    public C19934bb(View view) {
        super(view);
    }

    /* renamed from: a */
    public static boolean m56473a(View view) {
        if (view.getParent() instanceof View) {
            return false;
        }
        String simpleName = view.getClass().getSimpleName();
        return simpleName.equals("DecorView") || simpleName.equals("PopupDecorView");
    }

    /* renamed from: u */
    private float m56474u() {
        View view = this.f67128E.get();
        if (view == null) {
            return -1.0f;
        }
        try {
            Window window = (Window) C19905aa.m56169b(view, "mWindow");
            if (window != null) {
                return window.getAttributes().dimAmount;
            }
            return -1.0f;
        } catch (Exception unused) {
            return -1.0f;
        }
    }

    @Override // com.quantummetric.instrument.internal.C19965ce, com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: j */
    public final void mo56335j() {
        super.mo56335j();
        View view = this.f67128E.get();
        if (view != null) {
            AbstractC19924at abstractC19924at = this.f66776e;
            if (abstractC19924at instanceof C19952bt) {
                ((C19952bt) abstractC19924at).f67057q = this.f66779h;
            }
            Drawable background = view.getBackground();
            if (background instanceof InsetDrawable) {
                Rect rectM57224b = C20020ed.m57224b(background);
                if (C20020ed.m57211a(rectM57224b)) {
                    int i14 = this.f66782k;
                    int i15 = rectM57224b.top;
                    int i16 = i14 - (rectM57224b.bottom + i15);
                    int i17 = this.f66781j;
                    int i18 = rectM57224b.left;
                    int i19 = i17 - (rectM57224b.right + i18);
                    int i24 = this.f66779h + i15;
                    int i25 = this.f66780i + i18;
                    if (i16 * i19 > 0) {
                        this.f66782k = i16;
                        this.f66781j = i19;
                        this.f66779h = i24;
                        this.f66780i = i25;
                    }
                }
            }
        }
        this.f66931A = C20020ed.m57222b(C20020ed.m57221b());
        this.f66932B = C20020ed.m57222b(C20020ed.m57185a());
    }

    @Override // com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: n */
    public final String mo56339n() {
        C20001dm c20001dm = new C20001dm();
        float fM56474u = m56474u();
        boolean z14 = false;
        if (fM56474u > 0.0f && fM56474u < 1.0f) {
            c20001dm.m57009a(C19994df.f67366F, C20020ed.m57225b(Color.argb((int) (fM56474u * 255.0f), 0, 0, 0)));
        }
        AbstractC19924at abstractC19924at = this.f66776e;
        boolean z15 = (abstractC19924at instanceof C19952bt) && ((C19952bt) abstractC19924at).f67056p;
        C20001dm c20001dmM57009a = c20001dm.m57009a(C19994df.f67383W, (String) Integer.valueOf(this.f66931A)).m57009a(C19994df.f67384X, (String) Integer.valueOf(this.f66932B)).m57009a(HeadingElement.JSON_PROPERTY_OVERFLOW, C19994df.f67382V);
        String str = C19994df.f67391ad;
        if (z15 && m56341p()) {
            z14 = true;
        }
        return c20001dmM57009a.m57012a(str, DevicePublicKeyStringDef.NONE, z14).toString();
    }
}
