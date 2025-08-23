package hs3;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;

/* compiled from: Format.java */
/* renamed from: hs3.a */
/* loaded from: classes11.dex */
public interface InterfaceC32968a<C> {

    /* compiled from: Format.java */
    /* renamed from: hs3.a$a */
    public static final class a<C> implements InterfaceC32968a<C> {

        /* renamed from: b */
        public static final InterfaceC32968a<Object> f124290b = new a("TEXT_MAP");

        /* renamed from: c */
        public static final InterfaceC32968a<InterfaceC32971d> f124291c = new a("TEXT_MAP_INJECT");

        /* renamed from: d */
        public static final InterfaceC32968a<InterfaceC32969b> f124292d = new a("TEXT_MAP_EXTRACT");

        /* renamed from: e */
        public static final InterfaceC32968a<Object> f124293e = new a("HTTP_HEADERS");

        /* renamed from: f */
        public static final InterfaceC32968a<Object> f124294f = new a("BINARY");

        /* renamed from: g */
        public static final InterfaceC32968a<Object> f124295g = new a("BINARY_INJECT");

        /* renamed from: h */
        public static final InterfaceC32968a<Object> f124296h = new a("BINARY_EXTRACT");

        /* renamed from: a */
        public final String f124297a;

        public a(String str) {
            this.f124297a = str;
        }

        public String toString() {
            return a.class.getSimpleName() + TypeaheadConstants.DOT_VALUE + this.f124297a;
        }
    }
}
