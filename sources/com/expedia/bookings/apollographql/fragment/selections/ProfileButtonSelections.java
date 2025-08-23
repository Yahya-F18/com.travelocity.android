package com.expedia.bookings.apollographql.fragment.selections;

import com.expedia.bookings.apollographql.type.EGDSButton;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.ProfileAction;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileButtonSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/selections/ProfileButtonSelections;", "", "<init>", "()V", "", "Lma/z;", "__button", "Ljava/util/List;", "__action", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileButtonSelections {

    @NotNull
    public static final ProfileButtonSelections INSTANCE = new ProfileButtonSelections();

    @NotNull
    private static final List<AbstractC46511z> __action;

    @NotNull
    private static final List<AbstractC46511z> __button;

    @NotNull
    private static final List<AbstractC46511z> __root;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(PrimaryButtonSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("UISecondaryButton", C41062e.m123518e("UISecondaryButton")).m146496c(SecondaryButtonSelections.INSTANCE.get__root()).m146494a(), new C46501u.a(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(TertiaryButtonSelections.INSTANCE.get__root()).m146494a());
        __button = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("ProfilePassportFormAction", C41062e.m123518e("ProfilePassportFormAction")).m146496c(PassportFormActionSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfileAccountFormSubmitAction", C41062e.m123518e("ProfileAccountFormSubmitAction")).m146496c(AccountFormSubmitActionSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfileExitFlowAction", C41062e.m123518e("ProfileExitFlowAction")).m146496c(ProfileExitFlowAPIActionSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfileExitFlowAndSignOutAction", C41062e.m123518e("ProfileExitFlowAndSignOutAction")).m146496c(ProfileExitFlowAndSignOutAPIActionSelections.INSTANCE.get__root()).m146494a());
        __action = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a("button", C46503v.m146498b(EGDSButton.INSTANCE.getType())).m146486e(listM123530q).m146484c(), new C46499t.a("action", C46503v.m146498b(ProfileAction.INSTANCE.getType())).m146486e(listM123530q2).m146484c());
    }

    private ProfileButtonSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
