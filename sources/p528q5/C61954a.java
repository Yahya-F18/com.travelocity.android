package p528q5;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.InterfaceC4370j2;
import androidx.media3.exoplayer.image.ImageDecoderException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import p200e5.C24025v;
import p399l5.AbstractC42994f;
import p439n4.C53672a;
import p528q5.InterfaceC61956c;

/* compiled from: BitmapFactoryImageDecoder.java */
/* renamed from: q5.a */
/* loaded from: classes.dex */
public final class C61954a extends AbstractC42994f<DecoderInputBuffer, AbstractC61958e, ImageDecoderException> implements InterfaceC61956c {

    /* renamed from: o */
    public final b f246298o;

    /* compiled from: BitmapFactoryImageDecoder.java */
    /* renamed from: q5.a$a */
    public class a extends AbstractC61958e {
        public a() {
        }

        @Override // p399l5.AbstractC42993e
        /* renamed from: y */
        public void mo135597y() {
            C61954a.this.m135613s(this);
        }
    }

    /* compiled from: BitmapFactoryImageDecoder.java */
    /* renamed from: q5.a$b */
    public interface b {
        /* renamed from: a */
        Bitmap mo193204a(byte[] bArr, int i14) throws ImageDecoderException;
    }

    /* compiled from: BitmapFactoryImageDecoder.java */
    /* renamed from: q5.a$c */
    public static final class c implements InterfaceC61956c.a {

        /* renamed from: b */
        public final b f246300b = new b() { // from class: q5.b
            @Override // p528q5.C61954a.b
            /* renamed from: a */
            public final Bitmap mo193204a(byte[] bArr, int i14) {
                return C61954a.m193198A(bArr, i14);
            }
        };

        @Override // p528q5.InterfaceC61956c.a
        /* renamed from: a */
        public int mo193206a(C4165a c4165a) {
            String str = c4165a.f22776l;
            return (str == null || !C24025v.m70764p(str)) ? InterfaceC4370j2.m20567h(0) : C4197k0.m19197G0(c4165a.f22776l) ? InterfaceC4370j2.m20567h(4) : InterfaceC4370j2.m20567h(1);
        }

        @Override // p528q5.InterfaceC61956c.a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C61954a mo193207b() {
            return new C61954a(this.f246300b, null);
        }
    }

    public /* synthetic */ C61954a(b bVar, a aVar) {
        this(bVar);
    }

    /* renamed from: A */
    public static Bitmap m193198A(byte[] bArr, int i14) throws IOException, ImageDecoderException {
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i14);
        if (bitmapDecodeByteArray == null) {
            throw new ImageDecoderException("Could not decode image data with BitmapFactory. (data.length = " + bArr.length + ", input length = " + i14 + ")");
        }
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr, 0, i14);
            try {
                C53672a c53672a = new C53672a(byteArrayInputStream);
                byteArrayInputStream.close();
                int iM168315l = c53672a.m168315l();
                if (iM168315l == 0) {
                    return bitmapDecodeByteArray;
                }
                Matrix matrix = new Matrix();
                matrix.postRotate(iM168315l);
                return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
            } finally {
            }
        } catch (IOException e14) {
            throw new ImageDecoderException(e14);
        }
    }

    @Override // p399l5.AbstractC42994f
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public ImageDecoderException mo135605k(DecoderInputBuffer decoderInputBuffer, AbstractC61958e abstractC61958e, boolean z14) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) C4176a.m19074e(decoderInputBuffer.f23225g);
            C4176a.m19076g(byteBuffer.hasArray());
            C4176a.m19070a(byteBuffer.arrayOffset() == 0);
            abstractC61958e.f246303h = this.f246298o.mo193204a(byteBuffer.array(), byteBuffer.remaining());
            abstractC61958e.f171378e = decoderInputBuffer.f23227i;
            return null;
        } catch (ImageDecoderException e14) {
            return e14;
        }
    }

    @Override // p399l5.AbstractC42994f, p399l5.InterfaceC42992d
    /* renamed from: a */
    public /* bridge */ /* synthetic */ AbstractC61958e mo135594a() throws ImageDecoderException {
        return (AbstractC61958e) super.mo135594a();
    }

    @Override // p399l5.AbstractC42994f
    /* renamed from: h */
    public DecoderInputBuffer mo135602h() {
        return new DecoderInputBuffer(1);
    }

    @Override // p399l5.AbstractC42994f
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public AbstractC61958e mo135603i() {
        return new a();
    }

    @Override // p399l5.AbstractC42994f
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public ImageDecoderException mo135604j(Throwable th4) {
        return new ImageDecoderException("Unexpected decode error", th4);
    }

    public C61954a(b bVar) {
        super(new DecoderInputBuffer[1], new AbstractC61958e[1]);
        this.f246298o = bVar;
    }
}
