package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.FieldSet;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat;

/* loaded from: classes11.dex */
public abstract class GeneratedMessageLite extends AbstractMessageLite implements Serializable {

    public static abstract class Builder<MessageType extends GeneratedMessageLite, BuilderType extends Builder> extends AbstractMessageLite.Builder<BuilderType> {

        /* renamed from: d */
        public ByteString f163021d = ByteString.f162986d;

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
        /* renamed from: f */
        public BuilderType mo126742l() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        /* renamed from: g */
        public final ByteString m128145g() {
            return this.f163021d;
        }

        /* renamed from: h */
        public abstract BuilderType mo126530h(MessageType messagetype);

        /* renamed from: i */
        public final BuilderType m128146i(ByteString byteString) {
            this.f163021d = byteString;
            return this;
        }
    }

    public static abstract class ExtendableBuilder<MessageType extends ExtendableMessage<MessageType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends Builder<MessageType, BuilderType> implements ExtendableMessageOrBuilder<MessageType> {

        /* renamed from: e */
        public FieldSet<C41258b> f163022e = FieldSet.m128109g();

        /* renamed from: f */
        public boolean f163023f;

        /* renamed from: k */
        public final FieldSet<C41258b> m128148k() {
            this.f163022e.m128128q();
            this.f163023f = false;
            return this.f163022e;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
        /* renamed from: l */
        public BuilderType mo126742l() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        /* renamed from: m */
        public final void m128149m() {
            if (this.f163023f) {
                return;
            }
            this.f163022e = this.f163022e.clone();
            this.f163023f = true;
        }

        /* renamed from: n */
        public final void m128150n(MessageType messagetype) {
            m128149m();
            this.f163022e.m128129r(messagetype.f163024e);
        }
    }

    public interface ExtendableMessageOrBuilder<MessageType extends ExtendableMessage> extends MessageLiteOrBuilder {
    }

    public static class GeneratedExtension<ContainingType extends MessageLite, Type> {

        /* renamed from: a */
        public final ContainingType f163029a;

        /* renamed from: b */
        public final Type f163030b;

        /* renamed from: c */
        public final MessageLite f163031c;

        /* renamed from: d */
        public final C41258b f163032d;

        /* renamed from: e */
        public final Class f163033e;

        /* renamed from: f */
        public final Method f163034f;

        public GeneratedExtension(ContainingType containingtype, Type type, MessageLite messageLite, C41258b c41258b, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (c41258b.mo128132d() == WireFormat.FieldType.f163074p && messageLite == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f163029a = containingtype;
            this.f163030b = type;
            this.f163031c = messageLite;
            this.f163032d = c41258b;
            this.f163033e = cls;
            if (Internal.EnumLite.class.isAssignableFrom(cls)) {
                this.f163034f = GeneratedMessageLite.m128138e(cls, "valueOf", Integer.TYPE);
            } else {
                this.f163034f = null;
            }
        }

        /* renamed from: a */
        public Object m128161a(Object obj) {
            if (!this.f163032d.mo128134f()) {
                return m128165e(obj);
            }
            if (this.f163032d.mo128133e() != WireFormat.JavaType.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(m128165e(it.next()));
            }
            return arrayList;
        }

        /* renamed from: b */
        public ContainingType m128162b() {
            return this.f163029a;
        }

        /* renamed from: c */
        public MessageLite m128163c() {
            return this.f163031c;
        }

        /* renamed from: d */
        public int m128164d() {
            return this.f163032d.getNumber();
        }

        /* renamed from: e */
        public Object m128165e(Object obj) {
            return this.f163032d.mo128133e() == WireFormat.JavaType.ENUM ? GeneratedMessageLite.m128139f(this.f163034f, null, (Integer) obj) : obj;
        }

        /* renamed from: f */
        public Object m128166f(Object obj) {
            return this.f163032d.mo128133e() == WireFormat.JavaType.ENUM ? Integer.valueOf(((Internal.EnumLite) obj).getNumber()) : obj;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$a */
    public static /* synthetic */ class C41257a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f163035a;

        static {
            int[] iArr = new int[WireFormat.JavaType.values().length];
            f163035a = iArr;
            try {
                iArr[WireFormat.JavaType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f163035a[WireFormat.JavaType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$b */
    public static final class C41258b implements FieldSet.FieldDescriptorLite<C41258b> {

        /* renamed from: d */
        public final Internal.EnumLiteMap<?> f163036d;

        /* renamed from: e */
        public final int f163037e;

        /* renamed from: f */
        public final WireFormat.FieldType f163038f;

        /* renamed from: g */
        public final boolean f163039g;

        /* renamed from: h */
        public final boolean f163040h;

        public C41258b(Internal.EnumLiteMap<?> enumLiteMap, int i14, WireFormat.FieldType fieldType, boolean z14, boolean z15) {
            this.f163036d = enumLiteMap;
            this.f163037e = i14;
            this.f163038f = fieldType;
            this.f163039g = z14;
            this.f163040h = z15;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C41258b c41258b) {
            return this.f163037e - c41258b.f163037e;
        }

        /* renamed from: b */
        public Internal.EnumLiteMap<?> m128168b() {
            return this.f163036d;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        /* renamed from: d */
        public WireFormat.FieldType mo128132d() {
            return this.f163038f;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        /* renamed from: e */
        public WireFormat.JavaType mo128133e() {
            return this.f163038f.m128209a();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        /* renamed from: f */
        public boolean mo128134f() {
            return this.f163039g;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        /* renamed from: g */
        public boolean mo128135g() {
            return this.f163040h;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public int getNumber() {
            return this.f163037e;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        /* renamed from: o */
        public MessageLite.Builder mo128136o(MessageLite.Builder builder, MessageLite messageLite) {
            return ((Builder) builder).mo126530h((GeneratedMessageLite) messageLite);
        }
    }

    public GeneratedMessageLite() {
    }

    /* renamed from: e */
    public static Method m128138e(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e14) {
            String name = cls.getName();
            String strValueOf = String.valueOf(str);
            StringBuilder sb4 = new StringBuilder(name.length() + 45 + strValueOf.length());
            sb4.append("Generated message class \"");
            sb4.append(name);
            sb4.append("\" missing method \"");
            sb4.append(strValueOf);
            sb4.append("\".");
            throw new RuntimeException(sb4.toString(), e14);
        }
    }

    /* renamed from: f */
    public static Object m128139f(Method method, Object obj, Object... objArr) {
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

    /* renamed from: h */
    public static <ContainingType extends MessageLite, Type> GeneratedExtension<ContainingType, Type> m128140h(ContainingType containingtype, MessageLite messageLite, Internal.EnumLiteMap<?> enumLiteMap, int i14, WireFormat.FieldType fieldType, boolean z14, Class cls) {
        return new GeneratedExtension<>(containingtype, Collections.EMPTY_LIST, messageLite, new C41258b(enumLiteMap, i14, fieldType, true, z14), cls);
    }

    /* renamed from: i */
    public static <ContainingType extends MessageLite, Type> GeneratedExtension<ContainingType, Type> m128141i(ContainingType containingtype, Type type, MessageLite messageLite, Internal.EnumLiteMap<?> enumLiteMap, int i14, WireFormat.FieldType fieldType, Class cls) {
        return new GeneratedExtension<>(containingtype, type, messageLite, new C41258b(enumLiteMap, i14, fieldType, false, false), cls);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0010  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <MessageType extends kotlin.reflect.jvm.internal.impl.protobuf.MessageLite> boolean m128142l(kotlin.reflect.jvm.internal.impl.protobuf.FieldSet<kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.C41258b> r5, MessageType r6, kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r7, kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream r8, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r9, int r10) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.m128142l(kotlin.reflect.jvm.internal.impl.protobuf.FieldSet, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite, kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite, int):boolean");
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
    public Parser<? extends MessageLite> getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    /* renamed from: j */
    public boolean mo128144j(CodedInputStream codedInputStream, CodedOutputStream codedOutputStream, ExtensionRegistryLite extensionRegistryLite, int i14) throws IOException {
        return codedInputStream.m127997P(i14, codedOutputStream);
    }

    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage<MessageType>> extends GeneratedMessageLite implements ExtendableMessageOrBuilder<MessageType> {

        /* renamed from: e */
        public final FieldSet<C41258b> f163024e;

        public class ExtensionWriter {

            /* renamed from: a */
            public final Iterator<Map.Entry<C41258b, Object>> f163025a;

            /* renamed from: b */
            public Map.Entry<C41258b, Object> f163026b;

            /* renamed from: c */
            public final boolean f163027c;

            public /* synthetic */ ExtensionWriter(ExtendableMessage extendableMessage, boolean z14, C41257a c41257a) {
                this(z14);
            }

            /* renamed from: a */
            public void m128160a(int i14, CodedOutputStream codedOutputStream) throws IOException {
                while (true) {
                    Map.Entry<C41258b, Object> entry = this.f163026b;
                    if (entry == null || entry.getKey().getNumber() >= i14) {
                        return;
                    }
                    C41258b key = this.f163026b.getKey();
                    if (this.f163027c && key.mo128133e() == WireFormat.JavaType.MESSAGE && !key.mo128134f()) {
                        codedOutputStream.m128081f0(key.getNumber(), (MessageLite) this.f163026b.getValue());
                    } else {
                        FieldSet.m128116z(key, this.f163026b.getValue(), codedOutputStream);
                    }
                    if (this.f163025a.hasNext()) {
                        this.f163026b = this.f163025a.next();
                    } else {
                        this.f163026b = null;
                    }
                }
            }

            public ExtensionWriter(boolean z14) {
                Iterator<Map.Entry<C41258b, Object>> itM128127p = ExtendableMessage.this.f163024e.m128127p();
                this.f163025a = itM128127p;
                if (itM128127p.hasNext()) {
                    this.f163026b = itM128127p.next();
                }
                this.f163027c = z14;
            }
        }

        public ExtendableMessage() {
            this.f163024e = FieldSet.m128111t();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        /* renamed from: g */
        public void mo128143g() {
            this.f163024e.m128128q();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        /* renamed from: j */
        public boolean mo128144j(CodedInputStream codedInputStream, CodedOutputStream codedOutputStream, ExtensionRegistryLite extensionRegistryLite, int i14) throws IOException {
            return GeneratedMessageLite.m128142l(this.f163024e, getDefaultInstanceForType(), codedInputStream, codedOutputStream, extensionRegistryLite, i14);
        }

        /* renamed from: n */
        public boolean m128152n() {
            return this.f163024e.m128125n();
        }

        /* renamed from: o */
        public int m128153o() {
            return this.f163024e.m128123k();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: p */
        public final <Type> Type m128154p(GeneratedExtension<MessageType, Type> generatedExtension) {
            m128159v(generatedExtension);
            Object objM128120h = this.f163024e.m128120h(generatedExtension.f163032d);
            return objM128120h == null ? generatedExtension.f163030b : (Type) generatedExtension.m128161a(objM128120h);
        }

        /* renamed from: q */
        public final <Type> Type m128155q(GeneratedExtension<MessageType, List<Type>> generatedExtension, int i14) {
            m128159v(generatedExtension);
            return (Type) generatedExtension.m128165e(this.f163024e.m128121i(generatedExtension.f163032d, i14));
        }

        /* renamed from: r */
        public final <Type> int m128156r(GeneratedExtension<MessageType, List<Type>> generatedExtension) {
            m128159v(generatedExtension);
            return this.f163024e.m128122j(generatedExtension.f163032d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: t */
        public final <Type> boolean m128157t(GeneratedExtension<MessageType, Type> generatedExtension) {
            m128159v(generatedExtension);
            return this.f163024e.m128124m(generatedExtension.f163032d);
        }

        /* renamed from: u */
        public ExtendableMessage<MessageType>.ExtensionWriter m128158u() {
            return new ExtensionWriter(this, false, null);
        }

        /* renamed from: v */
        public final void m128159v(GeneratedExtension<MessageType, ?> generatedExtension) {
            if (generatedExtension.m128162b() != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        public ExtendableMessage(ExtendableBuilder<MessageType, ?> extendableBuilder) {
            this.f163024e = extendableBuilder.m128148k();
        }
    }

    public GeneratedMessageLite(Builder builder) {
    }

    /* renamed from: g */
    public void mo128143g() {
    }
}
