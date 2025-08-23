package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaClassFinder.kt */
/* loaded from: classes11.dex */
public interface JavaClassFinder {
    /* renamed from: a */
    Set<String> mo125315a(@NotNull FqName fqName);

    /* renamed from: b */
    JavaClass mo125316b(@NotNull Request request);

    /* renamed from: c */
    JavaPackage mo125317c(@NotNull FqName fqName, boolean z14);

    /* compiled from: JavaClassFinder.kt */
    public static final class Request {

        /* renamed from: a */
        @NotNull
        public final ClassId f161523a;

        /* renamed from: b */
        public final byte[] f161524b;

        /* renamed from: c */
        public final JavaClass f161525c;

        public Request(@NotNull ClassId classId, byte[] bArr, JavaClass javaClass) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            this.f161523a = classId;
            this.f161524b = bArr;
            this.f161525c = javaClass;
        }

        @NotNull
        /* renamed from: a */
        public final ClassId m125542a() {
            return this.f161523a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.m123810e(this.f161523a, request.f161523a) && Intrinsics.m123810e(this.f161524b, request.f161524b) && Intrinsics.m123810e(this.f161525c, request.f161525c);
        }

        public int hashCode() {
            int iHashCode = this.f161523a.hashCode() * 31;
            byte[] bArr = this.f161524b;
            int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            JavaClass javaClass = this.f161525c;
            return iHashCode2 + (javaClass != null ? javaClass.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Request(classId=" + this.f161523a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f161524b) + ", outerClass=" + this.f161525c + ')';
        }

        public /* synthetic */ Request(ClassId classId, byte[] bArr, JavaClass javaClass, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(classId, (i14 & 2) != 0 ? null : bArr, (i14 & 4) != 0 ? null : javaClass);
        }
    }
}
