package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.collection.C1737a;
import androidx.core.app.AbstractC3754x;
import androidx.fragment.app.AbstractC4038v0;
import androidx.fragment.app.C4001d;
import androidx.fragment.app.C4029r;
import androidx.view.C1502b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33546d;
import p423m3.C46023c1;
import p423m3.C46043h1;
import p423m3.ViewTreeObserverOnPreDrawListenerC46062m0;

/* compiled from: DefaultSpecialEffectsController.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001:\b%&'\f()*+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006H\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ9\u0010\u0017\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001e\u001a\u00020\u000b*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010#\u001a\u00020\u000b2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0 2\u0006\u0010\"\u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010$¨\u0006,"}, m122960d2 = {"Landroidx/fragment/app/d;", "Landroidx/fragment/app/v0;", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "", "Landroidx/fragment/app/v0$d;", "operations", "", "isPop", "", "d", "(Ljava/util/List;Z)V", "I", "(Ljava/util/List;)V", "Landroidx/fragment/app/d$b;", "animationInfos", "D", "Landroidx/fragment/app/d$h;", "transitionInfos", "firstOut", "lastIn", "F", "(Ljava/util/List;ZLandroidx/fragment/app/v0$d;Landroidx/fragment/app/v0$d;)V", "Landroidx/collection/a;", "", "Landroid/view/View;", "", "names", "H", "(Landroidx/collection/a;Ljava/util/Collection;)V", "", "namedViews", "view", "G", "(Ljava/util/Map;Landroid/view/View;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "h", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.fragment.app.d */
/* loaded from: classes.dex */
public final class C4001d extends AbstractC4038v0 {

    /* compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/fragment/app/d$a;", "Landroidx/fragment/app/v0$b;", "Landroidx/fragment/app/d$b;", "animationInfo", "<init>", "(Landroidx/fragment/app/d$b;)V", "Landroid/view/ViewGroup;", "container", "", "d", "(Landroid/view/ViewGroup;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/fragment/app/d$b;", "h", "()Landroidx/fragment/app/d$b;", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.fragment.app.d$a */
    public static final class a extends AbstractC4038v0.b {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final b animationInfo;

        /* compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, m122960d2 = {"androidx/fragment/app/d$a$a", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", DialogElement.JSON_PROPERTY_ANIMATION, "", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "onAnimationEnd", "onAnimationRepeat", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.fragment.app.d$a$a, reason: collision with other inner class name */
        public static final class AnimationAnimationListenerC89247a implements Animation.AnimationListener {

            /* renamed from: a */
            public final /* synthetic */ AbstractC4038v0.d f22136a;

            /* renamed from: b */
            public final /* synthetic */ ViewGroup f22137b;

            /* renamed from: c */
            public final /* synthetic */ View f22138c;

            /* renamed from: d */
            public final /* synthetic */ a f22139d;

            public AnimationAnimationListenerC89247a(AbstractC4038v0.d dVar, ViewGroup viewGroup, View view, a aVar) {
                this.f22136a = dVar;
                this.f22137b = viewGroup;
                this.f22138c = view;
                this.f22139d = aVar;
            }

            /* renamed from: b */
            public static final void m18273b(ViewGroup container, View view, a this$0) {
                Intrinsics.checkNotNullParameter(container, "$container");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                container.endViewTransition(view);
                this$0.getAnimationInfo().getOperation().m18503f(this$0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(@NotNull Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                final ViewGroup viewGroup = this.f22137b;
                final View view = this.f22138c;
                final a aVar = this.f22139d;
                viewGroup.post(new Runnable() { // from class: androidx.fragment.app.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4001d.a.AnimationAnimationListenerC89247a.m18273b(viewGroup, view, aVar);
                    }
                });
                if (FragmentManager.m18064R0(2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.f22136a + " has ended.");
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(@NotNull Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(@NotNull Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (FragmentManager.m18064R0(2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.f22136a + " has reached onAnimationStart.");
                }
            }
        }

        public a(@NotNull b animationInfo) {
            Intrinsics.checkNotNullParameter(animationInfo, "animationInfo");
            this.animationInfo = animationInfo;
        }

        @Override // androidx.fragment.app.AbstractC4038v0.b
        /* renamed from: c */
        public void mo18269c(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            AbstractC4038v0.d operation = this.animationInfo.getOperation();
            View view = operation.getFragment().mView;
            view.clearAnimation();
            container.endViewTransition(view);
            this.animationInfo.getOperation().m18503f(this);
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Animation from operation " + operation + " has been cancelled.");
            }
        }

        @Override // androidx.fragment.app.AbstractC4038v0.b
        /* renamed from: d */
        public void mo18270d(@NotNull ViewGroup container) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(container, "container");
            if (this.animationInfo.m18283b()) {
                this.animationInfo.getOperation().m18503f(this);
                return;
            }
            Context context = container.getContext();
            AbstractC4038v0.d operation = this.animationInfo.getOperation();
            View view = operation.getFragment().mView;
            b bVar = this.animationInfo;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C4029r.a aVarM18274c = bVar.m18274c(context);
            if (aVarM18274c == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Animation animation = aVarM18274c.f22288a;
            if (animation == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (operation.getFinalState() != AbstractC4038v0.d.b.REMOVED) {
                view.startAnimation(animation);
                this.animationInfo.getOperation().m18503f(this);
                return;
            }
            container.startViewTransition(view);
            C4029r.b bVar2 = new C4029r.b(animation, container, view);
            bVar2.setAnimationListener(new AnimationAnimationListenerC89247a(operation, container, view, this));
            view.startAnimation(bVar2);
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Animation from operation " + operation + " has started.");
            }
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final b getAnimationInfo() {
            return this.animationInfo;
        }
    }

    /* compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Landroidx/fragment/app/d$b;", "Landroidx/fragment/app/d$f;", "Landroidx/fragment/app/v0$d;", "operation", "", "isPop", "<init>", "(Landroidx/fragment/app/v0$d;Z)V", "Landroid/content/Context;", "context", "Landroidx/fragment/app/r$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;)Landroidx/fragment/app/r$a;", "b", "Z", "isAnimLoaded", "d", "Landroidx/fragment/app/r$a;", DialogElement.JSON_PROPERTY_ANIMATION, "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.fragment.app.d$b */
    public static final class b extends f {

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isPop;

        /* renamed from: c, reason: from kotlin metadata */
        public boolean isAnimLoaded;

        /* renamed from: d, reason: from kotlin metadata */
        public C4029r.a animation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull AbstractC4038v0.d operation, boolean z14) {
            super(operation);
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.isPop = z14;
        }

        /* renamed from: c */
        public final C4029r.a m18274c(@NotNull Context context) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this.isAnimLoaded) {
                return this.animation;
            }
            C4029r.a aVarM18436b = C4029r.m18436b(context, getOperation().getFragment(), getOperation().getFinalState() == AbstractC4038v0.d.b.VISIBLE, this.isPop);
            this.animation = aVarM18436b;
            this.isAnimLoaded = true;
            return aVarM18436b;
        }
    }

    /* compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Landroidx/fragment/app/d$c;", "Landroidx/fragment/app/v0$b;", "Landroidx/fragment/app/d$b;", "animatorInfo", "<init>", "(Landroidx/fragment/app/d$b;)V", "Landroid/view/ViewGroup;", "container", "", PhoneLaunchActivity.TAG, "(Landroid/view/ViewGroup;)V", "Landroidx/activity/b;", "backEvent", "e", "(Landroidx/activity/b;Landroid/view/ViewGroup;)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/fragment/app/d$b;", "h", "()Landroidx/fragment/app/d$b;", "Landroid/animation/AnimatorSet;", "Landroid/animation/AnimatorSet;", "getAnimator", "()Landroid/animation/AnimatorSet;", "setAnimator", "(Landroid/animation/AnimatorSet;)V", "animator", "", "b", "()Z", "isSeekingSupported", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.fragment.app.d$c */
    public static final class c extends AbstractC4038v0.b {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final b animatorInfo;

        /* renamed from: e, reason: from kotlin metadata */
        public AnimatorSet animator;

        /* compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"androidx/fragment/app/d$c$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "anim", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.fragment.app.d$c$a */
        public static final class a extends AnimatorListenerAdapter {

            /* renamed from: d */
            public final /* synthetic */ ViewGroup f22145d;

            /* renamed from: e */
            public final /* synthetic */ View f22146e;

            /* renamed from: f */
            public final /* synthetic */ boolean f22147f;

            /* renamed from: g */
            public final /* synthetic */ AbstractC4038v0.d f22148g;

            /* renamed from: h */
            public final /* synthetic */ c f22149h;

            public a(ViewGroup viewGroup, View view, boolean z14, AbstractC4038v0.d dVar, c cVar) {
                this.f22145d = viewGroup;
                this.f22146e = view;
                this.f22147f = z14;
                this.f22148g = dVar;
                this.f22149h = cVar;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator anim) {
                Intrinsics.checkNotNullParameter(anim, "anim");
                this.f22145d.endViewTransition(this.f22146e);
                if (this.f22147f) {
                    AbstractC4038v0.d.b finalState = this.f22148g.getFinalState();
                    View viewToAnimate = this.f22146e;
                    Intrinsics.checkNotNullExpressionValue(viewToAnimate, "viewToAnimate");
                    finalState.m18518b(viewToAnimate, this.f22145d);
                }
                this.f22149h.getAnimatorInfo().getOperation().m18503f(this.f22149h);
                if (FragmentManager.m18064R0(2)) {
                    Log.v("FragmentManager", "Animator from operation " + this.f22148g + " has ended.");
                }
            }
        }

        public c(@NotNull b animatorInfo) {
            Intrinsics.checkNotNullParameter(animatorInfo, "animatorInfo");
            this.animatorInfo = animatorInfo;
        }

        @Override // androidx.fragment.app.AbstractC4038v0.b
        /* renamed from: b */
        public boolean getIsSeekingSupported() {
            return true;
        }

        @Override // androidx.fragment.app.AbstractC4038v0.b
        /* renamed from: c */
        public void mo18269c(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().m18503f(this);
                return;
            }
            AbstractC4038v0.d operation = this.animatorInfo.getOperation();
            if (operation.getIsSeeking()) {
                e.f22151a.m18280a(animatorSet);
            } else {
                animatorSet.end();
            }
            if (FragmentManager.m18064R0(2)) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("Animator from operation ");
                sb4.append(operation);
                sb4.append(" has been canceled");
                sb4.append(operation.getIsSeeking() ? " with seeking." : TypeaheadConstants.DOT_VALUE);
                sb4.append(' ');
                Log.v("FragmentManager", sb4.toString());
            }
        }

        @Override // androidx.fragment.app.AbstractC4038v0.b
        /* renamed from: d */
        public void mo18270d(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            AbstractC4038v0.d operation = this.animatorInfo.getOperation();
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().m18503f(this);
                return;
            }
            animatorSet.start();
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Animator from operation " + operation + " has started.");
            }
        }

        @Override // androidx.fragment.app.AbstractC4038v0.b
        /* renamed from: e */
        public void mo18276e(@NotNull C1502b backEvent, @NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
            AbstractC4038v0.d operation = this.animatorInfo.getOperation();
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().m18503f(this);
                return;
            }
            if (Build.VERSION.SDK_INT < 34 || !operation.getFragment().mTransitioning) {
                return;
            }
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + operation);
            }
            long jM18279a = d.f22150a.m18279a(animatorSet);
            long progress = (long) (backEvent.getProgress() * jM18279a);
            if (progress == 0) {
                progress = 1;
            }
            if (progress == jM18279a) {
                progress = jM18279a - 1;
            }
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Setting currentPlayTime to " + progress + " for Animator " + animatorSet + " on operation " + operation);
            }
            e.f22151a.m18281b(animatorSet, progress);
        }

        @Override // androidx.fragment.app.AbstractC4038v0.b
        /* renamed from: f */
        public void mo18277f(@NotNull ViewGroup container) throws Resources.NotFoundException {
            c cVar;
            Intrinsics.checkNotNullParameter(container, "container");
            if (this.animatorInfo.m18283b()) {
                return;
            }
            Context context = container.getContext();
            b bVar = this.animatorInfo;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C4029r.a aVarM18274c = bVar.m18274c(context);
            this.animator = aVarM18274c != null ? aVarM18274c.f22289b : null;
            AbstractC4038v0.d operation = this.animatorInfo.getOperation();
            Fragment fragment = operation.getFragment();
            boolean z14 = operation.getFinalState() == AbstractC4038v0.d.b.GONE;
            View view = fragment.mView;
            container.startViewTransition(view);
            AnimatorSet animatorSet = this.animator;
            if (animatorSet != null) {
                cVar = this;
                animatorSet.addListener(new a(container, view, z14, operation, cVar));
            } else {
                cVar = this;
            }
            AnimatorSet animatorSet2 = cVar.animator;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final b getAnimatorInfo() {
            return this.animatorInfo;
        }
    }

    /* compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/fragment/app/d$d;", "", "<init>", "()V", "Landroid/animation/AnimatorSet;", "animatorSet", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/animation/AnimatorSet;)J", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.fragment.app.d$d */
    public static final class d {

        /* renamed from: a */
        @NotNull
        public static final d f22150a = new d();

        /* renamed from: a */
        public final long m18279a(@NotNull AnimatorSet animatorSet) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            return animatorSet.getTotalDuration();
        }
    }

    /* compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/fragment/app/d$e;", "", "<init>", "()V", "Landroid/animation/AnimatorSet;", "animatorSet", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/animation/AnimatorSet;)V", "", "time", "b", "(Landroid/animation/AnimatorSet;J)V", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.fragment.app.d$e */
    public static final class e {

        /* renamed from: a */
        @NotNull
        public static final e f22151a = new e();

        /* renamed from: a */
        public final void m18280a(@NotNull AnimatorSet animatorSet) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            animatorSet.reverse();
        }

        /* renamed from: b */
        public final void m18281b(@NotNull AnimatorSet animatorSet, long time) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            animatorSet.setCurrentPlayTime(time);
        }
    }

    /* compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Landroidx/fragment/app/d$f;", "", "Landroidx/fragment/app/v0$d;", "operation", "<init>", "(Landroidx/fragment/app/v0$d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/fragment/app/v0$d;", "()Landroidx/fragment/app/v0$d;", "", "b", "()Z", "isVisibilityUnchanged", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.fragment.app.d$f */
    public static class f {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final AbstractC4038v0.d operation;

        public f(@NotNull AbstractC4038v0.d operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.operation = operation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AbstractC4038v0.d getOperation() {
            return this.operation;
        }

        /* renamed from: b */
        public final boolean m18283b() {
            View view = this.operation.getFragment().mView;
            AbstractC4038v0.d.b bVarM18519a = view != null ? AbstractC4038v0.d.b.INSTANCE.m18519a(view) : null;
            AbstractC4038v0.d.b finalState = this.operation.getFinalState();
            if (bVarM18519a == finalState) {
                return true;
            }
            AbstractC4038v0.d.b bVar = AbstractC4038v0.d.b.VISIBLE;
            return (bVarM18519a == bVar || finalState == bVar) ? false : true;
        }
    }

    /* compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001Bß\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e\u0012\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010\u001f\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0004\u0012\u00020\n0\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 J=\u0010%\u001a\u00020#2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&J/\u0010)\u001a\u00020#2\u0016\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020#2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b1\u0010,J\u0017\u00102\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b2\u0010,R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b/\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b+\u00106\u001a\u0004\b9\u00108R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\bG\u0010ER#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR'\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e8\u0006¢\u0006\f\n\u0004\bL\u0010C\u001a\u0004\bM\u0010ER'\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e8\u0006¢\u0006\f\n\u0004\bN\u0010C\u001a\u0004\bO\u0010ER#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00118\u0006¢\u0006\f\n\u0004\b)\u0010I\u001a\u0004\bP\u0010KR#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00118\u0006¢\u0006\f\n\u0004\b\u001f\u0010I\u001a\u0004\bQ\u0010KR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\b\u0019\u0010TR\u001d\u0010\\\u001a\u00020U8\u0006¢\u0006\u0012\n\u0004\bV\u0010W\u0012\u0004\bZ\u0010[\u001a\u0004\bX\u0010YR$\u0010a\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010?\u001a\u0004\b^\u0010A\"\u0004\b_\u0010`R\u0014\u0010c\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u0010TR\u0011\u0010e\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\bd\u0010T¨\u0006f"}, m122960d2 = {"Landroidx/fragment/app/d$g;", "Landroidx/fragment/app/v0$b;", "", "Landroidx/fragment/app/d$h;", "transitionInfos", "Landroidx/fragment/app/v0$d;", "firstOut", "lastIn", "Landroidx/fragment/app/p0;", "transitionImpl", "", "sharedElementTransition", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "sharedElementFirstOutViews", "sharedElementLastInViews", "Landroidx/collection/a;", "", "sharedElementNameMapping", "enteringNames", "exitingNames", "firstOutViews", "lastInViews", "", "isPop", "<init>", "(Ljava/util/List;Landroidx/fragment/app/v0$d;Landroidx/fragment/app/v0$d;Landroidx/fragment/app/p0;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;Landroidx/collection/a;Ljava/util/ArrayList;Ljava/util/ArrayList;Landroidx/collection/a;Landroidx/collection/a;Z)V", "Landroid/view/ViewGroup;", "container", "Lkotlin/Pair;", "o", "(Landroid/view/ViewGroup;Landroidx/fragment/app/v0$d;Landroidx/fragment/app/v0$d;)Lkotlin/Pair;", "enteringViews", "Lkotlin/Function0;", "", "executeTransition", "B", "(Ljava/util/ArrayList;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function0;)V", "transitioningViews", "view", "n", "(Ljava/util/ArrayList;Landroid/view/View;)V", PhoneLaunchActivity.TAG, "(Landroid/view/ViewGroup;)V", "Landroidx/activity/b;", "backEvent", "e", "(Landroidx/activity/b;Landroid/view/ViewGroup;)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "w", "()Ljava/util/List;", "Landroidx/fragment/app/v0$d;", "t", "()Landroidx/fragment/app/v0$d;", "u", "g", "Landroidx/fragment/app/p0;", Defaults.ABLY_VERSION_PARAM, "()Landroidx/fragment/app/p0;", "h", "Ljava/lang/Object;", "getSharedElementTransition", "()Ljava/lang/Object;", "i", "Ljava/util/ArrayList;", "getSharedElementFirstOutViews", "()Ljava/util/ArrayList;", "j", "getSharedElementLastInViews", "k", "Landroidx/collection/a;", "getSharedElementNameMapping", "()Landroidx/collection/a;", "l", "getEnteringNames", "m", "getExitingNames", "getFirstOutViews", "getLastInViews", "p", "Z", "()Z", "Li3/d;", "q", "Li3/d;", "getTransitionSignal", "()Li3/d;", "getTransitionSignal$annotations", "()V", "transitionSignal", "r", "s", "C", "(Ljava/lang/Object;)V", "controller", "b", "isSeekingSupported", "x", "transitioning", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.fragment.app.d$g */
    public static final class g extends AbstractC4038v0.b {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<h> transitionInfos;

        /* renamed from: e, reason: from kotlin metadata */
        public final AbstractC4038v0.d firstOut;

        /* renamed from: f, reason: from kotlin metadata */
        public final AbstractC4038v0.d lastIn;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final AbstractC4026p0 transitionImpl;

        /* renamed from: h, reason: from kotlin metadata */
        public final Object sharedElementTransition;

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final ArrayList<View> sharedElementFirstOutViews;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final ArrayList<View> sharedElementLastInViews;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final C1737a<String, String> sharedElementNameMapping;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final ArrayList<String> enteringNames;

        /* renamed from: m, reason: from kotlin metadata */
        @NotNull
        public final ArrayList<String> exitingNames;

        /* renamed from: n, reason: from kotlin metadata */
        @NotNull
        public final C1737a<String, View> firstOutViews;

        /* renamed from: o, reason: from kotlin metadata */
        @NotNull
        public final C1737a<String, View> lastInViews;

        /* renamed from: p, reason: from kotlin metadata */
        public final boolean isPop;

        /* renamed from: q, reason: from kotlin metadata */
        @NotNull
        public final C33546d transitionSignal;

        /* renamed from: r, reason: from kotlin metadata */
        public Object controller;

        /* compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.fragment.app.d$g$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: e */
            public final /* synthetic */ ViewGroup f22169e;

            /* renamed from: f */
            public final /* synthetic */ Object f22170f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ViewGroup viewGroup, Object obj) {
                super(0);
                this.f22169e = viewGroup;
                this.f22170f = obj;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                g.this.getTransitionImpl().mo18405e(this.f22169e, this.f22170f);
            }
        }

        /* compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.fragment.app.d$g$b */
        public static final class b extends Lambda implements Function0<Unit> {

            /* renamed from: e */
            public final /* synthetic */ ViewGroup f22172e;

            /* renamed from: f */
            public final /* synthetic */ Object f22173f;

            /* renamed from: g */
            public final /* synthetic */ Ref.ObjectRef<Function0<Unit>> f22174g;

            /* compiled from: DefaultSpecialEffectsController.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: androidx.fragment.app.d$g$b$a */
            public static final class a extends Lambda implements Function0<Unit> {

                /* renamed from: d */
                public final /* synthetic */ g f22175d;

                /* renamed from: e */
                public final /* synthetic */ ViewGroup f22176e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(g gVar, ViewGroup viewGroup) {
                    super(0);
                    this.f22175d = gVar;
                    this.f22176e = viewGroup;
                }

                /* renamed from: g */
                public static final void m18307g(g this$0, ViewGroup container) {
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(container, "$container");
                    Iterator<T> it = this$0.m18304w().iterator();
                    while (it.hasNext()) {
                        AbstractC4038v0.d operation = ((h) it.next()).getOperation();
                        View view = operation.getFragment().getView();
                        if (view != null) {
                            operation.getFinalState().m18518b(view, container);
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    if (FragmentManager.m18064R0(2)) {
                        Log.v("FragmentManager", "Animating to start");
                    }
                    AbstractC4026p0 transitionImpl = this.f22175d.getTransitionImpl();
                    Object controller = this.f22175d.getController();
                    Intrinsics.m123812g(controller);
                    final g gVar = this.f22175d;
                    final ViewGroup viewGroup = this.f22176e;
                    transitionImpl.m18422d(controller, new Runnable() { // from class: androidx.fragment.app.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            C4001d.g.b.a.m18307g(gVar, viewGroup);
                        }
                    });
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ViewGroup viewGroup, Object obj, Ref.ObjectRef<Function0<Unit>> objectRef) {
                super(0);
                this.f22172e = viewGroup;
                this.f22173f = obj;
                this.f22174g = objectRef;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [T, androidx.fragment.app.d$g$b$a] */
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                g gVar = g.this;
                gVar.m18297C(gVar.getTransitionImpl().m18423j(this.f22172e, this.f22173f));
                boolean z14 = g.this.getController() != null;
                Object obj = this.f22173f;
                ViewGroup viewGroup = this.f22172e;
                if (!z14) {
                    throw new IllegalStateException(("Unable to start transition " + obj + " for container " + viewGroup + '.').toString());
                }
                this.f22174g.f160328d = new a(g.this, viewGroup);
                if (FragmentManager.m18064R0(2)) {
                    Log.v("FragmentManager", "Started executing operations from " + g.this.getFirstOut() + " to " + g.this.getLastIn());
                }
            }
        }

        public g(@NotNull List<h> transitionInfos, AbstractC4038v0.d dVar, AbstractC4038v0.d dVar2, @NotNull AbstractC4026p0 transitionImpl, Object obj, @NotNull ArrayList<View> sharedElementFirstOutViews, @NotNull ArrayList<View> sharedElementLastInViews, @NotNull C1737a<String, String> sharedElementNameMapping, @NotNull ArrayList<String> enteringNames, @NotNull ArrayList<String> exitingNames, @NotNull C1737a<String, View> firstOutViews, @NotNull C1737a<String, View> lastInViews, boolean z14) {
            Intrinsics.checkNotNullParameter(transitionInfos, "transitionInfos");
            Intrinsics.checkNotNullParameter(transitionImpl, "transitionImpl");
            Intrinsics.checkNotNullParameter(sharedElementFirstOutViews, "sharedElementFirstOutViews");
            Intrinsics.checkNotNullParameter(sharedElementLastInViews, "sharedElementLastInViews");
            Intrinsics.checkNotNullParameter(sharedElementNameMapping, "sharedElementNameMapping");
            Intrinsics.checkNotNullParameter(enteringNames, "enteringNames");
            Intrinsics.checkNotNullParameter(exitingNames, "exitingNames");
            Intrinsics.checkNotNullParameter(firstOutViews, "firstOutViews");
            Intrinsics.checkNotNullParameter(lastInViews, "lastInViews");
            this.transitionInfos = transitionInfos;
            this.firstOut = dVar;
            this.lastIn = dVar2;
            this.transitionImpl = transitionImpl;
            this.sharedElementTransition = obj;
            this.sharedElementFirstOutViews = sharedElementFirstOutViews;
            this.sharedElementLastInViews = sharedElementLastInViews;
            this.sharedElementNameMapping = sharedElementNameMapping;
            this.enteringNames = enteringNames;
            this.exitingNames = exitingNames;
            this.firstOutViews = firstOutViews;
            this.lastInViews = lastInViews;
            this.isPop = z14;
            this.transitionSignal = new C33546d();
        }

        /* renamed from: A */
        public static final void m18284A(AbstractC4038v0.d operation, g this$0) {
            Intrinsics.checkNotNullParameter(operation, "$operation");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
            }
            operation.m18503f(this$0);
        }

        /* renamed from: p */
        public static final void m18291p(AbstractC4038v0.d dVar, AbstractC4038v0.d dVar2, g this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            C4022n0.m18393a(dVar.getFragment(), dVar2.getFragment(), this$0.isPop, this$0.lastInViews, false);
        }

        /* renamed from: q */
        public static final void m18292q(AbstractC4026p0 impl, View view, Rect lastInEpicenterRect) {
            Intrinsics.checkNotNullParameter(impl, "$impl");
            Intrinsics.checkNotNullParameter(lastInEpicenterRect, "$lastInEpicenterRect");
            impl.m18424k(view, lastInEpicenterRect);
        }

        /* renamed from: r */
        public static final void m18293r(ArrayList transitioningViews) {
            Intrinsics.checkNotNullParameter(transitioningViews, "$transitioningViews");
            C4022n0.m18396e(transitioningViews, 4);
        }

        /* renamed from: y */
        public static final void m18294y(AbstractC4038v0.d operation, g this$0) {
            Intrinsics.checkNotNullParameter(operation, "$operation");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
            }
            operation.m18503f(this$0);
        }

        /* renamed from: z */
        public static final void m18295z(Ref.ObjectRef seekCancelLambda) {
            Intrinsics.checkNotNullParameter(seekCancelLambda, "$seekCancelLambda");
            Function0 function0 = (Function0) seekCancelLambda.f160328d;
            if (function0 != null) {
                function0.invoke();
            }
        }

        /* renamed from: B */
        public final void m18296B(ArrayList<View> enteringViews, ViewGroup container, Function0<Unit> executeTransition) {
            C4022n0.m18396e(enteringViews, 4);
            ArrayList<String> arrayListM18425q = this.transitionImpl.m18425q(this.sharedElementLastInViews);
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
                Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
                Iterator<View> it = this.sharedElementFirstOutViews.iterator();
                while (it.hasNext()) {
                    View sharedElementFirstOutViews = it.next();
                    Intrinsics.checkNotNullExpressionValue(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                    View view = sharedElementFirstOutViews;
                    Log.v("FragmentManager", "View: " + view + " Name: " + C46023c1.m144969H(view));
                }
                Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
                Iterator<View> it4 = this.sharedElementLastInViews.iterator();
                while (it4.hasNext()) {
                    View sharedElementLastInViews = it4.next();
                    Intrinsics.checkNotNullExpressionValue(sharedElementLastInViews, "sharedElementLastInViews");
                    View view2 = sharedElementLastInViews;
                    Log.v("FragmentManager", "View: " + view2 + " Name: " + C46023c1.m144969H(view2));
                }
            }
            executeTransition.invoke();
            this.transitionImpl.m18428y(container, this.sharedElementFirstOutViews, this.sharedElementLastInViews, arrayListM18425q, this.sharedElementNameMapping);
            C4022n0.m18396e(enteringViews, 0);
            this.transitionImpl.mo18400A(this.sharedElementTransition, this.sharedElementFirstOutViews, this.sharedElementLastInViews);
        }

        /* renamed from: C */
        public final void m18297C(Object obj) {
            this.controller = obj;
        }

        @Override // androidx.fragment.app.AbstractC4038v0.b
        /* renamed from: b */
        public boolean getIsSeekingSupported() {
            if (!this.transitionImpl.mo18408m()) {
                return false;
            }
            List<h> list = this.transitionInfos;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (h hVar : list) {
                    if (Build.VERSION.SDK_INT < 34 || hVar.getTransition() == null || !this.transitionImpl.mo18409n(hVar.getTransition())) {
                        return false;
                    }
                }
            }
            Object obj = this.sharedElementTransition;
            return obj == null || this.transitionImpl.mo18409n(obj);
        }

        @Override // androidx.fragment.app.AbstractC4038v0.b
        /* renamed from: c */
        public void mo18269c(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.transitionSignal.m99649a();
        }

        @Override // androidx.fragment.app.AbstractC4038v0.b
        /* renamed from: d */
        public void mo18270d(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!container.isLaidOut()) {
                for (h hVar : this.transitionInfos) {
                    AbstractC4038v0.d operation = hVar.getOperation();
                    if (FragmentManager.m18064R0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Completing operation " + operation);
                    }
                    hVar.getOperation().m18503f(this);
                }
                return;
            }
            Object obj = this.controller;
            if (obj != null) {
                AbstractC4026p0 abstractC4026p0 = this.transitionImpl;
                Intrinsics.m123812g(obj);
                abstractC4026p0.m18421c(obj);
                if (FragmentManager.m18064R0(2)) {
                    Log.v("FragmentManager", "Ending execution of operations from " + this.firstOut + " to " + this.lastIn);
                    return;
                }
                return;
            }
            Pair<ArrayList<View>, Object> pairM18299o = m18299o(container, this.lastIn, this.firstOut);
            ArrayList<View> arrayListM122967a = pairM18299o.m122967a();
            Object objM122968b = pairM18299o.m122968b();
            List<h> list = this.transitionInfos;
            ArrayList<AbstractC4038v0.d> arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((h) it.next()).getOperation());
            }
            for (final AbstractC4038v0.d dVar : arrayList) {
                this.transitionImpl.mo18416w(dVar.getFragment(), objM122968b, this.transitionSignal, new Runnable() { // from class: androidx.fragment.app.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4001d.g.m18294y(dVar, this);
                    }
                });
            }
            m18296B(arrayListM122967a, container, new a(container, objM122968b));
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Completed executing operations from " + this.firstOut + " to " + this.lastIn);
            }
        }

        @Override // androidx.fragment.app.AbstractC4038v0.b
        /* renamed from: e */
        public void mo18276e(@NotNull C1502b backEvent, @NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
            Object obj = this.controller;
            if (obj != null) {
                this.transitionImpl.m18426t(obj, backEvent.getProgress());
            }
        }

        @Override // androidx.fragment.app.AbstractC4038v0.b
        /* renamed from: f */
        public void mo18277f(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!container.isLaidOut()) {
                Iterator<T> it = this.transitionInfos.iterator();
                while (it.hasNext()) {
                    AbstractC4038v0.d operation = ((h) it.next()).getOperation();
                    if (FragmentManager.m18064R0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Skipping onStart for operation " + operation);
                    }
                }
                return;
            }
            if (m18305x() && this.sharedElementTransition != null && !getIsSeekingSupported()) {
                Log.i("FragmentManager", "Ignoring shared elements transition " + this.sharedElementTransition + " between " + this.firstOut + " and " + this.lastIn + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
            }
            if (getIsSeekingSupported() && m18305x()) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Pair<ArrayList<View>, Object> pairM18299o = m18299o(container, this.lastIn, this.firstOut);
                ArrayList<View> arrayListM122967a = pairM18299o.m122967a();
                Object objM122968b = pairM18299o.m122968b();
                List<h> list = this.transitionInfos;
                ArrayList<AbstractC4038v0.d> arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    arrayList.add(((h) it4.next()).getOperation());
                }
                for (final AbstractC4038v0.d dVar : arrayList) {
                    this.transitionImpl.m18427x(dVar.getFragment(), objM122968b, this.transitionSignal, new Runnable() { // from class: androidx.fragment.app.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            C4001d.g.m18295z(objectRef);
                        }
                    }, new Runnable() { // from class: androidx.fragment.app.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            C4001d.g.m18284A(dVar, this);
                        }
                    });
                }
                m18296B(arrayListM122967a, container, new b(container, objM122968b, objectRef));
            }
        }

        /* renamed from: n */
        public final void m18298n(ArrayList<View> transitioningViews, View view) {
            if (!(view instanceof ViewGroup)) {
                if (transitioningViews.contains(view)) {
                    return;
                }
                transitioningViews.add(view);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (C46043h1.m145287b(viewGroup)) {
                if (transitioningViews.contains(view)) {
                    return;
                }
                transitioningViews.add(view);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View child = viewGroup.getChildAt(i14);
                if (child.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(child, "child");
                    m18298n(transitioningViews, child);
                }
            }
        }

        /* renamed from: o */
        public final Pair<ArrayList<View>, Object> m18299o(ViewGroup container, AbstractC4038v0.d lastIn, final AbstractC4038v0.d firstOut) {
            final AbstractC4038v0.d dVar = lastIn;
            View view = new View(container.getContext());
            final Rect rect = new Rect();
            Iterator<h> it = this.transitionInfos.iterator();
            boolean z14 = false;
            View view2 = null;
            while (it.hasNext()) {
                if (it.next().m18312g() && firstOut != null && dVar != null && !this.sharedElementNameMapping.isEmpty() && this.sharedElementTransition != null) {
                    C4022n0.m18393a(dVar.getFragment(), firstOut.getFragment(), this.isPop, this.firstOutViews, true);
                    ViewTreeObserverOnPreDrawListenerC46062m0.m145328a(container, new Runnable() { // from class: androidx.fragment.app.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            C4001d.g.m18291p(dVar, firstOut, this);
                        }
                    });
                    this.sharedElementFirstOutViews.addAll(this.firstOutViews.values());
                    if (!this.exitingNames.isEmpty()) {
                        String str = this.exitingNames.get(0);
                        Intrinsics.checkNotNullExpressionValue(str, "exitingNames[0]");
                        view2 = this.firstOutViews.get(str);
                        this.transitionImpl.mo18415v(this.sharedElementTransition, view2);
                    }
                    this.sharedElementLastInViews.addAll(this.lastInViews.values());
                    if (!this.enteringNames.isEmpty()) {
                        String str2 = this.enteringNames.get(0);
                        Intrinsics.checkNotNullExpressionValue(str2, "enteringNames[0]");
                        final View view3 = this.lastInViews.get(str2);
                        if (view3 != null) {
                            final AbstractC4026p0 abstractC4026p0 = this.transitionImpl;
                            ViewTreeObserverOnPreDrawListenerC46062m0.m145328a(container, new Runnable() { // from class: androidx.fragment.app.i
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C4001d.g.m18292q(abstractC4026p0, view3, rect);
                                }
                            });
                            z14 = true;
                        }
                    }
                    this.transitionImpl.mo18417z(this.sharedElementTransition, view, this.sharedElementFirstOutViews);
                    AbstractC4026p0 abstractC4026p02 = this.transitionImpl;
                    Object obj = this.sharedElementTransition;
                    abstractC4026p02.mo18413s(obj, null, null, null, null, obj, this.sharedElementLastInViews);
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator<h> it4 = this.transitionInfos.iterator();
            Object objMo18411p = null;
            Object objMo18411p2 = null;
            while (it4.hasNext()) {
                h next = it4.next();
                AbstractC4038v0.d operation = next.getOperation();
                boolean z15 = z14;
                Object objMo18407h = this.transitionImpl.mo18407h(next.getTransition());
                if (objMo18407h != null) {
                    final ArrayList<View> arrayList2 = new ArrayList<>();
                    Iterator<h> it5 = it4;
                    View view4 = operation.getFragment().mView;
                    Intrinsics.checkNotNullExpressionValue(view4, "operation.fragment.mView");
                    m18298n(arrayList2, view4);
                    if (this.sharedElementTransition != null && (operation == firstOut || operation == dVar)) {
                        if (operation == firstOut) {
                            arrayList2.removeAll(CollectionsKt.m123362v1(this.sharedElementFirstOutViews));
                        } else {
                            arrayList2.removeAll(CollectionsKt.m123362v1(this.sharedElementLastInViews));
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        this.transitionImpl.mo18403a(objMo18407h, view);
                    } else {
                        this.transitionImpl.mo18404b(objMo18407h, arrayList2);
                        this.transitionImpl.mo18413s(objMo18407h, objMo18407h, arrayList2, null, null, null, null);
                        if (operation.getFinalState() == AbstractC4038v0.d.b.GONE) {
                            operation.m18514r(false);
                            ArrayList<View> arrayList3 = new ArrayList<>(arrayList2);
                            arrayList3.remove(operation.getFragment().mView);
                            this.transitionImpl.mo18412r(objMo18407h, operation.getFragment().mView, arrayList3);
                            ViewTreeObserverOnPreDrawListenerC46062m0.m145328a(container, new Runnable() { // from class: androidx.fragment.app.j
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C4001d.g.m18293r(arrayList2);
                                }
                            });
                        }
                    }
                    if (operation.getFinalState() == AbstractC4038v0.d.b.VISIBLE) {
                        arrayList.addAll(arrayList2);
                        if (z15) {
                            this.transitionImpl.mo18414u(objMo18407h, rect);
                        }
                        if (FragmentManager.m18064R0(2)) {
                            Log.v("FragmentManager", "Entering Transition: " + objMo18407h);
                            Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                            Iterator<View> it6 = arrayList2.iterator();
                            while (it6.hasNext()) {
                                View transitioningViews = it6.next();
                                Intrinsics.checkNotNullExpressionValue(transitioningViews, "transitioningViews");
                                Log.v("FragmentManager", "View: " + transitioningViews);
                            }
                        }
                    } else {
                        this.transitionImpl.mo18415v(objMo18407h, view2);
                        if (FragmentManager.m18064R0(2)) {
                            Log.v("FragmentManager", "Exiting Transition: " + objMo18407h);
                            Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                            Iterator<View> it7 = arrayList2.iterator();
                            while (it7.hasNext()) {
                                View transitioningViews2 = it7.next();
                                Intrinsics.checkNotNullExpressionValue(transitioningViews2, "transitioningViews");
                                Log.v("FragmentManager", "View: " + transitioningViews2);
                            }
                        }
                    }
                    if (next.getIsOverlapAllowed()) {
                        objMo18411p = this.transitionImpl.mo18411p(objMo18411p, objMo18407h, null);
                    } else {
                        objMo18411p2 = this.transitionImpl.mo18411p(objMo18411p2, objMo18407h, null);
                    }
                    dVar = lastIn;
                    z14 = z15;
                    it4 = it5;
                } else {
                    dVar = lastIn;
                    z14 = z15;
                }
            }
            Object objMo18410o = this.transitionImpl.mo18410o(objMo18411p, objMo18411p2, this.sharedElementTransition);
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Final merged transition: " + objMo18410o);
            }
            return new Pair<>(arrayList, objMo18410o);
        }

        /* renamed from: s, reason: from getter */
        public final Object getController() {
            return this.controller;
        }

        /* renamed from: t, reason: from getter */
        public final AbstractC4038v0.d getFirstOut() {
            return this.firstOut;
        }

        /* renamed from: u, reason: from getter */
        public final AbstractC4038v0.d getLastIn() {
            return this.lastIn;
        }

        @NotNull
        /* renamed from: v, reason: from getter */
        public final AbstractC4026p0 getTransitionImpl() {
            return this.transitionImpl;
        }

        @NotNull
        /* renamed from: w */
        public final List<h> m18304w() {
            return this.transitionInfos;
        }

        /* renamed from: x */
        public final boolean m18305x() {
            List<h> list = this.transitionInfos;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((h) it.next()).getOperation().getFragment().mTransitioning) {
                    return false;
                }
            }
            return true;
        }
    }

    /* compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\nR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Landroidx/fragment/app/d$h;", "Landroidx/fragment/app/d$f;", "Landroidx/fragment/app/v0$d;", "operation", "", "isPop", "providesSharedElementTransition", "<init>", "(Landroidx/fragment/app/v0$d;ZZ)V", "g", "()Z", "", "transition", "Landroidx/fragment/app/p0;", "d", "(Ljava/lang/Object;)Landroidx/fragment/app/p0;", "b", "Ljava/lang/Object;", PhoneLaunchActivity.TAG, "()Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "h", "isOverlapAllowed", "e", "sharedElementTransition", "()Landroidx/fragment/app/p0;", "handlingImpl", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.fragment.app.d$h */
    public static final class h extends f {

        /* renamed from: b, reason: from kotlin metadata */
        public final Object transition;

        /* renamed from: c, reason: from kotlin metadata */
        public final boolean isOverlapAllowed;

        /* renamed from: d, reason: from kotlin metadata */
        public final Object sharedElementTransition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(@NotNull AbstractC4038v0.d operation, boolean z14, boolean z15) {
            Object returnTransition;
            super(operation);
            Intrinsics.checkNotNullParameter(operation, "operation");
            AbstractC4038v0.d.b finalState = operation.getFinalState();
            AbstractC4038v0.d.b bVar = AbstractC4038v0.d.b.VISIBLE;
            if (finalState == bVar) {
                Fragment fragment = operation.getFragment();
                returnTransition = z14 ? fragment.getReenterTransition() : fragment.getEnterTransition();
            } else {
                Fragment fragment2 = operation.getFragment();
                returnTransition = z14 ? fragment2.getReturnTransition() : fragment2.getExitTransition();
            }
            this.transition = returnTransition;
            this.isOverlapAllowed = operation.getFinalState() == bVar ? z14 ? operation.getFragment().getAllowReturnTransitionOverlap() : operation.getFragment().getAllowEnterTransitionOverlap() : true;
            this.sharedElementTransition = z15 ? z14 ? operation.getFragment().getSharedElementReturnTransition() : operation.getFragment().getSharedElementEnterTransition() : null;
        }

        /* renamed from: c */
        public final AbstractC4026p0 m18308c() {
            AbstractC4026p0 abstractC4026p0M18309d = m18309d(this.transition);
            AbstractC4026p0 abstractC4026p0M18309d2 = m18309d(this.sharedElementTransition);
            if (abstractC4026p0M18309d == null || abstractC4026p0M18309d2 == null || abstractC4026p0M18309d == abstractC4026p0M18309d2) {
                return abstractC4026p0M18309d == null ? abstractC4026p0M18309d2 : abstractC4026p0M18309d;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + getOperation().getFragment() + " returned Transition " + this.transition + " which uses a different Transition  type than its shared element transition " + this.sharedElementTransition).toString());
        }

        /* renamed from: d */
        public final AbstractC4026p0 m18309d(Object transition) {
            if (transition == null) {
                return null;
            }
            AbstractC4026p0 abstractC4026p0 = C4022n0.PLATFORM_IMPL;
            if (abstractC4026p0 != null && abstractC4026p0.mo18406g(transition)) {
                return abstractC4026p0;
            }
            AbstractC4026p0 abstractC4026p02 = C4022n0.SUPPORT_IMPL;
            if (abstractC4026p02 != null && abstractC4026p02.mo18406g(transition)) {
                return abstractC4026p02;
            }
            throw new IllegalArgumentException("Transition " + transition + " for fragment " + getOperation().getFragment() + " is not a valid framework Transition or AndroidX Transition");
        }

        /* renamed from: e, reason: from getter */
        public final Object getSharedElementTransition() {
            return this.sharedElementTransition;
        }

        /* renamed from: f, reason: from getter */
        public final Object getTransition() {
            return this.transition;
        }

        /* renamed from: g */
        public final boolean m18312g() {
            return this.sharedElementTransition != null;
        }

        /* renamed from: h, reason: from getter */
        public final boolean getIsOverlapAllowed() {
            return this.isOverlapAllowed;
        }
    }

    /* compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010'\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\"\u0010\u0004\u001a\u001e\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00030\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "", "kotlin.jvm.PlatformType", "Landroid/view/View;", "entry", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map$Entry;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.fragment.app.d$i */
    public static final class i extends Lambda implements Function1<Map.Entry<String, View>, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ Collection<String> f22180d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Collection<String> collection) {
            super(1);
            this.f22180d = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull Map.Entry<String, View> entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return Boolean.valueOf(CollectionsKt.m123339k0(this.f22180d, C46023c1.m144969H(entry.getValue())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4001d(@NotNull ViewGroup container) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
    }

    /* renamed from: E */
    public static final void m18262E(C4001d this$0, AbstractC4038v0.d operation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        this$0.m18474c(operation);
    }

    @SuppressLint({"NewApi", "PrereleaseSdkCoreDependency"})
    /* renamed from: D */
    public final void m18263D(List<b> animationInfos) throws Resources.NotFoundException {
        ArrayList<b> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = animationInfos.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList2, ((b) it.next()).getOperation().m18504g());
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        boolean z14 = false;
        for (b bVar : animationInfos) {
            Context context = getContainer().getContext();
            AbstractC4038v0.d operation = bVar.getOperation();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C4029r.a aVarM18274c = bVar.m18274c(context);
            if (aVarM18274c != null) {
                if (aVarM18274c.f22289b == null) {
                    arrayList.add(bVar);
                } else {
                    Fragment fragment = operation.getFragment();
                    if (operation.m18504g().isEmpty()) {
                        if (operation.getFinalState() == AbstractC4038v0.d.b.GONE) {
                            operation.m18514r(false);
                        }
                        operation.m18500b(new c(bVar));
                        z14 = true;
                    } else if (FragmentManager.m18064R0(2)) {
                        Log.v("FragmentManager", "Ignoring Animator set on " + fragment + " as this Fragment was involved in a Transition.");
                    }
                }
            }
        }
        for (b bVar2 : arrayList) {
            AbstractC4038v0.d operation2 = bVar2.getOperation();
            Fragment fragment2 = operation2.getFragment();
            if (zIsEmpty) {
                if (!z14) {
                    operation2.m18500b(new a(bVar2));
                } else if (FragmentManager.m18064R0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Animators.");
                }
            } else if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Transitions.");
            }
        }
    }

    /* renamed from: F */
    public final void m18264F(List<h> transitionInfos, boolean isPop, AbstractC4038v0.d firstOut, AbstractC4038v0.d lastIn) {
        ArrayList arrayList;
        AbstractC4026p0 abstractC4026p0;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Iterator it;
        Object obj;
        int i14;
        String strM18394b;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : transitionInfos) {
            if (!((h) obj2).m18283b()) {
                arrayList4.add(obj2);
            }
        }
        ArrayList<h> arrayList5 = new ArrayList();
        for (Object obj3 : arrayList4) {
            if (((h) obj3).m18308c() != null) {
                arrayList5.add(obj3);
            }
        }
        Object obj4 = null;
        AbstractC4026p0 abstractC4026p02 = null;
        for (h hVar : arrayList5) {
            AbstractC4026p0 abstractC4026p0M18308c = hVar.m18308c();
            if (abstractC4026p02 != null && abstractC4026p0M18308c != abstractC4026p02) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + hVar.getOperation().getFragment() + " returned Transition " + hVar.getTransition() + " which uses a different Transition type than other Fragments.").toString());
            }
            abstractC4026p02 = abstractC4026p0M18308c;
        }
        if (abstractC4026p02 == null) {
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        C1737a c1737a = new C1737a();
        ArrayList<String> arrayList8 = new ArrayList<>();
        ArrayList<String> arrayList9 = new ArrayList<>();
        C1737a<String, View> c1737a2 = new C1737a<>();
        C1737a<String, View> c1737a3 = new C1737a<>();
        Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            h hVar2 = (h) it4.next();
            if (!hVar2.m18312g() || firstOut == null || lastIn == null) {
                arrayList = arrayList5;
                abstractC4026p0 = abstractC4026p02;
                arrayList2 = arrayList6;
                arrayList3 = arrayList7;
                it = it4;
            } else {
                Object objMo18401B = abstractC4026p02.mo18401B(abstractC4026p02.mo18407h(hVar2.getSharedElementTransition()));
                arrayList9 = lastIn.getFragment().getSharedElementSourceNames();
                Intrinsics.checkNotNullExpressionValue(arrayList9, "lastIn.fragment.sharedElementSourceNames");
                ArrayList<String> sharedElementSourceNames = firstOut.getFragment().getSharedElementSourceNames();
                Intrinsics.checkNotNullExpressionValue(sharedElementSourceNames, "firstOut.fragment.sharedElementSourceNames");
                ArrayList<String> sharedElementTargetNames = firstOut.getFragment().getSharedElementTargetNames();
                Intrinsics.checkNotNullExpressionValue(sharedElementTargetNames, "firstOut.fragment.sharedElementTargetNames");
                int size = sharedElementTargetNames.size();
                arrayList = arrayList5;
                abstractC4026p0 = abstractC4026p02;
                int i15 = 0;
                while (i15 < size) {
                    ArrayList arrayList10 = arrayList6;
                    int iIndexOf = arrayList9.indexOf(sharedElementTargetNames.get(i15));
                    if (iIndexOf != -1) {
                        arrayList9.set(iIndexOf, sharedElementSourceNames.get(i15));
                    }
                    i15++;
                    arrayList6 = arrayList10;
                }
                arrayList2 = arrayList6;
                arrayList8 = lastIn.getFragment().getSharedElementTargetNames();
                Intrinsics.checkNotNullExpressionValue(arrayList8, "lastIn.fragment.sharedElementTargetNames");
                Pair pairM122991a = !isPop ? TuplesKt.m122991a(firstOut.getFragment().getExitTransitionCallback(), lastIn.getFragment().getEnterTransitionCallback()) : TuplesKt.m122991a(firstOut.getFragment().getEnterTransitionCallback(), lastIn.getFragment().getExitTransitionCallback());
                AbstractC3754x abstractC3754x = (AbstractC3754x) pairM122991a.m122967a();
                AbstractC3754x abstractC3754x2 = (AbstractC3754x) pairM122991a.m122968b();
                int size2 = arrayList9.size();
                int i16 = 0;
                while (true) {
                    arrayList3 = arrayList7;
                    if (i16 >= size2) {
                        break;
                    }
                    Iterator it5 = it4;
                    String str = arrayList9.get(i16);
                    Intrinsics.checkNotNullExpressionValue(str, "exitingNames[i]");
                    String str2 = arrayList8.get(i16);
                    Intrinsics.checkNotNullExpressionValue(str2, "enteringNames[i]");
                    c1737a.put(str, str2);
                    i16++;
                    arrayList7 = arrayList3;
                    it4 = it5;
                }
                it = it4;
                int i17 = 2;
                if (FragmentManager.m18064R0(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    Iterator<String> it6 = arrayList8.iterator();
                    while (true) {
                        i14 = i17;
                        if (!it6.hasNext()) {
                            break;
                        }
                        Iterator<String> it7 = it6;
                        Log.v("FragmentManager", "Name: " + it6.next());
                        objMo18401B = objMo18401B;
                        i17 = i14;
                        it6 = it7;
                    }
                    obj = objMo18401B;
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    for (Iterator<String> it8 = arrayList9.iterator(); it8.hasNext(); it8 = it8) {
                        Log.v("FragmentManager", "Name: " + it8.next());
                    }
                } else {
                    obj = objMo18401B;
                    i14 = 2;
                }
                View view = firstOut.getFragment().mView;
                Intrinsics.checkNotNullExpressionValue(view, "firstOut.fragment.mView");
                m18265G(c1737a2, view);
                c1737a2.retainAll(arrayList9);
                if (abstractC3754x != null) {
                    if (FragmentManager.m18064R0(i14)) {
                        Log.v("FragmentManager", "Executing exit callback for operation " + firstOut);
                    }
                    abstractC3754x.m16479d(arrayList9, c1737a2);
                    int size3 = arrayList9.size() - 1;
                    if (size3 >= 0) {
                        while (true) {
                            int i18 = size3 - 1;
                            String str3 = arrayList9.get(size3);
                            Intrinsics.checkNotNullExpressionValue(str3, "exitingNames[i]");
                            String str4 = str3;
                            View view2 = c1737a2.get(str4);
                            if (view2 == null) {
                                c1737a.remove(str4);
                            } else if (!Intrinsics.m123810e(str4, C46023c1.m144969H(view2))) {
                                c1737a.put(C46023c1.m144969H(view2), (String) c1737a.remove(str4));
                            }
                            if (i18 < 0) {
                                break;
                            } else {
                                size3 = i18;
                            }
                        }
                    }
                } else {
                    c1737a.retainAll(c1737a2.keySet());
                }
                View view3 = lastIn.getFragment().mView;
                Intrinsics.checkNotNullExpressionValue(view3, "lastIn.fragment.mView");
                m18265G(c1737a3, view3);
                c1737a3.retainAll(arrayList8);
                c1737a3.retainAll(c1737a.values());
                if (abstractC3754x2 != null) {
                    if (FragmentManager.m18064R0(i14)) {
                        Log.v("FragmentManager", "Executing enter callback for operation " + lastIn);
                    }
                    abstractC3754x2.m16479d(arrayList8, c1737a3);
                    int size4 = arrayList8.size() - 1;
                    if (size4 >= 0) {
                        while (true) {
                            int i19 = size4 - 1;
                            String str5 = arrayList8.get(size4);
                            Intrinsics.checkNotNullExpressionValue(str5, "enteringNames[i]");
                            String str6 = str5;
                            View view4 = c1737a3.get(str6);
                            if (view4 == null) {
                                String strM18394b2 = C4022n0.m18394b(c1737a, str6);
                                if (strM18394b2 != null) {
                                    c1737a.remove(strM18394b2);
                                }
                            } else if (!Intrinsics.m123810e(str6, C46023c1.m144969H(view4)) && (strM18394b = C4022n0.m18394b(c1737a, str6)) != null) {
                                c1737a.put(strM18394b, C46023c1.m144969H(view4));
                            }
                            if (i19 < 0) {
                                break;
                            } else {
                                size4 = i19;
                            }
                        }
                    }
                } else {
                    C4022n0.m18395d(c1737a, c1737a3);
                }
                Collection<String> collectionKeySet = c1737a.keySet();
                Intrinsics.checkNotNullExpressionValue(collectionKeySet, "sharedElementNameMapping.keys");
                m18266H(c1737a2, collectionKeySet);
                Collection<String> collectionValues = c1737a.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "sharedElementNameMapping.values");
                m18266H(c1737a3, collectionValues);
                if (c1737a.isEmpty()) {
                    Log.i("FragmentManager", "Ignoring shared elements transition " + obj + " between " + firstOut + " and " + lastIn + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList5 = arrayList;
                    abstractC4026p02 = abstractC4026p0;
                    arrayList6 = arrayList2;
                    arrayList7 = arrayList3;
                    it4 = it;
                    obj4 = null;
                } else {
                    obj4 = obj;
                }
            }
            arrayList5 = arrayList;
            abstractC4026p02 = abstractC4026p0;
            arrayList6 = arrayList2;
            arrayList7 = arrayList3;
            it4 = it;
        }
        ArrayList arrayList11 = arrayList5;
        AbstractC4026p0 abstractC4026p03 = abstractC4026p02;
        ArrayList arrayList12 = arrayList6;
        ArrayList arrayList13 = arrayList7;
        if (obj4 == null) {
            if (arrayList11.isEmpty()) {
                return;
            }
            Iterator it9 = arrayList11.iterator();
            while (it9.hasNext()) {
                if (((h) it9.next()).getTransition() == null) {
                }
            }
            return;
        }
        g gVar = new g(arrayList11, firstOut, lastIn, abstractC4026p03, obj4, arrayList12, arrayList13, c1737a, arrayList8, arrayList9, c1737a2, c1737a3, isPop);
        Iterator it10 = arrayList11.iterator();
        while (it10.hasNext()) {
            ((h) it10.next()).getOperation().m18500b(gVar);
        }
    }

    /* renamed from: G */
    public final void m18265G(Map<String, View> namedViews, View view) {
        String strM144969H = C46023c1.m144969H(view);
        if (strM144969H != null) {
            namedViews.put(strM144969H, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View child = viewGroup.getChildAt(i14);
                if (child.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(child, "child");
                    m18265G(namedViews, child);
                }
            }
        }
    }

    /* renamed from: H */
    public final void m18266H(C1737a<String, View> c1737a, Collection<String> collection) {
        Set<Map.Entry<String, View>> entries = c1737a.entrySet();
        Intrinsics.checkNotNullExpressionValue(entries, "entries");
        C41068k.m123556Q(entries, new i(collection));
    }

    /* renamed from: I */
    public final void m18267I(List<? extends AbstractC4038v0.d> operations) {
        Fragment fragment = ((AbstractC4038v0.d) CollectionsKt.m123304G0(operations)).getFragment();
        for (AbstractC4038v0.d dVar : operations) {
            dVar.getFragment().mAnimationInfo.f21997c = fragment.mAnimationInfo.f21997c;
            dVar.getFragment().mAnimationInfo.f21998d = fragment.mAnimationInfo.f21998d;
            dVar.getFragment().mAnimationInfo.f21999e = fragment.mAnimationInfo.f21999e;
            dVar.getFragment().mAnimationInfo.f22000f = fragment.mAnimationInfo.f22000f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00bc  */
    @Override // androidx.fragment.app.AbstractC4038v0
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo18268d(@org.jetbrains.annotations.NotNull java.util.List<? extends androidx.fragment.app.AbstractC4038v0.d> r9, boolean r10) throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            java.lang.String r0 = "operations"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = r9
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            r2 = 0
            java.lang.String r3 = "operation.fragment.mView"
            if (r1 == 0) goto L36
            java.lang.Object r1 = r0.next()
            r4 = r1
            androidx.fragment.app.v0$d r4 = (androidx.fragment.app.AbstractC4038v0.d) r4
            androidx.fragment.app.v0$d$b$a r5 = androidx.fragment.app.AbstractC4038v0.d.b.INSTANCE
            androidx.fragment.app.Fragment r6 = r4.getFragment()
            android.view.View r6 = r6.mView
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r3)
            androidx.fragment.app.v0$d$b r5 = r5.m18519a(r6)
            androidx.fragment.app.v0$d$b r6 = androidx.fragment.app.AbstractC4038v0.d.b.VISIBLE
            if (r5 != r6) goto Lc
            androidx.fragment.app.v0$d$b r4 = r4.getFinalState()
            if (r4 == r6) goto Lc
            goto L37
        L36:
            r1 = r2
        L37:
            androidx.fragment.app.v0$d r1 = (androidx.fragment.app.AbstractC4038v0.d) r1
            int r0 = r9.size()
            java.util.ListIterator r0 = r9.listIterator(r0)
        L41:
            boolean r4 = r0.hasPrevious()
            if (r4 == 0) goto L68
            java.lang.Object r4 = r0.previous()
            r5 = r4
            androidx.fragment.app.v0$d r5 = (androidx.fragment.app.AbstractC4038v0.d) r5
            androidx.fragment.app.v0$d$b$a r6 = androidx.fragment.app.AbstractC4038v0.d.b.INSTANCE
            androidx.fragment.app.Fragment r7 = r5.getFragment()
            android.view.View r7 = r7.mView
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r3)
            androidx.fragment.app.v0$d$b r6 = r6.m18519a(r7)
            androidx.fragment.app.v0$d$b r7 = androidx.fragment.app.AbstractC4038v0.d.b.VISIBLE
            if (r6 == r7) goto L41
            androidx.fragment.app.v0$d$b r5 = r5.getFinalState()
            if (r5 != r7) goto L41
            r2 = r4
        L68:
            androidx.fragment.app.v0$d r2 = (androidx.fragment.app.AbstractC4038v0.d) r2
            r0 = 2
            boolean r0 = androidx.fragment.app.FragmentManager.m18064R0(r0)
            if (r0 == 0) goto L8f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "Executing operations from "
            r0.append(r3)
            r0.append(r1)
            java.lang.String r3 = " to "
            r0.append(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "FragmentManager"
            android.util.Log.v(r3, r0)
        L8f:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r8.m18267I(r9)
            java.util.Iterator r9 = r9.iterator()
        La0:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto Ld0
            java.lang.Object r4 = r9.next()
            androidx.fragment.app.v0$d r4 = (androidx.fragment.app.AbstractC4038v0.d) r4
            androidx.fragment.app.d$b r5 = new androidx.fragment.app.d$b
            r5.<init>(r4, r10)
            r0.add(r5)
            androidx.fragment.app.d$h r5 = new androidx.fragment.app.d$h
            r6 = 0
            r7 = 1
            if (r10 == 0) goto Lbe
            if (r4 != r1) goto Lc1
        Lbc:
            r6 = r7
            goto Lc1
        Lbe:
            if (r4 != r2) goto Lc1
            goto Lbc
        Lc1:
            r5.<init>(r4, r10, r6)
            r3.add(r5)
            androidx.fragment.app.b r5 = new androidx.fragment.app.b
            r5.<init>()
            r4.m18499a(r5)
            goto La0
        Ld0:
            r8.m18264F(r3, r10, r1, r2)
            r8.m18263D(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C4001d.mo18268d(java.util.List, boolean):void");
    }
}
