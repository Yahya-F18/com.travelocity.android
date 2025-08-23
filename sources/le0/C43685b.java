package le0;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.EnumC8011c;
import ce0.InterfaceC8018j;
import ee0.InterfaceC24630u;
import fe0.InterfaceC27041d;
import java.io.File;

/* compiled from: BitmapDrawableEncoder.java */
/* renamed from: le0.b */
/* loaded from: classes17.dex */
public class C43685b implements InterfaceC8018j<BitmapDrawable> {

    /* renamed from: a */
    public final InterfaceC27041d f174912a;

    /* renamed from: b */
    public final InterfaceC8018j<Bitmap> f174913b;

    public C43685b(InterfaceC27041d interfaceC27041d, InterfaceC8018j<Bitmap> interfaceC8018j) {
        this.f174912a = interfaceC27041d;
        this.f174913b = interfaceC8018j;
    }

    @Override // ce0.InterfaceC8018j
    @NonNull
    /* renamed from: a */
    public EnumC8011c mo33026a(@NonNull C8015g c8015g) {
        return this.f174913b.mo33026a(c8015g);
    }

    @Override // ce0.InterfaceC8012d
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo33009b(@NonNull InterfaceC24630u<BitmapDrawable> interfaceC24630u, @NonNull File file, @NonNull C8015g c8015g) {
        return this.f174913b.mo33009b(new C43688e(interfaceC24630u.get().getBitmap(), this.f174912a), file, c8015g);
    }
}
