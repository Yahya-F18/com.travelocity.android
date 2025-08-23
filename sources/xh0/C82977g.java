package xh0;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21725e;
import gg0.C29924b;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mf0.C52159c;
import mf0.EnumC52160d;
import org.jetbrains.annotations.NotNull;
import rh0.C65436a;
import rh0.C65440e;
import zg0.C87222a;
import zg0.InterfaceC87227f;

/* compiled from: ActivityViewTrackingStrategy.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00012B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u000e\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u00100\u001a\u0004\u0018\u00010-*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00063"}, m122960d2 = {"Lxh0/g;", "Lxh0/e;", "Lxh0/t;", "", "trackExtras", "Lxh0/i;", "Landroid/app/Activity;", "componentPredicate", "<init>", "(ZLxh0/i;)V", "activity", "", "onActivityResumed", "(Landroid/app/Activity;)V", "onActivityStopped", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lzg0/f;", "l", "()Lzg0/f;", "Landroid/content/Intent;", CancelUrlParams.intent, "", "", "j", "(Landroid/content/Intent;)Ljava/util/Map;", PhoneLaunchActivity.TAG, "Z", "getTrackExtras$dd_sdk_android_rum_release", "()Z", "g", "Lxh0/i;", "getComponentPredicate$dd_sdk_android_rum_release", "()Lxh0/i;", "Ljava/util/concurrent/ScheduledExecutorService;", "h", "Lkotlin/Lazy;", "k", "()Ljava/util/concurrent/ScheduledExecutorService;", "executor", "Landroid/os/Bundle;", "m", "(Landroid/content/Intent;)Landroid/os/Bundle;", "safeExtras", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xh0.g */
/* loaded from: classes17.dex */
public final class C82977g extends AbstractC82975e implements InterfaceC82990t {

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean trackExtras;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82979i<Activity> componentPredicate;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy executor;

    /* compiled from: ActivityViewTrackingStrategy.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ljava/util/concurrent/ScheduledExecutorService;", "g", "()Ljava/util/concurrent/ScheduledExecutorService;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: xh0.g$b */
    public static final class b extends Lambda implements Function0<ScheduledExecutorService> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final ScheduledExecutorService invoke() {
            return C82977g.this.m261937f().mo63814m("rum-activity-tracking");
        }
    }

    /* compiled from: ActivityViewTrackingStrategy.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ldf0/e;", "it", "Lzg0/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldf0/e;)Lzg0/f;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: xh0.g$c */
    public static final class c extends Lambda implements Function1<InterfaceC21725e, InterfaceC87227f> {

        /* renamed from: d */
        public static final c f342451d = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC87227f invoke(@NotNull InterfaceC21725e it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return C87222a.m274015a(it);
        }
    }

    /* compiled from: ActivityViewTrackingStrategy.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: xh0.g$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f342452d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Error getting Intent extras, ignoring it.";
        }
    }

    public /* synthetic */ C82977g(boolean z14, InterfaceC82979i interfaceC82979i, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, (i14 & 2) != 0 ? new C82971a() : interfaceC82979i);
    }

    /* renamed from: n */
    public static final void m261941n(C82977g this$0, Activity activity) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(activity, "$activity");
        InterfaceC82979i<Activity> interfaceC82979i = this$0.componentPredicate;
        InterfaceC6448a interfaceC6448aM261936e = this$0.m261936e();
        if (interfaceC82979i.accept(activity)) {
            try {
                InterfaceC87227f interfaceC87227fM261944l = this$0.m261944l();
                if (interfaceC87227fM261944l != null) {
                    InterfaceC87227f.a.m274036a(interfaceC87227fM261944l, activity, null, 2, null);
                }
            } catch (Exception e14) {
                InterfaceC6448a.b.m28026b(interfaceC6448aM261936e, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), C65436a.f262267d, e14, false, null, 48, null);
            }
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m123810e(C82977g.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m123813h(other, "null cannot be cast to non-null type com.datadog.android.rum.tracking.ActivityViewTrackingStrategy");
        C82977g c82977g = (C82977g) other;
        return this.trackExtras == c82977g.trackExtras && Intrinsics.m123810e(this.componentPredicate, c82977g.componentPredicate);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.trackExtras) * 31) + this.componentPredicate.hashCode();
    }

    /* renamed from: j */
    public final Map<String, Object> m261942j(Intent intent) {
        if (intent == null) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String action = intent.getAction();
        if (action != null) {
            linkedHashMap.put("view.intent.action", action);
        }
        String dataString = intent.getDataString();
        if (dataString != null) {
            linkedHashMap.put("view.intent.uri", dataString);
        }
        linkedHashMap.putAll(C82978h.m261948a(m261945m(intent)));
        C52159c.m164122a(linkedHashMap, EnumC52160d.ACTIVITY);
        return linkedHashMap;
    }

    /* renamed from: k */
    public final ScheduledExecutorService m261943k() {
        return (ScheduledExecutorService) this.executor.getValue();
    }

    /* renamed from: l */
    public final InterfaceC87227f m261944l() {
        return (InterfaceC87227f) m261939h(c.f342451d);
    }

    /* renamed from: m */
    public final Bundle m261945m(Intent intent) {
        try {
            return intent.getExtras();
        } catch (Exception e14) {
            InterfaceC6448a.b.m28025a(this.m261936e(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, d.f342452d, e14, false, null, 48, null);
            return null;
        }
    }

    @Override // xh0.AbstractC82975e, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityResumed(activity);
        InterfaceC82979i<Activity> interfaceC82979i = this.componentPredicate;
        InterfaceC6448a interfaceC6448aM261936e = m261936e();
        if (interfaceC82979i.accept(activity)) {
            try {
                String viewName = this.componentPredicate.getViewName(activity);
                if (viewName == null || StringsKt.m130339n0(viewName)) {
                    viewName = C65440e.m204709b(activity);
                }
                Map<String, ? extends Object> mapM261942j = this.trackExtras ? m261942j(activity.getIntent()) : C41077t.m123590j();
                InterfaceC87227f interfaceC87227fM261944l = m261944l();
                if (interfaceC87227fM261944l != null) {
                    interfaceC87227fM261944l.mo171572w(activity, viewName, mapM261942j);
                }
            } catch (Exception e14) {
                InterfaceC6448a.b.m28026b(interfaceC6448aM261936e, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), C65436a.f262267d, e14, false, null, 48, null);
            }
        }
    }

    @Override // xh0.AbstractC82975e, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityStopped(activity);
        C29924b.m89289b(m261943k(), "Delayed view stop", 200L, TimeUnit.MILLISECONDS, m261936e(), new Runnable() { // from class: xh0.f
            @Override // java.lang.Runnable
            public final void run() {
                C82977g.m261941n(this.f342444d, activity);
            }
        });
    }

    @JvmOverloads
    public C82977g(boolean z14, @NotNull InterfaceC82979i<Activity> componentPredicate) {
        Intrinsics.checkNotNullParameter(componentPredicate, "componentPredicate");
        this.trackExtras = z14;
        this.componentPredicate = componentPredicate;
        this.executor = LazyKt__LazyJVMKt.m122956b(new b());
    }
}
