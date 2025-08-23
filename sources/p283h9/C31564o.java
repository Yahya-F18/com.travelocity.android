package p283h9;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import okio.BufferedSource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* compiled from: DecodeUtils.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\u0005\u001a\u0019\u0010\t\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\u0005\"\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000b\"\u0014\u0010\u0010\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000b\"\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000b\"\u0014\u0010\u0014\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000b\"\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000b\"\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lh9/f;", "Lokio/BufferedSource;", "source", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lh9/f;Lokio/BufferedSource;)Z", "e", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lokio/ByteString;", "Lokio/ByteString;", "GIF_HEADER_87A", "GIF_HEADER_89A", "WEBP_HEADER_RIFF", "WEBP_HEADER_WEBP", "WEBP_HEADER_VPX8", PhoneLaunchActivity.TAG, "HEIF_HEADER_FTYP", "g", "HEIF_HEADER_MSF1", "h", "HEIF_HEADER_HEVC", "i", "HEIF_HEADER_HEVX", "coil-gif_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
/* renamed from: h9.o */
/* loaded from: classes12.dex */
public final class C31564o {

    /* renamed from: a */
    @NotNull
    public static final ByteString f118554a;

    /* renamed from: b */
    @NotNull
    public static final ByteString f118555b;

    /* renamed from: c */
    @NotNull
    public static final ByteString f118556c;

    /* renamed from: d */
    @NotNull
    public static final ByteString f118557d;

    /* renamed from: e */
    @NotNull
    public static final ByteString f118558e;

    /* renamed from: f */
    @NotNull
    public static final ByteString f118559f;

    /* renamed from: g */
    @NotNull
    public static final ByteString f118560g;

    /* renamed from: h */
    @NotNull
    public static final ByteString f118561h;

    /* renamed from: i */
    @NotNull
    public static final ByteString f118562i;

    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        f118554a = companion.encodeUtf8("GIF87a");
        f118555b = companion.encodeUtf8("GIF89a");
        f118556c = companion.encodeUtf8("RIFF");
        f118557d = companion.encodeUtf8("WEBP");
        f118558e = companion.encodeUtf8("VP8X");
        f118559f = companion.encodeUtf8("ftyp");
        f118560g = companion.encodeUtf8("msf1");
        f118561h = companion.encodeUtf8("hevc");
        f118562i = companion.encodeUtf8("hevx");
    }

    /* renamed from: a */
    public static final boolean m93769a(@NotNull C31555f c31555f, @NotNull BufferedSource bufferedSource) {
        if (m93772d(c31555f, bufferedSource)) {
            return bufferedSource.rangeEquals(8L, f118560g) || bufferedSource.rangeEquals(8L, f118561h) || bufferedSource.rangeEquals(8L, f118562i);
        }
        return false;
    }

    /* renamed from: b */
    public static final boolean m93770b(@NotNull C31555f c31555f, @NotNull BufferedSource bufferedSource) {
        return m93773e(c31555f, bufferedSource) && bufferedSource.rangeEquals(12L, f118558e) && bufferedSource.request(17L) && ((byte) (bufferedSource.getBuffer().getByte(16L) & 2)) > 0;
    }

    /* renamed from: c */
    public static final boolean m93771c(@NotNull C31555f c31555f, @NotNull BufferedSource bufferedSource) {
        return bufferedSource.rangeEquals(0L, f118555b) || bufferedSource.rangeEquals(0L, f118554a);
    }

    /* renamed from: d */
    public static final boolean m93772d(@NotNull C31555f c31555f, @NotNull BufferedSource bufferedSource) {
        return bufferedSource.rangeEquals(4L, f118559f);
    }

    /* renamed from: e */
    public static final boolean m93773e(@NotNull C31555f c31555f, @NotNull BufferedSource bufferedSource) {
        return bufferedSource.rangeEquals(0L, f118556c) && bufferedSource.rangeEquals(8L, f118557d);
    }
}
