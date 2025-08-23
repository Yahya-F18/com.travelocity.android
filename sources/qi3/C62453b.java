package qi3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18590a0;
import com.facebook.C18593b0;
import com.facebook.C18749v;
import com.facebook.GraphRequest;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import oi3.C57569k0;
import oi3.C57570l;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qi3.C62454c;

/* compiled from: ExceptionAnalyzer.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\n\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u0003R\u0016\u0010\u000e\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lqi3/b;", "", "<init>", "()V", "", "d", "()Z", "", "b", "", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Throwable;)V", "Z", "enabled", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: qi3.b */
/* loaded from: classes8.dex */
public final class C62453b {

    /* renamed from: a */
    @NotNull
    public static final C62453b f248834a = new C62453b();

    /* renamed from: b, reason: from kotlin metadata */
    public static boolean enabled;

    @JvmStatic
    /* renamed from: b */
    public static final void m194540b() throws JSONException {
        enabled = true;
        if (C18749v.m49446p()) {
            f248834a.m194544e();
        }
    }

    @JvmStatic
    /* renamed from: c */
    public static final void m194541c(Throwable e14) {
        if (!enabled || m194542d() || e14 == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        StackTraceElement[] stackTrace = e14.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "e.stackTrace");
        for (StackTraceElement stackTraceElement : stackTrace) {
            C57570l c57570l = C57570l.f228827a;
            String className = stackTraceElement.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "it.className");
            C57570l.b bVarM179981d = C57570l.m179981d(className);
            if (bVarM179981d != C57570l.b.Unknown) {
                C57570l.m179980c(bVarM179981d);
                hashSet.add(bVarM179981d.toString());
            }
        }
        if (!C18749v.m49446p() || hashSet.isEmpty()) {
            return;
        }
        C62454c.a aVar = C62454c.a.f248844a;
        C62454c.a.m194554c(new JSONArray((Collection) hashSet)).m194551g();
    }

    @JvmStatic
    /* renamed from: d */
    public static final boolean m194542d() {
        return false;
    }

    /* renamed from: f */
    public static final void m194543f(C62454c instrumentData, C18593b0 response) {
        Intrinsics.checkNotNullParameter(instrumentData, "$instrumentData");
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            if (response.getError() == null) {
                JSONObject jSONObjectM48847d = response.getJsonObject();
                if (Intrinsics.m123810e(jSONObjectM48847d == null ? null : Boolean.valueOf(jSONObjectM48847d.getBoolean("success")), Boolean.TRUE)) {
                    instrumentData.m194545a();
                }
            }
        } catch (JSONException unused) {
        }
    }

    /* renamed from: e */
    public final void m194544e() throws JSONException {
        if (C57569k0.m179916U()) {
            return;
        }
        File[] fileArrM194579m = C62462k.m194579m();
        ArrayList arrayList = new ArrayList();
        int length = fileArrM194579m.length;
        int i14 = 0;
        while (i14 < length) {
            File file = fileArrM194579m[i14];
            i14++;
            final C62454c c62454cM194555d = C62454c.a.m194555d(file);
            if (c62454cM194555d.m194550f()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("crash_shield", c62454cM194555d.toString());
                    GraphRequest.Companion c18580c = GraphRequest.INSTANCE;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                    String str = String.format("%s/instruments", Arrays.copyOf(new Object[]{C18749v.m49443m()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                    arrayList.add(c18580c.m48755A(null, str, jSONObject, new GraphRequest.InterfaceC18579b() { // from class: qi3.a
                        @Override // com.facebook.GraphRequest.InterfaceC18579b
                        /* renamed from: a */
                        public final void mo3336a(C18593b0 c18593b0) {
                            C62453b.m194543f(c62454cM194555d, c18593b0);
                        }
                    }));
                } catch (JSONException unused) {
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        new C18590a0(arrayList).m48832n();
    }
}
