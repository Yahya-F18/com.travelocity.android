package wf0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yh0.InterfaceC85432a;

/* compiled from: FileReaderWriter.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, m122960d2 = {"Lwf0/g;", "Lwf0/h;", "", "Lwf0/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: wf0.g */
/* loaded from: classes17.dex */
public interface InterfaceC79370g extends InterfaceC79371h<byte[]>, InterfaceC79369f<byte[]> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f327264a;

    /* compiled from: FileReaderWriter.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lwf0/g$a;", "", "<init>", "()V", "Lbf0/a;", "internalLogger", "Lyh0/a;", "encryption", "Lwf0/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbf0/a;Lyh0/a;)Lwf0/g;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: wf0.g$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f327264a = new Companion();

        @NotNull
        /* renamed from: a */
        public final InterfaceC79370g m250222a(@NotNull InterfaceC6448a internalLogger, InterfaceC85432a encryption) {
            Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
            C79373j c79373j = new C79373j(internalLogger);
            return encryption == null ? c79373j : new C79364a(encryption, c79373j, internalLogger);
        }
    }
}
