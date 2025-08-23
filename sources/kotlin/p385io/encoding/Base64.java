package kotlin.p385io.encoding;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.collections.AbstractList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okio.Utf8;
import org.jetbrains.annotations.NotNull;

/* compiled from: Base64.kt */
@ExperimentalEncodingApi
@SinceKotlin
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0011\b\u0017\u0018\u0000 \u001e2\u00020\u0001:\u0002,-B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0010\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0014\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u001d2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0000¢\u0006\u0004\b \u0010\u001aJ'\u0010!\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0000¢\u0006\u0004\b!\u0010\u001fJ'\u0010#\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0000¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0004\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010%\u001a\u0004\b(\u0010'R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b*\u0010+¨\u0006."}, m122960d2 = {"Lkotlin/io/encoding/Base64;", "", "", "isUrlSafe", "isMimeScheme", "Lkotlin/io/encoding/Base64$PaddingOption;", "paddingOption", "<init>", "(ZZLkotlin/io/encoding/Base64$PaddingOption;)V", "", "source", "destination", "", "destinationOffset", "startIndex", "endIndex", "h", "([B[BIII)I", "padIndex", "byteStart", "j", "([BIII)I", "", "b", "(I)V", "k", "([BII)I", "e", "([BII)[B", "", "d", "(Ljava/lang/CharSequence;II)[B", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "sourceSize", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(III)V", "Z", "isUrlSafe$kotlin_stdlib", "()Z", "isMimeScheme$kotlin_stdlib", "Lkotlin/io/encoding/Base64$PaddingOption;", "getPaddingOption$kotlin_stdlib", "()Lkotlin/io/encoding/Base64$PaddingOption;", "Default", "PaddingOption", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public class Base64 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    @NotNull
    public static final byte[] f160244e = {13, 10};

    /* renamed from: f */
    @NotNull
    public static final Base64 f160245f;

    /* renamed from: g */
    @NotNull
    public static final Base64 f160246g;

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean isUrlSafe;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isMimeScheme;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final PaddingOption paddingOption;

    /* compiled from: Base64.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\f\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, m122960d2 = {"Lkotlin/io/encoding/Base64$Default;", "Lkotlin/io/encoding/Base64;", "<init>", "()V", "", "bitsPerByte", "I", "bitsPerSymbol", "bytesPerGroup", "mimeGroupsPerLine", "mimeLineLength", "", "padSymbol", "B", "symbolsPerGroup", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: kotlin.io.encoding.Base64$Default, reason: from kotlin metadata */
    public static final class Companion extends Base64 {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private Companion() {
            boolean z14 = false;
            super(z14, z14, PaddingOption.f160250d, null);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Base64.kt */
    @SinceKotlin
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lkotlin/io/encoding/Base64$PaddingOption;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class PaddingOption {

        /* renamed from: d */
        public static final PaddingOption f160250d = new PaddingOption("PRESENT", 0);

        /* renamed from: e */
        public static final PaddingOption f160251e = new PaddingOption("ABSENT", 1);

        /* renamed from: f */
        public static final PaddingOption f160252f = new PaddingOption("PRESENT_OPTIONAL", 2);

        /* renamed from: g */
        public static final PaddingOption f160253g = new PaddingOption("ABSENT_OPTIONAL", 3);

        /* renamed from: h */
        public static final /* synthetic */ PaddingOption[] f160254h;

        /* renamed from: i */
        public static final /* synthetic */ EnumEntries f160255i;

        static {
            PaddingOption[] paddingOptionArrM123737a = m123737a();
            f160254h = paddingOptionArrM123737a;
            f160255i = EnumEntriesKt.m123683a(paddingOptionArrM123737a);
        }

        public PaddingOption(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ PaddingOption[] m123737a() {
            return new PaddingOption[]{f160250d, f160251e, f160252f, f160253g};
        }

        public static PaddingOption valueOf(String str) {
            return (PaddingOption) Enum.valueOf(PaddingOption.class, str);
        }

        public static PaddingOption[] values() {
            return (PaddingOption[]) f160254h.clone();
        }
    }

    static {
        PaddingOption paddingOption = PaddingOption.f160250d;
        f160245f = new Base64(true, false, paddingOption);
        f160246g = new Base64(false, true, paddingOption);
    }

    public /* synthetic */ Base64(boolean z14, boolean z15, PaddingOption paddingOption, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, z15, paddingOption);
    }

    /* renamed from: f */
    public static /* synthetic */ byte[] m123726f(Base64 base64, CharSequence charSequence, int i14, int i15, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i16 & 2) != 0) {
            i14 = 0;
        }
        if ((i16 & 4) != 0) {
            i15 = charSequence.length();
        }
        return base64.m123731d(charSequence, i14, i15);
    }

    /* renamed from: g */
    public static /* synthetic */ byte[] m123727g(Base64 base64, byte[] bArr, int i14, int i15, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i16 & 2) != 0) {
            i14 = 0;
        }
        if ((i16 & 4) != 0) {
            i15 = bArr.length;
        }
        return base64.m123732e(bArr, i14, i15);
    }

    @NotNull
    /* renamed from: a */
    public final byte[] m123728a(@NotNull CharSequence source, int startIndex, int endIndex) {
        Intrinsics.checkNotNullParameter(source, "source");
        m123730c(source.length(), startIndex, endIndex);
        byte[] bArr = new byte[endIndex - startIndex];
        int i14 = 0;
        while (startIndex < endIndex) {
            char cCharAt = source.charAt(startIndex);
            if (cCharAt <= 255) {
                bArr[i14] = (byte) cCharAt;
                i14++;
            } else {
                bArr[i14] = Utf8.REPLACEMENT_BYTE;
                i14++;
            }
            startIndex++;
        }
        return bArr;
    }

    /* renamed from: b */
    public final void m123729b(int padIndex) {
        if (this.paddingOption != PaddingOption.f160251e) {
            return;
        }
        throw new IllegalArgumentException("The padding option is set to ABSENT, but the input has a pad character at index " + padIndex);
    }

    /* renamed from: c */
    public final void m123730c(int sourceSize, int startIndex, int endIndex) {
        AbstractList.INSTANCE.m123097a(startIndex, endIndex, sourceSize);
    }

    @NotNull
    /* renamed from: d */
    public final byte[] m123731d(@NotNull CharSequence source, int startIndex, int endIndex) {
        byte[] bArrM123728a;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source instanceof String) {
            m123730c(source.length(), startIndex, endIndex);
            String strSubstring = ((String) source).substring(startIndex, endIndex);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Charset charset = Charsets.ISO_8859_1;
            Intrinsics.m123813h(strSubstring, "null cannot be cast to non-null type java.lang.String");
            bArrM123728a = strSubstring.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bArrM123728a, "getBytes(...)");
        } else {
            bArrM123728a = m123728a(source, startIndex, endIndex);
        }
        return m123727g(this, bArrM123728a, 0, 0, 6, null);
    }

    @NotNull
    /* renamed from: e */
    public final byte[] m123732e(@NotNull byte[] source, int startIndex, int endIndex) {
        Intrinsics.checkNotNullParameter(source, "source");
        m123730c(source.length, startIndex, endIndex);
        int iM123734i = m123734i(source, startIndex, endIndex);
        byte[] bArr = new byte[iM123734i];
        if (m123733h(source, bArr, 0, startIndex, endIndex) == iM123734i) {
            return bArr;
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00db, code lost:
    
        if (r7 == (-2)) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00de, code lost:
    
        if (r7 == (-8)) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e0, code lost:
    
        if (r4 != 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e6, code lost:
    
        if (r19.paddingOption == kotlin.io.encoding.Base64.PaddingOption.f160250d) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f0, code lost:
    
        throw new java.lang.IllegalArgumentException("The padding option is set to PRESENT, but the input is not properly padded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f1, code lost:
    
        if (r8 != 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f3, code lost:
    
        r0 = m123736k(r20, r6, r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f7, code lost:
    
        if (r0 < r24) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fb, code lost:
    
        return r9 - r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fc, code lost:
    
        r1 = r20[r0] & 255;
        r3 = new java.lang.StringBuilder();
        r3.append("Symbol '");
        r3.append((char) r1);
        r3.append("'(");
        r1 = java.lang.Integer.toString(r1, kotlin.text.CharsKt.checkRadix(r23));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        r3.append(r1);
        r3.append(") at index ");
        r3.append(r0 - 1);
        r3.append(" is prohibited after the pad character");
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0135, code lost:
    
        throw new java.lang.IllegalArgumentException(r3.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x013d, code lost:
    
        throw new java.lang.IllegalArgumentException("The pad bits must be zeros");
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0145, code lost:
    
        throw new java.lang.IllegalArgumentException("The last unit of input does not have enough bits");
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m123733h(byte[] r20, byte[] r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.p385io.encoding.Base64.m123733h(byte[], byte[], int, int, int):int");
    }

    /* renamed from: i */
    public final int m123734i(@NotNull byte[] source, int startIndex, int endIndex) {
        Intrinsics.checkNotNullParameter(source, "source");
        int i14 = endIndex - startIndex;
        if (i14 == 0) {
            return 0;
        }
        if (i14 == 1) {
            throw new IllegalArgumentException("Input should have at least 2 symbols for Base64 decoding, startIndex: " + startIndex + ", endIndex: " + endIndex);
        }
        if (this.isMimeScheme) {
            while (true) {
                if (startIndex >= endIndex) {
                    break;
                }
                int i15 = Base64Kt.f160257b[source[startIndex] & 255];
                if (i15 < 0) {
                    if (i15 == -2) {
                        i14 -= endIndex - startIndex;
                        break;
                    }
                    i14--;
                }
                startIndex++;
            }
        } else if (source[endIndex - 1] == 61) {
            i14 = source[endIndex + (-2)] == 61 ? i14 - 2 : i14 - 1;
        }
        return (int) ((i14 * 6) / 8);
    }

    /* renamed from: j */
    public final int m123735j(byte[] source, int padIndex, int endIndex, int byteStart) {
        if (byteStart == -8) {
            throw new IllegalArgumentException("Redundant pad character at index " + padIndex);
        }
        if (byteStart == -6) {
            m123729b(padIndex);
            return padIndex + 1;
        }
        if (byteStart != -4) {
            if (byteStart == -2) {
                return padIndex + 1;
            }
            throw new IllegalStateException("Unreachable");
        }
        m123729b(padIndex);
        int iM123736k = m123736k(source, padIndex + 1, endIndex);
        if (iM123736k != endIndex && source[iM123736k] == 61) {
            return iM123736k + 1;
        }
        throw new IllegalArgumentException("Missing one pad character at index " + iM123736k);
    }

    /* renamed from: k */
    public final int m123736k(byte[] source, int startIndex, int endIndex) {
        if (!this.isMimeScheme) {
            return startIndex;
        }
        while (startIndex < endIndex) {
            if (Base64Kt.f160257b[source[startIndex] & 255] != -1) {
                break;
            }
            startIndex++;
        }
        return startIndex;
    }

    public Base64(boolean z14, boolean z15, PaddingOption paddingOption) {
        this.isUrlSafe = z14;
        this.isMimeScheme = z15;
        this.paddingOption = paddingOption;
        if (z14 && z15) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }
}
