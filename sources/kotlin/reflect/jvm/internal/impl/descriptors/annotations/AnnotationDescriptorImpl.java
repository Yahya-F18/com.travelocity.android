package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class AnnotationDescriptorImpl implements AnnotationDescriptor {

    /* renamed from: a */
    public final KotlinType f161050a;

    /* renamed from: b */
    public final Map<Name, ConstantValue<?>> f161051b;

    /* renamed from: c */
    public final SourceElement f161052c;

    public AnnotationDescriptorImpl(@NotNull KotlinType kotlinType, @NotNull Map<Name, ConstantValue<?>> map, @NotNull SourceElement sourceElement) {
        if (kotlinType == null) {
            m125004c(0);
        }
        if (map == null) {
            m125004c(1);
        }
        if (sourceElement == null) {
            m125004c(2);
        }
        this.f161050a = kotlinType;
        this.f161051b = map;
        this.f161052c = sourceElement;
    }

    /* renamed from: c */
    public static /* synthetic */ void m125004c(int i14) {
        String str = (i14 == 3 || i14 == 4 || i14 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i14 == 3 || i14 == 4 || i14 == 5) ? 2 : 3];
        if (i14 == 1) {
            objArr[0] = "valueArguments";
        } else if (i14 == 2) {
            objArr[0] = "source";
        } else if (i14 == 3 || i14 == 4 || i14 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i14 == 3) {
            objArr[1] = "getType";
        } else if (i14 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i14 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i14 != 3 && i14 != 4 && i14 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i14 != 3 && i14 != 4 && i14 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    @NotNull
    /* renamed from: a */
    public Map<Name, ConstantValue<?>> mo30113a() {
        Map<Name, ConstantValue<?>> map = this.f161051b;
        if (map == null) {
            m125004c(4);
        }
        return map;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* renamed from: e */
    public FqName mo30115e() {
        return AnnotationDescriptor.DefaultImpls.m125003a(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    @NotNull
    public KotlinType getType() {
        KotlinType kotlinType = this.f161050a;
        if (kotlinType == null) {
            m125004c(3);
        }
        return kotlinType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    @NotNull
    /* renamed from: i */
    public SourceElement mo30116i() {
        SourceElement sourceElement = this.f161052c;
        if (sourceElement == null) {
            m125004c(5);
        }
        return sourceElement;
    }

    public String toString() {
        return DescriptorRenderer.f163159h.mo128290R(this, null);
    }
}
