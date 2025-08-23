package androidx.media3.exoplayer.drm;

import android.annotation.SuppressLint;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.text.TextUtils;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import androidx.media3.exoplayer.drm.C4333h;
import androidx.media3.exoplayer.drm.InterfaceC4332g;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import mm3.C52597e;
import org.json.JSONException;
import p200e5.C24011i;
import p425m5.C46288v3;
import p440n5.C53690a;
import p440n5.C53707r;
import p440n5.C53711v;
import p597s6.C67942l;

/* compiled from: FrameworkMediaDrm.java */
/* renamed from: androidx.media3.exoplayer.drm.h */
/* loaded from: classes.dex */
public final class C4333h implements InterfaceC4332g {

    /* renamed from: d */
    public static final InterfaceC4332g.c f23717d = new InterfaceC4332g.c() { // from class: n5.s
        @Override // androidx.media3.exoplayer.drm.InterfaceC4332g.c
        /* renamed from: a */
        public final InterfaceC4332g mo20110a(UUID uuid) {
            return C4333h.m20114n(uuid);
        }
    };

    /* renamed from: a */
    public final UUID f23718a;

    /* renamed from: b */
    public final MediaDrm f23719b;

    /* renamed from: c */
    public int f23720c;

    /* compiled from: FrameworkMediaDrm.java */
    /* renamed from: androidx.media3.exoplayer.drm.h$a */
    public static class a {
        /* renamed from: a */
        public static boolean m20127a(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }

        /* renamed from: b */
        public static void m20128b(MediaDrm mediaDrm, byte[] bArr, C46288v3 c46288v3) {
            LogSessionId logSessionIdM145917a = c46288v3.m145917a();
            if (logSessionIdM145917a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            C53711v.m168370a(C4176a.m19074e(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdM145917a);
        }
    }

    public C4333h(UUID uuid) throws UnsupportedSchemeException {
        C4176a.m19074e(uuid);
        C4176a.m19071b(!C24011i.f84492b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f23718a = uuid;
        MediaDrm mediaDrm = new MediaDrm(m20121u(uuid));
        this.f23719b = mediaDrm;
        this.f23720c = 1;
        if (C24011i.f84494d.equals(uuid) && m20124z()) {
            m20122w(mediaDrm);
        }
    }

    /* renamed from: A */
    public static C4333h m20113A(UUID uuid) throws UnsupportedDrmException {
        try {
            return new C4333h(uuid);
        } catch (UnsupportedSchemeException e14) {
            throw new UnsupportedDrmException(1, e14);
        } catch (Exception e15) {
            throw new UnsupportedDrmException(2, e15);
        }
    }

    /* renamed from: n */
    public static /* synthetic */ InterfaceC4332g m20114n(UUID uuid) {
        try {
            return m20113A(uuid);
        } catch (UnsupportedDrmException unused) {
            C4203p.m19337c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + TypeaheadConstants.DOT_VALUE);
            return new C4330e();
        }
    }

    /* renamed from: o */
    public static /* synthetic */ void m20115o(C4333h c4333h, InterfaceC4332g.b bVar, MediaDrm mediaDrm, byte[] bArr, int i14, int i15, byte[] bArr2) {
        c4333h.getClass();
        bVar.mo20056a(c4333h, bArr, i14, i15, bArr2);
    }

    /* renamed from: p */
    public static byte[] m20116p(byte[] bArr) {
        C4212y c4212y = new C4212y(bArr);
        int iM19424u = c4212y.m19424u();
        short sM19426w = c4212y.m19426w();
        short sM19426w2 = c4212y.m19426w();
        if (sM19426w != 1 || sM19426w2 != 1) {
            C4203p.m19340f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sM19426w3 = c4212y.m19426w();
        Charset charset = C52597e.f210592e;
        String strM19386F = c4212y.m19386F(sM19426w3, charset);
        if (strM19386F.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strM19386F.indexOf("</DATA>");
        if (iIndexOf == -1) {
            C4203p.m19342h("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strM19386F.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strM19386F.substring(iIndexOf);
        int i14 = iM19424u + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i14);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i14);
        byteBufferAllocate.putShort(sM19426w);
        byteBufferAllocate.putShort(sM19426w2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    /* renamed from: q */
    public static String m20117q(String str) {
        return "<LA_URL>https://x</LA_URL>".equals(str) ? "" : (C4197k0.f23020a < 33 || !"https://default.url".equals(str)) ? str : "";
    }

    /* renamed from: r */
    public static byte[] m20118r(UUID uuid, byte[] bArr) {
        return C24011i.f84493c.equals(uuid) ? C53690a.m168365a(bArr) : bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] m20119s(java.util.UUID r3, byte[] r4) {
        /*
            java.util.UUID r0 = p200e5.C24011i.f84495e
            boolean r1 = r0.equals(r3)
            if (r1 == 0) goto L18
            byte[] r1 = p597s6.C67942l.m213348e(r4, r3)
            if (r1 != 0) goto Lf
            goto L10
        Lf:
            r4 = r1
        L10:
            byte[] r4 = m20116p(r4)
            byte[] r4 = p597s6.C67942l.m213344a(r0, r4)
        L18:
            int r1 = androidx.media3.common.util.C4197k0.f23020a
            r2 = 23
            if (r1 >= r2) goto L26
            java.util.UUID r1 = p200e5.C24011i.f84494d
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L58
        L26:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L5f
            java.lang.String r0 = "Amazon"
            java.lang.String r1 = androidx.media3.common.util.C4197k0.f23022c
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L5f
            java.lang.String r0 = androidx.media3.common.util.C4197k0.f23023d
            java.lang.String r1 = "AFTB"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTS"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTM"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTT"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5f
        L58:
            byte[] r3 = p597s6.C67942l.m213348e(r4, r3)
            if (r3 == 0) goto L5f
            return r3
        L5f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.drm.C4333h.m20119s(java.util.UUID, byte[]):byte[]");
    }

    /* renamed from: t */
    public static String m20120t(UUID uuid, String str) {
        return (C4197k0.f23020a < 26 && C24011i.f84493c.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    /* renamed from: u */
    public static UUID m20121u(UUID uuid) {
        return (C4197k0.f23020a >= 27 || !C24011i.f84493c.equals(uuid)) ? uuid : C24011i.f84492b;
    }

    /* renamed from: w */
    public static void m20122w(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    /* renamed from: y */
    public static DrmInitData.SchemeData m20123y(UUID uuid, List<DrmInitData.SchemeData> list) {
        if (!C24011i.f84494d.equals(uuid)) {
            return list.get(0);
        }
        if (C4197k0.f23020a >= 28 && list.size() > 1) {
            DrmInitData.SchemeData schemeData = list.get(0);
            int length = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                DrmInitData.SchemeData schemeData2 = list.get(i14);
                byte[] bArr = (byte[]) C4176a.m19074e(schemeData2.f22696h);
                if (C4197k0.m19242c(schemeData2.f22695g, schemeData.f22695g) && C4197k0.m19242c(schemeData2.f22694f, schemeData.f22694f) && C67942l.m213346c(bArr)) {
                    length += bArr.length;
                }
            }
            byte[] bArr2 = new byte[length];
            int i15 = 0;
            for (int i16 = 0; i16 < list.size(); i16++) {
                byte[] bArr3 = (byte[]) C4176a.m19074e(list.get(i16).f22696h);
                int length2 = bArr3.length;
                System.arraycopy(bArr3, 0, bArr2, i15, length2);
                i15 += length2;
            }
            return schemeData.m18834a(bArr2);
        }
        for (int i17 = 0; i17 < list.size(); i17++) {
            DrmInitData.SchemeData schemeData3 = list.get(i17);
            int iM213350g = C67942l.m213350g((byte[]) C4176a.m19074e(schemeData3.f22696h));
            int i18 = C4197k0.f23020a;
            if ((i18 < 23 && iM213350g == 0) || (i18 >= 23 && iM213350g == 1)) {
                return schemeData3;
            }
        }
        return list.get(0);
    }

    /* renamed from: z */
    public static boolean m20124z() {
        return "ASUS_Z00AD".equals(C4197k0.f23023d);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: a */
    public void mo20107a(byte[] bArr, C46288v3 c46288v3) {
        if (C4197k0.f23020a >= 31) {
            try {
                a.m20128b(this.f23719b, bArr, c46288v3);
            } catch (UnsupportedOperationException unused) {
                C4203p.m19342h("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: b */
    public Map<String, String> mo20095b(byte[] bArr) {
        return this.f23719b.queryKeyStatus(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: c */
    public InterfaceC4332g.d mo20096c() {
        MediaDrm.ProvisionRequest provisionRequest = this.f23719b.getProvisionRequest();
        return new InterfaceC4332g.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: d */
    public byte[] mo20097d() throws MediaDrmException {
        return this.f23719b.openSession();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: e */
    public void mo20098e(byte[] bArr, byte[] bArr2) {
        this.f23719b.restoreKeys(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: f */
    public byte[] mo20099f(byte[] bArr, byte[] bArr2) throws JSONException, DeniedByServerException, NotProvisionedException {
        if (C24011i.f84493c.equals(this.f23718a)) {
            bArr2 = C53690a.m168366b(bArr2);
        }
        return this.f23719b.provideKeyResponse(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: g */
    public void mo20100g(byte[] bArr) throws DeniedByServerException {
        this.f23719b.provideProvisionResponse(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: h */
    public int mo20101h() {
        return 2;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: j */
    public boolean mo20103j(byte[] bArr, String str) {
        if (C4197k0.f23020a >= 31) {
            return a.m20127a(this.f23719b, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.f23718a, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: k */
    public void mo20104k(byte[] bArr) {
        this.f23719b.closeSession(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: l */
    public void mo20105l(final InterfaceC4332g.b bVar) {
        this.f23719b.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: n5.t
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i14, int i15, byte[] bArr2) {
                C4333h.m20115o(this.f215169a, bVar, mediaDrm, bArr, i14, i15, bArr2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    @SuppressLint({"WrongConstant"})
    /* renamed from: m */
    public InterfaceC4332g.a mo20106m(byte[] bArr, List<DrmInitData.SchemeData> list, int i14, HashMap<String, String> map) throws NotProvisionedException {
        DrmInitData.SchemeData schemeDataM20123y;
        byte[] bArrM20119s;
        String strM20120t;
        if (list != null) {
            schemeDataM20123y = m20123y(this.f23718a, list);
            bArrM20119s = m20119s(this.f23718a, (byte[]) C4176a.m19074e(schemeDataM20123y.f22696h));
            strM20120t = m20120t(this.f23718a, schemeDataM20123y.f22695g);
        } else {
            schemeDataM20123y = null;
            bArrM20119s = null;
            strM20120t = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f23719b.getKeyRequest(bArr, bArrM20119s, strM20120t, i14, map);
        byte[] bArrM20118r = m20118r(this.f23718a, keyRequest.getData());
        String strM20117q = m20117q(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strM20117q) && schemeDataM20123y != null && !TextUtils.isEmpty(schemeDataM20123y.f22694f)) {
            strM20117q = schemeDataM20123y.f22694f;
        }
        return new InterfaceC4332g.a(bArrM20118r, strM20117q, C4197k0.f23020a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    public synchronized void release() {
        int i14 = this.f23720c - 1;
        this.f23720c = i14;
        if (i14 == 0) {
            this.f23719b.release();
        }
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public C53707r mo20102i(byte[] bArr) throws MediaCryptoException {
        return new C53707r(m20121u(this.f23718a), bArr, C4197k0.f23020a < 21 && C24011i.f84494d.equals(this.f23718a) && "L3".equals(m20126x("securityLevel")));
    }

    /* renamed from: x */
    public String m20126x(String str) {
        return this.f23719b.getPropertyString(str);
    }
}
