package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeclaredMemberIndex.kt */
/* loaded from: classes11.dex */
public interface DeclaredMemberIndex {

    /* compiled from: DeclaredMemberIndex.kt */
    public static final class Empty implements DeclaredMemberIndex {

        /* renamed from: a */
        @NotNull
        public static final Empty f161766a = new Empty();

        private Empty() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
        @NotNull
        /* renamed from: a */
        public Set<Name> mo125802a() {
            return C41081x.m123629e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
        @NotNull
        /* renamed from: b */
        public Set<Name> mo125803b() {
            return C41081x.m123629e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
        /* renamed from: c */
        public JavaField mo125804c(@NotNull Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
        @NotNull
        /* renamed from: d */
        public Set<Name> mo125805d() {
            return C41081x.m123629e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
        /* renamed from: f */
        public JavaRecordComponent mo125807f(@NotNull Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public List<JavaMethod> mo125806e(@NotNull Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return C41063f.m123527n();
        }
    }

    @NotNull
    /* renamed from: a */
    Set<Name> mo125802a();

    @NotNull
    /* renamed from: b */
    Set<Name> mo125803b();

    /* renamed from: c */
    JavaField mo125804c(@NotNull Name name);

    @NotNull
    /* renamed from: d */
    Set<Name> mo125805d();

    @NotNull
    /* renamed from: e */
    Collection<JavaMethod> mo125806e(@NotNull Name name);

    /* renamed from: f */
    JavaRecordComponent mo125807f(@NotNull Name name);
}
