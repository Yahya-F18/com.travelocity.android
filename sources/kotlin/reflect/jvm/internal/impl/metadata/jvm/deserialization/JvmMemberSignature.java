package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JvmMemberSignature.kt */
/* loaded from: classes11.dex */
public abstract class JvmMemberSignature {

    /* compiled from: JvmMemberSignature.kt */
    public static final class Field extends JvmMemberSignature {

        /* renamed from: a */
        @NotNull
        public final String f162824a;

        /* renamed from: b */
        @NotNull
        public final String f162825b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Field(@NotNull String name, @NotNull String desc) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            this.f162824a = name;
            this.f162825b = desc;
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        @NotNull
        /* renamed from: a */
        public String mo127807a() {
            return m127811e() + ':' + m127810d();
        }

        @NotNull
        /* renamed from: b */
        public final String m127808b() {
            return this.f162824a;
        }

        @NotNull
        /* renamed from: c */
        public final String m127809c() {
            return this.f162825b;
        }

        @NotNull
        /* renamed from: d */
        public String m127810d() {
            return this.f162825b;
        }

        @NotNull
        /* renamed from: e */
        public String m127811e() {
            return this.f162824a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Field)) {
                return false;
            }
            Field field = (Field) obj;
            return Intrinsics.m123810e(this.f162824a, field.f162824a) && Intrinsics.m123810e(this.f162825b, field.f162825b);
        }

        public int hashCode() {
            return (this.f162824a.hashCode() * 31) + this.f162825b.hashCode();
        }
    }

    /* compiled from: JvmMemberSignature.kt */
    public static final class Method extends JvmMemberSignature {

        /* renamed from: a */
        @NotNull
        public final String f162826a;

        /* renamed from: b */
        @NotNull
        public final String f162827b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Method(@NotNull String name, @NotNull String desc) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            this.f162826a = name;
            this.f162827b = desc;
        }

        /* renamed from: c */
        public static /* synthetic */ Method m127812c(Method method, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = method.f162826a;
            }
            if ((i14 & 2) != 0) {
                str2 = method.f162827b;
            }
            return method.m127813b(str, str2);
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        @NotNull
        /* renamed from: a */
        public String mo127807a() {
            return m127815e() + m127814d();
        }

        @NotNull
        /* renamed from: b */
        public final Method m127813b(@NotNull String name, @NotNull String desc) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            return new Method(name, desc);
        }

        @NotNull
        /* renamed from: d */
        public String m127814d() {
            return this.f162827b;
        }

        @NotNull
        /* renamed from: e */
        public String m127815e() {
            return this.f162826a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Method)) {
                return false;
            }
            Method method = (Method) obj;
            return Intrinsics.m123810e(this.f162826a, method.f162826a) && Intrinsics.m123810e(this.f162827b, method.f162827b);
        }

        public int hashCode() {
            return (this.f162826a.hashCode() * 31) + this.f162827b.hashCode();
        }
    }

    public /* synthetic */ JvmMemberSignature(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a */
    public abstract String mo127807a();

    @NotNull
    public final String toString() {
        return mo127807a();
    }

    private JvmMemberSignature() {
    }
}
