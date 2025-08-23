package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: typeQualifiers.kt */
/* loaded from: classes11.dex */
public final class JavaTypeQualifiers {

    /* renamed from: e */
    @NotNull
    public static final Companion f161890e = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final JavaTypeQualifiers f161891f = new JavaTypeQualifiers(null, null, false, false, 8, null);

    /* renamed from: a */
    public final NullabilityQualifier f161892a;

    /* renamed from: b */
    public final MutabilityQualifier f161893b;

    /* renamed from: c */
    public final boolean f161894c;

    /* renamed from: d */
    public final boolean f161895d;

    /* compiled from: typeQualifiers.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final JavaTypeQualifiers m126116a() {
            return JavaTypeQualifiers.f161891f;
        }

        private Companion() {
        }
    }

    public JavaTypeQualifiers(NullabilityQualifier nullabilityQualifier, MutabilityQualifier mutabilityQualifier, boolean z14, boolean z15) {
        this.f161892a = nullabilityQualifier;
        this.f161893b = mutabilityQualifier;
        this.f161894c = z14;
        this.f161895d = z15;
    }

    /* renamed from: c */
    public static /* synthetic */ JavaTypeQualifiers m126110c(JavaTypeQualifiers javaTypeQualifiers, NullabilityQualifier nullabilityQualifier, MutabilityQualifier mutabilityQualifier, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            nullabilityQualifier = javaTypeQualifiers.f161892a;
        }
        if ((i14 & 2) != 0) {
            mutabilityQualifier = javaTypeQualifiers.f161893b;
        }
        if ((i14 & 4) != 0) {
            z14 = javaTypeQualifiers.f161894c;
        }
        if ((i14 & 8) != 0) {
            z15 = javaTypeQualifiers.f161895d;
        }
        return javaTypeQualifiers.m126111b(nullabilityQualifier, mutabilityQualifier, z14, z15);
    }

    @NotNull
    /* renamed from: b */
    public final JavaTypeQualifiers m126111b(NullabilityQualifier nullabilityQualifier, MutabilityQualifier mutabilityQualifier, boolean z14, boolean z15) {
        return new JavaTypeQualifiers(nullabilityQualifier, mutabilityQualifier, z14, z15);
    }

    /* renamed from: d */
    public final boolean m126112d() {
        return this.f161894c;
    }

    /* renamed from: e */
    public final MutabilityQualifier m126113e() {
        return this.f161893b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JavaTypeQualifiers)) {
            return false;
        }
        JavaTypeQualifiers javaTypeQualifiers = (JavaTypeQualifiers) obj;
        return this.f161892a == javaTypeQualifiers.f161892a && this.f161893b == javaTypeQualifiers.f161893b && this.f161894c == javaTypeQualifiers.f161894c && this.f161895d == javaTypeQualifiers.f161895d;
    }

    /* renamed from: f */
    public final NullabilityQualifier m126114f() {
        return this.f161892a;
    }

    /* renamed from: g */
    public final boolean m126115g() {
        return this.f161895d;
    }

    public int hashCode() {
        NullabilityQualifier nullabilityQualifier = this.f161892a;
        int iHashCode = (nullabilityQualifier == null ? 0 : nullabilityQualifier.hashCode()) * 31;
        MutabilityQualifier mutabilityQualifier = this.f161893b;
        return ((((iHashCode + (mutabilityQualifier != null ? mutabilityQualifier.hashCode() : 0)) * 31) + Boolean.hashCode(this.f161894c)) * 31) + Boolean.hashCode(this.f161895d);
    }

    @NotNull
    public String toString() {
        return "JavaTypeQualifiers(nullability=" + this.f161892a + ", mutability=" + this.f161893b + ", definitelyNotNull=" + this.f161894c + ", isNullabilityQualifierForWarning=" + this.f161895d + ')';
    }

    public /* synthetic */ JavaTypeQualifiers(NullabilityQualifier nullabilityQualifier, MutabilityQualifier mutabilityQualifier, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(nullabilityQualifier, mutabilityQualifier, z14, (i14 & 8) != 0 ? false : z15);
    }
}
