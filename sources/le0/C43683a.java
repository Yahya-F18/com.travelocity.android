package le0;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8017i;
import ee0.InterfaceC24630u;
import java.io.IOException;
import xe0.C82587k;

/* compiled from: BitmapDrawableDecoder.java */
/* renamed from: le0.a */
/* loaded from: classes17.dex */
public class C43683a<DataType> implements InterfaceC8017i<DataType, BitmapDrawable> {

    /* renamed from: a */
    public final InterfaceC8017i<DataType, Bitmap> f174899a;

    /* renamed from: b */
    public final Resources f174900b;

    public C43683a(@NonNull Resources resources, @NonNull InterfaceC8017i<DataType, Bitmap> interfaceC8017i) {
        this.f174900b = (Resources) C82587k.m260876d(resources);
        this.f174899a = (InterfaceC8017i) C82587k.m260876d(interfaceC8017i);
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: a */
    public InterfaceC24630u<BitmapDrawable> mo33024a(@NonNull DataType datatype, int i14, int i15, @NonNull C8015g c8015g) throws IOException {
        return C43703t.m137204d(this.f174900b, this.f174899a.mo33024a(datatype, i14, i15, c8015g));
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: b */
    public boolean mo33025b(@NonNull DataType datatype, @NonNull C8015g c8015g) throws IOException {
        return this.f174899a.mo33025b(datatype, c8015g);
    }
}
