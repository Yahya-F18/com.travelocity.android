package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* compiled from: ModuleDescriptor.kt */
/* loaded from: classes11.dex */
public interface ModuleDescriptor extends DeclarationDescriptor {

    /* compiled from: ModuleDescriptor.kt */
    public static final class DefaultImpls {
        /* renamed from: a */
        public static <R, D> R m124919a(@NotNull ModuleDescriptor moduleDescriptor, @NotNull DeclarationDescriptorVisitor<R, D> visitor, D d14) {
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            return visitor.mo124843m(moduleDescriptor, d14);
        }

        /* renamed from: b */
        public static DeclarationDescriptor m124920b(@NotNull ModuleDescriptor moduleDescriptor) {
            return null;
        }
    }

    /* renamed from: C */
    boolean mo124913C(@NotNull ModuleDescriptor moduleDescriptor);

    @NotNull
    /* renamed from: O */
    PackageViewDescriptor mo124914O(@NotNull FqName fqName);

    @NotNull
    /* renamed from: R */
    List<ModuleDescriptor> mo124915R();

    /* renamed from: V */
    <T> T mo124916V(@NotNull ModuleCapability<T> moduleCapability);

    @NotNull
    /* renamed from: q */
    KotlinBuiltIns mo124917q();

    @NotNull
    /* renamed from: r */
    Collection<FqName> mo124918r(@NotNull FqName fqName, @NotNull Function1<? super Name, Boolean> function1);
}
