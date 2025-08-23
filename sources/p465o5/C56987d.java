package p465o5;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.C4165a;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4185e0;
import androidx.media3.exoplayer.hls.HlsTrackMetadataEntry;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import nm3.AbstractC55507l0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p200e5.C24020q;
import p200e5.C24025v;
import p202e7.C24255b;
import p202e7.C24261e;
import p202e7.C24267h;
import p202e7.C24268h0;
import p202e7.C24271j;
import p425m5.C46288v3;
import p565r6.C63714f;
import p597s6.C67937g;
import p664v6.C77299h;
import p664v6.InterfaceC77309r;
import qm3.C62655e;

/* compiled from: DefaultHlsExtractorFactory.java */
/* renamed from: o5.d */
/* loaded from: classes.dex */
public final class C56987d implements InterfaceC56991h {

    /* renamed from: f */
    public static final int[] f225768f = {8, 13, 11, 2, 0, 1, 7};

    /* renamed from: b */
    public final int f225769b;

    /* renamed from: c */
    public InterfaceC77309r.a f225770c;

    /* renamed from: d */
    public boolean f225771d;

    /* renamed from: e */
    public final boolean f225772e;

    public C56987d() {
        this(0, true);
    }

    /* renamed from: e */
    public static void m177661e(int i14, List<Integer> list) {
        if (C62655e.m194983g(f225768f, i14) == -1 || list.contains(Integer.valueOf(i14))) {
            return;
        }
        list.add(Integer.valueOf(i14));
    }

    /* renamed from: h */
    public static C67937g m177662h(InterfaceC77309r.a aVar, boolean z14, C4185e0 c4185e0, C4165a c4165a, List<C4165a> list) {
        int i14 = m177664k(c4165a) ? 4 : 0;
        if (!z14) {
            aVar = InterfaceC77309r.a.f314111a;
            i14 |= 32;
        }
        InterfaceC77309r.a aVar2 = aVar;
        int i15 = i14;
        if (list == null) {
            list = AbstractC55507l0.m172888A();
        }
        return new C67937g(aVar2, i15, c4185e0, null, list, null);
    }

    /* renamed from: i */
    public static C24268h0 m177663i(int i14, boolean z14, C4165a c4165a, List<C4165a> list, C4185e0 c4185e0, InterfaceC77309r.a aVar, boolean z15) {
        int i15;
        int i16 = i14 | 16;
        if (list != null) {
            i16 = i14 | 48;
        } else {
            list = z14 ? Collections.singletonList(new C4165a.b().m18931i0("application/cea-608").m18904H()) : Collections.EMPTY_LIST;
        }
        String str = c4165a.f22773i;
        if (!TextUtils.isEmpty(str)) {
            if (!C24025v.m70750b(str, "audio/mp4a-latm")) {
                i16 |= 2;
            }
            if (!C24025v.m70750b(str, "video/avc")) {
                i16 |= 4;
            }
        }
        if (z15) {
            i15 = 0;
        } else {
            aVar = InterfaceC77309r.a.f314111a;
            i15 = 1;
        }
        return new C24268h0(2, i15, aVar, c4185e0, new C24271j(i16, list), 112800);
    }

    /* renamed from: k */
    public static boolean m177664k(C4165a c4165a) {
        Metadata metadata = c4165a.f22774j;
        if (metadata == null) {
            return false;
        }
        for (int i14 = 0; i14 < metadata.m18845e(); i14++) {
            if (metadata.m18844d(i14) instanceof HlsTrackMetadataEntry) {
                return !((HlsTrackMetadataEntry) r2).f23968f.isEmpty();
            }
        }
        return false;
    }

    /* renamed from: m */
    public static boolean m177665m(InterfaceC6091q interfaceC6091q, InterfaceC6093r interfaceC6093r) throws IOException {
        try {
            boolean zMo21121g = interfaceC6091q.mo21121g(interfaceC6093r);
            interfaceC6093r.mo26885j();
            return zMo21121g;
        } catch (EOFException unused) {
            interfaceC6093r.mo26885j();
            return false;
        } catch (Throwable th4) {
            interfaceC6093r.mo26885j();
            throw th4;
        }
    }

    @Override // p465o5.InterfaceC56991h
    /* renamed from: c */
    public C4165a mo177668c(C4165a c4165a) {
        String str;
        if (!this.f225771d || !this.f225770c.mo242584a(c4165a)) {
            return c4165a;
        }
        C4165a.b bVarM18912P = c4165a.m18866a().m18931i0("application/x-media3-cues").m18912P(this.f225770c.mo242585b(c4165a));
        StringBuilder sb4 = new StringBuilder();
        sb4.append(c4165a.f22776l);
        if (c4165a.f22773i != null) {
            str = " " + c4165a.f22773i;
        } else {
            str = "";
        }
        sb4.append(str);
        return bVarM18912P.m18908L(sb4.toString()).m18935m0(Long.MAX_VALUE).m18904H();
    }

    @Override // p465o5.InterfaceC56991h
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C56985b mo177669d(Uri uri, C4165a c4165a, List<C4165a> list, C4185e0 c4185e0, Map<String, List<String>> map, InterfaceC6093r interfaceC6093r, C46288v3 c46288v3) throws IOException {
        int iM70673a = C24020q.m70673a(c4165a.f22776l);
        int iM70674b = C24020q.m70674b(map);
        int iM70675c = C24020q.m70675c(uri);
        int[] iArr = f225768f;
        ArrayList arrayList = new ArrayList(iArr.length);
        m177661e(iM70673a, arrayList);
        m177661e(iM70674b, arrayList);
        m177661e(iM70675c, arrayList);
        int i14 = 0;
        for (int i15 : iArr) {
            m177661e(i15, arrayList);
        }
        interfaceC6093r.mo26885j();
        InterfaceC6091q interfaceC6091q = null;
        while (i14 < arrayList.size()) {
            int iIntValue = ((Integer) arrayList.get(i14)).intValue();
            ArrayList arrayList2 = arrayList;
            InterfaceC6091q interfaceC6091q2 = (InterfaceC6091q) C4176a.m19074e(m177671g(iIntValue, c4165a, list, c4185e0));
            if (m177665m(interfaceC6091q2, interfaceC6093r)) {
                return new C56985b(interfaceC6091q2, c4165a, c4185e0, this.f225770c, this.f225771d);
            }
            if (interfaceC6091q == null && (iIntValue == iM70673a || iIntValue == iM70674b || iIntValue == iM70675c || iIntValue == 11)) {
                interfaceC6091q = interfaceC6091q2;
            }
            i14++;
            arrayList = arrayList2;
        }
        return new C56985b((InterfaceC6091q) C4176a.m19074e(interfaceC6091q), c4165a, c4185e0, this.f225770c, this.f225771d);
    }

    @SuppressLint({"SwitchIntDef"})
    /* renamed from: g */
    public final InterfaceC6091q m177671g(int i14, C4165a c4165a, List<C4165a> list, C4185e0 c4185e0) {
        if (i14 == 0) {
            return new C24255b();
        }
        if (i14 == 1) {
            return new C24261e();
        }
        if (i14 == 2) {
            return new C24267h();
        }
        if (i14 == 7) {
            return new C63714f(0, 0L);
        }
        if (i14 == 8) {
            return m177662h(this.f225770c, this.f225771d, c4185e0, c4165a, list);
        }
        if (i14 == 11) {
            return m177663i(this.f225769b, this.f225772e, c4165a, list, c4185e0, this.f225770c, this.f225771d);
        }
        if (i14 != 13) {
            return null;
        }
        return new C57003t(c4165a.f22767c, c4185e0, this.f225770c, this.f225771d);
    }

    @Override // p465o5.InterfaceC56991h
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public C56987d mo177667b(boolean z14) {
        this.f225771d = z14;
        return this;
    }

    @Override // p465o5.InterfaceC56991h
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C56987d mo177666a(InterfaceC77309r.a aVar) {
        this.f225770c = aVar;
        return this;
    }

    public C56987d(int i14, boolean z14) {
        this.f225769b = i14;
        this.f225772e = z14;
        this.f225770c = new C77299h();
    }
}
