package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.Set;
import kotlin.collections.C41081x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kv3.C42216c;
import org.jetbrains.annotations.NotNull;

/* compiled from: MemberScope.kt */
/* loaded from: classes11.dex */
public interface MemberScope extends ResolutionScope {

    /* renamed from: a */
    @NotNull
    public static final Companion f163425a = Companion.f163426a;

    /* compiled from: MemberScope.kt */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f163426a = new Companion();

        /* renamed from: b */
        @NotNull
        public static final Function1<Name, Boolean> f163427b = C42216c.f167462d;

        private Companion() {
        }

        /* renamed from: a */
        public static final boolean m128974a(Name it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return true;
        }

        @NotNull
        /* renamed from: c */
        public final Function1<Name, Boolean> m128976c() {
            return f163427b;
        }
    }

    /* compiled from: MemberScope.kt */
    public static final class DefaultImpls {
    }

    /* compiled from: MemberScope.kt */
    public static final class Empty extends MemberScopeImpl {

        /* renamed from: b */
        @NotNull
        public static final Empty f163428b = new Empty();

        private Empty() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: a */
        public Set<Name> mo125093a() {
            return C41081x.m123629e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: d */
        public Set<Name> mo125096d() {
            return C41081x.m123629e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: e */
        public Set<Name> mo125097e() {
            return C41081x.m123629e();
        }
    }

    @NotNull
    /* renamed from: a */
    Set<Name> mo125093a();

    @NotNull
    /* renamed from: b */
    Collection<? extends SimpleFunctionDescriptor> mo125094b(@NotNull Name name, @NotNull LookupLocation lookupLocation);

    @NotNull
    /* renamed from: c */
    Collection<? extends PropertyDescriptor> mo125095c(@NotNull Name name, @NotNull LookupLocation lookupLocation);

    @NotNull
    /* renamed from: d */
    Set<Name> mo125096d();

    /* renamed from: e */
    Set<Name> mo125097e();
}
