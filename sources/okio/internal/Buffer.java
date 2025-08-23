package okio.internal;

import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import io.ably.lib.transport.Defaults;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.connection.RealConnection;
import okio.Buffer;
import okio.ByteString;
import okio.C90427SegmentedByteString;
import okio.Options;
import okio.Segment;
import okio.SegmentPool;
import okio.SegmentedByteString;
import okio.Sink;
import okio.Source;
import okio.Utf8;
import okio._JvmPlatformKt;
import org.jetbrains.annotations.NotNull;
import org.msgpack.core.MessagePack;

/* compiled from: Buffer.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0000\u001a\r\u0010\u0013\u001a\u00020\u0014*\u00020\u0015H\u0080\b\u001a\r\u0010\u0016\u001a\u00020\u0014*\u00020\u0017H\u0080\b\u001a\r\u0010\u0018\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\r\u0010\u0019\u001a\u00020\u0015*\u00020\u0015H\u0080\b\u001a%\u0010\u001a\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\u0017\u0010\u001e\u001a\u00020\f*\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0080\b\u001a\u0015\u0010!\u001a\u00020\u0007*\u00020\u00172\u0006\u0010\"\u001a\u00020\nH\u0080\b\u001a\u0015\u0010#\u001a\u00020$*\u00020\u00152\u0006\u0010%\u001a\u00020\u0007H\u0080\b\u001a\r\u0010&\u001a\u00020\n*\u00020\u0015H\u0080\b\u001a%\u0010'\u001a\u00020\u0007*\u00020\u00152\u0006\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0007H\u0080\b\u001a\u001d\u0010'\u001a\u00020\u0007*\u00020\u00152\u0006\u0010\u0010\u001a\u00020+2\u0006\u0010)\u001a\u00020\u0007H\u0080\b\u001a\u001d\u0010,\u001a\u00020\u0007*\u00020\u00152\u0006\u0010-\u001a\u00020+2\u0006\u0010)\u001a\u00020\u0007H\u0080\b\u001a\r\u0010.\u001a\u00020\n*\u00020\u0017H\u0080\b\u001a-\u0010/\u001a\u00020\f*\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020+2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u0015\u00100\u001a\u00020\n*\u00020\u00152\u0006\u00101\u001a\u00020\u0001H\u0080\b\u001a%\u00100\u001a\u00020\n*\u00020\u00152\u0006\u00101\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u001d\u00100\u001a\u00020\u0007*\u00020\u00152\u0006\u00101\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\u0015\u00102\u001a\u00020\u0007*\u00020\u00152\u0006\u00101\u001a\u000203H\u0080\b\u001a\u0014\u00104\u001a\u00020\u0017*\u00020\u00152\u0006\u00105\u001a\u00020\u0017H\u0000\u001a\r\u00106\u001a\u00020$*\u00020\u0015H\u0080\b\u001a\r\u00107\u001a\u00020\u0001*\u00020\u0015H\u0080\b\u001a\u0015\u00107\u001a\u00020\u0001*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u00108\u001a\u00020+*\u00020\u0015H\u0080\b\u001a\u0015\u00108\u001a\u00020+*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u00109\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\u0015\u0010:\u001a\u00020\u0014*\u00020\u00152\u0006\u00101\u001a\u00020\u0001H\u0080\b\u001a\u001d\u0010:\u001a\u00020\u0014*\u00020\u00152\u0006\u00101\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u0010;\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\r\u0010<\u001a\u00020\n*\u00020\u0015H\u0080\b\u001a\r\u0010=\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\r\u0010>\u001a\u00020?*\u00020\u0015H\u0080\b\u001a\u0014\u0010@\u001a\u00020\u0017*\u00020\u00152\u0006\u00105\u001a\u00020\u0017H\u0000\u001a\u0015\u0010A\u001a\u00020B*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u0010C\u001a\u00020\n*\u00020\u0015H\u0080\b\u001a\u000f\u0010D\u001a\u0004\u0018\u00010B*\u00020\u0015H\u0080\b\u001a\u0015\u0010E\u001a\u00020B*\u00020\u00152\u0006\u0010F\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010G\u001a\u00020\u0007*\u00020\u00172\u0006\u0010H\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010I\u001a\u00020\n*\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010J\u001a\u00020\n*\u00020\u00152\u0006\u0010K\u001a\u00020LH\u0080\b\u001a\u0015\u0010M\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u0010N\u001a\u00020+*\u00020\u0015H\u0080\b\u001a\u0015\u0010N\u001a\u00020+*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u0015\u0010O\u001a\u00020\u000e*\u00020\u00152\u0006\u0010P\u001a\u00020\nH\u0080\b\u001a\u0015\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010R\u001a\u00020\u0001H\u0080\b\u001a%\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010R\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u001d\u0010Q\u001a\u00020\u0014*\u00020\u00152\u0006\u0010R\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a)\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010S\u001a\u00020+2\b\b\u0002\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u001d\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010R\u001a\u00020T2\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010U\u001a\u00020\u0007*\u00020\u00152\u0006\u0010R\u001a\u00020TH\u0080\b\u001a\u0015\u0010V\u001a\u00020\u0015*\u00020\u00152\u0006\u0010(\u001a\u00020\nH\u0080\b\u001a\u0015\u0010W\u001a\u00020\u0015*\u00020\u00152\u0006\u0010X\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010Y\u001a\u00020\u0015*\u00020\u00152\u0006\u0010X\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010Z\u001a\u00020\u0015*\u00020\u00152\u0006\u0010[\u001a\u00020\nH\u0080\b\u001a\u0015\u0010\\\u001a\u00020\u0015*\u00020\u00152\u0006\u0010X\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010]\u001a\u00020\u0015*\u00020\u00152\u0006\u0010^\u001a\u00020\nH\u0080\b\u001a%\u0010_\u001a\u00020\u0015*\u00020\u00152\u0006\u0010`\u001a\u00020B2\u0006\u0010a\u001a\u00020\n2\u0006\u0010b\u001a\u00020\nH\u0080\b\u001a\u0015\u0010c\u001a\u00020\u0015*\u00020\u00152\u0006\u0010d\u001a\u00020\nH\u0080\b\u001a\u0014\u0010e\u001a\u00020B*\u00020\u00152\u0006\u0010f\u001a\u00020\u0007H\u0000\u001a?\u0010g\u001a\u0002Hh\"\u0004\b\u0000\u0010h*\u00020\u00152\u0006\u0010)\u001a\u00020\u00072\u001a\u0010i\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002Hh0jH\u0080\bø\u0001\u0000¢\u0006\u0002\u0010k\u001a\u001e\u0010l\u001a\u00020\n*\u00020\u00152\u0006\u0010K\u001a\u00020L2\b\b\u0002\u0010m\u001a\u00020\fH\u0000\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\nX\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006n"}, m122960d2 = {"HEX_DIGIT_BYTES", "", "getHEX_DIGIT_BYTES$annotations", "()V", "getHEX_DIGIT_BYTES", "()[B", "OVERFLOW_DIGIT_START", "", "OVERFLOW_ZONE", "SEGMENTING_THRESHOLD", "", "rangeEquals", "", "segment", "Lokio/Segment;", "segmentPos", "bytes", "bytesOffset", "bytesLimit", "commonClear", "", "Lokio/Buffer;", "commonClose", "Lokio/Buffer$UnsafeCursor;", "commonCompleteSegmentByteCount", "commonCopy", "commonCopyTo", "out", "offset", "byteCount", "commonEquals", "other", "", "commonExpandBuffer", "minByteCount", "commonGet", "", "pos", "commonHashCode", "commonIndexOf", "b", "fromIndex", "toIndex", "Lokio/ByteString;", "commonIndexOfElement", "targetBytes", "commonNext", "commonRangeEquals", "commonRead", "sink", "commonReadAll", "Lokio/Sink;", "commonReadAndWriteUnsafe", "unsafeCursor", "commonReadByte", "commonReadByteArray", "commonReadByteString", "commonReadDecimalLong", "commonReadFully", "commonReadHexadecimalUnsignedLong", "commonReadInt", "commonReadLong", "commonReadShort", "", "commonReadUnsafe", "commonReadUtf8", "", "commonReadUtf8CodePoint", "commonReadUtf8Line", "commonReadUtf8LineStrict", "limit", "commonResizeBuffer", "newSize", "commonSeek", "commonSelect", UrlParamsAndKeys.optionsParam, "Lokio/Options;", "commonSkip", "commonSnapshot", "commonWritableSegment", "minimumCapacity", "commonWrite", "source", "byteString", "Lokio/Source;", "commonWriteAll", "commonWriteByte", "commonWriteDecimalLong", Defaults.ABLY_VERSION_PARAM, "commonWriteHexadecimalUnsignedLong", "commonWriteInt", "i", "commonWriteLong", "commonWriteShort", "s", "commonWriteUtf8", "string", "beginIndex", "endIndex", "commonWriteUtf8CodePoint", "codePoint", "readUtf8Line", "newline", "seek", "T", "lambda", "Lkotlin/Function2;", "(Lokio/Buffer;JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "selectPrefix", "selectTruncated", "okio"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: okio.internal.-Buffer, reason: invalid class name */
/* loaded from: classes11.dex */
public final class Buffer {

    @NotNull
    private static final byte[] HEX_DIGIT_BYTES = _JvmPlatformKt.asUtf8ToByteArray("0123456789abcdef");
    public static final long OVERFLOW_DIGIT_START = -7;
    public static final long OVERFLOW_ZONE = -922337203685477580L;
    public static final int SEGMENTING_THRESHOLD = 4096;

    public static final void commonClear(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        buffer.skip(buffer.size());
    }

    public static final void commonClose(@NotNull Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "<this>");
        if (unsafeCursor.buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        unsafeCursor.buffer = null;
        unsafeCursor.setSegment$okio(null);
        unsafeCursor.offset = -1L;
        unsafeCursor.data = null;
        unsafeCursor.start = -1;
        unsafeCursor.end = -1;
    }

    public static final long commonCompleteSegmentByteCount(@NotNull okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        long size = buffer.size();
        if (size == 0) {
            return 0L;
        }
        Segment segment = buffer.head;
        Intrinsics.m123812g(segment);
        Segment segment2 = segment.prev;
        Intrinsics.m123812g(segment2);
        return (segment2.limit >= 8192 || !segment2.owner) ? size : size - (r2 - segment2.pos);
    }

    @NotNull
    public static final okio.Buffer commonCopy(@NotNull okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        okio.Buffer buffer2 = new okio.Buffer();
        if (buffer.size() == 0) {
            return buffer2;
        }
        Segment segment = buffer.head;
        Intrinsics.m123812g(segment);
        Segment segmentSharedCopy = segment.sharedCopy();
        buffer2.head = segmentSharedCopy;
        segmentSharedCopy.prev = segmentSharedCopy;
        segmentSharedCopy.next = segmentSharedCopy;
        for (Segment segment2 = segment.next; segment2 != segment; segment2 = segment2.next) {
            Segment segment3 = segmentSharedCopy.prev;
            Intrinsics.m123812g(segment3);
            Intrinsics.m123812g(segment2);
            segment3.push(segment2.sharedCopy());
        }
        buffer2.setSize$okio(buffer.size());
        return buffer2;
    }

    @NotNull
    public static final okio.Buffer commonCopyTo(@NotNull okio.Buffer buffer, @NotNull okio.Buffer out, long j14, long j15) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        long j16 = j14;
        SegmentedByteString.checkOffsetAndCount(buffer.size(), j16, j15);
        if (j15 != 0) {
            out.setSize$okio(out.size() + j15);
            Segment segment = buffer.head;
            while (true) {
                Intrinsics.m123812g(segment);
                int i14 = segment.limit;
                int i15 = segment.pos;
                if (j16 < i14 - i15) {
                    break;
                }
                j16 -= i14 - i15;
                segment = segment.next;
            }
            Segment segment2 = segment;
            long j17 = j15;
            while (j17 > 0) {
                Intrinsics.m123812g(segment2);
                Segment segmentSharedCopy = segment2.sharedCopy();
                int i16 = segmentSharedCopy.pos + ((int) j16);
                segmentSharedCopy.pos = i16;
                segmentSharedCopy.limit = Math.min(i16 + ((int) j17), segmentSharedCopy.limit);
                Segment segment3 = out.head;
                if (segment3 == null) {
                    segmentSharedCopy.prev = segmentSharedCopy;
                    segmentSharedCopy.next = segmentSharedCopy;
                    out.head = segmentSharedCopy;
                } else {
                    Intrinsics.m123812g(segment3);
                    Segment segment4 = segment3.prev;
                    Intrinsics.m123812g(segment4);
                    segment4.push(segmentSharedCopy);
                }
                j17 -= segmentSharedCopy.limit - segmentSharedCopy.pos;
                segment2 = segment2.next;
                j16 = 0;
            }
        }
        return buffer;
    }

    public static final boolean commonEquals(@NotNull okio.Buffer buffer, Object obj) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer == obj) {
            return true;
        }
        if (!(obj instanceof okio.Buffer)) {
            return false;
        }
        okio.Buffer buffer2 = (okio.Buffer) obj;
        if (buffer.size() != buffer2.size()) {
            return false;
        }
        if (buffer.size() == 0) {
            return true;
        }
        Segment segment = buffer.head;
        Intrinsics.m123812g(segment);
        Segment segment2 = buffer2.head;
        Intrinsics.m123812g(segment2);
        int i14 = segment.pos;
        int i15 = segment2.pos;
        long j14 = 0;
        while (j14 < buffer.size()) {
            long jMin = Math.min(segment.limit - i14, segment2.limit - i15);
            long j15 = 0;
            while (j15 < jMin) {
                int i16 = i14 + 1;
                int i17 = i15 + 1;
                if (segment.data[i14] != segment2.data[i15]) {
                    return false;
                }
                j15++;
                i14 = i16;
                i15 = i17;
            }
            if (i14 == segment.limit) {
                segment = segment.next;
                Intrinsics.m123812g(segment);
                i14 = segment.pos;
            }
            if (i15 == segment2.limit) {
                segment2 = segment2.next;
                Intrinsics.m123812g(segment2);
                i15 = segment2.pos;
            }
            j14 += jMin;
        }
        return true;
    }

    public static final long commonExpandBuffer(@NotNull Buffer.UnsafeCursor unsafeCursor, int i14) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "<this>");
        if (i14 <= 0) {
            throw new IllegalArgumentException(("minByteCount <= 0: " + i14).toString());
        }
        if (i14 > 8192) {
            throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + i14).toString());
        }
        okio.Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!unsafeCursor.readWrite) {
            throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
        }
        long size = buffer.size();
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i14);
        int i15 = 8192 - segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = Segment.SIZE;
        long j14 = i15;
        buffer.setSize$okio(size + j14);
        unsafeCursor.setSegment$okio(segmentWritableSegment$okio);
        unsafeCursor.offset = size;
        unsafeCursor.data = segmentWritableSegment$okio.data;
        unsafeCursor.start = 8192 - i15;
        unsafeCursor.end = Segment.SIZE;
        return j14;
    }

    public static final byte commonGet(@NotNull okio.Buffer buffer, long j14) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        SegmentedByteString.checkOffsetAndCount(buffer.size(), j14, 1L);
        Segment segment = buffer.head;
        if (segment == null) {
            Intrinsics.m123812g(null);
            throw null;
        }
        if (buffer.size() - j14 < j14) {
            long size = buffer.size();
            while (size > j14) {
                segment = segment.prev;
                Intrinsics.m123812g(segment);
                size -= segment.limit - segment.pos;
            }
            Intrinsics.m123812g(segment);
            return segment.data[(int) ((segment.pos + j14) - size)];
        }
        long j15 = 0;
        while (true) {
            long j16 = (segment.limit - segment.pos) + j15;
            if (j16 > j14) {
                Intrinsics.m123812g(segment);
                return segment.data[(int) ((segment.pos + j14) - j15)];
            }
            segment = segment.next;
            Intrinsics.m123812g(segment);
            j15 = j16;
        }
    }

    public static final int commonHashCode(@NotNull okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Segment segment = buffer.head;
        if (segment == null) {
            return 0;
        }
        int i14 = 1;
        do {
            int i15 = segment.limit;
            for (int i16 = segment.pos; i16 < i15; i16++) {
                i14 = (i14 * 31) + segment.data[i16];
            }
            segment = segment.next;
            Intrinsics.m123812g(segment);
        } while (segment != buffer.head);
        return i14;
    }

    public static final long commonIndexOf(@NotNull okio.Buffer buffer, byte b14, long j14, long j15) {
        Segment segment;
        int i14;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        long size = 0;
        if (0 > j14 || j14 > j15) {
            throw new IllegalArgumentException(("size=" + buffer.size() + " fromIndex=" + j14 + " toIndex=" + j15).toString());
        }
        if (j15 > buffer.size()) {
            j15 = buffer.size();
        }
        if (j14 == j15 || (segment = buffer.head) == null) {
            return -1L;
        }
        if (buffer.size() - j14 < j14) {
            size = buffer.size();
            while (size > j14) {
                segment = segment.prev;
                Intrinsics.m123812g(segment);
                size -= segment.limit - segment.pos;
            }
            while (size < j15) {
                byte[] bArr = segment.data;
                int iMin = (int) Math.min(segment.limit, (segment.pos + j15) - size);
                i14 = (int) ((segment.pos + j14) - size);
                while (i14 < iMin) {
                    if (bArr[i14] != b14) {
                        i14++;
                    }
                }
                size += segment.limit - segment.pos;
                segment = segment.next;
                Intrinsics.m123812g(segment);
                j14 = size;
            }
            return -1L;
        }
        while (true) {
            long j16 = (segment.limit - segment.pos) + size;
            if (j16 > j14) {
                break;
            }
            segment = segment.next;
            Intrinsics.m123812g(segment);
            size = j16;
        }
        while (size < j15) {
            byte[] bArr2 = segment.data;
            int iMin2 = (int) Math.min(segment.limit, (segment.pos + j15) - size);
            i14 = (int) ((segment.pos + j14) - size);
            while (i14 < iMin2) {
                if (bArr2[i14] != b14) {
                    i14++;
                }
            }
            size += segment.limit - segment.pos;
            segment = segment.next;
            Intrinsics.m123812g(segment);
            j14 = size;
        }
        return -1L;
        return (i14 - segment.pos) + size;
    }

    public static final long commonIndexOfElement(@NotNull okio.Buffer buffer, @NotNull ByteString targetBytes, long j14) {
        int i14;
        int i15;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        long size = 0;
        if (j14 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j14).toString());
        }
        Segment segment = buffer.head;
        if (segment == null) {
            return -1L;
        }
        if (buffer.size() - j14 < j14) {
            size = buffer.size();
            while (size > j14) {
                segment = segment.prev;
                Intrinsics.m123812g(segment);
                size -= segment.limit - segment.pos;
            }
            if (targetBytes.size() == 2) {
                byte b14 = targetBytes.getByte(0);
                byte b15 = targetBytes.getByte(1);
                while (size < buffer.size()) {
                    byte[] bArr = segment.data;
                    i14 = (int) ((segment.pos + j14) - size);
                    int i16 = segment.limit;
                    while (i14 < i16) {
                        byte b16 = bArr[i14];
                        if (b16 == b14 || b16 == b15) {
                            i15 = segment.pos;
                        } else {
                            i14++;
                        }
                    }
                    size += segment.limit - segment.pos;
                    segment = segment.next;
                    Intrinsics.m123812g(segment);
                    j14 = size;
                }
            } else {
                byte[] bArrInternalArray$okio = targetBytes.internalArray$okio();
                while (size < buffer.size()) {
                    byte[] bArr2 = segment.data;
                    i14 = (int) ((segment.pos + j14) - size);
                    int i17 = segment.limit;
                    while (i14 < i17) {
                        byte b17 = bArr2[i14];
                        for (byte b18 : bArrInternalArray$okio) {
                            if (b17 == b18) {
                                i15 = segment.pos;
                            }
                        }
                        i14++;
                    }
                    size += segment.limit - segment.pos;
                    segment = segment.next;
                    Intrinsics.m123812g(segment);
                    j14 = size;
                }
            }
            return -1L;
        }
        while (true) {
            long j15 = (segment.limit - segment.pos) + size;
            if (j15 > j14) {
                break;
            }
            segment = segment.next;
            Intrinsics.m123812g(segment);
            size = j15;
        }
        if (targetBytes.size() == 2) {
            byte b19 = targetBytes.getByte(0);
            byte b24 = targetBytes.getByte(1);
            while (size < buffer.size()) {
                byte[] bArr3 = segment.data;
                i14 = (int) ((segment.pos + j14) - size);
                int i18 = segment.limit;
                while (i14 < i18) {
                    byte b25 = bArr3[i14];
                    if (b25 == b19 || b25 == b24) {
                        i15 = segment.pos;
                    } else {
                        i14++;
                    }
                }
                size += segment.limit - segment.pos;
                segment = segment.next;
                Intrinsics.m123812g(segment);
                j14 = size;
            }
        } else {
            byte[] bArrInternalArray$okio2 = targetBytes.internalArray$okio();
            while (size < buffer.size()) {
                byte[] bArr4 = segment.data;
                i14 = (int) ((segment.pos + j14) - size);
                int i19 = segment.limit;
                while (i14 < i19) {
                    byte b26 = bArr4[i14];
                    for (byte b27 : bArrInternalArray$okio2) {
                        if (b26 == b27) {
                            i15 = segment.pos;
                        }
                    }
                    i14++;
                }
                size += segment.limit - segment.pos;
                segment = segment.next;
                Intrinsics.m123812g(segment);
                j14 = size;
            }
        }
        return -1L;
        return (i14 - i15) + size;
    }

    public static final int commonNext(@NotNull Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "<this>");
        long j14 = unsafeCursor.offset;
        okio.Buffer buffer = unsafeCursor.buffer;
        Intrinsics.m123812g(buffer);
        if (j14 == buffer.size()) {
            throw new IllegalStateException("no more bytes");
        }
        long j15 = unsafeCursor.offset;
        return unsafeCursor.seek(j15 == -1 ? 0L : j15 + (unsafeCursor.end - unsafeCursor.start));
    }

    public static final boolean commonRangeEquals(@NotNull okio.Buffer buffer, long j14, @NotNull ByteString bytes, int i14, int i15) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (j14 < 0 || i14 < 0 || i15 < 0 || buffer.size() - j14 < i15 || bytes.size() - i14 < i15) {
            return false;
        }
        for (int i16 = 0; i16 < i15; i16++) {
            if (buffer.getByte(i16 + j14) != bytes.getByte(i14 + i16)) {
                return false;
            }
        }
        return true;
    }

    public static final int commonRead(@NotNull okio.Buffer buffer, @NotNull byte[] sink) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        return buffer.read(sink, 0, sink.length);
    }

    public static final long commonReadAll(@NotNull okio.Buffer buffer, @NotNull Sink sink) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        long size = buffer.size();
        if (size > 0) {
            sink.write(buffer, size);
        }
        return size;
    }

    @NotNull
    public static final Buffer.UnsafeCursor commonReadAndWriteUnsafe(@NotNull okio.Buffer buffer, @NotNull Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        Buffer.UnsafeCursor unsafeCursorResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(unsafeCursor);
        if (unsafeCursorResolveDefaultParameter.buffer != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        unsafeCursorResolveDefaultParameter.buffer = buffer;
        unsafeCursorResolveDefaultParameter.readWrite = true;
        return unsafeCursorResolveDefaultParameter;
    }

    public static final byte commonReadByte(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        Intrinsics.m123812g(segment);
        int i14 = segment.pos;
        int i15 = segment.limit;
        int i16 = i14 + 1;
        byte b14 = segment.data[i14];
        buffer.setSize$okio(buffer.size() - 1);
        if (i16 != i15) {
            segment.pos = i16;
            return b14;
        }
        buffer.head = segment.pop();
        SegmentPool.recycle(segment);
        return b14;
    }

    @NotNull
    public static final byte[] commonReadByteArray(@NotNull okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        return buffer.readByteArray(buffer.size());
    }

    @NotNull
    public static final ByteString commonReadByteString(@NotNull okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        return buffer.readByteString(buffer.size());
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        r0 = new okio.Buffer().writeDecimalLong(r8).writeByte((int) r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r2 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        r0.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0076, code lost:
    
        throw new java.lang.NumberFormatException("Number too large: " + r0.readUtf8());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long commonReadDecimalLong(@org.jetbrains.annotations.NotNull okio.Buffer r19) throws java.io.EOFException {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.Buffer.commonReadDecimalLong(okio.Buffer):long");
    }

    public static final void commonReadFully(@NotNull okio.Buffer buffer, @NotNull byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i14 = 0;
        while (i14 < sink.length) {
            int i15 = buffer.read(sink, i14, sink.length - i14);
            if (i15 == -1) {
                throw new EOFException();
            }
            i14 += i15;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac A[EDGE_INSN: B:43:0x00ac->B:37:0x00ac BREAK  A[LOOP:0: B:5:0x0012->B:45:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long commonReadHexadecimalUnsignedLong(@org.jetbrains.annotations.NotNull okio.Buffer r14) throws java.io.EOFException {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            long r0 = r14.size()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb6
            r0 = 0
            r1 = r0
            r4 = r2
        L12:
            okio.Segment r6 = r14.head
            kotlin.jvm.internal.Intrinsics.m123812g(r6)
            byte[] r7 = r6.data
            int r8 = r6.pos
            int r9 = r6.limit
        L1d:
            if (r8 >= r9) goto L98
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L2c
            r11 = 57
            if (r10 > r11) goto L2c
            int r11 = r10 + (-48)
            goto L41
        L2c:
            r11 = 97
            if (r10 < r11) goto L37
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L37
            int r11 = r10 + (-87)
            goto L41
        L37:
            r11 = 65
            if (r10 < r11) goto L79
            r11 = 70
            if (r10 > r11) goto L79
            int r11 = r10 + (-55)
        L41:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L51
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L1d
        L51:
            okio.Buffer r14 = new okio.Buffer
            r14.<init>()
            okio.Buffer r14 = r14.writeHexadecimalUnsignedLong(r4)
            okio.Buffer r14 = r14.writeByte(r10)
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Number too large: "
            r1.append(r2)
            java.lang.String r14 = r14.readUtf8()
            r1.append(r14)
            java.lang.String r14 = r1.toString()
            r0.<init>(r14)
            throw r0
        L79:
            if (r0 == 0) goto L7d
            r1 = 1
            goto L98
        L7d:
            java.lang.NumberFormatException r14 = new java.lang.NumberFormatException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            r0.append(r1)
            java.lang.String r1 = okio.SegmentedByteString.toHexString(r10)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
        L98:
            if (r8 != r9) goto La4
            okio.Segment r7 = r6.pop()
            r14.head = r7
            okio.SegmentPool.recycle(r6)
            goto La6
        La4:
            r6.pos = r8
        La6:
            if (r1 != 0) goto Lac
            okio.Segment r6 = r14.head
            if (r6 != 0) goto L12
        Lac:
            long r1 = r14.size()
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.setSize$okio(r1)
            return r4
        Lb6:
            java.io.EOFException r14 = new java.io.EOFException
            r14.<init>()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.Buffer.commonReadHexadecimalUnsignedLong(okio.Buffer):long");
    }

    public static final int commonReadInt(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() < 4) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        Intrinsics.m123812g(segment);
        int i14 = segment.pos;
        int i15 = segment.limit;
        if (i15 - i14 < 4) {
            return (buffer.readByte() & 255) | ((buffer.readByte() & 255) << 24) | ((buffer.readByte() & 255) << 16) | ((buffer.readByte() & 255) << 8);
        }
        byte[] bArr = segment.data;
        int i16 = i14 + 3;
        int i17 = ((bArr[i14 + 1] & 255) << 16) | ((bArr[i14] & 255) << 24) | ((bArr[i14 + 2] & 255) << 8);
        int i18 = i14 + 4;
        int i19 = (bArr[i16] & 255) | i17;
        buffer.setSize$okio(buffer.size() - 4);
        if (i18 != i15) {
            segment.pos = i18;
            return i19;
        }
        buffer.head = segment.pop();
        SegmentPool.recycle(segment);
        return i19;
    }

    public static final long commonReadLong(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() < 8) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        Intrinsics.m123812g(segment);
        int i14 = segment.pos;
        int i15 = segment.limit;
        if (i15 - i14 < 8) {
            return ((buffer.readInt() & 4294967295L) << 32) | (4294967295L & buffer.readInt());
        }
        byte[] bArr = segment.data;
        int i16 = i14 + 7;
        long j14 = ((bArr[i14] & 255) << 56) | ((bArr[i14 + 1] & 255) << 48) | ((bArr[i14 + 2] & 255) << 40) | ((bArr[i14 + 3] & 255) << 32) | ((bArr[i14 + 4] & 255) << 24) | ((bArr[i14 + 5] & 255) << 16) | ((bArr[i14 + 6] & 255) << 8);
        int i17 = i14 + 8;
        long j15 = j14 | (bArr[i16] & 255);
        buffer.setSize$okio(buffer.size() - 8);
        if (i17 != i15) {
            segment.pos = i17;
            return j15;
        }
        buffer.head = segment.pop();
        SegmentPool.recycle(segment);
        return j15;
    }

    public static final short commonReadShort(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() < 2) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        Intrinsics.m123812g(segment);
        int i14 = segment.pos;
        int i15 = segment.limit;
        if (i15 - i14 < 2) {
            return (short) ((buffer.readByte() & 255) | ((buffer.readByte() & 255) << 8));
        }
        byte[] bArr = segment.data;
        int i16 = i14 + 1;
        int i17 = (bArr[i14] & 255) << 8;
        int i18 = i14 + 2;
        int i19 = (bArr[i16] & 255) | i17;
        buffer.setSize$okio(buffer.size() - 2);
        if (i18 == i15) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i18;
        }
        return (short) i19;
    }

    @NotNull
    public static final Buffer.UnsafeCursor commonReadUnsafe(@NotNull okio.Buffer buffer, @NotNull Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        Buffer.UnsafeCursor unsafeCursorResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(unsafeCursor);
        if (unsafeCursorResolveDefaultParameter.buffer != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        unsafeCursorResolveDefaultParameter.buffer = buffer;
        unsafeCursorResolveDefaultParameter.readWrite = false;
        return unsafeCursorResolveDefaultParameter;
    }

    @NotNull
    public static final String commonReadUtf8(@NotNull okio.Buffer buffer, long j14) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j14 < 0 || j14 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j14).toString());
        }
        if (buffer.size() < j14) {
            throw new EOFException();
        }
        if (j14 == 0) {
            return "";
        }
        Segment segment = buffer.head;
        Intrinsics.m123812g(segment);
        int i14 = segment.pos;
        if (i14 + j14 > segment.limit) {
            return _Utf8Kt.commonToUtf8String$default(buffer.readByteArray(j14), 0, 0, 3, null);
        }
        int i15 = (int) j14;
        String strCommonToUtf8String = _Utf8Kt.commonToUtf8String(segment.data, i14, i14 + i15);
        segment.pos += i15;
        buffer.setSize$okio(buffer.size() - j14);
        if (segment.pos == segment.limit) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return strCommonToUtf8String;
    }

    public static final int commonReadUtf8CodePoint(@NotNull okio.Buffer buffer) throws EOFException {
        int i14;
        int i15;
        int i16;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        byte b14 = buffer.getByte(0L);
        if ((b14 & 128) == 0) {
            i14 = b14 & Byte.MAX_VALUE;
            i16 = 0;
            i15 = 1;
        } else if ((b14 & MessagePack.Code.NEGFIXINT_PREFIX) == 192) {
            i14 = b14 & 31;
            i15 = 2;
            i16 = 128;
        } else if ((b14 & 240) == 224) {
            i14 = b14 & 15;
            i15 = 3;
            i16 = 2048;
        } else {
            if ((b14 & 248) != 240) {
                buffer.skip(1L);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i14 = b14 & 7;
            i15 = 4;
            i16 = 65536;
        }
        long j14 = i15;
        if (buffer.size() < j14) {
            throw new EOFException("size < " + i15 + ": " + buffer.size() + " (to read code point prefixed 0x" + SegmentedByteString.toHexString(b14) + ')');
        }
        for (int i17 = 1; i17 < i15; i17++) {
            long j15 = i17;
            byte b15 = buffer.getByte(j15);
            if ((b15 & MessagePack.Code.NIL) != 128) {
                buffer.skip(j15);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i14 = (i14 << 6) | (b15 & Utf8.REPLACEMENT_BYTE);
        }
        buffer.skip(j14);
        return i14 > 1114111 ? Utf8.REPLACEMENT_CODE_POINT : ((55296 > i14 || i14 >= 57344) && i14 >= i16) ? i14 : Utf8.REPLACEMENT_CODE_POINT;
    }

    public static final String commonReadUtf8Line(@NotNull okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        long jIndexOf = buffer.indexOf((byte) 10);
        if (jIndexOf != -1) {
            return readUtf8Line(buffer, jIndexOf);
        }
        if (buffer.size() != 0) {
            return buffer.readUtf8(buffer.size());
        }
        return null;
    }

    @NotNull
    public static final String commonReadUtf8LineStrict(@NotNull okio.Buffer buffer, long j14) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j14 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j14).toString());
        }
        long j15 = j14 != Long.MAX_VALUE ? j14 + 1 : Long.MAX_VALUE;
        long jIndexOf = buffer.indexOf((byte) 10, 0L, j15);
        if (jIndexOf != -1) {
            return readUtf8Line(buffer, jIndexOf);
        }
        if (j15 < buffer.size() && buffer.getByte(j15 - 1) == 13 && buffer.getByte(j15) == 10) {
            return readUtf8Line(buffer, j15);
        }
        okio.Buffer buffer2 = new okio.Buffer();
        buffer.copyTo(buffer2, 0L, Math.min(32, buffer.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(buffer.size(), j14) + " content=" + buffer2.readByteString().hex() + (char) 8230);
    }

    public static final long commonResizeBuffer(@NotNull Buffer.UnsafeCursor unsafeCursor, long j14) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "<this>");
        okio.Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!unsafeCursor.readWrite) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
        }
        long size = buffer.size();
        if (j14 <= size) {
            if (j14 < 0) {
                throw new IllegalArgumentException(("newSize < 0: " + j14).toString());
            }
            long j15 = size - j14;
            while (true) {
                if (j15 <= 0) {
                    break;
                }
                Segment segment = buffer.head;
                Intrinsics.m123812g(segment);
                Segment segment2 = segment.prev;
                Intrinsics.m123812g(segment2);
                int i14 = segment2.limit;
                long j16 = i14 - segment2.pos;
                if (j16 > j15) {
                    segment2.limit = i14 - ((int) j15);
                    break;
                }
                buffer.head = segment2.pop();
                SegmentPool.recycle(segment2);
                j15 -= j16;
            }
            unsafeCursor.setSegment$okio(null);
            unsafeCursor.offset = j14;
            unsafeCursor.data = null;
            unsafeCursor.start = -1;
            unsafeCursor.end = -1;
        } else if (j14 > size) {
            long j17 = j14 - size;
            boolean z14 = true;
            while (j17 > 0) {
                Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
                int iMin = (int) Math.min(j17, 8192 - segmentWritableSegment$okio.limit);
                segmentWritableSegment$okio.limit += iMin;
                j17 -= iMin;
                if (z14) {
                    unsafeCursor.setSegment$okio(segmentWritableSegment$okio);
                    unsafeCursor.offset = size;
                    unsafeCursor.data = segmentWritableSegment$okio.data;
                    int i15 = segmentWritableSegment$okio.limit;
                    unsafeCursor.start = i15 - iMin;
                    unsafeCursor.end = i15;
                    z14 = false;
                }
            }
        }
        buffer.setSize$okio(j14);
        return size;
    }

    public static final int commonSeek(@NotNull Buffer.UnsafeCursor unsafeCursor, long j14) {
        Segment segmentPush;
        Intrinsics.checkNotNullParameter(unsafeCursor, "<this>");
        okio.Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (j14 < -1 || j14 > buffer.size()) {
            throw new ArrayIndexOutOfBoundsException("offset=" + j14 + " > size=" + buffer.size());
        }
        if (j14 == -1 || j14 == buffer.size()) {
            unsafeCursor.setSegment$okio(null);
            unsafeCursor.offset = j14;
            unsafeCursor.data = null;
            unsafeCursor.start = -1;
            unsafeCursor.end = -1;
            return -1;
        }
        long size = buffer.size();
        Segment segment = buffer.head;
        long j15 = 0;
        if (unsafeCursor.getSegment() != null) {
            long j16 = unsafeCursor.offset;
            int i14 = unsafeCursor.start;
            Intrinsics.m123812g(unsafeCursor.getSegment());
            long j17 = j16 - (i14 - r9.pos);
            if (j17 > j14) {
                segmentPush = segment;
                segment = unsafeCursor.getSegment();
                size = j17;
            } else {
                segmentPush = unsafeCursor.getSegment();
                j15 = j17;
            }
        } else {
            segmentPush = segment;
        }
        if (size - j14 > j14 - j15) {
            while (true) {
                Intrinsics.m123812g(segmentPush);
                int i15 = segmentPush.limit;
                int i16 = segmentPush.pos;
                if (j14 < (i15 - i16) + j15) {
                    break;
                }
                j15 += i15 - i16;
                segmentPush = segmentPush.next;
            }
        } else {
            while (size > j14) {
                Intrinsics.m123812g(segment);
                segment = segment.prev;
                Intrinsics.m123812g(segment);
                size -= segment.limit - segment.pos;
            }
            j15 = size;
            segmentPush = segment;
        }
        if (unsafeCursor.readWrite) {
            Intrinsics.m123812g(segmentPush);
            if (segmentPush.shared) {
                Segment segmentUnsharedCopy = segmentPush.unsharedCopy();
                if (buffer.head == segmentPush) {
                    buffer.head = segmentUnsharedCopy;
                }
                segmentPush = segmentPush.push(segmentUnsharedCopy);
                Segment segment2 = segmentPush.prev;
                Intrinsics.m123812g(segment2);
                segment2.pop();
            }
        }
        unsafeCursor.setSegment$okio(segmentPush);
        unsafeCursor.offset = j14;
        Intrinsics.m123812g(segmentPush);
        unsafeCursor.data = segmentPush.data;
        int i17 = segmentPush.pos + ((int) (j14 - j15));
        unsafeCursor.start = i17;
        int i18 = segmentPush.limit;
        unsafeCursor.end = i18;
        return i18 - i17;
    }

    public static final int commonSelect(@NotNull okio.Buffer buffer, @NotNull Options options) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        int iSelectPrefix$default = selectPrefix$default(buffer, options, false, 2, null);
        if (iSelectPrefix$default == -1) {
            return -1;
        }
        buffer.skip(options.getByteStrings()[iSelectPrefix$default].size());
        return iSelectPrefix$default;
    }

    public static final void commonSkip(@NotNull okio.Buffer buffer, long j14) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        while (j14 > 0) {
            Segment segment = buffer.head;
            if (segment == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j14, segment.limit - segment.pos);
            long j15 = iMin;
            buffer.setSize$okio(buffer.size() - j15);
            j14 -= j15;
            int i14 = segment.pos + iMin;
            segment.pos = i14;
            if (i14 == segment.limit) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            }
        }
    }

    @NotNull
    public static final ByteString commonSnapshot(@NotNull okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() <= 2147483647L) {
            return buffer.snapshot((int) buffer.size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + buffer.size()).toString());
    }

    @NotNull
    public static final Segment commonWritableSegment(@NotNull okio.Buffer buffer, int i14) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (i14 < 1 || i14 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        Segment segment = buffer.head;
        if (segment != null) {
            Intrinsics.m123812g(segment);
            Segment segment2 = segment.prev;
            Intrinsics.m123812g(segment2);
            return (segment2.limit + i14 > 8192 || !segment2.owner) ? segment2.push(SegmentPool.take()) : segment2;
        }
        Segment segmentTake = SegmentPool.take();
        buffer.head = segmentTake;
        segmentTake.prev = segmentTake;
        segmentTake.next = segmentTake;
        return segmentTake;
    }

    @NotNull
    public static final okio.Buffer commonWrite(@NotNull okio.Buffer buffer, @NotNull ByteString byteString, int i14, int i15) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio(buffer, i14, i15);
        return buffer;
    }

    public static /* synthetic */ okio.Buffer commonWrite$default(okio.Buffer buffer, ByteString byteString, int i14, int i15, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i14 = 0;
        }
        if ((i16 & 4) != 0) {
            i15 = byteString.size();
        }
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio(buffer, i14, i15);
        return buffer;
    }

    public static final long commonWriteAll(@NotNull okio.Buffer buffer, @NotNull Source source) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        long j14 = 0;
        while (true) {
            long j15 = source.read(buffer, 8192L);
            if (j15 == -1) {
                return j14;
            }
            j14 += j15;
        }
    }

    @NotNull
    public static final okio.Buffer commonWriteByte(@NotNull okio.Buffer buffer, int i14) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i15 = segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = i15 + 1;
        bArr[i15] = (byte) i14;
        buffer.setSize$okio(buffer.size() + 1);
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteDecimalLong(@NotNull okio.Buffer buffer, long j14) {
        boolean z14;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j14 == 0) {
            return buffer.writeByte(48);
        }
        int i14 = 1;
        if (j14 < 0) {
            j14 = -j14;
            if (j14 < 0) {
                return buffer.writeUtf8("-9223372036854775808");
            }
            z14 = true;
        } else {
            z14 = false;
        }
        if (j14 >= 100000000) {
            i14 = j14 < 1000000000000L ? j14 < RealConnection.IDLE_CONNECTION_HEALTHY_NS ? j14 < 1000000000 ? 9 : 10 : j14 < 100000000000L ? 11 : 12 : j14 < 1000000000000000L ? j14 < 10000000000000L ? 13 : j14 < 100000000000000L ? 14 : 15 : j14 < 100000000000000000L ? j14 < 10000000000000000L ? 16 : 17 : j14 < 1000000000000000000L ? 18 : 19;
        } else if (j14 >= ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY) {
            i14 = j14 < 1000000 ? j14 < 100000 ? 5 : 6 : j14 < 10000000 ? 7 : 8;
        } else if (j14 >= 100) {
            i14 = j14 < 1000 ? 3 : 4;
        } else if (j14 >= 10) {
            i14 = 2;
        }
        if (z14) {
            i14++;
        }
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i14);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i15 = segmentWritableSegment$okio.limit + i14;
        while (j14 != 0) {
            long j15 = 10;
            i15--;
            bArr[i15] = getHEX_DIGIT_BYTES()[(int) (j14 % j15)];
            j14 /= j15;
        }
        if (z14) {
            bArr[i15 - 1] = 45;
        }
        segmentWritableSegment$okio.limit += i14;
        buffer.setSize$okio(buffer.size() + i14);
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteHexadecimalUnsignedLong(@NotNull okio.Buffer buffer, long j14) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j14 == 0) {
            return buffer.writeByte(48);
        }
        long j15 = (j14 >>> 1) | j14;
        long j16 = j15 | (j15 >>> 2);
        long j17 = j16 | (j16 >>> 4);
        long j18 = j17 | (j17 >>> 8);
        long j19 = j18 | (j18 >>> 16);
        long j24 = j19 | (j19 >>> 32);
        long j25 = j24 - ((j24 >>> 1) & 6148914691236517205L);
        long j26 = ((j25 >>> 2) & 3689348814741910323L) + (j25 & 3689348814741910323L);
        long j27 = ((j26 >>> 4) + j26) & 1085102592571150095L;
        long j28 = j27 + (j27 >>> 8);
        long j29 = j28 + (j28 >>> 16);
        int i14 = (int) ((((j29 & 63) + ((j29 >>> 32) & 63)) + 3) / 4);
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i14);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i15 = segmentWritableSegment$okio.limit;
        for (int i16 = (i15 + i14) - 1; i16 >= i15; i16--) {
            bArr[i16] = getHEX_DIGIT_BYTES()[(int) (15 & j14)];
            j14 >>>= 4;
        }
        segmentWritableSegment$okio.limit += i14;
        buffer.setSize$okio(buffer.size() + i14);
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteInt(@NotNull okio.Buffer buffer, int i14) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(4);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i15 = segmentWritableSegment$okio.limit;
        bArr[i15] = (byte) ((i14 >>> 24) & SuggestionResultType.REGION);
        bArr[i15 + 1] = (byte) ((i14 >>> 16) & SuggestionResultType.REGION);
        bArr[i15 + 2] = (byte) ((i14 >>> 8) & SuggestionResultType.REGION);
        bArr[i15 + 3] = (byte) (i14 & SuggestionResultType.REGION);
        segmentWritableSegment$okio.limit = i15 + 4;
        buffer.setSize$okio(buffer.size() + 4);
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteLong(@NotNull okio.Buffer buffer, long j14) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(8);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i14 = segmentWritableSegment$okio.limit;
        bArr[i14] = (byte) ((j14 >>> 56) & 255);
        bArr[i14 + 1] = (byte) ((j14 >>> 48) & 255);
        bArr[i14 + 2] = (byte) ((j14 >>> 40) & 255);
        bArr[i14 + 3] = (byte) ((j14 >>> 32) & 255);
        bArr[i14 + 4] = (byte) ((j14 >>> 24) & 255);
        bArr[i14 + 5] = (byte) ((j14 >>> 16) & 255);
        bArr[i14 + 6] = (byte) ((j14 >>> 8) & 255);
        bArr[i14 + 7] = (byte) (j14 & 255);
        segmentWritableSegment$okio.limit = i14 + 8;
        buffer.setSize$okio(buffer.size() + 8);
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteShort(@NotNull okio.Buffer buffer, int i14) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(2);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i15 = segmentWritableSegment$okio.limit;
        bArr[i15] = (byte) ((i14 >>> 8) & SuggestionResultType.REGION);
        bArr[i15 + 1] = (byte) (i14 & SuggestionResultType.REGION);
        segmentWritableSegment$okio.limit = i15 + 2;
        buffer.setSize$okio(buffer.size() + 2);
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteUtf8(@NotNull okio.Buffer buffer, @NotNull String string, int i14, int i15) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        if (i14 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i14).toString());
        }
        if (i15 < i14) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i15 + " < " + i14).toString());
        }
        if (i15 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i15 + " > " + string.length()).toString());
        }
        while (i14 < i15) {
            char cCharAt2 = string.charAt(i14);
            if (cCharAt2 < 128) {
                Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
                byte[] bArr = segmentWritableSegment$okio.data;
                int i16 = segmentWritableSegment$okio.limit - i14;
                int iMin = Math.min(i15, 8192 - i16);
                int i17 = i14 + 1;
                bArr[i14 + i16] = (byte) cCharAt2;
                while (true) {
                    i14 = i17;
                    if (i14 >= iMin || (cCharAt = string.charAt(i14)) >= 128) {
                        break;
                    }
                    i17 = i14 + 1;
                    bArr[i14 + i16] = (byte) cCharAt;
                }
                int i18 = segmentWritableSegment$okio.limit;
                int i19 = (i16 + i14) - i18;
                segmentWritableSegment$okio.limit = i18 + i19;
                buffer.setSize$okio(buffer.size() + i19);
            } else {
                if (cCharAt2 < 2048) {
                    Segment segmentWritableSegment$okio2 = buffer.writableSegment$okio(2);
                    byte[] bArr2 = segmentWritableSegment$okio2.data;
                    int i24 = segmentWritableSegment$okio2.limit;
                    bArr2[i24] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i24 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$okio2.limit = i24 + 2;
                    buffer.setSize$okio(buffer.size() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    Segment segmentWritableSegment$okio3 = buffer.writableSegment$okio(3);
                    byte[] bArr3 = segmentWritableSegment$okio3.data;
                    int i25 = segmentWritableSegment$okio3.limit;
                    bArr3[i25] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i25 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i25 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$okio3.limit = i25 + 3;
                    buffer.setSize$okio(buffer.size() + 3);
                } else {
                    int i26 = i14 + 1;
                    char cCharAt3 = i26 < i15 ? string.charAt(i26) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        buffer.writeByte(63);
                        i14 = i26;
                    } else {
                        int i27 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        Segment segmentWritableSegment$okio4 = buffer.writableSegment$okio(4);
                        byte[] bArr4 = segmentWritableSegment$okio4.data;
                        int i28 = segmentWritableSegment$okio4.limit;
                        bArr4[i28] = (byte) ((i27 >> 18) | 240);
                        bArr4[i28 + 1] = (byte) (((i27 >> 12) & 63) | 128);
                        bArr4[i28 + 2] = (byte) (((i27 >> 6) & 63) | 128);
                        bArr4[i28 + 3] = (byte) ((i27 & 63) | 128);
                        segmentWritableSegment$okio4.limit = i28 + 4;
                        buffer.setSize$okio(buffer.size() + 4);
                        i14 += 2;
                    }
                }
                i14++;
            }
        }
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteUtf8CodePoint(@NotNull okio.Buffer buffer, int i14) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (i14 < 128) {
            buffer.writeByte(i14);
            return buffer;
        }
        if (i14 < 2048) {
            Segment segmentWritableSegment$okio = buffer.writableSegment$okio(2);
            byte[] bArr = segmentWritableSegment$okio.data;
            int i15 = segmentWritableSegment$okio.limit;
            bArr[i15] = (byte) ((i14 >> 6) | 192);
            bArr[i15 + 1] = (byte) ((i14 & 63) | 128);
            segmentWritableSegment$okio.limit = i15 + 2;
            buffer.setSize$okio(buffer.size() + 2);
            return buffer;
        }
        if (55296 <= i14 && i14 < 57344) {
            buffer.writeByte(63);
            return buffer;
        }
        if (i14 < 65536) {
            Segment segmentWritableSegment$okio2 = buffer.writableSegment$okio(3);
            byte[] bArr2 = segmentWritableSegment$okio2.data;
            int i16 = segmentWritableSegment$okio2.limit;
            bArr2[i16] = (byte) ((i14 >> 12) | 224);
            bArr2[i16 + 1] = (byte) (((i14 >> 6) & 63) | 128);
            bArr2[i16 + 2] = (byte) ((i14 & 63) | 128);
            segmentWritableSegment$okio2.limit = i16 + 3;
            buffer.setSize$okio(buffer.size() + 3);
            return buffer;
        }
        if (i14 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + SegmentedByteString.toHexString(i14));
        }
        Segment segmentWritableSegment$okio3 = buffer.writableSegment$okio(4);
        byte[] bArr3 = segmentWritableSegment$okio3.data;
        int i17 = segmentWritableSegment$okio3.limit;
        bArr3[i17] = (byte) ((i14 >> 18) | 240);
        bArr3[i17 + 1] = (byte) (((i14 >> 12) & 63) | 128);
        bArr3[i17 + 2] = (byte) (((i14 >> 6) & 63) | 128);
        bArr3[i17 + 3] = (byte) ((i14 & 63) | 128);
        segmentWritableSegment$okio3.limit = i17 + 4;
        buffer.setSize$okio(buffer.size() + 4);
        return buffer;
    }

    @NotNull
    public static final byte[] getHEX_DIGIT_BYTES() {
        return HEX_DIGIT_BYTES;
    }

    public static final boolean rangeEquals(@NotNull Segment segment, int i14, @NotNull byte[] bytes, int i15, int i16) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int i17 = segment.limit;
        byte[] bArr = segment.data;
        while (i15 < i16) {
            if (i14 == i17) {
                segment = segment.next;
                Intrinsics.m123812g(segment);
                byte[] bArr2 = segment.data;
                bArr = bArr2;
                i14 = segment.pos;
                i17 = segment.limit;
            }
            if (bArr[i14] != bytes[i15]) {
                return false;
            }
            i14++;
            i15++;
        }
        return true;
    }

    @NotNull
    public static final String readUtf8Line(@NotNull okio.Buffer buffer, long j14) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j14 > 0) {
            long j15 = j14 - 1;
            if (buffer.getByte(j15) == 13) {
                String utf8 = buffer.readUtf8(j15);
                buffer.skip(2L);
                return utf8;
            }
        }
        String utf82 = buffer.readUtf8(j14);
        buffer.skip(1L);
        return utf82;
    }

    public static final <T> T seek(@NotNull okio.Buffer buffer, long j14, @NotNull Function2<? super Segment, ? super Long, ? extends T> lambda) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        Segment segment = buffer.head;
        if (segment == null) {
            return lambda.invoke(null, -1L);
        }
        if (buffer.size() - j14 < j14) {
            long size = buffer.size();
            while (size > j14) {
                segment = segment.prev;
                Intrinsics.m123812g(segment);
                size -= segment.limit - segment.pos;
            }
            return lambda.invoke(segment, Long.valueOf(size));
        }
        long j15 = 0;
        while (true) {
            long j16 = (segment.limit - segment.pos) + j15;
            if (j16 > j14) {
                return lambda.invoke(segment, Long.valueOf(j15));
            }
            segment = segment.next;
            Intrinsics.m123812g(segment);
            j15 = j16;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if (r19 == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0087, code lost:
    
        return r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a5 A[LOOP:0: B:8:0x0026->B:46:0x00a5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int selectPrefix(@org.jetbrains.annotations.NotNull okio.Buffer r17, @org.jetbrains.annotations.NotNull okio.Options r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 172
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.Buffer.selectPrefix(okio.Buffer, okio.Options, boolean):int");
    }

    public static /* synthetic */ int selectPrefix$default(okio.Buffer buffer, Options options, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return selectPrefix(buffer, options, z14);
    }

    public static final int commonRead(@NotNull okio.Buffer buffer, @NotNull byte[] sink, int i14, int i15) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        SegmentedByteString.checkOffsetAndCount(sink.length, i14, i15);
        Segment segment = buffer.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i15, segment.limit - segment.pos);
        byte[] bArr = segment.data;
        int i16 = segment.pos;
        ArraysKt___ArraysJvmKt.m123149g(bArr, sink, i14, i16, i16 + iMin);
        segment.pos += iMin;
        buffer.setSize$okio(buffer.size() - iMin);
        if (segment.pos == segment.limit) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    @NotNull
    public static final byte[] commonReadByteArray(@NotNull okio.Buffer buffer, long j14) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j14 < 0 || j14 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j14).toString());
        }
        if (buffer.size() < j14) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j14];
        buffer.readFully(bArr);
        return bArr;
    }

    @NotNull
    public static final ByteString commonReadByteString(@NotNull okio.Buffer buffer, long j14) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j14 < 0 || j14 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j14).toString());
        }
        if (buffer.size() < j14) {
            throw new EOFException();
        }
        if (j14 < 4096) {
            return new ByteString(buffer.readByteArray(j14));
        }
        ByteString byteStringSnapshot = buffer.snapshot((int) j14);
        buffer.skip(j14);
        return byteStringSnapshot;
    }

    @NotNull
    public static final okio.Buffer commonWrite(@NotNull okio.Buffer buffer, @NotNull byte[] source) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        return buffer.write(source, 0, source.length);
    }

    @NotNull
    public static final okio.Buffer commonWrite(@NotNull okio.Buffer buffer, @NotNull byte[] source, int i14, int i15) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        long j14 = i15;
        SegmentedByteString.checkOffsetAndCount(source.length, i14, j14);
        int i16 = i15 + i14;
        while (i14 < i16) {
            Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
            int iMin = Math.min(i16 - i14, 8192 - segmentWritableSegment$okio.limit);
            int i17 = i14 + iMin;
            ArraysKt___ArraysJvmKt.m123149g(source, segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, i14, i17);
            segmentWritableSegment$okio.limit += iMin;
            i14 = i17;
        }
        buffer.setSize$okio(buffer.size() + j14);
        return buffer;
    }

    public static final void commonReadFully(@NotNull okio.Buffer buffer, @NotNull okio.Buffer sink, long j14) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (buffer.size() >= j14) {
            sink.write(buffer, j14);
        } else {
            sink.write(buffer, buffer.size());
            throw new EOFException();
        }
    }

    @NotNull
    public static final ByteString commonSnapshot(@NotNull okio.Buffer buffer, int i14) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (i14 == 0) {
            return ByteString.EMPTY;
        }
        SegmentedByteString.checkOffsetAndCount(buffer.size(), 0L, i14);
        Segment segment = buffer.head;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i16 < i14) {
            Intrinsics.m123812g(segment);
            int i18 = segment.limit;
            int i19 = segment.pos;
            if (i18 != i19) {
                i16 += i18 - i19;
                i17++;
                segment = segment.next;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i17][];
        int[] iArr = new int[i17 * 2];
        Segment segment2 = buffer.head;
        int i24 = 0;
        while (i15 < i14) {
            Intrinsics.m123812g(segment2);
            bArr[i24] = segment2.data;
            i15 += segment2.limit - segment2.pos;
            iArr[i24] = Math.min(i15, i14);
            iArr[i24 + i17] = segment2.pos;
            segment2.shared = true;
            i24++;
            segment2 = segment2.next;
        }
        return new C90427SegmentedByteString(bArr, iArr);
    }

    @NotNull
    public static final okio.Buffer commonWrite(@NotNull okio.Buffer buffer, @NotNull Source source, long j14) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        while (j14 > 0) {
            long j15 = source.read(buffer, j14);
            if (j15 == -1) {
                throw new EOFException();
            }
            j14 -= j15;
        }
        return buffer;
    }

    public static final long commonRead(@NotNull okio.Buffer buffer, @NotNull okio.Buffer sink, long j14) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j14 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j14).toString());
        }
        if (buffer.size() == 0) {
            return -1L;
        }
        if (j14 > buffer.size()) {
            j14 = buffer.size();
        }
        sink.write(buffer, j14);
        return j14;
    }

    public static final void commonWrite(@NotNull okio.Buffer buffer, @NotNull okio.Buffer source, long j14) {
        Segment segment;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        if (source != buffer) {
            SegmentedByteString.checkOffsetAndCount(source.size(), 0L, j14);
            while (j14 > 0) {
                Segment segment2 = source.head;
                Intrinsics.m123812g(segment2);
                int i14 = segment2.limit;
                Intrinsics.m123812g(source.head);
                if (j14 < i14 - r1.pos) {
                    Segment segment3 = buffer.head;
                    if (segment3 != null) {
                        Intrinsics.m123812g(segment3);
                        segment = segment3.prev;
                    } else {
                        segment = null;
                    }
                    if (segment != null && segment.owner) {
                        if ((segment.limit + j14) - (segment.shared ? 0 : segment.pos) <= 8192) {
                            Segment segment4 = source.head;
                            Intrinsics.m123812g(segment4);
                            segment4.writeTo(segment, (int) j14);
                            source.setSize$okio(source.size() - j14);
                            buffer.setSize$okio(buffer.size() + j14);
                            return;
                        }
                    }
                    Segment segment5 = source.head;
                    Intrinsics.m123812g(segment5);
                    source.head = segment5.split((int) j14);
                }
                Segment segment6 = source.head;
                Intrinsics.m123812g(segment6);
                long j15 = segment6.limit - segment6.pos;
                source.head = segment6.pop();
                Segment segment7 = buffer.head;
                if (segment7 == null) {
                    buffer.head = segment6;
                    segment6.prev = segment6;
                    segment6.next = segment6;
                } else {
                    Intrinsics.m123812g(segment7);
                    Segment segment8 = segment7.prev;
                    Intrinsics.m123812g(segment8);
                    segment8.push(segment6).compact();
                }
                source.setSize$okio(source.size() - j15);
                buffer.setSize$okio(buffer.size() + j15);
                j14 -= j15;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    public static /* synthetic */ void getHEX_DIGIT_BYTES$annotations() {
    }

    public static final long commonIndexOf(@NotNull okio.Buffer buffer, @NotNull ByteString bytes, long j14) {
        int i14;
        long j15 = j14;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long size = 0;
        if (j15 >= 0) {
            Segment segment = buffer.head;
            if (segment == null) {
                return -1L;
            }
            if (buffer.size() - j15 < j15) {
                size = buffer.size();
                while (size > j15) {
                    segment = segment.prev;
                    Intrinsics.m123812g(segment);
                    size -= segment.limit - segment.pos;
                }
                byte[] bArrInternalArray$okio = bytes.internalArray$okio();
                byte b14 = bArrInternalArray$okio[0];
                int size2 = bytes.size();
                long size3 = (buffer.size() - size2) + 1;
                while (size < size3) {
                    byte[] bArr = segment.data;
                    int iMin = (int) Math.min(segment.limit, (segment.pos + size3) - size);
                    i14 = (int) ((segment.pos + j15) - size);
                    while (i14 < iMin) {
                        if (bArr[i14] != b14 || !rangeEquals(segment, i14 + 1, bArrInternalArray$okio, 1, size2)) {
                            i14++;
                        }
                    }
                    size += segment.limit - segment.pos;
                    segment = segment.next;
                    Intrinsics.m123812g(segment);
                    j15 = size;
                }
                return -1L;
            }
            while (true) {
                long j16 = (segment.limit - segment.pos) + size;
                if (j16 > j15) {
                    break;
                }
                segment = segment.next;
                Intrinsics.m123812g(segment);
                size = j16;
            }
            byte[] bArrInternalArray$okio2 = bytes.internalArray$okio();
            byte b15 = bArrInternalArray$okio2[0];
            int size4 = bytes.size();
            long size5 = (buffer.size() - size4) + 1;
            while (size < size5) {
                byte[] bArr2 = segment.data;
                long j17 = size5;
                int iMin2 = (int) Math.min(segment.limit, (segment.pos + size5) - size);
                i14 = (int) ((segment.pos + j15) - size);
                while (i14 < iMin2) {
                    if (bArr2[i14] == b15 && rangeEquals(segment, i14 + 1, bArrInternalArray$okio2, 1, size4)) {
                    }
                    i14++;
                }
                size += segment.limit - segment.pos;
                segment = segment.next;
                Intrinsics.m123812g(segment);
                size5 = j17;
                j15 = size;
            }
            return -1L;
            return (i14 - segment.pos) + size;
        }
        throw new IllegalArgumentException(("fromIndex < 0: " + j15).toString());
    }
}
