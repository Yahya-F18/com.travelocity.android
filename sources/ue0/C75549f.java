package ue0;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* compiled from: ImageViewTargetFactory.java */
/* renamed from: ue0.f */
/* loaded from: classes17.dex */
public class C75549f {
    @NonNull
    /* renamed from: a */
    public <Z> AbstractC75552i<ImageView, Z> m236766a(@NonNull ImageView imageView, @NonNull Class<Z> cls) {
        if (Bitmap.class.equals(cls)) {
            return new C75545b(imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new C75547d(imageView);
        }
        throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
