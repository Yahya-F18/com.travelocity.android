package kotlin.reflect.jvm.internal.impl.load.java;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;

/* loaded from: classes11.dex */
public final class JvmAnnotationNames {

    /* renamed from: a */
    public static final FqName f161570a;

    /* renamed from: b */
    public static final String f161571b;

    /* renamed from: c */
    public static final Name f161572c;

    /* renamed from: d */
    public static final FqName f161573d;

    /* renamed from: e */
    public static final FqName f161574e;

    /* renamed from: f */
    public static final FqName f161575f;

    /* renamed from: g */
    public static final FqName f161576g;

    /* renamed from: h */
    public static final FqName f161577h;

    /* renamed from: i */
    public static final FqName f161578i;

    /* renamed from: j */
    public static final FqName f161579j;

    /* renamed from: k */
    public static final FqName f161580k;

    /* renamed from: l */
    public static final FqName f161581l;

    /* renamed from: m */
    public static final FqName f161582m;

    /* renamed from: n */
    public static final FqName f161583n;

    /* renamed from: o */
    public static final FqName f161584o;

    /* renamed from: p */
    public static final FqName f161585p;

    /* renamed from: q */
    public static final FqName f161586q;

    /* renamed from: r */
    public static final FqName f161587r;

    /* renamed from: s */
    public static final FqName f161588s;

    /* renamed from: t */
    public static final FqName f161589t;

    /* renamed from: u */
    public static final String f161590u;

    /* renamed from: v */
    public static final FqName f161591v;

    /* renamed from: w */
    public static final FqName f161592w;

    static {
        FqName fqName = new FqName("kotlin.Metadata");
        f161570a = fqName;
        f161571b = "L" + JvmClassName.m128920c(fqName).m128924f() + ";";
        f161572c = Name.m127885m("value");
        f161573d = new FqName(Target.class.getName());
        f161574e = new FqName(ElementType.class.getName());
        f161575f = new FqName(Retention.class.getName());
        f161576g = new FqName(RetentionPolicy.class.getName());
        f161577h = new FqName(Deprecated.class.getName());
        f161578i = new FqName(Documented.class.getName());
        f161579j = new FqName("java.lang.annotation.Repeatable");
        f161580k = new FqName(Override.class.getName());
        f161581l = new FqName("org.jetbrains.annotations.NotNull");
        f161582m = new FqName("org.jetbrains.annotations.Nullable");
        f161583n = new FqName("org.jetbrains.annotations.Mutable");
        f161584o = new FqName("org.jetbrains.annotations.ReadOnly");
        f161585p = new FqName("kotlin.annotations.jvm.ReadOnly");
        f161586q = new FqName("kotlin.annotations.jvm.Mutable");
        f161587r = new FqName("kotlin.jvm.PurelyImplements");
        f161588s = new FqName("kotlin.jvm.internal");
        FqName fqName2 = new FqName("kotlin.jvm.internal.SerializedIr");
        f161589t = fqName2;
        f161590u = "L" + JvmClassName.m128920c(fqName2).m128924f() + ";";
        f161591v = new FqName("kotlin.jvm.internal.EnhancedNullability");
        f161592w = new FqName("kotlin.jvm.internal.EnhancedMutability");
    }
}
