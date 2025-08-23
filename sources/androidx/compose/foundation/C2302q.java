package androidx.compose.foundation;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.p019ui.input.key.C3254d;
import androidx.compose.p019ui.input.key.C3255e;
import androidx.compose.p019ui.input.key.C3259i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p501p1.C59272i;
import p501p1.InterfaceC59266g;

/* compiled from: Clickable.android.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\"\u001a\u0010\u000b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0018\u0010\u000f\u001a\u00020\u0001*\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u0018\u0010\u0011\u001a\u00020\u0001*\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000e\"\u0018\u0010\u0013\u001a\u00020\u0001*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0014"}, m122960d2 = {"Lp1/g;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lp1/g;)Z", "Landroid/view/View;", "e", "(Landroid/view/View;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "()J", "TapIndicationDelay", "Landroidx/compose/ui/input/key/c;", PhoneLaunchActivity.TAG, "(Landroid/view/KeyEvent;)Z", "isPress", "b", "isClick", "d", "isEnter", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.q */
/* loaded from: classes.dex */
public final class C2302q {

    /* renamed from: a */
    public static final long f11623a = ViewConfiguration.getTapTimeout();

    /* renamed from: a */
    public static final long m8618a() {
        return f11623a;
    }

    /* renamed from: b */
    public static final boolean m8619b(@NotNull KeyEvent keyEvent) {
        return C3254d.m13819e(C3255e.m13824b(keyEvent), C3254d.INSTANCE.m13821b()) && m8621d(keyEvent);
    }

    /* renamed from: c */
    public static final boolean m8620c(@NotNull InterfaceC59266g interfaceC59266g) {
        return m8622e(C59272i.m185276a(interfaceC59266g));
    }

    /* renamed from: d */
    public static final boolean m8621d(KeyEvent keyEvent) {
        int iM13834b = C3259i.m13834b(C3255e.m13823a(keyEvent));
        return iM13834b == 23 || iM13834b == 66 || iM13834b == 160;
    }

    /* renamed from: e */
    public static final boolean m8622e(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = viewGroup.getParent();
        }
        return false;
    }

    /* renamed from: f */
    public static final boolean m8623f(@NotNull KeyEvent keyEvent) {
        return C3254d.m13819e(C3255e.m13824b(keyEvent), C3254d.INSTANCE.m13820a()) && m8621d(keyEvent);
    }
}
