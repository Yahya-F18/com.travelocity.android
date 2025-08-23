package androidx.compose.foundation;

import android.view.View;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;

/* compiled from: PlatformMagnifier.android.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\ba\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013JR\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH&ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/e1;", "", "Landroid/view/View;", "view", "", "useTextDefault", "Ll2/k;", "size", "Ll2/h;", "cornerRadius", "elevation", "clippingEnabled", "Ll2/d;", "density", "", "initialZoom", "Landroidx/compose/foundation/d1;", "b", "(Landroid/view/View;ZJFFZLl2/d;F)Landroidx/compose/foundation/d1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "canUpdateZoom", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.e1 */
/* loaded from: classes.dex */
public interface InterfaceC1884e1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f9184a;

    /* compiled from: PlatformMagnifier.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/foundation/e1$a;", "", "<init>", "()V", "Landroidx/compose/foundation/e1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/foundation/e1;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.e1$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f9184a = new Companion();

        @NotNull
        /* renamed from: a */
        public final InterfaceC1884e1 m6784a() {
            if (C2304r0.m8642d(0, 1, null)) {
                return C1890g1.f9202b;
            }
            throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
        }
    }

    /* renamed from: a */
    boolean mo6782a();

    @NotNull
    /* renamed from: b */
    InterfaceC1876d1 mo6783b(@NotNull View view, boolean useTextDefault, long size, float cornerRadius, float elevation, boolean clippingEnabled, @NotNull InterfaceC42755d density, float initialZoom);
}
