package p339j8;

import android.util.Log;
import androidx.window.extensions.WindowExtensionsProvider;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExtensionsUtil.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lj8/e;", "", "<init>", "()V", "", "b", "Ljava/lang/String;", "TAG", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "safeVendorApiLevel", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: j8.e */
/* loaded from: classes12.dex */
public final class C36230e {

    /* renamed from: a */
    @NotNull
    public static final C36230e f139023a = new C36230e();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = Reflection.m123839c(C36230e.class).mo123794y();

    /* renamed from: a */
    public final int m108363a() {
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError unused) {
            if (C36228c.f139015a.m108353a() != EnumC36235j.LOG) {
                return 0;
            }
            Log.d(TAG, "Embedding extension version not found");
            return 0;
        } catch (UnsupportedOperationException unused2) {
            if (C36228c.f139015a.m108353a() != EnumC36235j.LOG) {
                return 0;
            }
            Log.d(TAG, "Stub Extension");
            return 0;
        }
    }
}
