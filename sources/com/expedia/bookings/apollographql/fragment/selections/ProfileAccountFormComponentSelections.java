package com.expedia.bookings.apollographql.fragment.selections;

import com.expedia.bookings.apollographql.type.GraphQLString;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileAccountFormComponentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/selections/ProfileAccountFormComponentSelections;", "", "<init>", "()V", "", "Lma/z;", "__root", "Ljava/util/List;", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileAccountFormComponentSelections {

    @NotNull
    public static final ProfileAccountFormComponentSelections INSTANCE = new ProfileAccountFormComponentSelections();

    @NotNull
    private static final List<AbstractC46511z> __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(GraphQLString.INSTANCE.getType())).m146484c(), new C46501u.a("ProfileAccountFormVerticalComponent", C41062e.m123518e("ProfileAccountFormVerticalComponent")).m146496c(ProfileFormVerticalComponentSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfileAccountFormBottomSheetComponent", C41062e.m123518e("ProfileAccountFormBottomSheetComponent")).m146496c(ProfileFormBottomSheetSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfilePushUI", C41062e.m123518e("ProfilePushUI")).m146496c(ProfilePushUISelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfilePresentUI", C41062e.m123518e("ProfilePresentUI")).m146496c(ProfilePresentUISelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfilePopUIToRoot", C41062e.m123518e("ProfilePopUIToRoot")).m146496c(ProfilePopUIToRootSelections.INSTANCE.get__root()).m146494a());

    private ProfileAccountFormComponentSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
