package p528q5;

import androidx.media3.common.C4165a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.image.ImageDecoderException;
import p399l5.InterfaceC42992d;
import p528q5.C61954a;

/* compiled from: ImageDecoder.java */
/* renamed from: q5.c */
/* loaded from: classes.dex */
public interface InterfaceC61956c extends InterfaceC42992d<DecoderInputBuffer, AbstractC61958e, ImageDecoderException> {

    /* compiled from: ImageDecoder.java */
    /* renamed from: q5.c$a */
    public interface a {

        /* renamed from: a */
        public static final a f246301a = new C61954a.c();

        /* renamed from: a */
        int mo193206a(C4165a c4165a);

        /* renamed from: b */
        InterfaceC61956c mo193207b();
    }

    @Override // p399l5.InterfaceC42992d
    /* renamed from: a */
    AbstractC61958e mo135594a() throws ImageDecoderException;

    /* renamed from: c */
    void m193209c(DecoderInputBuffer decoderInputBuffer) throws ImageDecoderException;
}
