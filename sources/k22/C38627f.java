package k22;

import android.content.ContentResolver;
import android.net.Uri;
import au3.C5427b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.Okio;
import org.jetbrains.annotations.NotNull;

/* compiled from: InputStreamRequestBody.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0013B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\fJ\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lk22/f;", "Lokhttp3/RequestBody;", "Lokhttp3/MediaType;", "contentType", "Landroid/content/ContentResolver;", "contentResolver", "Landroid/net/Uri;", "uri", "", "contentLength", "<init>", "(Lokhttp3/MediaType;Landroid/content/ContentResolver;Landroid/net/Uri;J)V", "()Lokhttp3/MediaType;", "()J", "Lokio/BufferedSink;", "sink", "", "writeTo", "(Lokio/BufferedSink;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lokhttp3/MediaType;", "b", "Landroid/content/ContentResolver;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/net/Uri;", "d", "J", "e", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: k22.f */
/* loaded from: classes19.dex */
public final class C38627f extends RequestBody {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f149401f = 8;

    /* renamed from: g */
    @NotNull
    public static final MediaType f149402g = MediaType.INSTANCE.get("application/octet-stream");

    /* renamed from: a, reason: from kotlin metadata */
    public final MediaType contentType;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ContentResolver contentResolver;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Uri uri;

    /* renamed from: d, reason: from kotlin metadata */
    public final long contentLength;

    /* compiled from: InputStreamRequestBody.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lk22/f$a;", "", "<init>", "()V", "Landroid/net/Uri;", "Landroid/content/ContentResolver;", "contentResolver", "Lk22/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/net/Uri;Landroid/content/ContentResolver;)Lk22/f;", "Lokhttp3/MediaType;", "DEFAULT_CONTENT_TYPE", "Lokhttp3/MediaType;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: k22.f$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r3v5 */
        /* JADX WARN: Type inference failed for: r3v6 */
        /* JADX WARN: Type inference failed for: r3v7 */
        @NotNull
        /* renamed from: a */
        public final C38627f m115508a(@NotNull Uri uri, @NotNull ContentResolver contentResolver) throws FileNotFoundException {
            MediaType mediaType;
            long jLongValue;
            ?? r34;
            Intrinsics.checkNotNullParameter(uri, "<this>");
            Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
            String type = contentResolver.getType(uri);
            if (type == null || (mediaType = MediaType.INSTANCE.get(type)) == null) {
                mediaType = C38627f.f149402g;
            }
            MediaType mediaType2 = mediaType;
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                Long l14 = null;
                try {
                    Long lValueOf = Long.valueOf(inputStreamOpenInputStream.available());
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th4) {
                        l14 = th4;
                    }
                    r34 = l14;
                    l14 = lValueOf;
                } catch (Throwable th5) {
                    Throwable th6 = th5;
                    try {
                        inputStreamOpenInputStream.close();
                        r34 = th6;
                    } catch (Throwable th7) {
                        C5427b.m25156a(th6, th7);
                        r34 = th6;
                    }
                }
                if (r34 != 0) {
                    throw r34;
                }
                jLongValue = l14.longValue();
            } else {
                jLongValue = -1;
            }
            return new C38627f(mediaType2, contentResolver, uri, jLongValue);
        }

        public Companion() {
        }
    }

    public /* synthetic */ C38627f(MediaType mediaType, ContentResolver contentResolver, Uri uri, long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(mediaType, contentResolver, uri, (i14 & 8) != 0 ? -1L : j14);
    }

    @Override // okhttp3.RequestBody
    /* renamed from: contentLength, reason: from getter */
    public long getContentLength() {
        return this.contentLength;
    }

    @Override // okhttp3.RequestBody
    /* renamed from: contentType, reason: from getter */
    public MediaType getContentType() {
        return this.contentType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // okhttp3.RequestBody
    public void writeTo(@NotNull BufferedSink sink) throws IOException {
        ?? r54;
        Intrinsics.checkNotNullParameter(sink, "sink");
        InputStream inputStreamOpenInputStream = this.contentResolver.openInputStream(this.uri);
        if (inputStreamOpenInputStream == null) {
            throw new IOException("Could not open " + this.uri);
        }
        Long th4 = null;
        try {
            Long lValueOf = Long.valueOf(sink.writeAll(Okio.source(inputStreamOpenInputStream)));
            try {
                inputStreamOpenInputStream.close();
            } catch (Throwable th5) {
                th4 = th5;
            }
            r54 = th4;
            th4 = lValueOf;
        } catch (Throwable th6) {
            try {
                inputStreamOpenInputStream.close();
                r54 = th6;
            } catch (Throwable th7) {
                C5427b.m25156a(th6, th7);
                r54 = th6;
            }
        }
        if (r54 != 0) {
            throw r54;
        }
        th4.longValue();
    }

    public C38627f(MediaType mediaType, @NotNull ContentResolver contentResolver, @NotNull Uri uri, long j14) {
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.contentType = mediaType;
        this.contentResolver = contentResolver;
        this.uri = uri;
        this.contentLength = j14;
    }
}
