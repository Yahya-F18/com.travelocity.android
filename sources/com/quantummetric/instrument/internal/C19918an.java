package com.quantummetric.instrument.internal;

import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: com.quantummetric.instrument.internal.an */
/* loaded from: classes11.dex */
public final class C19918an extends C19919ao {

    /* renamed from: b */
    private WeakReference<Bitmap> f66767b;

    public C19918an(View view) {
        super(view);
        try {
            if (C20029j.m57330a(view.getClass().getSimpleName())) {
                Object objM56169b = C19905aa.m56169b(view, "mBitmap");
                if (objM56169b instanceof Bitmap) {
                    Bitmap bitmap = (Bitmap) objM56169b;
                    if (!bitmap.isRecycled()) {
                        this.f66767b = new WeakReference<>(bitmap);
                        this.f66768a = bitmap.getGenerationId();
                    }
                }
            }
        } catch (Throwable unused) {
        }
        if (this.f66767b == null) {
            this.f66767b = new WeakReference<>(null);
        }
    }

    /* renamed from: a */
    public final Bitmap m56308a() {
        return this.f66767b.get();
    }
}
