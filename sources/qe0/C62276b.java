package qe0;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ee0.InterfaceC24630u;
import le0.C43703t;
import xe0.C82587k;

/* compiled from: BitmapDrawableTranscoder.java */
/* renamed from: qe0.b */
/* loaded from: classes17.dex */
public class C62276b implements InterfaceC62279e<Bitmap, BitmapDrawable> {

    /* renamed from: a */
    public final Resources f247959a;

    public C62276b(@NonNull Resources resources) {
        this.f247959a = (Resources) C82587k.m260876d(resources);
    }

    @Override // qe0.InterfaceC62279e
    /* renamed from: a */
    public InterfaceC24630u<BitmapDrawable> mo168283a(@NonNull InterfaceC24630u<Bitmap> interfaceC24630u, @NonNull C8015g c8015g) {
        return C43703t.m137204d(this.f247959a, interfaceC24630u);
    }
}
