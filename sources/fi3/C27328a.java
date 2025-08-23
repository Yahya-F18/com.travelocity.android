package fi3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import hi3.C32186f;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57576o;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: IntegrityManager.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J#\u0010\t\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Lfi3/a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "", "parameters", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Map;)V", "input", "", "d", "(Ljava/lang/String;)Z", "textFeature", "b", "(Ljava/lang/String;)Ljava/lang/String;", "Z", "enabled", "isSampleEnabled", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: fi3.a */
/* loaded from: classes7.dex */
public final class C27328a {

    /* renamed from: a */
    @NotNull
    public static final C27328a f100475a = new C27328a();

    /* renamed from: b, reason: from kotlin metadata */
    public static boolean enabled;

    /* renamed from: c, reason: from kotlin metadata */
    public static boolean isSampleEnabled;

    @JvmStatic
    /* renamed from: a */
    public static final void m81245a() {
        if (C72602a.m228783d(C27328a.class)) {
            return;
        }
        try {
            enabled = true;
            C57576o c57576o = C57576o.f228872a;
            isSampleEnabled = C57576o.m180006d("FBSDKFeatureIntegritySample", C18749v.m49443m(), false);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C27328a.class);
        }
    }

    @JvmStatic
    /* renamed from: c */
    public static final void m81246c(@NotNull Map<String, String> parameters) {
        if (C72602a.m228783d(C27328a.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            if (!enabled || parameters.isEmpty()) {
                return;
            }
            try {
                List<String> listQ1 = CollectionsKt.m123352q1(parameters.keySet());
                JSONObject jSONObject = new JSONObject();
                for (String str : listQ1) {
                    String str2 = parameters.get(str);
                    if (str2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    String str3 = str2;
                    C27328a c27328a = f100475a;
                    if (c27328a.m81248d(str) || c27328a.m81248d(str3)) {
                        parameters.remove(str);
                        if (!isSampleEnabled) {
                            str3 = "";
                        }
                        jSONObject.put(str, str3);
                    }
                }
                if (jSONObject.length() != 0) {
                    String string = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "restrictiveParamJson.toString()");
                    parameters.put("_onDeviceParams", string);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C27328a.class);
        }
    }

    /* renamed from: b */
    public final String m81247b(String textFeature) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i14 = 0; i14 < 30; i14++) {
                fArr[i14] = 0.0f;
            }
            C32186f c32186f = C32186f.f121000a;
            String[] strArrM95277q = C32186f.m95277q(C32186f.a.MTML_INTEGRITY_DETECT, new float[][]{fArr}, new String[]{textFeature});
            if (strArrM95277q == null) {
                return DevicePublicKeyStringDef.NONE;
            }
            String str = strArrM95277q[0];
            return str == null ? DevicePublicKeyStringDef.NONE : str;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: d */
    public final boolean m81248d(String input) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            return !Intrinsics.m123810e(DevicePublicKeyStringDef.NONE, m81247b(input));
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }
}
