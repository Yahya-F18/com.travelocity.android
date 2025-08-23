package io.branch.referral;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BranchPreinstall.java */
/* renamed from: io.branch.referral.l */
/* loaded from: classes11.dex */
public class C35140l {

    /* compiled from: BranchPreinstall.java */
    /* renamed from: io.branch.referral.l$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ String f133819d;

        /* renamed from: e */
        public final /* synthetic */ C35122c f133820e;

        /* renamed from: f */
        public final /* synthetic */ Context f133821f;

        public a(String str, C35122c c35122c, Context context) {
            this.f133819d = str;
            this.f133820e = c35122c;
            this.f133821f = context;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            try {
                StringBuilder sb4 = new StringBuilder();
                BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(this.f133819d)));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        sb4.append(line);
                    }
                }
                bufferedReader.close();
                JSONObject jSONObject = new JSONObject(sb4.toString().trim());
                if (TextUtils.isEmpty(jSONObject.toString())) {
                    throw new FileNotFoundException();
                }
                C35140l.m105118b(jSONObject, this.f133820e, this.f133821f);
            } catch (FileNotFoundException e14) {
                C35134i.m105067a(e14.getMessage());
            } catch (IOException e15) {
                C35134i.m105067a(e15.getMessage());
            } catch (JSONException e16) {
                C35134i.m105067a(e16.getMessage());
            }
        }
    }

    /* renamed from: a */
    public static String m105117a() {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "io.branch.preinstall.apps.path");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static void m105118b(JSONObject jSONObject, C35122c c35122c, Context context) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                if (next.equals("apps") && (jSONObject.get(next) instanceof JSONObject) && jSONObject.getJSONObject(next).get(AbstractC35143m0.m105149v(context)) != null) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next).getJSONObject(AbstractC35143m0.m105149v(context));
                    Iterator<String> itKeys2 = jSONObject2.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        EnumC35161x enumC35161x = EnumC35161x.campaign;
                        if (next2.equals(enumC35161x.m105255b()) && TextUtils.isEmpty(C35121b0.m104788z(context).m104867w(enumC35161x.m105255b()))) {
                            c35122c.m104901A0(jSONObject2.get(next2).toString());
                        } else {
                            EnumC35161x enumC35161x2 = EnumC35161x.partner;
                            if (next2.equals(enumC35161x2.m105255b()) && TextUtils.isEmpty(C35121b0.m104788z(context).m104867w(enumC35161x2.m105255b()))) {
                                c35122c.m104902B0(jSONObject2.get(next2).toString());
                            } else {
                                c35122c.m104904C0(next2, jSONObject2.get(next2).toString());
                            }
                        }
                    }
                }
            } catch (JSONException e14) {
                C35134i.m105067a(e14.getMessage());
            }
        }
    }

    /* renamed from: c */
    public static void m105119c(C35122c c35122c, Context context) {
        if (c35122c != null) {
            String strM105117a = m105117a();
            if (TextUtils.isEmpty(strM105117a)) {
                return;
            }
            m105120d(strM105117a, c35122c, context);
        }
    }

    /* renamed from: d */
    public static void m105120d(String str, C35122c c35122c, Context context) {
        new Thread(new a(str, c35122c, context)).start();
    }

    /* renamed from: e */
    public static void m105121e(Context context, HashMap<String, String> map) throws JSONException {
        C35122c c35122cM104877S = C35122c.m104877S();
        C35121b0 c35121b0M104788z = C35121b0.m104788z(context);
        if (TextUtils.isEmpty(c35121b0M104788z.m104867w(EnumC35161x.partner.m105255b())) && TextUtils.isEmpty(c35121b0M104788z.m104867w(EnumC35161x.campaign.m105255b()))) {
            EnumC35159v enumC35159v = EnumC35159v.UTMCampaign;
            if (!TextUtils.isEmpty(map.get(enumC35159v.m105251b()))) {
                c35122cM104877S.m104901A0(map.get(enumC35159v.m105251b()));
            }
            EnumC35159v enumC35159v2 = EnumC35159v.UTMMedium;
            if (TextUtils.isEmpty(map.get(enumC35159v2.m105251b()))) {
                return;
            }
            c35122cM104877S.m104902B0(map.get(enumC35159v2.m105251b()));
        }
    }
}
