package com.quantummetric.instrument.internal;

import android.content.Context;
import android.util.Base64;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.shared.CarResultsActivityKt;
import com.expedia.flights.shared.FlightsConstants;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.cs */
/* loaded from: classes11.dex */
public final class C19979cs {

    /* renamed from: a */
    private final C19985cy f67202a;

    /* renamed from: d */
    private int f67205d;

    /* renamed from: e */
    private boolean f67206e;

    /* renamed from: f */
    private boolean f67207f;

    /* renamed from: g */
    private boolean f67208g;

    /* renamed from: h */
    private long f67209h;

    /* renamed from: i */
    private int f67210i;

    /* renamed from: j */
    private final String f67211j = "qm-o";

    /* renamed from: k */
    private final Object f67212k = new Object();

    /* renamed from: b */
    private JSONArray f67203b = new JSONArray();

    /* renamed from: c */
    private final HashMap<Long, Integer> f67204c = new HashMap<>();

    /* renamed from: com.quantummetric.instrument.internal.cs$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* renamed from: a */
        private /* synthetic */ String f67213a;

        /* renamed from: b */
        private /* synthetic */ String f67214b;

        public AnonymousClass1(String str, String str2) {
            this.f67213a = str;
            this.f67214b = str2;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            C20020ed.m57207a(this.f67213a, "qm-o", this.f67214b);
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.cs$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {

        /* renamed from: a */
        private /* synthetic */ Context f67226a;

        public AnonymousClass4(Context context) {
            this.f67226a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f67226a.deleteFile(C19994df.m56888d(C19979cs.this.f67202a.m56819e().m57148d()));
        }
    }

    public C19979cs(C19985cy c19985cy) {
        this.f67202a = c19985cy;
    }

    /* renamed from: b */
    private void m56703b(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    m56703b(file2);
                } else {
                    file2.delete();
                }
            }
        }
        file.delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public File[] m56705f() {
        try {
            File file = new File(this.f67202a.m56826l().getFilesDir() + "/qm-o");
            if (file.exists()) {
                return file.listFiles();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public final boolean m56714c() {
        return this.f67206e;
    }

    /* renamed from: d */
    public final boolean m56715d() {
        return this.f67208g;
    }

    /* renamed from: e */
    public final void m56716e() {
        try {
            File file = new File(this.f67202a.m56826l().getFilesDir() + "/qm-o");
            if (file.exists()) {
                m56703b(file);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static /* synthetic */ File m56698a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (file.getName().contains("-0")) {
                return file;
            }
        }
        return null;
    }

    /* renamed from: b */
    public final void m56712b(String str) {
        if (this.f67202a.m56816b()) {
            Context contextM56826l = this.f67202a.m56826l();
            C20020ed.m57208a(C19994df.m56888d(this.f67202a.m56819e().m57148d()), str + "\r\n", true, contextM56826l);
        }
    }

    /* renamed from: a */
    private String m56699a(byte[] bArr) {
        String strEncodeToString = Base64.encodeToString(bArr, 0);
        int length = this.f67205d + strEncodeToString.length();
        this.f67205d = length;
        this.f67206e = length < this.f67210i;
        return strEncodeToString;
    }

    /* renamed from: b */
    public final boolean m56713b() {
        return this.f67207f;
    }

    /* renamed from: a */
    public final void m56706a() {
        if (!this.f67207f && this.f67202a.m56816b()) {
            C19911ag.m56199b(new AnonymousClass4(this.f67202a.m56826l()));
        }
        this.f67207f = true;
    }

    /* renamed from: a */
    private void m56700a(long j14, boolean z14) {
        String str;
        String string = this.f67203b.toString();
        Integer num = this.f67204c.get(Long.valueOf(j14));
        if (num != null) {
            if (z14) {
                str = j14 + "-0";
            } else {
                String str2 = j14 + FlightsConstants.MINUS_OPERATOR + num;
                this.f67204c.put(Long.valueOf(j14), Integer.valueOf(num.intValue() + 1));
                str = str2;
            }
            C19911ag.m56195a(new AnonymousClass1(str, string));
        }
        this.f67203b = new JSONArray();
    }

    /* renamed from: a */
    public static /* synthetic */ void m56701a(File file, String str, String str2, InterfaceC20018eb interfaceC20018eb) throws Throwable {
        String strM57197a = C20020ed.m57197a(file);
        file.delete();
        C19971ck.m56646a(new JSONArray(strM57197a).getJSONObject(0), str, str2, (String) null, (InterfaceC20018eb<String>) interfaceC20018eb);
    }

    /* renamed from: a */
    public final void m56707a(final String str) {
        if (!this.f67207f && this.f67202a.m56816b()) {
            C19911ag.m56199b(new AnonymousClass4(this.f67202a.m56826l()));
        }
        C19911ag.m56196a(new Runnable() { // from class: com.quantummetric.instrument.internal.cs.2
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                if (C19979cs.this.f67202a.m56816b()) {
                    try {
                        File[] fileArrM56705f = C19979cs.this.m56705f();
                        if (fileArrM56705f != null) {
                            ArrayList<LinkedHashMap> arrayList = new ArrayList();
                            long j14 = 0;
                            LinkedHashMap linkedHashMap = null;
                            for (File file : fileArrM56705f) {
                                String name = file.getName();
                                String str2 = name.split(FlightsConstants.MINUS_OPERATOR)[0];
                                if (!name.contains(FlightsConstants.MINUS_OPERATOR)) {
                                    long j15 = Long.parseLong(name);
                                    if (j15 - j14 > CarResultsActivityKt.INACTIVITY_TIME_MILLISECONDS) {
                                        linkedHashMap = new LinkedHashMap();
                                        arrayList.add(linkedHashMap);
                                    }
                                    j14 = j15;
                                }
                                if (linkedHashMap != null) {
                                    List list = (List) linkedHashMap.get(str2);
                                    if (list != null) {
                                        list.add(file);
                                    } else {
                                        ArrayList arrayList2 = new ArrayList();
                                        arrayList2.add(file);
                                        linkedHashMap.put(str2, arrayList2);
                                    }
                                }
                            }
                            C19911ag.m56196a(new Runnable() { // from class: com.quantummetric.instrument.internal.cs.2.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C19979cs.this.m56716e();
                                }
                            }, Constants.LX_LAST_PAGE_INDEX);
                            for (final LinkedHashMap linkedHashMap2 : arrayList) {
                                Iterator it = linkedHashMap2.values().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    File fileM56698a = C19979cs.m56698a((List) it.next());
                                    if (fileM56698a != null) {
                                        final C19979cs c19979cs = C19979cs.this;
                                        final String str3 = fileM56698a.getName().split(FlightsConstants.MINUS_OPERATOR)[0];
                                        C19979cs.m56701a(fileM56698a, (String) null, str, new InterfaceC20018eb<String>() { // from class: com.quantummetric.instrument.internal.cs.3
                                            @Override // com.quantummetric.instrument.internal.InterfaceC20018eb
                                            /* renamed from: a */
                                            public final /* synthetic */ void mo56291a(String str4) throws Throwable {
                                                try {
                                                    String[] strArrSplit = str4.split(AgentHeaderCreator.AGENT_DIVIDER);
                                                    if (strArrSplit.length == 3) {
                                                        final String str5 = strArrSplit[0];
                                                        final String str6 = strArrSplit[1];
                                                        C19979cs.m56702a((List) linkedHashMap2.remove(str3), str5, str6, strArrSplit[2]);
                                                        for (final List list2 : linkedHashMap2.values()) {
                                                            File fileM56698a2 = C19979cs.m56698a(list2);
                                                            if (fileM56698a2 != null) {
                                                                C19979cs.m56701a(fileM56698a2, str5, str6, new InterfaceC20018eb<String>() { // from class: com.quantummetric.instrument.internal.cs.3.1
                                                                    @Override // com.quantummetric.instrument.internal.InterfaceC20018eb
                                                                    /* renamed from: a */
                                                                    public final /* synthetic */ void mo56291a(String str7) throws Throwable {
                                                                        try {
                                                                            String[] strArrSplit2 = str7.split(AgentHeaderCreator.AGENT_DIVIDER);
                                                                            if (strArrSplit2.length == 3) {
                                                                                C19979cs c19979cs2 = C19979cs.this;
                                                                                C19979cs.m56702a(list2, str5, str6, strArrSplit2[2]);
                                                                            }
                                                                        } catch (Exception unused) {
                                                                            C19979cs.this.m56716e();
                                                                        }
                                                                    }
                                                                });
                                                            }
                                                        }
                                                    }
                                                } catch (Exception unused) {
                                                    C19979cs.this.m56716e();
                                                }
                                            }
                                        });
                                        break;
                                    }
                                }
                            }
                        }
                    } catch (Exception unused) {
                        C19979cs.this.m56716e();
                    }
                }
            }
        }, 5000);
    }

    /* renamed from: a */
    public static /* synthetic */ void m56702a(List list, String str, String str2, String str3) throws Throwable {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                File file = (File) it.next();
                String name = file.getName();
                if (!name.contains("-0")) {
                    String strM57197a = C20020ed.m57197a(file);
                    file.delete();
                    if (!name.contains(FlightsConstants.MINUS_OPERATOR)) {
                        C19971ck.m56645a(new JSONObject(strM57197a));
                    } else if (!name.contains("-0")) {
                        JSONArray jSONArray = new JSONArray(strM57197a);
                        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                            C19971ck.m56646a(jSONArray.getJSONObject(i14), str, str2, str3, (InterfaceC20018eb<String>) null);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final void m56708a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f67206e = jSONObject.optBoolean("enabled");
            this.f67208g = jSONObject.optBoolean("online_to_offline");
            this.f67209h = jSONObject.optInt("timeout_hours", 24) * 60000000;
            this.f67210i = jSONObject.optInt("write_limit_kb", 10240) << 10;
        }
    }

    /* renamed from: a */
    public final void m56709a(byte[] bArr, String str, long j14) {
        if (this.f67206e) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("p", m56699a(bArr)).put("q", str);
                C19911ag.m56195a(new AnonymousClass1(Long.toString(j14), jSONObject.toString()));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public final void m56710a(byte[] bArr, String str, long j14, boolean z14, InterfaceC20018eb<String> interfaceC20018eb) {
        if (this.f67206e) {
            synchronized (this.f67212k) {
                if (z14) {
                    try {
                        try {
                            if (this.f67203b.length() > 0) {
                                m56700a(j14, false);
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    } catch (Exception unused) {
                    }
                }
                if (this.f67204c.size() == 0) {
                    C20012dx.m57161a(-50, "", null, new C19991dc[0]);
                }
                boolean zContainsKey = this.f67204c.containsKey(Long.valueOf(j14));
                if (!zContainsKey) {
                    this.f67204c.put(Long.valueOf(j14), 1);
                }
                this.f67203b.put(new JSONObject().put("e", m56699a(bArr)).put("q", str));
                if (z14 || (!str.contains("Q=2") && zContainsKey)) {
                    m56700a(j14, z14);
                }
                if (interfaceC20018eb != null) {
                    interfaceC20018eb.mo56291a("");
                }
            }
        }
    }

    /* renamed from: a */
    public final boolean m56711a(File file) {
        long jCurrentTimeMillis;
        if (this.f67206e) {
            File[] fileArrM56705f = m56705f();
            if (fileArrM56705f != null) {
                for (File file2 : fileArrM56705f) {
                    this.f67205d = (int) (this.f67205d + file2.length());
                }
            }
            jCurrentTimeMillis = System.currentTimeMillis() - file.lastModified();
        } else {
            jCurrentTimeMillis = 0;
        }
        return this.f67206e && this.f67205d < this.f67210i && jCurrentTimeMillis < this.f67209h;
    }
}
