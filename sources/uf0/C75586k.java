package uf0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.p063eg.clickstream.serde.Key;
import ff0.EnumC27078c;
import ff0.InterfaceC27077b;
import ff0.RawBatchEvent;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import wf0.FilePersistenceConfig;
import wf0.InterfaceC79370g;
import wf0.InterfaceC79371h;

/* compiled from: FileEventBatchWriter.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 ,2\u00020\u0001:\u0001\u0018BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0013H\u0003¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, m122960d2 = {"Luf0/k;", "Lff0/b;", "Ljava/io/File;", "batchFile", "metadataFile", "Lwf0/h;", "Lff0/f;", "eventsWriter", "Lwf0/g;", "metadataReaderWriter", "Lwf0/e;", "filePersistenceConfig", "Luf0/f;", "batchWriteEventListener", "Lbf0/a;", "internalLogger", "<init>", "(Ljava/io/File;Ljava/io/File;Lwf0/h;Lwf0/g;Lwf0/e;Luf0/f;Lbf0/a;)V", "event", "", "batchMetadata", "Lff0/c;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lff0/f;[BLff0/c;)Z", "", "eventSize", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Z", Key.METADATA, "", "d", "(Ljava/io/File;[B)V", "Ljava/io/File;", "b", "Lwf0/h;", "Lwf0/g;", "e", "Lwf0/e;", PhoneLaunchActivity.TAG, "Luf0/f;", "g", "Lbf0/a;", "h", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: uf0.k */
/* loaded from: classes17.dex */
public final class C75586k implements InterfaceC27077b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final File batchFile;

    /* renamed from: b, reason: from kotlin metadata */
    public final File metadataFile;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC79371h<RawBatchEvent> eventsWriter;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC79370g metadataReaderWriter;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final FilePersistenceConfig filePersistenceConfig;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC75581f batchWriteEventListener;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* compiled from: FileEventBatchWriter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: uf0.k$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ int f306234d;

        /* renamed from: e */
        public final /* synthetic */ C75586k f306235e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, C75586k c75586k) {
            super(0);
            this.f306234d = i14;
            this.f306235e = c75586k;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Can't write data with size %d (max item size is %d)", Arrays.copyOf(new Object[]{Integer.valueOf(this.f306234d), Long.valueOf(this.f306235e.filePersistenceConfig.getMaxItemSize())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: FileEventBatchWriter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: uf0.k$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ File f306236d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(File file) {
            super(0);
            this.f306236d = file;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Unable to write metadata file: %s", Arrays.copyOf(new Object[]{this.f306236d.getPath()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    public C75586k(@NotNull File batchFile, File file, @NotNull InterfaceC79371h<RawBatchEvent> eventsWriter, @NotNull InterfaceC79370g metadataReaderWriter, @NotNull FilePersistenceConfig filePersistenceConfig, @NotNull InterfaceC75581f batchWriteEventListener, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(batchFile, "batchFile");
        Intrinsics.checkNotNullParameter(eventsWriter, "eventsWriter");
        Intrinsics.checkNotNullParameter(metadataReaderWriter, "metadataReaderWriter");
        Intrinsics.checkNotNullParameter(filePersistenceConfig, "filePersistenceConfig");
        Intrinsics.checkNotNullParameter(batchWriteEventListener, "batchWriteEventListener");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.batchFile = batchFile;
        this.metadataFile = file;
        this.eventsWriter = eventsWriter;
        this.metadataReaderWriter = metadataReaderWriter;
        this.filePersistenceConfig = filePersistenceConfig;
        this.batchWriteEventListener = batchWriteEventListener;
        this.internalLogger = internalLogger;
    }

    @Override // ff0.InterfaceC27077b
    /* renamed from: a */
    public boolean mo80390a(@NotNull RawBatchEvent event, byte[] batchMetadata, @NotNull EnumC27078c eventType) {
        File file;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (event.getData().length == 0) {
            return true;
        }
        if (!m236872c(event.getData().length) || !this.eventsWriter.mo250171b(this.batchFile, event, true)) {
            return false;
        }
        this.batchWriteEventListener.mo236860a(event.getData().length);
        if (batchMetadata != null) {
            if ((!(batchMetadata.length == 0)) && (file = this.metadataFile) != null) {
                m236873d(file, batchMetadata);
            }
        }
        return true;
    }

    /* renamed from: c */
    public final boolean m236872c(int eventSize) {
        if (eventSize <= this.filePersistenceConfig.getMaxItemSize()) {
            return true;
        }
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new b(eventSize, this), null, false, null, 56, null);
        return false;
    }

    /* renamed from: d */
    public final void m236873d(File metadataFile, byte[] metadata) {
        if (this.metadataReaderWriter.mo250171b(metadataFile, metadata, false)) {
            return;
        }
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new c(metadataFile), null, false, null, 56, null);
    }
}
