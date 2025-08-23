package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaTypeEnhancementState.kt */
/* loaded from: classes11.dex */
public final class JavaTypeEnhancementState {

    /* renamed from: d */
    @NotNull
    public static final Companion f161553d = new Companion(null);

    /* renamed from: e */
    @NotNull
    public static final JavaTypeEnhancementState f161554e = new JavaTypeEnhancementState(JavaNullabilityAnnotationSettingsKt.m125567b(null, 1, null), C41180a.f161558d);

    /* renamed from: a */
    @NotNull
    public final Jsr305Settings f161555a;

    /* renamed from: b */
    @NotNull
    public final Function1<FqName, ReportLevel> f161556b;

    /* renamed from: c */
    public final boolean f161557c;

    /* compiled from: JavaTypeEnhancementState.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final JavaTypeEnhancementState m125583a() {
            return JavaTypeEnhancementState.f161554e;
        }

        private Companion() {
        }
    }

    /* compiled from: JavaTypeEnhancementState.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.JavaTypeEnhancementState$a */
    public /* synthetic */ class C41180a extends FunctionReference implements Function1<FqName, ReportLevel> {

        /* renamed from: d */
        public static final C41180a f161558d = new C41180a();

        public C41180a() {
            super(1);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "getDefaultReportLevelForAnnotation";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123841e(JavaNullabilityAnnotationSettingsKt.class, "compiler.common.jvm");
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;";
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final ReportLevel invoke(FqName p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return JavaNullabilityAnnotationSettingsKt.m125569d(p04);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JavaTypeEnhancementState(@NotNull Jsr305Settings jsr305, @NotNull Function1<? super FqName, ? extends ReportLevel> getReportLevelForAnnotation) {
        Intrinsics.checkNotNullParameter(jsr305, "jsr305");
        Intrinsics.checkNotNullParameter(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f161555a = jsr305;
        this.f161556b = getReportLevelForAnnotation;
        this.f161557c = jsr305.m125592f() || getReportLevelForAnnotation.invoke(JavaNullabilityAnnotationSettingsKt.m125570e()) == ReportLevel.f161625f;
    }

    /* renamed from: b */
    public final boolean m125580b() {
        return this.f161557c;
    }

    @NotNull
    /* renamed from: c */
    public final Function1<FqName, ReportLevel> m125581c() {
        return this.f161556b;
    }

    @NotNull
    /* renamed from: d */
    public final Jsr305Settings m125582d() {
        return this.f161555a;
    }

    @NotNull
    public String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f161555a + ", getReportLevelForAnnotation=" + this.f161556b + ')';
    }
}
