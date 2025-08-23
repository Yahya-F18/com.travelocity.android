package bh0;

import android.app.ApplicationExitInfo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19435m;
import ff0.InterfaceC27076a;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LateCrashReporter.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J-\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H'¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lbh0/h;", "", "", "event", "Lff0/a;", "rumWriter", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;Lff0/a;)V", "Landroid/app/ApplicationExitInfo;", "anrExitInfo", "Lcom/google/gson/m;", "lastRumViewEventJson", "b", "(Landroid/app/ApplicationExitInfo;Lcom/google/gson/m;Lff0/a;)V", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: bh0.h */
/* loaded from: classes17.dex */
public interface InterfaceC6535h {
    /* renamed from: a */
    void mo28441a(@NotNull Map<?, ?> event, @NotNull InterfaceC27076a<Object> rumWriter);

    /* renamed from: b */
    void mo28442b(@NotNull ApplicationExitInfo anrExitInfo, @NotNull C19435m lastRumViewEventJson, @NotNull InterfaceC27076a<Object> rumWriter);
}
