package com.expedia.trips.common.navigation;

import android.os.Bundle;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.sdui.TripsFragmentArgs;
import com.expedia.bookings.sdui.TripsHomeFragmentArgs;
import com.expedia.bookings.tnl.TnLEvaluator;
import java.util.List;
import kotlin.C33747p;
import kotlin.C33755x;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.zy4;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;

/* compiled from: TripsNavGraphSetter.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/trips/common/navigation/TripsNavGraphSetterImpl;", "Lcom/expedia/trips/common/navigation/TripsNavGraphSetter;", "<init>", "()V", "Li7/p;", "navController", "", "graphResId", "startNonTemplateDestinationId", "startTemplateDestinationId", "", "setNavGraph", "(Li7/p;III)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnlEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnlEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsNavGraphSetterImpl implements TripsNavGraphSetter {
    public static final int $stable = 8;
    public TnLEvaluator tnlEvaluator;

    @NotNull
    public final TnLEvaluator getTnlEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnlEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnlEvaluator");
        return null;
    }

    @Override // com.expedia.trips.common.navigation.TripsNavGraphSetter
    public void setNavGraph(@NotNull C33747p navController, int graphResId, int startNonTemplateDestinationId, int startTemplateDestinationId) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(navController, "navController");
        C33755x c33755xM100046b = navController.m100260G().m100046b(graphResId);
        boolean zIsVariantOne$default = TnLEvaluator.DefaultImpls.isVariantOne$default(getTnlEvaluator(), TnLMVTValue.TRIP_LISTING_TEMPLATE_RENDERER_V2, false, 2, null);
        if (zIsVariantOne$default) {
            TripsAction.TripsViewAction tripsViewAction = new TripsAction.TripsViewAction((TripsViewArgs) new TripsViewArgs.Trips((List) null, false, 3, (DefaultConstructorMarker) null), C41063f.m123527n(), false, (zy4) null, 8, (DefaultConstructorMarker) null);
            AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
            companion.getSerializersModule();
            bundle = new TripsFragmentArgs(companion.mo175549c(TripsAction.TripsViewAction.INSTANCE.serializer(), tripsViewAction), false, 2, null).toBundle();
        } else {
            if (zIsVariantOne$default) {
                throw new NoWhenBranchMatchedException();
            }
            bundle = new TripsHomeFragmentArgs(null, false, 2, null).toBundle();
        }
        Integer numValueOf = zIsVariantOne$default ? Integer.valueOf(startTemplateDestinationId) : null;
        if (numValueOf != null) {
            startNonTemplateDestinationId = numValueOf.intValue();
        }
        c33755xM100046b.m100418V(startNonTemplateDestinationId);
        navController.m100307x0(c33755xM100046b, bundle);
    }

    public final void setTnlEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnlEvaluator = tnLEvaluator;
    }
}
