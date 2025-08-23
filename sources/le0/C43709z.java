package le0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8017i;
import ee0.InterfaceC24630u;
import xe0.C82588l;

/* compiled from: UnitBitmapDecoder.java */
/* renamed from: le0.z */
/* loaded from: classes17.dex */
public final class C43709z implements InterfaceC8017i<Bitmap, Bitmap> {
    @Override // ce0.InterfaceC8017i
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC24630u<Bitmap> mo33024a(@NonNull Bitmap bitmap, int i14, int i15, @NonNull C8015g c8015g) {
        return new a(bitmap);
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo33025b(@NonNull Bitmap bitmap, @NonNull C8015g c8015g) {
        return true;
    }

    /* compiled from: UnitBitmapDecoder.java */
    /* renamed from: le0.z$a */
    public static final class a implements InterfaceC24630u<Bitmap> {

        /* renamed from: d */
        public final Bitmap f174995d;

        public a(@NonNull Bitmap bitmap) {
            this.f174995d = bitmap;
        }

        @Override // ee0.InterfaceC24630u
        @NonNull
        /* renamed from: b */
        public Class<Bitmap> mo72831b() {
            return Bitmap.class;
        }

        @Override // ee0.InterfaceC24630u
        @NonNull
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f174995d;
        }

        @Override // ee0.InterfaceC24630u
        public int getSize() {
            return C82588l.m260884g(this.f174995d);
        }

        @Override // ee0.InterfaceC24630u
        /* renamed from: a */
        public void mo72830a() {
        }
    }
}
