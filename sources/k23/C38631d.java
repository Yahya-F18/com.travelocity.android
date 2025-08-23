package k23;

import android.view.animation.Animation;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProgressBarAnimator.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJG\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lk23/d;", "", "<init>", "()V", "Lcom/expedia/android/design/component/UDSLoader;", "progressBar", "", "b", "(Lcom/expedia/android/design/component/UDSLoader;)V", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "", "toProgress", "", "resultsReceived", "fromProgress", "Lkotlin/Function0;", "onLoadingFinished", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/expedia/android/design/component/UDSLoader;JFZLjava/lang/Float;Lkotlin/jvm/functions/Function0;)V", "Lk23/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lk23/b;", "anim", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k23.d */
/* loaded from: classes3.dex */
public final class C38631d {

    /* renamed from: c */
    public static final int f149411c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public C38629b anim;

    /* compiled from: ProgressBarAnimator.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"k23/d$b", "Lk23/a;", "Landroid/view/animation/Animation;", DialogElement.JSON_PROPERTY_ANIMATION, "", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k23.d$b */
    public static final class b extends AnimationAnimationListenerC38628a {

        /* renamed from: a */
        public final /* synthetic */ UDSLoader f149413a;

        /* renamed from: b */
        public final /* synthetic */ Function0<Unit> f149414b;

        public b(UDSLoader uDSLoader, Function0<Unit> function0) {
            this.f149413a = uDSLoader;
            this.f149414b = function0;
        }

        @Override // k23.AnimationAnimationListenerC38628a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            super.onAnimationEnd(animation);
            this.f149413a.setVisibility(4);
            this.f149414b.invoke();
        }
    }

    /* renamed from: e */
    public static final Unit m115511e() {
        return Unit.f159932a;
    }

    /* renamed from: b */
    public final void m115512b(@NotNull UDSLoader progressBar) {
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        C38629b c38629b = this.anim;
        if (c38629b != null) {
            c38629b.cancel();
        }
        progressBar.setVisibility(8);
    }

    /* renamed from: c */
    public final void m115513c(@NotNull UDSLoader progressBar, long duration, float toProgress, boolean resultsReceived, Float fromProgress, @NotNull Function0<Unit> onLoadingFinished) {
        C38629b c38629b;
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        Intrinsics.checkNotNullParameter(onLoadingFinished, "onLoadingFinished");
        float fFloatValue = fromProgress != null ? fromProgress.floatValue() : progressBar.getProgress();
        progressBar.setMax(600);
        C38629b c38629b2 = this.anim;
        if (c38629b2 != null) {
            c38629b2.reset();
        }
        C38629b c38629b3 = new C38629b(progressBar, fFloatValue, toProgress);
        this.anim = c38629b3;
        c38629b3.setDuration(duration);
        progressBar.startAnimation(this.anim);
        if (!resultsReceived || (c38629b = this.anim) == null) {
            return;
        }
        c38629b.setAnimationListener(new b(progressBar, onLoadingFinished));
    }
}
