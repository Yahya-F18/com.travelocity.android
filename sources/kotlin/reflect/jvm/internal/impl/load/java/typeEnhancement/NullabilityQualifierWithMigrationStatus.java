package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NullabilityQualifierWithMigrationStatus.kt */
/* loaded from: classes11.dex */
public final class NullabilityQualifierWithMigrationStatus {

    /* renamed from: a */
    @NotNull
    public final NullabilityQualifier f161906a;

    /* renamed from: b */
    public final boolean f161907b;

    public NullabilityQualifierWithMigrationStatus(@NotNull NullabilityQualifier qualifier, boolean z14) {
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        this.f161906a = qualifier;
        this.f161907b = z14;
    }

    /* renamed from: b */
    public static /* synthetic */ NullabilityQualifierWithMigrationStatus m126129b(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, NullabilityQualifier nullabilityQualifier, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            nullabilityQualifier = nullabilityQualifierWithMigrationStatus.f161906a;
        }
        if ((i14 & 2) != 0) {
            z14 = nullabilityQualifierWithMigrationStatus.f161907b;
        }
        return nullabilityQualifierWithMigrationStatus.m126130a(nullabilityQualifier, z14);
    }

    @NotNull
    /* renamed from: a */
    public final NullabilityQualifierWithMigrationStatus m126130a(@NotNull NullabilityQualifier qualifier, boolean z14) {
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        return new NullabilityQualifierWithMigrationStatus(qualifier, z14);
    }

    @NotNull
    /* renamed from: c */
    public final NullabilityQualifier m126131c() {
        return this.f161906a;
    }

    /* renamed from: d */
    public final boolean m126132d() {
        return this.f161907b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NullabilityQualifierWithMigrationStatus)) {
            return false;
        }
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = (NullabilityQualifierWithMigrationStatus) obj;
        return this.f161906a == nullabilityQualifierWithMigrationStatus.f161906a && this.f161907b == nullabilityQualifierWithMigrationStatus.f161907b;
    }

    public int hashCode() {
        return (this.f161906a.hashCode() * 31) + Boolean.hashCode(this.f161907b);
    }

    @NotNull
    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.f161906a + ", isForWarningOnly=" + this.f161907b + ')';
    }

    public /* synthetic */ NullabilityQualifierWithMigrationStatus(NullabilityQualifier nullabilityQualifier, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(nullabilityQualifier, (i14 & 2) != 0 ? false : z14);
    }
}
