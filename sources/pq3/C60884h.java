package pq3;

import android.content.Context;
import com.iovation.mobile.android.details.C19537RP;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oq3.C58249a;
import qq3.C62949a;
import qq3.C62950b;
import qq3.C62951c;

/* renamed from: pq3.h */
/* loaded from: classes11.dex */
public class C60884h {

    /* renamed from: a */
    public static final List<InterfaceC60885i> f242403a;

    /* renamed from: b */
    public static final List<InterfaceC60879c> f242404b;

    /* renamed from: c */
    public static C60886j f242405c;

    static {
        ArrayList arrayList = new ArrayList();
        f242403a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        f242404b = arrayList2;
        f242405c = new C60886j();
        arrayList.add(new C60881e());
        arrayList.add(new C60882f());
        arrayList.add(new C60889m());
        arrayList.add(new C60898v());
        arrayList.add(new C60895s());
        arrayList.add(new C60878b());
        arrayList.add(new C60880d());
        arrayList.add(new C60892p());
        arrayList.add(new C60894r());
        arrayList.add(new C60893q());
        arrayList.add(new C60890n());
        arrayList.add(new C60877a());
        arrayList.add(new C19537RP());
        arrayList.add(new C60896t());
        arrayList.add(new C60897u());
        arrayList.add(new C60883g());
        arrayList.add(new C60888l());
        arrayList.add(new C60891o());
        C62950b c62950b = new C62950b();
        arrayList2.add(c62950b);
        arrayList2.add(new C62951c());
        arrayList2.add(new C62949a(c62950b));
    }

    /* renamed from: a */
    public static void m190257a(Context context) throws FileNotFoundException {
        String string;
        C60886j c60886j = new C60886j();
        f242405c = c60886j;
        try {
            if (!C58249a.m182214d(new File(context.getFilesDir(), "iovcfg"), context)) {
                StringBuilder sb4 = new StringBuilder();
                try {
                    FileInputStream fileInputStreamOpenFileInput = context.openFileInput("iovcfg");
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStreamOpenFileInput));
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                sb4.append(line);
                            } else {
                                try {
                                    break;
                                } catch (Throwable unused) {
                                }
                            }
                        }
                        string = sb4.toString();
                    } finally {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (Throwable unused2) {
                        }
                    }
                } catch (FileNotFoundException unused3) {
                    string = "";
                }
                if (!string.isEmpty()) {
                    C58249a.m182212b(C58249a.m182211a(string.getBytes("UTF-8")));
                }
            }
        } catch (Exception e14) {
            c60886j.f242406a.put("JCERR", e14.getMessage());
        }
        Iterator it = ((ArrayList) f242404b).iterator();
        while (it.hasNext()) {
            ((InterfaceC60879c) it.next()).mo190255a(context, f242405c);
        }
    }
}
