package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class ClassTypeConstructorImpl extends AbstractClassTypeConstructor {

    /* renamed from: d */
    public final ClassDescriptor f163746d;

    /* renamed from: e */
    public final List<TypeParameterDescriptor> f163747e;

    /* renamed from: f */
    public final Collection<KotlinType> f163748f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassTypeConstructorImpl(@NotNull ClassDescriptor classDescriptor, @NotNull List<? extends TypeParameterDescriptor> list, @NotNull Collection<KotlinType> collection, @NotNull StorageManager storageManager) {
        super(storageManager);
        if (classDescriptor == null) {
            m129480H(0);
        }
        if (list == null) {
            m129480H(1);
        }
        if (collection == null) {
            m129480H(2);
        }
        if (storageManager == null) {
            m129480H(3);
        }
        this.f163746d = classDescriptor;
        this.f163747e = Collections.unmodifiableList(new ArrayList(list));
        this.f163748f = Collections.unmodifiableCollection(collection);
    }

    /* renamed from: H */
    private static /* synthetic */ void m129480H(int i14) {
        String str = (i14 == 4 || i14 == 5 || i14 == 6 || i14 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i14 == 4 || i14 == 5 || i14 == 6 || i14 == 7) ? 2 : 3];
        switch (i14) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i14 == 4) {
            objArr[1] = "getParameters";
        } else if (i14 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i14 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i14 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i14 != 4 && i14 != 5 && i14 != 6 && i14 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i14 != 4 && i14 != 5 && i14 != 6 && i14 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor, kotlin.reflect.jvm.internal.impl.types.ClassifierBasedTypeConstructor, kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: I */
    public ClassDescriptor mo124677c() {
        ClassDescriptor classDescriptor = this.f163746d;
        if (classDescriptor == null) {
            m129480H(5);
        }
        return classDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* renamed from: d */
    public boolean mo124678d() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    public List<TypeParameterDescriptor> getParameters() {
        List<TypeParameterDescriptor> list = this.f163747e;
        if (list == null) {
            m129480H(4);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    @NotNull
    /* renamed from: r */
    public Collection<KotlinType> mo124679r() {
        Collection<KotlinType> collection = this.f163748f;
        if (collection == null) {
            m129480H(6);
        }
        return collection;
    }

    public String toString() {
        return DescriptorUtils.m128609m(this.f163746d).m127864b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    @NotNull
    /* renamed from: v */
    public SupertypeLoopChecker mo124680v() {
        SupertypeLoopChecker.EMPTY empty = SupertypeLoopChecker.EMPTY.f161034a;
        if (empty == null) {
            m129480H(7);
        }
        return empty;
    }
}
