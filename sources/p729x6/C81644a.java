package p729x6;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import androidx.media3.common.util.InterfaceC4190h;
import com.expedia.account.presenter.Presenter;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.webview.WebViewConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.List;
import nm3.AbstractC55507l0;
import org.msgpack.core.MessagePack;
import p261g5.C28880a;
import p664v6.C77296e;
import p664v6.InterfaceC77309r;

/* compiled from: DvbParser.java */
/* renamed from: x6.a */
/* loaded from: classes12.dex */
public final class C81644a implements InterfaceC77309r {

    /* renamed from: h */
    public static final byte[] f337506h = {0, 7, 8, 15};

    /* renamed from: i */
    public static final byte[] f337507i = {0, 119, -120, -1};

    /* renamed from: j */
    public static final byte[] f337508j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, MessagePack.Code.UINT8, MessagePack.Code.ARRAY32, -18, -1};

    /* renamed from: a */
    public final Paint f337509a;

    /* renamed from: b */
    public final Paint f337510b;

    /* renamed from: c */
    public final Canvas f337511c;

    /* renamed from: d */
    public final b f337512d;

    /* renamed from: e */
    public final a f337513e;

    /* renamed from: f */
    public final h f337514f;

    /* renamed from: g */
    public Bitmap f337515g;

    /* compiled from: DvbParser.java */
    /* renamed from: x6.a$a */
    public static final class a {

        /* renamed from: a */
        public final int f337516a;

        /* renamed from: b */
        public final int[] f337517b;

        /* renamed from: c */
        public final int[] f337518c;

        /* renamed from: d */
        public final int[] f337519d;

        public a(int i14, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f337516a = i14;
            this.f337517b = iArr;
            this.f337518c = iArr2;
            this.f337519d = iArr3;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: x6.a$b */
    public static final class b {

        /* renamed from: a */
        public final int f337520a;

        /* renamed from: b */
        public final int f337521b;

        /* renamed from: c */
        public final int f337522c;

        /* renamed from: d */
        public final int f337523d;

        /* renamed from: e */
        public final int f337524e;

        /* renamed from: f */
        public final int f337525f;

        public b(int i14, int i15, int i16, int i17, int i18, int i19) {
            this.f337520a = i14;
            this.f337521b = i15;
            this.f337522c = i16;
            this.f337523d = i17;
            this.f337524e = i18;
            this.f337525f = i19;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: x6.a$c */
    public static final class c {

        /* renamed from: a */
        public final int f337526a;

        /* renamed from: b */
        public final boolean f337527b;

        /* renamed from: c */
        public final byte[] f337528c;

        /* renamed from: d */
        public final byte[] f337529d;

        public c(int i14, boolean z14, byte[] bArr, byte[] bArr2) {
            this.f337526a = i14;
            this.f337527b = z14;
            this.f337528c = bArr;
            this.f337529d = bArr2;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: x6.a$d */
    public static final class d {

        /* renamed from: a */
        public final int f337530a;

        /* renamed from: b */
        public final int f337531b;

        /* renamed from: c */
        public final int f337532c;

        /* renamed from: d */
        public final SparseArray<e> f337533d;

        public d(int i14, int i15, int i16, SparseArray<e> sparseArray) {
            this.f337530a = i14;
            this.f337531b = i15;
            this.f337532c = i16;
            this.f337533d = sparseArray;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: x6.a$e */
    public static final class e {

        /* renamed from: a */
        public final int f337534a;

        /* renamed from: b */
        public final int f337535b;

        public e(int i14, int i15) {
            this.f337534a = i14;
            this.f337535b = i15;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: x6.a$f */
    public static final class f {

        /* renamed from: a */
        public final int f337536a;

        /* renamed from: b */
        public final boolean f337537b;

        /* renamed from: c */
        public final int f337538c;

        /* renamed from: d */
        public final int f337539d;

        /* renamed from: e */
        public final int f337540e;

        /* renamed from: f */
        public final int f337541f;

        /* renamed from: g */
        public final int f337542g;

        /* renamed from: h */
        public final int f337543h;

        /* renamed from: i */
        public final int f337544i;

        /* renamed from: j */
        public final int f337545j;

        /* renamed from: k */
        public final SparseArray<g> f337546k;

        public f(int i14, boolean z14, int i15, int i16, int i17, int i18, int i19, int i24, int i25, int i26, SparseArray<g> sparseArray) {
            this.f337536a = i14;
            this.f337537b = z14;
            this.f337538c = i15;
            this.f337539d = i16;
            this.f337540e = i17;
            this.f337541f = i18;
            this.f337542g = i19;
            this.f337543h = i24;
            this.f337544i = i25;
            this.f337545j = i26;
            this.f337546k = sparseArray;
        }

        /* renamed from: a */
        public void m258543a(f fVar) {
            SparseArray<g> sparseArray = fVar.f337546k;
            for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                this.f337546k.put(sparseArray.keyAt(i14), sparseArray.valueAt(i14));
            }
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: x6.a$g */
    public static final class g {

        /* renamed from: a */
        public final int f337547a;

        /* renamed from: b */
        public final int f337548b;

        /* renamed from: c */
        public final int f337549c;

        /* renamed from: d */
        public final int f337550d;

        /* renamed from: e */
        public final int f337551e;

        /* renamed from: f */
        public final int f337552f;

        public g(int i14, int i15, int i16, int i17, int i18, int i19) {
            this.f337547a = i14;
            this.f337548b = i15;
            this.f337549c = i16;
            this.f337550d = i17;
            this.f337551e = i18;
            this.f337552f = i19;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: x6.a$h */
    public static final class h {

        /* renamed from: a */
        public final int f337553a;

        /* renamed from: b */
        public final int f337554b;

        /* renamed from: c */
        public final SparseArray<f> f337555c = new SparseArray<>();

        /* renamed from: d */
        public final SparseArray<a> f337556d = new SparseArray<>();

        /* renamed from: e */
        public final SparseArray<c> f337557e = new SparseArray<>();

        /* renamed from: f */
        public final SparseArray<a> f337558f = new SparseArray<>();

        /* renamed from: g */
        public final SparseArray<c> f337559g = new SparseArray<>();

        /* renamed from: h */
        public b f337560h;

        /* renamed from: i */
        public d f337561i;

        public h(int i14, int i15) {
            this.f337553a = i14;
            this.f337554b = i15;
        }

        /* renamed from: a */
        public void m258544a() {
            this.f337555c.clear();
            this.f337556d.clear();
            this.f337557e.clear();
            this.f337558f.clear();
            this.f337559g.clear();
            this.f337560h = null;
            this.f337561i = null;
        }
    }

    public C81644a(List<byte[]> list) {
        C4212y c4212y = new C4212y(list.get(0));
        int iM19394N = c4212y.m19394N();
        int iM19394N2 = c4212y.m19394N();
        Paint paint = new Paint();
        this.f337509a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f337510b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f337511c = new Canvas();
        this.f337512d = new b(719, 575, 0, 719, 0, 575);
        this.f337513e = new a(0, m258527f(), m258528g(), m258529h());
        this.f337514f = new h(iM19394N, iM19394N2);
    }

    /* renamed from: e */
    public static byte[] m258526e(int i14, int i15, C4211x c4211x) {
        byte[] bArr = new byte[i14];
        for (int i16 = 0; i16 < i14; i16++) {
            bArr[i16] = (byte) c4211x.m19369h(i15);
        }
        return bArr;
    }

    /* renamed from: f */
    public static int[] m258527f() {
        return new int[]{0, -1, DefaultPolylineConfiguration.color, -8421505};
    }

    /* renamed from: g */
    public static int[] m258528g() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i14 = 1; i14 < 16; i14++) {
            if (i14 < 8) {
                iArr[i14] = m258530i(SuggestionResultType.REGION, (i14 & 1) != 0 ? 255 : 0, (i14 & 2) != 0 ? 255 : 0, (i14 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i14] = m258530i(SuggestionResultType.REGION, (i14 & 1) != 0 ? 127 : 0, (i14 & 2) != 0 ? 127 : 0, (i14 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    /* renamed from: h */
    public static int[] m258529h() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i14 = 0; i14 < 256; i14++) {
            int i15 = SuggestionResultType.REGION;
            if (i14 < 8) {
                int i16 = (i14 & 1) != 0 ? 255 : 0;
                int i17 = (i14 & 2) != 0 ? 255 : 0;
                if ((i14 & 4) == 0) {
                    i15 = 0;
                }
                iArr[i14] = m258530i(63, i16, i17, i15);
            } else {
                int i18 = i14 & ModuleDescriptor.MODULE_VERSION;
                if (i18 == 0) {
                    iArr[i14] = m258530i(SuggestionResultType.REGION, ((i14 & 1) != 0 ? 85 : 0) + ((i14 & 16) != 0 ? 170 : 0), ((i14 & 2) != 0 ? 85 : 0) + ((i14 & 32) != 0 ? 170 : 0), ((i14 & 4) == 0 ? 0 : 85) + ((i14 & 64) == 0 ? 0 : 170));
                } else if (i18 == 8) {
                    iArr[i14] = m258530i(127, ((i14 & 1) != 0 ? 85 : 0) + ((i14 & 16) != 0 ? 170 : 0), ((i14 & 2) != 0 ? 85 : 0) + ((i14 & 32) != 0 ? 170 : 0), ((i14 & 4) == 0 ? 0 : 85) + ((i14 & 64) == 0 ? 0 : 170));
                } else if (i18 == 128) {
                    iArr[i14] = m258530i(SuggestionResultType.REGION, ((i14 & 1) != 0 ? 43 : 0) + 127 + ((i14 & 16) != 0 ? 85 : 0), ((i14 & 2) != 0 ? 43 : 0) + 127 + ((i14 & 32) != 0 ? 85 : 0), ((i14 & 4) == 0 ? 0 : 43) + 127 + ((i14 & 64) == 0 ? 0 : 85));
                } else if (i18 == 136) {
                    iArr[i14] = m258530i(SuggestionResultType.REGION, ((i14 & 1) != 0 ? 43 : 0) + ((i14 & 16) != 0 ? 85 : 0), ((i14 & 2) != 0 ? 43 : 0) + ((i14 & 32) != 0 ? 85 : 0), ((i14 & 4) == 0 ? 0 : 43) + ((i14 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* renamed from: i */
    public static int m258530i(int i14, int i15, int i16, int i17) {
        return (i14 << 24) | (i15 << 16) | (i16 << 8) | i17;
    }

    /* renamed from: j */
    public static int m258531j(C4211x c4211x, int[] iArr, byte[] bArr, int i14, int i15, Paint paint, Canvas canvas) {
        boolean z14;
        int i16;
        int iM19369h;
        int iM19369h2;
        boolean z15 = false;
        while (true) {
            int iM19369h3 = c4211x.m19369h(2);
            if (iM19369h3 != 0) {
                z14 = z15;
                i16 = 1;
            } else {
                if (c4211x.m19368g()) {
                    iM19369h = c4211x.m19369h(3) + 3;
                    iM19369h2 = c4211x.m19369h(2);
                } else {
                    if (c4211x.m19368g()) {
                        z14 = z15;
                        i16 = 1;
                    } else {
                        int iM19369h4 = c4211x.m19369h(2);
                        if (iM19369h4 == 0) {
                            z14 = true;
                        } else if (iM19369h4 == 1) {
                            z14 = z15;
                            i16 = 2;
                        } else if (iM19369h4 == 2) {
                            iM19369h = c4211x.m19369h(4) + 12;
                            iM19369h2 = c4211x.m19369h(2);
                        } else if (iM19369h4 != 3) {
                            z14 = z15;
                        } else {
                            iM19369h = c4211x.m19369h(8) + 29;
                            iM19369h2 = c4211x.m19369h(2);
                        }
                        iM19369h3 = 0;
                        i16 = 0;
                    }
                    iM19369h3 = 0;
                }
                z14 = z15;
                i16 = iM19369h;
                iM19369h3 = iM19369h2;
            }
            if (i16 != 0 && paint != null) {
                if (bArr != null) {
                    iM19369h3 = bArr[iM19369h3];
                }
                paint.setColor(iArr[iM19369h3]);
                canvas.drawRect(i14, i15, i14 + i16, 1 + i15, paint);
            }
            i14 += i16;
            if (z14) {
                return i14;
            }
            z15 = z14;
        }
    }

    /* renamed from: k */
    public static int m258532k(C4211x c4211x, int[] iArr, byte[] bArr, int i14, int i15, Paint paint, Canvas canvas) {
        boolean z14;
        int i16;
        int iM19369h;
        int iM19369h2;
        boolean z15 = false;
        while (true) {
            int iM19369h3 = c4211x.m19369h(4);
            if (iM19369h3 != 0) {
                z14 = z15;
                i16 = 1;
            } else if (c4211x.m19368g()) {
                if (c4211x.m19368g()) {
                    int iM19369h4 = c4211x.m19369h(2);
                    if (iM19369h4 == 0) {
                        z14 = z15;
                        i16 = 1;
                        iM19369h3 = 0;
                    } else if (iM19369h4 == 1) {
                        iM19369h3 = 0;
                        i16 = 2;
                        z14 = z15;
                    } else if (iM19369h4 == 2) {
                        iM19369h = c4211x.m19369h(4) + 9;
                        iM19369h2 = c4211x.m19369h(4);
                    } else if (iM19369h4 != 3) {
                        z14 = z15;
                        iM19369h3 = 0;
                        i16 = 0;
                    } else {
                        iM19369h = c4211x.m19369h(8) + 25;
                        iM19369h2 = c4211x.m19369h(4);
                    }
                } else {
                    iM19369h = c4211x.m19369h(2) + 4;
                    iM19369h2 = c4211x.m19369h(4);
                }
                z14 = z15;
                i16 = iM19369h;
                iM19369h3 = iM19369h2;
            } else {
                int iM19369h5 = c4211x.m19369h(3);
                if (iM19369h5 != 0) {
                    z14 = z15;
                    i16 = iM19369h5 + 2;
                    iM19369h3 = 0;
                } else {
                    z14 = true;
                    iM19369h3 = 0;
                    i16 = 0;
                }
            }
            if (i16 != 0 && paint != null) {
                if (bArr != null) {
                    iM19369h3 = bArr[iM19369h3];
                }
                paint.setColor(iArr[iM19369h3]);
                canvas.drawRect(i14, i15, i14 + i16, 1 + i15, paint);
            }
            i14 += i16;
            if (z14) {
                return i14;
            }
            z15 = z14;
        }
    }

    /* renamed from: l */
    public static int m258533l(C4211x c4211x, int[] iArr, byte[] bArr, int i14, int i15, Paint paint, Canvas canvas) {
        boolean z14;
        int iM19369h;
        boolean z15 = false;
        while (true) {
            int iM19369h2 = c4211x.m19369h(8);
            if (iM19369h2 != 0) {
                z14 = z15;
                iM19369h = 1;
            } else if (c4211x.m19368g()) {
                z14 = z15;
                iM19369h = c4211x.m19369h(7);
                iM19369h2 = c4211x.m19369h(8);
            } else {
                int iM19369h3 = c4211x.m19369h(7);
                if (iM19369h3 != 0) {
                    z14 = z15;
                    iM19369h = iM19369h3;
                    iM19369h2 = 0;
                } else {
                    z14 = true;
                    iM19369h2 = 0;
                    iM19369h = 0;
                }
            }
            if (iM19369h != 0 && paint != null) {
                if (bArr != null) {
                    iM19369h2 = bArr[iM19369h2];
                }
                paint.setColor(iArr[iM19369h2]);
                canvas.drawRect(i14, i15, i14 + iM19369h, 1 + i15, paint);
            }
            i14 += iM19369h;
            if (z14) {
                return i14;
            }
            z15 = z14;
        }
    }

    /* renamed from: m */
    public static void m258534m(byte[] bArr, int[] iArr, int i14, int i15, int i16, Paint paint, Canvas canvas) {
        int[] iArr2;
        Paint paint2;
        Canvas canvas2;
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        C4211x c4211x = new C4211x(bArr);
        byte[] bArrM258526e = null;
        byte[] bArrM258526e2 = null;
        int iM258531j = i15;
        int i17 = i16;
        byte[] bArrM258526e3 = null;
        while (c4211x.m19363b() != 0) {
            int iM19369h = c4211x.m19369h(8);
            if (iM19369h != 240) {
                switch (iM19369h) {
                    case 16:
                        iArr2 = iArr;
                        Paint paint3 = paint;
                        canvas2 = canvas;
                        if (i14 != 3) {
                            if (i14 != 2) {
                                bArr2 = null;
                                paint2 = paint3;
                                iM258531j = m258531j(c4211x, iArr2, bArr2, iM258531j, i17, paint2, canvas2);
                                c4211x.m19364c();
                                break;
                            } else {
                                bArr3 = bArrM258526e2 == null ? f337506h : bArrM258526e2;
                            }
                        } else {
                            bArr3 = bArrM258526e3 == null ? f337507i : bArrM258526e3;
                        }
                        paint2 = paint3;
                        bArr2 = bArr3;
                        iM258531j = m258531j(c4211x, iArr2, bArr2, iM258531j, i17, paint2, canvas2);
                        c4211x.m19364c();
                    case 17:
                        iArr2 = iArr;
                        Paint paint4 = paint;
                        canvas2 = canvas;
                        if (i14 == 3) {
                            bArr4 = bArrM258526e == null ? f337508j : bArrM258526e;
                        } else {
                            bArr4 = null;
                        }
                        paint2 = paint4;
                        iM258531j = m258532k(c4211x, iArr2, bArr4, iM258531j, i17, paint2, canvas2);
                        c4211x.m19364c();
                        break;
                    case 18:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        iM258531j = m258533l(c4211x, iArr2, null, iM258531j, i17, paint2, canvas2);
                        break;
                    default:
                        switch (iM19369h) {
                            case 32:
                                bArrM258526e2 = m258526e(4, 4, c4211x);
                                break;
                            case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                                bArrM258526e3 = m258526e(4, 8, c4211x);
                                break;
                            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                                bArrM258526e = m258526e(16, 8, c4211x);
                                break;
                        }
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        break;
                }
            } else {
                iArr2 = iArr;
                paint2 = paint;
                canvas2 = canvas;
                i17 += 2;
                iM258531j = i15;
            }
            iArr = iArr2;
            paint = paint2;
            canvas = canvas2;
        }
    }

    /* renamed from: n */
    public static void m258535n(c cVar, a aVar, int i14, int i15, int i16, Paint paint, Canvas canvas) {
        int[] iArr = i14 == 3 ? aVar.f337519d : i14 == 2 ? aVar.f337518c : aVar.f337517b;
        m258534m(cVar.f337528c, iArr, i14, i15, i16, paint, canvas);
        m258534m(cVar.f337529d, iArr, i14, i15, i16 + 1, paint, canvas);
    }

    /* renamed from: p */
    public static a m258536p(C4211x c4211x, int i14) {
        int iM19369h;
        int i15;
        int iM19369h2;
        int iM19369h3;
        int iM19369h4;
        int i16 = 8;
        int iM19369h5 = c4211x.m19369h(8);
        c4211x.m19379r(8);
        int i17 = 2;
        int i18 = i14 - 2;
        int[] iArrM258527f = m258527f();
        int[] iArrM258528g = m258528g();
        int[] iArrM258529h = m258529h();
        while (i18 > 0) {
            int iM19369h6 = c4211x.m19369h(i16);
            int iM19369h7 = c4211x.m19369h(i16);
            int[] iArr = (iM19369h7 & 128) != 0 ? iArrM258527f : (iM19369h7 & 64) != 0 ? iArrM258528g : iArrM258529h;
            if ((iM19369h7 & 1) != 0) {
                iM19369h3 = c4211x.m19369h(i16);
                iM19369h4 = c4211x.m19369h(i16);
                iM19369h = c4211x.m19369h(i16);
                iM19369h2 = c4211x.m19369h(i16);
                i15 = i18 - 6;
            } else {
                int iM19369h8 = c4211x.m19369h(6) << i17;
                int iM19369h9 = c4211x.m19369h(4) << 4;
                iM19369h = c4211x.m19369h(4) << 4;
                i15 = i18 - 4;
                iM19369h2 = c4211x.m19369h(i17) << 6;
                iM19369h3 = iM19369h8;
                iM19369h4 = iM19369h9;
            }
            if (iM19369h3 == 0) {
                iM19369h2 = 255;
                iM19369h4 = 0;
                iM19369h = 0;
            }
            double d14 = iM19369h3;
            double d15 = iM19369h4 - 128;
            double d16 = iM19369h - 128;
            iArr[iM19369h6] = m258530i((byte) (255 - (iM19369h2 & SuggestionResultType.REGION)), C4197k0.m19281p((int) (d14 + (1.402d * d15)), 0, SuggestionResultType.REGION), C4197k0.m19281p((int) ((d14 - (0.34414d * d16)) - (d15 * 0.71414d)), 0, SuggestionResultType.REGION), C4197k0.m19281p((int) (d14 + (d16 * 1.772d)), 0, SuggestionResultType.REGION));
            i18 = i15;
            iM19369h5 = iM19369h5;
            i16 = 8;
            i17 = 2;
        }
        return new a(iM19369h5, iArrM258527f, iArrM258528g, iArrM258529h);
    }

    /* renamed from: q */
    public static b m258537q(C4211x c4211x) {
        int i14;
        int i15;
        int i16;
        int iM19369h;
        c4211x.m19379r(4);
        boolean zM19368g = c4211x.m19368g();
        c4211x.m19379r(3);
        int iM19369h2 = c4211x.m19369h(16);
        int iM19369h3 = c4211x.m19369h(16);
        if (zM19368g) {
            int iM19369h4 = c4211x.m19369h(16);
            int iM19369h5 = c4211x.m19369h(16);
            int iM19369h6 = c4211x.m19369h(16);
            iM19369h = c4211x.m19369h(16);
            i16 = iM19369h5;
            i15 = iM19369h6;
            i14 = iM19369h4;
        } else {
            i14 = 0;
            i15 = 0;
            i16 = iM19369h2;
            iM19369h = iM19369h3;
        }
        return new b(iM19369h2, iM19369h3, i14, i16, i15, iM19369h);
    }

    /* renamed from: r */
    public static c m258538r(C4211x c4211x) {
        byte[] bArr;
        int iM19369h = c4211x.m19369h(16);
        c4211x.m19379r(4);
        int iM19369h2 = c4211x.m19369h(2);
        boolean zM19368g = c4211x.m19368g();
        c4211x.m19379r(1);
        byte[] bArr2 = C4197k0.f23025f;
        if (iM19369h2 != 1) {
            if (iM19369h2 == 0) {
                int iM19369h3 = c4211x.m19369h(16);
                int iM19369h4 = c4211x.m19369h(16);
                if (iM19369h3 > 0) {
                    bArr2 = new byte[iM19369h3];
                    c4211x.m19372k(bArr2, 0, iM19369h3);
                }
                if (iM19369h4 > 0) {
                    bArr = new byte[iM19369h4];
                    c4211x.m19372k(bArr, 0, iM19369h4);
                }
            }
            return new c(iM19369h, zM19368g, bArr2, bArr);
        }
        c4211x.m19379r(c4211x.m19369h(8) * 16);
        bArr = bArr2;
        return new c(iM19369h, zM19368g, bArr2, bArr);
    }

    /* renamed from: s */
    public static d m258539s(C4211x c4211x, int i14) {
        int iM19369h = c4211x.m19369h(8);
        int iM19369h2 = c4211x.m19369h(4);
        int iM19369h3 = c4211x.m19369h(2);
        c4211x.m19379r(2);
        int i15 = i14 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i15 > 0) {
            int iM19369h4 = c4211x.m19369h(8);
            c4211x.m19379r(8);
            i15 -= 6;
            sparseArray.put(iM19369h4, new e(c4211x.m19369h(16), c4211x.m19369h(16)));
        }
        return new d(iM19369h, iM19369h2, iM19369h3, sparseArray);
    }

    /* renamed from: t */
    public static f m258540t(C4211x c4211x, int i14) {
        int i15;
        int iM19369h;
        int iM19369h2;
        char c14;
        int iM19369h3 = c4211x.m19369h(8);
        int i16 = 4;
        c4211x.m19379r(4);
        boolean zM19368g = c4211x.m19368g();
        c4211x.m19379r(3);
        int i17 = 16;
        int iM19369h4 = c4211x.m19369h(16);
        int iM19369h5 = c4211x.m19369h(16);
        int iM19369h6 = c4211x.m19369h(3);
        int iM19369h7 = c4211x.m19369h(3);
        int i18 = 2;
        c4211x.m19379r(2);
        int iM19369h8 = c4211x.m19369h(8);
        int iM19369h9 = c4211x.m19369h(8);
        int iM19369h10 = c4211x.m19369h(4);
        int iM19369h11 = c4211x.m19369h(2);
        c4211x.m19379r(2);
        int i19 = i14 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i19 > 0) {
            int iM19369h12 = c4211x.m19369h(i17);
            int iM19369h13 = c4211x.m19369h(i18);
            int iM19369h14 = c4211x.m19369h(i18);
            int iM19369h15 = c4211x.m19369h(12);
            c4211x.m19379r(i16);
            int iM19369h16 = c4211x.m19369h(12);
            int i24 = i19 - 6;
            if (iM19369h13 != 1) {
                i15 = 2;
                if (iM19369h13 != 2) {
                    iM19369h2 = 0;
                    iM19369h = 0;
                    i19 = i24;
                    c14 = '\b';
                }
                sparseArray.put(iM19369h12, new g(iM19369h13, iM19369h14, iM19369h15, iM19369h16, iM19369h2, iM19369h));
                i17 = 16;
                i18 = i15;
                i16 = 4;
            } else {
                i15 = 2;
            }
            c14 = '\b';
            i19 -= 8;
            iM19369h2 = c4211x.m19369h(8);
            iM19369h = c4211x.m19369h(8);
            sparseArray.put(iM19369h12, new g(iM19369h13, iM19369h14, iM19369h15, iM19369h16, iM19369h2, iM19369h));
            i17 = 16;
            i18 = i15;
            i16 = 4;
        }
        return new f(iM19369h3, zM19368g, iM19369h4, iM19369h5, iM19369h6, iM19369h7, iM19369h8, iM19369h9, iM19369h10, iM19369h11, sparseArray);
    }

    /* renamed from: u */
    public static void m258541u(C4211x c4211x, h hVar) {
        f fVar;
        int iM19369h = c4211x.m19369h(8);
        int iM19369h2 = c4211x.m19369h(16);
        int iM19369h3 = c4211x.m19369h(16);
        int iM19365d = c4211x.m19365d() + iM19369h3;
        if (iM19369h3 * 8 > c4211x.m19363b()) {
            C4203p.m19342h("DvbParser", "Data field length exceeds limit");
            c4211x.m19379r(c4211x.m19363b());
            return;
        }
        switch (iM19369h) {
            case 16:
                if (iM19369h2 == hVar.f337553a) {
                    d dVar = hVar.f337561i;
                    d dVarM258539s = m258539s(c4211x, iM19369h3);
                    if (dVarM258539s.f337532c == 0) {
                        if (dVar != null && dVar.f337531b != dVarM258539s.f337531b) {
                            hVar.f337561i = dVarM258539s;
                            break;
                        }
                    } else {
                        hVar.f337561i = dVarM258539s;
                        hVar.f337555c.clear();
                        hVar.f337556d.clear();
                        hVar.f337557e.clear();
                        break;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f337561i;
                if (iM19369h2 == hVar.f337553a && dVar2 != null) {
                    f fVarM258540t = m258540t(c4211x, iM19369h3);
                    if (dVar2.f337532c == 0 && (fVar = hVar.f337555c.get(fVarM258540t.f337536a)) != null) {
                        fVarM258540t.m258543a(fVar);
                    }
                    hVar.f337555c.put(fVarM258540t.f337536a, fVarM258540t);
                    break;
                }
                break;
            case 18:
                if (iM19369h2 != hVar.f337553a) {
                    if (iM19369h2 == hVar.f337554b) {
                        a aVarM258536p = m258536p(c4211x, iM19369h3);
                        hVar.f337558f.put(aVarM258536p.f337516a, aVarM258536p);
                        break;
                    }
                } else {
                    a aVarM258536p2 = m258536p(c4211x, iM19369h3);
                    hVar.f337556d.put(aVarM258536p2.f337516a, aVarM258536p2);
                    break;
                }
                break;
            case 19:
                if (iM19369h2 != hVar.f337553a) {
                    if (iM19369h2 == hVar.f337554b) {
                        c cVarM258538r = m258538r(c4211x);
                        hVar.f337559g.put(cVarM258538r.f337526a, cVarM258538r);
                        break;
                    }
                } else {
                    c cVarM258538r2 = m258538r(c4211x);
                    hVar.f337557e.put(cVarM258538r2.f337526a, cVarM258538r2);
                    break;
                }
                break;
            case 20:
                if (iM19369h2 == hVar.f337553a) {
                    hVar.f337560h = m258537q(c4211x);
                    break;
                }
                break;
        }
        c4211x.m19380s(iM19365d - c4211x.m19365d());
    }

    @Override // p664v6.InterfaceC77309r
    /* renamed from: a */
    public void mo881a(byte[] bArr, int i14, int i15, InterfaceC77309r.b bVar, InterfaceC4190h<C77296e> interfaceC4190h) {
        C4211x c4211x = new C4211x(bArr, i15 + i14);
        c4211x.m19377p(i14);
        interfaceC4190h.accept(m258542o(c4211x));
    }

    @Override // p664v6.InterfaceC77309r
    /* renamed from: b */
    public int mo882b() {
        return 2;
    }

    /* renamed from: o */
    public final C77296e m258542o(C4211x c4211x) {
        SparseArray<e> sparseArray;
        int i14;
        while (c4211x.m19363b() >= 48 && c4211x.m19369h(8) == 15) {
            m258541u(c4211x, this.f337514f);
        }
        h hVar = this.f337514f;
        d dVar = hVar.f337561i;
        if (dVar == null) {
            return new C77296e(AbstractC55507l0.m172888A(), -9223372036854775807L, -9223372036854775807L);
        }
        b bVar = hVar.f337560h;
        if (bVar == null) {
            bVar = this.f337512d;
        }
        Bitmap bitmap = this.f337515g;
        if (bitmap == null || bVar.f337520a + 1 != bitmap.getWidth() || bVar.f337521b + 1 != this.f337515g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.f337520a + 1, bVar.f337521b + 1, Bitmap.Config.ARGB_8888);
            this.f337515g = bitmapCreateBitmap;
            this.f337511c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray2 = dVar.f337533d;
        int i15 = 0;
        while (i15 < sparseArray2.size()) {
            this.f337511c.save();
            e eVarValueAt = sparseArray2.valueAt(i15);
            f fVar = this.f337514f.f337555c.get(sparseArray2.keyAt(i15));
            int i16 = eVarValueAt.f337534a + bVar.f337522c;
            int i17 = eVarValueAt.f337535b + bVar.f337524e;
            this.f337511c.clipRect(i16, i17, Math.min(fVar.f337538c + i16, bVar.f337523d), Math.min(fVar.f337539d + i17, bVar.f337525f));
            a aVar = this.f337514f.f337556d.get(fVar.f337542g);
            if (aVar == null && (aVar = this.f337514f.f337558f.get(fVar.f337542g)) == null) {
                aVar = this.f337513e;
            }
            a aVar2 = aVar;
            SparseArray<g> sparseArray3 = fVar.f337546k;
            int i18 = 0;
            while (i18 < sparseArray3.size()) {
                int iKeyAt = sparseArray3.keyAt(i18);
                g gVarValueAt = sparseArray3.valueAt(i18);
                c cVar = this.f337514f.f337557e.get(iKeyAt);
                if (cVar == null) {
                    cVar = this.f337514f.f337559g.get(iKeyAt);
                }
                if (cVar != null) {
                    sparseArray = sparseArray2;
                    i14 = i18;
                    m258535n(cVar, aVar2, fVar.f337541f, gVarValueAt.f337549c + i16, gVarValueAt.f337550d + i17, cVar.f337527b ? null : this.f337509a, this.f337511c);
                } else {
                    sparseArray = sparseArray2;
                    i14 = i18;
                }
                i18 = i14 + 1;
                sparseArray2 = sparseArray;
            }
            SparseArray<e> sparseArray4 = sparseArray2;
            if (fVar.f337537b) {
                int i19 = fVar.f337541f;
                this.f337510b.setColor(i19 == 3 ? aVar2.f337519d[fVar.f337543h] : i19 == 2 ? aVar2.f337518c[fVar.f337544i] : aVar2.f337517b[fVar.f337545j]);
                this.f337511c.drawRect(i16, i17, fVar.f337538c + i16, fVar.f337539d + i17, this.f337510b);
            }
            arrayList.add(new C28880a.b().m86022f(Bitmap.createBitmap(this.f337515g, i16, i17, fVar.f337538c, fVar.f337539d)).m86027k(i16 / bVar.f337520a).m86028l(0).m86024h(i17 / bVar.f337521b, 0).m86025i(0).m86030n(fVar.f337538c / bVar.f337520a).m86023g(fVar.f337539d / bVar.f337521b).m86017a());
            this.f337511c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f337511c.restore();
            i15++;
            sparseArray2 = sparseArray4;
        }
        return new C77296e(arrayList, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // p664v6.InterfaceC77309r
    public void reset() {
        this.f337514f.m258544a();
    }
}
