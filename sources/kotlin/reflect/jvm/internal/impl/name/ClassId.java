package kotlin.reflect.jvm.internal.impl.name;

import io.ably.lib.util.AgentHeaderCreator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClassId.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ClassId {

    /* renamed from: d */
    @NotNull
    public static final Companion f162852d = new Companion(null);

    /* renamed from: a */
    @NotNull
    public final FqName f162853a;

    /* renamed from: b */
    @NotNull
    public final FqName f162854b;

    /* renamed from: c */
    public final boolean f162855c;

    /* compiled from: ClassId.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ ClassId m127848b(Companion companion, String str, boolean z14, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            return companion.m127849a(str, z14);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        /* renamed from: a */
        public final ClassId m127849a(@NotNull String string, boolean z14) {
            String strM130407J;
            String str;
            Intrinsics.checkNotNullParameter(string, "string");
            int iK0 = StringsKt.m130333k0(string, '`', 0, false, 6, null);
            if (iK0 == -1) {
                iK0 = string.length();
            }
            int iS0 = StringsKt.m130349s0(string, AgentHeaderCreator.AGENT_DIVIDER, iK0, false, 4, null);
            if (iS0 == -1) {
                strM130407J = C41405k.m130407J(string, "`", "", false, 4, null);
                str = "";
            } else {
                String strSubstring = string.substring(0, iS0);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strM130406I = C41405k.m130406I(strSubstring, '/', '.', false, 4, null);
                String strSubstring2 = string.substring(iS0 + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                strM130407J = C41405k.m130407J(strSubstring2, "`", "", false, 4, null);
                str = strM130406I;
            }
            return new ClassId(new FqName(str), new FqName(strM130407J), z14);
        }

        @JvmStatic
        @NotNull
        /* renamed from: c */
        public final ClassId m127850c(@NotNull FqName topLevelFqName) {
            Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
            FqName fqNameM127856e = topLevelFqName.m127856e();
            Intrinsics.checkNotNullExpressionValue(fqNameM127856e, "parent(...)");
            Name nameM127858g = topLevelFqName.m127858g();
            Intrinsics.checkNotNullExpressionValue(nameM127858g, "shortName(...)");
            return new ClassId(fqNameM127856e, nameM127858g);
        }

        private Companion() {
        }
    }

    public ClassId(@NotNull FqName packageFqName, @NotNull FqName relativeClassName, boolean z14) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(relativeClassName, "relativeClassName");
        this.f162853a = packageFqName;
        this.f162854b = relativeClassName;
        this.f162855c = z14;
        relativeClassName.m127855d();
    }

    /* renamed from: c */
    public static final String m127837c(FqName fqName) {
        String strM127853b = fqName.m127853b();
        Intrinsics.checkNotNullExpressionValue(strM127853b, "asString(...)");
        if (!StringsKt.m130299T(strM127853b, '/', false, 2, null)) {
            return strM127853b;
        }
        return '`' + strM127853b + '`';
    }

    @JvmStatic
    @NotNull
    /* renamed from: k */
    public static final ClassId m127838k(@NotNull FqName fqName) {
        return f162852d.m127850c(fqName);
    }

    @NotNull
    /* renamed from: a */
    public final FqName m127839a() {
        if (this.f162853a.m127855d()) {
            return this.f162854b;
        }
        return new FqName(this.f162853a.m127853b() + '.' + this.f162854b.m127853b());
    }

    @NotNull
    /* renamed from: b */
    public final String m127840b() {
        if (this.f162853a.m127855d()) {
            return m127837c(this.f162854b);
        }
        StringBuilder sb4 = new StringBuilder();
        String strM127853b = this.f162853a.m127853b();
        Intrinsics.checkNotNullExpressionValue(strM127853b, "asString(...)");
        sb4.append(C41405k.m130406I(strM127853b, '.', '/', false, 4, null));
        sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
        sb4.append(m127837c(this.f162854b));
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: d */
    public final ClassId m127841d(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        FqName fqName = this.f162853a;
        FqName fqNameM127854c = this.f162854b.m127854c(name);
        Intrinsics.checkNotNullExpressionValue(fqNameM127854c, "child(...)");
        return new ClassId(fqName, fqNameM127854c, this.f162855c);
    }

    /* renamed from: e */
    public final ClassId m127842e() {
        FqName fqNameM127856e = this.f162854b.m127856e();
        Intrinsics.checkNotNullExpressionValue(fqNameM127856e, "parent(...)");
        if (fqNameM127856e.m127855d()) {
            return null;
        }
        return new ClassId(this.f162853a, fqNameM127856e, this.f162855c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassId)) {
            return false;
        }
        ClassId classId = (ClassId) obj;
        return Intrinsics.m123810e(this.f162853a, classId.f162853a) && Intrinsics.m123810e(this.f162854b, classId.f162854b) && this.f162855c == classId.f162855c;
    }

    @NotNull
    /* renamed from: f */
    public final FqName m127843f() {
        return this.f162853a;
    }

    @NotNull
    /* renamed from: g */
    public final FqName m127844g() {
        return this.f162854b;
    }

    @NotNull
    /* renamed from: h */
    public final Name m127845h() {
        Name nameM127858g = this.f162854b.m127858g();
        Intrinsics.checkNotNullExpressionValue(nameM127858g, "shortName(...)");
        return nameM127858g;
    }

    public int hashCode() {
        return (((this.f162853a.hashCode() * 31) + this.f162854b.hashCode()) * 31) + Boolean.hashCode(this.f162855c);
    }

    /* renamed from: i */
    public final boolean m127846i() {
        return this.f162855c;
    }

    /* renamed from: j */
    public final boolean m127847j() {
        return !this.f162854b.m127856e().m127855d();
    }

    @NotNull
    public String toString() {
        if (!this.f162853a.m127855d()) {
            return m127840b();
        }
        return '/' + m127840b();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ClassId(@NotNull FqName packageFqName, @NotNull Name topLevelName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(topLevelName, "topLevelName");
        FqName fqNameM127852k = FqName.m127852k(topLevelName);
        Intrinsics.checkNotNullExpressionValue(fqNameM127852k, "topLevel(...)");
        this(packageFqName, fqNameM127852k, false);
    }
}
