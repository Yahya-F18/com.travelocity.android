package com.expedia.bookings.apollographql.fragment.selections;

import com.expedia.bookings.apollographql.type.ClientSideImpressionEventAnalytics;
import com.expedia.bookings.apollographql.type.EGDSToast;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.ProfileAccountFormElement;
import com.expedia.bookings.apollographql.type.ProfileButton;
import com.expedia.bookings.apollographql.type.ProfileButtonLayout;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileFormVerticalComponentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/selections/ProfileFormVerticalComponentSelections;", "", "<init>", "()V", "", "Lma/z;", "__elements", "Ljava/util/List;", "__impressionAnalytics", "__toast", "__anchoredButtons", "__anchoredButton", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileFormVerticalComponentSelections {

    @NotNull
    public static final ProfileFormVerticalComponentSelections INSTANCE = new ProfileFormVerticalComponentSelections();

    @NotNull
    private static final List<AbstractC46511z> __anchoredButton;

    @NotNull
    private static final List<AbstractC46511z> __anchoredButtons;

    @NotNull
    private static final List<AbstractC46511z> __elements;

    @NotNull
    private static final List<AbstractC46511z> __impressionAnalytics;

    @NotNull
    private static final List<AbstractC46511z> __root;

    @NotNull
    private static final List<AbstractC46511z> __toast;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("ProfileEGDSSectionContainer", C41062e.m123518e("ProfileEGDSSectionContainer")).m146496c(EgdsSectionContainerSelections.INSTANCE.get__root()).m146494a(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(PrimaryButtonSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("UIEmptyState", C41062e.m123518e("UIEmptyState")).m146496c(EmptyStateSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("EGDSErrorSummary", C41062e.m123518e("EGDSErrorSummary")).m146496c(ErrorSummarySelections.INSTANCE.get__root()).m146494a(), new C46501u.a("EGDSParagraph", C41062e.m123518e("EGDSParagraph")).m146496c(ParagraphSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("EGDSBasicSelect", C41062e.m123518e("EGDSBasicSelect")).m146496c(BasicSelectSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("EGDSTypeaheadInputField", C41062e.m123518e("EGDSTypeaheadInputField")).m146496c(TypeaheadInputFieldSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfileSlimCard", C41062e.m123518e("ProfileSlimCard")).m146496c(SlimCardSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfileFormSection", C41062e.m123518e("ProfileFormSection")).m146496c(FormSectionSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading")).m146496c(HeadingSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("UIMessagingCard", C41062e.m123518e("UIMessagingCard")).m146496c(MessagingCardSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("EGDSCheckBoxGroup", C41062e.m123518e("EGDSCheckBoxGroup")).m146496c(EgdsCheckBoxGroupAPISelections.INSTANCE.get__root()).m146494a());
        __elements = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("event", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.getType())).m146484c());
        __impressionAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("EGDSToast", C41062e.m123518e("EGDSToast")).m146496c(EgdsToastSelections.INSTANCE.get__root()).m146494a());
        __toast = listM123530q3;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c();
        C46501u.a aVar = new C46501u.a("ProfileButton", C41062e.m123518e("ProfileButton"));
        ProfileButtonSelections profileButtonSelections = ProfileButtonSelections.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(profileButtonSelections.get__root()).m146494a());
        __anchoredButtons = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("ProfileButton", C41062e.m123518e("ProfileButton")).m146496c(profileButtonSelections.get__root()).m146494a());
        __anchoredButton = listM123530q5;
        C46499t c46499tM146484c2 = new C46499t.a("elements", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ProfileAccountFormElement.INSTANCE.getType())))).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("impressionAnalytics", ClientSideImpressionEventAnalytics.INSTANCE.getType()).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("toast", EGDSToast.INSTANCE.getType()).m146486e(listM123530q3).m146484c();
        ProfileButton.Companion companion2 = ProfileButton.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("anchoredButtons", C46503v.m146497a(C46503v.m146498b(companion2.getType()))).m146486e(listM123530q4).m146484c(), new C46499t.a("anchoredButton", companion2.getType()).m146486e(listM123530q5).m146484c(), new C46499t.a("anchoredButtonsLayout", ProfileButtonLayout.INSTANCE.getType()).m146484c());
    }

    private ProfileFormVerticalComponentSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
