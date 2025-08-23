package kotlin.reflect.jvm.internal.impl.load.java.components;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public interface JavaResolverCache {

    /* renamed from: a */
    public static final JavaResolverCache f161685a = new C41183a();

    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache$a */
    public static class C41183a implements JavaResolverCache {
        /* renamed from: f */
        public static /* synthetic */ void m125707f(int i14) {
            Object[] objArr = new Object[3];
            switch (i14) {
                case 1:
                    objArr[0] = "member";
                    break;
                case 2:
                case 4:
                case 6:
                case 8:
                    objArr[0] = "descriptor";
                    break;
                case 3:
                    objArr[0] = ModuleResponse.JSON_PROPERTY_ELEMENT;
                    break;
                case 5:
                    objArr[0] = "field";
                    break;
                case 7:
                    objArr[0] = "javaClass";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
            switch (i14) {
                case 1:
                case 2:
                    objArr[2] = "recordMethod";
                    break;
                case 3:
                case 4:
                    objArr[2] = "recordConstructor";
                    break;
                case 5:
                case 6:
                    objArr[2] = "recordField";
                    break;
                case 7:
                case 8:
                    objArr[2] = "recordClass";
                    break;
                default:
                    objArr[2] = "getClassResolvedFromSource";
                    break;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache
        /* renamed from: a */
        public void mo125702a(@NotNull JavaElement javaElement, @NotNull ConstructorDescriptor constructorDescriptor) {
            if (javaElement == null) {
                m125707f(3);
            }
            if (constructorDescriptor == null) {
                m125707f(4);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache
        /* renamed from: b */
        public void mo125703b(@NotNull JavaMember javaMember, @NotNull SimpleFunctionDescriptor simpleFunctionDescriptor) {
            if (javaMember == null) {
                m125707f(1);
            }
            if (simpleFunctionDescriptor == null) {
                m125707f(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache
        /* renamed from: c */
        public void mo125704c(@NotNull JavaClass javaClass, @NotNull ClassDescriptor classDescriptor) {
            if (javaClass == null) {
                m125707f(7);
            }
            if (classDescriptor == null) {
                m125707f(8);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache
        /* renamed from: d */
        public void mo125705d(@NotNull JavaField javaField, @NotNull PropertyDescriptor propertyDescriptor) {
            if (javaField == null) {
                m125707f(5);
            }
            if (propertyDescriptor == null) {
                m125707f(6);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache
        /* renamed from: e */
        public ClassDescriptor mo125706e(@NotNull FqName fqName) {
            if (fqName != null) {
                return null;
            }
            m125707f(0);
            return null;
        }
    }

    /* renamed from: a */
    void mo125702a(@NotNull JavaElement javaElement, @NotNull ConstructorDescriptor constructorDescriptor);

    /* renamed from: b */
    void mo125703b(@NotNull JavaMember javaMember, @NotNull SimpleFunctionDescriptor simpleFunctionDescriptor);

    /* renamed from: c */
    void mo125704c(@NotNull JavaClass javaClass, @NotNull ClassDescriptor classDescriptor);

    /* renamed from: d */
    void mo125705d(@NotNull JavaField javaField, @NotNull PropertyDescriptor propertyDescriptor);

    /* renamed from: e */
    ClassDescriptor mo125706e(@NotNull FqName fqName);
}
