package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.impl.types.TypeAttribute;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAttributes.kt */
/* loaded from: classes11.dex */
public abstract class TypeAttribute<T extends TypeAttribute<? extends T>> {
    @NotNull
    /* renamed from: a */
    public abstract T mo129472a(T t14);

    @NotNull
    /* renamed from: b */
    public abstract KClass<? extends T> mo129473b();

    /* renamed from: c */
    public abstract T mo129474c(T t14);
}
