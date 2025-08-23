package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public interface SignaturePropagator {

    /* renamed from: a */
    public static final SignaturePropagator f161690a = new C41184a();

    public static class PropagatedSignature {

        /* renamed from: a */
        public final KotlinType f161691a;

        /* renamed from: b */
        public final KotlinType f161692b;

        /* renamed from: c */
        public final List<ValueParameterDescriptor> f161693c;

        /* renamed from: d */
        public final List<TypeParameterDescriptor> f161694d;

        /* renamed from: e */
        public final List<String> f161695e;

        /* renamed from: f */
        public final boolean f161696f;

        public PropagatedSignature(@NotNull KotlinType kotlinType, KotlinType kotlinType2, @NotNull List<ValueParameterDescriptor> list, @NotNull List<TypeParameterDescriptor> list2, @NotNull List<String> list3, boolean z14) {
            if (kotlinType == null) {
                m125714a(0);
            }
            if (list == null) {
                m125714a(1);
            }
            if (list2 == null) {
                m125714a(2);
            }
            if (list3 == null) {
                m125714a(3);
            }
            this.f161691a = kotlinType;
            this.f161692b = kotlinType2;
            this.f161693c = list;
            this.f161694d = list2;
            this.f161695e = list3;
            this.f161696f = z14;
        }

        /* renamed from: a */
        public static /* synthetic */ void m125714a(int i14) {
            String str = (i14 == 4 || i14 == 5 || i14 == 6 || i14 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i14 == 4 || i14 == 5 || i14 == 6 || i14 == 7) ? 2 : 3];
            switch (i14) {
                case 1:
                    objArr[0] = "valueParameters";
                    break;
                case 2:
                    objArr[0] = "typeParameters";
                    break;
                case 3:
                    objArr[0] = "signatureErrors";
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
                    break;
                default:
                    objArr[0] = "returnType";
                    break;
            }
            if (i14 == 4) {
                objArr[1] = "getReturnType";
            } else if (i14 == 5) {
                objArr[1] = "getValueParameters";
            } else if (i14 == 6) {
                objArr[1] = "getTypeParameters";
            } else if (i14 != 7) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
            } else {
                objArr[1] = "getErrors";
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

        @NotNull
        /* renamed from: b */
        public List<String> m125715b() {
            List<String> list = this.f161695e;
            if (list == null) {
                m125714a(7);
            }
            return list;
        }

        /* renamed from: c */
        public KotlinType m125716c() {
            return this.f161692b;
        }

        @NotNull
        /* renamed from: d */
        public KotlinType m125717d() {
            KotlinType kotlinType = this.f161691a;
            if (kotlinType == null) {
                m125714a(4);
            }
            return kotlinType;
        }

        @NotNull
        /* renamed from: e */
        public List<TypeParameterDescriptor> m125718e() {
            List<TypeParameterDescriptor> list = this.f161694d;
            if (list == null) {
                m125714a(6);
            }
            return list;
        }

        @NotNull
        /* renamed from: f */
        public List<ValueParameterDescriptor> m125719f() {
            List<ValueParameterDescriptor> list = this.f161693c;
            if (list == null) {
                m125714a(5);
            }
            return list;
        }

        /* renamed from: g */
        public boolean m125720g() {
            return this.f161696f;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator$a */
    public static class C41184a implements SignaturePropagator {
        /* renamed from: c */
        public static /* synthetic */ void m125721c(int i14) {
            Object[] objArr = new Object[3];
            switch (i14) {
                case 1:
                    objArr[0] = "owner";
                    break;
                case 2:
                    objArr[0] = "returnType";
                    break;
                case 3:
                    objArr[0] = "valueParameters";
                    break;
                case 4:
                    objArr[0] = "typeParameters";
                    break;
                case 5:
                    objArr[0] = "descriptor";
                    break;
                case 6:
                    objArr[0] = "signatureErrors";
                    break;
                default:
                    objArr[0] = "method";
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
            if (i14 == 5 || i14 == 6) {
                objArr[2] = "reportSignatureErrors";
            } else {
                objArr[2] = "resolvePropagatedSignature";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator
        @NotNull
        /* renamed from: a */
        public PropagatedSignature mo125712a(@NotNull JavaMethod javaMethod, @NotNull ClassDescriptor classDescriptor, @NotNull KotlinType kotlinType, KotlinType kotlinType2, @NotNull List<ValueParameterDescriptor> list, @NotNull List<TypeParameterDescriptor> list2) {
            if (javaMethod == null) {
                m125721c(0);
            }
            if (classDescriptor == null) {
                m125721c(1);
            }
            if (kotlinType == null) {
                m125721c(2);
            }
            if (list == null) {
                m125721c(3);
            }
            if (list2 == null) {
                m125721c(4);
            }
            return new PropagatedSignature(kotlinType, kotlinType2, list, list2, Collections.EMPTY_LIST, false);
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator
        /* renamed from: b */
        public void mo125713b(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull List<String> list) {
            if (callableMemberDescriptor == null) {
                m125721c(5);
            }
            if (list == null) {
                m125721c(6);
            }
            throw new UnsupportedOperationException("Should not be called");
        }
    }

    @NotNull
    /* renamed from: a */
    PropagatedSignature mo125712a(@NotNull JavaMethod javaMethod, @NotNull ClassDescriptor classDescriptor, @NotNull KotlinType kotlinType, KotlinType kotlinType2, @NotNull List<ValueParameterDescriptor> list, @NotNull List<TypeParameterDescriptor> list2);

    /* renamed from: b */
    void mo125713b(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull List<String> list);
}
