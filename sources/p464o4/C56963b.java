package p464o4;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.strictmode.FragmentReuseViolation;
import androidx.fragment.app.strictmode.FragmentTagUsageViolation;
import androidx.fragment.app.strictmode.GetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentRequestCodeUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetUserVisibleHintViolation;
import androidx.fragment.app.strictmode.Violation;
import androidx.fragment.app.strictmode.WrongFragmentContainerViolation;
import androidx.fragment.app.strictmode.WrongNestedHierarchyViolation;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FragmentStrictMode.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003;#/B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001e\u0010\u0013J\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010\u0015J\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b \u0010\u0015J\u001f\u0010!\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b!\u0010\u000eJ\u0019\u0010#\u001a\u00020\"2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J7\u0010-\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\"2\u000e\u0010+\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040*2\u000e\u0010,\u001a\n\u0012\u0006\b\u0001\u0012\u00020%0*H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\b2\u0006\u0010)\u001a\u00020\"2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104R\"\u0010:\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006<"}, m122960d2 = {"Lo4/b;", "", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "", "previousFragmentId", "", PhoneLaunchActivity.TAG, "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "container", "g", "(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;)V", "expectedParentFragment", "", "containerId", "o", "(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;I)V", "k", "(Landroidx/fragment/app/Fragment;)V", "h", "", "isVisibleToUser", "m", "(Landroidx/fragment/app/Fragment;Z)V", "violatingFragment", "targetFragment", "requestCode", "l", "j", "i", "n", "Lo4/b$c;", "b", "(Landroidx/fragment/app/Fragment;)Lo4/b$c;", "Landroidx/fragment/app/strictmode/Violation;", "violation", "e", "(Landroidx/fragment/app/strictmode/Violation;)V", "policy", "Ljava/lang/Class;", "fragmentClass", "violationClass", "q", "(Lo4/b$c;Ljava/lang/Class;Ljava/lang/Class;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo4/b$c;Landroidx/fragment/app/strictmode/Violation;)V", "Ljava/lang/Runnable;", "runnable", "p", "(Landroidx/fragment/app/Fragment;Ljava/lang/Runnable;)V", "Lo4/b$c;", "getDefaultPolicy", "()Lo4/b$c;", "setDefaultPolicy", "(Lo4/b$c;)V", "defaultPolicy", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: o4.b */
/* loaded from: classes.dex */
public final class C56963b {

    /* renamed from: a */
    @NotNull
    public static final C56963b f225637a = new C56963b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static c defaultPolicy = c.f225650d;

    /* compiled from: FragmentStrictMode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lo4/b$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: o4.b$a */
    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* compiled from: FragmentStrictMode.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, m122960d2 = {"Lo4/b$b;", "", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: o4.b$b */
    public interface b {
    }

    /* compiled from: FragmentStrictMode.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u00142\u00020\u0001:\u0001\u000fBC\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012 \u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\t0\u0007¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R4\u0010\u0016\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lo4/b$c;", "", "", "Lo4/b$a;", "flags", "Lo4/b$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "", "", "Ljava/lang/Class;", "Landroidx/fragment/app/strictmode/Violation;", "allowedViolations", "<init>", "(Ljava/util/Set;Lo4/b$b;Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Set;", "()Ljava/util/Set;", "b", "Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/Map;", "mAllowedViolations", "Lo4/b$b;", "()Lo4/b$b;", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: o4.b$c */
    public static final class c {

        /* renamed from: d */
        @JvmField
        @NotNull
        public static final c f225650d = new c(C41081x.m123629e(), null, C41077t.m123590j());

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Set<a> flags;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Map<String, Set<Class<? extends Violation>>> mAllowedViolations;

        /* JADX WARN: Multi-variable type inference failed */
        public c(@NotNull Set<? extends a> flags, b bVar, @NotNull Map<String, ? extends Set<Class<? extends Violation>>> allowedViolations) {
            Intrinsics.checkNotNullParameter(flags, "flags");
            Intrinsics.checkNotNullParameter(allowedViolations, "allowedViolations");
            this.flags = flags;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ? extends Set<Class<? extends Violation>>> entry : allowedViolations.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            this.mAllowedViolations = linkedHashMap;
        }

        @NotNull
        /* renamed from: a */
        public final Set<a> m177610a() {
            return this.flags;
        }

        /* renamed from: b */
        public final b m177611b() {
            return null;
        }

        @NotNull
        /* renamed from: c */
        public final Map<String, Set<Class<? extends Violation>>> m177612c() {
            return this.mAllowedViolations;
        }
    }

    /* renamed from: d */
    public static final void m177593d(String str, Violation violation) {
        Intrinsics.checkNotNullParameter(violation, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, violation);
        throw violation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    /* renamed from: f */
    public static final void m177594f(@NotNull Fragment fragment, @NotNull String previousFragmentId) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(previousFragmentId, "previousFragmentId");
        FragmentReuseViolation fragmentReuseViolation = new FragmentReuseViolation(fragment, previousFragmentId);
        C56963b c56963b = f225637a;
        c56963b.m177606e(fragmentReuseViolation);
        c cVarM177604b = c56963b.m177604b(fragment);
        if (cVarM177604b.m177610a().contains(a.DETECT_FRAGMENT_REUSE) && c56963b.m177608q(cVarM177604b, fragment.getClass(), fragmentReuseViolation.getClass())) {
            c56963b.m177605c(cVarM177604b, fragmentReuseViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    /* renamed from: g */
    public static final void m177595g(@NotNull Fragment fragment, ViewGroup container) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentTagUsageViolation fragmentTagUsageViolation = new FragmentTagUsageViolation(fragment, container);
        C56963b c56963b = f225637a;
        c56963b.m177606e(fragmentTagUsageViolation);
        c cVarM177604b = c56963b.m177604b(fragment);
        if (cVarM177604b.m177610a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && c56963b.m177608q(cVarM177604b, fragment.getClass(), fragmentTagUsageViolation.getClass())) {
            c56963b.m177605c(cVarM177604b, fragmentTagUsageViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    /* renamed from: h */
    public static final void m177596h(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        GetRetainInstanceUsageViolation getRetainInstanceUsageViolation = new GetRetainInstanceUsageViolation(fragment);
        C56963b c56963b = f225637a;
        c56963b.m177606e(getRetainInstanceUsageViolation);
        c cVarM177604b = c56963b.m177604b(fragment);
        if (cVarM177604b.m177610a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && c56963b.m177608q(cVarM177604b, fragment.getClass(), getRetainInstanceUsageViolation.getClass())) {
            c56963b.m177605c(cVarM177604b, getRetainInstanceUsageViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    /* renamed from: i */
    public static final void m177597i(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        GetTargetFragmentRequestCodeUsageViolation getTargetFragmentRequestCodeUsageViolation = new GetTargetFragmentRequestCodeUsageViolation(fragment);
        C56963b c56963b = f225637a;
        c56963b.m177606e(getTargetFragmentRequestCodeUsageViolation);
        c cVarM177604b = c56963b.m177604b(fragment);
        if (cVarM177604b.m177610a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && c56963b.m177608q(cVarM177604b, fragment.getClass(), getTargetFragmentRequestCodeUsageViolation.getClass())) {
            c56963b.m177605c(cVarM177604b, getTargetFragmentRequestCodeUsageViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    /* renamed from: j */
    public static final void m177598j(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        GetTargetFragmentUsageViolation getTargetFragmentUsageViolation = new GetTargetFragmentUsageViolation(fragment);
        C56963b c56963b = f225637a;
        c56963b.m177606e(getTargetFragmentUsageViolation);
        c cVarM177604b = c56963b.m177604b(fragment);
        if (cVarM177604b.m177610a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && c56963b.m177608q(cVarM177604b, fragment.getClass(), getTargetFragmentUsageViolation.getClass())) {
            c56963b.m177605c(cVarM177604b, getTargetFragmentUsageViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    /* renamed from: k */
    public static final void m177599k(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        SetRetainInstanceUsageViolation setRetainInstanceUsageViolation = new SetRetainInstanceUsageViolation(fragment);
        C56963b c56963b = f225637a;
        c56963b.m177606e(setRetainInstanceUsageViolation);
        c cVarM177604b = c56963b.m177604b(fragment);
        if (cVarM177604b.m177610a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && c56963b.m177608q(cVarM177604b, fragment.getClass(), setRetainInstanceUsageViolation.getClass())) {
            c56963b.m177605c(cVarM177604b, setRetainInstanceUsageViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    /* renamed from: l */
    public static final void m177600l(@NotNull Fragment violatingFragment, @NotNull Fragment targetFragment, int requestCode) {
        Intrinsics.checkNotNullParameter(violatingFragment, "violatingFragment");
        Intrinsics.checkNotNullParameter(targetFragment, "targetFragment");
        SetTargetFragmentUsageViolation setTargetFragmentUsageViolation = new SetTargetFragmentUsageViolation(violatingFragment, targetFragment, requestCode);
        C56963b c56963b = f225637a;
        c56963b.m177606e(setTargetFragmentUsageViolation);
        c cVarM177604b = c56963b.m177604b(violatingFragment);
        if (cVarM177604b.m177610a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && c56963b.m177608q(cVarM177604b, violatingFragment.getClass(), setTargetFragmentUsageViolation.getClass())) {
            c56963b.m177605c(cVarM177604b, setTargetFragmentUsageViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    /* renamed from: m */
    public static final void m177601m(@NotNull Fragment fragment, boolean isVisibleToUser) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        SetUserVisibleHintViolation setUserVisibleHintViolation = new SetUserVisibleHintViolation(fragment, isVisibleToUser);
        C56963b c56963b = f225637a;
        c56963b.m177606e(setUserVisibleHintViolation);
        c cVarM177604b = c56963b.m177604b(fragment);
        if (cVarM177604b.m177610a().contains(a.DETECT_SET_USER_VISIBLE_HINT) && c56963b.m177608q(cVarM177604b, fragment.getClass(), setUserVisibleHintViolation.getClass())) {
            c56963b.m177605c(cVarM177604b, setUserVisibleHintViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    /* renamed from: n */
    public static final void m177602n(@NotNull Fragment fragment, @NotNull ViewGroup container) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(container, "container");
        WrongFragmentContainerViolation wrongFragmentContainerViolation = new WrongFragmentContainerViolation(fragment, container);
        C56963b c56963b = f225637a;
        c56963b.m177606e(wrongFragmentContainerViolation);
        c cVarM177604b = c56963b.m177604b(fragment);
        if (cVarM177604b.m177610a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && c56963b.m177608q(cVarM177604b, fragment.getClass(), wrongFragmentContainerViolation.getClass())) {
            c56963b.m177605c(cVarM177604b, wrongFragmentContainerViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    /* renamed from: o */
    public static final void m177603o(@NotNull Fragment fragment, @NotNull Fragment expectedParentFragment, int containerId) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(expectedParentFragment, "expectedParentFragment");
        WrongNestedHierarchyViolation wrongNestedHierarchyViolation = new WrongNestedHierarchyViolation(fragment, expectedParentFragment, containerId);
        C56963b c56963b = f225637a;
        c56963b.m177606e(wrongNestedHierarchyViolation);
        c cVarM177604b = c56963b.m177604b(fragment);
        if (cVarM177604b.m177610a().contains(a.DETECT_WRONG_NESTED_HIERARCHY) && c56963b.m177608q(cVarM177604b, fragment.getClass(), wrongNestedHierarchyViolation.getClass())) {
            c56963b.m177605c(cVarM177604b, wrongNestedHierarchyViolation);
        }
    }

    /* renamed from: b */
    public final c m177604b(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
                Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "declaringFragment.parentFragmentManager");
                if (parentFragmentManager.m18111K0() != null) {
                    c cVarM18111K0 = parentFragmentManager.m18111K0();
                    Intrinsics.m123812g(cVarM18111K0);
                    return cVarM18111K0;
                }
            }
            fragment = fragment.getParentFragment();
        }
        return defaultPolicy;
    }

    /* renamed from: c */
    public final void m177605c(c policy, final Violation violation) {
        Fragment fragmentM18444a = violation.getFragment();
        final String name = fragmentM18444a.getClass().getName();
        if (policy.m177610a().contains(a.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + name, violation);
        }
        policy.m177611b();
        if (policy.m177610a().contains(a.PENALTY_DEATH)) {
            m177607p(fragmentM18444a, new Runnable() { // from class: o4.a
                @Override // java.lang.Runnable
                public final void run() {
                    C56963b.m177593d(name, violation);
                }
            });
        }
    }

    /* renamed from: e */
    public final void m177606e(Violation violation) {
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + violation.getFragment().getClass().getName(), violation);
        }
    }

    /* renamed from: p */
    public final void m177607p(Fragment fragment, Runnable runnable) {
        if (!fragment.isAdded()) {
            runnable.run();
            return;
        }
        Handler handler = fragment.getParentFragmentManager().m18093E0().getHandler();
        if (Intrinsics.m123810e(handler.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    /* renamed from: q */
    public final boolean m177608q(c policy, Class<? extends Fragment> fragmentClass, Class<? extends Violation> violationClass) {
        Set<Class<? extends Violation>> set = policy.m177612c().get(fragmentClass.getName());
        if (set == null) {
            return true;
        }
        if (Intrinsics.m123810e(violationClass.getSuperclass(), Violation.class) || !CollectionsKt.m123339k0(set, violationClass.getSuperclass())) {
            return !set.contains(violationClass);
        }
        return false;
    }
}
