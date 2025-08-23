package com.expedia.bookings.apollographql.fragment.selections;

import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.LodgingDialogToolbar;
import com.expedia.bookings.apollographql.type.LodgingDialogTriggerMessage;
import com.expedia.bookings.apollographql.type.UIPrimaryButton;
import com.expedia.bookings.apollographql.type.UISecondaryButton;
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

/* compiled from: LodgingPlainDialogSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/selections/LodgingPlainDialogSelections;", "", "<init>", "()V", "", "Lma/z;", "__primaryUIButton", "Ljava/util/List;", "__secondaryUIButton", "__toolbar", "__trigger", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LodgingPlainDialogSelections {

    @NotNull
    public static final LodgingPlainDialogSelections INSTANCE = new LodgingPlainDialogSelections();

    @NotNull
    private static final List<AbstractC46511z> __primaryUIButton;

    @NotNull
    private static final List<AbstractC46511z> __root;

    @NotNull
    private static final List<AbstractC46511z> __secondaryUIButton;

    @NotNull
    private static final List<AbstractC46511z> __toolbar;

    @NotNull
    private static final List<AbstractC46511z> __trigger;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(UiPrimaryButtonSelections.INSTANCE.get__root()).m146494a());
        __primaryUIButton = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("UISecondaryButton", C41062e.m123518e("UISecondaryButton")).m146496c(UiSecondaryButtonSelections.INSTANCE.get__root()).m146494a());
        __secondaryUIButton = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("LodgingDialogToolbar", C41062e.m123518e("LodgingDialogToolbar")).m146496c(LodgingDialogToolbarSelections.INSTANCE.get__root()).m146494a());
        __toolbar = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("LodgingDialogTriggerMessage", C41062e.m123518e("LodgingDialogTriggerMessage")).m146496c(LodgingDialogTriggerMessageSelections.INSTANCE.get__root()).m146494a());
        __trigger = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("content", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.getType())))).m146484c(), new C46499t.a("primaryUIButton", UIPrimaryButton.INSTANCE.getType()).m146486e(listM123530q).m146484c(), new C46499t.a("secondaryUIButton", UISecondaryButton.INSTANCE.getType()).m146486e(listM123530q2).m146484c(), new C46499t.a("title", companion.getType()).m146484c(), new C46499t.a("toolbar", LodgingDialogToolbar.INSTANCE.getType()).m146486e(listM123530q3).m146484c(), new C46499t.a("trigger", C46503v.m146498b(LodgingDialogTriggerMessage.INSTANCE.getType())).m146486e(listM123530q4).m146484c());
    }

    private LodgingPlainDialogSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
