package ij3;

import kj3.InterfaceC40600f;

/* compiled from: SerializationFeature.java */
/* renamed from: ij3.z */
/* loaded from: classes10.dex */
public enum EnumC34837z implements InterfaceC40600f {
    WRAP_ROOT_VALUE(false),
    INDENT_OUTPUT(false),
    FAIL_ON_EMPTY_BEANS(true),
    FAIL_ON_SELF_REFERENCES(true),
    WRAP_EXCEPTIONS(true),
    FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS(true),
    WRITE_SELF_REFERENCES_AS_NULL(false),
    CLOSE_CLOSEABLE(false),
    FLUSH_AFTER_WRITE_VALUE(true),
    WRITE_DATES_AS_TIMESTAMPS(true),
    WRITE_DATE_KEYS_AS_TIMESTAMPS(false),
    WRITE_DATES_WITH_ZONE_ID(false),
    WRITE_DATES_WITH_CONTEXT_TIME_ZONE(true),
    WRITE_DURATIONS_AS_TIMESTAMPS(true),
    WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS(false),
    WRITE_ENUMS_USING_TO_STRING(false),
    WRITE_ENUMS_USING_INDEX(false),
    WRITE_ENUM_KEYS_USING_INDEX(false),
    WRITE_NULL_MAP_VALUES(true),
    WRITE_EMPTY_JSON_ARRAYS(true),
    WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED(false),
    WRITE_BIGDECIMAL_AS_PLAIN(false),
    WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS(true),
    ORDER_MAP_ENTRIES_BY_KEYS(false),
    EAGER_SERIALIZER_FETCH(true),
    USE_EQUALITY_FOR_OBJECT_ID(false);


    /* renamed from: d */
    public final boolean f132554d;

    /* renamed from: e */
    public final int f132555e = 1 << ordinal();

    EnumC34837z(boolean z14) {
        this.f132554d = z14;
    }

    @Override // kj3.InterfaceC40600f
    /* renamed from: a */
    public int mo104015a() {
        return this.f132555e;
    }

    @Override // kj3.InterfaceC40600f
    /* renamed from: b */
    public boolean mo104016b() {
        return this.f132554d;
    }

    /* renamed from: i */
    public boolean m104214i(int i14) {
        return (this.f132555e & i14) != 0;
    }
}
