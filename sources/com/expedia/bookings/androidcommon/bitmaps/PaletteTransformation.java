package com.expedia.bookings.androidcommon.bitmaps;

import android.graphics.Bitmap;
import com.squareup.picasso.InterfaceC20365c0;
import java.util.Map;
import java.util.WeakHashMap;
import p442n7.C53794b;

/* loaded from: classes3.dex */
public final class PaletteTransformation implements InterfaceC20365c0 {
    private static final PaletteTransformation INSTANCE = new PaletteTransformation();
    private static final Map<Bitmap, C53794b> CACHE = new WeakHashMap();

    private PaletteTransformation() {
    }

    public static C53794b getPalette(Bitmap bitmap) {
        return CACHE.get(bitmap);
    }

    public static PaletteTransformation instance() {
        return INSTANCE;
    }

    @Override // com.squareup.picasso.InterfaceC20365c0
    public String key() {
        return "Palette";
    }

    @Override // com.squareup.picasso.InterfaceC20365c0
    public Bitmap transform(Bitmap bitmap) {
        CACHE.put(bitmap, C53794b.m168613c(bitmap));
        return bitmap;
    }
}
