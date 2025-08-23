package p337j6;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4176a;
import java.nio.ByteBuffer;

/* compiled from: SimpleMetadataDecoder.java */
/* renamed from: j6.c */
/* loaded from: classes12.dex */
public abstract class AbstractC36164c implements InterfaceC36162a {
    @Override // p337j6.InterfaceC36162a
    /* renamed from: a */
    public final Metadata mo108224a(C36163b c36163b) {
        ByteBuffer byteBuffer = (ByteBuffer) C4176a.m19074e(c36163b.f23225g);
        C4176a.m19070a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return mo108225b(c36163b, byteBuffer);
    }

    /* renamed from: b */
    public abstract Metadata mo108225b(C36163b c36163b, ByteBuffer byteBuffer);
}
