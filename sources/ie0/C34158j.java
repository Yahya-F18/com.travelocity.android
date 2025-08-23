package ie0;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.TypeAheadRepository;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: LazyHeaders.java */
/* renamed from: ie0.j */
/* loaded from: classes17.dex */
public final class C34158j implements InterfaceC34156h {

    /* renamed from: c */
    public final Map<String, List<InterfaceC34157i>> f129706c;

    /* renamed from: d */
    public volatile Map<String, String> f129707d;

    /* compiled from: LazyHeaders.java */
    /* renamed from: ie0.j$a */
    public static final class a {

        /* renamed from: d */
        public static final String f129708d;

        /* renamed from: e */
        public static final Map<String, List<InterfaceC34157i>> f129709e;

        /* renamed from: a */
        public boolean f129710a = true;

        /* renamed from: b */
        public Map<String, List<InterfaceC34157i>> f129711b = f129709e;

        /* renamed from: c */
        public boolean f129712c = true;

        static {
            String strM101782b = m101782b();
            f129708d = strM101782b;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strM101782b)) {
                map.put("User-Agent", Collections.singletonList(new b(strM101782b)));
            }
            f129709e = Collections.unmodifiableMap(map);
        }

        /* renamed from: b */
        public static String m101782b() {
            String property = System.getProperty(TypeAheadRepository.OS_AGENT_KEY);
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb4 = new StringBuilder(property.length());
            for (int i14 = 0; i14 < length; i14++) {
                char cCharAt = property.charAt(i14);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb4.append(cCharAt);
                } else {
                    sb4.append('?');
                }
            }
            return sb4.toString();
        }

        /* renamed from: a */
        public C34158j m101783a() {
            this.f129710a = true;
            return new C34158j(this.f129711b);
        }
    }

    /* compiled from: LazyHeaders.java */
    /* renamed from: ie0.j$b */
    public static final class b implements InterfaceC34157i {

        /* renamed from: a */
        @NonNull
        public final String f129713a;

        public b(@NonNull String str) {
            this.f129713a = str;
        }

        @Override // ie0.InterfaceC34157i
        /* renamed from: a */
        public String mo101779a() {
            return this.f129713a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f129713a.equals(((b) obj).f129713a);
            }
            return false;
        }

        public int hashCode() {
            return this.f129713a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f129713a + "'}";
        }
    }

    public C34158j(Map<String, List<InterfaceC34157i>> map) {
        this.f129706c = Collections.unmodifiableMap(map);
    }

    @Override // ie0.InterfaceC34156h
    /* renamed from: a */
    public Map<String, String> mo101778a() {
        if (this.f129707d == null) {
            synchronized (this) {
                try {
                    if (this.f129707d == null) {
                        this.f129707d = Collections.unmodifiableMap(m101781c());
                    }
                } finally {
                }
            }
        }
        return this.f129707d;
    }

    @NonNull
    /* renamed from: b */
    public final String m101780b(@NonNull List<InterfaceC34157i> list) {
        StringBuilder sb4 = new StringBuilder();
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            String strMo101779a = list.get(i14).mo101779a();
            if (!TextUtils.isEmpty(strMo101779a)) {
                sb4.append(strMo101779a);
                if (i14 != list.size() - 1) {
                    sb4.append(',');
                }
            }
        }
        return sb4.toString();
    }

    /* renamed from: c */
    public final Map<String, String> m101781c() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<InterfaceC34157i>> entry : this.f129706c.entrySet()) {
            String strM101780b = m101780b(entry.getValue());
            if (!TextUtils.isEmpty(strM101780b)) {
                map.put(entry.getKey(), strM101780b);
            }
        }
        return map;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C34158j) {
            return this.f129706c.equals(((C34158j) obj).f129706c);
        }
        return false;
    }

    public int hashCode() {
        return this.f129706c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f129706c + '}';
    }
}
