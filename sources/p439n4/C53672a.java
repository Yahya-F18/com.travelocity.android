package p439n4;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.system.OsConstants;
import android.util.Log;
import androidx.annotation.NonNull;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.utils.Constants;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import okio.Segment;
import org.msgpack.core.MessagePack;
import p439n4.C53673b;

/* compiled from: ExifInterface.java */
/* renamed from: n4.a */
/* loaded from: classes.dex */
public class C53672a {

    /* renamed from: T */
    public static SimpleDateFormat f215014T;

    /* renamed from: U */
    public static SimpleDateFormat f215015U;

    /* renamed from: Y */
    public static final d[] f215019Y;

    /* renamed from: Z */
    public static final d[] f215020Z;

    /* renamed from: a0 */
    public static final d[] f215021a0;

    /* renamed from: b0 */
    public static final d[] f215022b0;

    /* renamed from: c0 */
    public static final d[] f215023c0;

    /* renamed from: d0 */
    public static final d f215024d0;

    /* renamed from: e0 */
    public static final d[] f215025e0;

    /* renamed from: f0 */
    public static final d[] f215026f0;

    /* renamed from: g0 */
    public static final d[] f215027g0;

    /* renamed from: h0 */
    public static final d[] f215028h0;

    /* renamed from: i0 */
    public static final d[][] f215029i0;

    /* renamed from: j0 */
    public static final d[] f215030j0;

    /* renamed from: k0 */
    public static final HashMap<Integer, d>[] f215031k0;

    /* renamed from: l0 */
    public static final HashMap<String, d>[] f215032l0;

    /* renamed from: m0 */
    public static final HashSet<String> f215033m0;

    /* renamed from: n0 */
    public static final HashMap<Integer, Integer> f215034n0;

    /* renamed from: o0 */
    public static final Charset f215035o0;

    /* renamed from: p0 */
    public static final byte[] f215036p0;

    /* renamed from: q0 */
    public static final byte[] f215037q0;

    /* renamed from: r0 */
    public static final Pattern f215038r0;

    /* renamed from: s0 */
    public static final Pattern f215039s0;

    /* renamed from: t0 */
    public static final Pattern f215040t0;

    /* renamed from: u0 */
    public static final Pattern f215042u0;

    /* renamed from: a */
    public String f215048a;

    /* renamed from: b */
    public FileDescriptor f215049b;

    /* renamed from: c */
    public AssetManager.AssetInputStream f215050c;

    /* renamed from: d */
    public int f215051d;

    /* renamed from: e */
    public boolean f215052e;

    /* renamed from: f */
    public final HashMap<String, c>[] f215053f;

    /* renamed from: g */
    public Set<Integer> f215054g;

    /* renamed from: h */
    public ByteOrder f215055h;

    /* renamed from: i */
    public boolean f215056i;

    /* renamed from: j */
    public boolean f215057j;

    /* renamed from: k */
    public boolean f215058k;

    /* renamed from: l */
    public int f215059l;

    /* renamed from: m */
    public int f215060m;

    /* renamed from: n */
    public byte[] f215061n;

    /* renamed from: o */
    public int f215062o;

    /* renamed from: p */
    public int f215063p;

    /* renamed from: q */
    public int f215064q;

    /* renamed from: r */
    public int f215065r;

    /* renamed from: s */
    public int f215066s;

    /* renamed from: t */
    public boolean f215067t;

    /* renamed from: u */
    public static final boolean f215041u = Log.isLoggable("ExifInterface", 3);

    /* renamed from: v */
    public static final List<Integer> f215043v = Arrays.asList(1, 6, 3, 8);

    /* renamed from: w */
    public static final List<Integer> f215044w = Arrays.asList(2, 7, 4, 5);

    /* renamed from: x */
    public static final int[] f215045x = {8, 8, 8};

    /* renamed from: y */
    public static final int[] f215046y = {4};

    /* renamed from: z */
    public static final int[] f215047z = {8};

    /* renamed from: A */
    public static final byte[] f214995A = {-1, MessagePack.Code.FIXEXT16, -1};

    /* renamed from: B */
    public static final byte[] f214996B = {102, 116, 121, 112};

    /* renamed from: C */
    public static final byte[] f214997C = {109, 105, 102, 49};

    /* renamed from: D */
    public static final byte[] f214998D = {104, 101, 105, 99};

    /* renamed from: E */
    public static final byte[] f214999E = {79, 76, 89, 77, 80, 0};

    /* renamed from: F */
    public static final byte[] f215000F = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: G */
    public static final byte[] f215001G = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* renamed from: H */
    public static final byte[] f215002H = {101, 88, 73, 102};

    /* renamed from: I */
    public static final byte[] f215003I = {73, 72, 68, 82};

    /* renamed from: J */
    public static final byte[] f215004J = {73, 69, 78, 68};

    /* renamed from: K */
    public static final byte[] f215005K = {82, 73, 70, 70};

    /* renamed from: L */
    public static final byte[] f215006L = {87, 69, 66, 80};

    /* renamed from: M */
    public static final byte[] f215007M = {69, 88, 73, 70};

    /* renamed from: N */
    public static final byte[] f215008N = {-99, 1, 42};

    /* renamed from: O */
    public static final byte[] f215009O = "VP8X".getBytes(Charset.defaultCharset());

    /* renamed from: P */
    public static final byte[] f215010P = "VP8L".getBytes(Charset.defaultCharset());

    /* renamed from: Q */
    public static final byte[] f215011Q = "VP8 ".getBytes(Charset.defaultCharset());

    /* renamed from: R */
    public static final byte[] f215012R = "ANIM".getBytes(Charset.defaultCharset());

    /* renamed from: S */
    public static final byte[] f215013S = "ANMF".getBytes(Charset.defaultCharset());

    /* renamed from: V */
    public static final String[] f215016V = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: W */
    public static final int[] f215017W = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: X */
    public static final byte[] f215018X = {65, 83, 67, 73, 73, 0, 0, 0};

    /* compiled from: ExifInterface.java */
    /* renamed from: n4.a$c */
    public static class c {

        /* renamed from: a */
        public final int f215076a;

        /* renamed from: b */
        public final int f215077b;

        /* renamed from: c */
        public final long f215078c;

        /* renamed from: d */
        public final byte[] f215079d;

        public c(int i14, int i15, byte[] bArr) {
            this(i14, i15, -1L, bArr);
        }

        /* renamed from: a */
        public static c m168332a(String str) {
            byte[] bytes = (str + (char) 0).getBytes(C53672a.f215035o0);
            return new c(2, bytes.length, bytes);
        }

        /* renamed from: b */
        public static c m168333b(long j14, ByteOrder byteOrder) {
            return m168334c(new long[]{j14}, byteOrder);
        }

        /* renamed from: c */
        public static c m168334c(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C53672a.f215017W[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j14 : jArr) {
                byteBufferWrap.putInt((int) j14);
            }
            return new c(4, jArr.length, byteBufferWrap.array());
        }

        /* renamed from: d */
        public static c m168335d(e eVar, ByteOrder byteOrder) {
            return m168336e(new e[]{eVar}, byteOrder);
        }

        /* renamed from: e */
        public static c m168336e(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C53672a.f215017W[5] * eVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (e eVar : eVarArr) {
                byteBufferWrap.putInt((int) eVar.f215084a);
                byteBufferWrap.putInt((int) eVar.f215085b);
            }
            return new c(5, eVarArr.length, byteBufferWrap.array());
        }

        /* renamed from: f */
        public static c m168337f(int i14, ByteOrder byteOrder) {
            return m168338g(new int[]{i14}, byteOrder);
        }

        /* renamed from: g */
        public static c m168338g(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C53672a.f215017W[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i14 : iArr) {
                byteBufferWrap.putShort((short) i14);
            }
            return new c(3, iArr.length, byteBufferWrap.array());
        }

        /* renamed from: h */
        public double m168339h(ByteOrder byteOrder) throws Throwable {
            Object objM168342k = m168342k(byteOrder);
            if (objM168342k == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objM168342k instanceof String) {
                return Double.parseDouble((String) objM168342k);
            }
            if (objM168342k instanceof long[]) {
                if (((long[]) objM168342k).length == 1) {
                    return r3[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM168342k instanceof int[]) {
                if (((int[]) objM168342k).length == 1) {
                    return r3[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM168342k instanceof double[]) {
                double[] dArr = (double[]) objM168342k;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM168342k instanceof e[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            e[] eVarArr = (e[]) objM168342k;
            if (eVarArr.length == 1) {
                return eVarArr[0].m168344a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* renamed from: i */
        public int m168340i(ByteOrder byteOrder) throws Throwable {
            Object objM168342k = m168342k(byteOrder);
            if (objM168342k == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objM168342k instanceof String) {
                return Integer.parseInt((String) objM168342k);
            }
            if (objM168342k instanceof long[]) {
                long[] jArr = (long[]) objM168342k;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM168342k instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objM168342k;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* renamed from: j */
        public String m168341j(ByteOrder byteOrder) throws Throwable {
            Object objM168342k = m168342k(byteOrder);
            if (objM168342k == null) {
                return null;
            }
            if (objM168342k instanceof String) {
                return (String) objM168342k;
            }
            StringBuilder sb4 = new StringBuilder();
            int i14 = 0;
            if (objM168342k instanceof long[]) {
                long[] jArr = (long[]) objM168342k;
                while (i14 < jArr.length) {
                    sb4.append(jArr[i14]);
                    i14++;
                    if (i14 != jArr.length) {
                        sb4.append(",");
                    }
                }
                return sb4.toString();
            }
            if (objM168342k instanceof int[]) {
                int[] iArr = (int[]) objM168342k;
                while (i14 < iArr.length) {
                    sb4.append(iArr[i14]);
                    i14++;
                    if (i14 != iArr.length) {
                        sb4.append(",");
                    }
                }
                return sb4.toString();
            }
            if (objM168342k instanceof double[]) {
                double[] dArr = (double[]) objM168342k;
                while (i14 < dArr.length) {
                    sb4.append(dArr[i14]);
                    i14++;
                    if (i14 != dArr.length) {
                        sb4.append(",");
                    }
                }
                return sb4.toString();
            }
            if (!(objM168342k instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) objM168342k;
            while (i14 < eVarArr.length) {
                sb4.append(eVarArr[i14].f215084a);
                sb4.append('/');
                sb4.append(eVarArr[i14].f215085b);
                i14++;
                if (i14 != eVarArr.length) {
                    sb4.append(",");
                }
            }
            return sb4.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 3, insn: 0x0030: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:49), block:B:18:0x0030 */
        /* JADX WARN: Removed duplicated region for block: B:113:0x014b A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r11v16, types: [int[]] */
        /* JADX WARN: Type inference failed for: r11v18, types: [long[]] */
        /* JADX WARN: Type inference failed for: r11v20, types: [n4.a$e[]] */
        /* JADX WARN: Type inference failed for: r11v22, types: [int[]] */
        /* JADX WARN: Type inference failed for: r11v24, types: [int[]] */
        /* JADX WARN: Type inference failed for: r11v26, types: [n4.a$e[]] */
        /* JADX WARN: Type inference failed for: r11v28, types: [double[]] */
        /* JADX WARN: Type inference failed for: r11v31, types: [double[]] */
        /* renamed from: k */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object m168342k(java.nio.ByteOrder r11) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 368
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p439n4.C53672a.c.m168342k(java.nio.ByteOrder):java.lang.Object");
        }

        public String toString() {
            return "(" + C53672a.f215016V[this.f215076a] + ", data length:" + this.f215079d.length + ")";
        }

        public c(int i14, int i15, long j14, byte[] bArr) {
            this.f215076a = i14;
            this.f215077b = i15;
            this.f215078c = j14;
            this.f215079d = bArr;
        }
    }

    /* compiled from: ExifInterface.java */
    /* renamed from: n4.a$e */
    public static class e {

        /* renamed from: a */
        public final long f215084a;

        /* renamed from: b */
        public final long f215085b;

        public e(long j14, long j15) {
            if (j15 == 0) {
                this.f215084a = 0L;
                this.f215085b = 1L;
            } else {
                this.f215084a = j14;
                this.f215085b = j15;
            }
        }

        /* renamed from: a */
        public double m168344a() {
            return this.f215084a / this.f215085b;
        }

        public String toString() {
            return this.f215084a + AgentHeaderCreator.AGENT_DIVIDER + this.f215085b;
        }
    }

    static {
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", SuggestionResultType.REGION, 4), new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", Constants.LX_SHOW_DEFAULT_SEARCH_RESULT_CODE, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        f215019Y = dVarArr;
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        f215020Z = dVarArr2;
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5, 10), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5, 10), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        f215021a0 = dVarArr3;
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        f215022b0 = dVarArr4;
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", SuggestionResultType.REGION, 4), new d("ThumbnailImageWidth", 256, 3, 4), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", Constants.LX_SHOW_DEFAULT_SEARCH_RESULT_CODE, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        f215023c0 = dVarArr5;
        f215024d0 = new d("StripOffsets", 273, 3);
        d[] dVarArr6 = {new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)};
        f215025e0 = dVarArr6;
        d[] dVarArr7 = {new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)};
        f215026f0 = dVarArr7;
        d[] dVarArr8 = {new d("AspectFrame", 4371, 3)};
        f215027g0 = dVarArr8;
        d[] dVarArr9 = {new d("ColorSpace", 55, 3)};
        f215028h0 = dVarArr9;
        d[][] dVarArr10 = {dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, dVarArr6, dVarArr7, dVarArr8, dVarArr9};
        f215029i0 = dVarArr10;
        f215030j0 = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        f215031k0 = new HashMap[dVarArr10.length];
        f215032l0 = new HashMap[dVarArr10.length];
        f215033m0 = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f215034n0 = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        f215035o0 = charsetForName;
        f215036p0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f215037q0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        f215014T = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        f215015U = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i14 = 0;
        while (true) {
            d[][] dVarArr11 = f215029i0;
            if (i14 >= dVarArr11.length) {
                HashMap<Integer, Integer> map = f215034n0;
                d[] dVarArr12 = f215030j0;
                map.put(Integer.valueOf(dVarArr12[0].f215080a), 5);
                map.put(Integer.valueOf(dVarArr12[1].f215080a), 1);
                map.put(Integer.valueOf(dVarArr12[2].f215080a), 2);
                map.put(Integer.valueOf(dVarArr12[3].f215080a), 3);
                map.put(Integer.valueOf(dVarArr12[4].f215080a), 7);
                map.put(Integer.valueOf(dVarArr12[5].f215080a), 8);
                f215038r0 = Pattern.compile(".*[1-9].*");
                f215039s0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f215040t0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f215042u0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f215031k0[i14] = new HashMap<>();
            f215032l0[i14] = new HashMap<>();
            for (d dVar : dVarArr11[i14]) {
                f215031k0[i14].put(Integer.valueOf(dVar.f215080a), dVar);
                f215032l0[i14].put(dVar.f215081b, dVar);
            }
            i14++;
        }
    }

    public C53672a(@NonNull InputStream inputStream) throws IOException {
        this(inputStream, 0);
    }

    /* renamed from: M */
    public static boolean m168285M(int i14) {
        return (i14 == 4 || i14 == 9 || i14 == 13 || i14 == 14) ? false : true;
    }

    /* renamed from: r */
    public static boolean m168286r(BufferedInputStream bufferedInputStream) throws IOException {
        byte[] bArr = f215036p0;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i14 = 0;
        while (true) {
            byte[] bArr3 = f215036p0;
            if (i14 >= bArr3.length) {
                return true;
            }
            if (bArr2[i14] != bArr3[i14]) {
                return false;
            }
            i14++;
        }
    }

    /* renamed from: u */
    public static boolean m168287u(byte[] bArr) throws IOException {
        int i14 = 0;
        while (true) {
            byte[] bArr2 = f214995A;
            if (i14 >= bArr2.length) {
                return true;
            }
            if (bArr[i14] != bArr2[i14]) {
                return false;
            }
            i14++;
        }
    }

    /* renamed from: z */
    public static boolean m168288z(FileDescriptor fileDescriptor) {
        try {
            C53673b.a.m168350c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f215041u) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    /* renamed from: A */
    public final boolean m168289A(HashMap map) throws IOException {
        c cVar;
        int iM168340i;
        c cVar2 = (c) map.get("BitsPerSample");
        if (cVar2 != null) {
            int[] iArr = (int[]) cVar2.m168342k(this.f215055h);
            int[] iArr2 = f215045x;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f215051d == 3 && (cVar = (c) map.get("PhotometricInterpretation")) != null && (((iM168340i = cVar.m168340i(this.f215055h)) == 1 && Arrays.equals(iArr, f215047z)) || (iM168340i == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (!f215041u) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    /* renamed from: B */
    public final boolean m168290B(HashMap map) throws IOException {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.m168340i(this.f215055h) <= 512 && cVar2.m168340i(this.f215055h) <= 512;
    }

    /* renamed from: C */
    public final boolean m168291C(byte[] bArr) throws IOException {
        int i14 = 0;
        while (true) {
            byte[] bArr2 = f215005K;
            if (i14 >= bArr2.length) {
                int i15 = 0;
                while (true) {
                    byte[] bArr3 = f215006L;
                    if (i15 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f215005K.length + i15 + 4] != bArr3[i15]) {
                        return false;
                    }
                    i15++;
                }
            } else {
                if (bArr[i14] != bArr2[i14]) {
                    return false;
                }
                i14++;
            }
        }
    }

    /* renamed from: D */
    public final void m168292D(@NonNull InputStream inputStream) {
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i14 = 0; i14 < f215029i0.length; i14++) {
            try {
                try {
                    this.f215053f[i14] = new HashMap<>();
                } catch (IOException | UnsupportedOperationException e14) {
                    boolean z14 = f215041u;
                    if (z14) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e14);
                    }
                    m168304a();
                    if (z14) {
                        m168294F();
                        return;
                    }
                    return;
                }
            } catch (Throwable th4) {
                m168304a();
                if (f215041u) {
                    m168294F();
                }
                throw th4;
            }
        }
        if (!this.f215052e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f215051d = m168310g(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (m168285M(this.f215051d)) {
            f fVar = new f(inputStream);
            if (this.f215052e) {
                m168317n(fVar);
            } else {
                int i15 = this.f215051d;
                if (i15 == 12) {
                    m168308e(fVar);
                } else if (i15 == 7) {
                    m168311h(fVar);
                } else if (i15 == 10) {
                    m168316m(fVar);
                } else {
                    m168314k(fVar);
                }
            }
            fVar.m168345f(this.f215063p);
            m168300L(fVar);
        } else {
            b bVar = new b(inputStream);
            int i16 = this.f215051d;
            if (i16 == 4) {
                m168309f(bVar, 0, 0);
            } else if (i16 == 13) {
                m168312i(bVar);
            } else if (i16 == 9) {
                m168313j(bVar);
            } else if (i16 == 14) {
                m168318o(bVar);
            }
        }
        m168304a();
        if (f215041u) {
            m168294F();
        }
    }

    /* renamed from: E */
    public final void m168293E(b bVar) throws IOException {
        ByteOrder byteOrderM168295G = m168295G(bVar);
        this.f215055h = byteOrderM168295G;
        bVar.m168330d(byteOrderM168295G);
        int unsignedShort = bVar.readUnsignedShort();
        int i14 = this.f215051d;
        if (i14 != 7 && i14 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i15 = bVar.readInt();
        if (i15 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i15);
        }
        int i16 = i15 - 8;
        if (i16 > 0) {
            bVar.m168331e(i16);
        }
    }

    /* renamed from: F */
    public final void m168294F() {
        for (int i14 = 0; i14 < this.f215053f.length; i14++) {
            Log.d("ExifInterface", "The size of tag group[" + i14 + "]: " + this.f215053f[i14].size());
            for (Map.Entry<String, c> entry : this.f215053f[i14].entrySet()) {
                c value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.m168341j(this.f215055h) + "'");
            }
        }
    }

    /* renamed from: G */
    public final ByteOrder m168295G(b bVar) throws IOException {
        short s14 = bVar.readShort();
        if (s14 == 18761) {
            if (f215041u) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s14 == 19789) {
            if (f215041u) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s14));
    }

    /* renamed from: H */
    public final void m168296H(byte[] bArr, int i14) throws IOException {
        f fVar = new f(bArr);
        m168293E(fVar);
        m168297I(fVar, i14);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0285  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m168297I(p439n4.C53672a.f r26, int r27) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p439n4.C53672a.m168297I(n4.a$f, int):void");
    }

    /* renamed from: J */
    public final void m168298J(int i14, String str, String str2) {
        if (this.f215053f[i14].isEmpty() || this.f215053f[i14].get(str) == null) {
            return;
        }
        HashMap<String, c> map = this.f215053f[i14];
        map.put(str2, map.get(str));
        this.f215053f[i14].remove(str);
    }

    /* renamed from: K */
    public final void m168299K(f fVar, int i14) throws Throwable {
        c cVar = this.f215053f[i14].get("ImageLength");
        c cVar2 = this.f215053f[i14].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            c cVar3 = this.f215053f[i14].get("JPEGInterchangeFormat");
            c cVar4 = this.f215053f[i14].get("JPEGInterchangeFormatLength");
            if (cVar3 == null || cVar4 == null) {
                return;
            }
            int iM168340i = cVar3.m168340i(this.f215055h);
            int iM168340i2 = cVar3.m168340i(this.f215055h);
            fVar.m168345f(iM168340i);
            byte[] bArr = new byte[iM168340i2];
            fVar.readFully(bArr);
            m168309f(new b(bArr), iM168340i, i14);
        }
    }

    /* renamed from: L */
    public final void m168300L(b bVar) throws Throwable {
        HashMap<String, c> map = this.f215053f[4];
        c cVar = map.get("Compression");
        if (cVar == null) {
            this.f215062o = 6;
            m168319p(bVar, map);
            return;
        }
        int iM168340i = cVar.m168340i(this.f215055h);
        this.f215062o = iM168340i;
        if (iM168340i != 1) {
            if (iM168340i == 6) {
                m168319p(bVar, map);
                return;
            } else if (iM168340i != 7) {
                return;
            }
        }
        if (m168289A(map)) {
            m168320q(bVar, map);
        }
    }

    /* renamed from: N */
    public final void m168301N(int i14, int i15) throws Throwable {
        if (this.f215053f[i14].isEmpty() || this.f215053f[i15].isEmpty()) {
            if (f215041u) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        c cVar = this.f215053f[i14].get("ImageLength");
        c cVar2 = this.f215053f[i14].get("ImageWidth");
        c cVar3 = this.f215053f[i15].get("ImageLength");
        c cVar4 = this.f215053f[i15].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            if (f215041u) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (cVar3 == null || cVar4 == null) {
            if (f215041u) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iM168340i = cVar.m168340i(this.f215055h);
        int iM168340i2 = cVar2.m168340i(this.f215055h);
        int iM168340i3 = cVar3.m168340i(this.f215055h);
        int iM168340i4 = cVar4.m168340i(this.f215055h);
        if (iM168340i >= iM168340i3 || iM168340i2 >= iM168340i4) {
            return;
        }
        HashMap<String, c>[] mapArr = this.f215053f;
        HashMap<String, c> map = mapArr[i14];
        mapArr[i14] = mapArr[i15];
        mapArr[i15] = map;
    }

    /* renamed from: O */
    public final void m168302O(f fVar, int i14) throws Throwable {
        c cVarM168337f;
        c cVarM168337f2;
        c cVar = this.f215053f[i14].get("DefaultCropSize");
        c cVar2 = this.f215053f[i14].get("SensorTopBorder");
        c cVar3 = this.f215053f[i14].get("SensorLeftBorder");
        c cVar4 = this.f215053f[i14].get("SensorBottomBorder");
        c cVar5 = this.f215053f[i14].get("SensorRightBorder");
        if (cVar == null) {
            if (cVar2 == null || cVar3 == null || cVar4 == null || cVar5 == null) {
                m168299K(fVar, i14);
                return;
            }
            int iM168340i = cVar2.m168340i(this.f215055h);
            int iM168340i2 = cVar4.m168340i(this.f215055h);
            int iM168340i3 = cVar5.m168340i(this.f215055h);
            int iM168340i4 = cVar3.m168340i(this.f215055h);
            if (iM168340i2 <= iM168340i || iM168340i3 <= iM168340i4) {
                return;
            }
            c cVarM168337f3 = c.m168337f(iM168340i2 - iM168340i, this.f215055h);
            c cVarM168337f4 = c.m168337f(iM168340i3 - iM168340i4, this.f215055h);
            this.f215053f[i14].put("ImageLength", cVarM168337f3);
            this.f215053f[i14].put("ImageWidth", cVarM168337f4);
            return;
        }
        if (cVar.f215076a == 5) {
            e[] eVarArr = (e[]) cVar.m168342k(this.f215055h);
            if (eVarArr == null || eVarArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                return;
            }
            cVarM168337f = c.m168335d(eVarArr[0], this.f215055h);
            cVarM168337f2 = c.m168335d(eVarArr[1], this.f215055h);
        } else {
            int[] iArr = (int[]) cVar.m168342k(this.f215055h);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            cVarM168337f = c.m168337f(iArr[0], this.f215055h);
            cVarM168337f2 = c.m168337f(iArr[1], this.f215055h);
        }
        this.f215053f[i14].put("ImageWidth", cVarM168337f);
        this.f215053f[i14].put("ImageLength", cVarM168337f2);
    }

    /* renamed from: P */
    public final void m168303P() throws Throwable {
        m168301N(0, 5);
        m168301N(0, 4);
        m168301N(5, 4);
        c cVar = this.f215053f[1].get("PixelXDimension");
        c cVar2 = this.f215053f[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            this.f215053f[0].put("ImageWidth", cVar);
            this.f215053f[0].put("ImageLength", cVar2);
        }
        if (this.f215053f[4].isEmpty() && m168290B(this.f215053f[5])) {
            HashMap<String, c>[] mapArr = this.f215053f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        if (!m168290B(this.f215053f[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        m168298J(0, "ThumbnailOrientation", "Orientation");
        m168298J(0, "ThumbnailImageLength", "ImageLength");
        m168298J(0, "ThumbnailImageWidth", "ImageWidth");
        m168298J(5, "ThumbnailOrientation", "Orientation");
        m168298J(5, "ThumbnailImageLength", "ImageLength");
        m168298J(5, "ThumbnailImageWidth", "ImageWidth");
        m168298J(4, "Orientation", "ThumbnailOrientation");
        m168298J(4, "ImageLength", "ThumbnailImageLength");
        m168298J(4, "ImageWidth", "ThumbnailImageWidth");
    }

    /* renamed from: a */
    public final void m168304a() {
        String strM168305b = m168305b("DateTimeOriginal");
        if (strM168305b != null && m168305b("DateTime") == null) {
            this.f215053f[0].put("DateTime", c.m168332a(strM168305b));
        }
        if (m168305b("ImageWidth") == null) {
            this.f215053f[0].put("ImageWidth", c.m168333b(0L, this.f215055h));
        }
        if (m168305b("ImageLength") == null) {
            this.f215053f[0].put("ImageLength", c.m168333b(0L, this.f215055h));
        }
        if (m168305b("Orientation") == null) {
            this.f215053f[0].put("Orientation", c.m168333b(0L, this.f215055h));
        }
        if (m168305b("LightSource") == null) {
            this.f215053f[1].put("LightSource", c.m168333b(0L, this.f215055h));
        }
    }

    /* renamed from: b */
    public String m168305b(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarM168307d = m168307d(str);
        if (cVarM168307d != null) {
            if (!f215033m0.contains(str)) {
                return cVarM168307d.m168341j(this.f215055h);
            }
            if (str.equals("GPSTimeStamp")) {
                int i14 = cVarM168307d.f215076a;
                if (i14 != 5 && i14 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + cVarM168307d.f215076a);
                    return null;
                }
                e[] eVarArr = (e[]) cVarM168307d.m168342k(this.f215055h);
                if (eVarArr == null || eVarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
                    return null;
                }
                e eVar = eVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (eVar.f215084a / eVar.f215085b));
                e eVar2 = eVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (eVar2.f215084a / eVar2.f215085b));
                e eVar3 = eVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (eVar3.f215084a / eVar3.f215085b)));
            }
            try {
                return Double.toString(cVarM168307d.m168339h(this.f215055h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* renamed from: c */
    public int m168306c(@NonNull String str, int i14) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarM168307d = m168307d(str);
        if (cVarM168307d != null) {
            try {
                return cVarM168307d.m168340i(this.f215055h);
            } catch (NumberFormatException unused) {
            }
        }
        return i14;
    }

    /* renamed from: d */
    public final c m168307d(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f215041u) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i14 = 0; i14 < f215029i0.length; i14++) {
            c cVar = this.f215053f[i14].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    /* renamed from: e */
    public final void m168308e(f fVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                C53673b.b.m168351a(mediaMetadataRetriever, new a(fVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f215053f[0].put("ImageWidth", c.m168337f(Integer.parseInt(strExtractMetadata), this.f215055h));
                }
                if (strExtractMetadata2 != null) {
                    this.f215053f[0].put("ImageLength", c.m168337f(Integer.parseInt(strExtractMetadata2), this.f215055h));
                }
                if (strExtractMetadata3 != null) {
                    int i14 = Integer.parseInt(strExtractMetadata3);
                    this.f215053f[0].put("Orientation", c.m168337f(i14 != 90 ? i14 != 180 ? i14 != 270 ? 1 : 8 : 3 : 6, this.f215055h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i15 = Integer.parseInt(strExtractMetadata4);
                    int i16 = Integer.parseInt(strExtractMetadata5);
                    if (i16 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.m168345f(i15);
                    byte[] bArr = new byte[6];
                    fVar.readFully(bArr);
                    int i17 = i15 + 6;
                    int i18 = i16 - 6;
                    if (!Arrays.equals(bArr, f215036p0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i18];
                    fVar.readFully(bArr2);
                    this.f215063p = i17;
                    m168296H(bArr2, 0);
                }
                if (f215041u) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th4) {
            mediaMetadataRetriever.release();
            throw th4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x017b, code lost:
    
        r21.m168330d(r20.f215055h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0180, code lost:
    
        return;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m168309f(p439n4.C53672a.b r21, int r22, int r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p439n4.C53672a.m168309f(n4.a$b, int, int):void");
    }

    /* renamed from: g */
    public final int m168310g(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (m168287u(bArr)) {
            return 4;
        }
        if (m168325x(bArr)) {
            return 9;
        }
        if (m168322t(bArr)) {
            return 12;
        }
        if (m168323v(bArr)) {
            return 7;
        }
        if (m168326y(bArr)) {
            return 10;
        }
        if (m168324w(bArr)) {
            return 13;
        }
        return m168291C(bArr) ? 14 : 0;
    }

    /* renamed from: h */
    public final void m168311h(f fVar) throws Throwable {
        int i14;
        int i15;
        m168314k(fVar);
        c cVar = this.f215053f[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f215079d);
            fVar2.m168330d(this.f215055h);
            byte[] bArr = f214999E;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.m168345f(0L);
            byte[] bArr3 = f215000F;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.m168345f(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.m168345f(12L);
            }
            m168297I(fVar2, 6);
            c cVar2 = this.f215053f[7].get("PreviewImageStart");
            c cVar3 = this.f215053f[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                this.f215053f[5].put("JPEGInterchangeFormat", cVar2);
                this.f215053f[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = this.f215053f[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.m168342k(this.f215055h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i16 = iArr[2];
                int i17 = iArr[0];
                if (i16 <= i17 || (i14 = iArr[3]) <= (i15 = iArr[1])) {
                    return;
                }
                int i18 = (i16 - i17) + 1;
                int i19 = (i14 - i15) + 1;
                if (i18 < i19) {
                    int i24 = i18 + i19;
                    i19 = i24 - i19;
                    i18 = i24 - i19;
                }
                c cVarM168337f = c.m168337f(i18, this.f215055h);
                c cVarM168337f2 = c.m168337f(i19, this.f215055h);
                this.f215053f[0].put("ImageWidth", cVarM168337f);
                this.f215053f[0].put("ImageLength", cVarM168337f2);
            }
        }
    }

    /* renamed from: i */
    public final void m168312i(b bVar) throws Throwable {
        if (f215041u) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.m168330d(ByteOrder.BIG_ENDIAN);
        byte[] bArr = f215001G;
        bVar.m168331e(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i14 = bVar.readInt();
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i15 = length + 8;
                if (i15 == 16 && !Arrays.equals(bArr2, f215003I)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f215004J)) {
                    return;
                }
                if (Arrays.equals(bArr2, f215002H)) {
                    byte[] bArr3 = new byte[i14];
                    bVar.readFully(bArr3);
                    int i16 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i16) {
                        this.f215063p = i15;
                        m168296H(bArr3, 0);
                        m168303P();
                        m168300L(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i16 + ", calculated CRC value: " + crc32.getValue());
                }
                int i17 = i14 + 4;
                bVar.m168331e(i17);
                length = i15 + i17;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    /* renamed from: j */
    public final void m168313j(b bVar) throws Throwable {
        boolean z14 = f215041u;
        if (z14) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.m168331e(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i14 = ByteBuffer.wrap(bArr).getInt();
        int i15 = ByteBuffer.wrap(bArr2).getInt();
        int i16 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i15];
        bVar.m168331e(i14 - bVar.m168328b());
        bVar.readFully(bArr4);
        m168309f(new b(bArr4), i14, 5);
        bVar.m168331e(i16 - bVar.m168328b());
        bVar.m168330d(ByteOrder.BIG_ENDIAN);
        int i17 = bVar.readInt();
        if (z14) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i17);
        }
        for (int i18 = 0; i18 < i17; i18++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f215024d0.f215080a) {
                short s14 = bVar.readShort();
                short s15 = bVar.readShort();
                c cVarM168337f = c.m168337f(s14, this.f215055h);
                c cVarM168337f2 = c.m168337f(s15, this.f215055h);
                this.f215053f[0].put("ImageLength", cVarM168337f);
                this.f215053f[0].put("ImageWidth", cVarM168337f2);
                if (f215041u) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s14) + ", width: " + ((int) s15));
                    return;
                }
                return;
            }
            bVar.m168331e(unsignedShort2);
        }
    }

    /* renamed from: k */
    public final void m168314k(f fVar) throws Throwable {
        c cVar;
        m168293E(fVar);
        m168297I(fVar, 0);
        m168302O(fVar, 0);
        m168302O(fVar, 5);
        m168302O(fVar, 4);
        m168303P();
        if (this.f215051d != 8 || (cVar = this.f215053f[1].get("MakerNote")) == null) {
            return;
        }
        f fVar2 = new f(cVar.f215079d);
        fVar2.m168330d(this.f215055h);
        fVar2.m168331e(6);
        m168297I(fVar2, 9);
        c cVar2 = this.f215053f[9].get("ColorSpace");
        if (cVar2 != null) {
            this.f215053f[1].put("ColorSpace", cVar2);
        }
    }

    /* renamed from: l */
    public int m168315l() {
        switch (m168306c("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    /* renamed from: m */
    public final void m168316m(f fVar) throws Throwable {
        if (f215041u) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + fVar);
        }
        m168314k(fVar);
        c cVar = this.f215053f[0].get("JpgFromRaw");
        if (cVar != null) {
            m168309f(new b(cVar.f215079d), (int) cVar.f215078c, 5);
        }
        c cVar2 = this.f215053f[0].get("ISO");
        c cVar3 = this.f215053f[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        this.f215053f[1].put("PhotographicSensitivity", cVar2);
    }

    /* renamed from: n */
    public final void m168317n(f fVar) throws IOException {
        byte[] bArr = f215036p0;
        fVar.m168331e(bArr.length);
        byte[] bArr2 = new byte[fVar.available()];
        fVar.readFully(bArr2);
        this.f215063p = bArr.length;
        m168296H(bArr2, 0);
    }

    /* renamed from: o */
    public final void m168318o(b bVar) throws Throwable {
        if (f215041u) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.m168330d(ByteOrder.LITTLE_ENDIAN);
        bVar.m168331e(f215005K.length);
        int i14 = bVar.readInt() + 8;
        byte[] bArr = f215006L;
        bVar.m168331e(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i15 = bVar.readInt();
                int i16 = length + 8;
                if (Arrays.equals(f215007M, bArr2)) {
                    byte[] bArr3 = new byte[i15];
                    bVar.readFully(bArr3);
                    this.f215063p = i16;
                    m168296H(bArr3, 0);
                    m168300L(new b(bArr3));
                    return;
                }
                if (i15 % 2 == 1) {
                    i15++;
                }
                length = i16 + i15;
                if (length == i14) {
                    return;
                }
                if (length > i14) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.m168331e(i15);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    /* renamed from: p */
    public final void m168319p(b bVar, HashMap map) throws Throwable {
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int iM168340i = cVar.m168340i(this.f215055h);
        int iM168340i2 = cVar2.m168340i(this.f215055h);
        if (this.f215051d == 7) {
            iM168340i += this.f215064q;
        }
        if (iM168340i > 0 && iM168340i2 > 0) {
            this.f215056i = true;
            if (this.f215048a == null && this.f215050c == null && this.f215049b == null) {
                byte[] bArr = new byte[iM168340i2];
                bVar.m168331e(iM168340i);
                bVar.readFully(bArr);
                this.f215061n = bArr;
            }
            this.f215059l = iM168340i;
            this.f215060m = iM168340i2;
        }
        if (f215041u) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM168340i + ", length: " + iM168340i2);
        }
    }

    /* renamed from: q */
    public final void m168320q(b bVar, HashMap map) throws IOException {
        int i14;
        c cVar = (c) map.get("StripOffsets");
        c cVar2 = (c) map.get("StripByteCounts");
        if (cVar == null || cVar2 == null) {
            return;
        }
        long[] jArrM168346a = C53673b.m168346a(cVar.m168342k(this.f215055h));
        long[] jArrM168346a2 = C53673b.m168346a(cVar2.m168342k(this.f215055h));
        if (jArrM168346a == null || jArrM168346a.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrM168346a2 == null || jArrM168346a2.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrM168346a.length != jArrM168346a2.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j14 = 0;
        for (long j15 : jArrM168346a2) {
            j14 += j15;
        }
        int i15 = (int) j14;
        byte[] bArr = new byte[i15];
        int i16 = 1;
        this.f215058k = true;
        this.f215057j = true;
        this.f215056i = true;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i17 < jArrM168346a.length) {
            int i24 = (int) jArrM168346a[i17];
            int i25 = (int) jArrM168346a2[i17];
            if (i17 < jArrM168346a.length - i16) {
                i14 = i17;
                if (i24 + i25 != jArrM168346a[i14 + 1]) {
                    this.f215058k = false;
                }
            } else {
                i14 = i17;
            }
            int i26 = i24 - i18;
            if (i26 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
                return;
            }
            try {
                bVar.m168331e(i26);
                int i27 = i18 + i26;
                byte[] bArr2 = new byte[i25];
                try {
                    bVar.readFully(bArr2);
                    i18 = i27 + i25;
                    System.arraycopy(bArr2, 0, bArr, i19, i25);
                    i19 += i25;
                    i17 = i14 + 1;
                    i16 = 1;
                } catch (EOFException unused) {
                    Log.d("ExifInterface", "Failed to read " + i25 + " bytes.");
                    return;
                }
            } catch (EOFException unused2) {
                Log.d("ExifInterface", "Failed to skip " + i26 + " bytes.");
                return;
            }
        }
        this.f215061n = bArr;
        if (this.f215058k) {
            this.f215059l = (int) jArrM168346a[0];
            this.f215060m = i15;
        }
    }

    /* renamed from: s */
    public boolean m168321s() {
        int iM168306c = m168306c("Orientation", 1);
        return iM168306c == 2 || iM168306c == 7 || iM168306c == 4 || iM168306c == 5;
    }

    /* renamed from: t */
    public final boolean m168322t(byte[] bArr) throws Throwable {
        b bVar;
        long length;
        byte[] bArr2;
        long j14;
        b bVar2 = null;
        try {
            try {
                bVar = new b(bArr);
            } catch (Exception e14) {
                e = e14;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            length = bVar.readInt();
            bArr2 = new byte[4];
            bVar.readFully(bArr2);
        } catch (Exception e15) {
            e = e15;
            bVar2 = bVar;
            if (f215041u) {
                Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
            }
            if (bVar2 != null) {
                bVar2.close();
            }
            return false;
        } catch (Throwable th5) {
            th = th5;
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            throw th;
        }
        if (!Arrays.equals(bArr2, f214996B)) {
            bVar.close();
            return false;
        }
        if (length == 1) {
            length = bVar.readLong();
            j14 = 16;
            if (length < 16) {
                bVar.close();
                return false;
            }
        } else {
            j14 = 8;
        }
        if (length > bArr.length) {
            length = bArr.length;
        }
        long j15 = length - j14;
        if (j15 < 8) {
            bVar.close();
            return false;
        }
        byte[] bArr3 = new byte[4];
        boolean z14 = false;
        boolean z15 = false;
        for (long j16 = 0; j16 < j15 / 4; j16++) {
            try {
                bVar.readFully(bArr3);
                if (j16 != 1) {
                    if (Arrays.equals(bArr3, f214997C)) {
                        z14 = true;
                    } else if (Arrays.equals(bArr3, f214998D)) {
                        z15 = true;
                    }
                    if (z14 && z15) {
                        bVar.close();
                        return true;
                    }
                }
            } catch (EOFException unused) {
                bVar.close();
                return false;
            }
        }
        bVar.close();
        return false;
    }

    /* renamed from: v */
    public final boolean m168323v(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderM168295G = m168295G(bVar2);
                this.f215055h = byteOrderM168295G;
                bVar2.m168330d(byteOrderM168295G);
                short s14 = bVar2.readShort();
                boolean z14 = s14 == 20306 || s14 == 21330;
                bVar2.close();
                return z14;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th4) {
                th = th4;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* renamed from: w */
    public final boolean m168324w(byte[] bArr) throws IOException {
        int i14 = 0;
        while (true) {
            byte[] bArr2 = f215001G;
            if (i14 >= bArr2.length) {
                return true;
            }
            if (bArr[i14] != bArr2[i14]) {
                return false;
            }
            i14++;
        }
    }

    /* renamed from: x */
    public final boolean m168325x(byte[] bArr) throws IOException {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i14 = 0; i14 < bytes.length; i14++) {
            if (bArr[i14] != bytes[i14]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: y */
    public final boolean m168326y(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderM168295G = m168295G(bVar2);
                this.f215055h = byteOrderM168295G;
                bVar2.m168330d(byteOrderM168295G);
                boolean z14 = bVar2.readShort() == 85;
                bVar2.close();
                return z14;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th4) {
                th = th4;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* compiled from: ExifInterface.java */
    /* renamed from: n4.a$b */
    public static class b extends InputStream implements DataInput {

        /* renamed from: d */
        public final DataInputStream f215071d;

        /* renamed from: e */
        public int f215072e;

        /* renamed from: f */
        public ByteOrder f215073f;

        /* renamed from: g */
        public byte[] f215074g;

        /* renamed from: h */
        public int f215075h;

        public b(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
            this.f215075h = bArr.length;
        }

        /* renamed from: a */
        public int m168327a() {
            return this.f215075h;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.f215071d.available();
        }

        /* renamed from: b */
        public int m168328b() {
            return this.f215072e;
        }

        /* renamed from: c */
        public long m168329c() throws IOException {
            return readInt() & 4294967295L;
        }

        /* renamed from: d */
        public void m168330d(ByteOrder byteOrder) {
            this.f215073f = byteOrder;
        }

        /* renamed from: e */
        public void m168331e(int i14) throws IOException {
            int i15 = 0;
            while (i15 < i14) {
                int i16 = i14 - i15;
                int iSkip = (int) this.f215071d.skip(i16);
                if (iSkip <= 0) {
                    if (this.f215074g == null) {
                        this.f215074g = new byte[Segment.SIZE];
                    }
                    iSkip = this.f215071d.read(this.f215074g, 0, Math.min(Segment.SIZE, i16));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i14 + " bytes.");
                    }
                }
                i15 += iSkip;
            }
            this.f215072e += i15;
        }

        @Override // java.io.InputStream
        public void mark(int i14) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.f215072e++;
            return this.f215071d.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.f215072e++;
            return this.f215071d.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f215072e++;
            int i14 = this.f215071d.read();
            if (i14 >= 0) {
                return (byte) i14;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.f215072e += 2;
            return this.f215071d.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i14, int i15) throws IOException {
            this.f215072e += i15;
            this.f215071d.readFully(bArr, i14, i15);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f215072e += 4;
            int i14 = this.f215071d.read();
            int i15 = this.f215071d.read();
            int i16 = this.f215071d.read();
            int i17 = this.f215071d.read();
            if ((i14 | i15 | i16 | i17) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f215073f;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i17 << 24) + (i16 << 16) + (i15 << 8) + i14;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i14 << 24) + (i15 << 16) + (i16 << 8) + i17;
            }
            throw new IOException("Invalid byte order: " + this.f215073f);
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f215072e += 8;
            int i14 = this.f215071d.read();
            int i15 = this.f215071d.read();
            int i16 = this.f215071d.read();
            int i17 = this.f215071d.read();
            int i18 = this.f215071d.read();
            int i19 = this.f215071d.read();
            int i24 = this.f215071d.read();
            int i25 = this.f215071d.read();
            if ((i14 | i15 | i16 | i17 | i18 | i19 | i24 | i25) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f215073f;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i25 << 56) + (i24 << 48) + (i19 << 40) + (i18 << 32) + (i17 << 24) + (i16 << 16) + (i15 << 8) + i14;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i14 << 56) + (i15 << 48) + (i16 << 40) + (i17 << 32) + (i18 << 24) + (i19 << 16) + (i24 << 8) + i25;
            }
            throw new IOException("Invalid byte order: " + this.f215073f);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            int i14;
            this.f215072e += 2;
            int i15 = this.f215071d.read();
            int i16 = this.f215071d.read();
            if ((i15 | i16) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f215073f;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                i14 = (i16 << 8) + i15;
            } else {
                if (byteOrder != ByteOrder.BIG_ENDIAN) {
                    throw new IOException("Invalid byte order: " + this.f215073f);
                }
                i14 = (i15 << 8) + i16;
            }
            return (short) i14;
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.f215072e += 2;
            return this.f215071d.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.f215072e++;
            return this.f215071d.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f215072e += 2;
            int i14 = this.f215071d.read();
            int i15 = this.f215071d.read();
            if ((i14 | i15) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f215073f;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i15 << 8) + i14;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i14 << 8) + i15;
            }
            throw new IOException("Invalid byte order: " + this.f215073f);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i14) throws IOException {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        public b(InputStream inputStream) throws IOException {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i14, int i15) throws IOException {
            int i16 = this.f215071d.read(bArr, i14, i15);
            this.f215072e += i16;
            return i16;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f215072e += bArr.length;
            this.f215071d.readFully(bArr);
        }

        public b(InputStream inputStream, ByteOrder byteOrder) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f215071d = dataInputStream;
            dataInputStream.mark(0);
            this.f215072e = 0;
            this.f215073f = byteOrder;
            this.f215075h = inputStream instanceof b ? ((b) inputStream).m168327a() : -1;
        }
    }

    /* compiled from: ExifInterface.java */
    /* renamed from: n4.a$f */
    public static class f extends b {
        public f(byte[] bArr) throws IOException {
            super(bArr);
            this.f215071d.mark(Integer.MAX_VALUE);
        }

        /* renamed from: f */
        public void m168345f(long j14) throws IOException {
            int i14 = this.f215072e;
            if (i14 > j14) {
                this.f215072e = 0;
                this.f215071d.reset();
            } else {
                j14 -= i14;
            }
            m168331e((int) j14);
        }

        public f(InputStream inputStream) throws IOException {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f215071d.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C53672a(@androidx.annotation.NonNull java.io.InputStream r4, int r5) throws java.io.IOException {
        /*
            r3 = this;
            r3.<init>()
            n4.a$d[][] r0 = p439n4.C53672a.f215029i0
            int r1 = r0.length
            java.util.HashMap[] r1 = new java.util.HashMap[r1]
            r3.f215053f = r1
            java.util.HashSet r1 = new java.util.HashSet
            int r0 = r0.length
            r1.<init>(r0)
            r3.f215054g = r1
            java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
            r3.f215055h = r0
            if (r4 == 0) goto L6a
            r0 = 0
            r3.f215048a = r0
            r1 = 1
            if (r5 != r1) goto L3c
            java.io.BufferedInputStream r5 = new java.io.BufferedInputStream
            byte[] r2 = p439n4.C53672a.f215036p0
            int r2 = r2.length
            r5.<init>(r4, r2)
            boolean r4 = m168286r(r5)
            if (r4 != 0) goto L34
            java.lang.String r3 = "ExifInterface"
            java.lang.String r4 = "Given data does not follow the structure of an Exif-only data."
            android.util.Log.w(r3, r4)
            return
        L34:
            r3.f215052e = r1
            r3.f215050c = r0
            r3.f215049b = r0
            r4 = r5
            goto L66
        L3c:
            boolean r5 = r4 instanceof android.content.res.AssetManager.AssetInputStream
            if (r5 == 0) goto L48
            r5 = r4
            android.content.res.AssetManager$AssetInputStream r5 = (android.content.res.AssetManager.AssetInputStream) r5
            r3.f215050c = r5
            r3.f215049b = r0
            goto L66
        L48:
            boolean r5 = r4 instanceof java.io.FileInputStream
            if (r5 == 0) goto L62
            r5 = r4
            java.io.FileInputStream r5 = (java.io.FileInputStream) r5
            java.io.FileDescriptor r1 = r5.getFD()
            boolean r1 = m168288z(r1)
            if (r1 == 0) goto L62
            r3.f215050c = r0
            java.io.FileDescriptor r5 = r5.getFD()
            r3.f215049b = r5
            goto L66
        L62:
            r3.f215050c = r0
            r3.f215049b = r0
        L66:
            r3.m168292D(r4)
            return
        L6a:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "inputStream cannot be null"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p439n4.C53672a.<init>(java.io.InputStream, int):void");
    }

    /* compiled from: ExifInterface.java */
    /* renamed from: n4.a$d */
    public static class d {

        /* renamed from: a */
        public final int f215080a;

        /* renamed from: b */
        public final String f215081b;

        /* renamed from: c */
        public final int f215082c;

        /* renamed from: d */
        public final int f215083d;

        public d(String str, int i14, int i15) {
            this.f215081b = str;
            this.f215080a = i14;
            this.f215082c = i15;
            this.f215083d = -1;
        }

        /* renamed from: a */
        public boolean m168343a(int i14) {
            int i15;
            int i16 = this.f215082c;
            if (i16 == 7 || i14 == 7 || i16 == i14 || (i15 = this.f215083d) == i14) {
                return true;
            }
            if ((i16 == 4 || i15 == 4) && i14 == 3) {
                return true;
            }
            if ((i16 == 9 || i15 == 9) && i14 == 8) {
                return true;
            }
            return (i16 == 12 || i15 == 12) && i14 == 11;
        }

        public d(String str, int i14, int i15, int i16) {
            this.f215081b = str;
            this.f215080a = i14;
            this.f215082c = i15;
            this.f215083d = i16;
        }
    }

    /* compiled from: ExifInterface.java */
    /* renamed from: n4.a$a */
    public class a extends MediaDataSource {

        /* renamed from: d */
        public long f215068d;

        /* renamed from: e */
        public final /* synthetic */ f f215069e;

        public a(f fVar) {
            this.f215069e = fVar;
        }

        @Override // android.media.MediaDataSource
        public long getSize() throws IOException {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j14, byte[] bArr, int i14, int i15) throws IOException {
            if (i15 == 0) {
                return 0;
            }
            if (j14 < 0) {
                return -1;
            }
            try {
                long j15 = this.f215068d;
                if (j15 != j14) {
                    if (j15 >= 0 && j14 >= j15 + this.f215069e.available()) {
                        return -1;
                    }
                    this.f215069e.m168345f(j14);
                    this.f215068d = j14;
                }
                if (i15 > this.f215069e.available()) {
                    i15 = this.f215069e.available();
                }
                int i16 = this.f215069e.read(bArr, i14, i15);
                if (i16 >= 0) {
                    this.f215068d += i16;
                    return i16;
                }
            } catch (IOException unused) {
            }
            this.f215068d = -1L;
            return -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }
}
