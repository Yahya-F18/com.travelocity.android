package kotlin.reflect.jvm.internal.impl.load.kotlin;

import cv3.C20725a;
import cv3.C20726b;
import cv3.C20727c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.SpecialJvmAnnotations;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
/* loaded from: classes11.dex */
public abstract class AbstractBinaryClassAnnotationAndConstantLoader<A, C> extends AbstractBinaryClassAnnotationLoader<A, AnnotationsContainerWithConstants<? extends A, ? extends C>> implements AnnotationAndConstantLoader<A, C> {

    /* renamed from: c */
    @NotNull
    public final MemoizedFunctionToNotNull<KotlinJvmBinaryClass, AnnotationsContainerWithConstants<A, C>> f161934c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractBinaryClassAnnotationAndConstantLoader(@NotNull StorageManager storageManager, @NotNull KotlinClassFinder kotlinClassFinder) {
        super(kotlinClassFinder);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        this.f161934c = storageManager.mo129363i(new C20725a(this));
    }

    /* renamed from: G */
    public static final Object m126261G(AnnotationsContainerWithConstants loadConstantFromProperty, MemberSignature it) {
        Intrinsics.checkNotNullParameter(loadConstantFromProperty, "$this$loadConstantFromProperty");
        Intrinsics.checkNotNullParameter(it, "it");
        return loadConstantFromProperty.m126306b().get(it);
    }

    /* renamed from: K */
    public static final Object m126262K(AnnotationsContainerWithConstants loadConstantFromProperty, MemberSignature it) {
        Intrinsics.checkNotNullParameter(loadConstantFromProperty, "$this$loadConstantFromProperty");
        Intrinsics.checkNotNullParameter(it, "it");
        return loadConstantFromProperty.m126307c().get(it);
    }

    /* renamed from: L */
    public static final AnnotationsContainerWithConstants m126263L(AbstractBinaryClassAnnotationAndConstantLoader abstractBinaryClassAnnotationAndConstantLoader, KotlinJvmBinaryClass kotlinClass) {
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        return abstractBinaryClassAnnotationAndConstantLoader.m126266H(kotlinClass);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader
    @NotNull
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public AnnotationsContainerWithConstants<A, C> mo126272q(@NotNull KotlinJvmBinaryClass binaryClass) {
        Intrinsics.checkNotNullParameter(binaryClass, "binaryClass");
        return this.f161934c.invoke(binaryClass);
    }

    /* renamed from: F */
    public final boolean m126265F(@NotNull ClassId annotationClassId, @NotNull Map<Name, ? extends ConstantValue<?>> arguments) {
        Intrinsics.checkNotNullParameter(annotationClassId, "annotationClassId");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (!Intrinsics.m123810e(annotationClassId, SpecialJvmAnnotations.f160646a.m124472a())) {
            return false;
        }
        ConstantValue<?> constantValue = arguments.get(Name.m127885m("value"));
        KClassValue kClassValue = constantValue instanceof KClassValue ? (KClassValue) constantValue : null;
        if (kClassValue == null) {
            return false;
        }
        KClassValue.Value valueMo128819b = kClassValue.mo128819b();
        KClassValue.Value.NormalClass normalClass = valueMo128819b instanceof KClassValue.Value.NormalClass ? (KClassValue.Value.NormalClass) valueMo128819b : null;
        if (normalClass == null) {
            return false;
        }
        return m126297w(normalClass.m128854b());
    }

    /* renamed from: H */
    public final AnnotationsContainerWithConstants<A, C> m126266H(final KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        final HashMap map = new HashMap();
        final HashMap map2 = new HashMap();
        final HashMap map3 = new HashMap();
        kotlinJvmBinaryClass.mo125321c(new KotlinJvmBinaryClass.MemberVisitor(this) { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader$loadAnnotationsAndInitializers$1

            /* renamed from: a */
            public final /* synthetic */ AbstractBinaryClassAnnotationAndConstantLoader<A, C> f161935a;

            /* compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
            /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader$loadAnnotationsAndInitializers$1$AnnotationVisitorForMethod */
            public final class AnnotationVisitorForMethod extends MemberAnnotationVisitor implements KotlinJvmBinaryClass.MethodAnnotationVisitor {

                /* renamed from: d */
                public final /* synthetic */ C41195x2cf49cf1 f161940d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnnotationVisitorForMethod(C41195x2cf49cf1 c41195x2cf49cf1, MemberSignature signature) {
                    super(c41195x2cf49cf1, signature);
                    Intrinsics.checkNotNullParameter(signature, "signature");
                    this.f161940d = c41195x2cf49cf1;
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.MethodAnnotationVisitor
                /* renamed from: b */
                public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo126275b(int i14, ClassId classId, SourceElement source) {
                    Intrinsics.checkNotNullParameter(classId, "classId");
                    Intrinsics.checkNotNullParameter(source, "source");
                    MemberSignature memberSignatureM126414e = MemberSignature.f162027b.m126414e(m126276d(), i14);
                    Collection arrayList = (List) map.get(memberSignatureM126414e);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map.put(memberSignatureM126414e, arrayList);
                    }
                    return this.f161940d.f161935a.m126299y(classId, source, arrayList);
                }
            }

            /* compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
            /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader$loadAnnotationsAndInitializers$1$MemberAnnotationVisitor */
            public class MemberAnnotationVisitor implements KotlinJvmBinaryClass.AnnotationVisitor {

                /* renamed from: a */
                public final MemberSignature f161941a;

                /* renamed from: b */
                public final ArrayList<A> f161942b;

                /* renamed from: c */
                public final /* synthetic */ C41195x2cf49cf1 f161943c;

                public MemberAnnotationVisitor(C41195x2cf49cf1 c41195x2cf49cf1, MemberSignature signature) {
                    Intrinsics.checkNotNullParameter(signature, "signature");
                    this.f161943c = c41195x2cf49cf1;
                    this.f161941a = signature;
                    this.f161942b = new ArrayList<>();
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
                /* renamed from: a */
                public void mo124475a() {
                    if (this.f161942b.isEmpty()) {
                        return;
                    }
                    map.put(this.f161941a, this.f161942b);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
                /* renamed from: c */
                public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo124476c(ClassId classId, SourceElement source) {
                    Intrinsics.checkNotNullParameter(classId, "classId");
                    Intrinsics.checkNotNullParameter(source, "source");
                    return this.f161943c.f161935a.m126299y(classId, source, this.f161942b);
                }

                /* renamed from: d */
                public final MemberSignature m126276d() {
                    return this.f161941a;
                }
            }

            {
                this.f161935a = this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.MemberVisitor
            /* renamed from: a */
            public KotlinJvmBinaryClass.MethodAnnotationVisitor mo126273a(Name name, String desc) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(desc, "desc");
                MemberSignature.Companion companion = MemberSignature.f162027b;
                String strM127888b = name.m127888b();
                Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
                return new AnnotationVisitorForMethod(this, companion.m126413d(strM127888b, desc));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.MemberVisitor
            /* renamed from: b */
            public KotlinJvmBinaryClass.AnnotationVisitor mo126274b(Name name, String desc, Object obj) {
                Object objMo126267I;
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(desc, "desc");
                MemberSignature.Companion companion = MemberSignature.f162027b;
                String strM127888b = name.m127888b();
                Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
                MemberSignature memberSignatureM126410a = companion.m126410a(strM127888b, desc);
                if (obj != null && (objMo126267I = this.f161935a.mo126267I(desc, obj)) != null) {
                    map2.put(memberSignatureM126410a, objMo126267I);
                }
                return new MemberAnnotationVisitor(this, memberSignatureM126410a);
            }
        }, m126293r(kotlinJvmBinaryClass));
        return new AnnotationsContainerWithConstants<>(map, map2, map3);
    }

    /* renamed from: I */
    public abstract C mo126267I(@NotNull String str, @NotNull Object obj);

    /* renamed from: J */
    public final C m126268J(ProtoContainer protoContainer, ProtoBuf.Property property, AnnotatedCallableKind annotatedCallableKind, KotlinType kotlinType, Function2<? super AnnotationsContainerWithConstants<? extends A, ? extends C>, ? super MemberSignature, ? extends C> function2) {
        C cInvoke;
        KotlinJvmBinaryClass kotlinJvmBinaryClassM126292p = m126292p(protoContainer, AbstractBinaryClassAnnotationLoader.f161944b.m126302a(protoContainer, true, true, Flags.f162674B.mo127597d(property.m127113W()), JvmProtoBufUtil.m127824f(property), m126296v(), mo126295u()));
        if (kotlinJvmBinaryClassM126292p == null) {
            return null;
        }
        MemberSignature memberSignatureM126294s = m126294s(property, protoContainer.m129144b(), protoContainer.m129146d(), annotatedCallableKind, kotlinJvmBinaryClassM126292p.mo125322d().m126455d().m127591d(DeserializedDescriptorResolver.f161985b.m126358a()));
        if (memberSignatureM126294s == null || (cInvoke = function2.invoke(this.f161934c.invoke(kotlinJvmBinaryClassM126292p), memberSignatureM126294s)) == null) {
            return null;
        }
        return UnsignedTypes.m124633d(kotlinType) ? mo126269M(cInvoke) : cInvoke;
    }

    /* renamed from: M */
    public abstract C mo126269M(@NotNull C c14);

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader
    /* renamed from: e */
    public C mo126270e(@NotNull ProtoContainer container, @NotNull ProtoBuf.Property proto, @NotNull KotlinType expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        return m126268J(container, proto, AnnotatedCallableKind.PROPERTY, expectedType, C20727c.f71487d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader
    /* renamed from: j */
    public C mo126271j(@NotNull ProtoContainer container, @NotNull ProtoBuf.Property proto, @NotNull KotlinType expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        return m126268J(container, proto, AnnotatedCallableKind.PROPERTY_GETTER, expectedType, C20726b.f71486d);
    }
}
