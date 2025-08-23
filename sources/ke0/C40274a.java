package ke0;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.util.Log;
import android.util.Size;
import androidx.annotation.NonNull;
import ce0.C8014f;
import ce0.C8015g;
import ce0.EnumC8010b;
import ce0.EnumC8016h;
import le0.AbstractC43694k;
import le0.C43695l;
import le0.C43700q;

/* compiled from: DefaultOnHeaderDecodedListener.java */
/* renamed from: ke0.a */
/* loaded from: classes17.dex */
public final class C40274a implements ImageDecoder.OnHeaderDecodedListener {

    /* renamed from: a */
    public final C43700q f156672a = C43700q.m137188b();

    /* renamed from: b */
    public final int f156673b;

    /* renamed from: c */
    public final int f156674c;

    /* renamed from: d */
    public final EnumC8010b f156675d;

    /* renamed from: e */
    public final AbstractC43694k f156676e;

    /* renamed from: f */
    public final boolean f156677f;

    /* renamed from: g */
    public final EnumC8016h f156678g;

    /* compiled from: DefaultOnHeaderDecodedListener.java */
    /* renamed from: ke0.a$a */
    public class a implements ImageDecoder.OnPartialImageListener {
        public a() {
        }

        @Override // android.graphics.ImageDecoder.OnPartialImageListener
        public boolean onPartialImage(@NonNull ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public C40274a(int i14, int i15, @NonNull C8015g c8015g) {
        this.f156673b = i14;
        this.f156674c = i15;
        this.f156675d = (EnumC8010b) c8015g.m33020c(C43695l.f174936f);
        this.f156676e = (AbstractC43694k) c8015g.m33020c(AbstractC43694k.f174931h);
        C8014f<Boolean> c8014f = C43695l.f174940j;
        this.f156677f = c8015g.m33020c(c8014f) != null && ((Boolean) c8015g.m33020c(c8014f)).booleanValue();
        this.f156678g = (EnumC8016h) c8015g.m33020c(C43695l.f174937g);
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public void onHeaderDecoded(@NonNull ImageDecoder imageDecoder, @NonNull ImageDecoder.ImageInfo imageInfo, @NonNull ImageDecoder.Source source) {
        if (this.f156672a.m137195e(this.f156673b, this.f156674c, this.f156677f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f156675d == EnumC8010b.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        int width = this.f156673b;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f156674c;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fMo137155b = this.f156676e.mo137155b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fMo137155b);
        int iRound2 = Math.round(size.getHeight() * fMo137155b);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + fMo137155b);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        EnumC8016h enumC8016h = this.f156678g;
        if (enumC8016h != null) {
            imageDecoder.setTargetColorSpace(ColorSpace.get((enumC8016h == EnumC8016h.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
        }
    }
}
