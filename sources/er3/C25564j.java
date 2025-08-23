package er3;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.utils.Constants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: Huffman.java */
/* renamed from: er3.j */
/* loaded from: classes11.dex */
public class C25564j {

    /* renamed from: b */
    public static final int[] f92365b = {8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, 1016, 1017, 4090, 8185, 21, 248, 2042, 1018, 1019, 249, 2043, Constants.SWIPE_THRESHOLD_VELOCITY, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, 112, 113, 114, 252, 115, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, 117, 40, 41, 42, 7, 43, 118, 44, 8, 9, 45, 119, Constants.SWIPE_MIN_DISTANCE, 121, 122, 123, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};

    /* renamed from: c */
    public static final byte[] f92366c = {13, 23, 28, 28, 28, 28, 28, 28, 28, 24, 30, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 28, 6, 10, 10, 12, 13, 6, 8, 11, 10, 10, 8, 11, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, 15, 6, 12, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, 14, 6, 15, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, 15, 11, 14, 13, 28, 20, 22, 20, 20, 22, 22, 22, 23, 22, 23, 23, 23, 23, 23, 24, 23, 24, 24, 22, 23, 24, 23, 23, 23, 23, 21, 22, 23, 22, 23, 23, 24, 22, 21, 20, 22, 22, 23, 23, 21, 23, 22, 22, 24, 21, 22, 23, 23, 21, 21, 22, 21, 23, 22, 23, 23, 20, 22, 22, 22, 23, 22, 22, 23, 26, 26, 20, 19, 22, 23, 22, 25, 26, 26, 26, 27, 27, 26, 24, 25, 19, 21, 26, 27, 27, 26, 27, 24, 21, 21, 26, 26, 28, 27, 27, 27, 20, 24, 20, 21, 22, 21, 21, 23, 22, 22, 25, 25, 24, 24, 26, 23, 26, 27, 26, 26, 27, 27, 27, 27, 27, 28, 27, 27, 27, 27, 27, 26};

    /* renamed from: d */
    public static final C25564j f92367d = new C25564j();

    /* renamed from: a */
    public final a f92368a = new a();

    public C25564j() {
        m76007b();
    }

    /* renamed from: d */
    public static C25564j m76005d() {
        return f92367d;
    }

    /* renamed from: a */
    public final void m76006a(int i14, int i15, byte b14) {
        a aVar = new a(i14, b14);
        a aVar2 = this.f92368a;
        while (b14 > 8) {
            b14 = (byte) (b14 - 8);
            int i16 = (i15 >>> b14) & SuggestionResultType.REGION;
            if (aVar2.f92369a == null) {
                throw new IllegalStateException("invalid dictionary: prefix not unique");
            }
            if (aVar2.f92369a[i16] == null) {
                aVar2.f92369a[i16] = new a();
            }
            aVar2 = aVar2.f92369a[i16];
        }
        int i17 = 8 - b14;
        int i18 = (i15 << i17) & SuggestionResultType.REGION;
        int i19 = 1 << i17;
        for (int i24 = i18; i24 < i18 + i19; i24++) {
            aVar2.f92369a[i24] = aVar;
        }
    }

    /* renamed from: b */
    public final void m76007b() {
        int i14 = 0;
        while (true) {
            byte[] bArr = f92366c;
            if (i14 >= bArr.length) {
                return;
            }
            m76006a(i14, f92365b[i14], bArr[i14]);
            i14++;
        }
    }

    /* renamed from: c */
    public byte[] m76008c(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        a aVar = this.f92368a;
        int i14 = 0;
        int i15 = 0;
        for (byte b14 : bArr) {
            i14 = (i14 << 8) | (b14 & 255);
            i15 += 8;
            while (i15 >= 8) {
                aVar = aVar.f92369a[(i14 >>> (i15 - 8)) & SuggestionResultType.REGION];
                if (aVar.f92369a == null) {
                    byteArrayOutputStream.write(aVar.f92370b);
                    i15 -= aVar.f92371c;
                    aVar = this.f92368a;
                } else {
                    i15 -= 8;
                }
            }
        }
        while (i15 > 0) {
            a aVar2 = aVar.f92369a[(i14 << (8 - i15)) & SuggestionResultType.REGION];
            if (aVar2.f92369a != null || aVar2.f92371c > i15) {
                break;
            }
            byteArrayOutputStream.write(aVar2.f92370b);
            i15 -= aVar2.f92371c;
            aVar = this.f92368a;
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* compiled from: Huffman.java */
    /* renamed from: er3.j$a */
    public static final class a {

        /* renamed from: a */
        public final a[] f92369a;

        /* renamed from: b */
        public final int f92370b;

        /* renamed from: c */
        public final int f92371c;

        public a() {
            this.f92369a = new a[256];
            this.f92370b = 0;
            this.f92371c = 0;
        }

        public a(int i14, int i15) {
            this.f92369a = null;
            this.f92370b = i14;
            int i16 = i15 & 7;
            this.f92371c = i16 == 0 ? 8 : i16;
        }
    }
}
