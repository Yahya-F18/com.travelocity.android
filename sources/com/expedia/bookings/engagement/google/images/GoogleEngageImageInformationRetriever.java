package com.expedia.bookings.engagement.google.images;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType;
import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleEngageImageInformationRetriever.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/images/GoogleEngageImageInformationRetriever;", "", "googleEngageImageDownloader", "Lcom/expedia/bookings/engagement/google/images/GoogleEngageImageDownloader;", "googleEngageTelemetry", "Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageTelemetry;", "<init>", "(Lcom/expedia/bookings/engagement/google/images/GoogleEngageImageDownloader;Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageTelemetry;)V", "getImageInformation", "Lcom/expedia/bookings/engagement/google/images/GoogleEngageImageInformation;", "url", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logDownloadedImage", "", "googleEngageImageInformation", "Companion", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class GoogleEngageImageInformationRetriever {

    @Deprecated
    @NotNull
    public static final String IMAGE_HEIGHT = "image_height";

    @Deprecated
    @NotNull
    public static final String IMAGE_SIZE = "image_size";

    @Deprecated
    @NotNull
    public static final String IMAGE_URL = "image_url";

    @Deprecated
    @NotNull
    public static final String IMAGE_WIDTH = "image_width";

    @NotNull
    private final GoogleEngageImageDownloader googleEngageImageDownloader;

    @NotNull
    private final GoogleEngageTelemetry googleEngageTelemetry;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: GoogleEngageImageInformationRetriever.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/images/GoogleEngageImageInformationRetriever$Companion;", "", "<init>", "()V", "IMAGE_URL", "", "IMAGE_SIZE", "IMAGE_WIDTH", "IMAGE_HEIGHT", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: GoogleEngageImageInformationRetriever.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.images.GoogleEngageImageInformationRetriever", m123675f = "GoogleEngageImageInformationRetriever.kt", m123676l = {15}, m123677m = "getImageInformation")
    /* renamed from: com.expedia.bookings.engagement.google.images.GoogleEngageImageInformationRetriever$getImageInformation$1 */
    public static final class C111971 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C111971(Continuation<? super C111971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageImageInformationRetriever.this.getImageInformation(null, this);
        }
    }

    public GoogleEngageImageInformationRetriever(@NotNull GoogleEngageImageDownloader googleEngageImageDownloader, @NotNull GoogleEngageTelemetry googleEngageTelemetry) {
        Intrinsics.checkNotNullParameter(googleEngageImageDownloader, "googleEngageImageDownloader");
        Intrinsics.checkNotNullParameter(googleEngageTelemetry, "googleEngageTelemetry");
        this.googleEngageImageDownloader = googleEngageImageDownloader;
        this.googleEngageTelemetry = googleEngageTelemetry;
    }

    private final void logDownloadedImage(GoogleEngageImageInformation googleEngageImageInformation) {
        GoogleEngageTelemetry.logEvent$default(this.googleEngageTelemetry, "ImageInformationRetriever", GoogleEngageEventType.IMAGE_DOWNLOADED, C41077t.m123594n(TuplesKt.m122991a(IMAGE_URL, googleEngageImageInformation.getUrl()), TuplesKt.m122991a(IMAGE_SIZE, String.valueOf(googleEngageImageInformation.getSize())), TuplesKt.m122991a(IMAGE_WIDTH, String.valueOf(googleEngageImageInformation.getWidth())), TuplesKt.m122991a(IMAGE_HEIGHT, String.valueOf(googleEngageImageInformation.getHeight()))), null, 8, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getImageInformation(@org.jetbrains.annotations.NotNull java.lang.String r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.bookings.engagement.google.images.GoogleEngageImageInformation> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.expedia.bookings.engagement.google.images.GoogleEngageImageInformationRetriever.C111971
            if (r0 == 0) goto L13
            r0 = r13
            com.expedia.bookings.engagement.google.images.GoogleEngageImageInformationRetriever$getImageInformation$1 r0 = (com.expedia.bookings.engagement.google.images.GoogleEngageImageInformationRetriever.C111971) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.images.GoogleEngageImageInformationRetriever$getImageInformation$1 r0 = new com.expedia.bookings.engagement.google.images.GoogleEngageImageInformationRetriever$getImageInformation$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r11 = r0.L$1
            r12 = r11
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r11 = r0.L$0
            com.expedia.bookings.engagement.google.images.GoogleEngageImageInformationRetriever r11 = (com.expedia.bookings.engagement.google.images.GoogleEngageImageInformationRetriever) r11
            kotlin.ResultKt.m122984b(r13)     // Catch: java.lang.Exception -> La2
        L32:
            r6 = r12
            goto L4e
        L34:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3c:
            kotlin.ResultKt.m122984b(r13)
            com.expedia.bookings.engagement.google.images.GoogleEngageImageDownloader r13 = r11.googleEngageImageDownloader     // Catch: java.lang.Exception -> La2
            r0.L$0 = r11     // Catch: java.lang.Exception -> La2
            r0.L$1 = r12     // Catch: java.lang.Exception -> La2
            r0.label = r3     // Catch: java.lang.Exception -> La2
            java.lang.Object r13 = r13.getImageFromUrl(r12, r0)     // Catch: java.lang.Exception -> La2
            if (r13 != r1) goto L32
            return r1
        L4e:
            retrofit2.Response r13 = (retrofit2.Response) r13     // Catch: java.lang.Exception -> La2
            if (r13 == 0) goto La2
            java.lang.Object r12 = r13.body()     // Catch: java.lang.Exception -> La2
            okhttp3.ResponseBody r12 = (okhttp3.ResponseBody) r12     // Catch: java.lang.Exception -> La2
            if (r12 == 0) goto La2
            java.io.InputStream r12 = r12.byteStream()     // Catch: java.lang.Exception -> La2
            if (r12 == 0) goto La2
            n4.a r0 = new n4.a     // Catch: java.lang.Throwable -> L99
            r0.<init>(r12)     // Catch: java.lang.Throwable -> L99
            kotlin.p385io.CloseableKt.m123703a(r12, r4)     // Catch: java.lang.Exception -> La2
            com.expedia.bookings.engagement.google.images.GoogleEngageImageInformation r5 = new com.expedia.bookings.engagement.google.images.GoogleEngageImageInformation     // Catch: java.lang.Exception -> La2
            okhttp3.Headers r12 = r13.headers()     // Catch: java.lang.Exception -> La2
            java.lang.String r13 = "Content-Length"
            java.lang.String r12 = r12.get(r13)     // Catch: java.lang.Exception -> La2
            if (r12 == 0) goto L82
            java.lang.Long r12 = kotlin.text.StringsKt.m130275q(r12)     // Catch: java.lang.Exception -> La2
            if (r12 == 0) goto L82
            long r12 = r12.longValue()     // Catch: java.lang.Exception -> La2
        L80:
            r7 = r12
            goto L85
        L82:
            r12 = 0
            goto L80
        L85:
            java.lang.String r12 = "ImageWidth"
            r13 = 0
            int r9 = r0.m168306c(r12, r13)     // Catch: java.lang.Exception -> La2
            java.lang.String r12 = "ImageLength"
            int r10 = r0.m168306c(r12, r13)     // Catch: java.lang.Exception -> La2
            r5.<init>(r6, r7, r9, r10)     // Catch: java.lang.Exception -> La2
            r11.logDownloadedImage(r5)     // Catch: java.lang.Exception -> La2
            return r5
        L99:
            r0 = move-exception
            r11 = r0
            throw r11     // Catch: java.lang.Throwable -> L9c
        L9c:
            r0 = move-exception
            r13 = r0
            kotlin.p385io.CloseableKt.m123703a(r12, r11)     // Catch: java.lang.Exception -> La2
            throw r13     // Catch: java.lang.Exception -> La2
        La2:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.images.GoogleEngageImageInformationRetriever.getImageInformation(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
