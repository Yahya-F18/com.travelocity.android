package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public abstract class DeclarationDescriptorNonRootImpl extends DeclarationDescriptorImpl implements DeclarationDescriptorNonRoot {

    /* renamed from: f */
    @NotNull
    public final DeclarationDescriptor f161198f;

    /* renamed from: g */
    @NotNull
    public final SourceElement f161199g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeclarationDescriptorNonRootImpl(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull Annotations annotations, @NotNull Name name, @NotNull SourceElement sourceElement) {
        super(annotations, name);
        if (declarationDescriptor == null) {
            m125082r0(0);
        }
        if (annotations == null) {
            m125082r0(1);
        }
        if (name == null) {
            m125082r0(2);
        }
        if (sourceElement == null) {
            m125082r0(3);
        }
        this.f161198f = declarationDescriptor;
        this.f161199g = sourceElement;
    }

    /* renamed from: r0 */
    private static /* synthetic */ void m125082r0(int i14) {
        String str = (i14 == 4 || i14 == 5 || i14 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i14 == 4 || i14 == 5 || i14 == 6) ? 2 : 3];
        switch (i14) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i14 == 4) {
            objArr[1] = "getOriginal";
        } else if (i14 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i14 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i14 != 4 && i14 != 5 && i14 != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i14 != 4 && i14 != 5 && i14 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: H0, reason: merged with bridge method [inline-methods] */
    public DeclarationDescriptorWithSource mo124810a() {
        DeclarationDescriptorWithSource declarationDescriptorWithSource = (DeclarationDescriptorWithSource) super.mo124810a();
        if (declarationDescriptorWithSource == null) {
            m125082r0(4);
        }
        return declarationDescriptorWithSource;
    }

    @NotNull
    /* renamed from: b */
    public DeclarationDescriptor mo124658b() {
        DeclarationDescriptor declarationDescriptor = this.f161198f;
        if (declarationDescriptor == null) {
            m125082r0(5);
        }
        return declarationDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    @NotNull
    /* renamed from: i */
    public SourceElement mo124660i() {
        SourceElement sourceElement = this.f161199g;
        if (sourceElement == null) {
            m125082r0(6);
        }
        return sourceElement;
    }
}
