package com.expedia.bookings.itin.utils;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.C3733c;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.itin.utils.navigation.AnimationDirection;
import com.expedia.bookings.itin.utils.navigation.Intentable;
import com.expedia.bookings.itin.utils.navigation.ItinActivityLauncher;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierGsonParserInterface;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinActivityLauncherImpl.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/ItinActivityLauncherImpl;", "Lcom/expedia/bookings/itin/utils/navigation/ItinActivityLauncher;", "context", "Landroid/content/Context;", "itinIdentifierGsonParser", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierGsonParserInterface;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierGsonParserInterface;)V", "launchActivity", "", "intentable", "Lcom/expedia/bookings/itin/utils/navigation/Intentable;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "animationDirection", "Lcom/expedia/bookings/itin/utils/navigation/AnimationDirection;", "slideRightAnimation", "Landroid/os/Bundle;", "getSlideRightAnimation", "()Landroid/os/Bundle;", "slideUpAnimation", "getSlideUpAnimation", "createTripListIntent", "Landroid/content/Intent;", "getAnimationDirection", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinActivityLauncherImpl implements ItinActivityLauncher {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final ItinIdentifierGsonParserInterface itinIdentifierGsonParser;
    private final Bundle slideRightAnimation;
    private final Bundle slideUpAnimation;

    /* compiled from: ItinActivityLauncherImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnimationDirection.values().length];
            try {
                iArr[AnimationDirection.SLIDE_RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimationDirection.SLIDE_UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ItinActivityLauncherImpl(@NotNull Context context, @NotNull ItinIdentifierGsonParserInterface itinIdentifierGsonParser) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itinIdentifierGsonParser, "itinIdentifierGsonParser");
        this.context = context;
        this.itinIdentifierGsonParser = itinIdentifierGsonParser;
        this.slideRightAnimation = C3733c.m16230a(context, C9869R.anim.slide_in_right, C9869R.anim.slide_out_left_complete).mo16232c();
        this.slideUpAnimation = C3733c.m16230a(context, C10001R.anim.slide_up_partially, C10001R.anim.slide_down_partially).mo16232c();
    }

    private final Intent createTripListIntent() {
        Intent intent = new Intent(this.context, (Class<?>) PhoneLaunchActivity.class);
        intent.putExtra(PhoneLaunchActivity.ARG_FORCE_SHOW_ITIN, true);
        intent.setFlags(603979776);
        return intent;
    }

    private final Bundle getAnimationDirection(AnimationDirection animationDirection) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[animationDirection.ordinal()];
        if (i14 == 1) {
            return this.slideRightAnimation;
        }
        if (i14 == 2) {
            return this.slideUpAnimation;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Bundle getSlideRightAnimation() {
        return this.slideRightAnimation;
    }

    public final Bundle getSlideUpAnimation() {
        return this.slideUpAnimation;
    }

    @Override // com.expedia.bookings.itin.utils.navigation.ItinActivityLauncher
    public void launchActivity(@NotNull Intentable intentable, @NotNull ItinIdentifier itinIdentifier, @NotNull AnimationDirection animationDirection) {
        Intrinsics.checkNotNullParameter(intentable, "intentable");
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        Intrinsics.checkNotNullParameter(animationDirection, "animationDirection");
        Bundle animationDirection2 = getAnimationDirection(animationDirection);
        Context context = this.context;
        context.startActivity(Intentable.DefaultImpls.createIntent$default(intentable, context, itinIdentifier, this.itinIdentifierGsonParser, false, 8, null), animationDirection2);
    }
}
