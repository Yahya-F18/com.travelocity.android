package na;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* compiled from: ByteStringHttpBody.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lna/a;", "Lna/e;", "", "contentType", "Lokio/ByteString;", "byteString", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Lokio/BufferedSink;", "bufferedSink", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lokio/BufferedSink;)V", "Ljava/lang/String;", "getContentType", "()Ljava/lang/String;", "b", "Lokio/ByteString;", "", "()J", "contentLength", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: na.a */
/* loaded from: classes12.dex */
public final class C53879a implements InterfaceC53883e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String contentType;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ByteString byteString;

    public C53879a(@NotNull String contentType, @NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        this.contentType = contentType;
        this.byteString = byteString;
    }

    @Override // na.InterfaceC53883e
    /* renamed from: a */
    public void mo168821a(@NotNull BufferedSink bufferedSink) throws IOException {
        Intrinsics.checkNotNullParameter(bufferedSink, "bufferedSink");
        bufferedSink.write(this.byteString);
    }

    @Override // na.InterfaceC53883e
    /* renamed from: b */
    public long mo168822b() {
        return this.byteString.size();
    }

    @Override // na.InterfaceC53883e
    @NotNull
    public String getContentType() {
        return this.contentType;
    }
}
