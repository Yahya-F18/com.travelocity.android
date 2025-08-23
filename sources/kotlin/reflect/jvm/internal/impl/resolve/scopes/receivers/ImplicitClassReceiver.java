package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImplicitClassReceiver.kt */
/* loaded from: classes11.dex */
public class ImplicitClassReceiver implements ImplicitReceiver, ThisClassReceiver {

    /* renamed from: a */
    @NotNull
    public final ClassDescriptor f163449a;

    /* renamed from: b */
    @NotNull
    public final ImplicitClassReceiver f163450b;

    /* renamed from: c */
    @NotNull
    public final ClassDescriptor f163451c;

    public ImplicitClassReceiver(@NotNull ClassDescriptor classDescriptor, ImplicitClassReceiver implicitClassReceiver) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        this.f163449a = classDescriptor;
        this.f163450b = implicitClassReceiver == null ? this : implicitClassReceiver;
        this.f163451c = classDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public SimpleType getType() {
        SimpleType simpleTypeMo124825t = this.f163449a.mo124825t();
        Intrinsics.checkNotNullExpressionValue(simpleTypeMo124825t, "getDefaultType(...)");
        return simpleTypeMo124825t;
    }

    public boolean equals(Object obj) {
        ClassDescriptor classDescriptor = this.f163449a;
        ImplicitClassReceiver implicitClassReceiver = obj instanceof ImplicitClassReceiver ? (ImplicitClassReceiver) obj : null;
        return Intrinsics.m123810e(classDescriptor, implicitClassReceiver != null ? implicitClassReceiver.f163449a : null);
    }

    public int hashCode() {
        return this.f163449a.hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ThisClassReceiver
    @NotNull
    /* renamed from: m */
    public final ClassDescriptor mo129008m() {
        return this.f163449a;
    }

    @NotNull
    public String toString() {
        return "Class{" + getType() + '}';
    }
}
