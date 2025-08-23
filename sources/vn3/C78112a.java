package vn3;

import android.app.appsearch.SearchResults;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import kn3.C40948g;
import nn3.C55698i;
import org.json.JSONObject;
import tn3.C73795g;

/* compiled from: CachedSettingsIo.java */
/* renamed from: vn3.a */
/* loaded from: classes10.dex */
public class C78112a {

    /* renamed from: a */
    public final File f320001a;

    public C78112a(C73795g c73795g) {
        this.f320001a = c73795g.m232726g("com.crashlytics.settings.json");
    }

    /* renamed from: a */
    public final File m245404a() {
        return this.f320001a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public JSONObject m245405b() throws Throwable {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        C40948g.m122788f().m122790b("Checking for cached settings...");
        SearchResults searchResults = 0;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File fileM245404a = m245404a();
                if (fileM245404a.exists()) {
                    fileInputStream = new FileInputStream(fileM245404a);
                    try {
                        jSONObject = new JSONObject(C55698i.m173731A(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e14) {
                        e = e14;
                        C40948g.m122788f().m122793e("Failed to fetch cached settings", e);
                        C55698i.m173737f(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } else {
                    C40948g.m122788f().m122796i("Settings file does not exist.");
                    jSONObject = null;
                }
                C55698i.m173737f(fileInputStream2, "Error while closing settings cache file.");
                return jSONObject;
            } catch (Throwable th4) {
                th = th4;
                searchResults = "Checking for cached settings...";
                C55698i.m173737f(searchResults, "Error while closing settings cache file.");
                throw th;
            }
        } catch (Exception e15) {
            e = e15;
            fileInputStream = null;
        } catch (Throwable th5) {
            th = th5;
            C55698i.m173737f(searchResults, "Error while closing settings cache file.");
            throw th;
        }
    }

    /* renamed from: c */
    public void m245406c(long j14, JSONObject jSONObject) throws Throwable {
        FileWriter fileWriter;
        C40948g.m122788f().m122796i("Writing settings to cache file...");
        if (jSONObject != null) {
            FileWriter fileWriter2 = null;
            try {
                try {
                    jSONObject.put("expires_at", j14);
                    fileWriter = new FileWriter(m245404a());
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Exception e14) {
                e = e14;
            }
            try {
                fileWriter.write(jSONObject.toString());
                fileWriter.flush();
                C55698i.m173737f(fileWriter, "Failed to close settings writer.");
            } catch (Exception e15) {
                e = e15;
                fileWriter2 = fileWriter;
                C40948g.m122788f().m122793e("Failed to cache settings", e);
                C55698i.m173737f(fileWriter2, "Failed to close settings writer.");
            } catch (Throwable th5) {
                th = th5;
                fileWriter2 = fileWriter;
                C55698i.m173737f(fileWriter2, "Failed to close settings writer.");
                throw th;
            }
        }
    }
}
