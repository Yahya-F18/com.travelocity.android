package d23;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULPerformanceTrackerProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Ld23/i;", "", "", "screenId", "", "screenStart", "(Ljava/lang/String;)V", "componentId", "componentReadyForInteraction", "(Ljava/lang/String;Ljava/lang/String;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: d23.i */
/* loaded from: classes3.dex */
public interface InterfaceC21207i {
    void componentReadyForInteraction(@NotNull String screenId, @NotNull String componentId);

    void screenStart(@NotNull String screenId);
}
