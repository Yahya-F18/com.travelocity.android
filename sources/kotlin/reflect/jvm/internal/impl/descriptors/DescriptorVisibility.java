package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import org.jetbrains.annotations.NotNull;

/* compiled from: DescriptorVisibility.kt */
/* loaded from: classes11.dex */
public abstract class DescriptorVisibility {
    /* renamed from: a */
    public final Integer m124873a(@NotNull DescriptorVisibility visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        return mo124844b().mo124999a(visibility.mo124844b());
    }

    @NotNull
    /* renamed from: b */
    public abstract Visibility mo124844b();

    @NotNull
    /* renamed from: c */
    public abstract String mo124845c();

    /* renamed from: d */
    public final boolean m124874d() {
        return mo124844b().m125000c();
    }

    /* renamed from: e */
    public abstract boolean mo124862e(ReceiverValue receiverValue, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptor declarationDescriptor, boolean z14);

    @NotNull
    /* renamed from: f */
    public abstract DescriptorVisibility mo124846f();

    @NotNull
    public final String toString() {
        return mo124844b().toString();
    }
}
