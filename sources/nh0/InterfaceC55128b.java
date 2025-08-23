package nh0;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import java.util.List;
import kf0.ThreadDump;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import pg0.AbstractC60023a;
import zg0.EnumC87226e;
import zg0.InterfaceC87227f;

/* compiled from: AdvancedRumMonitor.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\ba\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0003H&¢\u0006\u0004\b\f\u0010\u0005J5\u0010\u0015\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\bH&¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lnh0/b;", "Lzg0/f;", "Lnh0/a;", "", "x", "()V", "", "durationNs", "", "target", "j", "(JLjava/lang/String;)V", "k", GrowthMobileProviderImpl.MESSAGE, "Lzg0/e;", "source", "", "throwable", "", "Lkf0/b;", "threads", "g", "(Ljava/lang/String;Lzg0/e;Ljava/lang/Throwable;Ljava/util/List;)V", "viewId", "Lnh0/h;", "event", "l", "(Ljava/lang/String;Lnh0/h;)V", "u", "Lpg0/a;", "telemetryEvent", "z", "(Lpg0/a;)V", "testId", "resultId", "i", "(Ljava/lang/String;Ljava/lang/String;)V", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: nh0.b */
/* loaded from: classes17.dex */
public interface InterfaceC55128b extends InterfaceC87227f, InterfaceC55127a {
    /* renamed from: g */
    void mo171536g(@NotNull String message, @NotNull EnumC87226e source, @NotNull Throwable throwable, @NotNull List<ThreadDump> threads);

    /* renamed from: i */
    void mo171537i(@NotNull String testId, @NotNull String resultId);

    /* renamed from: j */
    void mo171538j(long durationNs, @NotNull String target);

    /* renamed from: k */
    void mo171539k();

    /* renamed from: l */
    void mo171540l(@NotNull String viewId, @NotNull AbstractC55134h event);

    /* renamed from: u */
    void mo171541u(@NotNull String viewId, @NotNull AbstractC55134h event);

    /* renamed from: x */
    void mo171542x();

    /* renamed from: z */
    void mo171543z(@NotNull AbstractC60023a telemetryEvent);
}
