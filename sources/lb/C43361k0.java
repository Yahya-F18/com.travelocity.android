package lb;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p668vb.C77523a;

/* renamed from: lb.k0 */
/* loaded from: classes12.dex */
public final class C43361k0 extends AbstractC43350f implements InterfaceC43353g0 {
    @Override // lb.InterfaceC43353g0
    /* renamed from: a */
    public final ArrayList mo136749a() {
        ArrayList arrayList = new ArrayList();
        C77523a.f316094b.m243260b(4, "SoftwareInformation", "Collecting signals", new Throwable[0]);
        arrayList.add(new C43351f0("mobile_sdk__os_version", Build.VERSION.RELEASE));
        arrayList.add(new C43351f0("mobile_sdk__os_sdk_version", Integer.valueOf(Build.VERSION.SDK_INT)));
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__kernel", new InterfaceC43348e() { // from class: lb.h0
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173390a.m136766e();
            }
        });
        arrayList.add(new C43351f0("mobile_sdk__bootloader", Build.BOOTLOADER));
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__os_build_tags", new InterfaceC43348e() { // from class: lb.i0
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173392a.m136764c();
            }
        });
        arrayList.add(new C43351f0("mobile_sdk__os_build_type", Build.TYPE));
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__codec_hash", new InterfaceC43348e() { // from class: lb.j0
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173394a.m136765d();
            }
        });
        return arrayList;
    }

    /* renamed from: c */
    public final ArrayList m136764c() {
        return new ArrayList(Arrays.asList(Build.TAGS.split(",")));
    }

    /* renamed from: d */
    public final String m136765d() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(new MediaCodecList(1).getCodecInfos()));
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) arrayList.get(i14);
            JSONObject jSONObject = new JSONObject();
            String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
            jSONObject.put("name", mediaCodecInfo.getName());
            for (String str : supportedTypes) {
                jSONObject.put("supportedTypes", str);
            }
            jSONArray.put(jSONObject);
        }
        C77523a.f316094b.m243260b(4, "SoftwareInformation", "Codec: " + jSONArray.toString(), new Throwable[0]);
        return AbstractC43350f.m136759a(jSONArray.toString());
    }

    /* renamed from: e */
    public final String m136766e() {
        return System.getProperty("os.version", "");
    }
}
