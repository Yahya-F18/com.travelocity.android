package pq3;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;

/* renamed from: pq3.g */
/* loaded from: classes11.dex */
public class C60883g implements InterfaceC60885i {
    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "9adf7a";
    }

    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    public void mo55079b(Context context, C60886j c60886j) {
        if (context.checkCallingOrSelfPermission("android.permission.CAMERA") == 0) {
            try {
                c60886j.f242406a.put("ACAT", m190256c(context));
            } catch (Exception unused) {
            }
        }
    }

    @TargetApi(21)
    /* renamed from: c */
    public final String m190256c(Context context) throws CameraAccessException {
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        String str = "{";
        for (int i14 = 0; i14 < cameraManager.getCameraIdList().length; i14++) {
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(cameraManager.getCameraIdList()[i14]);
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            if (num != null && (num.intValue() == 1 || num.intValue() == 3)) {
                String strValueOf = String.valueOf(cameraCharacteristics.get(CameraCharacteristics.SENSOR_CALIBRATION_TRANSFORM1));
                if (!strValueOf.equals("null")) {
                    str = str + "'" + i14 + "':'" + strValueOf + "';";
                }
            }
        }
        if (str.equals("{")) {
            return "";
        }
        return str + "}";
    }
}
