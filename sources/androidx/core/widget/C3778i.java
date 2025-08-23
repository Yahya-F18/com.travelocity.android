package androidx.core.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.Editable;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import p369k3.C38635d;
import p397l3.C42826i;

/* compiled from: TextViewCompat.java */
/* renamed from: androidx.core.widget.i */
/* loaded from: classes.dex */
public final class C3778i {

    /* compiled from: TextViewCompat.java */
    /* renamed from: androidx.core.widget.i$a */
    public static class a {
        /* renamed from: a */
        public static int m16643a(TextView textView) {
            return textView.getBreakStrategy();
        }

        /* renamed from: b */
        public static ColorStateList m16644b(TextView textView) {
            return textView.getCompoundDrawableTintList();
        }

        /* renamed from: c */
        public static PorterDuff.Mode m16645c(TextView textView) {
            return textView.getCompoundDrawableTintMode();
        }

        /* renamed from: d */
        public static int m16646d(TextView textView) {
            return textView.getHyphenationFrequency();
        }

        /* renamed from: e */
        public static void m16647e(TextView textView, int i14) {
            textView.setBreakStrategy(i14);
        }

        /* renamed from: f */
        public static void m16648f(TextView textView, ColorStateList colorStateList) {
            textView.setCompoundDrawableTintList(colorStateList);
        }

        /* renamed from: g */
        public static void m16649g(TextView textView, PorterDuff.Mode mode) {
            textView.setCompoundDrawableTintMode(mode);
        }

        /* renamed from: h */
        public static void m16650h(TextView textView, int i14) {
            textView.setHyphenationFrequency(i14);
        }
    }

    /* compiled from: TextViewCompat.java */
    /* renamed from: androidx.core.widget.i$c */
    public static class c {
        /* renamed from: a */
        public static void m16655a(@NonNull TextView textView, int i14, float f14) {
            textView.setLineHeight(i14, f14);
        }
    }

    /* compiled from: TextViewCompat.java */
    /* renamed from: androidx.core.widget.i$d */
    public static class d implements ActionMode.Callback {

        /* renamed from: a */
        public final ActionMode.Callback f21257a;

        /* renamed from: b */
        public final TextView f21258b;

        /* renamed from: c */
        public Class<?> f21259c;

        /* renamed from: d */
        public Method f21260d;

        /* renamed from: e */
        public boolean f21261e;

        /* renamed from: f */
        public boolean f21262f;

        /* renamed from: a */
        public final Intent m16656a() {
            return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        }

        /* renamed from: b */
        public final Intent m16657b(ResolveInfo resolveInfo, TextView textView) {
            Intent intentPutExtra = m16656a().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !m16660e(textView));
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            return intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
        }

        /* renamed from: c */
        public final List<ResolveInfo> m16658c(Context context, PackageManager packageManager) {
            ArrayList arrayList = new ArrayList();
            if (context instanceof Activity) {
                for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(m16656a(), 0)) {
                    if (m16661f(resolveInfo, context)) {
                        arrayList.add(resolveInfo);
                    }
                }
            }
            return arrayList;
        }

        @NonNull
        /* renamed from: d */
        public ActionMode.Callback m16659d() {
            return this.f21257a;
        }

        /* renamed from: e */
        public final boolean m16660e(TextView textView) {
            return (textView instanceof Editable) && textView.onCheckIsTextEditor() && textView.isEnabled();
        }

        /* renamed from: f */
        public final boolean m16661f(ResolveInfo resolveInfo, Context context) {
            if (context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                return true;
            }
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (!activityInfo.exported) {
                return false;
            }
            String str = activityInfo.permission;
            return str == null || context.checkSelfPermission(str) == 0;
        }

        /* renamed from: g */
        public final void m16662g(Menu menu) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
            Context context = this.f21258b.getContext();
            PackageManager packageManager = context.getPackageManager();
            boolean z14 = this.f21262f;
            Class cls = Integer.TYPE;
            if (!z14) {
                this.f21262f = true;
                try {
                    Class<?> cls2 = Class.forName("com.android.internal.view.menu.MenuBuilder");
                    this.f21259c = cls2;
                    this.f21260d = cls2.getDeclaredMethod("removeItemAt", cls);
                    this.f21261e = true;
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    this.f21259c = null;
                    this.f21260d = null;
                    this.f21261e = false;
                }
            }
            try {
                Method declaredMethod = (this.f21261e && this.f21259c.isInstance(menu)) ? this.f21260d : menu.getClass().getDeclaredMethod("removeItemAt", cls);
                for (int size = menu.size() - 1; size >= 0; size--) {
                    MenuItem item = menu.getItem(size);
                    if (item.getIntent() != null && "android.intent.action.PROCESS_TEXT".equals(item.getIntent().getAction())) {
                        declaredMethod.invoke(menu, Integer.valueOf(size));
                    }
                }
                List<ResolveInfo> listM16658c = m16658c(context, packageManager);
                for (int i14 = 0; i14 < listM16658c.size(); i14++) {
                    ResolveInfo resolveInfo = listM16658c.get(i14);
                    menu.add(0, 0, i14 + 100, resolveInfo.loadLabel(packageManager)).setIntent(m16657b(resolveInfo, this.f21258b)).setShowAsAction(1);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.f21257a.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.f21257a.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.f21257a.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
            m16662g(menu);
            return this.f21257a.onPrepareActionMode(actionMode, menu);
        }
    }

    @NonNull
    /* renamed from: a */
    public static Drawable[] m16625a(@NonNull TextView textView) {
        return textView.getCompoundDrawablesRelative();
    }

    /* renamed from: b */
    public static int m16626b(@NonNull TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    /* renamed from: c */
    public static int m16627c(@NonNull TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    /* renamed from: d */
    public static int m16628d(@NonNull TextView textView) {
        return textView.getMaxLines();
    }

    /* renamed from: e */
    public static int m16629e(@NonNull TextDirectionHeuristic textDirectionHeuristic) {
        TextDirectionHeuristic textDirectionHeuristic2;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        if (textDirectionHeuristic == textDirectionHeuristic3 || textDirectionHeuristic == (textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == textDirectionHeuristic2) {
            return 6;
        }
        return textDirectionHeuristic == textDirectionHeuristic3 ? 7 : 1;
    }

    @NonNull
    /* renamed from: f */
    public static C38635d.a m16630f(@NonNull TextView textView) {
        return new C38635d.a(b.m16653c(textView));
    }

    /* renamed from: g */
    public static void m16631g(@NonNull TextView textView, ColorStateList colorStateList) {
        C42826i.m135060g(textView);
        a.m16648f(textView, colorStateList);
    }

    /* renamed from: h */
    public static void m16632h(@NonNull TextView textView, PorterDuff.Mode mode) {
        C42826i.m135060g(textView);
        a.m16649g(textView, mode);
    }

    /* renamed from: i */
    public static void m16633i(@NonNull TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    /* renamed from: j */
    public static void m16634j(@NonNull TextView textView, int i14) {
        C42826i.m135057d(i14);
        b.m16654d(textView, i14);
    }

    /* renamed from: k */
    public static void m16635k(@NonNull TextView textView, int i14) {
        C42826i.m135057d(i14);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i15 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i14 > Math.abs(i15)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i14 - i15);
        }
    }

    /* renamed from: l */
    public static void m16636l(@NonNull TextView textView, int i14) {
        C42826i.m135057d(i14);
        if (i14 != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i14 - r0, 1.0f);
        }
    }

    /* renamed from: m */
    public static void m16637m(@NonNull TextView textView, int i14, float f14) {
        if (Build.VERSION.SDK_INT >= 34) {
            c.m16655a(textView, i14, f14);
        } else {
            m16636l(textView, Math.round(TypedValue.applyDimension(i14, f14, textView.getResources().getDisplayMetrics())));
        }
    }

    /* renamed from: n */
    public static void m16638n(@NonNull TextView textView, @NonNull C38635d c38635d) {
        textView.setText(b.m16651a(c38635d.m115545a()));
    }

    /* renamed from: o */
    public static void m16639o(@NonNull TextView textView, int i14) {
        textView.setTextAppearance(i14);
    }

    /* renamed from: p */
    public static void m16640p(@NonNull TextView textView, @NonNull C38635d.a aVar) {
        textView.setTextDirection(m16629e(aVar.m115549d()));
        textView.getPaint().set(aVar.m115550e());
        a.m16647e(textView, aVar.m115547b());
        a.m16650h(textView, aVar.m115548c());
    }

    /* renamed from: q */
    public static ActionMode.Callback m16641q(ActionMode.Callback callback) {
        return callback instanceof d ? ((d) callback).m16659d() : callback;
    }

    /* compiled from: TextViewCompat.java */
    /* renamed from: androidx.core.widget.i$b */
    public static class b {
        /* renamed from: b */
        public static String[] m16652b(DecimalFormatSymbols decimalFormatSymbols) {
            return decimalFormatSymbols.getDigitStrings();
        }

        /* renamed from: c */
        public static PrecomputedText.Params m16653c(TextView textView) {
            return textView.getTextMetricsParams();
        }

        /* renamed from: d */
        public static void m16654d(TextView textView, int i14) {
            textView.setFirstBaselineToTopHeight(i14);
        }

        /* renamed from: a */
        public static CharSequence m16651a(PrecomputedText precomputedText) {
            return precomputedText;
        }
    }

    /* renamed from: r */
    public static ActionMode.Callback m16642r(@NonNull TextView textView, ActionMode.Callback callback) {
        return callback;
    }
}
