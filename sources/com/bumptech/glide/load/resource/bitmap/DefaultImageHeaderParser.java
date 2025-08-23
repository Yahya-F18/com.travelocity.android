package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.expedia.bookings.data.SuggestionResultType;
import fe0.InterfaceC27039b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import xe0.C82587k;

/* loaded from: classes17.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* renamed from: a */
    public static final byte[] f44118a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: b */
    public static final int[] f44119b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public interface Reader {

        public static final class EndOfFileException extends IOException {
            private static final long serialVersionUID = 1;

            public EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }

        /* renamed from: a */
        int mo35321a() throws IOException;

        /* renamed from: b */
        int mo35322b(byte[] bArr, int i14) throws IOException;

        /* renamed from: c */
        short mo35323c() throws IOException;

        long skip(long j14) throws IOException;
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$a */
    public static final class C8809a implements Reader {

        /* renamed from: a */
        public final ByteBuffer f44120a;

        public C8809a(ByteBuffer byteBuffer) {
            this.f44120a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public int mo35321a() throws Reader.EndOfFileException {
            return mo35323c() | (mo35323c() << 8);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: b */
        public int mo35322b(byte[] bArr, int i14) {
            int iMin = Math.min(i14, this.f44120a.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.f44120a.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: c */
        public short mo35323c() throws Reader.EndOfFileException {
            if (this.f44120a.remaining() >= 1) {
                return (short) (this.f44120a.get() & 255);
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j14) {
            int iMin = (int) Math.min(this.f44120a.remaining(), j14);
            ByteBuffer byteBuffer = this.f44120a;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$b */
    public static final class C8810b {

        /* renamed from: a */
        public final ByteBuffer f44121a;

        public C8810b(byte[] bArr, int i14) {
            this.f44121a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i14);
        }

        /* renamed from: a */
        public short m35324a(int i14) {
            if (m35326c(i14, 2)) {
                return this.f44121a.getShort(i14);
            }
            return (short) -1;
        }

        /* renamed from: b */
        public int m35325b(int i14) {
            if (m35326c(i14, 4)) {
                return this.f44121a.getInt(i14);
            }
            return -1;
        }

        /* renamed from: c */
        public final boolean m35326c(int i14, int i15) {
            return this.f44121a.remaining() - i14 >= i15;
        }

        /* renamed from: d */
        public int m35327d() {
            return this.f44121a.remaining();
        }

        /* renamed from: e */
        public void m35328e(ByteOrder byteOrder) {
            this.f44121a.order(byteOrder);
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$c */
    public static final class C8811c implements Reader {

        /* renamed from: a */
        public final InputStream f44122a;

        public C8811c(InputStream inputStream) {
            this.f44122a = inputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public int mo35321a() throws IOException {
            return mo35323c() | (mo35323c() << 8);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: b */
        public int mo35322b(byte[] bArr, int i14) throws IOException {
            int i15 = 0;
            int i16 = 0;
            while (i15 < i14 && (i16 = this.f44122a.read(bArr, i15, i14 - i15)) != -1) {
                i15 += i16;
            }
            if (i15 == 0 && i16 == -1) {
                throw new Reader.EndOfFileException();
            }
            return i15;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: c */
        public short mo35323c() throws IOException {
            int i14 = this.f44122a.read();
            if (i14 != -1) {
                return (short) i14;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j14) throws IOException {
            if (j14 < 0) {
                return 0L;
            }
            long j15 = j14;
            while (j15 > 0) {
                long jSkip = this.f44122a.skip(j15);
                if (jSkip <= 0) {
                    if (this.f44122a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j15 -= jSkip;
            }
            return j14 - j15;
        }
    }

    /* renamed from: e */
    public static int m35312e(int i14, int i15) {
        return i14 + 2 + (i15 * 12);
    }

    /* renamed from: h */
    public static boolean m35313h(int i14) {
        return (i14 & 65496) == 65496 || i14 == 19789 || i14 == 18761;
    }

    /* renamed from: k */
    public static int m35314k(C8810b c8810b) {
        ByteOrder byteOrder;
        short sM35324a = c8810b.m35324a(6);
        if (sM35324a != 18761) {
            if (sM35324a != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) sM35324a));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        c8810b.m35328e(byteOrder);
        int iM35325b = c8810b.m35325b(10) + 6;
        short sM35324a2 = c8810b.m35324a(iM35325b);
        for (int i14 = 0; i14 < sM35324a2; i14++) {
            int iM35312e = m35312e(iM35325b, i14);
            short sM35324a3 = c8810b.m35324a(iM35312e);
            if (sM35324a3 == 274) {
                short sM35324a4 = c8810b.m35324a(iM35312e + 2);
                if (sM35324a4 >= 1 && sM35324a4 <= 12) {
                    int iM35325b2 = c8810b.m35325b(iM35312e + 4);
                    if (iM35325b2 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got tagIndex=" + i14 + " tagType=" + ((int) sM35324a3) + " formatCode=" + ((int) sM35324a4) + " componentCount=" + iM35325b2);
                        }
                        int i15 = iM35325b2 + f44119b[sM35324a4];
                        if (i15 <= 4) {
                            int i16 = iM35312e + 8;
                            if (i16 >= 0 && i16 <= c8810b.m35327d()) {
                                if (i15 >= 0 && i15 + i16 <= c8810b.m35327d()) {
                                    return c8810b.m35324a(i16);
                                }
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) sM35324a3));
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i16 + " tagType=" + ((int) sM35324a3));
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) sM35324a4));
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Negative tiff component count");
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) sM35324a4));
                }
            }
        }
        return -1;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public int mo35239a(@NonNull InputStream inputStream, @NonNull InterfaceC27039b interfaceC27039b) throws IOException {
        return m35315f(new C8811c((InputStream) C82587k.m260876d(inputStream)), (InterfaceC27039b) C82587k.m260876d(interfaceC27039b));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: b */
    public int mo35240b(@NonNull ByteBuffer byteBuffer, @NonNull InterfaceC27039b interfaceC27039b) throws IOException {
        return m35315f(new C8809a((ByteBuffer) C82587k.m260876d(byteBuffer)), (InterfaceC27039b) C82587k.m260876d(interfaceC27039b));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    /* renamed from: c */
    public ImageHeaderParser.ImageType mo35241c(@NonNull InputStream inputStream) throws IOException {
        return m35316g(new C8811c((InputStream) C82587k.m260876d(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    /* renamed from: d */
    public ImageHeaderParser.ImageType mo35242d(@NonNull ByteBuffer byteBuffer) throws IOException {
        return m35316g(new C8809a((ByteBuffer) C82587k.m260876d(byteBuffer)));
    }

    /* renamed from: f */
    public final int m35315f(Reader reader, InterfaceC27039b interfaceC27039b) throws IOException {
        try {
            int iMo35321a = reader.mo35321a();
            if (!m35313h(iMo35321a)) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + iMo35321a);
                }
                return -1;
            }
            int iM35318j = m35318j(reader);
            if (iM35318j == -1) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] bArr = (byte[]) interfaceC27039b.mo80236c(iM35318j, byte[].class);
            try {
                return m35319l(reader, bArr, iM35318j);
            } finally {
                interfaceC27039b.put(bArr);
            }
        } catch (Reader.EndOfFileException unused) {
            return -1;
        }
    }

    @NonNull
    /* renamed from: g */
    public final ImageHeaderParser.ImageType m35316g(Reader reader) throws IOException {
        try {
            int iMo35321a = reader.mo35321a();
            if (iMo35321a == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iMo35323c = (iMo35321a << 8) | reader.mo35323c();
            if (iMo35323c == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iMo35323c2 = (iMo35323c << 8) | reader.mo35323c();
            if (iMo35323c2 == -1991225785) {
                reader.skip(21L);
                try {
                    return reader.mo35323c() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (Reader.EndOfFileException unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iMo35323c2 != 1380533830) {
                return m35320m(reader, iMo35323c2);
            }
            reader.skip(4L);
            if (((reader.mo35321a() << 16) | reader.mo35321a()) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iMo35321a2 = (reader.mo35321a() << 16) | reader.mo35321a();
            if ((iMo35321a2 & (-256)) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i14 = iMo35321a2 & SuggestionResultType.REGION;
            if (i14 == 88) {
                reader.skip(4L);
                short sMo35323c = reader.mo35323c();
                return (sMo35323c & 2) != 0 ? ImageHeaderParser.ImageType.ANIMATED_WEBP : (sMo35323c & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            if (i14 != 76) {
                return ImageHeaderParser.ImageType.WEBP;
            }
            reader.skip(4L);
            return (reader.mo35323c() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
        } catch (Reader.EndOfFileException unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    /* renamed from: i */
    public final boolean m35317i(byte[] bArr, int i14) {
        boolean z14 = bArr != null && i14 > f44118a.length;
        if (z14) {
            int i15 = 0;
            while (true) {
                byte[] bArr2 = f44118a;
                if (i15 >= bArr2.length) {
                    break;
                }
                if (bArr[i15] != bArr2[i15]) {
                    return false;
                }
                i15++;
            }
        }
        return z14;
    }

    /* renamed from: j */
    public final int m35318j(Reader reader) throws IOException {
        short sMo35323c;
        int iMo35321a;
        long j14;
        long jSkip;
        do {
            short sMo35323c2 = reader.mo35323c();
            if (sMo35323c2 != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) sMo35323c2));
                }
                return -1;
            }
            sMo35323c = reader.mo35323c();
            if (sMo35323c == 218) {
                return -1;
            }
            if (sMo35323c == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            iMo35321a = reader.mo35321a() - 2;
            if (sMo35323c == 225) {
                return iMo35321a;
            }
            j14 = iMo35321a;
            jSkip = reader.skip(j14);
        } while (jSkip == j14);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + ((int) sMo35323c) + ", wanted to skip: " + iMo35321a + ", but actually skipped: " + jSkip);
        }
        return -1;
    }

    /* renamed from: l */
    public final int m35319l(Reader reader, byte[] bArr, int i14) throws IOException {
        int iMo35322b = reader.mo35322b(bArr, i14);
        if (iMo35322b == i14) {
            if (m35317i(bArr, i14)) {
                return m35314k(new C8810b(bArr, i14));
            }
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i14 + ", actually read: " + iMo35322b);
        }
        return -1;
    }

    /* renamed from: m */
    public final ImageHeaderParser.ImageType m35320m(Reader reader, int i14) throws IOException {
        if (((reader.mo35321a() << 16) | reader.mo35321a()) != 1718909296) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        int iMo35321a = (reader.mo35321a() << 16) | reader.mo35321a();
        if (iMo35321a == 1635150195) {
            return ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        int i15 = 0;
        boolean z14 = iMo35321a == 1635150182;
        reader.skip(4L);
        int i16 = i14 - 16;
        if (i16 % 4 == 0) {
            while (i15 < 5 && i16 > 0) {
                int iMo35321a2 = (reader.mo35321a() << 16) | reader.mo35321a();
                if (iMo35321a2 == 1635150195) {
                    return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                }
                if (iMo35321a2 == 1635150182) {
                    z14 = true;
                }
                i15++;
                i16 -= 4;
            }
        }
        return z14 ? ImageHeaderParser.ImageType.AVIF : ImageHeaderParser.ImageType.UNKNOWN;
    }
}
