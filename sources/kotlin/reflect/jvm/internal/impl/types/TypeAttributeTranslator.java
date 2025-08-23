package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAttributeTranslator.kt */
/* loaded from: classes11.dex */
public interface TypeAttributeTranslator {

    /* compiled from: TypeAttributeTranslator.kt */
    public static final class DefaultImpls {
        /* renamed from: a */
        public static /* synthetic */ TypeAttributes m129607a(TypeAttributeTranslator typeAttributeTranslator, Annotations annotations, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAttributes");
            }
            if ((i14 & 2) != 0) {
                typeConstructor = null;
            }
            if ((i14 & 4) != 0) {
                declarationDescriptor = null;
            }
            return typeAttributeTranslator.mo129483a(annotations, typeConstructor, declarationDescriptor);
        }
    }

    @NotNull
    /* renamed from: a */
    TypeAttributes mo129483a(@NotNull Annotations annotations, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor);
}
