package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageFragmentProvider.kt */
/* loaded from: classes11.dex */
public interface PackageFragmentProvider {
    @Deprecated
    @NotNull
    /* renamed from: a */
    List<PackageFragmentDescriptor> mo124933a(@NotNull FqName fqName);

    @NotNull
    /* renamed from: r */
    Collection<FqName> mo124934r(@NotNull FqName fqName, @NotNull Function1<? super Name, Boolean> function1);
}
