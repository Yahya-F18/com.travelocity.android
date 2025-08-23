package na;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* compiled from: Http.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001\rB3\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lna/k;", "", "", "statusCode", "", "Lna/f;", "headers", "Lokio/BufferedSource;", "bodySource", "Lokio/ByteString;", "bodyString", "<init>", "(ILjava/util/List;Lokio/BufferedSource;Lokio/ByteString;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "b", "Ljava/util/List;", "()Ljava/util/List;", "Lokio/BufferedSource;", "d", "Lokio/ByteString;", "()Lokio/BufferedSource;", "body", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: na.k */
/* loaded from: classes12.dex */
public final class C53889k {

    /* renamed from: a, reason: from kotlin metadata */
    public final int statusCode;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<HttpHeader> headers;

    /* renamed from: c, reason: from kotlin metadata */
    public final BufferedSource bodySource;

    /* renamed from: d, reason: from kotlin metadata */
    public final ByteString bodyString;

    /* compiled from: Http.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001aR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lna/k$a;", "", "", "statusCode", "<init>", "(I)V", "Lokio/BufferedSource;", "bodySource", "b", "(Lokio/BufferedSource;)Lna/k$a;", "Lokio/ByteString;", "bodyString", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lokio/ByteString;)Lna/k$a;", "", "Lna/f;", "headers", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Lna/k$a;", "Lna/k;", "d", "()Lna/k;", "I", "getStatusCode", "()I", "Lokio/BufferedSource;", "Lokio/ByteString;", "", "Ljava/util/List;", "", "e", "()Z", "hasBody", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: na.k$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public final int statusCode;

        /* renamed from: b, reason: from kotlin metadata */
        public BufferedSource bodySource;

        /* renamed from: c, reason: from kotlin metadata */
        public ByteString bodyString;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<HttpHeader> headers = new ArrayList();

        public a(int i14) {
            this.statusCode = i14;
        }

        @NotNull
        /* renamed from: a */
        public final a m168858a(@NotNull List<HttpHeader> headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers.addAll(headers);
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final a m168859b(@NotNull BufferedSource bodySource) {
            Intrinsics.checkNotNullParameter(bodySource, "bodySource");
            if (m168862e()) {
                throw new IllegalStateException("body() can only be called once");
            }
            this.bodySource = bodySource;
            return this;
        }

        @Deprecated
        @NotNull
        /* renamed from: c */
        public final a m168860c(@NotNull ByteString bodyString) {
            Intrinsics.checkNotNullParameter(bodyString, "bodyString");
            if (m168862e()) {
                throw new IllegalStateException("body() can only be called once");
            }
            this.bodyString = bodyString;
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final C53889k m168861d() {
            return new C53889k(this.statusCode, this.headers, this.bodySource, this.bodyString, null);
        }

        /* renamed from: e */
        public final boolean m168862e() {
            return (this.bodySource == null && this.bodyString == null) ? false : true;
        }
    }

    public /* synthetic */ C53889k(int i14, List list, BufferedSource bufferedSource, ByteString byteString, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, list, bufferedSource, byteString);
    }

    /* renamed from: a */
    public final BufferedSource m168855a() {
        BufferedSource bufferedSource = this.bodySource;
        if (bufferedSource != null) {
            return bufferedSource;
        }
        ByteString byteString = this.bodyString;
        if (byteString != null) {
            return new Buffer().write(byteString);
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public final List<HttpHeader> m168856b() {
        return this.headers;
    }

    /* renamed from: c, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    public C53889k(int i14, List<HttpHeader> list, BufferedSource bufferedSource, ByteString byteString) {
        this.statusCode = i14;
        this.headers = list;
        this.bodySource = bufferedSource;
        this.bodyString = byteString;
    }
}
