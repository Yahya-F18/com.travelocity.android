package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResolutionScope.kt */
/* loaded from: classes11.dex */
public interface ResolutionScope {

    /* compiled from: ResolutionScope.kt */
    @SourceDebugExtension
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ Collection m128978a(ResolutionScope resolutionScope, DescriptorKindFilter descriptorKindFilter, Function1 function1, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContributedDescriptors");
            }
            if ((i14 & 1) != 0) {
                descriptorKindFilter = DescriptorKindFilter.f163402o;
            }
            if ((i14 & 2) != 0) {
                function1 = MemberScope.f163425a.m128976c();
            }
            return resolutionScope.mo125098g(descriptorKindFilter, function1);
        }
    }

    /* renamed from: f */
    ClassifierDescriptor mo125812f(@NotNull Name name, @NotNull LookupLocation lookupLocation);

    @NotNull
    /* renamed from: g */
    Collection<DeclarationDescriptor> mo125098g(@NotNull DescriptorKindFilter descriptorKindFilter, @NotNull Function1<? super Name, Boolean> function1);
}
