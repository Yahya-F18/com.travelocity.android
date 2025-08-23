package le0;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8017i;
import ee0.InterfaceC24630u;
import java.io.IOException;

/* compiled from: ParcelFileDescriptorBitmapDecoder.java */
/* renamed from: le0.u */
/* loaded from: classes17.dex */
public final class C43704u implements InterfaceC8017i<ParcelFileDescriptor, Bitmap> {

    /* renamed from: a */
    public final C43695l f174977a;

    public C43704u(C43695l c43695l) {
        this.f174977a = c43695l;
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC24630u<Bitmap> mo33024a(@NonNull ParcelFileDescriptor parcelFileDescriptor, int i14, int i15, @NonNull C8015g c8015g) throws IOException {
        return this.f174977a.m137173d(parcelFileDescriptor, i14, i15, c8015g);
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo33025b(@NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull C8015g c8015g) {
        return m137208e(parcelFileDescriptor) && this.f174977a.m137178o(parcelFileDescriptor);
    }

    /* renamed from: e */
    public final boolean m137208e(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }
}
