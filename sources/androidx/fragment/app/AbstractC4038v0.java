package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.C3954R;
import androidx.view.C1502b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpecialEffectsController.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\b\b \u0018\u0000 .2\u00020\u0001:\u00049> &B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u0019J\r\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u0019J\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0000¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010\u0019J*\u0010&\u001a\u00020\r2\u0011\u0010%\u001a\r\u0012\t\u0012\u00070\u001e¢\u0006\u0002\b$0#2\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b&\u0010'J\"\u0010(\u001a\u00020\r2\u0011\u0010%\u001a\r\u0012\t\u0012\u00070\u001e¢\u0006\u0002\b$0#H\u0010¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\r2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\r¢\u0006\u0004\b.\u0010\u0019J\u0019\u00101\u001a\u0004\u0018\u00010\u001e2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u0004\u0018\u00010\u001e2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b3\u00102J'\u00105\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\rH\u0002¢\u0006\u0004\b7\u0010\u0019J\"\u00108\u001a\u00020\r2\u0011\u0010%\u001a\r\u0012\t\u0012\u00070\u001e¢\u0006\u0002\b$0#H\u0002¢\u0006\u0004\b8\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001e0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001e0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010?R\u0016\u0010C\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010BR\u0016\u0010D\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010B¨\u0006E"}, m122960d2 = {"Landroidx/fragment/app/v0;", "", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "Landroidx/fragment/app/k0;", "fragmentStateManager", "Landroidx/fragment/app/v0$d$a;", "s", "(Landroidx/fragment/app/k0;)Landroidx/fragment/app/v0$d$a;", "Landroidx/fragment/app/v0$d$b;", "finalState", "", "j", "(Landroidx/fragment/app/v0$d$b;Landroidx/fragment/app/k0;)V", "m", "(Landroidx/fragment/app/k0;)V", "k", "l", "", "isPop", "B", "(Z)V", "x", "()V", "w", "()Z", "r", "n", "Landroidx/fragment/app/v0$d;", "operation", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/fragment/app/v0$d;)V", "q", "", "Lkotlin/jvm/JvmSuppressWildcards;", "operations", "d", "(Ljava/util/List;Z)V", "e", "(Ljava/util/List;)V", "Landroidx/activity/b;", "backEvent", "y", "(Landroidx/activity/b;)V", PhoneLaunchActivity.TAG, "Landroidx/fragment/app/Fragment;", "fragment", "o", "(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/v0$d;", "p", "lifecycleImpact", "g", "(Landroidx/fragment/app/v0$d$b;Landroidx/fragment/app/v0$d$a;Landroidx/fragment/app/k0;)V", "A", "z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/view/ViewGroup;", "t", "()Landroid/view/ViewGroup;", "", "b", "Ljava/util/List;", "pendingOperations", "runningOperations", "Z", "operationDirectionIsPop", "isContainerPostponed", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.fragment.app.v0 */
/* loaded from: classes.dex */
public abstract class AbstractC4038v0 {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewGroup container;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<d> pendingOperations;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<d> runningOperations;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean operationDirectionIsPop;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isContainerPostponed;

    /* compiled from: SpecialEffectsController.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/fragment/app/v0$a;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "container", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/fragment/app/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/ViewGroup;Landroidx/fragment/app/FragmentManager;)Landroidx/fragment/app/v0;", "Landroidx/fragment/app/w0;", "factory", "b", "(Landroid/view/ViewGroup;Landroidx/fragment/app/w0;)Landroidx/fragment/app/v0;", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.fragment.app.v0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final AbstractC4038v0 m18493a(@NotNull ViewGroup container, @NotNull FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            InterfaceC4040w0 interfaceC4040w0M18108J0 = fragmentManager.m18108J0();
            Intrinsics.checkNotNullExpressionValue(interfaceC4040w0M18108J0, "fragmentManager.specialEffectsControllerFactory");
            return m18494b(container, interfaceC4040w0M18108J0);
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final AbstractC4038v0 m18494b(@NotNull ViewGroup container, @NotNull InterfaceC4040w0 factory) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(factory, "factory");
            Object tag = container.getTag(C3954R.id.special_effects_controller_view_tag);
            if (tag instanceof AbstractC4038v0) {
                return (AbstractC4038v0) tag;
            }
            AbstractC4038v0 abstractC4038v0Mo18217a = factory.mo18217a(container);
            Intrinsics.checkNotNullExpressionValue(abstractC4038v0Mo18217a, "factory.createController(container)");
            container.setTag(C3954R.id.special_effects_controller_view_tag, abstractC4038v0Mo18217a);
            return abstractC4038v0Mo18217a;
        }

        public Companion() {
        }
    }

    /* compiled from: SpecialEffectsController.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\bR\u001a\u0010\u0015\u001a\u00020\u00118\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012¨\u0006\u0018"}, m122960d2 = {"Landroidx/fragment/app/v0$b;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "container", "", "g", "(Landroid/view/ViewGroup;)V", PhoneLaunchActivity.TAG, "Landroidx/activity/b;", "backEvent", "e", "(Landroidx/activity/b;Landroid/view/ViewGroup;)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "Z", "b", "()Z", "isSeekingSupported", "isStarted", "isCancelled", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.fragment.app.v0$b */
    public static class b {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean isSeekingSupported;

        /* renamed from: b, reason: from kotlin metadata */
        public boolean isStarted;

        /* renamed from: c, reason: from kotlin metadata */
        public boolean isCancelled;

        /* renamed from: a */
        public final void m18495a(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!this.isCancelled) {
                mo18269c(container);
            }
            this.isCancelled = true;
        }

        /* renamed from: b, reason: from getter */
        public boolean getIsSeekingSupported() {
            return this.isSeekingSupported;
        }

        /* renamed from: c */
        public void mo18269c(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        /* renamed from: d */
        public void mo18270d(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        /* renamed from: e */
        public void mo18276e(@NotNull C1502b backEvent, @NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
        }

        /* renamed from: f */
        public void mo18277f(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        /* renamed from: g */
        public final void m18496g(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!this.isStarted) {
                mo18277f(container);
            }
            this.isStarted = true;
        }
    }

    /* compiled from: SpecialEffectsController.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0010¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/fragment/app/v0$c;", "Landroidx/fragment/app/v0$d;", "Landroidx/fragment/app/v0$d$b;", "finalState", "Landroidx/fragment/app/v0$d$a;", "lifecycleImpact", "Landroidx/fragment/app/k0;", "fragmentStateManager", "<init>", "(Landroidx/fragment/app/v0$d$b;Landroidx/fragment/app/v0$d$a;Landroidx/fragment/app/k0;)V", "", "q", "()V", "e", "l", "Landroidx/fragment/app/k0;", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.fragment.app.v0$c */
    public static final class c extends d {

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final C4016k0 fragmentStateManager;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(@NotNull d.b finalState, @NotNull d.a lifecycleImpact, @NotNull C4016k0 fragmentStateManager) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
            Fragment fragmentM18338k = fragmentStateManager.m18338k();
            Intrinsics.checkNotNullExpressionValue(fragmentM18338k, "fragmentStateManager.fragment");
            super(finalState, lifecycleImpact, fragmentM18338k);
            this.fragmentStateManager = fragmentStateManager;
        }

        @Override // androidx.fragment.app.AbstractC4038v0.d
        /* renamed from: e */
        public void mo18497e() {
            super.mo18497e();
            getFragment().mTransitioning = false;
            this.fragmentStateManager.m18340m();
        }

        @Override // androidx.fragment.app.AbstractC4038v0.d
        /* renamed from: q */
        public void mo18498q() {
            if (getIsStarted()) {
                return;
            }
            super.mo18498q();
            if (getLifecycleImpact() != d.a.ADDING) {
                if (getLifecycleImpact() == d.a.REMOVING) {
                    Fragment fragmentM18338k = this.fragmentStateManager.m18338k();
                    Intrinsics.checkNotNullExpressionValue(fragmentM18338k, "fragmentStateManager.fragment");
                    View viewRequireView = fragmentM18338k.requireView();
                    Intrinsics.checkNotNullExpressionValue(viewRequireView, "fragment.requireView()");
                    if (FragmentManager.m18064R0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewRequireView.findFocus() + " on view " + viewRequireView + " for Fragment " + fragmentM18338k);
                    }
                    viewRequireView.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragmentM18338k2 = this.fragmentStateManager.m18338k();
            Intrinsics.checkNotNullExpressionValue(fragmentM18338k2, "fragmentStateManager.fragment");
            View viewFindFocus = fragmentM18338k2.mView.findFocus();
            if (viewFindFocus != null) {
                fragmentM18338k2.setFocusedView(viewFindFocus);
                if (FragmentManager.m18064R0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragmentM18338k2);
                }
            }
            View viewRequireView2 = getFragment().requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView2, "this.fragment.requireView()");
            if (viewRequireView2.getParent() == null) {
                this.fragmentStateManager.m18329b();
                viewRequireView2.setAlpha(0.0f);
            }
            if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
                viewRequireView2.setVisibility(4);
            }
            viewRequireView2.setAlpha(fragmentM18338k2.getPostOnViewCreatedAlpha());
        }
    }

    /* compiled from: SpecialEffectsController.kt */
    @Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010!\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001:\u0002\u001a\u001eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u000fH\u0017¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000fH\u0011¢\u0006\u0004\b#\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010.\u001a\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0018018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00102R$\u00108\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u00105\u001a\u0004\b6\u00107R$\u0010:\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b \u00105\u001a\u0004\b9\u00107R$\u0010=\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b;\u00105\u001a\u0004\b<\u00107R$\u0010?\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b%\u00105\u001a\u0004\b>\u00107R\"\u0010C\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00105\u001a\u0004\b@\u00107\"\u0004\bA\u0010BR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001c018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00102R \u0010G\u001a\b\u0012\u0004\u0012\u00020\u001c0E8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b@\u00102\u001a\u0004\b;\u0010F¨\u0006H"}, m122960d2 = {"Landroidx/fragment/app/v0$d;", "", "Landroidx/fragment/app/v0$d$b;", "finalState", "Landroidx/fragment/app/v0$d$a;", "lifecycleImpact", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroidx/fragment/app/v0$d$b;Landroidx/fragment/app/v0$d$a;Landroidx/fragment/app/Fragment;)V", "", "toString", "()Ljava/lang/String;", "Landroid/view/ViewGroup;", "container", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/ViewGroup;)V", "", "withSeeking", "d", "(Landroid/view/ViewGroup;Z)V", "p", "(Landroidx/fragment/app/v0$d$b;Landroidx/fragment/app/v0$d$a;)V", "Ljava/lang/Runnable;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Runnable;)V", "Landroidx/fragment/app/v0$b;", "effect", "b", "(Landroidx/fragment/app/v0$b;)V", PhoneLaunchActivity.TAG, "q", "()V", "e", "Landroidx/fragment/app/v0$d$b;", "h", "()Landroidx/fragment/app/v0$d$b;", "setFinalState", "(Landroidx/fragment/app/v0$d$b;)V", "Landroidx/fragment/app/v0$d$a;", "j", "()Landroidx/fragment/app/v0$d$a;", "setLifecycleImpact", "(Landroidx/fragment/app/v0$d$a;)V", "Landroidx/fragment/app/Fragment;", "i", "()Landroidx/fragment/app/Fragment;", "", "Ljava/util/List;", "completionListeners", "<set-?>", "Z", "l", "()Z", "isCanceled", "m", "isComplete", "g", "n", "isSeeking", "o", "isStarted", "k", "r", "(Z)V", "isAwaitingContainerChanges", "_effects", "", "()Ljava/util/List;", "effects", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.fragment.app.v0$d */
    public static class d {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public b finalState;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public a lifecycleImpact;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Fragment fragment;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<Runnable> completionListeners;

        /* renamed from: e, reason: from kotlin metadata */
        public boolean isCanceled;

        /* renamed from: f, reason: from kotlin metadata */
        public boolean isComplete;

        /* renamed from: g, reason: from kotlin metadata */
        public boolean isSeeking;

        /* renamed from: h, reason: from kotlin metadata */
        public boolean isStarted;

        /* renamed from: i, reason: from kotlin metadata */
        public boolean isAwaitingContainerChanges;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final List<b> _effects;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final List<b> effects;

        /* compiled from: SpecialEffectsController.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/fragment/app/v0$d$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.fragment.app.v0$d$a */
        public enum a {
            NONE,
            ADDING,
            REMOVING
        }

        /* compiled from: SpecialEffectsController.kt */
        @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0080\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/fragment/app/v0$d$b;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/view/View;", "view", "Landroid/view/ViewGroup;", "container", "", "b", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "h", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.fragment.app.v0$d$b */
        public enum b {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* renamed from: d, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            /* compiled from: SpecialEffectsController.kt */
            @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/fragment/app/v0$d$b$a;", "", "<init>", "()V", "Landroid/view/View;", "Landroidx/fragment/app/v0$d$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Landroidx/fragment/app/v0$d$b;", "", "visibility", "b", "(I)Landroidx/fragment/app/v0$d$b;", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.fragment.app.v0$d$b$a, reason: from kotlin metadata */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                /* renamed from: a */
                public final b m18519a(@NotNull View view) {
                    Intrinsics.checkNotNullParameter(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? b.INVISIBLE : m18520b(view.getVisibility());
                }

                @JvmStatic
                @NotNull
                /* renamed from: b */
                public final b m18520b(int visibility) {
                    if (visibility == 0) {
                        return b.VISIBLE;
                    }
                    if (visibility == 4) {
                        return b.INVISIBLE;
                    }
                    if (visibility == 8) {
                        return b.GONE;
                    }
                    throw new IllegalArgumentException("Unknown visibility " + visibility);
                }

                public Companion() {
                }
            }

            /* compiled from: SpecialEffectsController.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.fragment.app.v0$d$b$b, reason: collision with other inner class name */
            public /* synthetic */ class C89248b {

                /* renamed from: a */
                public static final /* synthetic */ int[] f22348a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f22348a = iArr;
                }
            }

            @JvmStatic
            @NotNull
            /* renamed from: i */
            public static final b m18517i(int i14) {
                return INSTANCE.m18520b(i14);
            }

            /* renamed from: b */
            public final void m18518b(@NotNull View view, @NotNull ViewGroup container) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(container, "container");
                int i14 = C89248b.f22348a[ordinal()];
                if (i14 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (FragmentManager.m18064R0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i14 == 2) {
                    if (FragmentManager.m18064R0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    ViewParent parent2 = view.getParent();
                    if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                        if (FragmentManager.m18064R0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + container);
                        }
                        container.addView(view);
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i14 == 3) {
                    if (FragmentManager.m18064R0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i14 != 4) {
                    return;
                }
                if (FragmentManager.m18064R0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        /* compiled from: SpecialEffectsController.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.fragment.app.v0$d$c */
        public /* synthetic */ class c {

            /* renamed from: a */
            public static final /* synthetic */ int[] f22349a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f22349a = iArr;
            }
        }

        public d(@NotNull b finalState, @NotNull a lifecycleImpact, @NotNull Fragment fragment) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.finalState = finalState;
            this.lifecycleImpact = lifecycleImpact;
            this.fragment = fragment;
            this.completionListeners = new ArrayList();
            this.isAwaitingContainerChanges = true;
            ArrayList arrayList = new ArrayList();
            this._effects = arrayList;
            this.effects = arrayList;
        }

        /* renamed from: a */
        public final void m18499a(@NotNull Runnable listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.completionListeners.add(listener);
        }

        /* renamed from: b */
        public final void m18500b(@NotNull b effect) {
            Intrinsics.checkNotNullParameter(effect, "effect");
            this._effects.add(effect);
        }

        /* renamed from: c */
        public final void m18501c(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.isStarted = false;
            if (this.isCanceled) {
                return;
            }
            this.isCanceled = true;
            if (this._effects.isEmpty()) {
                mo18497e();
                return;
            }
            Iterator it = CollectionsKt.m123352q1(this.effects).iterator();
            while (it.hasNext()) {
                ((b) it.next()).m18495a(container);
            }
        }

        /* renamed from: d */
        public final void m18502d(@NotNull ViewGroup container, boolean withSeeking) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (this.isCanceled) {
                return;
            }
            if (withSeeking) {
                this.isSeeking = true;
            }
            m18501c(container);
        }

        /* renamed from: e */
        public void mo18497e() {
            this.isStarted = false;
            if (this.isComplete) {
                return;
            }
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.isComplete = true;
            Iterator<T> it = this.completionListeners.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        /* renamed from: f */
        public final void m18503f(@NotNull b effect) {
            Intrinsics.checkNotNullParameter(effect, "effect");
            if (this._effects.remove(effect) && this._effects.isEmpty()) {
                mo18497e();
            }
        }

        @NotNull
        /* renamed from: g */
        public final List<b> m18504g() {
            return this.effects;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final b getFinalState() {
            return this.finalState;
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final Fragment getFragment() {
            return this.fragment;
        }

        @NotNull
        /* renamed from: j, reason: from getter */
        public final a getLifecycleImpact() {
            return this.lifecycleImpact;
        }

        /* renamed from: k, reason: from getter */
        public final boolean getIsAwaitingContainerChanges() {
            return this.isAwaitingContainerChanges;
        }

        /* renamed from: l, reason: from getter */
        public final boolean getIsCanceled() {
            return this.isCanceled;
        }

        /* renamed from: m, reason: from getter */
        public final boolean getIsComplete() {
            return this.isComplete;
        }

        /* renamed from: n, reason: from getter */
        public final boolean getIsSeeking() {
            return this.isSeeking;
        }

        /* renamed from: o, reason: from getter */
        public final boolean getIsStarted() {
            return this.isStarted;
        }

        /* renamed from: p */
        public final void m18513p(@NotNull b finalState, @NotNull a lifecycleImpact) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            int i14 = c.f22349a[lifecycleImpact.ordinal()];
            if (i14 == 1) {
                if (this.finalState == b.REMOVED) {
                    if (FragmentManager.m18064R0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.fragment + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.lifecycleImpact + " to ADDING.");
                    }
                    this.finalState = b.VISIBLE;
                    this.lifecycleImpact = a.ADDING;
                    this.isAwaitingContainerChanges = true;
                    return;
                }
                return;
            }
            if (i14 == 2) {
                if (FragmentManager.m18064R0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.fragment + " mFinalState = " + this.finalState + " -> REMOVED. mLifecycleImpact  = " + this.lifecycleImpact + " to REMOVING.");
                }
                this.finalState = b.REMOVED;
                this.lifecycleImpact = a.REMOVING;
                this.isAwaitingContainerChanges = true;
                return;
            }
            if (i14 == 3 && this.finalState != b.REMOVED) {
                if (FragmentManager.m18064R0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.fragment + " mFinalState = " + this.finalState + " -> " + finalState + '.');
                }
                this.finalState = finalState;
            }
        }

        /* renamed from: q */
        public void mo18498q() {
            this.isStarted = true;
        }

        /* renamed from: r */
        public final void m18514r(boolean z14) {
            this.isAwaitingContainerChanges = z14;
        }

        @NotNull
        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.finalState + " lifecycleImpact = " + this.lifecycleImpact + " fragment = " + this.fragment + '}';
        }
    }

    /* compiled from: SpecialEffectsController.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.fragment.app.v0$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f22350a;

        static {
            int[] iArr = new int[d.a.values().length];
            try {
                iArr[d.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f22350a = iArr;
        }
    }

    public AbstractC4038v0(@NotNull ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.container = container;
        this.pendingOperations = new ArrayList();
        this.runningOperations = new ArrayList();
    }

    /* renamed from: h */
    public static final void m18468h(AbstractC4038v0 this$0, c operation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        if (this$0.pendingOperations.contains(operation)) {
            d.b finalState = operation.getFinalState();
            View view = operation.getFragment().mView;
            Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
            finalState.m18518b(view, this$0.container);
        }
    }

    /* renamed from: i */
    public static final void m18469i(AbstractC4038v0 this$0, c operation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        this$0.pendingOperations.remove(operation);
        this$0.runningOperations.remove(operation);
    }

    @JvmStatic
    @NotNull
    /* renamed from: u */
    public static final AbstractC4038v0 m18470u(@NotNull ViewGroup viewGroup, @NotNull FragmentManager fragmentManager) {
        return INSTANCE.m18493a(viewGroup, fragmentManager);
    }

    @JvmStatic
    @NotNull
    /* renamed from: v */
    public static final AbstractC4038v0 m18471v(@NotNull ViewGroup viewGroup, @NotNull InterfaceC4040w0 interfaceC4040w0) {
        return INSTANCE.m18494b(viewGroup, interfaceC4040w0);
    }

    /* renamed from: A */
    public final void m18472A() {
        for (d dVar : this.pendingOperations) {
            if (dVar.getLifecycleImpact() == d.a.ADDING) {
                View viewRequireView = dVar.getFragment().requireView();
                Intrinsics.checkNotNullExpressionValue(viewRequireView, "fragment.requireView()");
                dVar.m18513p(d.b.INSTANCE.m18520b(viewRequireView.getVisibility()), d.a.NONE);
            }
        }
    }

    /* renamed from: B */
    public final void m18473B(boolean isPop) {
        this.operationDirectionIsPop = isPop;
    }

    /* renamed from: c */
    public final void m18474c(@NotNull d operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (operation.getIsAwaitingContainerChanges()) {
            d.b finalState = operation.getFinalState();
            View viewRequireView = operation.getFragment().requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView, "operation.fragment.requireView()");
            finalState.m18518b(viewRequireView, this.container);
            operation.m18514r(false);
        }
    }

    /* renamed from: d */
    public abstract void mo18268d(@NotNull List<d> operations, boolean isPop);

    /* renamed from: e */
    public void m18475e(@NotNull List<d> operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = operations.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((d) it.next()).m18504g());
        }
        List listQ1 = CollectionsKt.m123352q1(CollectionsKt.m123362v1(arrayList));
        int size = listQ1.size();
        for (int i14 = 0; i14 < size; i14++) {
            ((b) listQ1.get(i14)).mo18270d(this.container);
        }
        int size2 = operations.size();
        for (int i15 = 0; i15 < size2; i15++) {
            m18474c(operations.get(i15));
        }
        List listQ12 = CollectionsKt.m123352q1(operations);
        int size3 = listQ12.size();
        for (int i16 = 0; i16 < size3; i16++) {
            d dVar = (d) listQ12.get(i16);
            if (dVar.m18504g().isEmpty()) {
                dVar.mo18497e();
            }
        }
    }

    /* renamed from: f */
    public final void m18476f() {
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
        }
        m18492z(this.runningOperations);
        m18475e(this.runningOperations);
    }

    /* renamed from: g */
    public final void m18477g(d.b finalState, d.a lifecycleImpact, C4016k0 fragmentStateManager) {
        synchronized (this.pendingOperations) {
            try {
                Fragment fragmentM18338k = fragmentStateManager.m18338k();
                Intrinsics.checkNotNullExpressionValue(fragmentM18338k, "fragmentStateManager.fragment");
                d dVarM18483o = m18483o(fragmentM18338k);
                if (dVarM18483o == null) {
                    if (fragmentStateManager.m18338k().mTransitioning) {
                        Fragment fragmentM18338k2 = fragmentStateManager.m18338k();
                        Intrinsics.checkNotNullExpressionValue(fragmentM18338k2, "fragmentStateManager.fragment");
                        dVarM18483o = m18484p(fragmentM18338k2);
                    } else {
                        dVarM18483o = null;
                    }
                }
                if (dVarM18483o != null) {
                    dVarM18483o.m18513p(finalState, lifecycleImpact);
                    return;
                }
                final c cVar = new c(finalState, lifecycleImpact, fragmentStateManager);
                this.pendingOperations.add(cVar);
                cVar.m18499a(new Runnable() { // from class: androidx.fragment.app.t0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4038v0.m18468h(this.f22308d, cVar);
                    }
                });
                cVar.m18499a(new Runnable() { // from class: androidx.fragment.app.u0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4038v0.m18469i(this.f22310d, cVar);
                    }
                });
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: j */
    public final void m18478j(@NotNull d.b finalState, @NotNull C4016k0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(finalState, "finalState");
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.m18064R0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragmentStateManager.m18338k());
        }
        m18477g(finalState, d.a.ADDING, fragmentStateManager);
    }

    /* renamed from: k */
    public final void m18479k(@NotNull C4016k0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.m18064R0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragmentStateManager.m18338k());
        }
        m18477g(d.b.GONE, d.a.NONE, fragmentStateManager);
    }

    /* renamed from: l */
    public final void m18480l(@NotNull C4016k0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.m18064R0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragmentStateManager.m18338k());
        }
        m18477g(d.b.REMOVED, d.a.REMOVING, fragmentStateManager);
    }

    /* renamed from: m */
    public final void m18481m(@NotNull C4016k0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.m18064R0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragmentStateManager.m18338k());
        }
        m18477g(d.b.VISIBLE, d.a.NONE, fragmentStateManager);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0184  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m18482n() {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.AbstractC4038v0.m18482n():void");
    }

    /* renamed from: o */
    public final d m18483o(Fragment fragment) {
        Object next;
        Iterator<T> it = this.pendingOperations.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            d dVar = (d) next;
            if (Intrinsics.m123810e(dVar.getFragment(), fragment) && !dVar.getIsCanceled()) {
                break;
            }
        }
        return (d) next;
    }

    /* renamed from: p */
    public final d m18484p(Fragment fragment) {
        Object next;
        Iterator<T> it = this.runningOperations.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            d dVar = (d) next;
            if (Intrinsics.m123810e(dVar.getFragment(), fragment) && !dVar.getIsCanceled()) {
                break;
            }
        }
        return (d) next;
    }

    /* renamed from: q */
    public final void m18485q() {
        if (FragmentManager.m18064R0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.container.isAttachedToWindow();
        synchronized (this.pendingOperations) {
            try {
                m18472A();
                m18492z(this.pendingOperations);
                for (d dVar : CollectionsKt.m123358t1(this.runningOperations)) {
                    if (FragmentManager.m18064R0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.container + " is not attached to window. ") + "Cancelling running operation " + dVar);
                    }
                    dVar.m18501c(this.container);
                }
                for (d dVar2 : CollectionsKt.m123358t1(this.pendingOperations)) {
                    if (FragmentManager.m18064R0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.container + " is not attached to window. ") + "Cancelling pending operation " + dVar2);
                    }
                    dVar2.m18501c(this.container);
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: r */
    public final void m18486r() {
        if (this.isContainerPostponed) {
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.isContainerPostponed = false;
            m18482n();
        }
    }

    /* renamed from: s */
    public final d.a m18487s(@NotNull C4016k0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        Fragment fragmentM18338k = fragmentStateManager.m18338k();
        Intrinsics.checkNotNullExpressionValue(fragmentM18338k, "fragmentStateManager.fragment");
        d dVarM18483o = m18483o(fragmentM18338k);
        d.a lifecycleImpact = dVarM18483o != null ? dVarM18483o.getLifecycleImpact() : null;
        d dVarM18484p = m18484p(fragmentM18338k);
        d.a lifecycleImpact2 = dVarM18484p != null ? dVarM18484p.getLifecycleImpact() : null;
        int i14 = lifecycleImpact == null ? -1 : e.f22350a[lifecycleImpact.ordinal()];
        return (i14 == -1 || i14 == 1) ? lifecycleImpact2 : lifecycleImpact;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final ViewGroup getContainer() {
        return this.container;
    }

    /* renamed from: w */
    public final boolean m18489w() {
        return !this.pendingOperations.isEmpty();
    }

    /* renamed from: x */
    public final void m18490x() {
        d dVarPrevious;
        synchronized (this.pendingOperations) {
            try {
                m18472A();
                List<d> list = this.pendingOperations;
                ListIterator<d> listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        dVarPrevious = null;
                        break;
                    }
                    dVarPrevious = listIterator.previous();
                    d dVar = dVarPrevious;
                    d.b.Companion companion = d.b.INSTANCE;
                    View view = dVar.getFragment().mView;
                    Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
                    d.b bVarM18519a = companion.m18519a(view);
                    d.b finalState = dVar.getFinalState();
                    d.b bVar = d.b.VISIBLE;
                    if (finalState == bVar && bVarM18519a != bVar) {
                        break;
                    }
                }
                d dVar2 = dVarPrevious;
                Fragment fragment = dVar2 != null ? dVar2.getFragment() : null;
                this.isContainerPostponed = fragment != null ? fragment.isPostponed() : false;
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: y */
    public final void m18491y(@NotNull C1502b backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        if (FragmentManager.m18064R0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + backEvent.getProgress());
        }
        List<d> list = this.runningOperations;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((d) it.next()).m18504g());
        }
        List listQ1 = CollectionsKt.m123352q1(CollectionsKt.m123362v1(arrayList));
        int size = listQ1.size();
        for (int i14 = 0; i14 < size; i14++) {
            ((b) listQ1.get(i14)).mo18276e(backEvent, this.container);
        }
    }

    /* renamed from: z */
    public final void m18492z(List<d> operations) {
        int size = operations.size();
        for (int i14 = 0; i14 < size; i14++) {
            operations.get(i14).mo18498q();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = operations.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((d) it.next()).m18504g());
        }
        List listQ1 = CollectionsKt.m123352q1(CollectionsKt.m123362v1(arrayList));
        int size2 = listQ1.size();
        for (int i15 = 0; i15 < size2; i15++) {
            ((b) listQ1.get(i15)).m18496g(this.container);
        }
    }
}
