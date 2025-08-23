package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ModuleCapability.kt */
/* loaded from: classes11.dex */
public final class ModuleCapability<T> {

    /* renamed from: a */
    @NotNull
    public final String f161010a;

    public ModuleCapability(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f161010a = name;
    }

    @NotNull
    public String toString() {
        return this.f161010a;
    }
}
