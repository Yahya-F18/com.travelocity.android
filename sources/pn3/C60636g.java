package pn3;

import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kn3.C40948g;
import nn3.C55698i;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tn3.C73795g;

/* compiled from: MetaDataStore.java */
/* renamed from: pn3.g */
/* loaded from: classes10.dex */
public class C60636g {

    /* renamed from: b */
    public static final Charset f241047b = Charset.forName("UTF-8");

    /* renamed from: a */
    public final C73795g f241048a;

    /* compiled from: MetaDataStore.java */
    /* renamed from: pn3.g$a */
    public class a extends JSONObject {

        /* renamed from: a */
        public final /* synthetic */ String f241049a;

        public a(String str) throws JSONException {
            this.f241049a = str;
            put("userId", str);
        }
    }

    public C60636g(C73795g c73795g) {
        this.f241048a = c73795g;
    }

    /* renamed from: e */
    public static Map<String, String> m189343e(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, m189350p(jSONObject, next));
        }
        return map;
    }

    /* renamed from: f */
    public static List<AbstractC60639j> m189344f(String str) throws JSONException {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("rolloutsState");
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            String string = jSONArray.getString(i14);
            try {
                arrayList.add(AbstractC60639j.m189392a(string));
            } catch (Exception e14) {
                C40948g.m122788f().m122799l("Failed de-serializing rollouts state. " + string, e14);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static String m189345h(Map<String, String> map) {
        return new JSONObject(map).toString();
    }

    /* renamed from: l */
    public static String m189346l(List<AbstractC60639j> list) {
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i14 = 0; i14 < list.size(); i14++) {
            try {
                jSONArray.put(new JSONObject(AbstractC60639j.f241075a.mo29342b(list.get(i14))));
            } catch (JSONException e14) {
                C40948g.m122788f().m122799l("Exception parsing rollout assignment!", e14);
            }
        }
        map.put("rolloutsState", jSONArray);
        return new JSONObject(map).toString();
    }

    /* renamed from: m */
    public static void m189347m(File file) {
        if (file.exists() && file.delete()) {
            C40948g.m122788f().m122794g("Deleted corrupt file: " + file.getAbsolutePath());
        }
    }

    /* renamed from: n */
    public static void m189348n(File file, String str) {
        if (file.exists() && file.delete()) {
            C40948g.m122788f().m122794g(String.format("Deleted corrupt file: %s\nReason: %s", file.getAbsolutePath(), str));
        }
    }

    /* renamed from: o */
    public static String m189349o(String str) throws JSONException {
        return new a(str).toString();
    }

    /* renamed from: p */
    public static String m189350p(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }

    @NonNull
    /* renamed from: a */
    public File m189351a(String str) {
        return this.f241048a.m232736q(str, "internal-keys");
    }

    @NonNull
    /* renamed from: b */
    public File m189352b(String str) {
        return this.f241048a.m232736q(str, C20312i.a.f69511n);
    }

    @NonNull
    /* renamed from: c */
    public File m189353c(String str) {
        return this.f241048a.m232736q(str, "rollouts-state");
    }

    @NonNull
    /* renamed from: d */
    public File m189354d(String str) {
        return this.f241048a.m232736q(str, "user-data");
    }

    /* renamed from: g */
    public final String m189355g(String str) throws JSONException {
        return m189350p(new JSONObject(str), "userId");
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [int] */
    /* renamed from: i */
    public Map<String, String> m189356i(String str, boolean z14) throws Throwable {
        ?? r84;
        FileInputStream fileInputStream;
        Exception e14;
        File fileM189351a = z14 ? m189351a(str) : m189352b(str);
        if (!fileM189351a.exists() || fileM189351a.length() == 0) {
            m189348n(fileM189351a, "The file has a length of zero for session: " + str);
            return Collections.EMPTY_MAP;
        }
        Closeable closeable = null;
        try {
            try {
                fileInputStream = new FileInputStream(fileM189351a);
                try {
                    Map<String, String> mapM189343e = m189343e(C55698i.m173731A(fileInputStream));
                    C55698i.m173737f(fileInputStream, "Failed to close user metadata file.");
                    return mapM189343e;
                } catch (Exception e15) {
                    e14 = e15;
                    C40948g.m122788f().m122799l("Error deserializing user metadata.", e14);
                    m189347m(fileM189351a);
                    C55698i.m173737f(fileInputStream, "Failed to close user metadata file.");
                    return Collections.EMPTY_MAP;
                }
            } catch (Throwable th4) {
                th = th4;
                closeable = r84;
                C55698i.m173737f(closeable, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e16) {
            fileInputStream = null;
            e14 = e16;
        } catch (Throwable th5) {
            th = th5;
            C55698i.m173737f(closeable, "Failed to close user metadata file.");
            throw th;
        }
    }

    /* renamed from: j */
    public List<AbstractC60639j> m189357j(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileM189353c = m189353c(str);
        if (!fileM189353c.exists() || fileM189353c.length() == 0) {
            m189348n(fileM189353c, "The file has a length of zero for session: " + str);
            return Collections.EMPTY_LIST;
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(fileM189353c);
            } catch (Exception e14) {
                e = e14;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            List<AbstractC60639j> listM189344f = m189344f(C55698i.m173731A(fileInputStream));
            C40948g.m122788f().m122790b("Loaded rollouts state:\n" + listM189344f + "\nfor session " + str);
            C55698i.m173737f(fileInputStream, "Failed to close rollouts state file.");
            return listM189344f;
        } catch (Exception e15) {
            e = e15;
            fileInputStream2 = fileInputStream;
            C40948g.m122788f().m122799l("Error deserializing rollouts state.", e);
            m189347m(fileM189353c);
            C55698i.m173737f(fileInputStream2, "Failed to close rollouts state file.");
            return Collections.EMPTY_LIST;
        } catch (Throwable th5) {
            th = th5;
            fileInputStream2 = fileInputStream;
            C55698i.m173737f(fileInputStream2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    /* renamed from: k */
    public String m189358k(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileM189354d = m189354d(str);
        FileInputStream fileInputStream2 = null;
        if (!fileM189354d.exists() || fileM189354d.length() == 0) {
            C40948g.m122788f().m122790b("No userId set for session " + str);
            m189347m(fileM189354d);
            return null;
        }
        try {
            fileInputStream = new FileInputStream(fileM189354d);
            try {
                try {
                    String strM189355g = m189355g(C55698i.m173731A(fileInputStream));
                    C40948g.m122788f().m122790b("Loaded userId " + strM189355g + " for session " + str);
                    C55698i.m173737f(fileInputStream, "Failed to close user metadata file.");
                    return strM189355g;
                } catch (Exception e14) {
                    e = e14;
                    C40948g.m122788f().m122799l("Error deserializing user metadata.", e);
                    m189347m(fileM189354d);
                    C55698i.m173737f(fileInputStream, "Failed to close user metadata file.");
                    return null;
                }
            } catch (Throwable th4) {
                th = th4;
                fileInputStream2 = fileInputStream;
                C55698i.m173737f(fileInputStream2, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e15) {
            e = e15;
            fileInputStream = null;
        } catch (Throwable th5) {
            th = th5;
            C55698i.m173737f(fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
    }

    /* renamed from: q */
    public void m189359q(String str, Map<String, String> map) throws Throwable {
        m189360r(str, map, false);
    }

    /* renamed from: r */
    public void m189360r(String str, Map<String, String> map, boolean z14) throws Throwable {
        BufferedWriter bufferedWriter;
        Exception e14;
        File fileM189351a = z14 ? m189351a(str) : m189352b(str);
        BufferedWriter bufferedWriter2 = null;
        try {
            String strM189345h = m189345h(map);
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM189351a), f241047b));
            try {
                try {
                    bufferedWriter.write(strM189345h);
                    bufferedWriter.flush();
                    C55698i.m173737f(bufferedWriter, "Failed to close key/value metadata file.");
                } catch (Exception e15) {
                    e14 = e15;
                    C40948g.m122788f().m122799l("Error serializing key/value metadata.", e14);
                    m189347m(fileM189351a);
                    C55698i.m173737f(bufferedWriter, "Failed to close key/value metadata file.");
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedWriter2 = bufferedWriter;
                C55698i.m173737f(bufferedWriter2, "Failed to close key/value metadata file.");
                throw th;
            }
        } catch (Exception e16) {
            bufferedWriter = null;
            e14 = e16;
        } catch (Throwable th5) {
            th = th5;
            C55698i.m173737f(bufferedWriter2, "Failed to close key/value metadata file.");
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* renamed from: s */
    public void m189361s(String str, List<AbstractC60639j> list) throws Throwable {
        BufferedWriter bufferedWriter;
        Exception e14;
        File fileM189353c = m189353c(str);
        ?? IsEmpty = list.isEmpty();
        if (IsEmpty != 0) {
            m189348n(fileM189353c, "Rollout state is empty for session: " + str);
            return;
        }
        Closeable closeable = null;
        try {
            try {
                String strM189346l = m189346l(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM189353c), f241047b));
                try {
                    bufferedWriter.write(strM189346l);
                    bufferedWriter.flush();
                    C55698i.m173737f(bufferedWriter, "Failed to close rollouts state file.");
                } catch (Exception e15) {
                    e14 = e15;
                    C40948g.m122788f().m122799l("Error serializing rollouts state.", e14);
                    m189347m(fileM189353c);
                    C55698i.m173737f(bufferedWriter, "Failed to close rollouts state file.");
                }
            } catch (Throwable th4) {
                th = th4;
                closeable = IsEmpty;
                C55698i.m173737f(closeable, "Failed to close rollouts state file.");
                throw th;
            }
        } catch (Exception e16) {
            bufferedWriter = null;
            e14 = e16;
        } catch (Throwable th5) {
            th = th5;
            C55698i.m173737f(closeable, "Failed to close rollouts state file.");
            throw th;
        }
    }

    /* renamed from: t */
    public void m189362t(String str, String str2) throws Throwable {
        String strM189349o;
        BufferedWriter bufferedWriter;
        File fileM189354d = m189354d(str);
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                strM189349o = m189349o(str2);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM189354d), f241047b));
            } catch (Exception e14) {
                e = e14;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            bufferedWriter.write(strM189349o);
            bufferedWriter.flush();
            C55698i.m173737f(bufferedWriter, "Failed to close user metadata file.");
        } catch (Exception e15) {
            e = e15;
            bufferedWriter2 = bufferedWriter;
            C40948g.m122788f().m122799l("Error serializing user metadata.", e);
            C55698i.m173737f(bufferedWriter2, "Failed to close user metadata file.");
        } catch (Throwable th5) {
            th = th5;
            bufferedWriter2 = bufferedWriter;
            C55698i.m173737f(bufferedWriter2, "Failed to close user metadata file.");
            throw th;
        }
    }
}
