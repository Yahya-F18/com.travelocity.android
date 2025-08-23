package androidx.media3.exoplayer.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import androidx.media3.common.DrmInitData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p399l5.InterfaceC42990b;
import p425m5.C46288v3;

/* compiled from: ExoMediaDrm.java */
/* renamed from: androidx.media3.exoplayer.drm.g */
/* loaded from: classes.dex */
public interface InterfaceC4332g {

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: androidx.media3.exoplayer.drm.g$a */
    public static final class a {

        /* renamed from: a */
        public final byte[] f23712a;

        /* renamed from: b */
        public final String f23713b;

        /* renamed from: c */
        public final int f23714c;

        public a(byte[] bArr, String str, int i14) {
            this.f23712a = bArr;
            this.f23713b = str;
            this.f23714c = i14;
        }

        /* renamed from: a */
        public byte[] m20108a() {
            return this.f23712a;
        }

        /* renamed from: b */
        public String m20109b() {
            return this.f23713b;
        }
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: androidx.media3.exoplayer.drm.g$b */
    public interface b {
        /* renamed from: a */
        void mo20056a(InterfaceC4332g interfaceC4332g, byte[] bArr, int i14, int i15, byte[] bArr2);
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: androidx.media3.exoplayer.drm.g$c */
    public interface c {
        /* renamed from: a */
        InterfaceC4332g mo20110a(UUID uuid);
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: androidx.media3.exoplayer.drm.g$d */
    public static final class d {

        /* renamed from: a */
        public final byte[] f23715a;

        /* renamed from: b */
        public final String f23716b;

        public d(byte[] bArr, String str) {
            this.f23715a = bArr;
            this.f23716b = str;
        }

        /* renamed from: a */
        public byte[] m20111a() {
            return this.f23715a;
        }

        /* renamed from: b */
        public String m20112b() {
            return this.f23716b;
        }
    }

    /* renamed from: b */
    Map<String, String> mo20095b(byte[] bArr);

    /* renamed from: c */
    d mo20096c();

    /* renamed from: d */
    byte[] mo20097d() throws MediaDrmException;

    /* renamed from: e */
    void mo20098e(byte[] bArr, byte[] bArr2);

    /* renamed from: f */
    byte[] mo20099f(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    /* renamed from: g */
    void mo20100g(byte[] bArr) throws DeniedByServerException;

    /* renamed from: h */
    int mo20101h();

    /* renamed from: i */
    InterfaceC42990b mo20102i(byte[] bArr) throws MediaCryptoException;

    /* renamed from: j */
    boolean mo20103j(byte[] bArr, String str);

    /* renamed from: k */
    void mo20104k(byte[] bArr);

    /* renamed from: l */
    void mo20105l(b bVar);

    /* renamed from: m */
    a mo20106m(byte[] bArr, List<DrmInitData.SchemeData> list, int i14, HashMap<String, String> map) throws NotProvisionedException;

    void release();

    /* renamed from: a */
    default void mo20107a(byte[] bArr, C46288v3 c46288v3) {
    }
}
