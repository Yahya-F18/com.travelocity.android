package js2;

import a30.SponsoredContentVideo;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lf3.EGDSTeamFileConfig;
import lf3.EGDSTeamSubtitleConfig;
import ma.AbstractC46506w0;
import md0.PrimaryProductShoppingCriteriaInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import pz2.InterfaceC61717d;

/* compiled from: SponsoredContentUtils.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0003\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0017\u001a\u00020\u0016*\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u001b\u001a\u00020\u001a*\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "additionalData", "", "isIncrementalAd", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "Lpz2/d;", "sponsoredVideoCacheExperiment", "e", "(Lpz2/d;)Z", "Ll2/h;", "screenHeightDP", "", "bottomOffsetFactor", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FFLandroidx/compose/runtime/a;II)F", "Lmd0/w23;", "Lmd0/ty2;", "b", "(Lmd0/w23;)Lmd0/ty2;", "La30/h$d;", "Llf3/p;", "g", "(La30/h$d;)Llf3/p;", "La30/h$c;", "Llf3/d;", PhoneLaunchActivity.TAG, "(La30/h$c;)Llf3/d;", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: js2.h */
/* loaded from: classes2.dex */
public final class C37960h {
    /* renamed from: a */
    public static final float m113782a(float f14, float f15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1936375871);
        if ((i15 & 2) != 0) {
            f15 = 1.0f;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1936375871, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.utils.bottomOffsetForSponsoredContent (SponsoredContentUtils.kt:70)");
        }
        float fM134762p = C42759h.m134762p(f14 * f15);
        interfaceC3048a.mo12271u(-1922267098);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            float fM134762p2 = C42759h.m134762p(750);
            if (C42759h.m134761m(fM134762p2, fM134762p) < 0) {
                f15 = fM134762p2 / fM134762p;
            }
            objMo12199O = Float.valueOf(f15);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        float fFloatValue = ((Number) objMo12199O).floatValue();
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fFloatValue;
    }

    /* renamed from: b */
    public static final ProductShoppingCriteriaInput m113783b(PropertySearchCriteriaInput propertySearchCriteriaInput) {
        if (propertySearchCriteriaInput == null) {
            return null;
        }
        return new ProductShoppingCriteriaInput(new PrimaryProductShoppingCriteriaInput(null, null, null, null, new AbstractC46506w0.Present(new PrimaryPropertyCriteriaInput(propertySearchCriteriaInput.getPrimary().m153515c(), propertySearchCriteriaInput.getPrimary().getDestination(), null, propertySearchCriteriaInput.getPrimary().m153518f(), 4, null)), 15, null), new AbstractC46506w0.Present(propertySearchCriteriaInput.m161537d().m146515a()));
    }

    @NotNull
    /* renamed from: c */
    public static final String m113784c(@NotNull String referrerId, String str, boolean z14) {
        String string;
        StringBuilder sb4;
        String str2;
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        if (str == null || str.length() == 0) {
            string = "";
        } else {
            if (z14) {
                sb4 = new StringBuilder();
                str2 = ":";
            } else {
                sb4 = new StringBuilder();
                str2 = TypeaheadConstants.DOT_VALUE;
            }
            sb4.append(str2);
            sb4.append(str);
            string = sb4.toString();
        }
        return referrerId + string;
    }

    /* renamed from: d */
    public static /* synthetic */ String m113785d(String str, String str2, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        return m113784c(str, str2, z14);
    }

    /* renamed from: e */
    public static final boolean m113786e(@NotNull InterfaceC61717d sponsoredVideoCacheExperiment) {
        Intrinsics.checkNotNullParameter(sponsoredVideoCacheExperiment, "sponsoredVideoCacheExperiment");
        return !sponsoredVideoCacheExperiment.isControl();
    }

    @NotNull
    /* renamed from: f */
    public static final EGDSTeamFileConfig m113787f(@NotNull SponsoredContentVideo.AudioDescription cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return new EGDSTeamFileConfig(cVar.getVideoTextTrack().getLabel(), "", cVar.getVideoTextTrack().getSrc());
    }

    @NotNull
    /* renamed from: g */
    public static final EGDSTeamSubtitleConfig m113788g(@NotNull SponsoredContentVideo.ClosedCaption dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return new EGDSTeamSubtitleConfig(dVar.getVideoTextTrack().getSrclang(), dVar.getVideoTextTrack().getLabel(), "text/vtt", dVar.getVideoTextTrack().getSrc());
    }
}
