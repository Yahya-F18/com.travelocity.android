package pq3;

import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.flights.shared.FlightsConstants;
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.UUID;
import sq3.C69598a;

/* renamed from: pq3.t */
/* loaded from: classes11.dex */
public class C60896t implements InterfaceC60885i {

    /* renamed from: a */
    public String f242407a = m190266d();

    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "ab0ccb";
    }

    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    public void mo55079b(Context context, C60886j c60886j) throws IOException {
        String strM190265c;
        StringBuilder sb4 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.openFileInput("ioadft"), "UTF-8"));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                } else {
                    sb4.append(line);
                }
            }
            strM190265c = sb4.toString();
        } catch (IOException | Exception unused) {
            strM190265c = "";
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("IOSPT", 0);
        String string = sharedPreferences.contains("IOSPT") ? sharedPreferences.getString("IOSPT", "") : "";
        if ((strM190265c != null && !strM190265c.equals("")) || string == null || string.equals("")) {
            if (strM190265c != null && !strM190265c.equals("") && (string == null || string.equals(""))) {
                this.f242407a = strM190265c;
            } else if ((strM190265c == null || strM190265c.equals("")) && (string == null || string.equals(""))) {
                this.f242407a = m190266d();
                strM190265c = m190265c(context);
            }
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("IOSPT", 0).edit();
            editorEdit.putString("IOSPT", this.f242407a);
            editorEdit.commit();
            string = this.f242407a;
        } else {
            this.f242407a = string;
            strM190265c = m190265c(context);
        }
        c60886j.f242406a.put("ADFTOKEN", strM190265c);
        c60886j.f242406a.put("SPATOKEN", string);
    }

    /* renamed from: c */
    public final String m190265c(Context context) throws IOException {
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("ioadft", 0);
            fileOutputStreamOpenFileOutput.write(this.f242407a.getBytes());
            fileOutputStreamOpenFileOutput.close();
            return this.f242407a;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: d */
    public String m190266d() {
        try {
            return new String(C69598a.m217375a(C69598a.m217376b(UUID.randomUUID().toString().replace(FlightsConstants.MINUS_OPERATOR, "").toUpperCase(Locale.getDefault()).getBytes())), "utf-8");
        } catch (Throwable unused) {
            return "";
        }
    }
}
