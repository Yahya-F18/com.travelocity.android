package vn3;

import nn3.InterfaceC55691e0;
import org.joda.time.DateTimeConstants;
import org.json.JSONObject;
import vn3.C78115d;

/* compiled from: DefaultSettingsJsonTransform.java */
/* renamed from: vn3.b */
/* loaded from: classes10.dex */
public class C78113b implements InterfaceC78120i {
    /* renamed from: b */
    public static C78115d m245407b(InterfaceC55691e0 interfaceC55691e0) {
        return new C78115d(interfaceC55691e0.mo173651a() + DateTimeConstants.MILLIS_PER_HOUR, new C78115d.b(8, 4), new C78115d.a(true, false, false), 0, DateTimeConstants.SECONDS_PER_HOUR, 10.0d, 1.2d, 60);
    }

    @Override // vn3.InterfaceC78120i
    /* renamed from: a */
    public C78115d mo245408a(InterfaceC55691e0 interfaceC55691e0, JSONObject jSONObject) {
        return m245407b(interfaceC55691e0);
    }
}
