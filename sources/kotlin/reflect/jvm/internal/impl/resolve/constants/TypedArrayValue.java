package kotlin.reflect.jvm.internal.impl.resolve.constants;

import iv3.C35668d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* compiled from: constantValues.kt */
/* loaded from: classes11.dex */
public final class TypedArrayValue extends ArrayValue {

    /* renamed from: c */
    @NotNull
    public final KotlinType f163345c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypedArrayValue(@NotNull List<? extends ConstantValue<?>> value, @NotNull KotlinType type) {
        super(value, new C35668d(type));
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f163345c = type;
    }

    /* renamed from: c */
    public static final KotlinType m128861c(KotlinType kotlinType, ModuleDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return kotlinType;
    }

    @NotNull
    /* renamed from: e */
    public final KotlinType m128863e() {
        return this.f163345c;
    }
}
