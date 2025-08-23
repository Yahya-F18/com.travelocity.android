package com.expedia.bookings.apollographql.fragment.selections;

import com.expedia.bookings.apollographql.type.ClientSideImpressionEventAnalytics;
import com.expedia.bookings.apollographql.type.EGDSText;
import com.expedia.bookings.apollographql.type.GraphQLBoolean;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.ProfileButton;
import com.expedia.bookings.apollographql.type.ProfileButtonLayout;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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

/* compiled from: ProfileActionDialogAPIComponentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/selections/ProfileActionDialogAPIComponentSelections;", "", "<init>", "()V", "", "Lma/z;", "__onEGDSPlainText", "Ljava/util/List;", "__content", "__actionButtons", "__impressionAnalytics", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileActionDialogAPIComponentSelections {

    @NotNull
    public static final ProfileActionDialogAPIComponentSelections INSTANCE = new ProfileActionDialogAPIComponentSelections();

    @NotNull
    private static final List<AbstractC46511z> __actionButtons;

    @NotNull
    private static final List<AbstractC46511z> __content;

    @NotNull
    private static final List<AbstractC46511z> __impressionAnalytics;

    @NotNull
    private static final List<AbstractC46511z> __onEGDSPlainText;

    @NotNull
    private static final List<AbstractC46511z> __root;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.getType())).m146484c());
        __onEGDSPlainText = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("EGDSPlainText", C41062e.m123518e("EGDSPlainText")).m146496c(listM123518e).m146494a());
        __content = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("ProfileButton", C41062e.m123518e("ProfileButton")).m146496c(ProfileButtonSelections.INSTANCE.get__root()).m146494a());
        __actionButtons = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("event", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.getType())).m146484c());
        __impressionAnalytics = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("heading", companion.getType()).m146484c(), new C46499t.a("content", C46503v.m146497a(C46503v.m146498b(EGDSText.INSTANCE.getType()))).m146482a("dialogContent").m146486e(listM123530q).m146484c(), new C46499t.a("actionButtons", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ProfileButton.INSTANCE.getType())))).m146486e(listM123530q2).m146484c(), new C46499t.a("actionButtonLayout", C46503v.m146498b(ProfileButtonLayout.INSTANCE.getType())).m146484c(), new C46499t.a("disableBackground", C46503v.m146498b(GraphQLBoolean.INSTANCE.getType())).m146484c(), new C46499t.a("impressionAnalytics", ClientSideImpressionEventAnalytics.INSTANCE.getType()).m146486e(listM123530q3).m146484c());
    }

    private ProfileActionDialogAPIComponentSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
