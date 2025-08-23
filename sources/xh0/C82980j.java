package xh0;

import android.annotation.SuppressLint;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bh0.C6540m;
import cg0.InterfaceC8154c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21724d;
import df0.InterfaceC21725e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import mf0.C52159c;
import mf0.EnumC52160d;
import org.jetbrains.annotations.NotNull;
import qh0.C62355b;
import qh0.C62358e;
import qh0.FragmentManagerFragmentLifecycleCallbacksC62362i;
import qh0.InterfaceC62356c;
import zg0.C87222a;
import zg0.InterfaceC87227f;

/* compiled from: FragmentViewTrackingStrategy.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B5\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB1\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0014\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u001a\u0010\u000b\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R!\u00100\u001a\b\u0012\u0004\u0012\u00020+0*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R!\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f0*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010-\u001a\u0004\b1\u0010/¨\u00063"}, m122960d2 = {"Lxh0/j;", "Lxh0/e;", "Lxh0/t;", "", "trackArguments", "Lxh0/i;", "Landroidx/fragment/app/Fragment;", "supportFragmentComponentPredicate", "Landroid/app/Fragment;", "defaultFragmentComponentPredicate", "Lcg0/c;", "buildSdkVersionProvider", "<init>", "(ZLxh0/i;Lxh0/i;Lcg0/c;)V", "(ZLxh0/i;Lxh0/i;)V", "Landroid/app/Activity;", "activity", "", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityStopped", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PhoneLaunchActivity.TAG, "Z", "p", "()Z", "g", "Lxh0/i;", "o", "()Lxh0/i;", "h", "m", "i", "Lcg0/c;", "l", "()Lcg0/c;", "Lqh0/c;", "Landroidx/fragment/app/FragmentActivity;", "j", "Lkotlin/Lazy;", "k", "()Lqh0/c;", "androidXLifecycleCallbacks", "n", "oreoLifecycleCallbacks", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SuppressLint({"NewApi"})
/* renamed from: xh0.j */
/* loaded from: classes17.dex */
public final class C82980j extends AbstractC82975e implements InterfaceC82990t {

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean trackArguments;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82979i<Fragment> supportFragmentComponentPredicate;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82979i<android.app.Fragment> defaultFragmentComponentPredicate;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8154c buildSdkVersionProvider;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy androidXLifecycleCallbacks;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy oreoLifecycleCallbacks;

    /* compiled from: FragmentViewTrackingStrategy.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lqh0/c;", "Landroidx/fragment/app/FragmentActivity;", "g", "()Lqh0/c;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: xh0.j$a */
    public static final class a extends Lambda implements Function0<InterfaceC62356c<FragmentActivity>> {

        /* compiled from: FragmentViewTrackingStrategy.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Landroidx/fragment/app/Fragment;", "it", "", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/fragment/app/Fragment;)Ljava/util/Map;"}, m122961k = 3, m122962mv = {1, 7, 0})
        /* renamed from: xh0.j$a$a, reason: collision with other inner class name */
        public static final class C90306a extends Lambda implements Function1<Fragment, Map<String, ? extends Object>> {

            /* renamed from: d */
            public final /* synthetic */ C82980j f342460d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90306a(C82980j c82980j) {
                super(1);
                this.f342460d = c82980j;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Map<String, Object> invoke(@NotNull Fragment it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return C52159c.m164122a(this.f342460d.getTrackArguments() ? C41077t.m123589B(C82978h.m261948a(it.getArguments())) : new LinkedHashMap(), EnumC52160d.FRAGMENT);
            }
        }

        /* compiled from: FragmentViewTrackingStrategy.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ldf0/e;", "it", "Lbh0/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldf0/e;)Lbh0/m;"}, m122961k = 3, m122962mv = {1, 7, 0})
        /* renamed from: xh0.j$a$b */
        public static final class b extends Lambda implements Function1<InterfaceC21725e, C6540m> {

            /* renamed from: d */
            public static final b f342461d = new b();

            public b() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C6540m invoke(@NotNull InterfaceC21725e it) {
                Intrinsics.checkNotNullParameter(it, "it");
                InterfaceC21724d feature = it.getFeature("rum");
                if (feature != null) {
                    return (C6540m) feature.mo63806b();
                }
                return null;
            }
        }

        /* compiled from: FragmentViewTrackingStrategy.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ldf0/e;", "it", "Lzg0/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldf0/e;)Lzg0/f;"}, m122961k = 3, m122962mv = {1, 7, 0})
        /* renamed from: xh0.j$a$c */
        public static final class c extends Lambda implements Function1<InterfaceC21725e, InterfaceC87227f> {

            /* renamed from: d */
            public static final c f342462d = new c();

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

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC62356c<FragmentActivity> invoke() {
            C6540m c6540m = (C6540m) C82980j.this.m261939h(b.f342461d);
            InterfaceC87227f interfaceC87227f = (InterfaceC87227f) C82980j.this.m261939h(c.f342462d);
            if (c6540m == null || interfaceC87227f == null) {
                return new C62358e();
            }
            return new C62355b(new C90306a(C82980j.this), C82980j.this.m261955o(), c6540m, interfaceC87227f);
        }
    }

    /* compiled from: FragmentViewTrackingStrategy.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ldf0/e;", "sdkCore", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldf0/e;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: xh0.j$b */
    public static final class b extends Lambda implements Function1<InterfaceC21725e, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Activity f342463d;

        /* renamed from: e */
        public final /* synthetic */ C82980j f342464e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Activity activity, C82980j c82980j) {
            super(1);
            this.f342463d = activity;
            this.f342464e = c82980j;
        }

        /* renamed from: a */
        public final void m261961a(@NotNull InterfaceC21725e sdkCore) {
            Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
            if (!FragmentActivity.class.isAssignableFrom(this.f342463d.getClass())) {
                this.f342464e.m261954n().mo194379a(this.f342463d, sdkCore);
                return;
            }
            InterfaceC62356c interfaceC62356cM261951k = this.f342464e.m261951k();
            Activity activity = this.f342463d;
            Intrinsics.m123813h(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            interfaceC62356cM261951k.mo194379a((FragmentActivity) activity, sdkCore);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC21725e interfaceC21725e) {
            m261961a(interfaceC21725e);
            return Unit.f159932a;
        }
    }

    /* compiled from: FragmentViewTrackingStrategy.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lqh0/c;", "Landroid/app/Activity;", "g", "()Lqh0/c;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: xh0.j$c */
    public static final class c extends Lambda implements Function0<InterfaceC62356c<Activity>> {

        /* compiled from: FragmentViewTrackingStrategy.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Landroid/app/Fragment;", "it", "", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/app/Fragment;)Ljava/util/Map;"}, m122961k = 3, m122962mv = {1, 7, 0})
        /* renamed from: xh0.j$c$a */
        public static final class a extends Lambda implements Function1<android.app.Fragment, Map<String, ? extends Object>> {

            /* renamed from: d */
            public final /* synthetic */ C82980j f342466d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C82980j c82980j) {
                super(1);
                this.f342466d = c82980j;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Map<String, Object> invoke(@NotNull android.app.Fragment it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return C52159c.m164122a(this.f342466d.getTrackArguments() ? C41077t.m123589B(C82978h.m261948a(it.getArguments())) : new LinkedHashMap(), EnumC52160d.FRAGMENT);
            }
        }

        /* compiled from: FragmentViewTrackingStrategy.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ldf0/e;", "it", "Lbh0/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldf0/e;)Lbh0/m;"}, m122961k = 3, m122962mv = {1, 7, 0})
        /* renamed from: xh0.j$c$b */
        public static final class b extends Lambda implements Function1<InterfaceC21725e, C6540m> {

            /* renamed from: d */
            public static final b f342467d = new b();

            public b() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C6540m invoke(@NotNull InterfaceC21725e it) {
                Intrinsics.checkNotNullParameter(it, "it");
                InterfaceC21724d feature = it.getFeature("rum");
                if (feature != null) {
                    return (C6540m) feature.mo63806b();
                }
                return null;
            }
        }

        /* compiled from: FragmentViewTrackingStrategy.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ldf0/e;", "it", "Lzg0/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldf0/e;)Lzg0/f;"}, m122961k = 3, m122962mv = {1, 7, 0})
        /* renamed from: xh0.j$c$c, reason: collision with other inner class name */
        public static final class C90307c extends Lambda implements Function1<InterfaceC21725e, InterfaceC87227f> {

            /* renamed from: d */
            public static final C90307c f342468d = new C90307c();

            public C90307c() {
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

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC62356c<Activity> invoke() {
            C6540m c6540m = (C6540m) C82980j.this.m261939h(b.f342467d);
            InterfaceC87227f interfaceC87227f = (InterfaceC87227f) C82980j.this.m261939h(C90307c.f342468d);
            if (C82980j.this.getBuildSdkVersionProvider().getVersion() < 26 || c6540m == null || interfaceC87227f == null) {
                return new C62358e();
            }
            return new FragmentManagerFragmentLifecycleCallbacksC62362i(new a(C82980j.this), C82980j.this.m261953m(), c6540m, interfaceC87227f, C82980j.this.getBuildSdkVersionProvider());
        }
    }

    public C82980j(boolean z14, @NotNull InterfaceC82979i<Fragment> supportFragmentComponentPredicate, @NotNull InterfaceC82979i<android.app.Fragment> defaultFragmentComponentPredicate, @NotNull InterfaceC8154c buildSdkVersionProvider) {
        Intrinsics.checkNotNullParameter(supportFragmentComponentPredicate, "supportFragmentComponentPredicate");
        Intrinsics.checkNotNullParameter(defaultFragmentComponentPredicate, "defaultFragmentComponentPredicate");
        Intrinsics.checkNotNullParameter(buildSdkVersionProvider, "buildSdkVersionProvider");
        this.trackArguments = z14;
        this.supportFragmentComponentPredicate = supportFragmentComponentPredicate;
        this.defaultFragmentComponentPredicate = defaultFragmentComponentPredicate;
        this.buildSdkVersionProvider = buildSdkVersionProvider;
        this.androidXLifecycleCallbacks = LazyKt__LazyJVMKt.m122956b(new a());
        this.oreoLifecycleCallbacks = LazyKt__LazyJVMKt.m122956b(new c());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m123810e(C82980j.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m123813h(other, "null cannot be cast to non-null type com.datadog.android.rum.tracking.FragmentViewTrackingStrategy");
        C82980j c82980j = (C82980j) other;
        return this.trackArguments == c82980j.trackArguments && Intrinsics.m123810e(this.supportFragmentComponentPredicate, c82980j.supportFragmentComponentPredicate) && Intrinsics.m123810e(this.defaultFragmentComponentPredicate, c82980j.defaultFragmentComponentPredicate);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.trackArguments) * 31) + this.supportFragmentComponentPredicate.hashCode()) * 31) + this.defaultFragmentComponentPredicate.hashCode();
    }

    /* renamed from: k */
    public final InterfaceC62356c<FragmentActivity> m261951k() {
        return (InterfaceC62356c) this.androidXLifecycleCallbacks.getValue();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final InterfaceC8154c getBuildSdkVersionProvider() {
        return this.buildSdkVersionProvider;
    }

    @NotNull
    /* renamed from: m */
    public final InterfaceC82979i<android.app.Fragment> m261953m() {
        return this.defaultFragmentComponentPredicate;
    }

    /* renamed from: n */
    public final InterfaceC62356c<Activity> m261954n() {
        return (InterfaceC62356c) this.oreoLifecycleCallbacks.getValue();
    }

    @NotNull
    /* renamed from: o */
    public final InterfaceC82979i<Fragment> m261955o() {
        return this.supportFragmentComponentPredicate;
    }

    @Override // xh0.AbstractC82975e, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityStarted(activity);
        m261939h(new b(activity, this));
    }

    @Override // xh0.AbstractC82975e, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityStopped(activity);
        if (FragmentActivity.class.isAssignableFrom(activity.getClass())) {
            m261951k().mo194380b((FragmentActivity) activity);
        } else {
            m261954n().mo194380b(activity);
        }
    }

    /* renamed from: p, reason: from getter */
    public final boolean getTrackArguments() {
        return this.trackArguments;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public C82980j(boolean z14, @NotNull InterfaceC82979i<Fragment> supportFragmentComponentPredicate, @NotNull InterfaceC82979i<android.app.Fragment> defaultFragmentComponentPredicate) {
        this(z14, supportFragmentComponentPredicate, defaultFragmentComponentPredicate, InterfaceC8154c.INSTANCE.m33467a());
        Intrinsics.checkNotNullParameter(supportFragmentComponentPredicate, "supportFragmentComponentPredicate");
        Intrinsics.checkNotNullParameter(defaultFragmentComponentPredicate, "defaultFragmentComponentPredicate");
    }
}
