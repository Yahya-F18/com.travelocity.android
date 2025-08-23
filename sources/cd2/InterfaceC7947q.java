package cd2;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingConfig.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u0007J\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcd2/q;", "", "", "getLegacyScreenId", "()Ljava/lang/String;", "", "isPreBundleBannerActive", "()Z", "isInstallmentPlanEnabled", "fromPackages", "isOneKeyEnabled", "isQuickFilterEnabled", "shouldShowNewPackageLoading", "isPrefetchingEnabled", "", "fullPageSize", "()I", "isFromVrboBrand", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.q */
/* loaded from: classes19.dex */
public interface InterfaceC7947q {

    /* compiled from: LodgingPropertyListingConfig.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.q$a */
    public static final class a {
        /* renamed from: a */
        public static int m32671a(@NotNull InterfaceC7947q interfaceC7947q) {
            return 100;
        }

        /* renamed from: b */
        public static String m32672b(@NotNull InterfaceC7947q interfaceC7947q) {
            return null;
        }

        /* renamed from: c */
        public static boolean m32673c(@NotNull InterfaceC7947q interfaceC7947q) {
            return false;
        }

        /* renamed from: d */
        public static boolean m32674d(@NotNull InterfaceC7947q interfaceC7947q) {
            return false;
        }

        /* renamed from: e */
        public static boolean m32675e(@NotNull InterfaceC7947q interfaceC7947q) {
            return false;
        }

        /* renamed from: f */
        public static boolean m32676f(@NotNull InterfaceC7947q interfaceC7947q) {
            return false;
        }
    }

    boolean fromPackages();

    int fullPageSize();

    String getLegacyScreenId();

    boolean isFromVrboBrand();

    boolean isInstallmentPlanEnabled();

    boolean isOneKeyEnabled();

    boolean isPreBundleBannerActive();

    boolean isPrefetchingEnabled();

    boolean isQuickFilterEnabled();

    boolean shouldShowNewPackageLoading();
}
