package zh3;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import gi3.C30160g;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;
import yh3.C85456c0;

/* compiled from: MetadataViewObserver.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \f2\u00020\u0001:\u0001$B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\"¨\u0006%"}, m122960d2 = {"Lzh3/f;", "Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "Landroid/view/View;", "oldView", "newView", "", "onGlobalFocusChanged", "(Landroid/view/View;Landroid/view/View;)V", "h", "()V", "view", "d", "(Landroid/view/View;)V", PhoneLaunchActivity.TAG, "Ljava/lang/Runnable;", "runnable", "g", "(Ljava/lang/Runnable;)V", "", "", "Ljava/util/Set;", "processedText", "Landroid/os/Handler;", "e", "Landroid/os/Handler;", "uiThreadHandler", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "activityWeakReference", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isTracking", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: zh3.f */
/* loaded from: classes7.dex */
public final class ViewTreeObserverOnGlobalFocusChangeListenerC87385f implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    @NotNull
    public static final Map<Integer, ViewTreeObserverOnGlobalFocusChangeListenerC87385f> f361804i = new HashMap();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Set<String> processedText;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Handler uiThreadHandler;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<Activity> activityWeakReference;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean isTracking;

    /* compiled from: MetadataViewObserver.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0010\u001a\u00020\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00150\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lzh3/f$a;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "e", "(Landroid/app/Activity;)V", "", Element.JSON_PROPERTY_KEY, "value", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "userData", "d", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "", "MAX_TEXT_LENGTH", "I", "Lzh3/f;", "observers", "Ljava/util/Map;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: zh3.f$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public final String m274476c(String key, String value) {
            return Intrinsics.m123810e("r2", key) ? new Regex("[^\\d.]").replace(value, "") : value;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m274477d(java.util.Map<java.lang.String, java.lang.String> r5, java.lang.String r6, java.lang.String r7) {
            /*
                r4 = this;
                int r4 = r6.hashCode()
                r0 = 0
                r1 = 2
                r2 = 0
                switch(r4) {
                    case 3585: goto L5e;
                    case 3586: goto L47;
                    case 3587: goto L3e;
                    case 3588: goto Lc;
                    default: goto La;
                }
            La:
                goto L83
            Lc:
                java.lang.String r4 = "r6"
                boolean r4 = r6.equals(r4)
                if (r4 != 0) goto L16
                goto L83
            L16:
                java.lang.String r4 = "-"
                boolean r0 = kotlin.text.StringsKt.m130301U(r7, r4, r2, r1, r0)
                if (r0 == 0) goto L83
                kotlin.text.Regex r0 = new kotlin.text.Regex
                r0.<init>(r4)
                java.util.List r4 = r0.m130255j(r7, r2)
                java.util.Collection r4 = (java.util.Collection) r4
                java.lang.String[] r7 = new java.lang.String[r2]
                java.lang.Object[] r4 = r4.toArray(r7)
                if (r4 == 0) goto L36
                java.lang.String[] r4 = (java.lang.String[]) r4
                r7 = r4[r2]
                goto L83
            L36:
                java.lang.NullPointerException r4 = new java.lang.NullPointerException
                java.lang.String r5 = "null cannot be cast to non-null type kotlin.Array<T>"
                r4.<init>(r5)
                throw r4
            L3e:
                java.lang.String r4 = "r5"
                boolean r4 = r6.equals(r4)
                if (r4 != 0) goto L50
                goto L83
            L47:
                java.lang.String r4 = "r4"
                boolean r4 = r6.equals(r4)
                if (r4 != 0) goto L50
                goto L83
            L50:
                kotlin.text.Regex r4 = new kotlin.text.Regex
                java.lang.String r0 = "[^a-z]+"
                r4.<init>(r0)
                java.lang.String r0 = ""
                java.lang.String r7 = r4.replace(r7, r0)
                goto L83
            L5e:
                java.lang.String r4 = "r3"
                boolean r4 = r6.equals(r4)
                if (r4 != 0) goto L67
                goto L83
            L67:
                java.lang.String r4 = "m"
                boolean r3 = kotlin.text.C41405k.m130413P(r7, r4, r2, r1, r0)
                if (r3 != 0) goto L82
                java.lang.String r3 = "b"
                boolean r3 = kotlin.text.C41405k.m130413P(r7, r3, r2, r1, r0)
                if (r3 != 0) goto L82
                java.lang.String r3 = "ge"
                boolean r7 = kotlin.text.C41405k.m130413P(r7, r3, r2, r1, r0)
                if (r7 == 0) goto L80
                goto L82
            L80:
                java.lang.String r4 = "f"
            L82:
                r7 = r4
            L83:
                r5.put(r6, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: zh3.ViewTreeObserverOnGlobalFocusChangeListenerC87385f.Companion.m274477d(java.util.Map, java.lang.String, java.lang.String):void");
        }

        @JvmStatic
        /* renamed from: e */
        public final void m274478e(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int iHashCode = activity.hashCode();
            Map mapM274467b = ViewTreeObserverOnGlobalFocusChangeListenerC87385f.m274467b();
            Integer numValueOf = Integer.valueOf(iHashCode);
            Object viewTreeObserverOnGlobalFocusChangeListenerC87385f = mapM274467b.get(numValueOf);
            if (viewTreeObserverOnGlobalFocusChangeListenerC87385f == null) {
                viewTreeObserverOnGlobalFocusChangeListenerC87385f = new ViewTreeObserverOnGlobalFocusChangeListenerC87385f(activity, null);
                mapM274467b.put(numValueOf, viewTreeObserverOnGlobalFocusChangeListenerC87385f);
            }
            ViewTreeObserverOnGlobalFocusChangeListenerC87385f.m274468c((ViewTreeObserverOnGlobalFocusChangeListenerC87385f) viewTreeObserverOnGlobalFocusChangeListenerC87385f);
        }

        public Companion() {
        }
    }

    public /* synthetic */ ViewTreeObserverOnGlobalFocusChangeListenerC87385f(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }

    /* renamed from: b */
    public static final /* synthetic */ Map m274467b() {
        if (C72602a.m228783d(ViewTreeObserverOnGlobalFocusChangeListenerC87385f.class)) {
            return null;
        }
        try {
            return f361804i;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, ViewTreeObserverOnGlobalFocusChangeListenerC87385f.class);
            return null;
        }
    }

    /* renamed from: c */
    public static final /* synthetic */ void m274468c(ViewTreeObserverOnGlobalFocusChangeListenerC87385f viewTreeObserverOnGlobalFocusChangeListenerC87385f) {
        if (C72602a.m228783d(ViewTreeObserverOnGlobalFocusChangeListenerC87385f.class)) {
            return;
        }
        try {
            viewTreeObserverOnGlobalFocusChangeListenerC87385f.m274473h();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, ViewTreeObserverOnGlobalFocusChangeListenerC87385f.class);
        }
    }

    /* renamed from: e */
    public static final void m274469e(View view, ViewTreeObserverOnGlobalFocusChangeListenerC87385f this$0) {
        if (C72602a.m228783d(ViewTreeObserverOnGlobalFocusChangeListenerC87385f.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "$view");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (view instanceof EditText) {
                this$0.m274471f(view);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, ViewTreeObserverOnGlobalFocusChangeListenerC87385f.class);
        }
    }

    /* renamed from: d */
    public final void m274470d(final View view) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            m274472g(new Runnable() { // from class: zh3.e
                @Override // java.lang.Runnable
                public final void run() {
                    ViewTreeObserverOnGlobalFocusChangeListenerC87385f.m274469e(view, this);
                }
            });
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: f */
    public final void m274471f(View view) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            String string = ((EditText) view).getText().toString();
            if (string == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            String string2 = StringsKt.m130352t1(string).toString();
            if (string2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = string2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            if (lowerCase.length() != 0 && !this.processedText.contains(lowerCase) && lowerCase.length() <= 100) {
                this.processedText.add(lowerCase);
                HashMap map = new HashMap();
                List<String> listM274453b = C87382c.m274453b(view);
                List<String> listM274452a = null;
                for (C87383d c87383d : C87383d.INSTANCE.m274464c()) {
                    Companion companion = INSTANCE;
                    String strM274476c = companion.m274476c(c87383d.m274460c(), lowerCase);
                    if (c87383d.m274461d().length() > 0) {
                        C87382c c87382c = C87382c.f361795a;
                        if (!C87382c.m274455f(strM274476c, c87383d.m274461d())) {
                        }
                    }
                    C87382c c87382c2 = C87382c.f361795a;
                    if (C87382c.m274454e(listM274453b, c87383d.m274459b())) {
                        companion.m274477d(map, c87383d.m274460c(), strM274476c);
                    } else {
                        if (listM274452a == null) {
                            listM274452a = C87382c.m274452a(view);
                        }
                        if (C87382c.m274454e(listM274452a, c87383d.m274459b())) {
                            companion.m274477d(map, c87383d.m274460c(), strM274476c);
                        }
                    }
                }
                C85456c0.INSTANCE.m268505e(map);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: g */
    public final void m274472g(Runnable runnable) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                this.uiThreadHandler.post(runnable);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: h */
    public final void m274473h() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (this.isTracking.getAndSet(true)) {
                return;
            }
            C30160g c30160g = C30160g.f112670a;
            View viewM90013e = C30160g.m90013e(this.activityWeakReference.get());
            if (viewM90013e == null) {
                return;
            }
            ViewTreeObserver viewTreeObserver = viewM90013e.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnGlobalFocusChangeListener(this);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View oldView, View newView) {
        if (C72602a.m228783d(this)) {
            return;
        }
        if (oldView != null) {
            try {
                m274470d(oldView);
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
                return;
            }
        }
        if (newView != null) {
            m274470d(newView);
        }
    }

    public ViewTreeObserverOnGlobalFocusChangeListenerC87385f(Activity activity) {
        this.processedText = new LinkedHashSet();
        this.uiThreadHandler = new Handler(Looper.getMainLooper());
        this.activityWeakReference = new WeakReference<>(activity);
        this.isTracking = new AtomicBoolean(false);
    }
}
