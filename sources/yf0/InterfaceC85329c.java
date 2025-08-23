package yf0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ff0.RawBatchEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wf0.InterfaceC79371h;
import yh0.InterfaceC85432a;

/* compiled from: BatchFileReaderWriter.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Lyf0/c;", "Lwf0/h;", "Lff0/f;", "Lyf0/b;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: yf0.c */
/* loaded from: classes17.dex */
public interface InterfaceC85329c extends InterfaceC79371h<RawBatchEvent>, InterfaceC85328b {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f352146a;

    /* compiled from: BatchFileReaderWriter.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lyf0/c$a;", "", "<init>", "()V", "Lbf0/a;", "internalLogger", "Lyh0/a;", "encryption", "Lyf0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbf0/a;Lyh0/a;)Lyf0/c;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.c$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f352146a = new Companion();

        @NotNull
        /* renamed from: a */
        public final InterfaceC85329c m268143a(@NotNull InterfaceC6448a internalLogger, InterfaceC85432a encryption) {
            Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
            C85331e c85331e = new C85331e(internalLogger);
            return encryption == null ? c85331e : new C85330d(encryption, c85331e, internalLogger);
        }
    }
}
