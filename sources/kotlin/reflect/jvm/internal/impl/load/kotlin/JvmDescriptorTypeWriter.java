package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: typeSignatureMapping.kt */
/* loaded from: classes11.dex */
public class JvmDescriptorTypeWriter<T> {

    /* renamed from: a */
    @NotNull
    public final JvmTypeFactory<T> f161995a;

    /* renamed from: b */
    public int f161996b;

    /* renamed from: c */
    public T f161997c;

    /* renamed from: b */
    public void m126362b() {
        if (this.f161997c == null) {
            this.f161996b++;
        }
    }

    /* renamed from: c */
    public void m126363c(@NotNull T objectType) {
        Intrinsics.checkNotNullParameter(objectType, "objectType");
        m126364d(objectType);
    }

    /* renamed from: d */
    public final void m126364d(@NotNull T type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.f161997c == null) {
            if (this.f161996b > 0) {
                type = this.f161995a.mo126391a(C41405k.m130403F("[", this.f161996b) + this.f161995a.mo126395e(type));
            }
            this.f161997c = type;
        }
    }

    /* renamed from: e */
    public void m126365e(@NotNull Name name, @NotNull T type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        m126364d(type);
    }

    /* renamed from: a */
    public void m126361a() {
    }
}
