package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaDefaultQualifiers.kt */
/* loaded from: classes11.dex */
public final class JavaDefaultQualifiers {

    /* renamed from: a */
    @NotNull
    public final NullabilityQualifierWithMigrationStatus f161527a;

    /* renamed from: b */
    @NotNull
    public final Collection<AnnotationQualifierApplicabilityType> f161528b;

    /* renamed from: c */
    public final boolean f161529c;

    /* JADX WARN: Multi-variable type inference failed */
    public JavaDefaultQualifiers(@NotNull NullabilityQualifierWithMigrationStatus nullabilityQualifier, @NotNull Collection<? extends AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes, boolean z14) {
        Intrinsics.checkNotNullParameter(nullabilityQualifier, "nullabilityQualifier");
        Intrinsics.checkNotNullParameter(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f161527a = nullabilityQualifier;
        this.f161528b = qualifierApplicabilityTypes;
        this.f161529c = z14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ JavaDefaultQualifiers m125544b(JavaDefaultQualifiers javaDefaultQualifiers, NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, Collection collection, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            nullabilityQualifierWithMigrationStatus = javaDefaultQualifiers.f161527a;
        }
        if ((i14 & 2) != 0) {
            collection = javaDefaultQualifiers.f161528b;
        }
        if ((i14 & 4) != 0) {
            z14 = javaDefaultQualifiers.f161529c;
        }
        return javaDefaultQualifiers.m125545a(nullabilityQualifierWithMigrationStatus, collection, z14);
    }

    @NotNull
    /* renamed from: a */
    public final JavaDefaultQualifiers m125545a(@NotNull NullabilityQualifierWithMigrationStatus nullabilityQualifier, @NotNull Collection<? extends AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes, boolean z14) {
        Intrinsics.checkNotNullParameter(nullabilityQualifier, "nullabilityQualifier");
        Intrinsics.checkNotNullParameter(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        return new JavaDefaultQualifiers(nullabilityQualifier, qualifierApplicabilityTypes, z14);
    }

    /* renamed from: c */
    public final boolean m125546c() {
        return this.f161529c;
    }

    @NotNull
    /* renamed from: d */
    public final NullabilityQualifierWithMigrationStatus m125547d() {
        return this.f161527a;
    }

    @NotNull
    /* renamed from: e */
    public final Collection<AnnotationQualifierApplicabilityType> m125548e() {
        return this.f161528b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JavaDefaultQualifiers)) {
            return false;
        }
        JavaDefaultQualifiers javaDefaultQualifiers = (JavaDefaultQualifiers) obj;
        return Intrinsics.m123810e(this.f161527a, javaDefaultQualifiers.f161527a) && Intrinsics.m123810e(this.f161528b, javaDefaultQualifiers.f161528b) && this.f161529c == javaDefaultQualifiers.f161529c;
    }

    public int hashCode() {
        return (((this.f161527a.hashCode() * 31) + this.f161528b.hashCode()) * 31) + Boolean.hashCode(this.f161529c);
    }

    @NotNull
    public String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.f161527a + ", qualifierApplicabilityTypes=" + this.f161528b + ", definitelyNotNull=" + this.f161529c + ')';
    }

    public /* synthetic */ JavaDefaultQualifiers(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, Collection collection, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(nullabilityQualifierWithMigrationStatus, collection, (i14 & 4) != 0 ? nullabilityQualifierWithMigrationStatus.m126131c() == NullabilityQualifier.f161903f : z14);
    }
}
