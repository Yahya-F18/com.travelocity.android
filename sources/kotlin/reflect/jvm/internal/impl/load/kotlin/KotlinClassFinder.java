package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.KotlinMetadataFinder;
import org.jetbrains.annotations.NotNull;

/* compiled from: KotlinClassFinder.kt */
/* loaded from: classes11.dex */
public interface KotlinClassFinder extends KotlinMetadataFinder {

    /* compiled from: KotlinClassFinder.kt */
    public static abstract class Result {

        /* compiled from: KotlinClassFinder.kt */
        public static final class ClassFileContent extends Result {

            /* renamed from: a */
            @NotNull
            public final byte[] f162019a;

            @NotNull
            /* renamed from: b */
            public final byte[] m126404b() {
                return this.f162019a;
            }
        }

        /* compiled from: KotlinClassFinder.kt */
        public static final class KotlinClass extends Result {

            /* renamed from: a */
            @NotNull
            public final KotlinJvmBinaryClass f162020a;

            /* renamed from: b */
            public final byte[] f162021b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public KotlinClass(@NotNull KotlinJvmBinaryClass kotlinJvmBinaryClass, byte[] bArr) {
                super(null);
                Intrinsics.checkNotNullParameter(kotlinJvmBinaryClass, "kotlinJvmBinaryClass");
                this.f162020a = kotlinJvmBinaryClass;
                this.f162021b = bArr;
            }

            @NotNull
            /* renamed from: b */
            public final KotlinJvmBinaryClass m126405b() {
                return this.f162020a;
            }

            public /* synthetic */ KotlinClass(KotlinJvmBinaryClass kotlinJvmBinaryClass, byte[] bArr, int i14, DefaultConstructorMarker defaultConstructorMarker) {
                this(kotlinJvmBinaryClass, (i14 & 2) != 0 ? null : bArr);
            }
        }

        public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final KotlinJvmBinaryClass m126403a() {
            KotlinClass kotlinClass = this instanceof KotlinClass ? (KotlinClass) this : null;
            if (kotlinClass != null) {
                return kotlinClass.m126405b();
            }
            return null;
        }

        private Result() {
        }
    }

    /* renamed from: a */
    Result mo125326a(@NotNull ClassId classId, @NotNull JvmMetadataVersion jvmMetadataVersion);

    /* renamed from: b */
    Result mo125327b(@NotNull JavaClass javaClass, @NotNull JvmMetadataVersion jvmMetadataVersion);
}
