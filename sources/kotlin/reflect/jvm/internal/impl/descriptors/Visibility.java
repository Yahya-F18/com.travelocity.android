package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Visibility.kt */
/* loaded from: classes11.dex */
public abstract class Visibility {

    /* renamed from: a */
    @NotNull
    public final String f161047a;

    /* renamed from: b */
    public final boolean f161048b;

    public Visibility(@NotNull String name, boolean z14) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f161047a = name;
        this.f161048b = z14;
    }

    /* renamed from: a */
    public Integer mo124999a(@NotNull Visibility visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        return Visibilities.f161035a.m124996a(this, visibility);
    }

    @NotNull
    /* renamed from: b */
    public String mo124998b() {
        return this.f161047a;
    }

    /* renamed from: c */
    public final boolean m125000c() {
        return this.f161048b;
    }

    @NotNull
    public final String toString() {
        return mo124998b();
    }

    @NotNull
    /* renamed from: d */
    public Visibility mo125001d() {
        return this;
    }
}
