package com.expedia.bookings.apollographql.fragment.selections;

import com.expedia.bookings.apollographql.type.ClientSideImpressionEventAnalytics;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.ProfileBottomSheetElement;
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

/* compiled from: ProfileFormBottomSheetSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/selections/ProfileFormBottomSheetSelections;", "", "<init>", "()V", "", "Lma/z;", "__bottomSheetElements", "Ljava/util/List;", "__impressionAnalytics", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileFormBottomSheetSelections {

    @NotNull
    public static final ProfileFormBottomSheetSelections INSTANCE = new ProfileFormBottomSheetSelections();

    @NotNull
    private static final List<AbstractC46511z> __bottomSheetElements;

    @NotNull
    private static final List<AbstractC46511z> __impressionAnalytics;

    @NotNull
    private static final List<AbstractC46511z> __root;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading")).m146496c(HeadingSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("EGDSErrorSummary", C41062e.m123518e("EGDSErrorSummary")).m146496c(ErrorSummarySelections.INSTANCE.get__root()).m146494a(), new C46501u.a("EGDSBasicSelect", C41062e.m123518e("EGDSBasicSelect")).m146496c(BasicSelectSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("EGDSTextInputField", C41062e.m123518e("EGDSTextInputField")).m146496c(TextInputFieldSelections.INSTANCE.get__root()).m146494a(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(PrimaryButtonSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("UISecondaryButton", C41062e.m123518e("UISecondaryButton")).m146496c(SecondaryButtonSelections.INSTANCE.get__root()).m146494a());
        __bottomSheetElements = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("event", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.getType())).m146484c());
        __impressionAnalytics = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("bottomSheetElements", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ProfileBottomSheetElement.INSTANCE.getType())))).m146486e(listM123530q).m146484c(), new C46499t.a("impressionAnalytics", ClientSideImpressionEventAnalytics.INSTANCE.getType()).m146486e(listM123530q2).m146484c());
    }

    private ProfileFormBottomSheetSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
