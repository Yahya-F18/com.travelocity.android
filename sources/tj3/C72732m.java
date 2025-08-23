package tj3;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import ij3.AbstractC34816e;
import ij3.AbstractC34821j;
import java.io.IOException;
import kj3.AbstractC40607m;
import sj3.AbstractC68907c;
import zj3.C87928o;

/* compiled from: MinimalClassNameIdResolver.java */
/* renamed from: tj3.m */
/* loaded from: classes10.dex */
public class C72732m extends C72730k {

    /* renamed from: d */
    public final String f293631d;

    /* renamed from: e */
    public final String f293632e;

    public C72732m(AbstractC34821j abstractC34821j, C87928o c87928o, AbstractC68907c abstractC68907c) {
        super(abstractC34821j, c87928o, abstractC68907c);
        String name = abstractC34821j.m104054r().getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            this.f293631d = "";
            this.f293632e = TypeaheadConstants.DOT_VALUE;
        } else {
            this.f293632e = name.substring(0, iLastIndexOf + 1);
            this.f293631d = name.substring(0, iLastIndexOf);
        }
    }

    /* renamed from: j */
    public static C72732m m229091j(AbstractC34821j abstractC34821j, AbstractC40607m<?> abstractC40607m, AbstractC68907c abstractC68907c) {
        return new C72732m(abstractC34821j, abstractC40607m.m121984A(), abstractC68907c);
    }

    @Override // tj3.C72730k, sj3.InterfaceC68910f
    /* renamed from: a */
    public String mo215304a(Object obj) {
        String name = obj.getClass().getName();
        return name.startsWith(this.f293632e) ? name.substring(this.f293632e.length() - 1) : name;
    }

    @Override // tj3.C72730k
    /* renamed from: h */
    public AbstractC34821j mo229090h(String str, AbstractC34816e abstractC34816e) throws IOException {
        if (str.startsWith(TypeaheadConstants.DOT_VALUE)) {
            StringBuilder sb4 = new StringBuilder(str.length() + this.f293631d.length());
            if (this.f293631d.isEmpty()) {
                sb4.append(str.substring(1));
            } else {
                sb4.append(this.f293631d);
                sb4.append(str);
            }
            str = sb4.toString();
        }
        return super.mo229090h(str, abstractC34816e);
    }
}
