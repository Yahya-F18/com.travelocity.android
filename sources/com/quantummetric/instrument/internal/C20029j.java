package com.quantummetric.instrument.internal;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Switch;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.AlertDialogLayout;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.graphics.InterfaceC3202n0;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.platform.AndroidComposeView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.facebook.react.views.view.ReactViewGroup;
import com.google.android.material.bottomnavigation.BottomNavigationItemView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import io.flutter.embedding.android.FlutterView;
import java.lang.reflect.Field;
import kotlin.InterfaceC53434f1;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.brotli.dec.BrotliInputStream;
import p469o9.C57178i;

/* renamed from: com.quantummetric.instrument.internal.j */
/* loaded from: classes11.dex */
public final class C20029j {

    /* renamed from: A */
    private static boolean f67876A = false;

    /* renamed from: B */
    private static boolean f67877B = false;

    /* renamed from: a */
    public static boolean f67878a = true;

    /* renamed from: b */
    public static boolean f67879b;

    /* renamed from: c */
    static boolean f67880c;

    /* renamed from: d */
    public static boolean f67881d;

    /* renamed from: e */
    private static boolean f67882e;

    /* renamed from: f */
    private static boolean f67883f;

    /* renamed from: g */
    private static boolean f67884g;

    /* renamed from: h */
    private static boolean f67885h;

    /* renamed from: i */
    private static boolean f67886i;

    /* renamed from: j */
    private static boolean f67887j;

    /* renamed from: k */
    private static boolean f67888k;

    /* renamed from: l */
    private static boolean f67889l;

    /* renamed from: m */
    private static boolean f67890m;

    /* renamed from: n */
    private static boolean f67891n;

    /* renamed from: o */
    private static boolean f67892o;

    /* renamed from: p */
    private static boolean f67893p;

    /* renamed from: q */
    private static boolean f67894q;

    /* renamed from: r */
    private static boolean f67895r;

    /* renamed from: s */
    private static boolean f67896s;

    /* renamed from: t */
    private static boolean f67897t;

    /* renamed from: u */
    private static boolean f67898u;

    /* renamed from: v */
    private static boolean f67899v;

    /* renamed from: w */
    private static boolean f67900w;

    /* renamed from: x */
    private static boolean f67901x;

    /* renamed from: y */
    private static boolean f67902y;

    /* renamed from: z */
    private static boolean f67903z;

    /* renamed from: a */
    public static void m57325a() {
        try {
            f67882e = RecyclerView.class.isInterface();
            f67883f = true;
        } catch (Throwable unused) {
            f67882e = !f67882e;
            f67883f = false;
        }
        try {
            f67882e = ViewPager.class.isInterface();
            f67884g = true;
        } catch (Throwable unused2) {
            f67882e = !f67882e;
            f67884g = false;
        }
        try {
            f67882e = AlertDialogLayout.class.isInterface();
        } catch (Throwable unused3) {
            f67882e = !f67882e;
        }
        try {
            f67882e = FragmentActivity.class.isInterface();
            f67880c = true;
        } catch (Throwable unused4) {
            f67882e = !f67882e;
            f67880c = false;
        }
        try {
            f67882e = TextInputLayout.class.isInterface();
            f67885h = true;
            f67886i = !TextInputLayout.class.getName().contains("support");
        } catch (Throwable unused5) {
            f67885h = false;
        }
        try {
            f67882e = TextInputEditText.class.isInterface();
            f67887j = true;
        } catch (Throwable unused6) {
            f67887j = false;
        }
        try {
            f67882e = Chip.class.isInterface();
            f67888k = true;
        } catch (Throwable unused7) {
            f67888k = false;
        }
        try {
            f67882e = CardView.class.isInterface();
            f67889l = true;
        } catch (Throwable unused8) {
            f67889l = false;
        }
        try {
            f67882e = Interceptor.class.isInterface();
            f67890m = true;
        } catch (Throwable unused9) {
            f67890m = false;
        }
        try {
            f67882e = BrotliInputStream.class.isInterface();
            f67891n = true;
        } catch (Throwable unused10) {
            f67891n = false;
        }
        try {
            f67882e = RoundedBitmapDrawable.class.isInterface();
            f67892o = true;
        } catch (Throwable unused11) {
            f67892o = false;
        }
        try {
            f67882e = DrawerArrowDrawable.class.isInterface();
            f67893p = true;
        } catch (Throwable unused12) {
            f67893p = false;
        }
        try {
            f67882e = BottomNavigationItemView.class.isInterface();
            f67894q = true;
        } catch (Throwable unused13) {
            f67894q = false;
        }
        if (!f67879b) {
            try {
                f67882e = ReactViewGroup.class.isInterface();
                f67879b = true;
                m57345e();
            } catch (Throwable unused14) {
                f67879b = false;
            }
        }
        try {
            f67882e = SwitchCompat.class.isInterface();
            f67895r = true;
        } catch (Throwable unused15) {
            f67895r = false;
        }
        try {
            f67882e = ActionMenuItemView.class.isInterface();
            f67896s = true;
        } catch (Throwable unused16) {
            f67896s = false;
        }
        try {
            f67882e = MaterialShapeDrawable.class.isInterface();
            f67897t = true;
        } catch (Throwable unused17) {
            f67897t = false;
        }
        try {
            f67882e = MaterialButton.class.isInterface();
            f67898u = true;
        } catch (Throwable unused18) {
            f67898u = false;
        }
        try {
            f67882e = AndroidComposeView.class.isInterface();
            f67881d = true;
            C19905aa.m56167a();
            try {
                C19994df.f67406n = ((Integer) C19905aa.m56168b(null, C3067R.id.class, "compose_view_saveable_id_tag")).intValue();
            } catch (Throwable unused19) {
            }
        } catch (Throwable unused20) {
            f67881d = false;
        }
        try {
            f67882e = LayoutNode.class.isInterface();
            f67899v = true;
            try {
                f67882e = InterfaceC53434f1.class.isInterface();
                f67900w = true;
            } catch (Throwable unused21) {
                f67900w = false;
            }
            try {
                f67882e = InterfaceC3202n0.class.isInterface();
                f67901x = true;
            } catch (Throwable unused22) {
                f67901x = false;
            }
        } catch (Throwable unused23) {
            f67899v = false;
        }
        try {
            f67882e = C57178i.class.isInterface();
            f67902y = true;
        } catch (Throwable unused24) {
            f67902y = false;
        }
        try {
            f67882e = AlertDialogLayout.class.isInterface();
            f67903z = true;
        } catch (Throwable unused25) {
            f67903z = false;
        }
        try {
            f67882e = NestedScrollView.class.isInterface();
            f67876A = true;
        } catch (Throwable unused26) {
            f67876A = false;
        }
        try {
            f67882e = FlutterView.class.isInterface();
            f67877B = true;
        } catch (Throwable unused27) {
            f67877B = false;
        }
    }

    /* renamed from: b */
    public static boolean m57331b() {
        return f67886i;
    }

    /* renamed from: c */
    public static boolean m57336c() {
        return f67891n;
    }

    /* renamed from: d */
    public static void m57341d() {
        if (f67879b) {
            return;
        }
        try {
            f67882e = ReactViewGroup.class.isInterface();
            f67879b = true;
            m57345e();
        } catch (Throwable unused) {
            f67879b = false;
        }
    }

    /* renamed from: e */
    private static void m57345e() {
        try {
            Field declaredField = Class.forName("com.facebook.react.R$id").getDeclaredField("react_test_id");
            declaredField.setAccessible(true);
            C19994df.f67405m = ((Integer) declaredField.get(null)).intValue();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: f */
    public static boolean m57348f(View view) {
        return f67889l && (view instanceof CardView);
    }

    /* renamed from: g */
    public static boolean m57350g(View view) {
        return C19994df.f67400h && view != null && view.getClass().getName().equals("com.reactnativenavigation.react.ReactView");
    }

    /* renamed from: h */
    public static boolean m57352h(View view) {
        return f67894q && (view instanceof BottomNavigationItemView);
    }

    /* renamed from: i */
    public static boolean m57353i(View view) {
        return f67895r && (view instanceof SwitchCompat);
    }

    /* renamed from: j */
    public static boolean m57354j(View view) {
        return (f67895r && (view instanceof SwitchCompat)) || (view instanceof Switch);
    }

    /* renamed from: k */
    public static boolean m57355k(View view) {
        return f67879b && view.getClass().getName().contains("com.BV.LinearGradient");
    }

    /* renamed from: l */
    public static boolean m57356l(View view) {
        return false;
    }

    /* renamed from: m */
    public static boolean m57357m(View view) {
        return f67881d && (view instanceof AndroidComposeView);
    }

    /* renamed from: n */
    public static boolean m57358n(View view) {
        return f67896s && (view instanceof ActionMenuItemView);
    }

    /* renamed from: o */
    public static boolean m57359o(View view) {
        return f67898u && (view instanceof MaterialButton);
    }

    /* renamed from: p */
    public static boolean m57360p(View view) {
        return f67903z && (view instanceof AlertDialogLayout);
    }

    /* renamed from: q */
    public static boolean m57361q(View view) {
        return false;
    }

    /* renamed from: a */
    public static boolean m57326a(Activity activity) {
        return f67880c && (activity instanceof FragmentActivity);
    }

    /* renamed from: b */
    public static boolean m57332b(Drawable drawable) {
        return f67893p && (drawable instanceof DrawerArrowDrawable);
    }

    /* renamed from: c */
    public static boolean m57337c(Drawable drawable) {
        return drawable != null && drawable.getClass().getName().contains("com.facebook.drawee.generic");
    }

    /* renamed from: d */
    public static boolean m57342d(Drawable drawable) {
        return f67897t && (drawable instanceof MaterialShapeDrawable);
    }

    /* renamed from: e */
    public static boolean m57346e(View view) {
        return f67888k && (view instanceof Chip);
    }

    /* renamed from: f */
    public static boolean m57349f(Object obj) {
        return f67902y && (obj instanceof C57178i);
    }

    /* renamed from: g */
    public static boolean m57351g(Object obj) {
        return f67876A && (obj instanceof NestedScrollView);
    }

    /* renamed from: a */
    public static boolean m57327a(Drawable drawable) {
        return f67892o && (drawable instanceof RoundedBitmapDrawable);
    }

    /* renamed from: b */
    public static boolean m57333b(View view) {
        return f67884g && (view instanceof ViewPager);
    }

    /* renamed from: c */
    public static boolean m57338c(View view) {
        return f67885h && (view instanceof TextInputLayout);
    }

    /* renamed from: d */
    public static boolean m57343d(View view) {
        return f67887j && (view instanceof TextInputEditText);
    }

    /* renamed from: e */
    public static boolean m57347e(Object obj) {
        return f67901x && (obj instanceof InterfaceC3202n0);
    }

    /* renamed from: a */
    public static boolean m57328a(View view) {
        return f67883f && (view instanceof RecyclerView);
    }

    /* renamed from: b */
    public static boolean m57334b(Object obj) {
        return f67890m && (obj instanceof Response);
    }

    /* renamed from: c */
    public static boolean m57339c(Object obj) {
        return f67899v && (obj instanceof LayoutNode);
    }

    /* renamed from: d */
    public static boolean m57344d(Object obj) {
        return f67900w && (obj instanceof InterfaceC53434f1);
    }

    /* renamed from: a */
    public static boolean m57329a(Object obj) {
        return f67890m && (obj instanceof Request);
    }

    /* renamed from: b */
    public static boolean m57335b(String str) {
        return C19994df.f67400h && "ReactViewBackgroundDrawable".equals(str);
    }

    /* renamed from: c */
    public static boolean m57340c(String str) {
        return f67879b && str.equals("QuantumView");
    }

    /* renamed from: a */
    public static boolean m57330a(String str) {
        return C19994df.f67400h && "SvgView".equals(str);
    }
}
