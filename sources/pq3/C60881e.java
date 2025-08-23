package pq3;

import android.content.Context;
import com.iovation.deviceprint.lib.DevicePrint.C19536R;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: pq3.e */
/* loaded from: classes11.dex */
public class C60881e implements InterfaceC60885i {
    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "c6c31d";
    }

    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    public void mo55079b(Context context, C60886j c60886j) {
        String str;
        c60886j.f242406a.put("BBSC", "Android");
        try {
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
            str = String.format(Locale.ENGLISH, "%04d-%02d-%02dT%02d:%02d:%02d.%03dZ", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)), Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)), Integer.valueOf(calendar.get(14)));
        } catch (Throwable unused) {
            str = null;
        }
        c60886j.f242406a.put("CLIENT_TIME", str);
        c60886j.f242406a.put("SDKVER", context.getString(C19536R.string.ff_sdk_ver));
        c60886j.f242406a.put("SDKBN", context.getString(C19536R.string.ff_sdk_b));
    }
}
