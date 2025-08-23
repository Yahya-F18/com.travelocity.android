package zf0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import ig0.C34216d;
import ig0.InterfaceC34215c;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import uf0.InterfaceC75584i;
import wf0.FilePersistenceConfig;
import wf0.InterfaceC79367d;
import wf0.InterfaceC79371h;

/* compiled from: SingleItemDataWriter.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0010\u0018\u0000 .*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0013B;\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00028\u0000H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00028\u0000H\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001f\u001a\u0004\b \u0010!R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\b#\u0010$R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\f\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u000e\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010,\u001a\u0004\b(\u0010-¨\u0006/"}, m122960d2 = {"Lzf0/b;", "", "T", "Luf0/i;", "Lwf0/d;", "fileOrchestrator", "Lig0/c;", "serializer", "Lwf0/h;", "", "fileWriter", "Lbf0/a;", "internalLogger", "Lwf0/e;", "filePersistenceConfig", "<init>", "(Lwf0/d;Lig0/c;Lwf0/h;Lbf0/a;Lwf0/e;)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V", "data", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "byteArray", "", "e", "([B)Z", "", "eventSize", "b", "(I)Z", "Lwf0/d;", "getFileOrchestrator$dd_sdk_android_core_release", "()Lwf0/d;", "Lig0/c;", "getSerializer$dd_sdk_android_core_release", "()Lig0/c;", "Lwf0/h;", "getFileWriter$dd_sdk_android_core_release", "()Lwf0/h;", "d", "Lbf0/a;", "getInternalLogger$dd_sdk_android_core_release", "()Lbf0/a;", "Lwf0/e;", "()Lwf0/e;", PhoneLaunchActivity.TAG, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: zf0.b */
/* loaded from: classes17.dex */
public class C87181b<T> implements InterfaceC75584i<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC79367d fileOrchestrator;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC34215c<T> serializer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC79371h<byte[]> fileWriter;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final FilePersistenceConfig filePersistenceConfig;

    /* compiled from: SingleItemDataWriter.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "T", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: zf0.b$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ int f360885d;

        /* renamed from: e */
        public final /* synthetic */ C87181b<T> f360886e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, C87181b<T> c87181b) {
            super(0);
            this.f360885d = i14;
            this.f360886e = c87181b;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Can't write data with size %d (max item size is %d)", Arrays.copyOf(new Object[]{Integer.valueOf(this.f360885d), Long.valueOf(this.f360886e.getFilePersistenceConfig().getMaxItemSize())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    public C87181b(@NotNull InterfaceC79367d fileOrchestrator, @NotNull InterfaceC34215c<T> serializer, @NotNull InterfaceC79371h<byte[]> fileWriter, @NotNull InterfaceC6448a internalLogger, @NotNull FilePersistenceConfig filePersistenceConfig) {
        Intrinsics.checkNotNullParameter(fileOrchestrator, "fileOrchestrator");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(fileWriter, "fileWriter");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(filePersistenceConfig, "filePersistenceConfig");
        this.fileOrchestrator = fileOrchestrator;
        this.serializer = serializer;
        this.fileWriter = fileWriter;
        this.internalLogger = internalLogger;
        this.filePersistenceConfig = filePersistenceConfig;
    }

    @Override // uf0.InterfaceC75584i
    /* renamed from: a */
    public void mo236870a(@NotNull T element) {
        Intrinsics.checkNotNullParameter(element, "element");
        m273909c(element);
    }

    /* renamed from: b */
    public final boolean m273908b(int eventSize) {
        if (eventSize <= this.filePersistenceConfig.getMaxItemSize()) {
            return true;
        }
        InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.USER, InterfaceC6448a.d.TELEMETRY), new b(eventSize, this), null, false, null, 56, null);
        return false;
    }

    /* renamed from: c */
    public final void m273909c(T data) {
        byte[] bArrM101937a = C34216d.m101937a(this.serializer, data, this.internalLogger);
        if (bArrM101937a == null) {
            return;
        }
        synchronized (this) {
            m273911e(bArrM101937a);
        }
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final FilePersistenceConfig getFilePersistenceConfig() {
        return this.filePersistenceConfig;
    }

    /* renamed from: e */
    public final boolean m273911e(byte[] byteArray) {
        File fileM250212a;
        if (m273908b(byteArray.length) && (fileM250212a = InterfaceC79367d.a.m250212a(this.fileOrchestrator, false, 1, null)) != null) {
            return this.fileWriter.mo250171b(fileM250212a, byteArray, false);
        }
        return false;
    }
}
