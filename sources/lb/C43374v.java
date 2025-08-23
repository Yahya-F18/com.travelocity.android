package lb;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.InputDevice;
import android.view.WindowManager;
import com.expedia.bookings.data.SuggestionResultType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p377kb.AbstractC39020a;
import p377kb.AbstractC39021b;
import p459o.C56441b;
import p668vb.AbstractC77524b;
import p668vb.C77523a;

/* renamed from: lb.v */
/* loaded from: classes12.dex */
public final class C43374v extends AbstractC43350f implements InterfaceC43353g0 {

    /* renamed from: b */
    public final Context f173404b;

    public C43374v(Context context) {
        this.f173404b = context;
    }

    @Override // lb.InterfaceC43353g0
    /* renamed from: a */
    public final ArrayList mo136749a() {
        String str;
        ArrayList arrayList = new ArrayList();
        C77523a.f316094b.m243260b(4, "HardwareInformation", "Collecting signals", new Throwable[0]);
        arrayList.add(new C43351f0("mobile_sdk__board", Build.BOARD));
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__cpu_abi", new InterfaceC43348e() { // from class: lb.n
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173396a.m136771e();
            }
        });
        arrayList.add(new C43351f0("mobile_sdk__hardware", Build.HARDWARE));
        if (Build.VERSION.SDK_INT >= 31) {
            arrayList.add(new C43351f0("mobile_sdk__soc_manufacturer", Build.SOC_MANUFACTURER));
            arrayList.add(new C43351f0("mobile_sdk__soc_model", Build.SOC_MODEL));
        }
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__device_arch", new InterfaceC43348e() { // from class: lb.p
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173398a.m136773g();
            }
        });
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__cpu_cores", new InterfaceC43348e() { // from class: lb.q
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return Integer.valueOf(this.f173399a.m136772f());
            }
        });
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__gpu", new InterfaceC43348e() { // from class: lb.r
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173400a.m136774h();
            }
        });
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__storage_info", new InterfaceC43348e() { // from class: lb.s
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173401a.m136777k();
            }
        });
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) this.f173404b.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        Pair pair = new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels));
        arrayList.add(new C43351f0("mobile_sdk__screen_width", (Integer) pair.first));
        arrayList.add(new C43351f0("mobile_sdk__screen_height", (Integer) pair.second));
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__input_devices_hash", new InterfaceC43348e() { // from class: lb.t
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173402a.m136775i();
            }
        });
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__sensors_hash", new InterfaceC43348e() { // from class: lb.u
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173403a.m136776j();
            }
        });
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__camera_lens_info", new InterfaceC43348e() { // from class: lb.m
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173395a.m136770d();
            }
        });
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__bio_fingerprint", new InterfaceC43348e() { // from class: lb.o
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return Integer.valueOf(this.f173397a.m136769c());
            }
        });
        Intent intentRegisterReceiver = this.f173404b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        if (intExtra == 1) {
            str = "Unknown";
        } else if (intExtra != 2) {
            str = intExtra != 3 ? intExtra != 4 ? intExtra != 5 ? "Undefined" : "Full" : "Unplugged" : "Discharging";
        } else {
            int intExtra2 = intentRegisterReceiver.getIntExtra("plugged", -1);
            if (intExtra2 == 1) {
                str = AbstractC39021b.m116559a(1) + " " + AbstractC39020a.m116558a(2);
            } else if (intExtra2 == 2) {
                str = AbstractC39021b.m116559a(1) + " " + AbstractC39020a.m116558a(1);
            } else if (intExtra2 != 4) {
                str = "";
            } else {
                str = AbstractC39021b.m116559a(1) + " " + AbstractC39020a.m116558a(3);
            }
        }
        Pair pair2 = new Pair(str, Integer.valueOf(((BatteryManager) this.f173404b.getSystemService("batterymanager")).getIntProperty(4)));
        arrayList.add(new C43351f0("mobile_sdk__battery_status", (String) pair2.first));
        arrayList.add(new C43351f0("mobile_sdk__battery_capacity", (Integer) pair2.second));
        return arrayList;
    }

    /* renamed from: c */
    public final int m136769c() {
        int iM175782a = C56441b.m175781g(this.f173404b).m175782a(SuggestionResultType.REGION);
        if (iM175782a == 11) {
            return 2;
        }
        if (iM175782a != 12 && iM175782a != 15 && iM175782a != -2) {
            if (iM175782a == -1) {
                return 0;
            }
            if (iM175782a == 0) {
                return 3;
            }
            if (iM175782a != 1) {
                return 0;
            }
        }
        return 1;
    }

    /* renamed from: d */
    public final ArrayList m136770d() throws CameraAccessException {
        CameraManager cameraManager = (CameraManager) this.f173404b.getSystemService("camera");
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        for (String str : cameraManager.getCameraIdList()) {
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
            CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
            if (((Integer) cameraCharacteristics.get(key)).intValue() == 0) {
                i16++;
            } else if (((Integer) cameraCharacteristics.get(key)).intValue() == 1) {
                i15++;
            } else {
                i14++;
            }
        }
        return new ArrayList(Arrays.asList(Integer.valueOf(i16), Integer.valueOf(i15), Integer.valueOf(i14)));
    }

    /* renamed from: e */
    public final ArrayList m136771e() {
        return new ArrayList(Arrays.asList(Build.SUPPORTED_ABIS));
    }

    /* renamed from: f */
    public final int m136772f() {
        return Runtime.getRuntime().availableProcessors();
    }

    /* renamed from: g */
    public final String m136773g() {
        return System.getProperty("os.arch", "");
    }

    /* renamed from: h */
    public final String m136774h() {
        return AbstractC77524b.f316096a.getString("gpuInfo", "");
    }

    /* renamed from: i */
    public final String m136775i() {
        StringBuilder sb4 = new StringBuilder();
        int[] deviceIds = InputDevice.getDeviceIds();
        if (deviceIds.length <= 0) {
            return "";
        }
        for (int i14 : deviceIds) {
            InputDevice device = InputDevice.getDevice(i14);
            sb4.append(device.getName() + "," + device.getVendorId() + ";");
        }
        String str = deviceIds.length + "#" + sb4.toString();
        return AbstractC43350f.m136759a(str.substring(str.indexOf("#") + 1));
    }

    /* renamed from: j */
    public final String m136776j() {
        StringBuilder sb4 = new StringBuilder();
        List<Sensor> sensorList = ((SensorManager) this.f173404b.getSystemService("sensor")).getSensorList(-1);
        if (sensorList.size() <= 0) {
            return null;
        }
        for (int i14 = 0; i14 < sensorList.size(); i14++) {
            sb4.append(sensorList.get(i14).getName() + "," + sensorList.get(i14).getVendor() + ";");
        }
        return AbstractC43350f.m136759a(sb4.toString());
    }

    /* renamed from: k */
    public final ArrayList m136777k() {
        ArrayList arrayList = new ArrayList();
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long availableBlocksLong = statFs.getAvailableBlocksLong() * blockSizeLong;
        long blockCountLong = statFs.getBlockCountLong() * blockSizeLong;
        arrayList.add(Long.valueOf(availableBlocksLong));
        arrayList.add(Long.valueOf(blockCountLong));
        if (Environment.isExternalStorageRemovable()) {
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getPath());
            long blockSizeLong2 = statFs2.getBlockSizeLong();
            long availableBlocksLong2 = statFs2.getAvailableBlocksLong() * blockSizeLong2;
            long blockCountLong2 = statFs2.getBlockCountLong() * blockSizeLong2;
            arrayList.add(Long.valueOf(availableBlocksLong2));
            arrayList.add(Long.valueOf(blockCountLong2));
        }
        return arrayList;
    }
}
