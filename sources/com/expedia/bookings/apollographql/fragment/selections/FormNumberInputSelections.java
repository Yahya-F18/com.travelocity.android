package com.expedia.bookings.apollographql.fragment.selections;

import com.expedia.bookings.apollographql.type.GraphQLBoolean;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormNumberInputSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/selections/FormNumberInputSelections;", "", "<init>", "()V", "", "Lma/z;", "__root", "Ljava/util/List;", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FormNumberInputSelections {

    @NotNull
    public static final FormNumberInputSelections INSTANCE = new FormNumberInputSelections();

    @NotNull
    private static final List<AbstractC46511z> __root;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a(PillElement.JSON_PROPERTY_LABEL, companion.getType()).m146482a("numberLabel").m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("value", companion.getType()).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("placeholder", companion.getType()).m146484c();
        GraphQLBoolean.Companion companion2 = GraphQLBoolean.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, new C46499t.a("required", C46503v.m146498b(companion2.getType())).m146482a("isRequired").m146484c(), new C46499t.a("hasError", C46503v.m146498b(companion2.getType())).m146484c(), new C46499t.a("errorMessage", companion.getType()).m146484c(), new C46499t.a("readOnly", C46503v.m146498b(companion2.getType())).m146484c(), new C46499t.a("egdsElementId", companion.getType()).m146484c());
    }

    private FormNumberInputSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
