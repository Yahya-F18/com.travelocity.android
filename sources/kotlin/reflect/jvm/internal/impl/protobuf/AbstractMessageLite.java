package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

/* loaded from: classes11.dex */
public abstract class AbstractMessageLite implements MessageLite {

    /* renamed from: d */
    public int f162983d = 0;

    /* renamed from: b */
    public UninitializedMessageException m127936b() {
        return new UninitializedMessageException(this);
    }

    /* renamed from: c */
    public void m127937c(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputStream, CodedOutputStream.m128053u(CodedOutputStream.m128054v(serializedSize) + serializedSize));
        codedOutputStreamM128032J.m128090o0(serializedSize);
        mo126504a(codedOutputStreamM128032J);
        codedOutputStreamM128032J.m128059I();
    }

    public static abstract class Builder<BuilderType extends Builder> implements MessageLite.Builder {
        /* renamed from: e */
        public static UninitializedMessageException m127938e(MessageLite messageLite) {
            return new UninitializedMessageException(messageLite);
        }

        @Override // 
        /* renamed from: c */
        public abstract BuilderType mo126742l();

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
        /* renamed from: d */
        public abstract BuilderType mo126537s(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException;

        /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite$Builder$a */
        public static final class C41254a extends FilterInputStream {

            /* renamed from: d */
            public int f162984d;

            public C41254a(InputStream inputStream, int i14) {
                super(inputStream);
                this.f162984d = i14;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() throws IOException {
                return Math.min(super.available(), this.f162984d);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f162984d <= 0) {
                    return -1;
                }
                int i14 = super.read();
                if (i14 >= 0) {
                    this.f162984d--;
                }
                return i14;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j14) throws IOException {
                long jSkip = super.skip(Math.min(j14, this.f162984d));
                if (jSkip >= 0) {
                    this.f162984d = (int) (this.f162984d - jSkip);
                }
                return jSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i14, int i15) throws IOException {
                int i16 = this.f162984d;
                if (i16 <= 0) {
                    return -1;
                }
                int i17 = super.read(bArr, i14, Math.min(i15, i16));
                if (i17 >= 0) {
                    this.f162984d -= i17;
                }
                return i17;
            }
        }
    }
}
