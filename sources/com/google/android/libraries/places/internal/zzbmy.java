package com.google.android.libraries.places.internal;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.qualtrics.digital.RequestInterceptor;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbmy {
    private static final zzboz zza;
    private static final zzbmv[] zzb;
    private static final Map zzc;

    static {
        zzboz zzbozVar = zzboz.zza;
        zza = zzboy.zza(":");
        zzbmv zzbmvVar = new zzbmv(zzbmv.zze, zzboy.zza(""));
        zzboz zzbozVar2 = zzbmv.zzb;
        zzbmv zzbmvVar2 = new zzbmv(zzbozVar2, zzboy.zza("GET"));
        zzbmv zzbmvVar3 = new zzbmv(zzbozVar2, zzboy.zza("POST"));
        zzboz zzbozVar3 = zzbmv.zzc;
        zzbmv zzbmvVar4 = new zzbmv(zzbozVar3, zzboy.zza(AgentHeaderCreator.AGENT_DIVIDER));
        zzbmv zzbmvVar5 = new zzbmv(zzbozVar3, zzboy.zza("/index.html"));
        zzboz zzbozVar4 = zzbmv.zzd;
        zzbmv zzbmvVar6 = new zzbmv(zzbozVar4, zzboy.zza("http"));
        zzbmv zzbmvVar7 = new zzbmv(zzbozVar4, zzboy.zza(CarSearchUrlQueryParams.SCHEME_HTTPS));
        zzboz zzbozVar5 = zzbmv.zza;
        zzb = new zzbmv[]{zzbmvVar, zzbmvVar2, zzbmvVar3, zzbmvVar4, zzbmvVar5, zzbmvVar6, zzbmvVar7, new zzbmv(zzbozVar5, zzboy.zza("200")), new zzbmv(zzbozVar5, zzboy.zza("204")), new zzbmv(zzbozVar5, zzboy.zza("206")), new zzbmv(zzbozVar5, zzboy.zza("304")), new zzbmv(zzbozVar5, zzboy.zza("400")), new zzbmv(zzbozVar5, zzboy.zza("404")), new zzbmv(zzbozVar5, zzboy.zza("500")), new zzbmv("accept-charset", ""), new zzbmv("accept-encoding", "gzip, deflate"), new zzbmv("accept-language", ""), new zzbmv("accept-ranges", ""), new zzbmv("accept", ""), new zzbmv("access-control-allow-origin", ""), new zzbmv("age", ""), new zzbmv("allow", ""), new zzbmv("authorization", ""), new zzbmv("cache-control", ""), new zzbmv("content-disposition", ""), new zzbmv("content-encoding", ""), new zzbmv("content-language", ""), new zzbmv(RequestInterceptor.CONTENT_LENGTH, ""), new zzbmv("content-location", ""), new zzbmv("content-range", ""), new zzbmv(RequestInterceptor.CONTENT_TYPE, ""), new zzbmv("cookie", ""), new zzbmv("date", ""), new zzbmv("etag", ""), new zzbmv("expect", ""), new zzbmv("expires", ""), new zzbmv(UrlParamsAndKeys.originKey, ""), new zzbmv("host", ""), new zzbmv("if-match", ""), new zzbmv("if-modified-since", ""), new zzbmv("if-none-match", ""), new zzbmv("if-range", ""), new zzbmv("if-unmodified-since", ""), new zzbmv("last-modified", ""), new zzbmv("link", ""), new zzbmv("location", ""), new zzbmv("max-forwards", ""), new zzbmv("proxy-authenticate", ""), new zzbmv("proxy-authorization", ""), new zzbmv("range", ""), new zzbmv("referer", ""), new zzbmv("refresh", ""), new zzbmv("retry-after", ""), new zzbmv("server", ""), new zzbmv("set-cookie", ""), new zzbmv("strict-transport-security", ""), new zzbmv("transfer-encoding", ""), new zzbmv("user-agent", ""), new zzbmv("vary", ""), new zzbmv("via", ""), new zzbmv("www-authenticate", "")};
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        int i14 = 0;
        while (true) {
            zzbmv[] zzbmvVarArr = zzb;
            int length = zzbmvVarArr.length;
            if (i14 >= 61) {
                zzc = Collections.unmodifiableMap(linkedHashMap);
                return;
            } else {
                if (!linkedHashMap.containsKey(zzbmvVarArr[i14].zzf)) {
                    linkedHashMap.put(zzbmvVarArr[i14].zzf, Integer.valueOf(i14));
                }
                i14++;
            }
        }
    }

    public static /* synthetic */ zzboz zza(zzboz zzbozVar) throws IOException {
        int iZzj = zzbozVar.zzj();
        for (int i14 = 0; i14 < iZzj; i14++) {
            byte bZzi = zzbozVar.zzi(i14);
            if (bZzi >= 65 && bZzi <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(zzbozVar.zze()));
            }
        }
        return zzbozVar;
    }
}
