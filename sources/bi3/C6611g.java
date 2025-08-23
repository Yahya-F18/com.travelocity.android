package bi3;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import ci3.C8251a;
import ci3.C8252b;
import ci3.C8253c;
import ci3.C8256f;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.facebook.C18749v;
import com.facebook.FacebookException;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import gi3.C30160g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import oi3.C57569k0;
import oi3.C57578p;
import oi3.C57583t;
import oi3.C57587x;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: CodelessMatcher.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0003\u000e\u0012\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R&\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cRF\u0010\"\u001a4\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u001ej\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a` 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!¨\u0006#"}, m122960d2 = {"Lbi3/g;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "e", "(Landroid/app/Activity;)V", "h", PhoneLaunchActivity.TAG, "i", "g", "Landroid/os/Handler;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/os/Handler;", "uiThreadHandler", "", "b", "Ljava/util/Set;", "activitiesSet", "Lbi3/g$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "viewMatchers", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "d", "Ljava/util/HashSet;", "listenerSet", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "activityToListenerMap", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: bi3.g */
/* loaded from: classes7.dex */
public final class C6611g {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final String f34737g = C6611g.class.getCanonicalName();

    /* renamed from: h */
    public static C6611g f34738h;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Handler uiThreadHandler;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Set<Activity> activitiesSet;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Set<c> viewMatchers;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public HashSet<String> listenerSet;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final HashMap<Integer, HashSet<String>> activityToListenerMap;

    /* compiled from: CodelessMatcher.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u001c\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lbi3/g$a;", "", "<init>", "()V", "Lbi3/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbi3/g;", "Lci3/a;", "mapping", "Landroid/view/View;", "rootView", "hostView", "Landroid/os/Bundle;", "b", "(Lci3/a;Landroid/view/View;Landroid/view/View;)Landroid/os/Bundle;", "", "CURRENT_CLASS_NAME", "Ljava/lang/String;", "PARENT_CLASS_NAME", "kotlin.jvm.PlatformType", "TAG", "codelessMatcher", "Lbi3/g;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: bi3.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final synchronized C6611g m28724a() {
            C6611g c6611gM28715b;
            try {
                if (C6611g.m28715b() == null) {
                    C6611g.m28717d(new C6611g(null));
                }
                c6611gM28715b = C6611g.m28715b();
                if (c6611gM28715b == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessMatcher");
                }
            } catch (Throwable th4) {
                throw th4;
            }
            return c6611gM28715b;
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final Bundle m28725b(C8251a mapping, @NotNull View rootView, @NotNull View hostView) {
            List<C8252b> listM33718c;
            C8251a c8251a;
            View view;
            List<b> listM28734a;
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            Bundle bundle = new Bundle();
            if (mapping != null && (listM33718c = mapping.m33718c()) != null) {
                for (C8252b c8252b : listM33718c) {
                    if (c8252b.getValue() != null && c8252b.getValue().length() > 0) {
                        bundle.putString(c8252b.getName(), c8252b.getValue());
                    } else if (c8252b.m33725b().size() > 0) {
                        if (Intrinsics.m123810e(c8252b.getPathType(), "relative")) {
                            c.Companion companion = c.INSTANCE;
                            List<C8253c> listM33725b = c8252b.m33725b();
                            String simpleName = hostView.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName, "hostView.javaClass.simpleName");
                            C8251a c8251a2 = mapping;
                            listM28734a = companion.m28734a(c8251a2, hostView, listM33725b, 0, -1, simpleName);
                            c8251a = c8251a2;
                            view = rootView;
                        } else {
                            c8251a = mapping;
                            c.Companion companion2 = c.INSTANCE;
                            List<C8253c> listM33725b2 = c8252b.m33725b();
                            String simpleName2 = rootView.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName2, "rootView.javaClass.simpleName");
                            view = rootView;
                            listM28734a = companion2.m28734a(c8251a, view, listM33725b2, 0, -1, simpleName2);
                        }
                        Iterator<b> it = listM28734a.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            b next = it.next();
                            if (next.m28726a() != null) {
                                C8256f c8256f = C8256f.f42286a;
                                String strM33757k = C8256f.m33757k(next.m28726a());
                                if (strM33757k.length() > 0) {
                                    bundle.putString(c8252b.getName(), strM33757k);
                                    break;
                                }
                            }
                        }
                        mapping = c8251a;
                        rootView = view;
                    }
                }
            }
            return bundle;
        }

        public Companion() {
        }
    }

    /* compiled from: CodelessMatcher.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lbi3/g$b;", "", "Landroid/view/View;", "view", "", "viewMapKey", "<init>", "(Landroid/view/View;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroid/view/View;", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: bi3.g$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        public final WeakReference<View> view;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String viewMapKey;

        public b(@NotNull View view, @NotNull String viewMapKey) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(viewMapKey, "viewMapKey");
            this.view = new WeakReference<>(view);
            this.viewMapKey = viewMapKey;
        }

        /* renamed from: a */
        public final View m28726a() {
            WeakReference<View> weakReference = this.view;
            if (weakReference == null) {
                return null;
            }
            return weakReference.get();
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getViewMapKey() {
            return this.viewMapKey;
        }
    }

    /* compiled from: CodelessMatcher.kt */
    @Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\b\u0007\u0018\u0000 *2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001bB9\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0011J#\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ'\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ'\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010\u001cR\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010%R$\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Lbi3/g$c;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "Ljava/lang/Runnable;", "Landroid/view/View;", "rootView", "Landroid/os/Handler;", "handler", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "listenerSet", "activityName", "<init>", "(Landroid/view/View;Landroid/os/Handler;Ljava/util/HashSet;Ljava/lang/String;)V", "", "run", "()V", "onGlobalLayout", "onScrollChanged", PhoneLaunchActivity.TAG, "Lci3/a;", "mapping", "e", "(Lci3/a;Landroid/view/View;)V", "Lbi3/g$b;", "matchedView", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbi3/g$b;Landroid/view/View;Lci3/a;)V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "", "Ljava/util/List;", "eventBindings", "Landroid/os/Handler;", "g", "Ljava/util/HashSet;", "h", "Ljava/lang/String;", "i", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: bi3.g$c */
    public static final class c implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final WeakReference<View> rootView;

        /* renamed from: e, reason: from kotlin metadata */
        public List<C8251a> eventBindings;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final Handler handler;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final HashSet<String> listenerSet;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final String activityName;

        /* compiled from: CodelessMatcher.kt */
        @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lbi3/g$c$a;", "", "<init>", "()V", "Lci3/a;", "mapping", "Landroid/view/View;", "view", "", "Lci3/c;", "path", "", BranchConstants.BRANCH_EVENT_LEVEL, LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "mapKey", "Lbi3/g$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lci3/a;Landroid/view/View;Ljava/util/List;IILjava/lang/String;)Ljava/util/List;", "targetView", "pathElement", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/View;Lci3/c;I)Z", "Landroid/view/ViewGroup;", "viewGroup", "b", "(Landroid/view/ViewGroup;)Ljava/util/List;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
        /* renamed from: bi3.g$c$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final List<b> m28734a(C8251a mapping, View view, @NotNull List<C8253c> path, int level, int index, @NotNull String mapKey) {
                C8251a c8251a;
                List<C8253c> list;
                Companion companion;
                List<View> listM28735b;
                int size;
                List<View> listM28735b2;
                int size2;
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(mapKey, "mapKey");
                String str = mapKey + '.' + index;
                ArrayList arrayList = new ArrayList();
                if (view != null) {
                    if (level >= path.size()) {
                        arrayList.add(new b(view, str));
                        c8251a = mapping;
                        list = path;
                        companion = this;
                    } else {
                        C8253c c8253c = path.get(level);
                        if (Intrinsics.m123810e(c8253c.getClassName(), TypeaheadConstants.TWO_DOT_VALUE)) {
                            ViewParent parent = view.getParent();
                            if ((parent instanceof ViewGroup) && (size = (listM28735b = m28735b((ViewGroup) parent)).size()) > 0) {
                                int i14 = 0;
                                while (true) {
                                    int i15 = i14 + 1;
                                    Companion companion2 = this;
                                    C8251a c8251a2 = mapping;
                                    List<C8253c> list2 = path;
                                    arrayList.addAll(companion2.m28734a(c8251a2, listM28735b.get(i14), list2, level + 1, i14, str));
                                    if (i15 >= size) {
                                        break;
                                    }
                                    this = companion2;
                                    i14 = i15;
                                    mapping = c8251a2;
                                    path = list2;
                                }
                            }
                        } else {
                            c8251a = mapping;
                            list = path;
                            companion = this;
                            if (Intrinsics.m123810e(c8253c.getClassName(), TypeaheadConstants.DOT_VALUE)) {
                                arrayList.add(new b(view, str));
                                return arrayList;
                            }
                            if (companion.m28736c(view, c8253c, index)) {
                                if (level == list.size() - 1) {
                                    arrayList.add(new b(view, str));
                                }
                            }
                        }
                    }
                    if ((view instanceof ViewGroup) && (size2 = (listM28735b2 = companion.m28735b((ViewGroup) view)).size()) > 0) {
                        int i16 = 0;
                        while (true) {
                            int i17 = i16 + 1;
                            Companion companion3 = companion;
                            arrayList.addAll(companion3.m28734a(c8251a, listM28735b2.get(i16), list, level + 1, i16, str));
                            if (i17 >= size2) {
                                break;
                            }
                            i16 = i17;
                            companion = companion3;
                        }
                    }
                }
                return arrayList;
            }

            /* renamed from: b */
            public final List<View> m28735b(ViewGroup viewGroup) {
                ArrayList arrayList = new ArrayList();
                int childCount = viewGroup.getChildCount();
                if (childCount > 0) {
                    int i14 = 0;
                    while (true) {
                        int i15 = i14 + 1;
                        View child = viewGroup.getChildAt(i14);
                        if (child.getVisibility() == 0) {
                            Intrinsics.checkNotNullExpressionValue(child, "child");
                            arrayList.add(child);
                        }
                        if (i15 >= childCount) {
                            break;
                        }
                        i14 = i15;
                    }
                }
                return arrayList;
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0065, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.m123810e(r9.getClass().getSimpleName(), (java.lang.String) r8.get(r8.size() - 1)) == false) goto L15;
             */
            /* renamed from: c */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean m28736c(android.view.View r9, ci3.C8253c r10, int r11) {
                /*
                    Method dump skipped, instructions count: 323
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: bi3.C6611g.c.Companion.m28736c(android.view.View, ci3.c, int):boolean");
            }

            public Companion() {
            }
        }

        public c(View view, @NotNull Handler handler, @NotNull HashSet<String> listenerSet, @NotNull String activityName) {
            Intrinsics.checkNotNullParameter(handler, "handler");
            Intrinsics.checkNotNullParameter(listenerSet, "listenerSet");
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            this.rootView = new WeakReference<>(view);
            this.handler = handler;
            this.listenerSet = listenerSet;
            this.activityName = activityName;
            handler.postDelayed(this, 200L);
        }

        /* renamed from: a */
        public final void m28728a(b matchedView, View rootView, C8251a mapping) {
            if (mapping == null) {
                return;
            }
            try {
                View viewM28726a = matchedView.m28726a();
                if (viewM28726a == null) {
                    return;
                }
                View viewM33749a = C8256f.m33749a(viewM28726a);
                if (viewM33749a != null && C8256f.f42286a.m33766p(viewM28726a, viewM33749a)) {
                    m28731d(matchedView, rootView, mapping);
                    return;
                }
                String name = viewM28726a.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "view.javaClass.name");
                if (C41405k.m130413P(name, "com.facebook.react", false, 2, null)) {
                    return;
                }
                if (!(viewM28726a instanceof AdapterView)) {
                    m28729b(matchedView, rootView, mapping);
                } else if (viewM28726a instanceof ListView) {
                    m28730c(matchedView, rootView, mapping);
                }
            } catch (Exception e14) {
                C57569k0 c57569k0 = C57569k0.f228819a;
                C57569k0.m179926d0(C6611g.m28716c(), e14);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m28729b(bi3.C6611g.b r4, android.view.View r5, ci3.C8251a r6) {
            /*
                r3 = this;
                android.view.View r0 = r4.m28726a()
                if (r0 != 0) goto L7
                goto L3e
            L7:
                java.lang.String r4 = r4.getViewMapKey()
                android.view.View$OnClickListener r1 = ci3.C8256f.m33753g(r0)
                boolean r2 = r1 instanceof bi3.C6606b.a
                if (r2 == 0) goto L27
                if (r1 == 0) goto L1f
                bi3.b$a r1 = (bi3.C6606b.a) r1
                boolean r1 = r1.getSupportCodelessLogging()
                if (r1 == 0) goto L27
                r1 = 1
                goto L28
            L1f:
                java.lang.NullPointerException r3 = new java.lang.NullPointerException
                java.lang.String r4 = "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnClickListener"
                r3.<init>(r4)
                throw r3
            L27:
                r1 = 0
            L28:
                java.util.HashSet<java.lang.String> r2 = r3.listenerSet
                boolean r2 = r2.contains(r4)
                if (r2 != 0) goto L3e
                if (r1 != 0) goto L3e
                bi3.b$a r5 = bi3.C6606b.m28692b(r6, r5, r0)
                r0.setOnClickListener(r5)
                java.util.HashSet<java.lang.String> r3 = r3.listenerSet
                r3.add(r4)
            L3e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: bi3.C6611g.c.m28729b(bi3.g$b, android.view.View, ci3.a):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m28730c(bi3.C6611g.b r4, android.view.View r5, ci3.C8251a r6) {
            /*
                r3 = this;
                android.view.View r0 = r4.m28726a()
                android.widget.AdapterView r0 = (android.widget.AdapterView) r0
                if (r0 != 0) goto L9
                goto L40
            L9:
                java.lang.String r4 = r4.getViewMapKey()
                android.widget.AdapterView$OnItemClickListener r1 = r0.getOnItemClickListener()
                boolean r2 = r1 instanceof bi3.C6606b.b
                if (r2 == 0) goto L29
                if (r1 == 0) goto L21
                bi3.b$b r1 = (bi3.C6606b.b) r1
                boolean r1 = r1.getSupportCodelessLogging()
                if (r1 == 0) goto L29
                r1 = 1
                goto L2a
            L21:
                java.lang.NullPointerException r3 = new java.lang.NullPointerException
                java.lang.String r4 = "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnItemClickListener"
                r3.<init>(r4)
                throw r3
            L29:
                r1 = 0
            L2a:
                java.util.HashSet<java.lang.String> r2 = r3.listenerSet
                boolean r2 = r2.contains(r4)
                if (r2 != 0) goto L40
                if (r1 != 0) goto L40
                bi3.b$b r5 = bi3.C6606b.m28693c(r6, r5, r0)
                r0.setOnItemClickListener(r5)
                java.util.HashSet<java.lang.String> r3 = r3.listenerSet
                r3.add(r4)
            L40:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: bi3.C6611g.c.m28730c(bi3.g$b, android.view.View, ci3.a):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m28731d(bi3.C6611g.b r4, android.view.View r5, ci3.C8251a r6) {
            /*
                r3 = this;
                android.view.View r0 = r4.m28726a()
                if (r0 != 0) goto L7
                goto L3e
            L7:
                java.lang.String r4 = r4.getViewMapKey()
                android.view.View$OnTouchListener r1 = ci3.C8256f.m33754h(r0)
                boolean r2 = r1 instanceof bi3.C6612h.a
                if (r2 == 0) goto L27
                if (r1 == 0) goto L1f
                bi3.h$a r1 = (bi3.C6612h.a) r1
                boolean r1 = r1.getSupportCodelessLogging()
                if (r1 == 0) goto L27
                r1 = 1
                goto L28
            L1f:
                java.lang.NullPointerException r3 = new java.lang.NullPointerException
                java.lang.String r4 = "null cannot be cast to non-null type com.facebook.appevents.codeless.RCTCodelessLoggingEventListener.AutoLoggingOnTouchListener"
                r3.<init>(r4)
                throw r3
            L27:
                r1 = 0
            L28:
                java.util.HashSet<java.lang.String> r2 = r3.listenerSet
                boolean r2 = r2.contains(r4)
                if (r2 != 0) goto L3e
                if (r1 != 0) goto L3e
                bi3.h$a r5 = bi3.C6612h.m28737a(r6, r5, r0)
                r0.setOnTouchListener(r5)
                java.util.HashSet<java.lang.String> r3 = r3.listenerSet
                r3.add(r4)
            L3e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: bi3.C6611g.c.m28731d(bi3.g$b, android.view.View, ci3.a):void");
        }

        /* renamed from: e */
        public final void m28732e(C8251a mapping, View rootView) {
            if (mapping == null || rootView == null) {
                return;
            }
            String activityName = mapping.getActivityName();
            if (activityName == null || activityName.length() == 0 || Intrinsics.m123810e(mapping.getActivityName(), this.activityName)) {
                List<C8253c> listM33719d = mapping.m33719d();
                if (listM33719d.size() > 25) {
                    return;
                }
                Iterator<b> it = INSTANCE.m28734a(mapping, rootView, listM33719d, 0, -1, this.activityName).iterator();
                while (it.hasNext()) {
                    m28728a(it.next(), rootView, mapping);
                }
            }
        }

        /* renamed from: f */
        public final void m28733f() {
            int size;
            List<C8251a> list = this.eventBindings;
            if (list == null || this.rootView.get() == null || list.size() - 1 < 0) {
                return;
            }
            int i14 = 0;
            while (true) {
                int i15 = i14 + 1;
                m28732e(list.get(i14), this.rootView.get());
                if (i15 > size) {
                    return;
                } else {
                    i14 = i15;
                }
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            m28733f();
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            m28733f();
        }

        @Override // java.lang.Runnable
        public void run() {
            View view;
            if (C72602a.m228783d(this)) {
                return;
            }
            try {
                if (C72602a.m228783d(this)) {
                    return;
                }
                try {
                    C57578p c57578pM180037f = C57583t.m180037f(C18749v.m49443m());
                    if (c57578pM180037f != null && c57578pM180037f.getCodelessEventsEnabled()) {
                        List<C8251a> listM33722b = C8251a.INSTANCE.m33722b(c57578pM180037f.getEventBindings());
                        this.eventBindings = listM33722b;
                        if (listM33722b != null && (view = this.rootView.get()) != null) {
                            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.addOnGlobalLayoutListener(this);
                                viewTreeObserver.addOnScrollChangedListener(this);
                            }
                            m28733f();
                        }
                    }
                } catch (Throwable th4) {
                    C72602a.m228781b(th4, this);
                }
            } catch (Throwable th5) {
                C72602a.m228781b(th5, this);
            }
        }
    }

    public /* synthetic */ C6611g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: b */
    public static final /* synthetic */ C6611g m28715b() {
        if (C72602a.m228783d(C6611g.class)) {
            return null;
        }
        try {
            return f34738h;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6611g.class);
            return null;
        }
    }

    /* renamed from: c */
    public static final /* synthetic */ String m28716c() {
        if (C72602a.m228783d(C6611g.class)) {
            return null;
        }
        try {
            return f34737g;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6611g.class);
            return null;
        }
    }

    /* renamed from: d */
    public static final /* synthetic */ void m28717d(C6611g c6611g) {
        if (C72602a.m228783d(C6611g.class)) {
            return;
        }
        try {
            f34738h = c6611g;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6611g.class);
        }
    }

    /* renamed from: j */
    public static final void m28718j(C6611g this$0) {
        if (C72602a.m228783d(C6611g.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.m28721g();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6611g.class);
        }
    }

    /* renamed from: e */
    public final void m28719e(@NotNull Activity activity) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (C57587x.m180059b()) {
                return;
            }
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new FacebookException("Can't add activity to CodelessMatcher on non-UI thread");
            }
            this.activitiesSet.add(activity);
            this.listenerSet.clear();
            HashSet<String> hashSet = this.activityToListenerMap.get(Integer.valueOf(activity.hashCode()));
            if (hashSet != null) {
                this.listenerSet = hashSet;
            }
            m28723i();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: f */
    public final void m28720f(@NotNull Activity activity) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.activityToListenerMap.remove(Integer.valueOf(activity.hashCode()));
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: g */
    public final void m28721g() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            for (Activity activity : this.activitiesSet) {
                if (activity != null) {
                    View viewM90013e = C30160g.m90013e(activity);
                    String activityName = activity.getClass().getSimpleName();
                    Handler handler = this.uiThreadHandler;
                    HashSet<String> hashSet = this.listenerSet;
                    Intrinsics.checkNotNullExpressionValue(activityName, "activityName");
                    this.viewMatchers.add(new c(viewM90013e, handler, hashSet, activityName));
                }
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: h */
    public final void m28722h(@NotNull Activity activity) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (C57587x.m180059b()) {
                return;
            }
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new FacebookException("Can't remove activity from CodelessMatcher on non-UI thread");
            }
            this.activitiesSet.remove(activity);
            this.viewMatchers.clear();
            this.activityToListenerMap.put(Integer.valueOf(activity.hashCode()), (HashSet) this.listenerSet.clone());
            this.listenerSet.clear();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: i */
    public final void m28723i() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                m28721g();
            } else {
                this.uiThreadHandler.post(new Runnable() { // from class: bi3.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        C6611g.m28718j(this.f34735d);
                    }
                });
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    public C6611g() {
        this.uiThreadHandler = new Handler(Looper.getMainLooper());
        Set<Activity> setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(WeakHashMap())");
        this.activitiesSet = setNewSetFromMap;
        this.viewMatchers = new LinkedHashSet();
        this.listenerSet = new HashSet<>();
        this.activityToListenerMap = new HashMap<>();
    }
}
