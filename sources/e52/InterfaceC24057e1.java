package e52;

import android.content.Context;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsLinkLauncher.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J3\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Le52/e1;", "", "Landroid/content/Context;", "context", "", "url", "", "openExternally", Constants.OPEN_LAUNCH_SCREEN_ON_BACK, "", "launchUrl", "(Landroid/content/Context;Ljava/lang/String;ZZ)V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e52.e1 */
/* loaded from: classes19.dex */
public interface InterfaceC24057e1 {

    /* compiled from: FlightsLinkLauncher.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.e1$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m70876a(InterfaceC24057e1 interfaceC24057e1, Context context, String str, boolean z14, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchUrl");
            }
            if ((i14 & 4) != 0) {
                z14 = false;
            }
            if ((i14 & 8) != 0) {
                z15 = false;
            }
            interfaceC24057e1.launchUrl(context, str, z14, z15);
        }
    }

    void launchUrl(@NotNull Context context, @NotNull String url, boolean openExternally, boolean openLaunchScreenOnBack);
}
