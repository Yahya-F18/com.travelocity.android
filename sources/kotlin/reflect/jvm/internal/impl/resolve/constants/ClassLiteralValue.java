package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClassLiteralValue.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ClassLiteralValue {

    /* renamed from: a */
    @NotNull
    public final ClassId f163320a;

    /* renamed from: b */
    public final int f163321b;

    public ClassLiteralValue(@NotNull ClassId classId, int i14) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        this.f163320a = classId;
        this.f163321b = i14;
    }

    @NotNull
    /* renamed from: a */
    public final ClassId m128815a() {
        return this.f163320a;
    }

    /* renamed from: b */
    public final int m128816b() {
        return this.f163321b;
    }

    /* renamed from: c */
    public final int m128817c() {
        return this.f163321b;
    }

    @NotNull
    /* renamed from: d */
    public final ClassId m128818d() {
        return this.f163320a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassLiteralValue)) {
            return false;
        }
        ClassLiteralValue classLiteralValue = (ClassLiteralValue) obj;
        return Intrinsics.m123810e(this.f163320a, classLiteralValue.f163320a) && this.f163321b == classLiteralValue.f163321b;
    }

    public int hashCode() {
        return (this.f163320a.hashCode() * 31) + Integer.hashCode(this.f163321b);
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        int i14 = this.f163321b;
        for (int i15 = 0; i15 < i14; i15++) {
            sb4.append("kotlin/Array<");
        }
        sb4.append(this.f163320a);
        int i16 = this.f163321b;
        for (int i17 = 0; i17 < i16; i17++) {
            sb4.append(">");
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
