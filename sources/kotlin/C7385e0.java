package kotlin;

import android.content.Context;
import android.os.Build;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidFontResolveInterceptor.android.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lc2/e0;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)I", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: c2.e0 */
/* loaded from: classes.dex */
public final class C7385e0 {

    /* renamed from: a */
    @NotNull
    public static final C7385e0 f38258a = new C7385e0();

    /* renamed from: a */
    public final int m31084a(@NotNull Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C7387f0.f38259a.m31086a(context);
        }
        return 0;
    }
}
