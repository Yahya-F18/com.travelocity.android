package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: KotlinTarget.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class KotlinTarget {

    /* renamed from: H0 */
    public static final /* synthetic */ KotlinTarget[] f161103H0;

    /* renamed from: I0 */
    public static final /* synthetic */ EnumEntries f161105I0;

    /* renamed from: f */
    @NotNull
    public static final Companion f161123f;

    /* renamed from: g */
    @NotNull
    public static final HashMap<String, KotlinTarget> f161124g;

    /* renamed from: h */
    @NotNull
    public static final Set<KotlinTarget> f161125h;

    /* renamed from: i */
    @NotNull
    public static final Set<KotlinTarget> f161126i;

    /* renamed from: j */
    @NotNull
    public static final List<KotlinTarget> f161127j;

    /* renamed from: k */
    @NotNull
    public static final List<KotlinTarget> f161128k;

    /* renamed from: l */
    @NotNull
    public static final List<KotlinTarget> f161129l;

    /* renamed from: m */
    @NotNull
    public static final List<KotlinTarget> f161130m;

    /* renamed from: n */
    @NotNull
    public static final List<KotlinTarget> f161131n;

    /* renamed from: o */
    @NotNull
    public static final List<KotlinTarget> f161132o;

    /* renamed from: p */
    @NotNull
    public static final List<KotlinTarget> f161133p;

    /* renamed from: q */
    @NotNull
    public static final List<KotlinTarget> f161134q;

    /* renamed from: r */
    @NotNull
    public static final List<KotlinTarget> f161135r;

    /* renamed from: s */
    @NotNull
    public static final List<KotlinTarget> f161136s;

    /* renamed from: t */
    @NotNull
    public static final List<KotlinTarget> f161137t;

    /* renamed from: u */
    @NotNull
    public static final List<KotlinTarget> f161138u;

    /* renamed from: v */
    @NotNull
    public static final Map<AnnotationUseSiteTarget, KotlinTarget> f161140v;

    /* renamed from: d */
    @NotNull
    public final String f161150d;

    /* renamed from: e */
    public final boolean f161151e;

    /* renamed from: w */
    public static final KotlinTarget f161142w = new KotlinTarget("CLASS", 0, "class", false, 2, null);

    /* renamed from: x */
    public static final KotlinTarget f161144x = new KotlinTarget("ANNOTATION_CLASS", 1, "annotation class", false, 2, null);

    /* renamed from: y */
    public static final KotlinTarget f161146y = new KotlinTarget("TYPE_PARAMETER", 2, "type parameter", false);

    /* renamed from: z */
    public static final KotlinTarget f161148z = new KotlinTarget("PROPERTY", 3, "property", false, 2, null);

    /* renamed from: A */
    public static final KotlinTarget f161088A = new KotlinTarget("FIELD", 4, "field", false, 2, null);

    /* renamed from: B */
    public static final KotlinTarget f161090B = new KotlinTarget("LOCAL_VARIABLE", 5, "local variable", false, 2, null);

    /* renamed from: C */
    public static final KotlinTarget f161092C = new KotlinTarget("VALUE_PARAMETER", 6, "value parameter", false, 2, null);

    /* renamed from: D */
    public static final KotlinTarget f161094D = new KotlinTarget("CONSTRUCTOR", 7, "constructor", false, 2, null);

    /* renamed from: E */
    public static final KotlinTarget f161096E = new KotlinTarget("FUNCTION", 8, "function", false, 2, null);

    /* renamed from: F */
    public static final KotlinTarget f161098F = new KotlinTarget("PROPERTY_GETTER", 9, "getter", false, 2, null);

    /* renamed from: G */
    public static final KotlinTarget f161100G = new KotlinTarget("PROPERTY_SETTER", 10, "setter", false, 2, null);

    /* renamed from: H */
    public static final KotlinTarget f161102H = new KotlinTarget("TYPE", 11, "type usage", false);

    /* renamed from: I */
    public static final KotlinTarget f161104I = new KotlinTarget("EXPRESSION", 12, "expression", false);

    /* renamed from: J */
    public static final KotlinTarget f161106J = new KotlinTarget("FILE", 13, "file", false);

    /* renamed from: K */
    public static final KotlinTarget f161107K = new KotlinTarget("TYPEALIAS", 14, "typealias", false);

    /* renamed from: L */
    public static final KotlinTarget f161108L = new KotlinTarget("TYPE_PROJECTION", 15, "type projection", false);

    /* renamed from: M */
    public static final KotlinTarget f161109M = new KotlinTarget("STAR_PROJECTION", 16, "star projection", false);

    /* renamed from: N */
    public static final KotlinTarget f161110N = new KotlinTarget("PROPERTY_PARAMETER", 17, "property constructor parameter", false);

    /* renamed from: O */
    public static final KotlinTarget f161111O = new KotlinTarget("CLASS_ONLY", 18, "class", false);

    /* renamed from: P */
    public static final KotlinTarget f161112P = new KotlinTarget("OBJECT", 19, "object", false);

    /* renamed from: Q */
    public static final KotlinTarget f161113Q = new KotlinTarget("STANDALONE_OBJECT", 20, "standalone object", false);

    /* renamed from: R */
    public static final KotlinTarget f161114R = new KotlinTarget("COMPANION_OBJECT", 21, "companion object", false);

    /* renamed from: S */
    public static final KotlinTarget f161115S = new KotlinTarget("INTERFACE", 22, "interface", false);

    /* renamed from: T */
    public static final KotlinTarget f161116T = new KotlinTarget("ENUM_CLASS", 23, "enum class", false);

    /* renamed from: U */
    public static final KotlinTarget f161117U = new KotlinTarget("ENUM_ENTRY", 24, "enum entry", false);

    /* renamed from: V */
    public static final KotlinTarget f161118V = new KotlinTarget("LOCAL_CLASS", 25, "local class", false);

    /* renamed from: W */
    public static final KotlinTarget f161119W = new KotlinTarget("LOCAL_FUNCTION", 26, "local function", false);

    /* renamed from: X */
    public static final KotlinTarget f161120X = new KotlinTarget("MEMBER_FUNCTION", 27, "member function", false);

    /* renamed from: Y */
    public static final KotlinTarget f161121Y = new KotlinTarget("TOP_LEVEL_FUNCTION", 28, "top level function", false);

    /* renamed from: Z */
    public static final KotlinTarget f161122Z = new KotlinTarget("MEMBER_PROPERTY", 29, "member property", false);

    /* renamed from: u0 */
    public static final KotlinTarget f161139u0 = new KotlinTarget("MEMBER_PROPERTY_WITH_BACKING_FIELD", 30, "member property with backing field", false);

    /* renamed from: v0 */
    public static final KotlinTarget f161141v0 = new KotlinTarget("MEMBER_PROPERTY_WITH_DELEGATE", 31, "member property with delegate", false);

    /* renamed from: w0 */
    public static final KotlinTarget f161143w0 = new KotlinTarget("MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE", 32, "member property without backing field or delegate", false);

    /* renamed from: x0 */
    public static final KotlinTarget f161145x0 = new KotlinTarget("TOP_LEVEL_PROPERTY", 33, "top level property", false);

    /* renamed from: y0 */
    public static final KotlinTarget f161147y0 = new KotlinTarget("TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD", 34, "top level property with backing field", false);

    /* renamed from: z0 */
    public static final KotlinTarget f161149z0 = new KotlinTarget("TOP_LEVEL_PROPERTY_WITH_DELEGATE", 35, "top level property with delegate", false);

    /* renamed from: A0 */
    public static final KotlinTarget f161089A0 = new KotlinTarget("TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE", 36, "top level property without backing field or delegate", false);

    /* renamed from: B0 */
    public static final KotlinTarget f161091B0 = new KotlinTarget("BACKING_FIELD", 37, "backing field", false, 2, null);

    /* renamed from: C0 */
    public static final KotlinTarget f161093C0 = new KotlinTarget("INITIALIZER", 38, "initializer", false);

    /* renamed from: D0 */
    public static final KotlinTarget f161095D0 = new KotlinTarget("DESTRUCTURING_DECLARATION", 39, "destructuring declaration", false);

    /* renamed from: E0 */
    public static final KotlinTarget f161097E0 = new KotlinTarget("LAMBDA_EXPRESSION", 40, "lambda expression", false);

    /* renamed from: F0 */
    public static final KotlinTarget f161099F0 = new KotlinTarget("ANONYMOUS_FUNCTION", 41, "anonymous function", false);

    /* renamed from: G0 */
    public static final KotlinTarget f161101G0 = new KotlinTarget("OBJECT_LITERAL", 42, "object literal", false);

    /* compiled from: KotlinTarget.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        KotlinTarget[] kotlinTargetArrM125025a = m125025a();
        f161103H0 = kotlinTargetArrM125025a;
        f161105I0 = EnumEntriesKt.m123683a(kotlinTargetArrM125025a);
        f161123f = new Companion(null);
        f161124g = new HashMap<>();
        for (KotlinTarget kotlinTarget : m125026b()) {
            f161124g.put(kotlinTarget.name(), kotlinTarget);
        }
        EnumEntries<KotlinTarget> enumEntriesM125026b = m125026b();
        ArrayList arrayList = new ArrayList();
        for (KotlinTarget kotlinTarget2 : enumEntriesM125026b) {
            if (kotlinTarget2.f161151e) {
                arrayList.add(kotlinTarget2);
            }
        }
        f161125h = CollectionsKt.m123362v1(arrayList);
        f161126i = CollectionsKt.m123362v1(m125026b());
        KotlinTarget kotlinTarget3 = f161144x;
        KotlinTarget kotlinTarget4 = f161142w;
        f161127j = C41063f.m123530q(kotlinTarget3, kotlinTarget4);
        f161128k = C41063f.m123530q(f161118V, kotlinTarget4);
        f161129l = C41063f.m123530q(f161111O, kotlinTarget4);
        KotlinTarget kotlinTarget5 = f161114R;
        KotlinTarget kotlinTarget6 = f161112P;
        f161130m = C41063f.m123530q(kotlinTarget5, kotlinTarget6, kotlinTarget4);
        f161131n = C41063f.m123530q(f161113Q, kotlinTarget6, kotlinTarget4);
        f161132o = C41063f.m123530q(f161115S, kotlinTarget4);
        f161133p = C41063f.m123530q(f161116T, kotlinTarget4);
        KotlinTarget kotlinTarget7 = f161117U;
        KotlinTarget kotlinTarget8 = f161148z;
        KotlinTarget kotlinTarget9 = f161088A;
        f161134q = C41063f.m123530q(kotlinTarget7, kotlinTarget8, kotlinTarget9);
        KotlinTarget kotlinTarget10 = f161100G;
        f161135r = C41062e.m123518e(kotlinTarget10);
        KotlinTarget kotlinTarget11 = f161098F;
        f161136s = C41062e.m123518e(kotlinTarget11);
        f161137t = C41062e.m123518e(f161096E);
        KotlinTarget kotlinTarget12 = f161106J;
        f161138u = C41062e.m123518e(kotlinTarget12);
        AnnotationUseSiteTarget annotationUseSiteTarget = AnnotationUseSiteTarget.f161059k;
        KotlinTarget kotlinTarget13 = f161092C;
        f161140v = C41077t.m123594n(TuplesKt.m122991a(annotationUseSiteTarget, kotlinTarget13), TuplesKt.m122991a(AnnotationUseSiteTarget.f161053e, kotlinTarget9), TuplesKt.m122991a(AnnotationUseSiteTarget.f161055g, kotlinTarget8), TuplesKt.m122991a(AnnotationUseSiteTarget.f161054f, kotlinTarget12), TuplesKt.m122991a(AnnotationUseSiteTarget.f161056h, kotlinTarget11), TuplesKt.m122991a(AnnotationUseSiteTarget.f161057i, kotlinTarget10), TuplesKt.m122991a(AnnotationUseSiteTarget.f161058j, kotlinTarget13), TuplesKt.m122991a(AnnotationUseSiteTarget.f161060l, kotlinTarget13), TuplesKt.m122991a(AnnotationUseSiteTarget.f161061m, kotlinTarget9));
    }

    public KotlinTarget(String str, int i14, String str2, boolean z14) {
        this.f161150d = str2;
        this.f161151e = z14;
    }

    /* renamed from: a */
    public static final /* synthetic */ KotlinTarget[] m125025a() {
        return new KotlinTarget[]{f161142w, f161144x, f161146y, f161148z, f161088A, f161090B, f161092C, f161094D, f161096E, f161098F, f161100G, f161102H, f161104I, f161106J, f161107K, f161108L, f161109M, f161110N, f161111O, f161112P, f161113Q, f161114R, f161115S, f161116T, f161117U, f161118V, f161119W, f161120X, f161121Y, f161122Z, f161139u0, f161141v0, f161143w0, f161145x0, f161147y0, f161149z0, f161089A0, f161091B0, f161093C0, f161095D0, f161097E0, f161099F0, f161101G0};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<KotlinTarget> m125026b() {
        return f161105I0;
    }

    public static KotlinTarget valueOf(String str) {
        return (KotlinTarget) Enum.valueOf(KotlinTarget.class, str);
    }

    public static KotlinTarget[] values() {
        return (KotlinTarget[]) f161103H0.clone();
    }

    public /* synthetic */ KotlinTarget(String str, int i14, String str2, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14, str2, (i15 & 2) != 0 ? true : z14);
    }
}
