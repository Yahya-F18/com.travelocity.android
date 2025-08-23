package com.expedia.bookings.apollographql.Property.fragment.selections;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.apollographql.type.FormattedMoney;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.LodgingPlainDialog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: DisplayPriceSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/selections/DisplayPriceSelections;", "", "<init>", "()V", "", "Lma/z;", "__disclaimer", "Ljava/util/List;", "__price", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DisplayPriceSelections {

    @NotNull
    public static final DisplayPriceSelections INSTANCE = new DisplayPriceSelections();

    @NotNull
    private static final List<AbstractC46511z> __disclaimer;

    @NotNull
    private static final List<AbstractC46511z> __price;

    @NotNull
    private static final List<AbstractC46511z> __root;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("content", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.getType())))).m146484c(), new C46499t.a("title", companion.getType()).m146484c());
        __disclaimer = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("formatted", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.getType()).m146484c());
        __price = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("disclaimer", LodgingPlainDialog.INSTANCE.getType()).m146486e(listM123530q).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(FormattedMoney.INSTANCE.getType())).m146486e(listM123530q2).m146484c(), new C46499t.a("role", C46503v.m146498b(companion.getType())).m146484c());
    }

    private DisplayPriceSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
