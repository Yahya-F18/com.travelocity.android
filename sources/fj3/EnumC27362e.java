package fj3;

import bj3.AbstractC6657h;
import hj3.InterfaceC32264h;

/* compiled from: JsonReadFeature.java */
/* renamed from: fj3.e */
/* loaded from: classes9.dex */
public enum EnumC27362e implements InterfaceC32264h {
    ALLOW_JAVA_COMMENTS(false, AbstractC6657h.a.ALLOW_COMMENTS),
    ALLOW_YAML_COMMENTS(false, AbstractC6657h.a.ALLOW_YAML_COMMENTS),
    ALLOW_SINGLE_QUOTES(false, AbstractC6657h.a.ALLOW_SINGLE_QUOTES),
    ALLOW_UNQUOTED_FIELD_NAMES(false, AbstractC6657h.a.ALLOW_UNQUOTED_FIELD_NAMES),
    ALLOW_UNESCAPED_CONTROL_CHARS(false, AbstractC6657h.a.ALLOW_UNQUOTED_CONTROL_CHARS),
    ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER(false, AbstractC6657h.a.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER),
    ALLOW_LEADING_ZEROS_FOR_NUMBERS(false, AbstractC6657h.a.ALLOW_NUMERIC_LEADING_ZEROS),
    ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS(false, AbstractC6657h.a.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS),
    ALLOW_NON_NUMERIC_NUMBERS(false, AbstractC6657h.a.ALLOW_NON_NUMERIC_NUMBERS),
    ALLOW_MISSING_VALUES(false, AbstractC6657h.a.ALLOW_MISSING_VALUES),
    ALLOW_TRAILING_COMMA(false, AbstractC6657h.a.ALLOW_TRAILING_COMMA);


    /* renamed from: d */
    public final boolean f100641d;

    /* renamed from: e */
    public final int f100642e = 1 << ordinal();

    /* renamed from: f */
    public final AbstractC6657h.a f100643f;

    EnumC27362e(boolean z14, AbstractC6657h.a aVar) {
        this.f100641d = z14;
        this.f100643f = aVar;
    }

    @Override // hj3.InterfaceC32264h
    /* renamed from: a */
    public int mo28879a() {
        return this.f100642e;
    }

    @Override // hj3.InterfaceC32264h
    /* renamed from: b */
    public boolean mo28880b() {
        return this.f100641d;
    }

    /* renamed from: i */
    public AbstractC6657h.a m81344i() {
        return this.f100643f;
    }
}
