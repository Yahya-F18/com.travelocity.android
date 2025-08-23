package p333j2;

import android.util.Log;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: PreviewLogger.android.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Lj2/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui-tooling_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: j2.c */
/* loaded from: classes.dex */
public final class C35997c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: PreviewLogger.android.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, m122960d2 = {"Lj2/c$a;", "", "<init>", "()V", "", GrowthMobileProviderImpl.MESSAGE, "", "throwable", "", "b", "(Ljava/lang/String;Ljava/lang/Throwable;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui-tooling_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: j2.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public static /* synthetic */ void m107723c(Companion companion, String str, Throwable th4, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                th4 = null;
            }
            companion.m107725b(str, th4);
        }

        /* renamed from: a */
        public final void m107724a(@NotNull String message, Throwable throwable) {
            Log.e("PreviewLogger", message, throwable);
        }

        /* renamed from: b */
        public final void m107725b(@NotNull String message, Throwable throwable) {
            Log.w("PreviewLogger", message, throwable);
        }

        public Companion() {
        }
    }
}
