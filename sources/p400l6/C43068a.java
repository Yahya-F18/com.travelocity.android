package p400l6;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p337j6.AbstractC36164c;
import p337j6.C36163b;

/* compiled from: EventMessageDecoder.java */
/* renamed from: l6.a */
/* loaded from: classes12.dex */
public final class C43068a extends AbstractC36164c {
    @Override // p337j6.AbstractC36164c
    /* renamed from: b */
    public Metadata mo108225b(C36163b c36163b, ByteBuffer byteBuffer) {
        return new Metadata(m135798c(new C4212y(byteBuffer.array(), byteBuffer.limit())));
    }

    /* renamed from: c */
    public EventMessage m135798c(C4212y c4212y) {
        return new EventMessage((String) C4176a.m19074e(c4212y.m19382B()), (String) C4176a.m19074e(c4212y.m19382B()), c4212y.m19381A(), c4212y.m19381A(), Arrays.copyOfRange(c4212y.m19408e(), c4212y.m19409f(), c4212y.m19410g()));
    }
}
