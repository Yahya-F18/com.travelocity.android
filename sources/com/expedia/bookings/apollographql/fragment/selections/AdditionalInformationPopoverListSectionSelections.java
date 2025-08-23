package com.expedia.bookings.apollographql.fragment.selections;

import com.expedia.bookings.apollographql.type.EGDSList;
import com.expedia.bookings.apollographql.type.EGDSText;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdditionalInformationPopoverListSectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/selections/AdditionalInformationPopoverListSectionSelections;", "", "<init>", "()V", "", "Lma/z;", "__items", "Ljava/util/List;", "__content", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AdditionalInformationPopoverListSectionSelections {

    @NotNull
    public static final AdditionalInformationPopoverListSectionSelections INSTANCE = new AdditionalInformationPopoverListSectionSelections();

    @NotNull
    private static final List<AbstractC46511z> __content;

    @NotNull
    private static final List<AbstractC46511z> __items;

    @NotNull
    private static final List<AbstractC46511z> __root;

    static {
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(GraphQLString.INSTANCE.getType())).m146484c());
        __items = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(EGDSText.INSTANCE.getType())))).m146486e(listM123518e).m146484c());
        __content = listM123518e2;
        __root = C41062e.m123518e(new C46499t.a("content", C46503v.m146498b(EGDSList.INSTANCE.getType())).m146486e(listM123518e2).m146484c());
    }

    private AdditionalInformationPopoverListSectionSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
