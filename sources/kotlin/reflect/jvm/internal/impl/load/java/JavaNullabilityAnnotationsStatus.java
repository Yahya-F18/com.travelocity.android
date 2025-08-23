package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.KotlinVersion;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaNullabilityAnnotationsStatus.kt */
/* loaded from: classes11.dex */
public final class JavaNullabilityAnnotationsStatus {

    /* renamed from: d */
    @NotNull
    public static final Companion f161548d = new Companion(null);

    /* renamed from: e */
    @NotNull
    public static final JavaNullabilityAnnotationsStatus f161549e = new JavaNullabilityAnnotationsStatus(ReportLevel.f161627h, null, null, 6, null);

    /* renamed from: a */
    @NotNull
    public final ReportLevel f161550a;

    /* renamed from: b */
    public final KotlinVersion f161551b;

    /* renamed from: c */
    @NotNull
    public final ReportLevel f161552c;

    /* compiled from: JavaNullabilityAnnotationsStatus.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final JavaNullabilityAnnotationsStatus m125578a() {
            return JavaNullabilityAnnotationsStatus.f161549e;
        }

        private Companion() {
        }
    }

    public JavaNullabilityAnnotationsStatus(@NotNull ReportLevel reportLevelBefore, KotlinVersion kotlinVersion, @NotNull ReportLevel reportLevelAfter) {
        Intrinsics.checkNotNullParameter(reportLevelBefore, "reportLevelBefore");
        Intrinsics.checkNotNullParameter(reportLevelAfter, "reportLevelAfter");
        this.f161550a = reportLevelBefore;
        this.f161551b = kotlinVersion;
        this.f161552c = reportLevelAfter;
    }

    @NotNull
    /* renamed from: b */
    public final ReportLevel m125575b() {
        return this.f161552c;
    }

    @NotNull
    /* renamed from: c */
    public final ReportLevel m125576c() {
        return this.f161550a;
    }

    /* renamed from: d */
    public final KotlinVersion m125577d() {
        return this.f161551b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JavaNullabilityAnnotationsStatus)) {
            return false;
        }
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatus = (JavaNullabilityAnnotationsStatus) obj;
        return this.f161550a == javaNullabilityAnnotationsStatus.f161550a && Intrinsics.m123810e(this.f161551b, javaNullabilityAnnotationsStatus.f161551b) && this.f161552c == javaNullabilityAnnotationsStatus.f161552c;
    }

    public int hashCode() {
        int iHashCode = this.f161550a.hashCode() * 31;
        KotlinVersion kotlinVersion = this.f161551b;
        return ((iHashCode + (kotlinVersion == null ? 0 : kotlinVersion.getVersion())) * 31) + this.f161552c.hashCode();
    }

    @NotNull
    public String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f161550a + ", sinceVersion=" + this.f161551b + ", reportLevelAfter=" + this.f161552c + ')';
    }

    public /* synthetic */ JavaNullabilityAnnotationsStatus(ReportLevel reportLevel, KotlinVersion kotlinVersion, ReportLevel reportLevel2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(reportLevel, (i14 & 2) != 0 ? new KotlinVersion(1, 0) : kotlinVersion, (i14 & 4) != 0 ? reportLevel : reportLevel2);
    }
}
