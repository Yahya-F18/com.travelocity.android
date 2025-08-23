package ui3;

import com.facebook.C18593b0;
import com.facebook.C18749v;
import com.facebook.GraphRequest;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C41067j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qi3.C62462k;

/* compiled from: ErrorReportHandler.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u0003J\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lui3/e;", "", "<init>", "()V", "", "msg", "", "g", "(Ljava/lang/String;)V", "d", "h", "", "Ljava/io/File;", "e", "()[Ljava/io/File;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ui3.e */
/* loaded from: classes8.dex */
public final class C75792e {

    /* renamed from: a */
    @NotNull
    public static final C75792e f307005a = new C75792e();

    @JvmStatic
    /* renamed from: d */
    public static final void m237439d() {
        if (C18749v.m49446p()) {
            m237443h();
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: e */
    public static final File[] m237440e() {
        File fileM194572f = C62462k.m194572f();
        if (fileM194572f == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileM194572f.listFiles(new FilenameFilter() { // from class: ui3.d
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return C75792e.m237441f(file, str);
            }
        });
        Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "reportDir.listFiles { dir, name ->\n      name.matches(Regex(String.format(\"^%s[0-9]+.json$\", InstrumentUtility.ERROR_REPORT_PREFIX)))\n    }");
        return fileArrListFiles;
    }

    /* renamed from: f */
    public static final boolean m237441f(File file, String name) {
        Intrinsics.checkNotNullExpressionValue(name, "name");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"error_log_"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return new Regex(str).m130253h(name);
    }

    @JvmStatic
    /* renamed from: g */
    public static final void m237442g(String msg) {
        try {
            new C75788a(msg).m237435e();
        } catch (Exception unused) {
        }
    }

    @JvmStatic
    /* renamed from: h */
    public static final void m237443h() {
        if (C57569k0.m179916U()) {
            return;
        }
        File[] fileArrM237440e = m237440e();
        final ArrayList arrayList = new ArrayList();
        int length = fileArrM237440e.length;
        int i14 = 0;
        while (i14 < length) {
            File file = fileArrM237440e[i14];
            i14++;
            C75788a c75788a = new C75788a(file);
            if (c75788a.m237434d()) {
                arrayList.add(c75788a);
            }
        }
        C41067j.m123543D(arrayList, new Comparator() { // from class: ui3.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C75792e.m237444i((C75788a) obj, (C75788a) obj2);
            }
        });
        JSONArray jSONArray = new JSONArray();
        for (int i15 = 0; i15 < arrayList.size() && i15 < 1000; i15++) {
            jSONArray.put(arrayList.get(i15));
        }
        C62462k c62462k = C62462k.f248855a;
        C62462k.m194584r("error_reports", jSONArray, new GraphRequest.InterfaceC18579b() { // from class: ui3.c
            @Override // com.facebook.GraphRequest.InterfaceC18579b
            /* renamed from: a */
            public final void mo3336a(C18593b0 c18593b0) {
                C75792e.m237445j(arrayList, c18593b0);
            }
        });
    }

    /* renamed from: i */
    public static final int m237444i(C75788a c75788a, C75788a o24) {
        Intrinsics.checkNotNullExpressionValue(o24, "o2");
        return c75788a.m237432b(o24);
    }

    /* renamed from: j */
    public static final void m237445j(ArrayList validReports, C18593b0 response) {
        Intrinsics.checkNotNullParameter(validReports, "$validReports");
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            if (response.getError() == null) {
                JSONObject jSONObjectM48847d = response.getJsonObject();
                if (Intrinsics.m123810e(jSONObjectM48847d == null ? null : Boolean.valueOf(jSONObjectM48847d.getBoolean("success")), Boolean.TRUE)) {
                    Iterator it = validReports.iterator();
                    while (it.hasNext()) {
                        ((C75788a) it.next()).m237431a();
                    }
                }
            }
        } catch (JSONException unused) {
        }
    }
}
