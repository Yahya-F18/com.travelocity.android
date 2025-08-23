package wo3;

import android.content.Context;
import androidx.annotation.NonNull;
import bp3.EnumC6839b;
import bp3.EnumC6840c;
import cp3.C20436i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import uo3.C76121a;

/* compiled from: PerfMetricValidator.java */
/* renamed from: wo3.e */
/* loaded from: classes10.dex */
public abstract class AbstractC80125e {
    @NonNull
    /* renamed from: a */
    public static List<AbstractC80125e> m253135a(@NonNull C20436i c20436i, @NonNull Context context) {
        ArrayList arrayList = new ArrayList();
        if (c20436i.mo59581f()) {
            arrayList.add(new C80124d(c20436i.mo59582g()));
        }
        if (c20436i.mo59580e()) {
            arrayList.add(new C80123c(c20436i.mo59577a(), context));
        }
        if (c20436i.m59584m()) {
            arrayList.add(new C80121a(c20436i.m59583l()));
        }
        if (c20436i.mo59579d()) {
            arrayList.add(new C80122b(c20436i.mo59578c()));
        }
        return arrayList;
    }

    /* renamed from: b */
    public static boolean m253136b(@NonNull C20436i c20436i, @NonNull Context context) {
        List<AbstractC80125e> listM253135a = m253135a(c20436i, context);
        if (listM253135a.isEmpty()) {
            C76121a.m238306e().m238307a("No validators found for PerfMetric.");
            return false;
        }
        Iterator<AbstractC80125e> it = listM253135a.iterator();
        while (it.hasNext()) {
            if (!it.next().mo253110c()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public static void m253137d(@NonNull String str, @NonNull String str2) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Attribute key must not be null or empty");
        }
        if (str2 == null || str2.length() == 0) {
            throw new IllegalArgumentException("Attribute value must not be null or empty");
        }
        if (str.length() > 40) {
            throw new IllegalArgumentException(String.format(Locale.US, "Attribute key length must not exceed %d characters", 40));
        }
        if (str2.length() > 100) {
            throw new IllegalArgumentException(String.format(Locale.US, "Attribute value length must not exceed %d characters", 100));
        }
        if (!str.matches("^(?!(firebase_|google_|ga_))[A-Za-z][A-Za-z_0-9]*")) {
            throw new IllegalArgumentException("Attribute key must start with letter, must only contain alphanumeric characters and underscore and must not start with \"firebase_\", \"google_\" and \"ga_");
        }
    }

    /* renamed from: e */
    public static String m253138e(String str) {
        if (str == null) {
            return "Metric name must not be null";
        }
        if (str.length() > 100) {
            return String.format(Locale.US, "Metric name must not exceed %d characters", 100);
        }
        if (!str.startsWith("_")) {
            return null;
        }
        for (EnumC6839b enumC6839b : EnumC6839b.values()) {
            if (enumC6839b.toString().equals(str)) {
                return null;
            }
        }
        return "Metric name must not start with '_'";
    }

    /* renamed from: f */
    public static String m253139f(String str) {
        if (str == null) {
            return "Trace name must not be null";
        }
        if (str.length() > 100) {
            return String.format(Locale.US, "Trace name must not exceed %d characters", 100);
        }
        if (!str.startsWith("_")) {
            return null;
        }
        for (EnumC6840c enumC6840c : EnumC6840c.values()) {
            if (enumC6840c.toString().equals(str)) {
                return null;
            }
        }
        if (str.startsWith("_st_")) {
            return null;
        }
        return "Trace name must not start with '_'";
    }

    /* renamed from: c */
    public abstract boolean mo253110c();
}
