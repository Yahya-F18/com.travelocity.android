package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.SerializerExtensionProtocol;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractAnnotationLoader.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class AbstractAnnotationLoader<A> implements AnnotationLoader<A> {

    /* renamed from: a */
    @NotNull
    public final SerializerExtensionProtocol f163469a;

    /* compiled from: AbstractAnnotationLoader.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f163470a;

        static {
            int[] iArr = new int[AnnotatedCallableKind.values().length];
            try {
                iArr[AnnotatedCallableKind.PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_GETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_SETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f163470a = iArr;
        }
    }

    public AbstractAnnotationLoader(@NotNull SerializerExtensionProtocol protocol) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        this.f163469a = protocol;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: a */
    public List<A> mo126280a(@NotNull ProtoContainer container, @NotNull MessageLite callableProto, @NotNull AnnotatedCallableKind kind, int i14, @NotNull ProtoBuf.ValueParameter proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(callableProto, "callableProto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        List listM123527n = (List) proto.m128154p(this.f163469a.m129018h());
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list = listM123527n;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mo126288k((ProtoBuf.Annotation) it.next(), container.m129144b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: b */
    public List<A> mo126281b(@NotNull ProtoContainer.Class container) {
        Intrinsics.checkNotNullParameter(container, "container");
        List listM123527n = (List) container.m129148f().m128154p(this.f163469a.m129011a());
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list = listM123527n;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mo126288k((ProtoBuf.Annotation) it.next(), container.m129144b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: c */
    public List<A> mo126282c(@NotNull ProtoContainer container, @NotNull ProtoBuf.EnumEntry proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        List listM123527n = (List) proto.m128154p(this.f163469a.m129014d());
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list = listM123527n;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mo126288k((ProtoBuf.Annotation) it.next(), container.m129144b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: d */
    public List<A> mo126283d(@NotNull ProtoBuf.TypeParameter proto, @NotNull NameResolver nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        List listM123527n = (List) proto.m128154p(this.f163469a.m129026p());
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list = listM123527n;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mo126288k((ProtoBuf.Annotation) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: f */
    public List<A> mo126284f(@NotNull ProtoContainer container, @NotNull ProtoBuf.Property proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> generatedExtensionM129020j = this.f163469a.m129020j();
        List listM123527n = generatedExtensionM129020j != null ? (List) proto.m128154p(generatedExtensionM129020j) : null;
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list = listM123527n;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mo126288k((ProtoBuf.Annotation) it.next(), container.m129144b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: g */
    public List<A> mo126285g(@NotNull ProtoContainer container, @NotNull MessageLite proto, @NotNull AnnotatedCallableKind kind) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        List listM123527n = null;
        if (proto instanceof ProtoBuf.Function) {
            GeneratedMessageLite.GeneratedExtension<ProtoBuf.Function, List<ProtoBuf.Annotation>> generatedExtensionM129017g = this.f163469a.m129017g();
            if (generatedExtensionM129017g != null) {
                listM123527n = (List) ((ProtoBuf.Function) proto).m128154p(generatedExtensionM129017g);
            }
        } else {
            if (!(proto instanceof ProtoBuf.Property)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i14 = WhenMappings.f163470a[kind.ordinal()];
            if (i14 != 1 && i14 != 2 && i14 != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + kind).toString());
            }
            GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> generatedExtensionM129022l = this.f163469a.m129022l();
            if (generatedExtensionM129022l != null) {
                listM123527n = (List) ((ProtoBuf.Property) proto).m128154p(generatedExtensionM129022l);
            }
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list = listM123527n;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mo126288k((ProtoBuf.Annotation) it.next(), container.m129144b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: h */
    public List<A> mo126286h(@NotNull ProtoBuf.Type proto, @NotNull NameResolver nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        List listM123527n = (List) proto.m128154p(this.f163469a.m129025o());
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list = listM123527n;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mo126288k((ProtoBuf.Annotation) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: i */
    public List<A> mo126287i(@NotNull ProtoContainer container, @NotNull MessageLite proto, @NotNull AnnotatedCallableKind kind) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (proto instanceof ProtoBuf.Constructor) {
            listM123527n = (List) ((ProtoBuf.Constructor) proto).m128154p(this.f163469a.m129013c());
        } else if (proto instanceof ProtoBuf.Function) {
            listM123527n = (List) ((ProtoBuf.Function) proto).m128154p(this.f163469a.m129016f());
        } else {
            if (!(proto instanceof ProtoBuf.Property)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i14 = WhenMappings.f163470a[kind.ordinal()];
            if (i14 == 1) {
                listM123527n = (List) ((ProtoBuf.Property) proto).m128154p(this.f163469a.m129019i());
            } else if (i14 == 2) {
                listM123527n = (List) ((ProtoBuf.Property) proto).m128154p(this.f163469a.m129023m());
            } else {
                if (i14 != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                listM123527n = (List) ((ProtoBuf.Property) proto).m128154p(this.f163469a.m129024n());
            }
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list = listM123527n;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mo126288k((ProtoBuf.Annotation) it.next(), container.m129144b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: l */
    public List<A> mo126289l(@NotNull ProtoContainer container, @NotNull ProtoBuf.Property proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> generatedExtensionM129021k = this.f163469a.m129021k();
        List listM123527n = generatedExtensionM129021k != null ? (List) proto.m128154p(generatedExtensionM129021k) : null;
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list = listM123527n;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mo126288k((ProtoBuf.Annotation) it.next(), container.m129144b()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: m */
    public final SerializerExtensionProtocol m129027m() {
        return this.f163469a;
    }
}
