package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC3865a;
import androidx.datastore.preferences.protobuf.AbstractC3865a.a;
import androidx.datastore.preferences.protobuf.AbstractC3886h;
import androidx.datastore.preferences.protobuf.InterfaceC3911p0;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: AbstractMessageLite.java */
/* renamed from: androidx.datastore.preferences.protobuf.a */
/* loaded from: classes.dex */
public abstract class AbstractC3865a<MessageType extends AbstractC3865a<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC3911p0 {
    protected int memoizedHashCode = 0;

    /* compiled from: AbstractMessageLite.java */
    /* renamed from: androidx.datastore.preferences.protobuf.a$a */
    public static abstract class a<MessageType extends AbstractC3865a<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC3911p0.a {
        /* renamed from: c */
        public static <T> void m17074c(Iterable<T> iterable, List<? super T> list) {
            C3933z.m17877a(iterable);
            if (!(iterable instanceof InterfaceC3878e0)) {
                if (iterable instanceof InterfaceC3932y0) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    m17075d(iterable, list);
                    return;
                }
            }
            List<?> listMo17118e = ((InterfaceC3878e0) iterable).mo17118e();
            InterfaceC3878e0 interfaceC3878e0 = (InterfaceC3878e0) list;
            int size = list.size();
            for (Object obj : listMo17118e) {
                if (obj == null) {
                    String str = "Element at index " + (interfaceC3878e0.size() - size) + " is null.";
                    for (int size2 = interfaceC3878e0.size() - 1; size2 >= size; size2--) {
                        interfaceC3878e0.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof AbstractC3886h) {
                    interfaceC3878e0.mo17125x((AbstractC3886h) obj);
                } else {
                    interfaceC3878e0.add((String) obj);
                }
            }
        }

        /* renamed from: d */
        public static <T> void m17075d(Iterable<T> iterable, List<? super T> list) {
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

        /* renamed from: g */
        public static UninitializedMessageException m17076g(InterfaceC3911p0 interfaceC3911p0) {
            return new UninitializedMessageException(interfaceC3911p0);
        }

        /* renamed from: e */
        public abstract BuilderType mo17078e(MessageType messagetype);

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3911p0.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public BuilderType mo17077b(InterfaceC3911p0 interfaceC3911p0) {
            if (getDefaultInstanceForType().getClass().isInstance(interfaceC3911p0)) {
                return (BuilderType) mo17078e((AbstractC3865a) interfaceC3911p0);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    /* renamed from: c */
    public static <T> void m17067c(Iterable<T> iterable, List<? super T> list) {
        a.m17074c(iterable, list);
    }

    /* renamed from: d */
    public int mo17068d() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: e */
    public int m17069e(InterfaceC3879e1 interfaceC3879e1) {
        int iMo17068d = mo17068d();
        if (iMo17068d != -1) {
            return iMo17068d;
        }
        int iMo17195e = interfaceC3879e1.mo17195e(this);
        mo17072h(iMo17195e);
        return iMo17195e;
    }

    /* renamed from: f */
    public final String m17070f(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    /* renamed from: g */
    public UninitializedMessageException m17071g() {
        return new UninitializedMessageException(this);
    }

    /* renamed from: h */
    public void mo17072h(int i14) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: i */
    public void m17073i(OutputStream outputStream) throws IOException {
        CodedOutputStream codedOutputStreamM16968f0 = CodedOutputStream.m16968f0(outputStream, CodedOutputStream.m16944I(getSerializedSize()));
        mo17661a(codedOutputStreamM16968f0);
        codedOutputStreamM16968f0.mo17020c0();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3911p0
    public AbstractC3886h toByteString() {
        try {
            AbstractC3886h.h hVarM17299u = AbstractC3886h.m17299u(getSerializedSize());
            mo17661a(hVarM17299u.m17320b());
            return hVarM17299u.m17319a();
        } catch (IOException e14) {
            throw new RuntimeException(this.m17070f("ByteString"), e14);
        }
    }
}
