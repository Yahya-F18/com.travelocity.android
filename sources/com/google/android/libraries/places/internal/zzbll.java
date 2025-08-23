package com.google.android.libraries.places.internal;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.libraries.places.api.model.PlaceTypes;
import io.ably.lib.http.HttpConstants;
import java.io.EOFException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Socket;
import java.net.URI;
import java.util.Collections;
import java.util.Deque;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import mm3.C52603k;
import mm3.C52609q;
import mm3.InterfaceC52616x;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.p482ws.RealWebSocket;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbll implements zzbac, zzbkr, zzblx {
    public static final /* synthetic */ int zzc = 0;
    private static final Map zzd;
    private static final Logger zze;
    private zzaxs zzA;
    private boolean zzB;
    private zzbde zzC;
    private boolean zzD;
    private boolean zzE;
    private final SocketFactory zzF;
    private SSLSocketFactory zzG;
    private int zzH;
    private final Deque zzI;
    private final zzbmd zzJ;
    private zzbee zzK;
    private final Runnable zzL;
    private final int zzM;
    private final zzbki zzN;
    private final zzbdf zzO;
    final zzauu zza;
    int zzb;
    private final InetSocketAddress zzf;
    private final String zzg;
    private final String zzh;
    private final Random zzi;
    private final InterfaceC52616x zzj;
    private final int zzk;
    private final zzbnh zzl;
    private zzbgd zzm;
    private zzbks zzn;
    private zzblz zzo;
    private final Object zzp;
    private final zzavg zzq;
    private int zzr;
    private final Map zzs;
    private final Executor zzt;
    private final zzbjo zzu;
    private final ScheduledExecutorService zzv;
    private final int zzw;
    private int zzx;
    private zzblk zzy;
    private zzatc zzz;

    static {
        EnumMap enumMap = new EnumMap(zzbmr.class);
        zzbmr zzbmrVar = zzbmr.NO_ERROR;
        zzaxs zzaxsVar = zzaxs.zzh;
        enumMap.put((EnumMap) zzbmrVar, (zzbmr) zzaxsVar.zze("No error: A GRPC status of OK should have been sent"));
        enumMap.put((EnumMap) zzbmr.PROTOCOL_ERROR, (zzbmr) zzaxsVar.zze("Protocol error"));
        enumMap.put((EnumMap) zzbmr.INTERNAL_ERROR, (zzbmr) zzaxsVar.zze("Internal error"));
        enumMap.put((EnumMap) zzbmr.FLOW_CONTROL_ERROR, (zzbmr) zzaxsVar.zze("Flow control error"));
        enumMap.put((EnumMap) zzbmr.STREAM_CLOSED, (zzbmr) zzaxsVar.zze("Stream closed"));
        enumMap.put((EnumMap) zzbmr.FRAME_TOO_LARGE, (zzbmr) zzaxsVar.zze("Frame too large"));
        enumMap.put((EnumMap) zzbmr.REFUSED_STREAM, (zzbmr) zzaxs.zzi.zze("Refused stream"));
        enumMap.put((EnumMap) zzbmr.CANCEL, (zzbmr) zzaxs.zzb.zze("Cancelled"));
        enumMap.put((EnumMap) zzbmr.COMPRESSION_ERROR, (zzbmr) zzaxsVar.zze("Compression error"));
        enumMap.put((EnumMap) zzbmr.CONNECT_ERROR, (zzbmr) zzaxsVar.zze("Connect error"));
        enumMap.put((EnumMap) zzbmr.ENHANCE_YOUR_CALM, (zzbmr) zzaxs.zzf.zze("Enhance your calm"));
        enumMap.put((EnumMap) zzbmr.INADEQUATE_SECURITY, (zzbmr) zzaxs.zze.zze("Inadequate security"));
        zzd = Collections.unmodifiableMap(enumMap);
        zze = Logger.getLogger(zzbll.class.getName());
    }

    public zzbll(zzbkz zzbkzVar, InetSocketAddress inetSocketAddress, String str, String str2, zzatc zzatcVar, zzauu zzauuVar, Runnable runnable) {
        InterfaceC52616x interfaceC52616x = zzbda.zzo;
        zzbnd zzbndVar = new zzbnd();
        this.zzi = new Random();
        Object obj = new Object();
        this.zzp = obj;
        this.zzs = new HashMap();
        this.zzH = 0;
        this.zzI = new LinkedList();
        this.zzO = new zzble(this);
        this.zzb = 30000;
        this.zzf = (InetSocketAddress) C52609q.m165297r(inetSocketAddress, PlaceTypes.ADDRESS);
        this.zzg = str;
        this.zzw = 4194304;
        this.zzk = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        this.zzt = (Executor) C52609q.m165297r(zzbkzVar.zza, "executor");
        this.zzu = new zzbjo(zzbkzVar.zza);
        this.zzv = (ScheduledExecutorService) C52609q.m165297r(zzbkzVar.zzb, "scheduledExecutorService");
        this.zzr = 3;
        this.zzF = SocketFactory.getDefault();
        this.zzG = zzbkzVar.zzd;
        this.zzJ = (zzbmd) C52609q.m165297r(zzbkzVar.zze, "connectionSpec");
        this.zzj = (InterfaceC52616x) C52609q.m165297r(interfaceC52616x, "stopwatchFactory");
        this.zzl = (zzbnh) C52609q.m165297r(zzbndVar, "variant");
        StringBuilder sb4 = new StringBuilder();
        if (str2 != null) {
            sb4.append(str2);
            sb4.append(' ');
        }
        sb4.append("grpc-java-okhttp/1.69.0-SNAPSHOT");
        this.zzh = sb4.toString();
        this.zza = zzauuVar;
        this.zzL = (Runnable) C52609q.m165297r(runnable, "tooManyPingsRunnable");
        this.zzM = Integer.MAX_VALUE;
        this.zzN = zzbkzVar.zzc.zza();
        this.zzq = zzavg.zza(zzbll.class, inetSocketAddress.toString());
        zzata zzataVarZzb = zzatc.zzb();
        zzataVarZzb.zza(zzbcs.zzb, zzatcVar);
        this.zzz = zzataVarZzb.zzc();
        synchronized (obj) {
        }
    }

    private final void zzV(zzbld zzbldVar) {
        C52609q.m165303x(zzbldVar.zzx().zzJ() == -1, "StreamId already assigned");
        this.zzs.put(Integer.valueOf(this.zzr), zzbldVar);
        zzab(zzbldVar);
        zzbldVar.zzx().zzF(this.zzr);
        if (zzbldVar.zzy() == zzawt.UNARY || zzbldVar.zzy() == zzawt.SERVER_STREAMING) {
            zzbldVar.zzz();
        } else {
            this.zzn.zze();
        }
        int i14 = this.zzr;
        if (i14 < 2147483645) {
            this.zzr = i14 + 2;
        } else {
            this.zzr = Integer.MAX_VALUE;
            zzu(Integer.MAX_VALUE, zzbmr.NO_ERROR, zzaxs.zzi.zze("Stream ids exhausted"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzW, reason: merged with bridge method [inline-methods] */
    public final boolean zzr() {
        boolean z14 = false;
        while (!this.zzI.isEmpty() && this.zzs.size() < this.zzH) {
            zzV((zzbld) this.zzI.poll());
            z14 = true;
        }
        return z14;
    }

    private static String zzX(zzbpl zzbplVar) throws IOException {
        zzbov zzbovVar = new zzbov();
        while (zzbplVar.zza(zzbovVar, 1L) != -1) {
            if (zzbovVar.zzk(zzbovVar.getZzb() - 1) == 10) {
                return zzbovVar.zzq(Long.MAX_VALUE);
            }
        }
        throw new EOFException("\\n not found: ".concat(String.valueOf(zzbovVar.zzn(zzbovVar.getZzb()).zzg())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzY, reason: merged with bridge method [inline-methods] */
    public final void zzu(int i14, zzbmr zzbmrVar, zzaxs zzaxsVar) {
        synchronized (this.zzp) {
            try {
                if (this.zzA == null) {
                    this.zzA = zzaxsVar;
                    this.zzm.zzd(zzaxsVar);
                }
                if (zzbmrVar != null && !this.zzB) {
                    this.zzB = true;
                    this.zzn.zzj(0, zzbmrVar, new byte[0]);
                }
                Iterator it = this.zzs.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((Integer) entry.getKey()).intValue() > i14) {
                        it.remove();
                        ((zzbld) entry.getValue()).zzx().zzg(zzaxsVar, zzazp.REFUSED, false, new zzawq());
                        zzaa((zzbld) entry.getValue());
                    }
                }
                for (zzbld zzbldVar : this.zzI) {
                    zzbldVar.zzx().zzg(zzaxsVar, zzazp.MISCARRIED, true, new zzawq());
                    zzaa(zzbldVar);
                }
                this.zzI.clear();
                zzZ();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    private final void zzZ() {
        if (this.zzA == null || !this.zzs.isEmpty() || !this.zzI.isEmpty() || this.zzD) {
            return;
        }
        this.zzD = true;
        zzbee zzbeeVar = this.zzK;
        if (zzbeeVar != null) {
            zzbeeVar.zzd();
        }
        zzbde zzbdeVar = this.zzC;
        if (zzbdeVar != null) {
            zzbdeVar.zzc(zzac());
            this.zzC = null;
        }
        if (!this.zzB) {
            this.zzB = true;
            this.zzn.zzj(0, zzbmr.NO_ERROR, new byte[0]);
        }
        this.zzn.close();
    }

    private final void zzaa(zzbld zzbldVar) {
        if (this.zzE && this.zzI.isEmpty() && this.zzs.isEmpty()) {
            this.zzE = false;
            zzbee zzbeeVar = this.zzK;
            if (zzbeeVar != null) {
                zzbeeVar.zzc();
            }
        }
        if (zzbldVar.zzi()) {
            this.zzO.zza(zzbldVar, false);
        }
    }

    private final void zzab(zzbld zzbldVar) {
        if (!this.zzE) {
            this.zzE = true;
            zzbee zzbeeVar = this.zzK;
            if (zzbeeVar != null) {
                zzbeeVar.zzb();
            }
        }
        if (zzbldVar.zzi()) {
            this.zzO.zza(zzbldVar, true);
        }
    }

    private final Throwable zzac() {
        synchronized (this.zzp) {
            try {
                zzaxs zzaxsVar = this.zzA;
                if (zzaxsVar != null) {
                    return new zzaxt(zzaxsVar, null);
                }
                return new zzaxt(zzaxs.zzi.zze("Connection closed"), null);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public static zzaxs zzq(zzbmr zzbmrVar) {
        zzaxs zzaxsVar = (zzaxs) zzd.get(zzbmrVar);
        if (zzaxsVar != null) {
            return zzaxsVar;
        }
        zzaxs zzaxsVar2 = zzaxs.zzc;
        int i14 = zzbmrVar.zzs;
        StringBuilder sb4 = new StringBuilder(String.valueOf(i14).length() + 26);
        sb4.append("Unknown http2 error code: ");
        sb4.append(i14);
        return zzaxsVar2.zze(sb4.toString());
    }

    public final String toString() {
        return C52603k.m165256c(this).m165260c("logId", this.zzq.zzc()).m165261d(PlaceTypes.ADDRESS, this.zzf).toString();
    }

    public final /* synthetic */ zzbks zzA() {
        return this.zzn;
    }

    public final /* synthetic */ zzblz zzB() {
        return this.zzo;
    }

    public final /* synthetic */ Object zzC() {
        return this.zzp;
    }

    public final /* synthetic */ Map zzD() {
        return this.zzs;
    }

    public final /* synthetic */ Executor zzE() {
        return this.zzt;
    }

    public final /* synthetic */ int zzF() {
        return this.zzx;
    }

    public final /* synthetic */ void zzG(int i14) {
        this.zzx = i14;
    }

    public final /* synthetic */ zzblk zzH() {
        return this.zzy;
    }

    public final /* synthetic */ void zzI(zzblk zzblkVar) {
        this.zzy = zzblkVar;
    }

    public final /* synthetic */ zzatc zzJ() {
        return this.zzz;
    }

    public final /* synthetic */ void zzK(zzatc zzatcVar) {
        this.zzz = zzatcVar;
    }

    public final /* synthetic */ zzaxs zzL() {
        return this.zzA;
    }

    public final /* synthetic */ zzbde zzM() {
        return this.zzC;
    }

    public final /* synthetic */ void zzN(zzbde zzbdeVar) {
        this.zzC = null;
    }

    public final /* synthetic */ SocketFactory zzO() {
        return this.zzF;
    }

    public final /* synthetic */ SSLSocketFactory zzP() {
        return this.zzG;
    }

    public final /* synthetic */ void zzQ(int i14) {
        this.zzH = i14;
    }

    public final /* synthetic */ zzbmd zzR() {
        return this.zzJ;
    }

    public final /* synthetic */ zzbee zzS() {
        return this.zzK;
    }

    public final /* synthetic */ Runnable zzT() {
        return this.zzL;
    }

    public final /* synthetic */ int zzU() {
        return this.zzM;
    }

    @Override // com.google.android.libraries.places.internal.zzbge
    public final Runnable zzap(zzbgd zzbgdVar) {
        this.zzm = (zzbgd) C52609q.m165297r(zzbgdVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        zzbkq zzbkqVarZza = zzbkq.zza(this.zzu, this, Constants.LX_LAST_PAGE_INDEX);
        zzbko zzbkoVar = new zzbko(zzbkqVarZza, this.zzl.zzb(zzbpb.zzd(zzbkqVarZza), true));
        synchronized (this.zzp) {
            zzbks zzbksVar = new zzbks(this, zzbkoVar);
            this.zzn = zzbksVar;
            this.zzo = new zzblz(this, zzbksVar);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        CountDownLatch countDownLatch2 = new CountDownLatch(1);
        CyclicBarrier cyclicBarrier = new CyclicBarrier(2);
        this.zzu.execute(new zzblh(this, countDownLatch, cyclicBarrier, zzbkqVarZza, countDownLatch2));
        this.zzt.execute(new zzbli(this, cyclicBarrier, countDownLatch2));
        try {
            synchronized (this.zzp) {
                this.zzn.zzd();
                zzbng zzbngVar = new zzbng();
                zzbngVar.zza(7, 0, this.zzk);
                this.zzn.zzi(zzbngVar);
            }
            countDownLatch.countDown();
            this.zzu.execute(new zzblj(this));
            return null;
        } catch (Throwable th4) {
            countDownLatch.countDown();
            throw th4;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzazr
    public final /* bridge */ /* synthetic */ zzazo zzb(zzawu zzawuVar, zzawq zzawqVar, zzatg zzatgVar, zzats[] zzatsVarArr) {
        zzbld zzbldVar;
        C52609q.m165297r(zzawuVar, "method");
        C52609q.m165297r(zzawqVar, "headers");
        zzbjy zzbjyVarZza = zzbjy.zza(zzatsVarArr, this.zzz, zzawqVar);
        synchronized (this.zzp) {
            zzbldVar = new zzbld(zzawuVar, zzawqVar, this.zzn, this, this.zzo, this.zzp, this.zzw, this.zzk, this.zzg, this.zzh, zzbjyVarZza, this.zzN, zzatgVar, false);
        }
        return zzbldVar;
    }

    @Override // com.google.android.libraries.places.internal.zzavl
    public final zzavg zzc() {
        return this.zzq;
    }

    @Override // com.google.android.libraries.places.internal.zzbge
    public final void zzd(zzaxs zzaxsVar) {
        synchronized (this.zzp) {
            try {
                if (this.zzA != null) {
                    return;
                }
                this.zzA = zzaxsVar;
                this.zzm.zzd(zzaxsVar);
                zzZ();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbge
    public final void zze(zzaxs zzaxsVar) {
        zzd(zzaxsVar);
        synchronized (this.zzp) {
            try {
                Iterator it = this.zzs.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    it.remove();
                    ((zzbld) entry.getValue()).zzx().zzg(zzaxsVar, zzazp.PROCESSED, false, new zzawq());
                    zzaa((zzbld) entry.getValue());
                }
                for (zzbld zzbldVar : this.zzI) {
                    zzbldVar.zzx().zzg(zzaxsVar, zzazp.MISCARRIED, true, new zzawq());
                    zzaa(zzbldVar);
                }
                this.zzI.clear();
                zzZ();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbac
    public final zzatc zzf() {
        return this.zzz;
    }

    @Override // com.google.android.libraries.places.internal.zzbkr
    public final void zzg(Throwable th4) {
        C52609q.m165297r(th4, "failureCause");
        zzu(0, zzbmr.INTERNAL_ERROR, zzaxs.zzi.zzd(th4));
    }

    public final boolean zzh() {
        return this.zzG == null;
    }

    public final void zzi(zzbld zzbldVar) {
        zzaxs zzaxsVar = this.zzA;
        if (zzaxsVar != null) {
            zzbldVar.zzx().zzg(zzaxsVar, zzazp.MISCARRIED, true, new zzawq());
        } else if (this.zzs.size() < this.zzH) {
            zzV(zzbldVar);
        } else {
            this.zzI.add(zzbldVar);
            zzab(zzbldVar);
        }
    }

    public final void zzj(zzbld zzbldVar) {
        this.zzI.remove(zzbldVar);
        zzaa(zzbldVar);
    }

    public final String zzk() {
        URI uriZzb = zzbda.zzb(this.zzg);
        return uriZzb.getHost() != null ? uriZzb.getHost() : this.zzg;
    }

    public final int zzl() {
        URI uriZzb = zzbda.zzb(this.zzg);
        return uriZzb.getPort() != -1 ? uriZzb.getPort() : this.zzf.getPort();
    }

    @Override // com.google.android.libraries.places.internal.zzblx
    public final zzblw[] zzm() {
        zzblw[] zzblwVarArr;
        synchronized (this.zzp) {
            try {
                zzblwVarArr = new zzblw[this.zzs.size()];
                Iterator it = this.zzs.values().iterator();
                int i14 = 0;
                while (it.hasNext()) {
                    zzblwVarArr[i14] = ((zzbld) it.next()).zzx().zzK();
                    i14++;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzblwVarArr;
    }

    public final void zzn(int i14, zzaxs zzaxsVar, zzazp zzazpVar, boolean z14, zzbmr zzbmrVar, zzawq zzawqVar) {
        synchronized (this.zzp) {
            try {
                zzbld zzbldVar = (zzbld) this.zzs.remove(Integer.valueOf(i14));
                if (zzbldVar != null) {
                    if (zzbmrVar != null) {
                        this.zzn.zzb(i14, zzbmr.CANCEL);
                    }
                    if (zzaxsVar != null) {
                        zzblc zzblcVarZzx = zzbldVar.zzx();
                        if (zzawqVar == null) {
                            zzawqVar = new zzawq();
                        }
                        zzblcVarZzx.zzg(zzaxsVar, zzazpVar, z14, zzawqVar);
                    }
                    if (!zzr()) {
                        zzZ();
                    }
                    zzaa(zzbldVar);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final boolean zzo(int i14) {
        boolean z14;
        synchronized (this.zzp) {
            z14 = false;
            if (i14 < this.zzr && (i14 & 1) == 1) {
                z14 = true;
            }
        }
        return z14;
    }

    public final zzbld zzp(int i14) {
        zzbld zzbldVar;
        synchronized (this.zzp) {
            zzbldVar = (zzbld) this.zzs.get(Integer.valueOf(i14));
        }
        return zzbldVar;
    }

    public final /* synthetic */ Socket zzs(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) throws NumberFormatException, IOException, zzaxt {
        Socket socketCreateSocket;
        int i14;
        String strSubstring;
        try {
            socketCreateSocket = inetSocketAddress2.getAddress() != null ? this.zzF.createSocket(inetSocketAddress2.getAddress(), inetSocketAddress2.getPort()) : this.zzF.createSocket(inetSocketAddress2.getHostName(), inetSocketAddress2.getPort());
            try {
                socketCreateSocket.setTcpNoDelay(true);
                socketCreateSocket.setSoTimeout(this.zzb);
                zzbpl zzbplVarZzb = zzbpb.zzb(socketCreateSocket);
                zzbow zzbowVarZzd = zzbpb.zzd(zzbpb.zza(socketCreateSocket));
                zzbni zzbniVar = new zzbni();
                zzbniVar.zza(CarSearchUrlQueryParams.SCHEME_HTTPS);
                zzbniVar.zzb(inetSocketAddress.getHostName());
                zzbniVar.zzc(inetSocketAddress.getPort());
                zzbnj zzbnjVarZze = zzbniVar.zze();
                zzbnk zzbnkVar = new zzbnk();
                zzbnkVar.zza(zzbnjVarZze);
                String strZza = zzbnjVarZze.zza();
                int iZzb = zzbnjVarZze.zzb();
                StringBuilder sb4 = new StringBuilder(String.valueOf(strZza).length() + 1 + String.valueOf(iZzb).length());
                sb4.append(strZza);
                sb4.append(":");
                sb4.append(iZzb);
                zzbnkVar.zzb("Host", sb4.toString());
                zzbnkVar.zzb("User-Agent", this.zzh);
                if (str != null && str2 != null) {
                    try {
                        StringBuilder sb5 = new StringBuilder(str.length() + 1 + str2.length());
                        sb5.append(str);
                        sb5.append(":");
                        sb5.append(str2);
                        byte[] bytes = sb5.toString().getBytes("ISO-8859-1");
                        zzboz zzbozVar = zzboz.zza;
                        String strZzf = zzboy.zzb(bytes).zzf();
                        StringBuilder sb6 = new StringBuilder(strZzf.length() + 6);
                        sb6.append("Basic ");
                        sb6.append(strZzf);
                        zzbnkVar.zzb(HttpConstants.Headers.PROXY_AUTHORIZATION, sb6.toString());
                    } catch (UnsupportedEncodingException unused) {
                        throw new AssertionError();
                    }
                }
                zzbnl zzbnlVarZzc = zzbnkVar.zzc();
                zzbnj zzbnjVarZza = zzbnlVarZzc.zza();
                zzbowVarZzd.zzH(String.format(Locale.US, "CONNECT %s:%d HTTP/1.1", zzbnjVarZza.zza(), Integer.valueOf(zzbnjVarZza.zzb()))).zzH("\r\n");
                int iZza = zzbnlVarZzc.zzb().zza();
                for (int i15 = 0; i15 < iZza; i15++) {
                    zzbowVarZzd.zzH(zzbnlVarZzc.zzb().zzb(i15)).zzH(": ").zzH(zzbnlVarZzc.zzb().zzc(i15)).zzH("\r\n");
                }
                zzbowVarZzd.zzH("\r\n");
                zzbowVarZzd.flush();
                String strZzX = zzX(zzbplVarZzb);
                if (strZzX.startsWith("HTTP/1.")) {
                    i14 = 9;
                    if (strZzX.length() < 9 || strZzX.charAt(8) != ' ') {
                        throw new ProtocolException("Unexpected status line: ".concat(strZzX));
                    }
                    int iCharAt = strZzX.charAt(7) - '0';
                    if (iCharAt != 0 && iCharAt != 1) {
                        throw new ProtocolException("Unexpected status line: ".concat(strZzX));
                    }
                    zzbmo zzbmoVar = zzbmo.HTTP_1_0;
                } else {
                    if (!strZzX.startsWith("ICY ")) {
                        throw new ProtocolException("Unexpected status line: ".concat(strZzX));
                    }
                    zzbmo zzbmoVar2 = zzbmo.HTTP_1_0;
                    i14 = 4;
                }
                int i16 = i14 + 3;
                if (strZzX.length() < i16) {
                    throw new ProtocolException("Unexpected status line: ".concat(strZzX));
                }
                try {
                    int i17 = Integer.parseInt(strZzX.substring(i14, i16));
                    if (strZzX.length() <= i16) {
                        strSubstring = "";
                    } else {
                        if (strZzX.charAt(i16) != ' ') {
                            throw new ProtocolException("Unexpected status line: ".concat(strZzX));
                        }
                        strSubstring = strZzX.substring(i14 + 4);
                    }
                    while (!zzX(zzbplVarZzb).equals("")) {
                    }
                    if (i17 >= 200 && i17 < 300) {
                        socketCreateSocket.setSoTimeout(0);
                        return socketCreateSocket;
                    }
                    zzbov zzbovVar = new zzbov();
                    try {
                        socketCreateSocket.shutdownOutput();
                        zzbplVarZzb.zza(zzbovVar, RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE);
                    } catch (IOException e14) {
                        String string = e14.toString();
                        StringBuilder sb7 = new StringBuilder(String.valueOf(string).length() + 21);
                        sb7.append("Unable to read body: ");
                        sb7.append(string);
                        zzbovVar.zzv(sb7.toString());
                    }
                    try {
                        socketCreateSocket.close();
                    } catch (IOException unused2) {
                    }
                    throw new zzaxt(zzaxs.zzi.zze(String.format(Locale.US, "Response returned from proxy was not successful (expected 2xx, got %d %s). Response body:\n%s", Integer.valueOf(i17), strSubstring, zzbovVar.zzo())), null);
                } catch (NumberFormatException unused3) {
                    throw new ProtocolException("Unexpected status line: ".concat(strZzX));
                }
            } catch (IOException e15) {
                e = e15;
                if (socketCreateSocket != null) {
                    zzbda.zzh(socketCreateSocket);
                }
                throw new zzaxt(zzaxs.zzi.zze("Failed trying to connect with proxy").zzd(e), null);
            }
        } catch (IOException e16) {
            e = e16;
            socketCreateSocket = null;
        }
    }

    public final /* synthetic */ void zzt(zzbmr zzbmrVar, String str) {
        zzu(0, zzbmrVar, zzq(zzbmrVar).zzf(str));
    }

    public final /* synthetic */ InetSocketAddress zzw() {
        return this.zzf;
    }

    public final /* synthetic */ int zzx() {
        return this.zzk;
    }

    public final /* synthetic */ zzbnh zzy() {
        return this.zzl;
    }

    public final /* synthetic */ zzbgd zzz() {
        return this.zzm;
    }
}
