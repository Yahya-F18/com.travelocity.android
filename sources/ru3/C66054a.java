package ru3;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* compiled from: typeParameterUtils.kt */
/* renamed from: ru3.a */
/* loaded from: classes11.dex */
public final class C66054a implements TypeParameterDescriptor {

    /* renamed from: d */
    @NotNull
    public final TypeParameterDescriptor f265281d;

    /* renamed from: e */
    @NotNull
    public final DeclarationDescriptor f265282e;

    /* renamed from: f */
    public final int f265283f;

    public C66054a(@NotNull TypeParameterDescriptor originalDescriptor, @NotNull DeclarationDescriptor declarationDescriptor, int i14) {
        Intrinsics.checkNotNullParameter(originalDescriptor, "originalDescriptor");
        Intrinsics.checkNotNullParameter(declarationDescriptor, "declarationDescriptor");
        this.f265281d = originalDescriptor;
        this.f265282e = declarationDescriptor;
        this.f265283f = i14;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    /* renamed from: F */
    public boolean mo124971F() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* renamed from: Y */
    public <R, D> R mo124833Y(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d14) {
        return (R) this.f265281d.mo124833Y(declarationDescriptorVisitor, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: b */
    public DeclarationDescriptor mo124658b() {
        return this.f265282e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    @NotNull
    /* renamed from: f0 */
    public StorageManager mo124972f0() {
        StorageManager storageManagerMo124972f0 = this.f265281d.mo124972f0();
        Intrinsics.checkNotNullExpressionValue(storageManagerMo124972f0, "getStorageManager(...)");
        return storageManagerMo124972f0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    @NotNull
    public Annotations getAnnotations() {
        return this.f265281d.getAnnotations();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    public int getIndex() {
        return this.f265283f + this.f265281d.getIndex();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Named
    @NotNull
    public Name getName() {
        Name name = this.f265281d.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    @NotNull
    public List<KotlinType> getUpperBounds() {
        List<KotlinType> upperBounds = this.f265281d.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        return upperBounds;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    @NotNull
    /* renamed from: i */
    public SourceElement mo124660i() {
        SourceElement sourceElementMo124660i = this.f265281d.mo124660i();
        Intrinsics.checkNotNullExpressionValue(sourceElementMo124660i, "getSource(...)");
        return sourceElementMo124660i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    @NotNull
    /* renamed from: k */
    public Variance mo124973k() {
        Variance varianceMo124973k = this.f265281d.mo124973k();
        Intrinsics.checkNotNullExpressionValue(varianceMo124973k, "getVariance(...)");
        return varianceMo124973k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    @NotNull
    /* renamed from: o */
    public TypeConstructor mo124665o() {
        TypeConstructor typeConstructorMo124665o = this.f265281d.mo124665o();
        Intrinsics.checkNotNullExpressionValue(typeConstructorMo124665o, "getTypeConstructor(...)");
        return typeConstructorMo124665o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    @NotNull
    /* renamed from: t */
    public SimpleType mo124825t() {
        SimpleType simpleTypeMo124825t = this.f265281d.mo124825t();
        Intrinsics.checkNotNullExpressionValue(simpleTypeMo124825t, "getDefaultType(...)");
        return simpleTypeMo124825t;
    }

    @NotNull
    public String toString() {
        return this.f265281d + "[inner-copy]";
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    /* renamed from: x */
    public boolean mo124974x() {
        return this.f265281d.mo124974x();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a */
    public TypeParameterDescriptor mo124810a() {
        TypeParameterDescriptor typeParameterDescriptorMo124810a = this.f265281d.mo124810a();
        Intrinsics.checkNotNullExpressionValue(typeParameterDescriptorMo124810a, "getOriginal(...)");
        return typeParameterDescriptorMo124810a;
    }
}
