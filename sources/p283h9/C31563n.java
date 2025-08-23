package p283h9;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.ranges.C41123b;
import okio.Buffer;
import okio.ByteString;
import okio.ForwardingSource;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* compiled from: FrameDelayRewritingSource.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m122960d2 = {"Lh9/n;", "Lokio/ForwardingSource;", "Lokio/Source;", "delegate", "<init>", "(Lokio/Source;)V", "Lokio/ByteString;", "bytes", "", "indexOf", "(Lokio/ByteString;)J", "byteCount", "", ReqResponseLog.KEY_REQUEST, "(J)Z", "Lokio/Buffer;", "sink", "read", "(Lokio/Buffer;J)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "Lokio/Buffer;", "buffer", "e", "coil-gif_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: h9.n */
/* loaded from: classes12.dex */
public final class C31563n extends ForwardingSource {

    /* renamed from: f */
    @Deprecated
    @NotNull
    public static final ByteString f118552f = ByteString.INSTANCE.decodeHex("0021F904");

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Buffer buffer;

    public C31563n(@NotNull Source source) {
        super(source);
        this.buffer = new Buffer();
    }

    private final long indexOf(ByteString bytes) {
        long jIndexOf = -1;
        while (true) {
            jIndexOf = this.buffer.indexOf(bytes.getByte(0), jIndexOf + 1);
            if (jIndexOf == -1 || (request(bytes.size()) && this.buffer.rangeEquals(jIndexOf, bytes))) {
                break;
            }
        }
        return jIndexOf;
    }

    private final boolean request(long byteCount) {
        if (this.buffer.size() >= byteCount) {
            return true;
        }
        long size = byteCount - this.buffer.size();
        return super.read(this.buffer, size) == size;
    }

    /* renamed from: a */
    public final long m93768a(Buffer sink, long byteCount) {
        return C41123b.m123970h(this.buffer.read(sink, byteCount), 0L);
    }

    @Override // okio.ForwardingSource, okio.Source
    public long read(@NotNull Buffer sink, long byteCount) throws EOFException {
        request(byteCount);
        if (this.buffer.size() == 0) {
            return byteCount == 0 ? 0L : -1L;
        }
        long jM93768a = 0;
        while (true) {
            long jIndexOf = indexOf(f118552f);
            if (jIndexOf == -1) {
                break;
            }
            jM93768a += m93768a(sink, jIndexOf + 4);
            if (request(5L) && this.buffer.getByte(4L) == 0 && (((UByte.m122993b(this.buffer.getByte(2L)) & 255) << 8) | (UByte.m122993b(this.buffer.getByte(1L)) & 255)) < 2) {
                sink.writeByte((int) this.buffer.getByte(0L));
                sink.writeByte(10);
                sink.writeByte(0);
                this.buffer.skip(3L);
            }
        }
        if (jM93768a < byteCount) {
            jM93768a += m93768a(sink, byteCount - jM93768a);
        }
        if (jM93768a == 0) {
            return -1L;
        }
        return jM93768a;
    }
}
