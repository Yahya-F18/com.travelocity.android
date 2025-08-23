package ej0;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* compiled from: PropagationStyle.java */
@Deprecated
/* renamed from: ej0.s */
/* loaded from: classes17.dex */
public enum EnumC24948s {
    DATADOG(EnumC24951v.DATADOG),
    B3(EnumC24951v.B3SINGLE, EnumC24951v.B3MULTI),
    HAYSTACK(EnumC24951v.HAYSTACK),
    XRAY(EnumC24951v.XRAY);


    /* renamed from: d */
    public final List<EnumC24951v> f89729d;

    EnumC24948s(EnumC24951v... enumC24951vArr) {
        this.f89729d = Collections.unmodifiableList(Arrays.asList(enumC24951vArr));
    }

    /* renamed from: i */
    public static EnumC24948s m74087i(String str) {
        return valueOf(str.toUpperCase(Locale.US).trim());
    }

    /* renamed from: b */
    public List<EnumC24951v> m74088b() {
        return this.f89729d;
    }
}
