package p283h9;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import okhttp3.internal.p482ws.RealWebSocket;
import okio.BufferedSource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import p615t9.C71914l;

/* compiled from: DecodeUtils.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007\"\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007¨\u0006\u000b"}, m122960d2 = {"Lh9/f;", "Lokio/BufferedSource;", "source", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lh9/f;Lokio/BufferedSource;)Z", "Lokio/ByteString;", "Lokio/ByteString;", "SVG_TAG", "b", "LEFT_ANGLE_BRACKET", "coil-svg_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
/* renamed from: h9.v */
/* loaded from: classes12.dex */
public final class C31571v {

    /* renamed from: a */
    @NotNull
    public static final ByteString f118594a;

    /* renamed from: b */
    @NotNull
    public static final ByteString f118595b;

    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        f118594a = companion.encodeUtf8("<svg");
        f118595b = companion.encodeUtf8("<");
    }

    /* renamed from: a */
    public static final boolean m93796a(@NotNull C31555f c31555f, @NotNull BufferedSource bufferedSource) {
        return bufferedSource.rangeEquals(0L, f118595b) && C71914l.m224455a(bufferedSource, f118594a, 0L, RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) != -1;
    }
}
