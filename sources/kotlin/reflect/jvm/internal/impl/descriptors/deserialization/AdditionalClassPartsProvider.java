package kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import java.util.Collection;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdditionalClassPartsProvider.kt */
/* loaded from: classes11.dex */
public interface AdditionalClassPartsProvider {

    /* compiled from: AdditionalClassPartsProvider.kt */
    public static final class None implements AdditionalClassPartsProvider {

        /* renamed from: a */
        @NotNull
        public static final None f161152a = new None();

        private None() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
        @NotNull
        /* renamed from: b */
        public Collection<ClassConstructorDescriptor> mo124777b(@NotNull ClassDescriptor classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            return C41063f.m123527n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
        @NotNull
        /* renamed from: c */
        public Collection<KotlinType> mo124778c(@NotNull ClassDescriptor classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            return C41063f.m123527n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
        @NotNull
        /* renamed from: d */
        public Collection<SimpleFunctionDescriptor> mo124779d(@NotNull Name name, @NotNull ClassDescriptor classDescriptor) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            return C41063f.m123527n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
        @NotNull
        /* renamed from: e */
        public Collection<Name> mo124780e(@NotNull ClassDescriptor classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            return C41063f.m123527n();
        }
    }

    @NotNull
    /* renamed from: b */
    Collection<ClassConstructorDescriptor> mo124777b(@NotNull ClassDescriptor classDescriptor);

    @NotNull
    /* renamed from: c */
    Collection<KotlinType> mo124778c(@NotNull ClassDescriptor classDescriptor);

    @NotNull
    /* renamed from: d */
    Collection<SimpleFunctionDescriptor> mo124779d(@NotNull Name name, @NotNull ClassDescriptor classDescriptor);

    @NotNull
    /* renamed from: e */
    Collection<Name> mo124780e(@NotNull ClassDescriptor classDescriptor);
}
