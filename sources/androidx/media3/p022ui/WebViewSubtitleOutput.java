package androidx.media3.p022ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.media3.common.util.C4197k0;
import androidx.media3.p022ui.SubtitleView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p261g5.C28880a;

/* loaded from: classes12.dex */
final class WebViewSubtitleOutput extends FrameLayout implements SubtitleView.InterfaceC4549a {

    /* renamed from: d */
    public final CanvasSubtitleOutput f25368d;

    /* renamed from: e */
    public final WebView f25369e;

    /* renamed from: f */
    public List<C28880a> f25370f;

    /* renamed from: g */
    public C4555a f25371g;

    /* renamed from: h */
    public float f25372h;

    /* renamed from: i */
    public int f25373i;

    /* renamed from: j */
    public float f25374j;

    /* renamed from: androidx.media3.ui.WebViewSubtitleOutput$a */
    public static /* synthetic */ class C4554a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f25376a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f25376a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25376a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25376a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public WebViewSubtitleOutput(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public static int m21876b(int i14) {
        if (i14 != 1) {
            return i14 != 2 ? 0 : -100;
        }
        return -50;
    }

    /* renamed from: c */
    public static String m21877c(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i14 = C4554a.f25376a[alignment.ordinal()];
        return i14 != 1 ? i14 != 2 ? "center" : "end" : "start";
    }

    /* renamed from: d */
    public static String m21878d(C4555a c4555a) {
        int i14 = c4555a.f25381d;
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? "unset" : C4197k0.m19196G("-0.05em -0.05em 0.15em %s", C4563e.m21966b(c4555a.f25382e)) : C4197k0.m19196G("0.06em 0.08em 0.15em %s", C4563e.m21966b(c4555a.f25382e)) : C4197k0.m19196G("0.1em 0.12em 0.15em %s", C4563e.m21966b(c4555a.f25382e)) : C4197k0.m19196G("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", C4563e.m21966b(c4555a.f25382e));
    }

    /* renamed from: f */
    public static String m21879f(int i14) {
        return i14 != 1 ? i14 != 2 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
    }

    /* renamed from: h */
    public static String m21880h(C28880a c28880a) {
        float f14 = c28880a.f107130q;
        if (f14 == 0.0f) {
            return "";
        }
        int i14 = c28880a.f107129p;
        return C4197k0.m19196G("%s(%.2fdeg)", (i14 == 2 || i14 == 1) ? "skewY" : "skewX", Float.valueOf(f14));
    }

    @Override // androidx.media3.p022ui.SubtitleView.InterfaceC4549a
    /* renamed from: a */
    public void mo21672a(List<C28880a> list, C4555a c4555a, float f14, int i14, float f15) {
        this.f25371g = c4555a;
        this.f25372h = f14;
        this.f25373i = i14;
        this.f25374j = f15;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i15 = 0; i15 < list.size(); i15++) {
            C28880a c28880a = list.get(i15);
            if (c28880a.f107117d != null) {
                arrayList.add(c28880a);
            } else {
                arrayList2.add(c28880a);
            }
        }
        if (!this.f25370f.isEmpty() || !arrayList2.isEmpty()) {
            this.f25370f = arrayList2;
            m21883i();
        }
        this.f25368d.mo21672a(arrayList, c4555a, f14, i14, f15);
        invalidate();
    }

    /* renamed from: e */
    public final String m21881e(int i14, float f14) {
        float fM21979f = C4574j0.m21979f(i14, f14, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return fM21979f == -3.4028235E38f ? "unset" : C4197k0.m19196G("%.2fpx", Float.valueOf(fM21979f / getContext().getResources().getDisplayMetrics().density));
    }

    /* renamed from: g */
    public void m21882g() {
        this.f25369e.destroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01fa  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m21883i() {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.p022ui.WebViewSubtitleOutput.m21883i():void");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        super.onLayout(z14, i14, i15, i16, i17);
        if (!z14 || this.f25370f.isEmpty()) {
            return;
        }
        m21883i();
    }

    public WebViewSubtitleOutput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25370f = Collections.EMPTY_LIST;
        this.f25371g = C4555a.f25377g;
        this.f25372h = 0.0533f;
        this.f25373i = 0;
        this.f25374j = 0.08f;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context, attributeSet);
        this.f25368d = canvasSubtitleOutput;
        WebView webView = new WebView(context, attributeSet) { // from class: androidx.media3.ui.WebViewSubtitleOutput.1
            @Override // android.webkit.WebView, android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                super.onTouchEvent(motionEvent);
                return false;
            }

            @Override // android.view.View
            public boolean performClick() {
                super.performClick();
                return false;
            }
        };
        this.f25369e = webView;
        webView.setBackgroundColor(0);
        addView(canvasSubtitleOutput);
        addView(webView);
    }
}
