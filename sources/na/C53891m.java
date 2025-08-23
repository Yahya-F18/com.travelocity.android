package na;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46462a1;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import qa.C62140b;
import qa.C62141c;

/* compiled from: DefaultHttpRequestComposer.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\f*\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0016\u0010!¨\u0006#"}, m122960d2 = {"Lna/m;", "Lna/e;", "", "", "Lma/a1;", "uploads", "Lokio/ByteString;", "operationByteString", "<init>", "(Ljava/util/Map;Lokio/ByteString;)V", "Lokio/BufferedSink;", "bufferedSink", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lokio/BufferedSink;)V", "d", "(Ljava/util/Map;)Lokio/ByteString;", "", "writeUploadContents", PhoneLaunchActivity.TAG, "(Lokio/BufferedSink;Z)V", "Ljava/util/Map;", "b", "Lokio/ByteString;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "boundary", "getContentType", "()Ljava/lang/String;", "contentType", "", "e", "Lkotlin/Lazy;", "()J", "contentLength", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: na.m */
/* loaded from: classes12.dex */
public final class C53891m implements InterfaceC53883e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, InterfaceC46462a1> uploads;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ByteString operationByteString;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String boundary;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String contentType;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy contentLength;

    /* JADX WARN: Multi-variable type inference failed */
    public C53891m(@NotNull Map<String, ? extends InterfaceC46462a1> uploads, @NotNull ByteString operationByteString) {
        Intrinsics.checkNotNullParameter(uploads, "uploads");
        Intrinsics.checkNotNullParameter(operationByteString, "operationByteString");
        this.uploads = uploads;
        this.operationByteString = operationByteString;
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        String string = uuidRandomUUID.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.boundary = string;
        this.contentType = "multipart/form-data; boundary=" + string;
        this.contentLength = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: na.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(C53891m.m168864e(this.f215998d));
            }
        });
    }

    /* renamed from: e */
    public static final long m168864e(C53891m c53891m) throws IOException {
        C53880b c53880b = new C53880b(Okio.blackhole());
        BufferedSink bufferedSinkBuffer = Okio.buffer(c53880b);
        c53891m.m168866f(bufferedSinkBuffer, false);
        bufferedSinkBuffer.flush();
        long bytesWritten = c53880b.getBytesWritten();
        Iterator<T> it = c53891m.uploads.values().iterator();
        long jM146336b = 0;
        while (it.hasNext()) {
            jM146336b += ((InterfaceC46462a1) it.next()).m146336b();
        }
        return bytesWritten + jM146336b;
    }

    @Override // na.InterfaceC53883e
    /* renamed from: a */
    public void mo168821a(@NotNull BufferedSink bufferedSink) throws IOException {
        Intrinsics.checkNotNullParameter(bufferedSink, "bufferedSink");
        m168866f(bufferedSink, true);
    }

    @Override // na.InterfaceC53883e
    /* renamed from: b */
    public long getContentLength() {
        return ((Number) this.contentLength.getValue()).longValue();
    }

    /* renamed from: d */
    public final ByteString m168865d(Map<String, ? extends InterfaceC46462a1> uploads) {
        Buffer buffer = new Buffer();
        C62141c c62141c = new C62141c(buffer, null);
        Set<Map.Entry<String, ? extends InterfaceC46462a1>> setEntrySet = uploads.entrySet();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(setEntrySet, 10));
        int i14 = 0;
        for (Object obj : setEntrySet) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            arrayList.add(TuplesKt.m122991a(String.valueOf(i14), C41062e.m123518e(((Map.Entry) obj).getKey())));
            i14 = i15;
        }
        C62140b.m193573a(c62141c, C41077t.m123602v(arrayList));
        return buffer.readByteString();
    }

    /* renamed from: f */
    public final void m168866f(BufferedSink bufferedSink, boolean z14) throws IOException {
        bufferedSink.writeUtf8("--" + this.boundary + "\r\n");
        bufferedSink.writeUtf8("Content-Disposition: form-data; name=\"operations\"\r\n");
        bufferedSink.writeUtf8("Content-Type: application/json\r\n");
        bufferedSink.writeUtf8("Content-Length: " + this.operationByteString.size() + "\r\n");
        bufferedSink.writeUtf8("\r\n");
        bufferedSink.write(this.operationByteString);
        ByteString byteStringM168865d = m168865d(this.uploads);
        bufferedSink.writeUtf8("\r\n--" + this.boundary + "\r\n");
        bufferedSink.writeUtf8("Content-Disposition: form-data; name=\"map\"\r\n");
        bufferedSink.writeUtf8("Content-Type: application/json\r\n");
        bufferedSink.writeUtf8("Content-Length: " + byteStringM168865d.size() + "\r\n");
        bufferedSink.writeUtf8("\r\n");
        bufferedSink.write(byteStringM168865d);
        int i14 = 0;
        for (Object obj : this.uploads.values()) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            InterfaceC46462a1 interfaceC46462a1 = (InterfaceC46462a1) obj;
            bufferedSink.writeUtf8("\r\n--" + this.boundary + "\r\n");
            bufferedSink.writeUtf8("Content-Disposition: form-data; name=\"" + i14 + '\"');
            if (interfaceC46462a1.getFileName() != null) {
                bufferedSink.writeUtf8("; filename=\"" + interfaceC46462a1.getFileName() + '\"');
            }
            bufferedSink.writeUtf8("\r\n");
            bufferedSink.writeUtf8("Content-Type: " + interfaceC46462a1.getContentType() + "\r\n");
            long jM146336b = interfaceC46462a1.m146336b();
            if (jM146336b != -1) {
                bufferedSink.writeUtf8("Content-Length: " + jM146336b + "\r\n");
            }
            bufferedSink.writeUtf8("\r\n");
            if (z14) {
                interfaceC46462a1.m146335a(bufferedSink);
            }
            i14 = i15;
        }
        bufferedSink.writeUtf8("\r\n--" + this.boundary + "--\r\n");
    }

    @Override // na.InterfaceC53883e
    @NotNull
    public String getContentType() {
        return this.contentType;
    }
}
