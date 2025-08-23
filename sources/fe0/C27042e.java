package fe0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* compiled from: BitmapPoolAdapter.java */
/* renamed from: fe0.e */
/* loaded from: classes17.dex */
public class C27042e implements InterfaceC27041d {
    @Override // fe0.InterfaceC27041d
    /* renamed from: c */
    public void mo80243c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // fe0.InterfaceC27041d
    @NonNull
    /* renamed from: d */
    public Bitmap mo80244d(int i14, int i15, Bitmap.Config config) {
        return Bitmap.createBitmap(i14, i15, config);
    }

    @Override // fe0.InterfaceC27041d
    @NonNull
    /* renamed from: e */
    public Bitmap mo80245e(int i14, int i15, Bitmap.Config config) {
        return mo80244d(i14, i15, config);
    }

    @Override // fe0.InterfaceC27041d
    /* renamed from: b */
    public void mo80242b() {
    }

    @Override // fe0.InterfaceC27041d
    /* renamed from: a */
    public void mo80241a(int i14) {
    }
}
