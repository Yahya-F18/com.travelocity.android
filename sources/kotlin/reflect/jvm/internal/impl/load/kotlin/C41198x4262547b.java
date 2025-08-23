package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.BinaryClassAnnotationAndConstantLoaderImpl;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;

/* compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.BinaryClassAnnotationAndConstantLoaderImpl$AbstractAnnotationArgumentVisitor$visitArray$1 */
/* loaded from: classes11.dex */
public final class C41198x4262547b implements KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor {

    /* renamed from: a */
    public final ArrayList<ConstantValue<?>> f161967a = new ArrayList<>();

    /* renamed from: b */
    public final /* synthetic */ BinaryClassAnnotationAndConstantLoaderImpl f161968b;

    /* renamed from: c */
    public final /* synthetic */ Name f161969c;

    /* renamed from: d */
    public final /* synthetic */ BinaryClassAnnotationAndConstantLoaderImpl.AbstractAnnotationArgumentVisitor f161970d;

    public C41198x4262547b(BinaryClassAnnotationAndConstantLoaderImpl binaryClassAnnotationAndConstantLoaderImpl, Name name, BinaryClassAnnotationAndConstantLoaderImpl.AbstractAnnotationArgumentVisitor abstractAnnotationArgumentVisitor) {
        this.f161968b = binaryClassAnnotationAndConstantLoaderImpl;
        this.f161969c = name;
        this.f161970d = abstractAnnotationArgumentVisitor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
    /* renamed from: a */
    public void mo126324a() {
        this.f161970d.mo126320g(this.f161969c, this.f161967a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
    /* renamed from: b */
    public void mo126325b(Object obj) {
        this.f161967a.add(this.f161968b.m126309O(this.f161969c, obj));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
    /* renamed from: c */
    public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo126326c(ClassId classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        final ArrayList arrayList = new ArrayList();
        BinaryClassAnnotationAndConstantLoaderImpl binaryClassAnnotationAndConstantLoaderImpl = this.f161968b;
        SourceElement NO_SOURCE = SourceElement.f161032a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        final KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorMo126298x = binaryClassAnnotationAndConstantLoaderImpl.mo126298x(classId, NO_SOURCE, arrayList);
        Intrinsics.m123812g(annotationArgumentVisitorMo126298x);
        return new KotlinJvmBinaryClass.AnnotationArgumentVisitor(this, arrayList) { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.BinaryClassAnnotationAndConstantLoaderImpl$AbstractAnnotationArgumentVisitor$visitArray$1$visitAnnotation$1

            /* renamed from: a */
            public final /* synthetic */ KotlinJvmBinaryClass.AnnotationArgumentVisitor f161971a;

            /* renamed from: c */
            public final /* synthetic */ C41198x4262547b f161973c;

            /* renamed from: d */
            public final /* synthetic */ ArrayList<AnnotationDescriptor> f161974d;

            {
                this.f161973c = this;
                this.f161974d = arrayList;
                this.f161971a = this.f161972b;
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
            /* renamed from: a */
            public void mo126322a() {
                this.f161972b.mo126322a();
                this.f161973c.f161967a.add(new AnnotationValue((AnnotationDescriptor) CollectionsKt.m123324a1(this.f161974d)));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
            /* renamed from: b */
            public void mo126315b(Name name, ClassId enumClassId, Name enumEntryName) {
                Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
                Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
                this.f161971a.mo126315b(name, enumClassId, enumEntryName);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
            /* renamed from: c */
            public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo126316c(Name name, ClassId classId2) {
                Intrinsics.checkNotNullParameter(classId2, "classId");
                return this.f161971a.mo126316c(name, classId2);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
            /* renamed from: d */
            public void mo126317d(Name name, ClassLiteralValue value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.f161971a.mo126317d(name, value);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
            /* renamed from: e */
            public void mo126318e(Name name, Object obj) {
                this.f161971a.mo126318e(name, obj);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
            /* renamed from: f */
            public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor mo126319f(Name name) {
                return this.f161971a.mo126319f(name);
            }
        };
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
    /* renamed from: d */
    public void mo126327d(ClassId enumClassId, Name enumEntryName) {
        Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
        Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
        this.f161967a.add(new EnumValue(enumClassId, enumEntryName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
    /* renamed from: e */
    public void mo126328e(ClassLiteralValue value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f161967a.add(new KClassValue(value));
    }
}
