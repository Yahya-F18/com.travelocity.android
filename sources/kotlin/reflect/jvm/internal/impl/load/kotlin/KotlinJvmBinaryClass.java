package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import org.jetbrains.annotations.NotNull;

/* compiled from: KotlinJvmBinaryClass.kt */
/* loaded from: classes11.dex */
public interface KotlinJvmBinaryClass {

    /* compiled from: KotlinJvmBinaryClass.kt */
    public interface AnnotationArgumentVisitor {
        /* renamed from: a */
        void mo126322a();

        /* renamed from: b */
        void mo126315b(Name name, @NotNull ClassId classId, @NotNull Name name2);

        /* renamed from: c */
        AnnotationArgumentVisitor mo126316c(Name name, @NotNull ClassId classId);

        /* renamed from: d */
        void mo126317d(Name name, @NotNull ClassLiteralValue classLiteralValue);

        /* renamed from: e */
        void mo126318e(Name name, Object obj);

        /* renamed from: f */
        AnnotationArrayArgumentVisitor mo126319f(Name name);
    }

    /* compiled from: KotlinJvmBinaryClass.kt */
    public interface AnnotationArrayArgumentVisitor {
        /* renamed from: a */
        void mo126324a();

        /* renamed from: b */
        void mo126325b(Object obj);

        /* renamed from: c */
        AnnotationArgumentVisitor mo126326c(@NotNull ClassId classId);

        /* renamed from: d */
        void mo126327d(@NotNull ClassId classId, @NotNull Name name);

        /* renamed from: e */
        void mo126328e(@NotNull ClassLiteralValue classLiteralValue);
    }

    /* compiled from: KotlinJvmBinaryClass.kt */
    public interface AnnotationVisitor {
        /* renamed from: a */
        void mo124475a();

        /* renamed from: c */
        AnnotationArgumentVisitor mo124476c(@NotNull ClassId classId, @NotNull SourceElement sourceElement);
    }

    /* compiled from: KotlinJvmBinaryClass.kt */
    public interface MemberVisitor {
        /* renamed from: a */
        MethodAnnotationVisitor mo126273a(@NotNull Name name, @NotNull String str);

        /* renamed from: b */
        AnnotationVisitor mo126274b(@NotNull Name name, @NotNull String str, Object obj);
    }

    /* compiled from: KotlinJvmBinaryClass.kt */
    public interface MethodAnnotationVisitor extends AnnotationVisitor {
        /* renamed from: b */
        AnnotationArgumentVisitor mo126275b(int i14, @NotNull ClassId classId, @NotNull SourceElement sourceElement);
    }

    @NotNull
    /* renamed from: a */
    ClassId mo125319a();

    @NotNull
    /* renamed from: b */
    String mo125320b();

    /* renamed from: c */
    void mo125321c(@NotNull MemberVisitor memberVisitor, byte[] bArr);

    @NotNull
    /* renamed from: d */
    KotlinClassHeader mo125322d();

    /* renamed from: e */
    void mo125323e(@NotNull AnnotationVisitor annotationVisitor, byte[] bArr);
}
