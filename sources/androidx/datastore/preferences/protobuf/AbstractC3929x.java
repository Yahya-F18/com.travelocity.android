package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC3865a;
import androidx.datastore.preferences.protobuf.AbstractC3929x;
import androidx.datastore.preferences.protobuf.AbstractC3929x.a;
import androidx.datastore.preferences.protobuf.C3915q1;
import androidx.datastore.preferences.protobuf.C3921t;
import androidx.datastore.preferences.protobuf.C3933z;
import androidx.datastore.preferences.protobuf.InterfaceC3911p0;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p260g4.C28864h;

/* compiled from: GeneratedMessageLite.java */
/* renamed from: androidx.datastore.preferences.protobuf.x */
/* loaded from: classes.dex */
public abstract class AbstractC3929x<MessageType extends AbstractC3929x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC3865a<MessageType, BuilderType> {
    private static Map<Object, AbstractC3929x<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    protected C3900l1 unknownFields = C3900l1.m17543e();
    protected int memoizedSerializedSize = -1;

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: androidx.datastore.preferences.protobuf.x$a */
    public static abstract class a<MessageType extends AbstractC3929x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC3865a.a<MessageType, BuilderType> {

        /* renamed from: d */
        public final MessageType f21806d;

        /* renamed from: e */
        public MessageType f21807e;

        /* renamed from: f */
        public boolean f21808f = false;

        public a(MessageType messagetype) {
            this.f21806d = messagetype;
            this.f21807e = (MessageType) messagetype.m17843m(f.NEW_MUTABLE_INSTANCE);
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3911p0.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) buildPartial();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw AbstractC3865a.a.m17076g(messagetype);
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3911p0.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public MessageType buildPartial() {
            if (this.f21808f) {
                return this.f21807e;
            }
            this.f21807e.m17847u();
            this.f21808f = true;
            return this.f21807e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            C28864h.a aVar = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            aVar.m17855n(buildPartial());
            return aVar;
        }

        /* renamed from: k */
        public void m17852k() {
            if (this.f21808f) {
                MessageType messagetype = (MessageType) this.f21807e.m17843m(f.NEW_MUTABLE_INSTANCE);
                m17856o(messagetype, this.f21807e);
                this.f21807e = messagetype;
                this.f21808f = false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3914q0
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public MessageType getDefaultInstanceForType() {
            return this.f21806d;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3865a.a
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public BuilderType mo17078e(MessageType messagetype) {
            return (BuilderType) m17855n(messagetype);
        }

        /* renamed from: n */
        public BuilderType m17855n(MessageType messagetype) {
            m17852k();
            m17856o(this.f21807e, messagetype);
            return this;
        }

        /* renamed from: o */
        public final void m17856o(MessageType messagetype, MessageType messagetype2) {
            C3867a1.m17081a().m17085e(messagetype).mo17191a(messagetype, messagetype2);
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: androidx.datastore.preferences.protobuf.x$b */
    public static class b<T extends AbstractC3929x<T, ?>> extends AbstractC3868b<T> {

        /* renamed from: b */
        public final T f21809b;

        public b(T t14) {
            this.f21809b = t14;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3930x0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public T mo17857a(AbstractC3889i abstractC3889i, C3907o c3907o) throws InvalidProtocolBufferException {
            return (T) AbstractC3929x.m17839z(this.f21809b, abstractC3889i, c3907o);
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: androidx.datastore.preferences.protobuf.x$c */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends AbstractC3929x<MessageType, BuilderType> implements InterfaceC3914q0 {
        protected C3921t<d> extensions = C3921t.m17780h();

        /* renamed from: C */
        public C3921t<d> m17859C() {
            if (this.extensions.m17794o()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3929x, androidx.datastore.preferences.protobuf.InterfaceC3914q0
        public /* bridge */ /* synthetic */ InterfaceC3911p0 getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3929x, androidx.datastore.preferences.protobuf.InterfaceC3911p0
        public /* bridge */ /* synthetic */ InterfaceC3911p0.a newBuilderForType() {
            return super.newBuilderForType();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3929x, androidx.datastore.preferences.protobuf.InterfaceC3911p0
        public /* bridge */ /* synthetic */ InterfaceC3911p0.a toBuilder() {
            return super.toBuilder();
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: androidx.datastore.preferences.protobuf.x$d */
    public static final class d implements C3921t.b<d> {

        /* renamed from: d */
        public final int f21810d;

        /* renamed from: e */
        public final C3915q1.b f21811e;

        /* renamed from: f */
        public final boolean f21812f;

        /* renamed from: g */
        public final boolean f21813g;

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f21810d - dVar.f21810d;
        }

        /* renamed from: b */
        public C3933z.d<?> m17861b() {
            return null;
        }

        @Override // androidx.datastore.preferences.protobuf.C3921t.b
        /* renamed from: d */
        public C3915q1.b mo17802d() {
            return this.f21811e;
        }

        @Override // androidx.datastore.preferences.protobuf.C3921t.b
        /* renamed from: e */
        public C3915q1.c mo17803e() {
            return this.f21811e.m17707a();
        }

        @Override // androidx.datastore.preferences.protobuf.C3921t.b
        /* renamed from: f */
        public boolean mo17804f() {
            return this.f21812f;
        }

        @Override // androidx.datastore.preferences.protobuf.C3921t.b
        /* renamed from: g */
        public boolean mo17805g() {
            return this.f21813g;
        }

        @Override // androidx.datastore.preferences.protobuf.C3921t.b
        public int getNumber() {
            return this.f21810d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.C3921t.b
        /* renamed from: n */
        public InterfaceC3911p0.a mo17806n(InterfaceC3911p0.a aVar, InterfaceC3911p0 interfaceC3911p0) {
            return ((a) aVar).m17855n((AbstractC3929x) interfaceC3911p0);
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: androidx.datastore.preferences.protobuf.x$e */
    public static class e<ContainingType extends InterfaceC3911p0, Type> extends AbstractC3901m<ContainingType, Type> {

        /* renamed from: a */
        public final InterfaceC3911p0 f21814a;

        /* renamed from: b */
        public final d f21815b;

        /* renamed from: a */
        public C3915q1.b m17862a() {
            return this.f21815b.mo17802d();
        }

        /* renamed from: b */
        public InterfaceC3911p0 m17863b() {
            return this.f21814a;
        }

        /* renamed from: c */
        public int m17864c() {
            return this.f21815b.getNumber();
        }

        /* renamed from: d */
        public boolean m17865d() {
            return this.f21815b.f21812f;
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: androidx.datastore.preferences.protobuf.x$f */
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
    public static <T extends AbstractC3929x<?, ?>> void m17830A(Class<T> cls, T t14) {
        defaultInstanceMap.put(cls, t14);
    }

    /* renamed from: k */
    public static <T extends AbstractC3929x<T, ?>> T m17831k(T t14) throws InvalidProtocolBufferException {
        if (t14 == null || t14.isInitialized()) {
            return t14;
        }
        throw t14.m17071g().m17066a().m17065i(t14);
    }

    /* renamed from: p */
    public static <E> C3933z.i<E> m17832p() {
        return C3870b1.m17095j();
    }

    /* renamed from: q */
    public static <T extends AbstractC3929x<?, ?>> T m17833q(Class<T> cls) throws ClassNotFoundException {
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
        T t15 = (T) ((AbstractC3929x) C3909o1.m17615i(cls)).getDefaultInstanceForType();
        if (t15 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t15);
        return t15;
    }

    /* renamed from: s */
    public static Object m17834s(Method method, Object obj, Object... objArr) {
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

    /* renamed from: t */
    public static final <T extends AbstractC3929x<T, ?>> boolean m17835t(T t14, boolean z14) {
        byte bByteValue = ((Byte) t14.m17843m(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo17192b = C3867a1.m17081a().m17085e(t14).mo17192b(t14);
        if (z14) {
            t14.m17844n(f.SET_MEMOIZED_IS_INITIALIZED, zMo17192b ? t14 : null);
        }
        return zMo17192b;
    }

    /* renamed from: v */
    public static <E> C3933z.i<E> m17836v(C3933z.i<E> iVar) {
        int size = iVar.size();
        return iVar.mo17098a(size == 0 ? 10 : size * 2);
    }

    /* renamed from: x */
    public static Object m17837x(InterfaceC3911p0 interfaceC3911p0, String str, Object[] objArr) {
        return new C3873c1(interfaceC3911p0, str, objArr);
    }

    /* renamed from: y */
    public static <T extends AbstractC3929x<T, ?>> T m17838y(T t14, InputStream inputStream) throws InvalidProtocolBufferException {
        return (T) m17831k(m17839z(t14, AbstractC3889i.m17359f(inputStream), C3907o.m17587b()));
    }

    /* renamed from: z */
    public static <T extends AbstractC3929x<T, ?>> T m17839z(T t14, AbstractC3889i abstractC3889i, C3907o c3907o) throws InvalidProtocolBufferException {
        T t15 = (T) t14.m17843m(f.NEW_MUTABLE_INSTANCE);
        try {
            InterfaceC3879e1 interfaceC3879e1M17085e = C3867a1.m17081a().m17085e(t15);
            interfaceC3879e1M17085e.mo17199i(t15, C3892j.m17427P(abstractC3889i), c3907o);
            interfaceC3879e1M17085e.mo17194d(t15);
            return t15;
        } catch (IOException e14) {
            if (e14.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e14.getCause());
            }
            throw new InvalidProtocolBufferException(e14.getMessage()).m17065i(t15);
        } catch (RuntimeException e15) {
            if (e15.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e15.getCause());
            }
            throw e15;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3911p0
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public final BuilderType toBuilder() {
        BuilderType buildertype = (BuilderType) m17843m(f.NEW_BUILDER);
        buildertype.m17855n(this);
        return buildertype;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3911p0
    /* renamed from: a */
    public void mo17661a(CodedOutputStream codedOutputStream) throws IOException {
        C3867a1.m17081a().m17085e(this).mo17198h(this, C3895k.m17451P(codedOutputStream));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3865a
    /* renamed from: d */
    public int mo17068d() {
        return this.memoizedSerializedSize;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (getDefaultInstanceForType().getClass().isInstance(obj)) {
            return C3867a1.m17081a().m17085e(this).mo17193c(this, (AbstractC3929x) obj);
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3911p0
    public final InterfaceC3930x0<MessageType> getParserForType() {
        return (InterfaceC3930x0) m17843m(f.GET_PARSER);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3911p0
    public int getSerializedSize() {
        if (this.memoizedSerializedSize == -1) {
            this.memoizedSerializedSize = C3867a1.m17081a().m17085e(this).mo17195e(this);
        }
        return this.memoizedSerializedSize;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3865a
    /* renamed from: h */
    public void mo17072h(int i14) {
        this.memoizedSerializedSize = i14;
    }

    public int hashCode() {
        int i14 = this.memoizedHashCode;
        if (i14 != 0) {
            return i14;
        }
        int iMo17197g = C3867a1.m17081a().m17085e(this).mo17197g(this);
        this.memoizedHashCode = iMo17197g;
        return iMo17197g;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3914q0
    public final boolean isInitialized() {
        return m17835t(this, true);
    }

    /* renamed from: j */
    public Object m17841j() throws Exception {
        return m17843m(f.BUILD_MESSAGE_INFO);
    }

    /* renamed from: l */
    public final <MessageType extends AbstractC3929x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType m17842l() {
        return (BuilderType) m17843m(f.NEW_BUILDER);
    }

    /* renamed from: m */
    public Object m17843m(f fVar) {
        return mo17845o(fVar, null, null);
    }

    /* renamed from: n */
    public Object m17844n(f fVar, Object obj) {
        return mo17845o(fVar, obj, null);
    }

    /* renamed from: o */
    public abstract Object mo17845o(f fVar, Object obj, Object obj2);

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3914q0
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) m17843m(f.GET_DEFAULT_INSTANCE);
    }

    public String toString() {
        return C3917r0.m17716e(this, super.toString());
    }

    /* renamed from: u */
    public void m17847u() {
        C3867a1.m17081a().m17085e(this).mo17194d(this);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3911p0
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public final BuilderType newBuilderForType() {
        return (BuilderType) m17843m(f.NEW_BUILDER);
    }
}
