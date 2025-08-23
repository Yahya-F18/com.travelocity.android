package as1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tr1.C74043a;

/* compiled from: AnalyticsCore.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"Las1/a;", "", "Ltr1/a;", "getAnalytics", "()Ltr1/a;", "analytics", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as1.a */
/* loaded from: classes18.dex */
public interface InterfaceC5358a {

    /* compiled from: AnalyticsCore.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: as1.a$a */
    public static final class a {
        /* renamed from: a */
        public static void m24988a(@NotNull InterfaceC5358a interfaceC5358a, AnalyticsUiState analyticsUiState) {
            if (analyticsUiState != null) {
                interfaceC5358a.getAnalytics().m233478n(analyticsUiState);
            }
        }
    }

    @NotNull
    C74043a getAnalytics();
}
