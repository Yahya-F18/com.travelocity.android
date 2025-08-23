package lg0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import if0.BackPressureStrategy;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlushableExecutorService.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Llg0/a;", "Ljava/util/concurrent/ExecutorService;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: lg0.a */
/* loaded from: classes17.dex */
public interface InterfaceExecutorServiceC43844a extends ExecutorService {

    /* compiled from: FlushableExecutorService.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Llg0/a$a;", "", "Lbf0/a;", "internalLogger", "", "executorContext", "Lif0/b;", "backPressureStrategy", "Llg0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbf0/a;Ljava/lang/String;Lif0/b;)Llg0/a;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lg0.a$a */
    public interface a {
        @NotNull
        /* renamed from: a */
        InterfaceExecutorServiceC43844a mo137316a(@NotNull InterfaceC6448a internalLogger, @NotNull String executorContext, @NotNull BackPressureStrategy backPressureStrategy);
    }
}
