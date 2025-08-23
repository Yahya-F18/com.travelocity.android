package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.DefaultBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import qv3.C63249a;

/* compiled from: ErrorModuleDescriptor.kt */
/* loaded from: classes11.dex */
public final class ErrorModuleDescriptor implements ModuleDescriptor {

    /* renamed from: d */
    @NotNull
    public static final ErrorModuleDescriptor f163920d = new ErrorModuleDescriptor();

    /* renamed from: e */
    @NotNull
    public static final Name f163921e;

    /* renamed from: f */
    @NotNull
    public static final List<ModuleDescriptor> f163922f;

    /* renamed from: g */
    @NotNull
    public static final List<ModuleDescriptor> f163923g;

    /* renamed from: h */
    @NotNull
    public static final Set<ModuleDescriptor> f163924h;

    /* renamed from: i */
    @NotNull
    public static final Lazy f163925i;

    static {
        Name nameM127887r = Name.m127887r(ErrorEntity.f163912h.m129878b());
        Intrinsics.checkNotNullExpressionValue(nameM127887r, "special(...)");
        f163921e = nameM127887r;
        f163922f = C41063f.m123527n();
        f163923g = C41063f.m123527n();
        f163924h = C41081x.m123629e();
        f163925i = LazyKt__LazyJVMKt.m122956b(C63249a.f252248d);
    }

    private ErrorModuleDescriptor() {
    }

    /* renamed from: s0 */
    public static final DefaultBuiltIns m129881s0() {
        return DefaultBuiltIns.f160655h.m124487a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    /* renamed from: C */
    public boolean mo124913C(@NotNull ModuleDescriptor targetModule) {
        Intrinsics.checkNotNullParameter(targetModule, "targetModule");
        return false;
    }

    @NotNull
    /* renamed from: H0 */
    public Name m129882H0() {
        return f163921e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    @NotNull
    /* renamed from: O */
    public PackageViewDescriptor mo124914O(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    @NotNull
    /* renamed from: R */
    public List<ModuleDescriptor> mo124915R() {
        return f163923g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    /* renamed from: V */
    public <T> T mo124916V(@NotNull ModuleCapability<T> capability) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* renamed from: Y */
    public <R, D> R mo124833Y(@NotNull DeclarationDescriptorVisitor<R, D> visitor, D d14) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* renamed from: b */
    public DeclarationDescriptor mo124658b() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    @NotNull
    public Annotations getAnnotations() {
        return Annotations.f161070o0.m125012b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Named
    @NotNull
    public Name getName() {
        return m129882H0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    @NotNull
    /* renamed from: q */
    public KotlinBuiltIns mo124917q() {
        return (KotlinBuiltIns) f163925i.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    @NotNull
    /* renamed from: r */
    public Collection<FqName> mo124918r(@NotNull FqName fqName, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return C41063f.m123527n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a */
    public DeclarationDescriptor mo124810a() {
        return this;
    }
}
