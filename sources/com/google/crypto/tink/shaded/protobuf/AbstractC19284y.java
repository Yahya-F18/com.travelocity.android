package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC19217a;
import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import com.google.crypto.tink.shaded.protobuf.AbstractC19284y.a;
import com.google.crypto.tink.shaded.protobuf.C19218a0;
import com.google.crypto.tink.shaded.protobuf.C19229e;
import com.google.crypto.tink.shaded.protobuf.C19270r1;
import com.google.crypto.tink.shaded.protobuf.C19276u;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import zm3.C88018d0;

/* compiled from: GeneratedMessageLite.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.y */
/* loaded from: classes10.dex */
public abstract class AbstractC19284y<MessageType extends AbstractC19284y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC19217a<MessageType, BuilderType> {
    private static Map<Object, AbstractC19284y<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    protected C19255m1 unknownFields = C19255m1.m52899e();
    protected int memoizedSerializedSize = -1;

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.y$a */
    public static abstract class a<MessageType extends AbstractC19284y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC19217a.a<MessageType, BuilderType> {

        /* renamed from: d */
        public final MessageType f63765d;

        /* renamed from: e */
        public MessageType f63766e;

        /* renamed from: f */
        public boolean f63767f = false;

        public a(MessageType messagetype) {
            this.f63765d = messagetype;
            this.f63766e = (MessageType) messagetype.m53205j(f.NEW_MUTABLE_INSTANCE);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) buildPartial();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw AbstractC19217a.a.m52408e(messagetype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public MessageType buildPartial() {
            if (this.f63767f) {
                return this.f63766e;
            }
            this.f63766e.m53209r();
            this.f63767f = true;
            return this.f63766e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            C88018d0.c.a aVar = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            aVar.m53218m(buildPartial());
            return aVar;
        }

        /* renamed from: i */
        public final void m53214i() {
            if (this.f63767f) {
                m53215j();
                this.f63767f = false;
            }
        }

        /* renamed from: j */
        public void m53215j() {
            MessageType messagetype = (MessageType) this.f63766e.m53205j(f.NEW_MUTABLE_INSTANCE);
            m53219n(messagetype, this.f63766e);
            this.f63766e = messagetype;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19269r0
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public MessageType getDefaultInstanceForType() {
            return this.f63765d;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19217a.a
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public BuilderType mo52410c(MessageType messagetype) {
            return (BuilderType) m53218m(messagetype);
        }

        /* renamed from: m */
        public BuilderType m53218m(MessageType messagetype) {
            m53214i();
            m53219n(this.f63766e, messagetype);
            return this;
        }

        /* renamed from: n */
        public final void m53219n(MessageType messagetype, MessageType messagetype2) {
            C19222b1.m52431a().m52435e(messagetype).mo52572a(messagetype, messagetype2);
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.y$b */
    public static class b<T extends AbstractC19284y<T, ?>> extends AbstractC19220b<T> {

        /* renamed from: b */
        public final T f63768b;

        public b(T t14) {
            this.f63768b = t14;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19285y0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public T mo53220b(AbstractC19244j abstractC19244j, C19262p c19262p) throws InvalidProtocolBufferException {
            return (T) AbstractC19284y.m53200y(this.f63768b, abstractC19244j, c19262p);
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.y$c */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends AbstractC19284y<MessageType, BuilderType> implements InterfaceC19269r0 {
        protected C19276u<d> extensions = C19276u.m53141h();

        /* renamed from: C */
        public C19276u<d> m53222C() {
            if (this.extensions.m53153n()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.y$d */
    public static final class d implements C19276u.b<d> {

        /* renamed from: d */
        public final C19218a0.d<?> f63769d;

        /* renamed from: e */
        public final int f63770e;

        /* renamed from: f */
        public final C19270r1.b f63771f;

        /* renamed from: g */
        public final boolean f63772g;

        /* renamed from: h */
        public final boolean f63773h;

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f63770e - dVar.f63770e;
        }

        /* renamed from: b */
        public C19218a0.d<?> m53224b() {
            return this.f63769d;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19276u.b
        /* renamed from: d */
        public C19270r1.b mo53161d() {
            return this.f63771f;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19276u.b
        /* renamed from: e */
        public C19270r1.c mo53162e() {
            return this.f63771f.m53062a();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19276u.b
        /* renamed from: f */
        public boolean mo53163f() {
            return this.f63772g;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19276u.b
        /* renamed from: g */
        public boolean mo53164g() {
            return this.f63773h;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19276u.b
        public int getNumber() {
            return this.f63770e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.C19276u.b
        /* renamed from: j */
        public InterfaceC19266q0.a mo53165j(InterfaceC19266q0.a aVar, InterfaceC19266q0 interfaceC19266q0) {
            return ((a) aVar).m53218m((AbstractC19284y) interfaceC19266q0);
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.y$e */
    public static class e<ContainingType extends InterfaceC19266q0, Type> extends AbstractC19256n<ContainingType, Type> {

        /* renamed from: a */
        public final InterfaceC19266q0 f63774a;

        /* renamed from: b */
        public final d f63775b;

        /* renamed from: a */
        public C19270r1.b m53225a() {
            return this.f63775b.mo53161d();
        }

        /* renamed from: b */
        public InterfaceC19266q0 m53226b() {
            return this.f63774a;
        }

        /* renamed from: c */
        public int m53227c() {
            return this.f63775b.getNumber();
        }

        /* renamed from: d */
        public boolean m53228d() {
            return this.f63775b.f63772g;
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.y$f */
    public enum f {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    /* renamed from: A */
    public static <T extends AbstractC19284y<?, ?>> void m53189A(Class<T> cls, T t14) {
        defaultInstanceMap.put(cls, t14);
    }

    /* renamed from: h */
    public static <T extends AbstractC19284y<T, ?>> T m53190h(T t14) throws InvalidProtocolBufferException {
        if (t14 == null || t14.isInitialized()) {
            return t14;
        }
        throw t14.m52406e().m52402a().m52401i(t14);
    }

    /* renamed from: m */
    public static <E> C19218a0.i<E> m53191m() {
        return C19225c1.m52441j();
    }

    /* renamed from: n */
    public static <T extends AbstractC19284y<?, ?>> T m53192n(Class<T> cls) throws ClassNotFoundException {
        T t14 = (T) defaultInstanceMap.get(cls);
        if (t14 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t14 = (T) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e14) {
                throw new IllegalStateException("Class initialization cannot fail.", e14);
            }
        }
        if (t14 != null) {
            return t14;
        }
        T t15 = (T) ((AbstractC19284y) C19264p1.m52970i(cls)).getDefaultInstanceForType();
        if (t15 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t15);
        return t15;
    }

    /* renamed from: p */
    public static Object m53193p(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e14) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e14);
        } catch (InvocationTargetException e15) {
            Throwable cause = e15.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* renamed from: q */
    public static final <T extends AbstractC19284y<T, ?>> boolean m53194q(T t14, boolean z14) {
        byte bByteValue = ((Byte) t14.m53205j(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo52573b = C19222b1.m52431a().m52435e(t14).mo52573b(t14);
        if (z14) {
            t14.m53206k(f.SET_MEMOIZED_IS_INITIALIZED, zMo52573b ? t14 : null);
        }
        return zMo52573b;
    }

    /* renamed from: s */
    public static <E> C19218a0.i<E> m53195s(C19218a0.i<E> iVar) {
        int size = iVar.size();
        return iVar.mo52422a(size == 0 ? 10 : size * 2);
    }

    /* renamed from: u */
    public static Object m53196u(InterfaceC19266q0 interfaceC19266q0, String str, Object[] objArr) {
        return new C19228d1(interfaceC19266q0, str, objArr);
    }

    /* renamed from: v */
    public static <T extends AbstractC19284y<T, ?>> T m53197v(T t14, AbstractC19241i abstractC19241i, C19262p c19262p) throws InvalidProtocolBufferException {
        return (T) m53190h(m53199x(t14, abstractC19241i, c19262p));
    }

    /* renamed from: w */
    public static <T extends AbstractC19284y<T, ?>> T m53198w(T t14, byte[] bArr, C19262p c19262p) throws InvalidProtocolBufferException {
        return (T) m53190h(m53201z(t14, bArr, 0, bArr.length, c19262p));
    }

    /* renamed from: x */
    public static <T extends AbstractC19284y<T, ?>> T m53199x(T t14, AbstractC19241i abstractC19241i, C19262p c19262p) throws InvalidProtocolBufferException {
        AbstractC19244j abstractC19244jMo52694v = abstractC19241i.mo52694v();
        T t15 = (T) m53200y(t14, abstractC19244jMo52694v, c19262p);
        try {
            abstractC19244jMo52694v.mo52748a(0);
            return t15;
        } catch (InvalidProtocolBufferException e14) {
            throw e14.m52401i(t15);
        }
    }

    /* renamed from: y */
    public static <T extends AbstractC19284y<T, ?>> T m53200y(T t14, AbstractC19244j abstractC19244j, C19262p c19262p) throws InvalidProtocolBufferException {
        T t15 = (T) t14.m53205j(f.NEW_MUTABLE_INSTANCE);
        try {
            InterfaceC19234f1 interfaceC19234f1M52435e = C19222b1.m52431a().m52435e(t15);
            interfaceC19234f1M52435e.mo52580i(t15, C19247k.m52788P(abstractC19244j), c19262p);
            interfaceC19234f1M52435e.mo52575d(t15);
            return t15;
        } catch (IOException e14) {
            if (e14.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e14.getCause());
            }
            throw new InvalidProtocolBufferException(e14.getMessage()).m52401i(t15);
        } catch (RuntimeException e15) {
            if (e15.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e15.getCause());
            }
            throw e15;
        }
    }

    /* renamed from: z */
    public static <T extends AbstractC19284y<T, ?>> T m53201z(T t14, byte[] bArr, int i14, int i15, C19262p c19262p) throws InvalidProtocolBufferException {
        T t15 = (T) t14.m53205j(f.NEW_MUTABLE_INSTANCE);
        try {
            InterfaceC19234f1 interfaceC19234f1M52435e = C19222b1.m52431a().m52435e(t15);
            interfaceC19234f1M52435e.mo52579h(t15, bArr, i14, i14 + i15, new C19229e.b(c19262p));
            interfaceC19234f1M52435e.mo52575d(t15);
            if (t15.memoizedHashCode == 0) {
                return t15;
            }
            throw new RuntimeException();
        } catch (IOException e14) {
            if (e14.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e14.getCause());
            }
            throw new InvalidProtocolBufferException(e14.getMessage()).m52401i(t15);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.m52400j().m52401i(t15);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public final BuilderType toBuilder() {
        BuilderType buildertype = (BuilderType) m53205j(f.NEW_BUILDER);
        buildertype.m53218m(this);
        return buildertype;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0
    /* renamed from: a */
    public void mo53016a(CodedOutputStream codedOutputStream) throws IOException {
        C19222b1.m52431a().m52435e(this).mo52581j(this, C19250l.m52811P(codedOutputStream));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19217a
    /* renamed from: b */
    public int mo52403b() {
        return this.memoizedSerializedSize;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (getDefaultInstanceForType().getClass().isInstance(obj)) {
            return C19222b1.m52431a().m52435e(this).mo52574c(this, (AbstractC19284y) obj);
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19217a
    /* renamed from: f */
    public void mo52407f(int i14) {
        this.memoizedSerializedSize = i14;
    }

    /* renamed from: g */
    public Object m53203g() throws Exception {
        return m53205j(f.BUILD_MESSAGE_INFO);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0
    public final InterfaceC19285y0<MessageType> getParserForType() {
        return (InterfaceC19285y0) m53205j(f.GET_PARSER);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0
    public int getSerializedSize() {
        if (this.memoizedSerializedSize == -1) {
            this.memoizedSerializedSize = C19222b1.m52431a().m52435e(this).mo52576e(this);
        }
        return this.memoizedSerializedSize;
    }

    public int hashCode() {
        int i14 = this.memoizedHashCode;
        if (i14 != 0) {
            return i14;
        }
        int iMo52578g = C19222b1.m52431a().m52435e(this).mo52578g(this);
        this.memoizedHashCode = iMo52578g;
        return iMo52578g;
    }

    /* renamed from: i */
    public final <MessageType extends AbstractC19284y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType m53204i() {
        return (BuilderType) m53205j(f.NEW_BUILDER);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19269r0
    public final boolean isInitialized() {
        return m53194q(this, true);
    }

    /* renamed from: j */
    public Object m53205j(f fVar) {
        return mo53207l(fVar, null, null);
    }

    /* renamed from: k */
    public Object m53206k(f fVar, Object obj) {
        return mo53207l(fVar, obj, null);
    }

    /* renamed from: l */
    public abstract Object mo53207l(f fVar, Object obj, Object obj2);

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19269r0
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) m53205j(f.GET_DEFAULT_INSTANCE);
    }

    /* renamed from: r */
    public void m53209r() {
        C19222b1.m52431a().m52435e(this).mo52575d(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final BuilderType newBuilderForType() {
        return (BuilderType) m53205j(f.NEW_BUILDER);
    }

    public String toString() {
        return C19272s0.m53070e(this, super.toString());
    }
}
