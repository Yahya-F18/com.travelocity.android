package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public abstract class ClassDescriptorBase extends AbstractClassDescriptor {

    /* renamed from: i */
    public final DeclarationDescriptor f161186i;

    /* renamed from: j */
    public final SourceElement f161187j;

    /* renamed from: k */
    public final boolean f161188k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassDescriptorBase(@NotNull StorageManager storageManager, @NotNull DeclarationDescriptor declarationDescriptor, @NotNull Name name, @NotNull SourceElement sourceElement, boolean z14) {
        super(storageManager, name);
        if (storageManager == null) {
            m125077H0(0);
        }
        if (declarationDescriptor == null) {
            m125077H0(1);
        }
        if (name == null) {
            m125077H0(2);
        }
        if (sourceElement == null) {
            m125077H0(3);
        }
        this.f161186i = declarationDescriptor;
        this.f161187j = sourceElement;
        this.f161188k = z14;
    }

    /* renamed from: H0 */
    private static /* synthetic */ void m125077H0(int i14) {
        String str = (i14 == 4 || i14 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i14 == 4 || i14 == 5) ? 2 : 3];
        if (i14 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i14 == 2) {
            objArr[0] = "name";
        } else if (i14 == 3) {
            objArr[0] = "source";
        } else if (i14 == 4 || i14 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i14 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i14 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i14 != 4 && i14 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i14 != 4 && i14 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: b */
    public DeclarationDescriptor mo124658b() {
        DeclarationDescriptor declarationDescriptor = this.f161186i;
        if (declarationDescriptor == null) {
            m125077H0(4);
        }
        return declarationDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    @NotNull
    /* renamed from: i */
    public SourceElement mo124660i() {
        SourceElement sourceElement = this.f161187j;
        if (sourceElement == null) {
            m125077H0(5);
        }
        return sourceElement;
    }

    public boolean isExternal() {
        return this.f161188k;
    }
}
