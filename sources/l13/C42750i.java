package l13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o03.IdentityOneTapSelection;
import o03.IdentitySingleColumnComponentLayout;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneTap.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lo03/o4$b;", "Lo03/m3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/o4$b;)Lo03/m3;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: l13.i */
/* loaded from: classes3.dex */
public final class C42750i {
    @NotNull
    /* renamed from: a */
    public static final IdentityOneTapSelection m134711a(@NotNull IdentitySingleColumnComponentLayout.IdentityOneTapSelection identityOneTapSelection) {
        Intrinsics.checkNotNullParameter(identityOneTapSelection, "<this>");
        IdentityOneTapSelection.CancelAnalytics cancelAnalytics = identityOneTapSelection.getIdentityOneTapSelection().getCancelAnalytics();
        return new IdentityOneTapSelection(identityOneTapSelection.getIdentityOneTapSelection().getEmailInputId(), identityOneTapSelection.getIdentityOneTapSelection().getGoogleSocialButtonId(), identityOneTapSelection.getIdentityOneTapSelection().getSubmitAction(), identityOneTapSelection.getIdentityOneTapSelection().getSubmitButtonId(), identityOneTapSelection.getIdentityOneTapSelection().getClientSideImpressionEventAnalytics(), cancelAnalytics, identityOneTapSelection.getIdentityOneTapSelection().getInputIdsMapping(), identityOneTapSelection.getIdentityOneTapSelection().getClientFailureAnalytics());
    }
}
