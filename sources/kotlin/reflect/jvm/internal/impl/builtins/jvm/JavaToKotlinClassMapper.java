package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.Collection;
import kotlin.collections.C41063f;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaToKotlinClassMapper.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JavaToKotlinClassMapper {

    /* renamed from: a */
    @NotNull
    public static final JavaToKotlinClassMapper f160914a = new JavaToKotlinClassMapper();

    private JavaToKotlinClassMapper() {
    }

    /* renamed from: f */
    public static /* synthetic */ ClassDescriptor m124725f(JavaToKotlinClassMapper javaToKotlinClassMapper, FqName fqName, KotlinBuiltIns kotlinBuiltIns, Integer num, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            num = null;
        }
        return javaToKotlinClassMapper.m124730e(fqName, kotlinBuiltIns, num);
    }

    @NotNull
    /* renamed from: a */
    public final ClassDescriptor m124726a(@NotNull ClassDescriptor mutable) {
        Intrinsics.checkNotNullParameter(mutable, "mutable");
        FqName fqNameM124719o = JavaToKotlinClassMap.f160894a.m124719o(DescriptorUtils.m128609m(mutable));
        if (fqNameM124719o != null) {
            ClassDescriptor classDescriptorM124580o = DescriptorUtilsKt.m128883m(mutable).m124580o(fqNameM124719o);
            Intrinsics.checkNotNullExpressionValue(classDescriptorM124580o, "getBuiltInClassByFqName(...)");
            return classDescriptorM124580o;
        }
        throw new IllegalArgumentException("Given class " + mutable + " is not a mutable collection");
    }

    @NotNull
    /* renamed from: b */
    public final ClassDescriptor m124727b(@NotNull ClassDescriptor readOnly) {
        Intrinsics.checkNotNullParameter(readOnly, "readOnly");
        FqName fqNameM124720p = JavaToKotlinClassMap.f160894a.m124720p(DescriptorUtils.m128609m(readOnly));
        if (fqNameM124720p != null) {
            ClassDescriptor classDescriptorM124580o = DescriptorUtilsKt.m128883m(readOnly).m124580o(fqNameM124720p);
            Intrinsics.checkNotNullExpressionValue(classDescriptorM124580o, "getBuiltInClassByFqName(...)");
            return classDescriptorM124580o;
        }
        throw new IllegalArgumentException("Given class " + readOnly + " is not a read-only collection");
    }

    /* renamed from: c */
    public final boolean m124728c(@NotNull ClassDescriptor mutable) {
        Intrinsics.checkNotNullParameter(mutable, "mutable");
        return JavaToKotlinClassMap.f160894a.m124715k(DescriptorUtils.m128609m(mutable));
    }

    /* renamed from: d */
    public final boolean m124729d(@NotNull ClassDescriptor readOnly) {
        Intrinsics.checkNotNullParameter(readOnly, "readOnly");
        return JavaToKotlinClassMap.f160894a.m124716l(DescriptorUtils.m128609m(readOnly));
    }

    /* renamed from: e */
    public final ClassDescriptor m124730e(@NotNull FqName fqName, @NotNull KotlinBuiltIns builtIns, Integer num) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        ClassId classIdM124717m = (num == null || !Intrinsics.m123810e(fqName, JavaToKotlinClassMap.f160894a.m124712h())) ? JavaToKotlinClassMap.f160894a.m124717m(fqName) : StandardNames.m124614a(num.intValue());
        if (classIdM124717m != null) {
            return builtIns.m124580o(classIdM124717m.m127839a());
        }
        return null;
    }

    @NotNull
    /* renamed from: g */
    public final Collection<ClassDescriptor> m124731g(@NotNull FqName fqName, @NotNull KotlinBuiltIns builtIns) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        ClassDescriptor classDescriptorM124725f = m124725f(this, fqName, builtIns, null, 4, null);
        if (classDescriptorM124725f == null) {
            return C41081x.m123629e();
        }
        FqName fqNameM124720p = JavaToKotlinClassMap.f160894a.m124720p(DescriptorUtilsKt.m128886p(classDescriptorM124725f));
        return fqNameM124720p == null ? C41080w.m123628d(classDescriptorM124725f) : C41063f.m123530q(classDescriptorM124725f, builtIns.m124580o(fqNameM124720p));
    }
}
