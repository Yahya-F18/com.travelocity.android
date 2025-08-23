package androidx.compose.p019ui.window;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

/* compiled from: SecureFlagPolicy.android.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Landroidx/compose/ui/window/o;", "", "isSecureFlagSetOnParent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/window/o;Z)Z", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.window.p */
/* loaded from: classes.dex */
public final class C3642p {

    /* compiled from: SecureFlagPolicy.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.window.p$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20176a;

        static {
            int[] iArr = new int[EnumC3641o.values().length];
            try {
                iArr[EnumC3641o.SecureOff.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3641o.SecureOn.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3641o.Inherit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20176a = iArr;
        }
    }

    /* renamed from: a */
    public static final boolean m15564a(@NotNull EnumC3641o enumC3641o, boolean z14) {
        int i14 = a.f20176a[enumC3641o.ordinal()];
        if (i14 == 1) {
            return false;
        }
        if (i14 == 2) {
            return true;
        }
        if (i14 == 3) {
            return z14;
        }
        throw new NoWhenBranchMatchedException();
    }
}
