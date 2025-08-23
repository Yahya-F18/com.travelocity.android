package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import uu3.C76494a;

/* compiled from: ReflectKotlinClass.kt */
/* loaded from: classes11.dex */
public final class ReflectKotlinClass implements KotlinJvmBinaryClass {

    /* renamed from: c */
    @NotNull
    public static final Factory f161395c = new Factory(null);

    /* renamed from: a */
    @NotNull
    public final Class<?> f161396a;

    /* renamed from: b */
    @NotNull
    public final KotlinClassHeader f161397b;

    /* compiled from: ReflectKotlinClass.kt */
    public static final class Factory {
        public /* synthetic */ Factory(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final ReflectKotlinClass m125325a(@NotNull Class<?> klass) {
            Intrinsics.checkNotNullParameter(klass, "klass");
            ReadKotlinClassHeaderAnnotationVisitor readKotlinClassHeaderAnnotationVisitor = new ReadKotlinClassHeaderAnnotationVisitor();
            C76494a.f310272a.m239667b(klass, readKotlinClassHeaderAnnotationVisitor);
            KotlinClassHeader kotlinClassHeaderM126476n = readKotlinClassHeaderAnnotationVisitor.m126476n();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (kotlinClassHeaderM126476n == null) {
                return null;
            }
            return new ReflectKotlinClass(klass, kotlinClassHeaderM126476n, defaultConstructorMarker);
        }

        private Factory() {
        }
    }

    public /* synthetic */ ReflectKotlinClass(Class cls, KotlinClassHeader kotlinClassHeader, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, kotlinClassHeader);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass
    @NotNull
    /* renamed from: a */
    public ClassId mo125319a() {
        return ReflectClassUtilKt.m125366e(this.f161396a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass
    @NotNull
    /* renamed from: b */
    public String mo125320b() {
        StringBuilder sb4 = new StringBuilder();
        String name = this.f161396a.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb4.append(C41405k.m130406I(name, '.', '/', false, 4, null));
        sb4.append(".class");
        return sb4.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass
    /* renamed from: c */
    public void mo125321c(@NotNull KotlinJvmBinaryClass.MemberVisitor visitor, byte[] bArr) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        C76494a.f310272a.m239674i(this.f161396a, visitor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass
    @NotNull
    /* renamed from: d */
    public KotlinClassHeader mo125322d() {
        return this.f161397b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass
    /* renamed from: e */
    public void mo125323e(@NotNull KotlinJvmBinaryClass.AnnotationVisitor visitor, byte[] bArr) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        C76494a.f310272a.m239667b(this.f161396a, visitor);
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectKotlinClass) && Intrinsics.m123810e(this.f161396a, ((ReflectKotlinClass) obj).f161396a);
    }

    @NotNull
    /* renamed from: f */
    public final Class<?> m125324f() {
        return this.f161396a;
    }

    public int hashCode() {
        return this.f161396a.hashCode();
    }

    @NotNull
    public String toString() {
        return ReflectKotlinClass.class.getName() + ": " + this.f161396a;
    }

    public ReflectKotlinClass(Class<?> cls, KotlinClassHeader kotlinClassHeader) {
        this.f161396a = cls;
        this.f161397b = kotlinClassHeader;
    }
}
