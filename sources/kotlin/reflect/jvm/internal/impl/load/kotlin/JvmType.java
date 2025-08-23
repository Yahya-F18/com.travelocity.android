package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;

/* compiled from: methodSignatureMapping.kt */
/* loaded from: classes11.dex */
public abstract class JvmType {

    /* renamed from: a */
    @NotNull
    public static final Companion f162005a = new Companion(null);

    /* renamed from: b */
    @NotNull
    public static final Primitive f162006b = new Primitive(JvmPrimitiveType.BOOLEAN);

    /* renamed from: c */
    @NotNull
    public static final Primitive f162007c = new Primitive(JvmPrimitiveType.CHAR);

    /* renamed from: d */
    @NotNull
    public static final Primitive f162008d = new Primitive(JvmPrimitiveType.BYTE);

    /* renamed from: e */
    @NotNull
    public static final Primitive f162009e = new Primitive(JvmPrimitiveType.SHORT);

    /* renamed from: f */
    @NotNull
    public static final Primitive f162010f = new Primitive(JvmPrimitiveType.INT);

    /* renamed from: g */
    @NotNull
    public static final Primitive f162011g = new Primitive(JvmPrimitiveType.FLOAT);

    /* renamed from: h */
    @NotNull
    public static final Primitive f162012h = new Primitive(JvmPrimitiveType.LONG);

    /* renamed from: i */
    @NotNull
    public static final Primitive f162013i = new Primitive(JvmPrimitiveType.DOUBLE);

    /* compiled from: methodSignatureMapping.kt */
    public static final class Array extends JvmType {

        /* renamed from: j */
        @NotNull
        public final JvmType f162014j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Array(@NotNull JvmType elementType) {
            super(null);
            Intrinsics.checkNotNullParameter(elementType, "elementType");
            this.f162014j = elementType;
        }

        @NotNull
        /* renamed from: i */
        public final JvmType m126380i() {
            return this.f162014j;
        }
    }

    /* compiled from: methodSignatureMapping.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Primitive m126381a() {
            return JvmType.f162006b;
        }

        @NotNull
        /* renamed from: b */
        public final Primitive m126382b() {
            return JvmType.f162008d;
        }

        @NotNull
        /* renamed from: c */
        public final Primitive m126383c() {
            return JvmType.f162007c;
        }

        @NotNull
        /* renamed from: d */
        public final Primitive m126384d() {
            return JvmType.f162013i;
        }

        @NotNull
        /* renamed from: e */
        public final Primitive m126385e() {
            return JvmType.f162011g;
        }

        @NotNull
        /* renamed from: f */
        public final Primitive m126386f() {
            return JvmType.f162010f;
        }

        @NotNull
        /* renamed from: g */
        public final Primitive m126387g() {
            return JvmType.f162012h;
        }

        @NotNull
        /* renamed from: h */
        public final Primitive m126388h() {
            return JvmType.f162009e;
        }

        private Companion() {
        }
    }

    /* compiled from: methodSignatureMapping.kt */
    public static final class Object extends JvmType {

        /* renamed from: j */
        @NotNull
        public final String f162015j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Object(@NotNull String internalName) {
            super(null);
            Intrinsics.checkNotNullParameter(internalName, "internalName");
            this.f162015j = internalName;
        }

        @NotNull
        /* renamed from: i */
        public final String m126389i() {
            return this.f162015j;
        }
    }

    /* compiled from: methodSignatureMapping.kt */
    public static final class Primitive extends JvmType {

        /* renamed from: j */
        public final JvmPrimitiveType f162016j;

        public Primitive(JvmPrimitiveType jvmPrimitiveType) {
            super(null);
            this.f162016j = jvmPrimitiveType;
        }

        /* renamed from: i */
        public final JvmPrimitiveType m126390i() {
            return this.f162016j;
        }
    }

    public /* synthetic */ JvmType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public String toString() {
        return JvmTypeFactoryImpl.f162017a.mo126395e(this);
    }

    private JvmType() {
    }
}
