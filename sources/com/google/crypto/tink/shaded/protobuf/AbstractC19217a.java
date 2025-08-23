package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC19217a;
import com.google.crypto.tink.shaded.protobuf.AbstractC19217a.a;
import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0;
import java.io.IOException;

/* compiled from: AbstractMessageLite.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.a */
/* loaded from: classes10.dex */
public abstract class AbstractC19217a<MessageType extends AbstractC19217a<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC19266q0 {
    protected int memoizedHashCode = 0;

    /* compiled from: AbstractMessageLite.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.a$a */
    public static abstract class a<MessageType extends AbstractC19217a<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC19266q0.a {
        /* renamed from: e */
        public static UninitializedMessageException m52408e(InterfaceC19266q0 interfaceC19266q0) {
            return new UninitializedMessageException(interfaceC19266q0);
        }

        /* renamed from: c */
        public abstract BuilderType mo52410c(MessageType messagetype);

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0.a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public BuilderType mo52409N0(InterfaceC19266q0 interfaceC19266q0) {
            if (getDefaultInstanceForType().getClass().isInstance(interfaceC19266q0)) {
                return (BuilderType) mo52410c((AbstractC19217a) interfaceC19266q0);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    /* renamed from: b */
    public int mo52403b() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: c */
    public int m52404c(InterfaceC19234f1 interfaceC19234f1) {
        int iMo52403b = mo52403b();
        if (iMo52403b != -1) {
            return iMo52403b;
        }
        int iMo52576e = interfaceC19234f1.mo52576e(this);
        mo52407f(iMo52576e);
        return iMo52576e;
    }

    /* renamed from: d */
    public final String m52405d(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    /* renamed from: e */
    public UninitializedMessageException m52406e() {
        return new UninitializedMessageException(this);
    }

    /* renamed from: f */
    public void mo52407f(int i14) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0
    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            CodedOutputStream codedOutputStreamM52321d0 = CodedOutputStream.m52321d0(bArr);
            mo53016a(codedOutputStreamM52321d0);
            codedOutputStreamM52321d0.m52364c();
            return bArr;
        } catch (IOException e14) {
            throw new RuntimeException(m52405d("byte array"), e14);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0
    public AbstractC19241i toByteString() {
        try {
            AbstractC19241i.h hVarM52681u = AbstractC19241i.m52681u(getSerializedSize());
            mo53016a(hVarM52681u.m52703b());
            return hVarM52681u.m52702a();
        } catch (IOException e14) {
            throw new RuntimeException(this.m52405d("ByteString"), e14);
        }
    }
}
