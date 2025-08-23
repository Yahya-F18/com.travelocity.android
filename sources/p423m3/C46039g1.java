package p423m3;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.InputDevice;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import java.util.Objects;
import p397l3.InterfaceC42827j;

/* compiled from: ViewConfigurationCompat.java */
/* renamed from: m3.g1 */
/* loaded from: classes.dex */
public final class C46039g1 {

    /* compiled from: ViewConfigurationCompat.java */
    /* renamed from: m3.g1$a */
    public static class a {
        /* renamed from: a */
        public static float m145278a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHorizontalScrollFactor();
        }

        /* renamed from: b */
        public static float m145279b(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledVerticalScrollFactor();
        }
    }

    /* compiled from: ViewConfigurationCompat.java */
    /* renamed from: m3.g1$b */
    public static class b {
        /* renamed from: a */
        public static int m145280a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHoverSlop();
        }

        /* renamed from: b */
        public static boolean m145281b(ViewConfiguration viewConfiguration) {
            return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
        }
    }

    /* compiled from: ViewConfigurationCompat.java */
    /* renamed from: m3.g1$c */
    public static class c {
        /* renamed from: a */
        public static int m145282a(@NonNull ViewConfiguration viewConfiguration, int i14, int i15, int i16) {
            return viewConfiguration.getScaledMaximumFlingVelocity(i14, i15, i16);
        }

        /* renamed from: b */
        public static int m145283b(@NonNull ViewConfiguration viewConfiguration, int i14, int i15, int i16) {
            return viewConfiguration.getScaledMinimumFlingVelocity(i14, i15, i16);
        }
    }

    /* renamed from: a */
    public static int m145268a(Resources resources, int i14, InterfaceC42827j<Integer> interfaceC42827j, int i15) {
        int dimensionPixelSize;
        return i14 != -1 ? (i14 == 0 || (dimensionPixelSize = resources.getDimensionPixelSize(i14)) < 0) ? i15 : dimensionPixelSize : interfaceC42827j.get().intValue();
    }

    /* renamed from: b */
    public static int m145269b(Resources resources, String str, String str2) {
        return resources.getIdentifier(str, str2, "android");
    }

    /* renamed from: c */
    public static int m145270c(Resources resources, int i14, int i15) {
        if (i14 == 4194304 && i15 == 26) {
            return m145269b(resources, "config_viewMaxRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    /* renamed from: d */
    public static int m145271d(Resources resources, int i14, int i15) {
        if (i14 == 4194304 && i15 == 26) {
            return m145269b(resources, "config_viewMinRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    /* renamed from: e */
    public static float m145272e(@NonNull ViewConfiguration viewConfiguration, @NonNull Context context) {
        return a.m145278a(viewConfiguration);
    }

    /* renamed from: f */
    public static int m145273f(@NonNull Context context, @NonNull final ViewConfiguration viewConfiguration, int i14, int i15, int i16) {
        if (Build.VERSION.SDK_INT >= 34) {
            return c.m145282a(viewConfiguration, i14, i15, i16);
        }
        if (!m145276i(i14, i15, i16)) {
            return Integer.MIN_VALUE;
        }
        Resources resources = context.getResources();
        int iM145270c = m145270c(resources, i16, i15);
        Objects.requireNonNull(viewConfiguration);
        return m145268a(resources, iM145270c, new InterfaceC42827j() { // from class: m3.e1
            @Override // p397l3.InterfaceC42827j
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMaximumFlingVelocity());
            }
        }, Integer.MIN_VALUE);
    }

    /* renamed from: g */
    public static int m145274g(@NonNull Context context, @NonNull final ViewConfiguration viewConfiguration, int i14, int i15, int i16) {
        if (Build.VERSION.SDK_INT >= 34) {
            return c.m145283b(viewConfiguration, i14, i15, i16);
        }
        if (!m145276i(i14, i15, i16)) {
            return Integer.MAX_VALUE;
        }
        Resources resources = context.getResources();
        int iM145271d = m145271d(resources, i16, i15);
        Objects.requireNonNull(viewConfiguration);
        return m145268a(resources, iM145271d, new InterfaceC42827j() { // from class: m3.f1
            @Override // p397l3.InterfaceC42827j
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMinimumFlingVelocity());
            }
        }, Integer.MAX_VALUE);
    }

    /* renamed from: h */
    public static float m145275h(@NonNull ViewConfiguration viewConfiguration, @NonNull Context context) {
        return a.m145279b(viewConfiguration);
    }

    /* renamed from: i */
    public static boolean m145276i(int i14, int i15, int i16) {
        InputDevice device = InputDevice.getDevice(i14);
        return (device == null || device.getMotionRange(i15, i16) == null) ? false : true;
    }

    /* renamed from: j */
    public static boolean m145277j(@NonNull ViewConfiguration viewConfiguration, @NonNull Context context) {
        return b.m145281b(viewConfiguration);
    }
}
