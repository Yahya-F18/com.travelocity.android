package p059cb;

import com.apollographql.apollo.exception.DefaultApolloException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import na.HttpHeader;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Options;
import okio.Source;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultipartReader.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 /2\u00060\u0001j\u0002`\u0002:\u0003012B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u001c\u0010*\u001a\b\u0018\u00010'R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00063"}, m122960d2 = {"Lcb/h;", "Ljava/io/Closeable;", "Lokio/Closeable;", "Lokio/BufferedSource;", "source", "", "boundary", "<init>", "(Lokio/BufferedSource;Ljava/lang/String;)V", "Lcb/h$b;", PhoneLaunchActivity.TAG, "()Lcb/h$b;", "", "close", "()V", "", "maxResult", "e", "(J)J", "d", "Lokio/BufferedSource;", "Ljava/lang/String;", "getBoundary", "()Ljava/lang/String;", "Lokio/ByteString;", "Lokio/ByteString;", "dashDashBoundary", "g", "crlfDashDashBoundary", "", "h", "I", "partCount", "", "i", "Z", "closed", "j", "noMoreParts", "Lcb/h$c;", "k", "Lcb/h$c;", "currentPart", "Lokio/Options;", "l", "Lokio/Options;", "afterBoundaryOptions", "m", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cb.h */
/* loaded from: classes12.dex */
public final class C7819h implements Closeable {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final BufferedSource source;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String boundary;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ByteString dashDashBoundary;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ByteString crlfDashDashBoundary;

    /* renamed from: h, reason: from kotlin metadata */
    public int partCount;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean closed;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean noMoreParts;

    /* renamed from: k, reason: from kotlin metadata */
    public c currentPart;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Options afterBoundaryOptions;

    /* compiled from: MultipartReader.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcb/h$a;", "", "<init>", "()V", "Lokio/BufferedSource;", "source", "", "Lna/f;", "b", "(Lokio/BufferedSource;)Ljava/util/List;", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cb.h$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final List<HttpHeader> m32254b(BufferedSource source) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (true) {
                String utf8LineStrict = source.readUtf8LineStrict();
                if (utf8LineStrict.length() == 0) {
                    return arrayList;
                }
                int iK0 = StringsKt.m130333k0(utf8LineStrict, ':', 0, false, 6, null);
                if (iK0 == -1) {
                    throw new IllegalStateException(("Unexpected header: " + utf8LineStrict).toString());
                }
                String strSubstring = utf8LineStrict.substring(0, iK0);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String string = StringsKt.m130352t1(strSubstring).toString();
                String strSubstring2 = utf8LineStrict.substring(iK0 + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                arrayList.add(new HttpHeader(string, StringsKt.m130352t1(strSubstring2).toString()));
            }
        }

        public Companion() {
        }
    }

    /* compiled from: MultipartReader.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcb/h$b;", "Ljava/io/Closeable;", "Lokio/Closeable;", "", "Lna/f;", "headers", "Lokio/BufferedSource;", "body", "<init>", "(Ljava/util/List;Lokio/BufferedSource;)V", "", "close", "()V", "d", "Ljava/util/List;", "getHeaders", "()Ljava/util/List;", "e", "Lokio/BufferedSource;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lokio/BufferedSource;", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cb.h$b */
    public static final class b implements Closeable {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<HttpHeader> headers;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final BufferedSource body;

        public b(@NotNull List<HttpHeader> headers, @NotNull BufferedSource body) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(body, "body");
            this.headers = headers;
            this.body = body;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BufferedSource getBody() {
            return this.body;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.body.close();
        }
    }

    /* compiled from: MultipartReader.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcb/h$c;", "Lokio/Source;", "<init>", "(Lcb/h;)V", "", "close", "()V", "Lokio/Buffer;", "sink", "", "byteCount", "read", "(Lokio/Buffer;J)J", "Lokio/Timeout;", "timeout", "()Lokio/Timeout;", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cb.h$c */
    public final class c implements Source {
        public c() {
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (Intrinsics.m123810e(C7819h.this.currentPart, this)) {
                C7819h.this.currentPart = null;
            }
        }

        @Override // okio.Source
        public long read(@NotNull Buffer sink, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (byteCount < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            if (!Intrinsics.m123810e(C7819h.this.currentPart, this)) {
                throw new IllegalStateException("closed");
            }
            long jM32251e = C7819h.this.m32251e(byteCount);
            if (jM32251e == 0) {
                return -1L;
            }
            return C7819h.this.source.read(sink, jM32251e);
        }

        @Override // okio.Source
        @NotNull
        /* renamed from: timeout */
        public Timeout getTimeout() {
            return C7819h.this.source.getTimeout();
        }
    }

    public C7819h(@NotNull BufferedSource source, @NotNull String boundary) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(boundary, "boundary");
        this.source = source;
        this.boundary = boundary;
        this.dashDashBoundary = new Buffer().writeUtf8("--").writeUtf8(boundary).readByteString();
        this.crlfDashDashBoundary = new Buffer().writeUtf8("\r\n--").writeUtf8(boundary).readByteString();
        Options.Companion companion = Options.INSTANCE;
        ByteString.Companion companion2 = ByteString.INSTANCE;
        this.afterBoundaryOptions = companion.m181086of(companion2.encodeUtf8("\r\n--" + boundary + "--"), companion2.encodeUtf8("\r\n"), companion2.encodeUtf8("--"), companion2.encodeUtf8(" "), companion2.encodeUtf8("\t"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.currentPart = null;
        this.source.close();
    }

    /* renamed from: e */
    public final long m32251e(long maxResult) throws IOException {
        this.source.require(this.crlfDashDashBoundary.size());
        long jIndexOf = this.source.getBuffer().indexOf(this.crlfDashDashBoundary);
        return jIndexOf == -1 ? Math.min(maxResult, (this.source.getBuffer().size() - this.crlfDashDashBoundary.size()) + 1) : Math.min(maxResult, jIndexOf);
    }

    /* renamed from: f */
    public final b m32252f() throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (this.noMoreParts) {
            return null;
        }
        if (this.partCount == 0 && this.source.rangeEquals(0L, this.dashDashBoundary)) {
            this.source.skip(this.dashDashBoundary.size());
        } else {
            while (true) {
                long jM32251e = m32251e(8192L);
                if (jM32251e == 0) {
                    break;
                }
                this.source.skip(jM32251e);
            }
            this.source.skip(this.crlfDashDashBoundary.size());
        }
        boolean z14 = false;
        while (true) {
            int iSelect = this.source.select(this.afterBoundaryOptions);
            if (iSelect == -1) {
                if (this.source.exhausted()) {
                    throw new DefaultApolloException("premature end of multipart body", null, 2, null);
                }
                throw new DefaultApolloException("unexpected characters after boundary", null, 2, null);
            }
            if (iSelect == 0) {
                if (this.partCount == 0) {
                    throw new DefaultApolloException("expected at least 1 part", null, 2, null);
                }
                this.noMoreParts = true;
                return null;
            }
            if (iSelect == 1) {
                this.partCount++;
                List listM32254b = INSTANCE.m32254b(this.source);
                c cVar = new c();
                this.currentPart = cVar;
                return new b(listM32254b, Okio.buffer(cVar));
            }
            if (iSelect == 2) {
                if (z14) {
                    throw new DefaultApolloException("unexpected characters after boundary", null, 2, null);
                }
                if (this.partCount == 0) {
                    throw new DefaultApolloException("expected at least 1 part", null, 2, null);
                }
                this.noMoreParts = true;
                return null;
            }
            if (iSelect == 3 || iSelect == 4) {
                z14 = true;
            }
        }
    }
}
