package pq3;

import android.content.Context;
import java.util.Currency;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: pq3.v */
/* loaded from: classes11.dex */
public class C60898v implements InterfaceC60885i {
    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "5f1fa4";
    }

    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    public void mo55079b(Context context, C60886j c60886j) {
        c60886j.f242406a.put("TZ", TimeZone.getDefault().getID());
        c60886j.f242406a.put("LANG", Locale.getDefault().toString());
        c60886j.f242406a.put("CURR", Currency.getInstance(Locale.getDefault()).getCurrencyCode());
    }
}
