package com.google.protobuf;

import com.google.protobuf.AbstractC19458a;
import com.google.protobuf.AbstractC19458a.a;
import com.google.protobuf.AbstractC19479h;
import com.google.protobuf.InterfaceC19513s0;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: AbstractMessageLite.java */
/* renamed from: com.google.protobuf.a */
/* loaded from: classes11.dex */
public abstract class AbstractC19458a<MessageType extends AbstractC19458a<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC19513s0 {
    protected int memoizedHashCode = 0;

    /* compiled from: AbstractMessageLite.java */
    /* renamed from: com.google.protobuf.a$a */
    public static abstract class a<MessageType extends AbstractC19458a<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC19513s0.a {
        @Deprecated
        public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
            addAll((Iterable) iterable, (List) collection);
        }

        private static <T> void addAllCheckingNulls(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (T t14 : iterable) {
                if (t14 == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t14);
            }
        }

        private String getReadingExceptionMessage(String str) {
            return "Reading " + getClass().getName() + " from a " + str + " threw an IOException (should never happen).";
        }

        public static UninitializedMessageException newUninitializedMessageException(InterfaceC19513s0 interfaceC19513s0) {
            return new UninitializedMessageException(interfaceC19513s0);
        }

        @Override // 
        /* renamed from: clone, reason: merged with bridge method [inline-methods] */
        public abstract BuilderType mo280082clone();

        public abstract BuilderType internalMergeFrom(MessageType messagetype);

        public boolean mergeDelimitedFrom(InputStream inputStream, C19500o c19500o) throws IOException {
            int i14 = inputStream.read();
            if (i14 == -1) {
                return false;
            }
            m280087mergeFrom((InputStream) new C89598a(inputStream, AbstractC19482i.m54355z(i14, inputStream)), c19500o);
            return true;
        }

        @Override // com.google.protobuf.InterfaceC19513s0.a
        public abstract BuilderType mergeFrom(AbstractC19482i abstractC19482i, C19500o c19500o) throws IOException;

        public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
            C19531z.m55059a(iterable);
            if (!(iterable instanceof InterfaceC19480h0)) {
                if (iterable instanceof InterfaceC19466c1) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    addAllCheckingNulls(iterable, list);
                    return;
                }
            }
            List<?> listMo54258e = ((InterfaceC19480h0) iterable).mo54258e();
            InterfaceC19480h0 interfaceC19480h0 = (InterfaceC19480h0) list;
            int size = list.size();
            for (Object obj : listMo54258e) {
                if (obj == null) {
                    String str = "Element at index " + (interfaceC19480h0.size() - size) + " is null.";
                    for (int size2 = interfaceC19480h0.size() - 1; size2 >= size; size2--) {
                        interfaceC19480h0.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof AbstractC19479h) {
                    interfaceC19480h0.mo54265r((AbstractC19479h) obj);
                } else {
                    interfaceC19480h0.add((String) obj);
                }
            }
        }

        /* compiled from: AbstractMessageLite.java */
        /* renamed from: com.google.protobuf.a$a$a, reason: collision with other inner class name */
        public static final class C89598a extends FilterInputStream {

            /* renamed from: d */
            public int f64345d;

            public C89598a(InputStream inputStream, int i14) {
                super(inputStream);
                this.f64345d = i14;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() throws IOException {
                return Math.min(super.available(), this.f64345d);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f64345d <= 0) {
                    return -1;
                }
                int i14 = super.read();
                if (i14 >= 0) {
                    this.f64345d--;
                }
                return i14;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j14) throws IOException {
                int iSkip = (int) super.skip(Math.min(j14, this.f64345d));
                if (iSkip >= 0) {
                    this.f64345d -= iSkip;
                }
                return iSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i14, int i15) throws IOException {
                int i16 = this.f64345d;
                if (i16 <= 0) {
                    return -1;
                }
                int i17 = super.read(bArr, i14, Math.min(i15, i16));
                if (i17 >= 0) {
                    this.f64345d -= i17;
                }
                return i17;
            }
        }

        public boolean mergeDelimitedFrom(InputStream inputStream) throws IOException {
            return mergeDelimitedFrom(inputStream, C19500o.m54684b());
        }

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType m280085mergeFrom(AbstractC19482i abstractC19482i) throws IOException {
            return (BuilderType) mergeFrom(abstractC19482i, C19500o.m54684b());
        }

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType m280083mergeFrom(AbstractC19479h abstractC19479h) throws InvalidProtocolBufferException {
            try {
                AbstractC19482i abstractC19482iMo54150G = abstractC19479h.mo54150G();
                m280085mergeFrom(abstractC19482iMo54150G);
                abstractC19482iMo54150G.mo54367a(0);
                return this;
            } catch (InvalidProtocolBufferException e14) {
                throw e14;
            } catch (IOException e15) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e15);
            }
        }

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType m280084mergeFrom(AbstractC19479h abstractC19479h, C19500o c19500o) throws InvalidProtocolBufferException {
            try {
                AbstractC19482i abstractC19482iMo54150G = abstractC19479h.mo54150G();
                mergeFrom(abstractC19482iMo54150G, c19500o);
                abstractC19482iMo54150G.mo54367a(0);
                return this;
            } catch (InvalidProtocolBufferException e14) {
                throw e14;
            } catch (IOException e15) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e15);
            }
        }

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType m280088mergeFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (BuilderType) mo280089mergeFrom(bArr, 0, bArr.length);
        }

        @Override // 
        /* renamed from: mergeFrom */
        public BuilderType mo280089mergeFrom(byte[] bArr, int i14, int i15) throws InvalidProtocolBufferException {
            try {
                AbstractC19482i abstractC19482iM54353m = AbstractC19482i.m54353m(bArr, i14, i15);
                m280085mergeFrom(abstractC19482iM54353m);
                abstractC19482iM54353m.mo54367a(0);
                return this;
            } catch (InvalidProtocolBufferException e14) {
                throw e14;
            } catch (IOException e15) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e15);
            }
        }

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType m280091mergeFrom(byte[] bArr, C19500o c19500o) throws InvalidProtocolBufferException {
            return (BuilderType) mo280090mergeFrom(bArr, 0, bArr.length, c19500o);
        }

        @Override // 
        /* renamed from: mergeFrom */
        public BuilderType mo280090mergeFrom(byte[] bArr, int i14, int i15, C19500o c19500o) throws InvalidProtocolBufferException {
            try {
                AbstractC19482i abstractC19482iM54353m = AbstractC19482i.m54353m(bArr, i14, i15);
                mergeFrom(abstractC19482iM54353m, c19500o);
                abstractC19482iM54353m.mo54367a(0);
                return this;
            } catch (InvalidProtocolBufferException e14) {
                throw e14;
            } catch (IOException e15) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e15);
            }
        }

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType m280086mergeFrom(InputStream inputStream) throws IOException {
            AbstractC19482i abstractC19482iM54347g = AbstractC19482i.m54347g(inputStream);
            m280085mergeFrom(abstractC19482iM54347g);
            abstractC19482iM54347g.mo54367a(0);
            return this;
        }

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType m280087mergeFrom(InputStream inputStream, C19500o c19500o) throws IOException {
            AbstractC19482i abstractC19482iM54347g = AbstractC19482i.m54347g(inputStream);
            mergeFrom(abstractC19482iM54347g, c19500o);
            abstractC19482iM54347g.mo54367a(0);
            return this;
        }

        @Override // com.google.protobuf.InterfaceC19513s0.a
        public BuilderType mergeFrom(InterfaceC19513s0 interfaceC19513s0) {
            if (getDefaultInstanceForType().getClass().isInstance(interfaceC19513s0)) {
                return (BuilderType) internalMergeFrom((AbstractC19458a) interfaceC19513s0);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        a.addAll((Iterable) iterable, (List) collection);
    }

    public static void checkByteStringIsUtf8(AbstractC19479h abstractC19479h) throws IllegalArgumentException {
        if (!abstractC19479h.mo54149D()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    private String getSerializingExceptionMessage(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public int getMemoizedSerializedSize() {
        throw new UnsupportedOperationException();
    }

    public int getSerializedSize(InterfaceC19487j1 interfaceC19487j1) {
        int memoizedSerializedSize = getMemoizedSerializedSize();
        if (memoizedSerializedSize != -1) {
            return memoizedSerializedSize;
        }
        int iMo54496e = interfaceC19487j1.mo54496e(this);
        setMemoizedSerializedSize(iMo54496e);
        return iMo54496e;
    }

    public UninitializedMessageException newUninitializedMessageException() {
        return new UninitializedMessageException(this);
    }

    public void setMemoizedSerializedSize(int i14) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.InterfaceC19513s0
    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            CodedOutputStream codedOutputStreamM54046g0 = CodedOutputStream.m54046g0(bArr);
            writeTo(codedOutputStreamM54046g0);
            codedOutputStreamM54046g0.m54096d();
            return bArr;
        } catch (IOException e14) {
            throw new RuntimeException(getSerializingExceptionMessage("byte array"), e14);
        }
    }

    @Override // com.google.protobuf.InterfaceC19513s0
    public AbstractC19479h toByteString() {
        try {
            AbstractC19479h.h hVarM54271F = AbstractC19479h.m54271F(getSerializedSize());
            writeTo(hVarM54271F.m54303b());
            return hVarM54271F.m54302a();
        } catch (IOException e14) {
            throw new RuntimeException(this.getSerializingExceptionMessage("ByteString"), e14);
        }
    }

    public void writeDelimitedTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        CodedOutputStream codedOutputStreamM54044f0 = CodedOutputStream.m54044f0(outputStream, CodedOutputStream.m54022J(CodedOutputStream.m54036X(serializedSize) + serializedSize));
        codedOutputStreamM54044f0.mo54091Y0(serializedSize);
        writeTo(codedOutputStreamM54044f0);
        codedOutputStreamM54044f0.mo54095c0();
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        CodedOutputStream codedOutputStreamM54044f0 = CodedOutputStream.m54044f0(outputStream, CodedOutputStream.m54022J(getSerializedSize()));
        writeTo(codedOutputStreamM54044f0);
        codedOutputStreamM54044f0.mo54095c0();
    }

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        a.addAll((Iterable) iterable, (List) list);
    }
}
