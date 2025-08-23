package pq3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import com.expedia.universalloginv2.navigation.ULScreensKt;

/* renamed from: pq3.s */
/* loaded from: classes11.dex */
public class C60895s implements InterfaceC60885i {
    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "fb6742";
    }

    @Override // pq3.InterfaceC60885i
    @SuppressLint({"HardwareIds"})
    /* renamed from: b */
    public void mo55079b(Context context, C60886j c60886j) {
        GsmCellLocation gsmCellLocation;
        int baseStationId;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(ULScreensKt.PHONE);
        if (telephonyManager == null) {
            return;
        }
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
            CdmaCellLocation cdmaCellLocation = null;
            try {
                gsmCellLocation = (GsmCellLocation) telephonyManager.getCellLocation();
            } catch (ClassCastException | Exception unused) {
                gsmCellLocation = null;
            }
            try {
                cdmaCellLocation = (CdmaCellLocation) telephonyManager.getCellLocation();
            } catch (ClassCastException | Exception unused2) {
            }
            if (gsmCellLocation != null) {
                int cid = gsmCellLocation.getCid();
                int lac = gsmCellLocation.getLac();
                if (cid != -1) {
                    c60886j.f242406a.put("CID", Integer.toString(cid));
                }
                if (lac != -1) {
                    c60886j.f242406a.put("LAC", Integer.toString(lac));
                }
            }
            if (cdmaCellLocation != null && (baseStationId = cdmaCellLocation.getBaseStationId()) != -1) {
                c60886j.f242406a.put("CID", Integer.toString(baseStationId));
            }
        }
        c60886j.f242406a.put("CARCC", telephonyManager.getSimCountryIso());
        String simOperator = telephonyManager.getSimOperator();
        if (simOperator != null && !simOperator.equals("") && simOperator.length() > 0) {
            c60886j.f242406a.put("CARNC", simOperator.substring(3));
            c60886j.f242406a.put("CARMC", simOperator.substring(0, 3));
        }
        c60886j.f242406a.put("CARN", telephonyManager.getSimOperatorName());
        c60886j.f242406a.put("CARID", telephonyManager.getNetworkOperator());
        c60886j.f242406a.put("ARGCC", telephonyManager.getNetworkCountryIso());
        String networkOperator = telephonyManager.getNetworkOperator();
        if (networkOperator != null && !networkOperator.equals("") && networkOperator.length() > 0) {
            c60886j.f242406a.put("ARGNC", networkOperator.substring(3));
            c60886j.f242406a.put("ARGMC", networkOperator.substring(0, 3));
        }
        c60886j.f242406a.put("ARGN", telephonyManager.getNetworkOperatorName());
    }
}
