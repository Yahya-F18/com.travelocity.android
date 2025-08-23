package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* compiled from: constantValues.kt */
/* loaded from: classes11.dex */
public abstract class ConstantValue<T> {

    /* renamed from: a */
    public final T f163322a;

    public ConstantValue(T t14) {
        this.f163322a = t14;
    }

    @NotNull
    /* renamed from: a */
    public abstract KotlinType mo128809a(@NotNull ModuleDescriptor moduleDescriptor);

    /* renamed from: b */
    public T mo128819b() {
        return this.f163322a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        T tMo128819b = mo128819b();
        ConstantValue constantValue = obj instanceof ConstantValue ? (ConstantValue) obj : null;
        return Intrinsics.m123810e(tMo128819b, constantValue != null ? constantValue.mo128819b() : null);
    }

    public int hashCode() {
        T tMo128819b = mo128819b();
        if (tMo128819b != null) {
            return tMo128819b.hashCode();
        }
        return 0;
    }

    @NotNull
    public String toString() {
        return String.valueOf(mo128819b());
    }
}
