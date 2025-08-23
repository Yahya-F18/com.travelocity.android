package ej0;

import java.util.Locale;

/* compiled from: TracePropagationStyle.java */
/* renamed from: ej0.v */
/* loaded from: classes17.dex */
public enum EnumC24951v {
    DATADOG,
    B3SINGLE,
    B3MULTI,
    HAYSTACK,
    XRAY,
    TRACECONTEXT,
    NONE;


    /* renamed from: d */
    public String f89744d;

    /* renamed from: b */
    public static EnumC24951v m74091b(String str) {
        String strReplace = str.toUpperCase(Locale.US).replace(' ', '_');
        strReplace.getClass();
        return !strReplace.equals("B3_SINGLE_HEADER") ? !strReplace.equals("B3") ? valueOf(strReplace) : B3MULTI : B3SINGLE;
    }

    @Override // java.lang.Enum
    public String toString() {
        String str = this.f89744d;
        if (str != null) {
            return str;
        }
        String strReplace = name().toLowerCase(Locale.ROOT).replace('_', ' ');
        this.f89744d = strReplace;
        return strReplace;
    }
}
