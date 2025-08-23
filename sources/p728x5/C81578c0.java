package p728x5;

import android.os.SystemClock;
import androidx.media3.exoplayer.upstream.InterfaceC4462b;
import java.util.Arrays;
import java.util.List;
import nm3.AbstractC55507l0;
import p200e5.C24000c0;
import p200e5.C24006f0;
import p632u5.C74788i0;
import p728x5.AbstractC81574a0;

/* compiled from: TrackSelectionUtil.java */
/* renamed from: x5.c0 */
/* loaded from: classes.dex */
public final class C81578c0 {
    /* renamed from: a */
    public static C24006f0 m258308a(AbstractC81574a0.a aVar, List<? extends InterfaceC81576b0>[] listArr) {
        boolean z14;
        AbstractC55507l0.a aVar2 = new AbstractC55507l0.a();
        for (int i14 = 0; i14 < aVar.m258301d(); i14++) {
            C74788i0 c74788i0M258303f = aVar.m258303f(i14);
            List<? extends InterfaceC81576b0> list = listArr[i14];
            for (int i15 = 0; i15 < c74788i0M258303f.f302374a; i15++) {
                C24000c0 c24000c0M235076b = c74788i0M258303f.m235076b(i15);
                boolean z15 = aVar.m258298a(i14, i15, false) != 0;
                int i16 = c24000c0M235076b.f84345a;
                int[] iArr = new int[i16];
                boolean[] zArr = new boolean[i16];
                for (int i17 = 0; i17 < c24000c0M235076b.f84345a; i17++) {
                    iArr[i17] = aVar.m258304g(i14, i15, i17);
                    int i18 = 0;
                    while (true) {
                        if (i18 >= list.size()) {
                            z14 = false;
                            break;
                        }
                        InterfaceC81576b0 interfaceC81576b0 = list.get(i18);
                        if (interfaceC81576b0.mo21193h().equals(c24000c0M235076b) && interfaceC81576b0.mo21192g(i17) != -1) {
                            z14 = true;
                            break;
                        }
                        i18++;
                    }
                    zArr[i17] = z14;
                }
                aVar2.mo172869a(new C24006f0.a(c24000c0M235076b, z15, iArr, zArr));
            }
        }
        C74788i0 c74788i0M258305h = aVar.m258305h();
        for (int i19 = 0; i19 < c74788i0M258305h.f302374a; i19++) {
            C24000c0 c24000c0M235076b2 = c74788i0M258305h.m235076b(i19);
            int[] iArr2 = new int[c24000c0M235076b2.f84345a];
            Arrays.fill(iArr2, 0);
            aVar2.mo172869a(new C24006f0.a(c24000c0M235076b2, false, iArr2, new boolean[c24000c0M235076b2.f84345a]));
        }
        return new C24006f0(aVar2.m172910k());
    }

    /* renamed from: b */
    public static C24006f0 m258309b(AbstractC81574a0.a aVar, InterfaceC81576b0[] interfaceC81576b0Arr) {
        List[] listArr = new List[interfaceC81576b0Arr.length];
        for (int i14 = 0; i14 < interfaceC81576b0Arr.length; i14++) {
            InterfaceC81576b0 interfaceC81576b0 = interfaceC81576b0Arr[i14];
            listArr[i14] = interfaceC81576b0 != null ? AbstractC55507l0.m172889B(interfaceC81576b0) : AbstractC55507l0.m172888A();
        }
        return m258308a(aVar, listArr);
    }

    /* renamed from: c */
    public static InterfaceC4462b.a m258310c(InterfaceC81602y interfaceC81602y) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = interfaceC81602y.length();
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            if (interfaceC81602y.mo21186a(i15, jElapsedRealtime)) {
                i14++;
            }
        }
        return new InterfaceC4462b.a(1, 0, length, i14);
    }
}
