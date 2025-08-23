package ij3;

import kj3.InterfaceC40600f;

/* compiled from: MapperFeature.java */
/* renamed from: ij3.p */
/* loaded from: classes10.dex */
public enum EnumC34827p implements InterfaceC40600f {
    USE_ANNOTATIONS(true),
    USE_GETTERS_AS_SETTERS(true),
    PROPAGATE_TRANSIENT_MARKER(false),
    AUTO_DETECT_CREATORS(true),
    AUTO_DETECT_FIELDS(true),
    AUTO_DETECT_GETTERS(true),
    AUTO_DETECT_IS_GETTERS(true),
    AUTO_DETECT_SETTERS(true),
    REQUIRE_SETTERS_FOR_GETTERS(false),
    ALLOW_FINAL_FIELDS_AS_MUTATORS(true),
    INFER_PROPERTY_MUTATORS(true),
    INFER_CREATOR_FROM_CONSTRUCTOR_PROPERTIES(true),
    ALLOW_VOID_VALUED_PROPERTIES(false),
    CAN_OVERRIDE_ACCESS_MODIFIERS(true),
    OVERRIDE_PUBLIC_ACCESS_MODIFIERS(true),
    USE_STATIC_TYPING(false),
    USE_BASE_TYPE_AS_DEFAULT_IMPL(false),
    INFER_BUILDER_TYPE_BINDINGS(true),
    DEFAULT_VIEW_INCLUSION(true),
    SORT_PROPERTIES_ALPHABETICALLY(false),
    SORT_CREATOR_PROPERTIES_FIRST(true),
    ACCEPT_CASE_INSENSITIVE_PROPERTIES(false),
    ACCEPT_CASE_INSENSITIVE_ENUMS(false),
    ACCEPT_CASE_INSENSITIVE_VALUES(false),
    USE_WRAPPER_NAME_AS_PROPERTY_NAME(false),
    USE_STD_BEAN_NAMING(false),
    ALLOW_EXPLICIT_PROPERTY_RENAMING(false),
    ALLOW_COERCION_OF_SCALARS(true),
    IGNORE_DUPLICATE_MODULE_REGISTRATIONS(true),
    IGNORE_MERGE_FOR_UNMERGEABLE(true),
    BLOCK_UNSAFE_POLYMORPHIC_BASE_TYPES(false),
    APPLY_DEFAULT_VALUES(true);


    /* renamed from: d */
    public final boolean f132453d;

    /* renamed from: e */
    public final long f132454e = 1 << ordinal();

    EnumC34827p(boolean z14) {
        this.f132453d = z14;
    }

    /* renamed from: i */
    public static long m104083i() {
        long jM104085m = 0;
        for (EnumC34827p enumC34827p : values()) {
            if (enumC34827p.mo104016b()) {
                jM104085m |= enumC34827p.m104085m();
            }
        }
        return jM104085m;
    }

    @Override // kj3.InterfaceC40600f
    @Deprecated
    /* renamed from: a */
    public int mo104015a() {
        return (int) this.f132454e;
    }

    @Override // kj3.InterfaceC40600f
    /* renamed from: b */
    public boolean mo104016b() {
        return this.f132453d;
    }

    /* renamed from: l */
    public boolean m104084l(long j14) {
        return (j14 & this.f132454e) != 0;
    }

    /* renamed from: m */
    public long m104085m() {
        return this.f132454e;
    }
}
