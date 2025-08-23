package h42;

import android.content.res.Resources;
import as.FlightsExperienceActionButtonFragment;
import as.FlightsIconFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.flights.C9223R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.cl0;
import md0.s11;
import md0.u41;
import md0.uh1;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsClientActionFragment;

/* compiled from: FlightInfoSiteErrorModel.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Las/d1;", "b", "()Las/d1;", "Landroid/content/res/Resources;", "resources", "Lh42/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/res/Resources;)Lh42/a;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h42.b */
/* loaded from: classes19.dex */
public final class C31352b {
    @NotNull
    /* renamed from: a */
    public static final ErrorButtonData m93411a(@NotNull Resources resources) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(resources, "resources");
        String string = resources.getString(C9223R.string.try_again);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new ErrorButtonData(string, cl0.f189242g, new FlightsExperienceActionButtonFragment.ClientAction("ClientAction", new FlightsClientActionFragment("FlightsClientActionFragment", null, null, null), null, null, null, null, null), u41.f202018i, "Retry", null, s11.f199552g, null, null, 128, null);
    }

    @NotNull
    /* renamed from: b */
    public static final FlightsIconFragment m93412b() {
        return new FlightsIconFragment("", "error", uh1.XLARGE, null, null, "icon__error", null);
    }
}
