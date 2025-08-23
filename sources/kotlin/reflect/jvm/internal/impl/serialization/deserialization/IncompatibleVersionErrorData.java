package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;

/* compiled from: IncompatibleVersionErrorData.kt */
/* loaded from: classes11.dex */
public final class IncompatibleVersionErrorData<T> {

    /* renamed from: a */
    public final T f163540a;

    /* renamed from: b */
    public final T f163541b;

    /* renamed from: c */
    public final T f163542c;

    /* renamed from: d */
    public final T f163543d;

    /* renamed from: e */
    @NotNull
    public final String f163544e;

    /* renamed from: f */
    @NotNull
    public final ClassId f163545f;

    public IncompatibleVersionErrorData(T t14, T t15, T t16, T t17, @NotNull String filePath, @NotNull ClassId classId) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(classId, "classId");
        this.f163540a = t14;
        this.f163541b = t15;
        this.f163542c = t16;
        this.f163543d = t17;
        this.f163544e = filePath;
        this.f163545f = classId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IncompatibleVersionErrorData)) {
            return false;
        }
        IncompatibleVersionErrorData incompatibleVersionErrorData = (IncompatibleVersionErrorData) obj;
        return Intrinsics.m123810e(this.f163540a, incompatibleVersionErrorData.f163540a) && Intrinsics.m123810e(this.f163541b, incompatibleVersionErrorData.f163541b) && Intrinsics.m123810e(this.f163542c, incompatibleVersionErrorData.f163542c) && Intrinsics.m123810e(this.f163543d, incompatibleVersionErrorData.f163543d) && Intrinsics.m123810e(this.f163544e, incompatibleVersionErrorData.f163544e) && Intrinsics.m123810e(this.f163545f, incompatibleVersionErrorData.f163545f);
    }

    public int hashCode() {
        T t14 = this.f163540a;
        int iHashCode = (t14 == null ? 0 : t14.hashCode()) * 31;
        T t15 = this.f163541b;
        int iHashCode2 = (iHashCode + (t15 == null ? 0 : t15.hashCode())) * 31;
        T t16 = this.f163542c;
        int iHashCode3 = (iHashCode2 + (t16 == null ? 0 : t16.hashCode())) * 31;
        T t17 = this.f163543d;
        return ((((iHashCode3 + (t17 != null ? t17.hashCode() : 0)) * 31) + this.f163544e.hashCode()) * 31) + this.f163545f.hashCode();
    }

    @NotNull
    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f163540a + ", compilerVersion=" + this.f163541b + ", languageVersion=" + this.f163542c + ", expectedVersion=" + this.f163543d + ", filePath=" + this.f163544e + ", classId=" + this.f163545f + ')';
    }
}
