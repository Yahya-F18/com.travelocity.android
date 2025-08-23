package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public interface ErrorReporter {

    /* renamed from: a */
    public static final ErrorReporter f163538a = new C41290a();

    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter$a */
    public static class C41290a implements ErrorReporter {
        /* renamed from: c */
        public static /* synthetic */ void m129109c(int i14) {
            Object[] objArr = new Object[3];
            if (i14 != 1) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "unresolvedSuperClasses";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
            if (i14 != 2) {
                objArr[2] = "reportIncompleteHierarchy";
            } else {
                objArr[2] = "reportCannotInferVisibility";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter
        /* renamed from: a */
        public void mo125333a(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
            if (callableMemberDescriptor == null) {
                m129109c(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter
        /* renamed from: b */
        public void mo125334b(@NotNull ClassDescriptor classDescriptor, @NotNull List<String> list) {
            if (classDescriptor == null) {
                m129109c(0);
            }
            if (list == null) {
                m129109c(1);
            }
        }
    }

    /* renamed from: a */
    void mo125333a(@NotNull CallableMemberDescriptor callableMemberDescriptor);

    /* renamed from: b */
    void mo125334b(@NotNull ClassDescriptor classDescriptor, @NotNull List<String> list);
}
