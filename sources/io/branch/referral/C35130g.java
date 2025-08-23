package io.branch.referral;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BranchJsonConfig.java */
/* renamed from: io.branch.referral.g */
/* loaded from: classes11.dex */
public class C35130g {

    /* renamed from: b */
    public static C35130g f133765b;

    /* renamed from: a */
    public JSONObject f133766a;

    /* compiled from: BranchJsonConfig.java */
    /* renamed from: io.branch.referral.g$a */
    public enum a {
        branchKey,
        testKey,
        liveKey,
        useTestInstance,
        enableLogging,
        deferInitForPluginRuntime,
        apiUrl
    }

    public C35130g(Context context) throws IOException {
        this.f133766a = null;
        try {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open("branch.json")));
                StringBuilder sb4 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        this.f133766a = new JSONObject(sb4.toString());
                        return;
                    }
                    sb4.append(line);
                }
            } catch (FileNotFoundException unused) {
            }
        } catch (IOException e14) {
            Log.e("BranchJsonConfig", "Error loading branch.json: " + e14.getMessage());
        } catch (JSONException e15) {
            Log.e("BranchJsonConfig", "Error parsing branch.json: " + e15.getMessage());
        }
    }

    /* renamed from: e */
    public static C35130g m105034e(@NonNull Context context) {
        if (f133765b == null) {
            f133765b = new C35130g(context);
        }
        return f133765b;
    }

    /* renamed from: a */
    public String m105035a() {
        JSONObject jSONObject = this.f133766a;
        if (jSONObject == null) {
            return null;
        }
        try {
            a aVar = a.apiUrl;
            if (jSONObject.has(aVar.toString())) {
                return this.f133766a.getString(aVar.toString());
            }
            return null;
        } catch (JSONException e14) {
            Log.e("BranchJsonConfig", "Error parsing branch.json: " + e14.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    public String m105036b() {
        a aVar = a.branchKey;
        if (!m105043j(aVar) && (!m105043j(a.liveKey) || !m105043j(a.testKey) || !m105043j(a.useTestInstance))) {
            return null;
        }
        try {
            return m105043j(aVar) ? this.f133766a.getString(aVar.toString()) : m105041h().booleanValue() ? m105040g() : m105039f();
        } catch (JSONException e14) {
            Log.e("BranchJsonConfig", "Error parsing branch.json: " + e14.getMessage());
            return null;
        }
    }

    /* renamed from: c */
    public Boolean m105037c() {
        a aVar = a.deferInitForPluginRuntime;
        if (!m105043j(aVar)) {
            return null;
        }
        try {
            return Boolean.valueOf(this.f133766a.getBoolean(aVar.toString()));
        } catch (JSONException e14) {
            Log.e("BranchJsonConfig", "Error parsing branch.json: " + e14.getMessage());
            return Boolean.FALSE;
        }
    }

    /* renamed from: d */
    public Boolean m105038d() {
        a aVar = a.enableLogging;
        if (!m105043j(aVar)) {
            return null;
        }
        try {
            return Boolean.valueOf(this.f133766a.getBoolean(aVar.toString()));
        } catch (JSONException e14) {
            Log.e("BranchJsonConfig", "Error parsing branch.json: " + e14.getMessage());
            return Boolean.FALSE;
        }
    }

    /* renamed from: f */
    public final String m105039f() {
        a aVar = a.liveKey;
        if (!m105043j(aVar)) {
            return null;
        }
        try {
            return this.f133766a.getString(aVar.toString());
        } catch (JSONException e14) {
            Log.e("BranchJsonConfig", "Error parsing branch.json: " + e14.getMessage());
            return null;
        }
    }

    /* renamed from: g */
    public final String m105040g() {
        JSONObject jSONObject = this.f133766a;
        if (jSONObject == null) {
            return null;
        }
        try {
            a aVar = a.testKey;
            if (jSONObject.has(aVar.toString())) {
                return this.f133766a.getString(aVar.toString());
            }
            return null;
        } catch (JSONException e14) {
            Log.e("BranchJsonConfig", "Error parsing branch.json: " + e14.getMessage());
            return null;
        }
    }

    /* renamed from: h */
    public Boolean m105041h() {
        a aVar = a.useTestInstance;
        if (!m105043j(aVar)) {
            return null;
        }
        try {
            return Boolean.valueOf(this.f133766a.getBoolean(aVar.toString()));
        } catch (JSONException e14) {
            Log.e("BranchJsonConfig", "Error parsing branch.json: " + e14.getMessage());
            return Boolean.FALSE;
        }
    }

    /* renamed from: i */
    public boolean m105042i() {
        return this.f133766a != null;
    }

    /* renamed from: j */
    public boolean m105043j(a aVar) {
        JSONObject jSONObject = this.f133766a;
        return jSONObject != null && jSONObject.has(aVar.toString());
    }
}
