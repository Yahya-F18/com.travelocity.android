package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageViewDescriptor.kt */
/* loaded from: classes11.dex */
public interface PackageViewDescriptor extends DeclarationDescriptor {
    @NotNull
    /* renamed from: F0 */
    ModuleDescriptor mo124944F0();

    @NotNull
    /* renamed from: N */
    List<PackageFragmentDescriptor> mo124945N();

    @NotNull
    /* renamed from: e */
    FqName mo124946e();

    boolean isEmpty();

    @NotNull
    /* renamed from: s */
    MemberScope mo124947s();
}
