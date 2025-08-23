package nn3;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kn3.C40951j;
import qn3.AbstractC62696f0;
import vn3.InterfaceC78121j;
import wn3.C80097e;
import wn3.InterfaceC80096d;

/* compiled from: CrashlyticsReportDataCapture.java */
/* renamed from: nn3.b0 */
/* loaded from: classes10.dex */
public class C55683b0 {

    /* renamed from: g */
    public static final Map<String, Integer> f220724g;

    /* renamed from: h */
    public static final String f220725h;

    /* renamed from: a */
    public final Context f220726a;

    /* renamed from: b */
    public final C55703k0 f220727b;

    /* renamed from: c */
    public final C55679a f220728c;

    /* renamed from: d */
    public final InterfaceC80096d f220729d;

    /* renamed from: e */
    public final InterfaceC78121j f220730e;

    /* renamed from: f */
    public final C40951j f220731f = C40951j.f159476a;

    static {
        HashMap map = new HashMap();
        f220724g = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        f220725h = String.format(Locale.US, "Crashlytics Android SDK/%s", "19.4.0");
    }

    public C55683b0(Context context, C55703k0 c55703k0, C55679a c55679a, InterfaceC80096d interfaceC80096d, InterfaceC78121j interfaceC78121j) {
        this.f220726a = context;
        this.f220727b = c55703k0;
        this.f220728c = c55679a;
        this.f220729d = interfaceC80096d;
        this.f220730e = interfaceC78121j;
    }

    /* renamed from: f */
    public static long m173655f(long j14) {
        if (j14 > 0) {
            return j14;
        }
        return 0L;
    }

    /* renamed from: g */
    public static int m173656g() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = f220724g.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    /* renamed from: A */
    public final AbstractC62696f0.e.d.a.c m173657A(AbstractC62696f0.a aVar) {
        return this.f220731f.m122802a(aVar.mo195116e(), aVar.mo195115d(), aVar.mo195114c());
    }

    /* renamed from: a */
    public final AbstractC62696f0.a m173658a(AbstractC62696f0.a aVar) {
        List<AbstractC62696f0.a.AbstractC90067a> listUnmodifiableList;
        if (!this.f220730e.mo245428a().f320006b.f320015c || this.f220728c.f220713c.size() <= 0) {
            listUnmodifiableList = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (C55692f c55692f : this.f220728c.f220713c) {
                arrayList.add(AbstractC62696f0.a.AbstractC90067a.m195177a().mo195144d(c55692f.m173700c()).mo195142b(c55692f.m173698a()).mo195143c(c55692f.m173699b()).mo195141a());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return AbstractC62696f0.a.m195176a().mo195124c(aVar.mo195114c()).mo195126e(aVar.mo195116e()).mo195128g(aVar.mo195118g()).mo195130i(aVar.mo195120i()).mo195125d(aVar.mo195115d()).mo195127f(aVar.mo195117f()).mo195129h(aVar.mo195119h()).mo195131j(aVar.mo195121j()).mo195123b(listUnmodifiableList).mo195122a();
    }

    /* renamed from: b */
    public final AbstractC62696f0.b m173659b() {
        return AbstractC62696f0.m195168b().mo195108l("19.4.0").mo195104h(this.f220728c.f220711a).mo195105i(this.f220727b.mo173766a().mo173682c()).mo195103g(this.f220727b.mo173766a().mo173684e()).mo195102f(this.f220727b.mo173766a().mo173683d()).mo195100d(this.f220728c.f220716f).mo195101e(this.f220728c.f220717g).mo195107k(4);
    }

    /* renamed from: c */
    public AbstractC62696f0.e.d m173660c(AbstractC62696f0.a aVar) {
        int i14 = this.f220726a.getResources().getConfiguration().orientation;
        return AbstractC62696f0.e.d.m195254a().mo195359g("anr").mo195358f(aVar.mo195120i()).mo195354b(m173665j(i14, m173658a(aVar))).mo195355c(m173667l(i14)).mo195353a();
    }

    /* renamed from: d */
    public AbstractC62696f0.e.d m173661d(Throwable th4, Thread thread, String str, long j14, int i14, int i15, boolean z14) {
        int i16 = this.f220726a.getResources().getConfiguration().orientation;
        return AbstractC62696f0.e.d.m195254a().mo195359g(str).mo195358f(j14).mo195354b(m173666k(i16, C80097e.m252978a(th4, this.f220729d), thread, i14, i15, z14)).mo195355c(m173667l(i16)).mo195353a();
    }

    /* renamed from: e */
    public AbstractC62696f0 m173662e(String str, long j14) {
        return m173659b().mo195109m(m173675t(str, j14)).mo195097a();
    }

    /* renamed from: h */
    public final AbstractC62696f0.e.d.a.b.AbstractC90071a m173663h() {
        return AbstractC62696f0.e.d.a.b.AbstractC90071a.m195285a().mo195292b(0L).mo195294d(0L).mo195293c(this.f220728c.f220715e).mo195295e(this.f220728c.f220712b).mo195291a();
    }

    /* renamed from: i */
    public final List<AbstractC62696f0.e.d.a.b.AbstractC90071a> m173664i() {
        return Collections.singletonList(m173663h());
    }

    /* renamed from: j */
    public final AbstractC62696f0.e.d.a m173665j(int i14, AbstractC62696f0.a aVar) {
        return AbstractC62696f0.e.d.a.m195262a().mo195273c(Boolean.valueOf(aVar.mo195114c() != 100)).mo195274d(m173657A(aVar)).mo195278h(i14).mo195276f(m173670o(aVar)).mo195271a();
    }

    /* renamed from: k */
    public final AbstractC62696f0.e.d.a m173666k(int i14, C80097e c80097e, Thread thread, int i15, int i16, boolean z14) {
        Boolean boolValueOf;
        AbstractC62696f0.e.d.a.c cVarM122805e = this.f220731f.m122805e(this.f220726a);
        if (cVarM122805e.mo195344b() > 0) {
            boolValueOf = Boolean.valueOf(cVarM122805e.mo195344b() != 100);
        } else {
            boolValueOf = null;
        }
        return AbstractC62696f0.e.d.a.m195262a().mo195273c(boolValueOf).mo195274d(cVarM122805e).mo195272b(this.f220731f.m122804d(this.f220726a)).mo195278h(i14).mo195276f(m173671p(c80097e, thread, i15, i16, z14)).mo195271a();
    }

    /* renamed from: l */
    public final AbstractC62696f0.e.d.c m173667l(int i14) {
        C55690e c55690eM173693a = C55690e.m173693a(this.f220726a);
        Float fM173696b = c55690eM173693a.m173696b();
        Double dValueOf = fM173696b != null ? Double.valueOf(fM173696b.doubleValue()) : null;
        int iM173697c = c55690eM173693a.m173697c();
        boolean zM173745n = C55698i.m173745n(this.f220726a);
        return AbstractC62696f0.e.d.c.m195360a().mo195368b(dValueOf).mo195369c(iM173697c).mo195372f(zM173745n).mo195371e(i14).mo195373g(m173655f(C55698i.m173733b(this.f220726a) - C55698i.m173732a(this.f220726a))).mo195370d(C55698i.m173734c(Environment.getDataDirectory().getPath())).mo195367a();
    }

    /* renamed from: m */
    public final AbstractC62696f0.e.d.a.b.c m173668m(C80097e c80097e, int i14, int i15) {
        return m173669n(c80097e, i14, i15, 0);
    }

    /* renamed from: n */
    public final AbstractC62696f0.e.d.a.b.c m173669n(C80097e c80097e, int i14, int i15, int i16) {
        String str = c80097e.f330905b;
        String str2 = c80097e.f330904a;
        StackTraceElement[] stackTraceElementArr = c80097e.f330906c;
        int i17 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        C80097e c80097e2 = c80097e.f330907d;
        if (i16 >= i15) {
            C80097e c80097e3 = c80097e2;
            while (c80097e3 != null) {
                c80097e3 = c80097e3.f330907d;
                i17++;
            }
        }
        AbstractC62696f0.e.d.a.b.c.AbstractC90074a abstractC90074aMo195312d = AbstractC62696f0.e.d.a.b.c.m195303a().mo195314f(str).mo195313e(str2).mo195311c(m173673r(stackTraceElementArr, i14)).mo195312d(i17);
        if (c80097e2 != null && i17 == 0) {
            abstractC90074aMo195312d.mo195310b(m173669n(c80097e2, i14, i15, i16 + 1));
        }
        return abstractC90074aMo195312d.mo195309a();
    }

    /* renamed from: o */
    public final AbstractC62696f0.e.d.a.b m173670o(AbstractC62696f0.a aVar) {
        return AbstractC62696f0.e.d.a.b.m195279a().mo195298b(aVar).mo195301e(m173678w()).mo195299c(m173664i()).mo195297a();
    }

    /* renamed from: p */
    public final AbstractC62696f0.e.d.a.b m173671p(C80097e c80097e, Thread thread, int i14, int i15, boolean z14) {
        return AbstractC62696f0.e.d.a.b.m195279a().mo195302f(m173681z(c80097e, thread, i14, z14)).mo195300d(m173668m(c80097e, i14, i15)).mo195301e(m173678w()).mo195299c(m173664i()).mo195297a();
    }

    /* renamed from: q */
    public final AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b m173672q(StackTraceElement stackTraceElement, AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.AbstractC90080a abstractC90080a) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + TypeaheadConstants.DOT_VALUE + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        return abstractC90080a.mo195341e(jMax).mo195342f(str).mo195338b(fileName).mo195340d(lineNumber).mo195337a();
    }

    /* renamed from: r */
    public final List<AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b> m173673r(StackTraceElement[] stackTraceElementArr, int i14) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(m173672q(stackTraceElement, AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.m195331a().mo195339c(i14)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: s */
    public final AbstractC62696f0.e.a m173674s() {
        return AbstractC62696f0.e.a.m195204a().mo195216e(this.f220727b.m173769f()).mo195218g(this.f220728c.f220716f).mo195215d(this.f220728c.f220717g).mo195217f(this.f220727b.mo173766a().mo173682c()).mo195213b(this.f220728c.f220718h.m122783d()).mo195214c(this.f220728c.f220718h.m122784e()).mo195212a();
    }

    /* renamed from: t */
    public final AbstractC62696f0.e m173675t(String str, long j14) {
        return AbstractC62696f0.e.m195186a().mo195232m(j14).mo195229j(str).mo195227h(f220725h).mo195221b(m173674s()).mo195231l(m173677v()).mo195224e(m173676u()).mo195228i(3).mo195220a();
    }

    /* renamed from: u */
    public final AbstractC62696f0.e.c m173676u() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iM173656g = m173656g();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jM173733b = C55698i.m173733b(this.f220726a);
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        boolean zM173754w = C55698i.m173754w();
        int iM173743l = C55698i.m173743l();
        return AbstractC62696f0.e.c.m195234a().mo195245b(iM173656g).mo195249f(Build.MODEL).mo195246c(iAvailableProcessors).mo195251h(jM173733b).mo195247d(blockCount).mo195252i(zM173754w).mo195253j(iM173743l).mo195248e(Build.MANUFACTURER).mo195250g(Build.PRODUCT).mo195244a();
    }

    /* renamed from: v */
    public final AbstractC62696f0.e.AbstractC90084e m173677v() {
        return AbstractC62696f0.e.AbstractC90084e.m195398a().mo195406d(3).mo195407e(Build.VERSION.RELEASE).mo195404b(Build.VERSION.CODENAME).mo195405c(C55698i.m173755x()).mo195403a();
    }

    /* renamed from: w */
    public final AbstractC62696f0.e.d.a.b.AbstractC90075d m173678w() {
        return AbstractC62696f0.e.d.a.b.AbstractC90075d.m195315a().mo195322d("0").mo195321c("0").mo195320b(0L).mo195319a();
    }

    /* renamed from: x */
    public final AbstractC62696f0.e.d.a.b.AbstractC90077e m173679x(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return m173680y(thread, stackTraceElementArr, 0);
    }

    /* renamed from: y */
    public final AbstractC62696f0.e.d.a.b.AbstractC90077e m173680y(Thread thread, StackTraceElement[] stackTraceElementArr, int i14) {
        return AbstractC62696f0.e.d.a.b.AbstractC90077e.m195323a().mo195330d(thread.getName()).mo195329c(i14).mo195328b(m173673r(stackTraceElementArr, i14)).mo195327a();
    }

    /* renamed from: z */
    public final List<AbstractC62696f0.e.d.a.b.AbstractC90077e> m173681z(C80097e c80097e, Thread thread, int i14, boolean z14) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m173680y(thread, c80097e.f330906c, i14));
        if (z14) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(m173679x(key, this.f220729d.mo252975a(entry.getValue())));
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
