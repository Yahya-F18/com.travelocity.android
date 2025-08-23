package i42;

import android.content.res.Resources;
import com.apollographql.apollo.exception.ApolloHttpException;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.flights.C9223R;
import h42.C31352b;
import h42.FlightsInfoSiteErrorModel;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import md0.mc1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsInfoSiteLocalErrorMessages.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "Landroid/content/res/Resources;", "resources", "Lmd0/mc1;", "currentStep", "Lh42/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Throwable;Landroid/content/res/Resources;Lmd0/mc1;)Lh42/c;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i42.h */
/* loaded from: classes19.dex */
public final class C33648h {

    /* compiled from: FlightsInfoSiteLocalErrorMessages.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i42.h$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f126992a;

        static {
            int[] iArr = new int[mc1.values().length];
            try {
                iArr[mc1.f195658i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[mc1.f195659j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f126992a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final FlightsInfoSiteErrorModel m99825a(@NotNull Throwable th4, @NotNull Resources resources, @NotNull mc1 currentStep) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(th4, "<this>");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(currentStep, "currentStep");
        if ((th4 instanceof ApolloHttpException) || (th4 instanceof IOException)) {
            String string = resources.getString(C9223R.string.no_internet_connection);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = resources.getString(C9223R.string.no_internet_connection_message_v1);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return new FlightsInfoSiteErrorModel(string2, string, C31352b.m93412b(), null, null, C41062e.m123518e(C31352b.m93411a(resources)), 24, null);
        }
        int i14 = a.f126992a[currentStep.ordinal()];
        if (i14 == 1) {
            String string3 = resources.getString(C9223R.string.can_not_load_page_generic_error_title);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = resources.getString(C9223R.string.can_not_load_page_try_again_error_message_v2);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return new FlightsInfoSiteErrorModel(string4, string3, C31352b.m93412b(), null, null, C41062e.m123518e(C31352b.m93411a(resources)), 24, null);
        }
        if (i14 != 2) {
            String string5 = resources.getString(C9223R.string.can_not_load_page_generic_error_title);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            String string6 = resources.getString(C9223R.string.can_not_load_page_try_again_error_message);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            return new FlightsInfoSiteErrorModel(string6, string5, C31352b.m93412b(), null, null, C41062e.m123518e(C31352b.m93411a(resources)), 24, null);
        }
        String string7 = resources.getString(C9223R.string.can_not_load_page_generic_error_title);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        String string8 = resources.getString(C9223R.string.can_not_load_page_try_again_error_message_v2);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        return new FlightsInfoSiteErrorModel(string8, string7, C31352b.m93412b(), null, null, C41062e.m123518e(C31352b.m93411a(resources)), 24, null);
    }

    /* renamed from: b */
    public static /* synthetic */ FlightsInfoSiteErrorModel m99826b(Throwable th4, Resources resources, mc1 mc1Var, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            mc1Var = mc1.f195658i;
        }
        return m99825a(th4, resources, mc1Var);
    }
}
