package com.google.protobuf;

import com.google.protobuf.AbstractC19458a;
import com.google.protobuf.AbstractC19527x;
import com.google.protobuf.AbstractC19527x.a;
import com.google.protobuf.C19470e;
import com.google.protobuf.C19515t;
import com.google.protobuf.C19523v1;
import com.google.protobuf.C19531z;
import com.google.protobuf.InterfaceC19513s0;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: GeneratedMessageLite.java */
/* renamed from: com.google.protobuf.x */
/* loaded from: classes11.dex */
public abstract class AbstractC19527x<MessageType extends AbstractC19527x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC19458a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC19527x<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected C19508q1 unknownFields = C19508q1.m54725c();

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: com.google.protobuf.x$a */
    public static abstract class a<MessageType extends AbstractC19527x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC19458a.a<MessageType, BuilderType> {
        private final MessageType defaultInstance;
        protected MessageType instance;

        public a(MessageType messagetype) {
            this.defaultInstance = messagetype;
            if (messagetype.isMutable()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.instance = (MessageType) newMutableInstance();
        }

        private static <MessageType> void mergeFromInstance(MessageType messagetype, MessageType messagetype2) {
            C19472e1.m54229a().m54232d(messagetype).mo54492a(messagetype, messagetype2);
        }

        private MessageType newMutableInstance() {
            return (MessageType) this.defaultInstance.newMutableInstance();
        }

        public final void copyOnWrite() {
            if (this.instance.isMutable()) {
                return;
            }
            copyOnWriteInternal();
        }

        public void copyOnWriteInternal() {
            MessageType messagetype = (MessageType) newMutableInstance();
            mergeFromInstance(messagetype, this.instance);
            this.instance = messagetype;
        }

        @Override // com.google.protobuf.InterfaceC19516t0
        public final boolean isInitialized() {
            return AbstractC19527x.isInitialized(this.instance, false);
        }

        @Override // com.google.protobuf.InterfaceC19513s0.a
        public final MessageType build() {
            MessageType messagetype = (MessageType) buildPartial();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw AbstractC19458a.a.newUninitializedMessageException(messagetype);
        }

        @Override // com.google.protobuf.InterfaceC19513s0.a
        public MessageType buildPartial() {
            if (!this.instance.isMutable()) {
                return this.instance;
            }
            this.instance.makeImmutable();
            return this.instance;
        }

        public final BuilderType clear() {
            if (this.defaultInstance.isMutable()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.instance = (MessageType) newMutableInstance();
            return this;
        }

        @Override // com.google.protobuf.InterfaceC19516t0
        public MessageType getDefaultInstanceForType() {
            return this.defaultInstance;
        }

        @Override // com.google.protobuf.AbstractC19458a.a
        public BuilderType internalMergeFrom(MessageType messagetype) {
            return (BuilderType) mergeFrom((a<MessageType, BuilderType>) messagetype);
        }

        @Override // com.google.protobuf.AbstractC19458a.a
        /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo280082clone() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.instance = (MessageType) buildPartial();
            return buildertype;
        }

        public BuilderType mergeFrom(MessageType messagetype) {
            if (getDefaultInstanceForType().equals(messagetype)) {
                return this;
            }
            copyOnWrite();
            mergeFromInstance(this.instance, messagetype);
            return this;
        }

        @Override // com.google.protobuf.AbstractC19458a.a
        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo280090mergeFrom(byte[] bArr, int i14, int i15, C19500o c19500o) throws InvalidProtocolBufferException {
            copyOnWrite();
            try {
                C19472e1.m54229a().m54232d(this.instance).mo54500i(this.instance, bArr, i14, i14 + i15, new C19470e.b(c19500o));
                return this;
            } catch (InvalidProtocolBufferException e14) {
                throw e14;
            } catch (IOException e15) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e15);
            } catch (IndexOutOfBoundsException unused) {
                throw InvalidProtocolBufferException.m54143n();
            }
        }

        @Override // com.google.protobuf.AbstractC19458a.a
        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo280089mergeFrom(byte[] bArr, int i14, int i15) throws InvalidProtocolBufferException {
            return (BuilderType) mo280090mergeFrom(bArr, i14, i15, C19500o.m54684b());
        }

        @Override // com.google.protobuf.AbstractC19458a.a, com.google.protobuf.InterfaceC19513s0.a
        public BuilderType mergeFrom(AbstractC19482i abstractC19482i, C19500o c19500o) throws IOException {
            copyOnWrite();
            try {
                C19472e1.m54229a().m54232d(this.instance).mo54501j(this.instance, C19485j.m54469P(abstractC19482i), c19500o);
                return this;
            } catch (RuntimeException e14) {
                if (e14.getCause() instanceof IOException) {
                    throw ((IOException) e14.getCause());
                }
                throw e14;
            }
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: com.google.protobuf.x$b */
    public static class b<T extends AbstractC19527x<T, ?>> extends AbstractC19461b<T> {

        /* renamed from: b */
        public final T f64732b;

        public b(T t14) {
            this.f64732b = t14;
        }

        @Override // com.google.protobuf.InterfaceC19463b1
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public T mo54173d(AbstractC19482i abstractC19482i, C19500o c19500o) throws InvalidProtocolBufferException {
            return (T) AbstractC19527x.parsePartialFrom(this.f64732b, abstractC19482i, c19500o);
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: com.google.protobuf.x$c */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends AbstractC19527x<MessageType, BuilderType> implements InterfaceC19516t0 {
        protected C19515t<d> extensions = C19515t.m54779h();

        /* renamed from: b */
        public C19515t<d> m55040b() {
            if (this.extensions.m54793o()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // com.google.protobuf.AbstractC19527x, com.google.protobuf.InterfaceC19516t0
        public /* bridge */ /* synthetic */ InterfaceC19513s0 getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // com.google.protobuf.AbstractC19527x, com.google.protobuf.InterfaceC19513s0
        public /* bridge */ /* synthetic */ InterfaceC19513s0.a newBuilderForType() {
            return super.newBuilderForType();
        }

        @Override // com.google.protobuf.AbstractC19527x, com.google.protobuf.InterfaceC19513s0
        public /* bridge */ /* synthetic */ InterfaceC19513s0.a toBuilder() {
            return super.toBuilder();
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: com.google.protobuf.x$d */
    public static final class d implements C19515t.b<d> {

        /* renamed from: d */
        public final C19531z.d<?> f64733d;

        /* renamed from: e */
        public final int f64734e;

        /* renamed from: f */
        public final C19523v1.b f64735f;

        /* renamed from: g */
        public final boolean f64736g;

        /* renamed from: h */
        public final boolean f64737h;

        public d(C19531z.d<?> dVar, int i14, C19523v1.b bVar, boolean z14, boolean z15) {
            this.f64733d = dVar;
            this.f64734e = i14;
            this.f64735f = bVar;
            this.f64736g = z14;
            this.f64737h = z15;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f64734e - dVar.f64734e;
        }

        /* renamed from: b */
        public C19531z.d<?> m55042b() {
            return this.f64733d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.C19515t.b
        /* renamed from: c */
        public InterfaceC19513s0.a mo54801c(InterfaceC19513s0.a aVar, InterfaceC19513s0 interfaceC19513s0) {
            return ((a) aVar).mergeFrom((a) interfaceC19513s0);
        }

        @Override // com.google.protobuf.C19515t.b
        /* renamed from: d */
        public C19523v1.b mo54802d() {
            return this.f64735f;
        }

        @Override // com.google.protobuf.C19515t.b
        /* renamed from: e */
        public C19523v1.c mo54803e() {
            return this.f64735f.m55031a();
        }

        @Override // com.google.protobuf.C19515t.b
        /* renamed from: f */
        public boolean mo54804f() {
            return this.f64736g;
        }

        @Override // com.google.protobuf.C19515t.b
        /* renamed from: g */
        public boolean mo54805g() {
            return this.f64737h;
        }

        @Override // com.google.protobuf.C19515t.b
        public int getNumber() {
            return this.f64734e;
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: com.google.protobuf.x$e */
    public static class e<ContainingType extends InterfaceC19513s0, Type> extends AbstractC19494m<ContainingType, Type> {

        /* renamed from: a */
        public final ContainingType f64738a;

        /* renamed from: b */
        public final Type f64739b;

        /* renamed from: c */
        public final InterfaceC19513s0 f64740c;

        /* renamed from: d */
        public final d f64741d;

        public e(ContainingType containingtype, Type type, InterfaceC19513s0 interfaceC19513s0, d dVar, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (dVar.mo54802d() == C19523v1.b.f64702p && interfaceC19513s0 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f64738a = containingtype;
            this.f64739b = type;
            this.f64740c = interfaceC19513s0;
            this.f64741d = dVar;
        }

        /* renamed from: b */
        public C19523v1.b m55043b() {
            return this.f64741d.mo54802d();
        }

        /* renamed from: c */
        public InterfaceC19513s0 m55044c() {
            return this.f64740c;
        }

        /* renamed from: d */
        public int m55045d() {
            return this.f64741d.getNumber();
        }

        /* renamed from: e */
        public boolean m55046e() {
            return this.f64741d.f64736g;
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* renamed from: com.google.protobuf.x$f */
    public enum f {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends c<MessageType, BuilderType>, BuilderType, T> e<MessageType, T> checkIsLite(AbstractC19494m<MessageType, T> abstractC19494m) {
        if (abstractC19494m.m54630a()) {
            return (e) abstractC19494m;
        }
        throw new IllegalArgumentException("Expected a lite extension.");
    }

    private static <T extends AbstractC19527x<T, ?>> T checkMessageInitialized(T t14) throws InvalidProtocolBufferException {
        if (t14 == null || t14.isInitialized()) {
            return t14;
        }
        throw t14.newUninitializedMessageException().m54147a().m54146l(t14);
    }

    private int computeSerializedSize(InterfaceC19487j1<?> interfaceC19487j1) {
        return interfaceC19487j1 == null ? C19472e1.m54229a().m54232d(this).mo54496e(this) : interfaceC19487j1.mo54496e(this);
    }

    public static C19531z.a emptyBooleanList() {
        return C19473f.m54233m();
    }

    public static C19531z.b emptyDoubleList() {
        return C19491l.m54557m();
    }

    public static C19531z.f emptyFloatList() {
        return C19521v.m54947m();
    }

    public static C19531z.g emptyIntList() {
        return C19529y.m55048l();
    }

    public static C19531z.h emptyLongList() {
        return C19486j0.m54480m();
    }

    public static <E> C19531z.i<E> emptyProtobufList() {
        return C19475f1.m54252j();
    }

    private void ensureUnknownFieldsInitialized() {
        if (this.unknownFields == C19508q1.m54725c()) {
            this.unknownFields = C19508q1.m54729o();
        }
    }

    public static <T extends AbstractC19527x<?, ?>> T getDefaultInstance(Class<T> cls) throws ClassNotFoundException {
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
        T t15 = (T) ((AbstractC19527x) C19517t1.m54841l(cls)).getDefaultInstanceForType();
        if (t15 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t15);
        return t15;
    }

    public static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e14) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e14);
        }
    }

    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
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

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.z$g] */
    public static C19531z.g mutableCopy(C19531z.g gVar) {
        int size = gVar.size();
        return gVar.mo54234a(size == 0 ? 10 : size * 2);
    }

    public static Object newMessageInfo(InterfaceC19513s0 interfaceC19513s0, String str, Object[] objArr) {
        return new C19478g1(interfaceC19513s0, str, objArr);
    }

    public static <ContainingType extends InterfaceC19513s0, Type> e<ContainingType, Type> newRepeatedGeneratedExtension(ContainingType containingtype, InterfaceC19513s0 interfaceC19513s0, C19531z.d<?> dVar, int i14, C19523v1.b bVar, boolean z14, Class cls) {
        return new e<>(containingtype, Collections.EMPTY_LIST, interfaceC19513s0, new d(dVar, i14, bVar, true, z14), cls);
    }

    public static <ContainingType extends InterfaceC19513s0, Type> e<ContainingType, Type> newSingularGeneratedExtension(ContainingType containingtype, Type type, InterfaceC19513s0 interfaceC19513s0, C19531z.d<?> dVar, int i14, C19523v1.b bVar, Class cls) {
        return new e<>(containingtype, type, interfaceC19513s0, new d(dVar, i14, bVar, false, false), cls);
    }

    public static <T extends AbstractC19527x<T, ?>> T parseDelimitedFrom(T t14, InputStream inputStream) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(t14, inputStream, C19500o.m54684b()));
    }

    public static <T extends AbstractC19527x<T, ?>> T parseFrom(T t14, ByteBuffer byteBuffer, C19500o c19500o) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parseFrom(t14, AbstractC19482i.m54350j(byteBuffer), c19500o));
    }

    private static <T extends AbstractC19527x<T, ?>> T parsePartialDelimitedFrom(T t14, InputStream inputStream, C19500o c19500o) throws IOException {
        try {
            int i14 = inputStream.read();
            if (i14 == -1) {
                return null;
            }
            AbstractC19482i abstractC19482iM54347g = AbstractC19482i.m54347g(new AbstractC19458a.a.C89598a(inputStream, AbstractC19482i.m54355z(i14, inputStream)));
            T t15 = (T) parsePartialFrom(t14, abstractC19482iM54347g, c19500o);
            try {
                abstractC19482iM54347g.mo54367a(0);
                return t15;
            } catch (InvalidProtocolBufferException e14) {
                throw e14.m54146l(t15);
            }
        } catch (InvalidProtocolBufferException e15) {
            if (e15.m54144a()) {
                throw new InvalidProtocolBufferException(e15);
            }
            throw e15;
        } catch (IOException e16) {
            throw new InvalidProtocolBufferException(e16);
        }
    }

    public static <T extends AbstractC19527x<T, ?>> T parsePartialFrom(T t14, AbstractC19482i abstractC19482i, C19500o c19500o) throws InvalidProtocolBufferException {
        T t15 = (T) t14.newMutableInstance();
        try {
            InterfaceC19487j1 interfaceC19487j1M54232d = C19472e1.m54229a().m54232d(t15);
            interfaceC19487j1M54232d.mo54501j(t15, C19485j.m54469P(abstractC19482i), c19500o);
            interfaceC19487j1M54232d.mo54495d(t15);
            return t15;
        } catch (InvalidProtocolBufferException e14) {
            e = e14;
            if (e.m54144a()) {
                e = new InvalidProtocolBufferException(e);
            }
            throw e.m54146l(t15);
        } catch (UninitializedMessageException e15) {
            throw e15.m54147a().m54146l(t15);
        } catch (IOException e16) {
            if (e16.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e16.getCause());
            }
            throw new InvalidProtocolBufferException(e16).m54146l(t15);
        } catch (RuntimeException e17) {
            if (e17.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e17.getCause());
            }
            throw e17;
        }
    }

    public static <T extends AbstractC19527x<?, ?>> void registerDefaultInstance(Class<T> cls, T t14) {
        t14.markImmutable();
        defaultInstanceMap.put(cls, t14);
    }

    public Object buildMessageInfo() throws Exception {
        return dynamicMethod(f.BUILD_MESSAGE_INFO);
    }

    public void clearMemoizedHashCode() {
        this.memoizedHashCode = 0;
    }

    public void clearMemoizedSerializedSize() {
        setMemoizedSerializedSize(Integer.MAX_VALUE);
    }

    public int computeHashCode() {
        return C19472e1.m54229a().m54232d(this).mo54498g(this);
    }

    public final <MessageType extends AbstractC19527x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType createBuilder() {
        return (BuilderType) dynamicMethod(f.NEW_BUILDER);
    }

    public Object dynamicMethod(f fVar, Object obj) {
        return dynamicMethod(fVar, obj, null);
    }

    public abstract Object dynamicMethod(f fVar, Object obj, Object obj2);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return C19472e1.m54229a().m54232d(this).mo54494c(this, (AbstractC19527x) obj);
        }
        return false;
    }

    public int getMemoizedHashCode() {
        return this.memoizedHashCode;
    }

    @Override // com.google.protobuf.AbstractC19458a
    public int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // com.google.protobuf.InterfaceC19513s0
    public final InterfaceC19463b1<MessageType> getParserForType() {
        return (InterfaceC19463b1) dynamicMethod(f.GET_PARSER);
    }

    @Override // com.google.protobuf.AbstractC19458a
    public int getSerializedSize(InterfaceC19487j1 interfaceC19487j1) {
        if (!isMutable()) {
            if (getMemoizedSerializedSize() != Integer.MAX_VALUE) {
                return getMemoizedSerializedSize();
            }
            int iComputeSerializedSize = computeSerializedSize(interfaceC19487j1);
            setMemoizedSerializedSize(iComputeSerializedSize);
            return iComputeSerializedSize;
        }
        int iComputeSerializedSize2 = computeSerializedSize(interfaceC19487j1);
        if (iComputeSerializedSize2 >= 0) {
            return iComputeSerializedSize2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iComputeSerializedSize2);
    }

    public int hashCode() {
        if (isMutable()) {
            return computeHashCode();
        }
        if (hashCodeIsNotMemoized()) {
            setMemoizedHashCode(computeHashCode());
        }
        return getMemoizedHashCode();
    }

    public boolean hashCodeIsNotMemoized() {
        return getMemoizedHashCode() == 0;
    }

    @Override // com.google.protobuf.InterfaceC19516t0
    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    public boolean isMutable() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public void makeImmutable() {
        C19472e1.m54229a().m54232d(this).mo54495d(this);
        markImmutable();
    }

    public void markImmutable() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public void mergeLengthDelimitedField(int i14, AbstractC19479h abstractC19479h) {
        ensureUnknownFieldsInitialized();
        this.unknownFields.m54741l(i14, abstractC19479h);
    }

    public final void mergeUnknownFields(C19508q1 c19508q1) {
        this.unknownFields = C19508q1.m54728n(this.unknownFields, c19508q1);
    }

    public void mergeVarintField(int i14, int i15) {
        ensureUnknownFieldsInitialized();
        this.unknownFields.m54742m(i14, i15);
    }

    public MessageType newMutableInstance() {
        return (MessageType) dynamicMethod(f.NEW_MUTABLE_INSTANCE);
    }

    public boolean parseUnknownField(int i14, AbstractC19482i abstractC19482i) throws IOException {
        if (C19523v1.m55029b(i14) == 4) {
            return false;
        }
        ensureUnknownFieldsInitialized();
        return this.unknownFields.m54738i(i14, abstractC19482i);
    }

    public void setMemoizedHashCode(int i14) {
        this.memoizedHashCode = i14;
    }

    @Override // com.google.protobuf.AbstractC19458a
    public void setMemoizedSerializedSize(int i14) {
        if (i14 >= 0) {
            this.memoizedSerializedSize = (i14 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i14);
        }
    }

    public String toString() {
        return C19519u0.m54885f(this, super.toString());
    }

    @Override // com.google.protobuf.InterfaceC19513s0
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        C19472e1.m54229a().m54232d(this).mo54499h(this, C19488k.m54502P(codedOutputStream));
    }

    public static final <T extends AbstractC19527x<T, ?>> boolean isInitialized(T t14, boolean z14) {
        byte bByteValue = ((Byte) t14.dynamicMethod(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo54493b = C19472e1.m54229a().m54232d(t14).mo54493b(t14);
        if (z14) {
            t14.dynamicMethod(f.SET_MEMOIZED_IS_INITIALIZED, zMo54493b ? t14 : null);
        }
        return zMo54493b;
    }

    public final <MessageType extends AbstractC19527x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType createBuilder(MessageType messagetype) {
        return (BuilderType) createBuilder().mergeFrom((a) messagetype);
    }

    public Object dynamicMethod(f fVar) {
        return dynamicMethod(fVar, null, null);
    }

    @Override // com.google.protobuf.InterfaceC19516t0
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) dynamicMethod(f.GET_DEFAULT_INSTANCE);
    }

    @Override // com.google.protobuf.InterfaceC19513s0
    public final BuilderType newBuilderForType() {
        return (BuilderType) dynamicMethod(f.NEW_BUILDER);
    }

    @Override // com.google.protobuf.InterfaceC19513s0
    public final BuilderType toBuilder() {
        return (BuilderType) ((a) dynamicMethod(f.NEW_BUILDER)).mergeFrom((a) this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.z$h] */
    public static C19531z.h mutableCopy(C19531z.h hVar) {
        int size = hVar.size();
        return hVar.mo54234a(size == 0 ? 10 : size * 2);
    }

    public static <T extends AbstractC19527x<T, ?>> T parseFrom(T t14, ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (T) parseFrom(t14, byteBuffer, C19500o.m54684b());
    }

    public static <T extends AbstractC19527x<T, ?>> T parseDelimitedFrom(T t14, InputStream inputStream, C19500o c19500o) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(t14, inputStream, c19500o));
    }

    public static <T extends AbstractC19527x<T, ?>> T parseFrom(T t14, AbstractC19479h abstractC19479h) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parseFrom(t14, abstractC19479h, C19500o.m54684b()));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.z$f] */
    public static C19531z.f mutableCopy(C19531z.f fVar) {
        int size = fVar.size();
        return fVar.mo54234a(size == 0 ? 10 : size * 2);
    }

    public static <T extends AbstractC19527x<T, ?>> T parseFrom(T t14, AbstractC19479h abstractC19479h, C19500o c19500o) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t14, abstractC19479h, c19500o));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.z$b] */
    public static C19531z.b mutableCopy(C19531z.b bVar) {
        int size = bVar.size();
        return bVar.mo54234a(size == 0 ? 10 : size * 2);
    }

    public static <T extends AbstractC19527x<T, ?>> T parseFrom(T t14, byte[] bArr) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t14, bArr, 0, bArr.length, C19500o.m54684b()));
    }

    @Override // com.google.protobuf.InterfaceC19513s0
    public int getSerializedSize() {
        return getSerializedSize(null);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.z$a] */
    public static C19531z.a mutableCopy(C19531z.a aVar) {
        int size = aVar.size();
        return aVar.mo54234a(size == 0 ? 10 : size * 2);
    }

    public static <T extends AbstractC19527x<T, ?>> T parseFrom(T t14, byte[] bArr, C19500o c19500o) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t14, bArr, 0, bArr.length, c19500o));
    }

    public static <E> C19531z.i<E> mutableCopy(C19531z.i<E> iVar) {
        int size = iVar.size();
        return iVar.mo54234a(size == 0 ? 10 : size * 2);
    }

    public static <T extends AbstractC19527x<T, ?>> T parseFrom(T t14, InputStream inputStream) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t14, AbstractC19482i.m54347g(inputStream), C19500o.m54684b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends AbstractC19527x<T, ?>> T parsePartialFrom(T t14, byte[] bArr, int i14, int i15, C19500o c19500o) throws InvalidProtocolBufferException {
        T t15 = (T) t14.newMutableInstance();
        try {
            InterfaceC19487j1 interfaceC19487j1M54232d = C19472e1.m54229a().m54232d(t15);
            interfaceC19487j1M54232d.mo54500i(t15, bArr, i14, i14 + i15, new C19470e.b(c19500o));
            interfaceC19487j1M54232d.mo54495d(t15);
            return t15;
        } catch (InvalidProtocolBufferException e14) {
            InvalidProtocolBufferException invalidProtocolBufferException = e14;
            if (invalidProtocolBufferException.m54144a()) {
                invalidProtocolBufferException = new InvalidProtocolBufferException(invalidProtocolBufferException);
            }
            throw invalidProtocolBufferException.m54146l(t15);
        } catch (UninitializedMessageException e15) {
            throw e15.m54147a().m54146l(t15);
        } catch (IOException e16) {
            if (e16.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e16.getCause());
            }
            throw new InvalidProtocolBufferException(e16).m54146l(t15);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.m54143n().m54146l(t15);
        }
    }

    public static <T extends AbstractC19527x<T, ?>> T parseFrom(T t14, InputStream inputStream, C19500o c19500o) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t14, AbstractC19482i.m54347g(inputStream), c19500o));
    }

    public static <T extends AbstractC19527x<T, ?>> T parseFrom(T t14, AbstractC19482i abstractC19482i) throws InvalidProtocolBufferException {
        return (T) parseFrom(t14, abstractC19482i, C19500o.m54684b());
    }

    public static <T extends AbstractC19527x<T, ?>> T parseFrom(T t14, AbstractC19482i abstractC19482i, C19500o c19500o) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t14, abstractC19482i, c19500o));
    }

    public static <T extends AbstractC19527x<T, ?>> T parsePartialFrom(T t14, AbstractC19482i abstractC19482i) throws InvalidProtocolBufferException {
        return (T) parsePartialFrom(t14, abstractC19482i, C19500o.m54684b());
    }

    private static <T extends AbstractC19527x<T, ?>> T parsePartialFrom(T t14, AbstractC19479h abstractC19479h, C19500o c19500o) throws InvalidProtocolBufferException {
        AbstractC19482i abstractC19482iMo54150G = abstractC19479h.mo54150G();
        T t15 = (T) parsePartialFrom(t14, abstractC19482iMo54150G, c19500o);
        try {
            abstractC19482iMo54150G.mo54367a(0);
            return t15;
        } catch (InvalidProtocolBufferException e14) {
            throw e14.m54146l(t15);
        }
    }
}
