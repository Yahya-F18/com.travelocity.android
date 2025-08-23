package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

/* compiled from: ModuleAwareClassDescriptor.kt */
/* loaded from: classes11.dex */
public abstract class ModuleAwareClassDescriptor implements ClassDescriptor {

    /* renamed from: d */
    @NotNull
    public static final Companion f161286d = new Companion(null);

    /* compiled from: ModuleAwareClassDescriptor.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MemberScope m125182a(@NotNull ClassDescriptor classDescriptor, @NotNull TypeSubstitution typeSubstitution, @NotNull KotlinTypeRefiner kotlinTypeRefiner) {
            MemberScope memberScopeMo125030r0;
            Intrinsics.checkNotNullParameter(classDescriptor, "<this>");
            Intrinsics.checkNotNullParameter(typeSubstitution, "typeSubstitution");
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            ModuleAwareClassDescriptor moduleAwareClassDescriptor = classDescriptor instanceof ModuleAwareClassDescriptor ? (ModuleAwareClassDescriptor) classDescriptor : null;
            if (moduleAwareClassDescriptor != null && (memberScopeMo125030r0 = moduleAwareClassDescriptor.mo125030r0(typeSubstitution, kotlinTypeRefiner)) != null) {
                return memberScopeMo125030r0;
            }
            MemberScope memberScopeMo124826y0 = classDescriptor.mo124826y0(typeSubstitution);
            Intrinsics.checkNotNullExpressionValue(memberScopeMo124826y0, "getMemberScope(...)");
            return memberScopeMo124826y0;
        }

        @NotNull
        /* renamed from: b */
        public final MemberScope m125183b(@NotNull ClassDescriptor classDescriptor, @NotNull KotlinTypeRefiner kotlinTypeRefiner) {
            MemberScope memberScopeMo124668s0;
            Intrinsics.checkNotNullParameter(classDescriptor, "<this>");
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            ModuleAwareClassDescriptor moduleAwareClassDescriptor = classDescriptor instanceof ModuleAwareClassDescriptor ? (ModuleAwareClassDescriptor) classDescriptor : null;
            if (moduleAwareClassDescriptor != null && (memberScopeMo124668s0 = moduleAwareClassDescriptor.mo124668s0(kotlinTypeRefiner)) != null) {
                return memberScopeMo124668s0;
            }
            MemberScope memberScopeMo124822I = classDescriptor.mo124822I();
            Intrinsics.checkNotNullExpressionValue(memberScopeMo124822I, "getUnsubstitutedMemberScope(...)");
            return memberScopeMo124822I;
        }

        private Companion() {
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a */
    public /* bridge */ /* synthetic */ ClassifierDescriptor mo124810a() {
        return mo124810a();
    }

    @NotNull
    /* renamed from: r0 */
    public abstract MemberScope mo125030r0(@NotNull TypeSubstitution typeSubstitution, @NotNull KotlinTypeRefiner kotlinTypeRefiner);

    @NotNull
    /* renamed from: s0 */
    public abstract MemberScope mo124668s0(@NotNull KotlinTypeRefiner kotlinTypeRefiner);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a */
    public /* bridge */ /* synthetic */ DeclarationDescriptor mo124810a() {
        return mo124810a();
    }
}
