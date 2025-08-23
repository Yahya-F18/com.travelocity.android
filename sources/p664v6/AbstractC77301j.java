package p664v6;

import androidx.media3.common.util.C4176a;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.nio.ByteBuffer;
import p399l5.AbstractC42994f;

/* compiled from: SimpleSubtitleDecoder.java */
/* renamed from: v6.j */
/* loaded from: classes12.dex */
public abstract class AbstractC77301j extends AbstractC42994f<C77306o, AbstractC77307p, SubtitleDecoderException> implements InterfaceC77303l {

    /* renamed from: o */
    public final String f314091o;

    /* compiled from: SimpleSubtitleDecoder.java */
    /* renamed from: v6.j$a */
    public class a extends AbstractC77307p {
        public a() {
        }

        @Override // p399l5.AbstractC42993e
        /* renamed from: y */
        public void mo135597y() {
            AbstractC77301j.this.m135613s(this);
        }
    }

    public AbstractC77301j(String str) {
        super(new C77306o[2], new AbstractC77307p[2]);
        this.f314091o = str;
        m135616v(1024);
    }

    @Override // p399l5.AbstractC42994f
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException mo135605k(C77306o c77306o, AbstractC77307p abstractC77307p, boolean z14) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) C4176a.m19074e(c77306o.f23225g);
            abstractC77307p.m242606z(c77306o.f23227i, mo242592B(byteBuffer.array(), byteBuffer.limit(), z14), c77306o.f314107m);
            abstractC77307p.m135580p(Integer.MIN_VALUE);
            return null;
        } catch (SubtitleDecoderException e14) {
            return e14;
        }
    }

    /* renamed from: B */
    public abstract InterfaceC77302k mo242592B(byte[] bArr, int i14, boolean z14) throws SubtitleDecoderException;

    @Override // p399l5.AbstractC42994f
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public final C77306o mo135602h() {
        return new C77306o();
    }

    @Override // p399l5.AbstractC42994f
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final AbstractC77307p mo135603i() {
        return new a();
    }

    @Override // p399l5.AbstractC42994f
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException mo135604j(Throwable th4) {
        return new SubtitleDecoderException("Unexpected decode error", th4);
    }

    @Override // p664v6.InterfaceC77303l
    /* renamed from: d */
    public void mo242593d(long j14) {
    }
}
