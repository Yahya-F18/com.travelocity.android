package com.salesforce.marketingcloud.analytics;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.messages.Region;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import com.salesforce.marketingcloud.util.C20351g;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.analytics.b */
/* loaded from: classes11.dex */
public final class C20075b {

    /* renamed from: a */
    private static final String f68233a = "~!AnalyticItem";

    /* renamed from: b */
    public static final int f68234b = 2;

    /* renamed from: c */
    public static final int f68235c = 3;

    /* renamed from: d */
    public static final int f68236d = 4;

    /* renamed from: e */
    public static final int f68237e = 5;

    /* renamed from: f */
    public static final int f68238f = 5;

    /* renamed from: g */
    public static final int f68239g = 6;

    /* renamed from: h */
    public static final int f68240h = 7;

    /* renamed from: i */
    public static final int f68241i = 10;

    /* renamed from: j */
    public static final int f68242j = 11;

    /* renamed from: k */
    public static final int f68243k = 12;

    /* renamed from: l */
    public static final int f68244l = 13;

    /* renamed from: m */
    public static final int f68245m = 14;

    /* renamed from: n */
    public static final int f68246n = 15;

    /* renamed from: o */
    public static final int f68247o = 16;

    /* renamed from: p */
    public static final int f68248p = 17;

    /* renamed from: q */
    public static final int f68249q = 88888;

    /* renamed from: r */
    public static final int f68250r = 888;

    /* renamed from: s */
    public static final int f68251s = 8888;

    /* renamed from: t */
    public static final List<Integer> f68252t = Collections.unmodifiableList(Arrays.asList(3, 14));

    /* renamed from: u */
    public static final int f68253u = 0;

    /* renamed from: v */
    public static final int f68254v = 1;

    /* renamed from: A */
    private String f68255A;

    /* renamed from: B */
    private int f68256B;

    /* renamed from: C */
    private int f68257C;

    /* renamed from: D */
    private boolean f68258D;

    /* renamed from: E */
    private String f68259E;

    /* renamed from: F */
    private String f68260F;

    /* renamed from: G */
    private final String f68261G;

    /* renamed from: w */
    private final Date f68262w;

    /* renamed from: x */
    private final int f68263x;

    /* renamed from: y */
    private final int f68264y;

    /* renamed from: z */
    private final List<String> f68265z;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.salesforce.marketingcloud.analytics.b$a */
    public @interface a {
    }

    @Retention(RetentionPolicy.SOURCE)
    @SuppressLint({"UniqueConstants"})
    /* renamed from: com.salesforce.marketingcloud.analytics.b$b */
    public @interface b {
    }

    private C20075b(Date date, int i14, int i15, List<String> list, String str, boolean z14, String str2) {
        ArrayList arrayList = new ArrayList();
        this.f68265z = arrayList;
        this.f68262w = (Date) C20351g.m59061a(date, "The Date is null.");
        C20351g.m59063a(i14 == 0 || i14 == 1, "The Product Type must be one of AnalyticProductType");
        this.f68263x = i14;
        C20351g.m59063a(i15 > 0, "AnalyticType must be a valid int > 0.");
        this.f68264y = i15;
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        this.f68261G = str;
        this.f68260F = m57607a(str2);
        this.f68258D = z14;
    }

    /* renamed from: a */
    public int m57608a() {
        return this.f68264y;
    }

    /* renamed from: b */
    public Date m57611b() {
        return this.f68262w;
    }

    /* renamed from: c */
    public String m57614c() {
        return this.f68260F;
    }

    /* renamed from: d */
    public int m57616d() {
        return this.f68256B;
    }

    /* renamed from: e */
    public String m57618e() {
        return this.f68259E;
    }

    /* renamed from: f */
    public String m57619f() {
        return this.f68255A;
    }

    /* renamed from: g */
    public int m57620g() {
        return this.f68257C;
    }

    /* renamed from: h */
    public boolean m57621h() {
        return this.f68258D;
    }

    /* renamed from: i */
    public List<String> m57622i() {
        List<String> list;
        synchronized (this.f68265z) {
            list = this.f68265z;
        }
        return list;
    }

    /* renamed from: j */
    public int m57623j() {
        return this.f68263x;
    }

    /* renamed from: k */
    public String m57624k() {
        return this.f68261G;
    }

    /* renamed from: a */
    private String m57607a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            String str2 = this.f68261G;
            if (str2 != null) {
                jSONObject.put("requestId", str2);
            }
        } catch (JSONException e14) {
            C20144g.m57938e(f68233a, e14, "unable to build et json payload", new Object[0]);
        }
        if (TextUtils.isEmpty(str)) {
            return jSONObject.toString();
        }
        jSONObject.put("propertyBag", new JSONObject(str));
        return jSONObject.toString();
    }

    /* renamed from: b */
    public void m57613b(String str) {
        this.f68260F = str;
    }

    /* renamed from: c */
    public void m57615c(String str) {
        this.f68259E = str;
    }

    /* renamed from: d */
    public void m57617d(String str) {
        this.f68255A = str;
    }

    /* renamed from: a */
    public static C20075b m57603a(@NonNull Date date, int i14, int i15) {
        return m57605a(date, i14, i15, Collections.EMPTY_LIST, null, false);
    }

    /* renamed from: b */
    public void m57612b(int i14) {
        this.f68257C = i14;
    }

    /* renamed from: a */
    public static C20075b m57604a(@NonNull Date date, int i14, int i15, @NonNull NotificationMessage notificationMessage, boolean z14) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(notificationMessage.m58570id());
        Region region = notificationMessage.region();
        if (region != null) {
            arrayList.add(region.m58355id());
        }
        return new C20075b(date, i14, i15, arrayList, notificationMessage.requestId(), z14, notificationMessage.propertyBag());
    }

    /* renamed from: a */
    public static C20075b m57605a(@NonNull Date date, int i14, int i15, List<String> list, String str, boolean z14) {
        return new C20075b(date, i14, i15, list, str, z14, null);
    }

    /* renamed from: a */
    public static C20075b m57606a(@NonNull Date date, int i14, int i15, List<String> list, boolean z14) {
        return m57605a(date, i14, i15, list, null, z14);
    }

    /* renamed from: a */
    public void m57609a(int i14) {
        this.f68256B = i14;
    }

    /* renamed from: a */
    public void m57610a(boolean z14) {
        this.f68258D = z14;
    }
}
