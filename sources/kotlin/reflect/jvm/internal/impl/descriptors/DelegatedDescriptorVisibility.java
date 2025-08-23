package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DescriptorVisibility.kt */
/* loaded from: classes11.dex */
public abstract class DelegatedDescriptorVisibility extends DescriptorVisibility {

    /* renamed from: a */
    @NotNull
    public final Visibility f160980a;

    public DelegatedDescriptorVisibility(@NotNull Visibility delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f160980a = delegate;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
    @NotNull
    /* renamed from: b */
    public Visibility mo124844b() {
        return this.f160980a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
    @NotNull
    /* renamed from: c */
    public String mo124845c() {
        return mo124844b().mo124998b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
    @NotNull
    /* renamed from: f */
    public DescriptorVisibility mo124846f() {
        DescriptorVisibility descriptorVisibilityM124860j = DescriptorVisibilities.m124860j(mo124844b().mo125001d());
        Intrinsics.checkNotNullExpressionValue(descriptorVisibilityM124860j, "toDescriptorVisibility(...)");
        return descriptorVisibilityM124860j;
    }
}
