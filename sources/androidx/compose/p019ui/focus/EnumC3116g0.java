package androidx.compose.p019ui.focus;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* compiled from: FocusState.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/focus/g0;", "", "Landroidx/compose/ui/focus/f0;", "<init>", "(Ljava/lang/String;I)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "isFocused", "b", "hasFocus", "d", "e", PhoneLaunchActivity.TAG, "g", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.focus.g0 */
/* loaded from: classes.dex */
public enum EnumC3116g0 implements InterfaceC3114f0 {
    Active,
    ActiveParent,
    Captured,
    Inactive;

    /* compiled from: FocusState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.focus.g0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17981a;

        static {
            int[] iArr = new int[EnumC3116g0.values().length];
            try {
                iArr[EnumC3116g0.Captured.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3116g0.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3116g0.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3116g0.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f17981a = iArr;
        }
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3114f0
    /* renamed from: a */
    public boolean mo12972a() {
        int i14 = a.f17981a[ordinal()];
        if (i14 == 1 || i14 == 2) {
            return true;
        }
        if (i14 == 3 || i14 == 4) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3114f0
    /* renamed from: b */
    public boolean mo12973b() {
        int i14 = a.f17981a[ordinal()];
        if (i14 == 1 || i14 == 2 || i14 == 3) {
            return true;
        }
        if (i14 == 4) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }
}
