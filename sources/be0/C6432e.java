package be0;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import be0.InterfaceC6428a;
import com.expedia.bookings.data.SuggestionResultType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: StandardGifDecoder.java */
/* renamed from: be0.e */
/* loaded from: classes17.dex */
public class C6432e implements InterfaceC6428a {

    /* renamed from: u */
    public static final String f33500u = "e";

    /* renamed from: a */
    public int[] f33501a;

    /* renamed from: b */
    public final int[] f33502b;

    /* renamed from: c */
    public final InterfaceC6428a.a f33503c;

    /* renamed from: d */
    public ByteBuffer f33504d;

    /* renamed from: e */
    public byte[] f33505e;

    /* renamed from: f */
    public short[] f33506f;

    /* renamed from: g */
    public byte[] f33507g;

    /* renamed from: h */
    public byte[] f33508h;

    /* renamed from: i */
    public byte[] f33509i;

    /* renamed from: j */
    public int[] f33510j;

    /* renamed from: k */
    public int f33511k;

    /* renamed from: l */
    public C6430c f33512l;

    /* renamed from: m */
    public Bitmap f33513m;

    /* renamed from: n */
    public boolean f33514n;

    /* renamed from: o */
    public int f33515o;

    /* renamed from: p */
    public int f33516p;

    /* renamed from: q */
    public int f33517q;

    /* renamed from: r */
    public int f33518r;

    /* renamed from: s */
    public Boolean f33519s;

    /* renamed from: t */
    @NonNull
    public Bitmap.Config f33520t;

    public C6432e(@NonNull InterfaceC6428a.a aVar, C6430c c6430c, ByteBuffer byteBuffer, int i14) {
        this(aVar);
        m27992q(c6430c, byteBuffer, i14);
    }

    @Override // be0.InterfaceC6428a
    /* renamed from: a */
    public void mo27948a(@NonNull Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f33520t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // be0.InterfaceC6428a
    /* renamed from: b */
    public void mo27949b() {
        this.f33511k = -1;
    }

    @Override // be0.InterfaceC6428a
    /* renamed from: c */
    public int mo27950c() {
        return this.f33511k;
    }

    @Override // be0.InterfaceC6428a
    public void clear() {
        this.f33512l = null;
        byte[] bArr = this.f33509i;
        if (bArr != null) {
            this.f33503c.mo27960e(bArr);
        }
        int[] iArr = this.f33510j;
        if (iArr != null) {
            this.f33503c.mo27961f(iArr);
        }
        Bitmap bitmap = this.f33513m;
        if (bitmap != null) {
            this.f33503c.mo27958c(bitmap);
        }
        this.f33513m = null;
        this.f33504d = null;
        this.f33519s = null;
        byte[] bArr2 = this.f33505e;
        if (bArr2 != null) {
            this.f33503c.mo27960e(bArr2);
        }
    }

    @Override // be0.InterfaceC6428a
    /* renamed from: d */
    public int mo27951d() {
        return this.f33504d.limit() + this.f33509i.length + (this.f33510j.length * 4);
    }

    @Override // be0.InterfaceC6428a
    /* renamed from: e */
    public synchronized Bitmap mo27952e() {
        try {
            if (this.f33512l.f33485c <= 0 || this.f33511k < 0) {
                String str = f33500u;
                if (Log.isLoggable(str, 3)) {
                    Log.d(str, "Unable to decode frame, frameCount=" + this.f33512l.f33485c + ", framePointer=" + this.f33511k);
                }
                this.f33515o = 1;
            }
            int i14 = this.f33515o;
            if (i14 != 1 && i14 != 2) {
                this.f33515o = 0;
                if (this.f33505e == null) {
                    this.f33505e = this.f33503c.mo27956a(SuggestionResultType.REGION);
                }
                C6429b c6429b = this.f33512l.f33487e.get(this.f33511k);
                int i15 = this.f33511k - 1;
                C6429b c6429b2 = i15 >= 0 ? this.f33512l.f33487e.get(i15) : null;
                int[] iArr = c6429b.f33482k;
                if (iArr == null) {
                    iArr = this.f33512l.f33483a;
                }
                this.f33501a = iArr;
                if (iArr == null) {
                    String str2 = f33500u;
                    if (Log.isLoggable(str2, 3)) {
                        Log.d(str2, "No valid color table found for frame #" + this.f33511k);
                    }
                    this.f33515o = 1;
                    return null;
                }
                if (c6429b.f33477f) {
                    System.arraycopy(iArr, 0, this.f33502b, 0, iArr.length);
                    int[] iArr2 = this.f33502b;
                    this.f33501a = iArr2;
                    iArr2[c6429b.f33479h] = 0;
                    if (c6429b.f33478g == 2 && this.f33511k == 0) {
                        this.f33519s = Boolean.TRUE;
                    }
                }
                return m27993r(c6429b, c6429b2);
            }
            String str3 = f33500u;
            if (Log.isLoggable(str3, 3)) {
                Log.d(str3, "Unable to decode frame, status=" + this.f33515o);
            }
            return null;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // be0.InterfaceC6428a
    /* renamed from: f */
    public void mo27953f() {
        this.f33511k = (this.f33511k + 1) % this.f33512l.f33485c;
    }

    @Override // be0.InterfaceC6428a
    /* renamed from: g */
    public int mo27954g() {
        return this.f33512l.f33485c;
    }

    @Override // be0.InterfaceC6428a
    @NonNull
    public ByteBuffer getData() {
        return this.f33504d;
    }

    @Override // be0.InterfaceC6428a
    /* renamed from: h */
    public int mo27955h() {
        int i14;
        if (this.f33512l.f33485c <= 0 || (i14 = this.f33511k) < 0) {
            return 0;
        }
        return m27988m(i14);
    }

    /* renamed from: i */
    public final int m27984i(int i14, int i15, int i16) {
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i24 = 0;
        int i25 = 0;
        for (int i26 = i14; i26 < this.f33516p + i14; i26++) {
            byte[] bArr = this.f33509i;
            if (i26 >= bArr.length || i26 >= i15) {
                break;
            }
            int i27 = this.f33501a[bArr[i26] & 255];
            if (i27 != 0) {
                i17 += (i27 >> 24) & SuggestionResultType.REGION;
                i18 += (i27 >> 16) & SuggestionResultType.REGION;
                i19 += (i27 >> 8) & SuggestionResultType.REGION;
                i24 += i27 & SuggestionResultType.REGION;
                i25++;
            }
        }
        int i28 = i14 + i16;
        for (int i29 = i28; i29 < this.f33516p + i28; i29++) {
            byte[] bArr2 = this.f33509i;
            if (i29 >= bArr2.length || i29 >= i15) {
                break;
            }
            int i34 = this.f33501a[bArr2[i29] & 255];
            if (i34 != 0) {
                i17 += (i34 >> 24) & SuggestionResultType.REGION;
                i18 += (i34 >> 16) & SuggestionResultType.REGION;
                i19 += (i34 >> 8) & SuggestionResultType.REGION;
                i24 += i34 & SuggestionResultType.REGION;
                i25++;
            }
        }
        if (i25 == 0) {
            return 0;
        }
        return ((i17 / i25) << 24) | ((i18 / i25) << 16) | ((i19 / i25) << 8) | (i24 / i25);
    }

    /* renamed from: j */
    public final void m27985j(C6429b c6429b) {
        int i14;
        int i15;
        int i16;
        int i17;
        int[] iArr = this.f33510j;
        int i18 = c6429b.f33475d;
        int i19 = this.f33516p;
        int i24 = i18 / i19;
        int i25 = c6429b.f33473b / i19;
        int i26 = c6429b.f33474c / i19;
        int i27 = c6429b.f33472a / i19;
        boolean z14 = this.f33511k == 0;
        int i28 = this.f33518r;
        int i29 = this.f33517q;
        byte[] bArr = this.f33509i;
        int[] iArr2 = this.f33501a;
        Boolean bool = this.f33519s;
        int i34 = 8;
        int i35 = 0;
        int i36 = 0;
        int i37 = 1;
        while (i36 < i24) {
            int[] iArr3 = iArr;
            if (c6429b.f33476e) {
                if (i35 >= i24) {
                    int i38 = i37 + 1;
                    i14 = i24;
                    if (i38 == 2) {
                        i37 = i38;
                        i35 = 4;
                    } else if (i38 == 3) {
                        i37 = i38;
                        i34 = 4;
                        i35 = 2;
                    } else if (i38 != 4) {
                        i37 = i38;
                    } else {
                        i37 = i38;
                        i35 = 1;
                        i34 = 2;
                    }
                } else {
                    i14 = i24;
                }
                i15 = i35 + i34;
            } else {
                i14 = i24;
                i15 = i35;
                i35 = i36;
            }
            int i39 = i35 + i25;
            boolean z15 = i19 == 1;
            if (i39 < i29) {
                int i44 = i39 * i28;
                int i45 = i44 + i27;
                int i46 = i45 + i26;
                int i47 = i44 + i28;
                if (i47 < i46) {
                    i46 = i47;
                }
                i16 = i15;
                int i48 = i36 * i19 * c6429b.f33474c;
                if (z15) {
                    int i49 = i45;
                    while (i49 < i46) {
                        int i54 = i49;
                        int i55 = iArr2[bArr[i48] & 255];
                        if (i55 != 0) {
                            iArr3[i54] = i55;
                        } else if (z14 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i48 += i19;
                        i49 = i54 + 1;
                    }
                } else {
                    int i56 = ((i46 - i45) * i19) + i48;
                    i17 = i19;
                    int i57 = i45;
                    while (i57 < i46) {
                        int i58 = i46;
                        int iM27984i = m27984i(i48, i56, c6429b.f33474c);
                        if (iM27984i != 0) {
                            iArr3[i57] = iM27984i;
                        } else if (z14 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i48 += i17;
                        i57++;
                        i46 = i58;
                    }
                    i36++;
                    i19 = i17;
                    iArr = iArr3;
                    i24 = i14;
                    i35 = i16;
                }
            } else {
                i16 = i15;
            }
            i17 = i19;
            i36++;
            i19 = i17;
            iArr = iArr3;
            i24 = i14;
            i35 = i16;
        }
        if (this.f33519s == null) {
            this.f33519s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    /* renamed from: k */
    public final void m27986k(C6429b c6429b) {
        C6429b c6429b2 = c6429b;
        int[] iArr = this.f33510j;
        int i14 = c6429b2.f33475d;
        int i15 = c6429b2.f33473b;
        int i16 = c6429b2.f33474c;
        int i17 = c6429b2.f33472a;
        boolean z14 = this.f33511k == 0;
        int i18 = this.f33518r;
        byte[] bArr = this.f33509i;
        int[] iArr2 = this.f33501a;
        int i19 = 0;
        byte b14 = -1;
        while (i19 < i14) {
            int i24 = (i19 + i15) * i18;
            int i25 = i24 + i17;
            int i26 = i25 + i16;
            int i27 = i24 + i18;
            if (i27 < i26) {
                i26 = i27;
            }
            int i28 = c6429b2.f33474c * i19;
            int i29 = i25;
            while (i29 < i26) {
                byte b15 = bArr[i28];
                int[] iArr3 = iArr;
                int i34 = b15 & 255;
                if (i34 != b14) {
                    int i35 = iArr2[i34];
                    if (i35 != 0) {
                        iArr3[i29] = i35;
                    } else {
                        b14 = b15;
                    }
                }
                i28++;
                i29++;
                iArr = iArr3;
            }
            i19++;
            c6429b2 = c6429b;
        }
        Boolean bool = this.f33519s;
        this.f33519s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f33519s == null && z14 && b14 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* renamed from: l */
    public final void m27987l(C6429b c6429b) {
        int i14;
        int i15;
        byte[] bArr;
        short s14;
        C6432e c6432e = this;
        if (c6429b != null) {
            c6432e.f33504d.position(c6429b.f33481j);
        }
        if (c6429b == null) {
            C6430c c6430c = c6432e.f33512l;
            i14 = c6430c.f33488f;
            i15 = c6430c.f33489g;
        } else {
            i14 = c6429b.f33474c;
            i15 = c6429b.f33475d;
        }
        int i16 = i14 * i15;
        byte[] bArr2 = c6432e.f33509i;
        if (bArr2 == null || bArr2.length < i16) {
            c6432e.f33509i = c6432e.f33503c.mo27956a(i16);
        }
        byte[] bArr3 = c6432e.f33509i;
        if (c6432e.f33506f == null) {
            c6432e.f33506f = new short[4096];
        }
        short[] sArr = c6432e.f33506f;
        if (c6432e.f33507g == null) {
            c6432e.f33507g = new byte[4096];
        }
        byte[] bArr4 = c6432e.f33507g;
        if (c6432e.f33508h == null) {
            c6432e.f33508h = new byte[4097];
        }
        byte[] bArr5 = c6432e.f33508h;
        int iM27991p = c6432e.m27991p();
        int i17 = 1 << iM27991p;
        int i18 = i17 + 1;
        int i19 = i17 + 2;
        int i24 = iM27991p + 1;
        int i25 = (1 << i24) - 1;
        byte b14 = 0;
        for (int i26 = 0; i26 < i17; i26++) {
            sArr[i26] = 0;
            bArr4[i26] = (byte) i26;
        }
        byte[] bArr6 = c6432e.f33505e;
        int i27 = i24;
        int i28 = i19;
        int i29 = i25;
        int i34 = 0;
        int iM27990o = 0;
        int i35 = 0;
        int i36 = 0;
        int i37 = 0;
        int i38 = 0;
        int i39 = 0;
        int i44 = 0;
        int i45 = -1;
        while (true) {
            if (i34 >= i16) {
                break;
            }
            if (iM27990o == 0) {
                iM27990o = c6432e.m27990o();
                if (iM27990o <= 0) {
                    c6432e.f33515o = 3;
                    break;
                }
                i35 = b14;
            }
            i37 += (bArr6[i35] & 255) << i36;
            i35++;
            iM27990o--;
            int i46 = i36 + 8;
            int i47 = i28;
            int i48 = i45;
            int i49 = i27;
            short[] sArr2 = sArr;
            int i54 = i44;
            while (true) {
                bArr = bArr4;
                if (i46 < i49) {
                    i28 = i47;
                    i44 = i54;
                    break;
                }
                int i55 = i37 & i29;
                i37 >>= i49;
                i46 -= i49;
                if (i55 == i17) {
                    i49 = i24;
                    i47 = i19;
                    i29 = i25;
                    bArr4 = bArr;
                    i48 = -1;
                } else {
                    if (i55 == i18) {
                        i44 = i54;
                        i28 = i47;
                        break;
                    }
                    byte[] bArr7 = bArr5;
                    if (i48 == -1) {
                        bArr3[i38] = bArr[i55];
                        i38++;
                        i34++;
                        i48 = i55;
                        i54 = i48;
                        bArr4 = bArr;
                        bArr5 = bArr7;
                    } else {
                        if (i55 >= i47) {
                            bArr7[i39] = (byte) i54;
                            i39++;
                            s14 = i48;
                        } else {
                            s14 = i55;
                        }
                        while (s14 >= i17) {
                            bArr7[i39] = bArr[s14];
                            i39++;
                            s14 = sArr2[s14];
                        }
                        int i56 = bArr[s14] & 255;
                        byte b15 = (byte) i56;
                        bArr3[i38] = b15;
                        while (true) {
                            i38++;
                            i34++;
                            if (i39 <= 0) {
                                break;
                            }
                            i39--;
                            bArr3[i38] = bArr7[i39];
                        }
                        if (i47 < 4096) {
                            sArr2[i47] = (short) i48;
                            bArr[i47] = b15;
                            i47++;
                            if ((i47 & i29) == 0 && i47 < 4096) {
                                i49++;
                                i29 += i47;
                            }
                        }
                        i48 = i55;
                        bArr4 = bArr;
                        bArr5 = bArr7;
                        i54 = i56;
                    }
                }
            }
            i36 = i46;
            sArr = sArr2;
            bArr4 = bArr;
            b14 = 0;
            i45 = i48;
            i27 = i49;
            c6432e = this;
        }
        Arrays.fill(bArr3, i38, i16, b14);
    }

    /* renamed from: m */
    public int m27988m(int i14) {
        if (i14 < 0) {
            return -1;
        }
        C6430c c6430c = this.f33512l;
        if (i14 < c6430c.f33485c) {
            return c6430c.f33487e.get(i14).f33480i;
        }
        return -1;
    }

    /* renamed from: n */
    public final Bitmap m27989n() {
        Boolean bool = this.f33519s;
        Bitmap bitmapMo27957b = this.f33503c.mo27957b(this.f33518r, this.f33517q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f33520t);
        bitmapMo27957b.setHasAlpha(true);
        return bitmapMo27957b;
    }

    /* renamed from: o */
    public final int m27990o() {
        int iM27991p = m27991p();
        if (iM27991p <= 0) {
            return iM27991p;
        }
        ByteBuffer byteBuffer = this.f33504d;
        byteBuffer.get(this.f33505e, 0, Math.min(iM27991p, byteBuffer.remaining()));
        return iM27991p;
    }

    /* renamed from: p */
    public final int m27991p() {
        return this.f33504d.get() & 255;
    }

    /* renamed from: q */
    public synchronized void m27992q(@NonNull C6430c c6430c, @NonNull ByteBuffer byteBuffer, int i14) {
        try {
            if (i14 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i14);
            }
            int iHighestOneBit = Integer.highestOneBit(i14);
            this.f33515o = 0;
            this.f33512l = c6430c;
            this.f33511k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f33504d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f33504d.order(ByteOrder.LITTLE_ENDIAN);
            this.f33514n = false;
            Iterator<C6429b> it = c6430c.f33487e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().f33478g == 3) {
                    this.f33514n = true;
                    break;
                }
            }
            this.f33516p = iHighestOneBit;
            int i15 = c6430c.f33488f;
            this.f33518r = i15 / iHighestOneBit;
            int i16 = c6430c.f33489g;
            this.f33517q = i16 / iHighestOneBit;
            this.f33509i = this.f33503c.mo27956a(i15 * i16);
            this.f33510j = this.f33503c.mo27959d(this.f33518r * this.f33517q);
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: r */
    public final Bitmap m27993r(C6429b c6429b, C6429b c6429b2) {
        int i14;
        int i15;
        Bitmap bitmap;
        int[] iArr = this.f33510j;
        int i16 = 0;
        if (c6429b2 == null) {
            Bitmap bitmap2 = this.f33513m;
            if (bitmap2 != null) {
                this.f33503c.mo27958c(bitmap2);
            }
            this.f33513m = null;
            Arrays.fill(iArr, 0);
        }
        if (c6429b2 != null && c6429b2.f33478g == 3 && this.f33513m == null) {
            Arrays.fill(iArr, 0);
        }
        if (c6429b2 != null && (i15 = c6429b2.f33478g) > 0) {
            if (i15 == 2) {
                if (!c6429b.f33477f) {
                    C6430c c6430c = this.f33512l;
                    int i17 = c6430c.f33494l;
                    if (c6429b.f33482k == null || c6430c.f33492j != c6429b.f33479h) {
                        i16 = i17;
                    }
                }
                int i18 = c6429b2.f33475d;
                int i19 = this.f33516p;
                int i24 = i18 / i19;
                int i25 = c6429b2.f33473b / i19;
                int i26 = c6429b2.f33474c / i19;
                int i27 = c6429b2.f33472a / i19;
                int i28 = this.f33518r;
                int i29 = (i25 * i28) + i27;
                int i34 = (i24 * i28) + i29;
                while (i29 < i34) {
                    int i35 = i29 + i26;
                    for (int i36 = i29; i36 < i35; i36++) {
                        iArr[i36] = i16;
                    }
                    i29 += this.f33518r;
                }
            } else if (i15 == 3 && (bitmap = this.f33513m) != null) {
                int i37 = this.f33518r;
                bitmap.getPixels(iArr, 0, i37, 0, 0, i37, this.f33517q);
            }
        }
        m27987l(c6429b);
        if (c6429b.f33476e || this.f33516p != 1) {
            m27985j(c6429b);
        } else {
            m27986k(c6429b);
        }
        if (this.f33514n && ((i14 = c6429b.f33478g) == 0 || i14 == 1)) {
            if (this.f33513m == null) {
                this.f33513m = m27989n();
            }
            Bitmap bitmap3 = this.f33513m;
            int i38 = this.f33518r;
            bitmap3.setPixels(iArr, 0, i38, 0, 0, i38, this.f33517q);
        }
        Bitmap bitmapM27989n = m27989n();
        int i39 = this.f33518r;
        bitmapM27989n.setPixels(iArr, 0, i39, 0, 0, i39, this.f33517q);
        return bitmapM27989n;
    }

    public C6432e(@NonNull InterfaceC6428a.a aVar) {
        this.f33502b = new int[256];
        this.f33520t = Bitmap.Config.ARGB_8888;
        this.f33503c = aVar;
        this.f33512l = new C6430c();
    }
}
