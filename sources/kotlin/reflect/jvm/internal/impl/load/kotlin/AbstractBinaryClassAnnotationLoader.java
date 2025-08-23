package kotlin.reflect.jvm.internal.impl.load.kotlin;

import com.expedia.cars.utils.FareFinderTestTags;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.SpecialJvmAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader.AnnotationsContainer;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.ClassMapperLite;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractBinaryClassAnnotationLoader.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class AbstractBinaryClassAnnotationLoader<A, S extends AnnotationsContainer<? extends A>> implements AnnotationLoader<A> {

    /* renamed from: b */
    @NotNull
    public static final Companion f161944b = new Companion(null);

    /* renamed from: a */
    @NotNull
    public final KotlinClassFinder f161945a;

    /* compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public static abstract class AnnotationsContainer<A> {
        @NotNull
        /* renamed from: a */
        public abstract Map<MemberSignature, List<A>> mo126301a();
    }

    /* compiled from: AbstractBinaryClassAnnotationLoader.kt */
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final KotlinJvmBinaryClass m126302a(@NotNull ProtoContainer container, boolean z14, boolean z15, Boolean bool, boolean z16, @NotNull KotlinClassFinder kotlinClassFinder, @NotNull JvmMetadataVersion jvmMetadataVersion) {
            ProtoContainer.Class classM129150h;
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
            Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
            if (z14) {
                if (bool == null) {
                    throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
                }
                if (container instanceof ProtoContainer.Class) {
                    ProtoContainer.Class r84 = (ProtoContainer.Class) container;
                    if (r84.m129149g() == ProtoBuf.Class.Kind.INTERFACE) {
                        ClassId classIdM129147e = r84.m129147e();
                        Name nameM127885m = Name.m127885m("DefaultImpls");
                        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
                        return KotlinClassFinderKt.m126407b(kotlinClassFinder, classIdM129147e.m127841d(nameM127885m), jvmMetadataVersion);
                    }
                }
                if (bool.booleanValue() && (container instanceof ProtoContainer.Package)) {
                    SourceElement sourceElementM129145c = container.m129145c();
                    JvmPackagePartSource jvmPackagePartSource = sourceElementM129145c instanceof JvmPackagePartSource ? (JvmPackagePartSource) sourceElementM129145c : null;
                    JvmClassName jvmClassNameM126369f = jvmPackagePartSource != null ? jvmPackagePartSource.m126369f() : null;
                    if (jvmClassNameM126369f != null) {
                        ClassId.Companion companion = ClassId.f162852d;
                        String strM128924f = jvmClassNameM126369f.m128924f();
                        Intrinsics.checkNotNullExpressionValue(strM128924f, "getInternalName(...)");
                        return KotlinClassFinderKt.m126407b(kotlinClassFinder, companion.m127850c(new FqName(C41405k.m130406I(strM128924f, '/', '.', false, 4, null))), jvmMetadataVersion);
                    }
                }
            }
            if (z15 && (container instanceof ProtoContainer.Class)) {
                ProtoContainer.Class r85 = (ProtoContainer.Class) container;
                if (r85.m129149g() == ProtoBuf.Class.Kind.COMPANION_OBJECT && (classM129150h = r85.m129150h()) != null && (classM129150h.m129149g() == ProtoBuf.Class.Kind.CLASS || classM129150h.m129149g() == ProtoBuf.Class.Kind.ENUM_CLASS || (z16 && (classM129150h.m129149g() == ProtoBuf.Class.Kind.INTERFACE || classM129150h.m129149g() == ProtoBuf.Class.Kind.ANNOTATION_CLASS)))) {
                    SourceElement sourceElementM129145c2 = classM129150h.m129145c();
                    KotlinJvmBinarySourceElement kotlinJvmBinarySourceElement = sourceElementM129145c2 instanceof KotlinJvmBinarySourceElement ? (KotlinJvmBinarySourceElement) sourceElementM129145c2 : null;
                    if (kotlinJvmBinarySourceElement != null) {
                        return kotlinJvmBinarySourceElement.m126408d();
                    }
                    return null;
                }
            }
            if (!(container instanceof ProtoContainer.Package) || !(container.m129145c() instanceof JvmPackagePartSource)) {
                return null;
            }
            SourceElement sourceElementM129145c3 = container.m129145c();
            Intrinsics.m123813h(sourceElementM129145c3, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
            JvmPackagePartSource jvmPackagePartSource2 = (JvmPackagePartSource) sourceElementM129145c3;
            KotlinJvmBinaryClass kotlinJvmBinaryClassM126370g = jvmPackagePartSource2.m126370g();
            return kotlinJvmBinaryClassM126370g == null ? KotlinClassFinderKt.m126407b(kotlinClassFinder, jvmPackagePartSource2.m126367d(), jvmMetadataVersion) : kotlinJvmBinaryClassM126370g;
        }

        private Companion() {
        }
    }

    /* compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f161946a;

        static {
            int[] iArr = new int[AnnotatedCallableKind.values().length];
            try {
                iArr[AnnotatedCallableKind.PROPERTY_GETTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_SETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f161946a = iArr;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AbstractBinaryClassAnnotationLoader.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader$a */
    public static final class EnumC41196a {

        /* renamed from: d */
        public static final EnumC41196a f161947d = new EnumC41196a("PROPERTY", 0);

        /* renamed from: e */
        public static final EnumC41196a f161948e = new EnumC41196a("BACKING_FIELD", 1);

        /* renamed from: f */
        public static final EnumC41196a f161949f = new EnumC41196a("DELEGATE_FIELD", 2);

        /* renamed from: g */
        public static final /* synthetic */ EnumC41196a[] f161950g;

        /* renamed from: h */
        public static final /* synthetic */ EnumEntries f161951h;

        static {
            EnumC41196a[] enumC41196aArrM126303a = m126303a();
            f161950g = enumC41196aArrM126303a;
            f161951h = EnumEntriesKt.m123683a(enumC41196aArrM126303a);
        }

        public EnumC41196a(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ EnumC41196a[] m126303a() {
            return new EnumC41196a[]{f161947d, f161948e, f161949f};
        }

        public static EnumC41196a valueOf(String str) {
            return (EnumC41196a) Enum.valueOf(EnumC41196a.class, str);
        }

        public static EnumC41196a[] values() {
            return (EnumC41196a[]) f161950g.clone();
        }
    }

    public AbstractBinaryClassAnnotationLoader(@NotNull KotlinClassFinder kotlinClassFinder) {
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        this.f161945a = kotlinClassFinder;
    }

    /* renamed from: o */
    public static /* synthetic */ List m126277o(AbstractBinaryClassAnnotationLoader abstractBinaryClassAnnotationLoader, ProtoContainer protoContainer, MemberSignature memberSignature, boolean z14, boolean z15, Boolean bool, boolean z16, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations");
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        if ((i14 & 8) != 0) {
            z15 = false;
        }
        if ((i14 & 16) != 0) {
            bool = null;
        }
        if ((i14 & 32) != 0) {
            z16 = false;
        }
        return abstractBinaryClassAnnotationLoader.m126291n(protoContainer, memberSignature, z14, z15, bool, z16);
    }

    /* renamed from: t */
    public static /* synthetic */ MemberSignature m126278t(AbstractBinaryClassAnnotationLoader abstractBinaryClassAnnotationLoader, MessageLite messageLite, NameResolver nameResolver, TypeTable typeTable, AnnotatedCallableKind annotatedCallableKind, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCallableSignature");
        }
        if ((i14 & 16) != 0) {
            z14 = false;
        }
        return abstractBinaryClassAnnotationLoader.m126294s(messageLite, nameResolver, typeTable, annotatedCallableKind, z14);
    }

    /* renamed from: A */
    public final KotlinJvmBinaryClass m126279A(ProtoContainer.Class r24) {
        SourceElement sourceElementM129145c = r24.m129145c();
        KotlinJvmBinarySourceElement kotlinJvmBinarySourceElement = sourceElementM129145c instanceof KotlinJvmBinarySourceElement ? (KotlinJvmBinarySourceElement) sourceElementM129145c : null;
        if (kotlinJvmBinarySourceElement != null) {
            return kotlinJvmBinarySourceElement.m126408d();
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: a */
    public List<A> mo126280a(@NotNull ProtoContainer container, @NotNull MessageLite callableProto, @NotNull AnnotatedCallableKind kind, int i14, @NotNull ProtoBuf.ValueParameter proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(callableProto, "callableProto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        MemberSignature memberSignatureM126278t = m126278t(this, callableProto, container.m129144b(), container.m129146d(), kind, false, 16, null);
        if (memberSignatureM126278t == null) {
            return C41063f.m123527n();
        }
        return m126277o(this, container, MemberSignature.f162027b.m126414e(memberSignatureM126278t, i14 + m126290m(container, callableProto)), false, false, null, false, 60, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: b */
    public List<A> mo126281b(@NotNull ProtoContainer.Class container) {
        Intrinsics.checkNotNullParameter(container, "container");
        KotlinJvmBinaryClass kotlinJvmBinaryClassM126279A = m126279A(container);
        if (kotlinJvmBinaryClassM126279A != null) {
            final ArrayList arrayList = new ArrayList(1);
            kotlinJvmBinaryClassM126279A.mo125323e(new KotlinJvmBinaryClass.AnnotationVisitor(this) { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader$loadClassAnnotations$1

                /* renamed from: a */
                public final /* synthetic */ AbstractBinaryClassAnnotationLoader<A, S> f161952a;

                {
                    this.f161952a = this;
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
                /* renamed from: c */
                public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo124476c(ClassId classId, SourceElement source) {
                    Intrinsics.checkNotNullParameter(classId, "classId");
                    Intrinsics.checkNotNullParameter(source, "source");
                    return this.f161952a.m126299y(classId, source, arrayList);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
                /* renamed from: a */
                public void mo124475a() {
                }
            }, m126293r(kotlinJvmBinaryClassM126279A));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + container.mo129143a()).toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: c */
    public List<A> mo126282c(@NotNull ProtoContainer container, @NotNull ProtoBuf.EnumEntry proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        return m126277o(this, container, MemberSignature.f162027b.m126410a(container.m129144b().getString(proto.m126854B()), ClassMapperLite.m127805b(((ProtoContainer.Class) container).m129147e().m127840b())), false, false, null, false, 60, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: d */
    public List<A> mo126283d(@NotNull ProtoBuf.TypeParameter proto, @NotNull NameResolver nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Object objM128154p = proto.m128154p(JvmProtoBuf.f162732h);
        Intrinsics.checkNotNullExpressionValue(objM128154p, "getExtension(...)");
        Iterable<ProtoBuf.Annotation> iterable = (Iterable) objM128154p;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(iterable, 10));
        for (ProtoBuf.Annotation annotation : iterable) {
            Intrinsics.m123812g(annotation);
            arrayList.add(mo126288k(annotation, nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: f */
    public List<A> mo126284f(@NotNull ProtoContainer container, @NotNull ProtoBuf.Property proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        return m126300z(container, proto, EnumC41196a.f161948e);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: g */
    public List<A> mo126285g(@NotNull ProtoContainer container, @NotNull MessageLite proto, @NotNull AnnotatedCallableKind kind) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        MemberSignature memberSignatureM126278t = m126278t(this, proto, container.m129144b(), container.m129146d(), kind, false, 16, null);
        return memberSignatureM126278t != null ? m126277o(this, container, MemberSignature.f162027b.m126414e(memberSignatureM126278t, 0), false, false, null, false, 60, null) : C41063f.m123527n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: h */
    public List<A> mo126286h(@NotNull ProtoBuf.Type proto, @NotNull NameResolver nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Object objM128154p = proto.m128154p(JvmProtoBuf.f162730f);
        Intrinsics.checkNotNullExpressionValue(objM128154p, "getExtension(...)");
        Iterable<ProtoBuf.Annotation> iterable = (Iterable) objM128154p;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(iterable, 10));
        for (ProtoBuf.Annotation annotation : iterable) {
            Intrinsics.m123812g(annotation);
            arrayList.add(mo126288k(annotation, nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: i */
    public List<A> mo126287i(@NotNull ProtoContainer container, @NotNull MessageLite proto, @NotNull AnnotatedCallableKind kind) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (kind == AnnotatedCallableKind.PROPERTY) {
            return m126300z(container, (ProtoBuf.Property) proto, EnumC41196a.f161947d);
        }
        MemberSignature memberSignatureM126278t = m126278t(this, proto, container.m129144b(), container.m129146d(), kind, false, 16, null);
        return memberSignatureM126278t == null ? C41063f.m123527n() : m126277o(this, container, memberSignatureM126278t, false, false, null, false, 60, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: k */
    public abstract A mo126288k(@NotNull ProtoBuf.Annotation annotation, @NotNull NameResolver nameResolver);

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    @NotNull
    /* renamed from: l */
    public List<A> mo126289l(@NotNull ProtoContainer container, @NotNull ProtoBuf.Property proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        return m126300z(container, proto, EnumC41196a.f161949f);
    }

    /* renamed from: m */
    public final int m126290m(ProtoContainer protoContainer, MessageLite messageLite) {
        if (messageLite instanceof ProtoBuf.Function) {
            return ProtoTypeTableUtilKt.m127619g((ProtoBuf.Function) messageLite) ? 1 : 0;
        }
        if (messageLite instanceof ProtoBuf.Property) {
            return ProtoTypeTableUtilKt.m127620h((ProtoBuf.Property) messageLite) ? 1 : 0;
        }
        if (!(messageLite instanceof ProtoBuf.Constructor)) {
            throw new UnsupportedOperationException("Unsupported message: " + messageLite.getClass());
        }
        Intrinsics.m123813h(protoContainer, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class");
        ProtoContainer.Class r34 = (ProtoContainer.Class) protoContainer;
        if (r34.m129149g() == ProtoBuf.Class.Kind.ENUM_CLASS) {
            return 2;
        }
        return r34.m129151i() ? 1 : 0;
    }

    /* renamed from: n */
    public final List<A> m126291n(ProtoContainer protoContainer, MemberSignature memberSignature, boolean z14, boolean z15, Boolean bool, boolean z16) {
        KotlinJvmBinaryClass kotlinJvmBinaryClassM126292p = m126292p(protoContainer, f161944b.m126302a(protoContainer, z14, z15, bool, z16, this.f161945a, mo126295u()));
        if (kotlinJvmBinaryClassM126292p == null) {
            return C41063f.m123527n();
        }
        List<A> list = mo126272q(kotlinJvmBinaryClassM126292p).mo126301a().get(memberSignature);
        return list == null ? C41063f.m123527n() : list;
    }

    /* renamed from: p */
    public final KotlinJvmBinaryClass m126292p(@NotNull ProtoContainer container, KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (kotlinJvmBinaryClass != null) {
            return kotlinJvmBinaryClass;
        }
        if (container instanceof ProtoContainer.Class) {
            return m126279A((ProtoContainer.Class) container);
        }
        return null;
    }

    @NotNull
    /* renamed from: q */
    public abstract S mo126272q(@NotNull KotlinJvmBinaryClass kotlinJvmBinaryClass);

    /* renamed from: r */
    public byte[] m126293r(@NotNull KotlinJvmBinaryClass kotlinClass) {
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        return null;
    }

    /* renamed from: s */
    public final MemberSignature m126294s(@NotNull MessageLite proto, @NotNull NameResolver nameResolver, @NotNull TypeTable typeTable, @NotNull AnnotatedCallableKind kind, boolean z14) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (proto instanceof ProtoBuf.Constructor) {
            MemberSignature.Companion companion = MemberSignature.f162027b;
            JvmMemberSignature.Method methodM127831b = JvmProtoBufUtil.f162842a.m127831b((ProtoBuf.Constructor) proto, nameResolver, typeTable);
            if (methodM127831b == null) {
                return null;
            }
            return companion.m126411b(methodM127831b);
        }
        if (proto instanceof ProtoBuf.Function) {
            MemberSignature.Companion companion2 = MemberSignature.f162027b;
            JvmMemberSignature.Method methodM127833e = JvmProtoBufUtil.f162842a.m127833e((ProtoBuf.Function) proto, nameResolver, typeTable);
            if (methodM127833e == null) {
                return null;
            }
            return companion2.m126411b(methodM127833e);
        }
        if (proto instanceof ProtoBuf.Property) {
            GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.f162728d;
            Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
            JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) ProtoBufUtilKt.m127611a((GeneratedMessageLite.ExtendableMessage) proto, propertySignature);
            if (jvmPropertySignature == null) {
                return null;
            }
            int i14 = WhenMappings.f161946a[kind.ordinal()];
            if (i14 != 1) {
                if (i14 != 2) {
                    if (i14 != 3) {
                        return null;
                    }
                    return AbstractBinaryClassAnnotationLoaderKt.m126304a((ProtoBuf.Property) proto, nameResolver, typeTable, true, true, z14);
                }
                if (!jvmPropertySignature.m127704D()) {
                    return null;
                }
                MemberSignature.Companion companion3 = MemberSignature.f162027b;
                JvmProtoBuf.JvmMethodSignature jvmMethodSignatureM127711y = jvmPropertySignature.m127711y();
                Intrinsics.checkNotNullExpressionValue(jvmMethodSignatureM127711y, "getSetter(...)");
                return companion3.m126412c(nameResolver, jvmMethodSignatureM127711y);
            }
            if (jvmPropertySignature.m127703C()) {
                MemberSignature.Companion companion4 = MemberSignature.f162027b;
                JvmProtoBuf.JvmMethodSignature jvmMethodSignatureM127710x = jvmPropertySignature.m127710x();
                Intrinsics.checkNotNullExpressionValue(jvmMethodSignatureM127710x, "getGetter(...)");
                return companion4.m126412c(nameResolver, jvmMethodSignatureM127710x);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: u */
    public abstract JvmMetadataVersion mo126295u();

    @NotNull
    /* renamed from: v */
    public final KotlinClassFinder m126296v() {
        return this.f161945a;
    }

    /* renamed from: w */
    public final boolean m126297w(@NotNull ClassId classId) {
        KotlinJvmBinaryClass kotlinJvmBinaryClassM126407b;
        Intrinsics.checkNotNullParameter(classId, "classId");
        return classId.m127842e() != null && Intrinsics.m123810e(classId.m127845h().m127888b(), FareFinderTestTags.Container) && (kotlinJvmBinaryClassM126407b = KotlinClassFinderKt.m126407b(this.f161945a, classId, mo126295u())) != null && SpecialJvmAnnotations.f160646a.m124474c(kotlinJvmBinaryClassM126407b);
    }

    /* renamed from: x */
    public abstract KotlinJvmBinaryClass.AnnotationArgumentVisitor mo126298x(@NotNull ClassId classId, @NotNull SourceElement sourceElement, @NotNull List<A> list);

    /* renamed from: y */
    public final KotlinJvmBinaryClass.AnnotationArgumentVisitor m126299y(@NotNull ClassId annotationClassId, @NotNull SourceElement source, @NotNull List<A> result) {
        Intrinsics.checkNotNullParameter(annotationClassId, "annotationClassId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(result, "result");
        if (SpecialJvmAnnotations.f160646a.m124473b().contains(annotationClassId)) {
            return null;
        }
        return mo126298x(annotationClassId, source, result);
    }

    /* renamed from: z */
    public final List<A> m126300z(ProtoContainer protoContainer, ProtoBuf.Property property, EnumC41196a enumC41196a) {
        Boolean boolMo127597d = Flags.f162674B.mo127597d(property.m127113W());
        Intrinsics.checkNotNullExpressionValue(boolMo127597d, "get(...)");
        boolMo127597d.booleanValue();
        boolean zM127824f = JvmProtoBufUtil.m127824f(property);
        if (enumC41196a == EnumC41196a.f161947d) {
            MemberSignature memberSignatureM126305b = AbstractBinaryClassAnnotationLoaderKt.m126305b(property, protoContainer.m129144b(), protoContainer.m129146d(), false, true, false, 40, null);
            return memberSignatureM126305b == null ? C41063f.m123527n() : m126277o(this, protoContainer, memberSignatureM126305b, true, false, boolMo127597d, zM127824f, 8, null);
        }
        MemberSignature memberSignatureM126305b2 = AbstractBinaryClassAnnotationLoaderKt.m126305b(property, protoContainer.m129144b(), protoContainer.m129146d(), true, false, false, 48, null);
        if (memberSignatureM126305b2 == null) {
            return C41063f.m123527n();
        }
        return StringsKt.m130301U(memberSignatureM126305b2.m126409a(), "$delegate", false, 2, null) != (enumC41196a == EnumC41196a.f161949f) ? C41063f.m123527n() : m126291n(protoContainer, memberSignatureM126305b2, true, true, boolMo127597d, zM127824f);
    }
}
