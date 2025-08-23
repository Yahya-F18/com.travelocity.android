package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import org.jetbrains.annotations.NotNull;

/* compiled from: MemberSignature.kt */
/* loaded from: classes11.dex */
public final class MemberSignature {

    /* renamed from: b */
    @NotNull
    public static final Companion f162027b = new Companion(null);

    /* renamed from: a */
    @NotNull
    public final String f162028a;

    /* compiled from: MemberSignature.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final MemberSignature m126410a(@NotNull String name, @NotNull String desc) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            return new MemberSignature(name + '#' + desc, null);
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final MemberSignature m126411b(@NotNull JvmMemberSignature signature) {
            Intrinsics.checkNotNullParameter(signature, "signature");
            if (signature instanceof JvmMemberSignature.Method) {
                JvmMemberSignature.Method method = (JvmMemberSignature.Method) signature;
                return m126413d(method.m127815e(), method.m127814d());
            }
            if (!(signature instanceof JvmMemberSignature.Field)) {
                throw new NoWhenBranchMatchedException();
            }
            JvmMemberSignature.Field field = (JvmMemberSignature.Field) signature;
            return m126410a(field.m127811e(), field.m127810d());
        }

        @JvmStatic
        @NotNull
        /* renamed from: c */
        public final MemberSignature m126412c(@NotNull NameResolver nameResolver, @NotNull JvmProtoBuf.JvmMethodSignature signature) {
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(signature, "signature");
            return m126413d(nameResolver.getString(signature.m127675t()), nameResolver.getString(signature.m127674r()));
        }

        @JvmStatic
        @NotNull
        /* renamed from: d */
        public final MemberSignature m126413d(@NotNull String name, @NotNull String desc) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            return new MemberSignature(name + desc, null);
        }

        @JvmStatic
        @NotNull
        /* renamed from: e */
        public final MemberSignature m126414e(@NotNull MemberSignature signature, int i14) {
            Intrinsics.checkNotNullParameter(signature, "signature");
            return new MemberSignature(signature.m126409a() + '@' + i14, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ MemberSignature(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    /* renamed from: a */
    public final String m126409a() {
        return this.f162028a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MemberSignature) && Intrinsics.m123810e(this.f162028a, ((MemberSignature) obj).f162028a);
    }

    public int hashCode() {
        return this.f162028a.hashCode();
    }

    @NotNull
    public String toString() {
        return "MemberSignature(signature=" + this.f162028a + ')';
    }

    public MemberSignature(String str) {
        this.f162028a = str;
    }
}
