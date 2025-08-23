package com.expedia.bookings.apollographql.fragment.selections;

import com.expedia.bookings.apollographql.type.EGDSElement;
import com.expedia.bookings.apollographql.type.EGDSHeading;
import com.expedia.bookings.apollographql.type.EGDSHeadingStyle;
import com.expedia.bookings.apollographql.type.EGDSPlainText;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormSectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/selections/FormSectionSelections;", "", "<init>", "()V", "", "Lma/z;", "__heading", "Ljava/util/List;", "__requiredTextWithA11Label", "__elements", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FormSectionSelections {

    @NotNull
    public static final FormSectionSelections INSTANCE = new FormSectionSelections();

    @NotNull
    private static final List<AbstractC46511z> __elements;

    @NotNull
    private static final List<AbstractC46511z> __heading;

    @NotNull
    private static final List<AbstractC46511z> __requiredTextWithA11Label;

    @NotNull
    private static final List<AbstractC46511z> __root;

    static {
        C46499t c46499tM146484c = new C46499t.a("headingType", EGDSHeadingStyle.INSTANCE.getType()).m146484c();
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.getType())).m146484c());
        __heading = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.getType()).m146484c());
        __requiredTextWithA11Label = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("ProfileFormHorizontalContainer", C41062e.m123518e("ProfileFormHorizontalContainer")).m146496c(HorizontalContainerSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfileTextField", C41062e.m123518e("ProfileTextField")).m146496c(FormTextInputSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfileNumberField", C41062e.m123518e("ProfileNumberField")).m146496c(FormNumberInputSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfilePhoneNumberField", C41062e.m123518e("ProfilePhoneNumberField")).m146496c(FormPhoneNumberInputSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfileRadioButtonGroup", C41062e.m123518e("ProfileRadioButtonGroup")).m146496c(RadioButtonGroupSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("EGDSBasicSelect", C41062e.m123518e("EGDSBasicSelect")).m146496c(BasicSelectSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("EGDSTextInputField", C41062e.m123518e("EGDSTextInputField")).m146496c(TextInputFieldSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfileSelectField", C41062e.m123518e("ProfileSelectField")).m146496c(FormSelectInputSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfileSlimCard", C41062e.m123518e("ProfileSlimCard")).m146496c(SlimCardSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfileAccountLink", C41062e.m123518e("ProfileAccountLink")).m146496c(ProfileLinkSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("ProfileBulletedList", C41062e.m123518e("ProfileBulletedList")).m146496c(ProfileBulletedListAPISelections.INSTANCE.get__root()).m146494a());
        __elements = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("heading", C46503v.m146498b(EGDSHeading.INSTANCE.getType())).m146482a("sectionHeading").m146486e(listM123530q).m146484c(), new C46499t.a("subheading", companion.getType()).m146484c(), new C46499t.a("requiredTextWithA11Label", EGDSPlainText.INSTANCE.getType()).m146482a("requiredText").m146486e(listM123530q2).m146484c(), new C46499t.a("elements", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(EGDSElement.INSTANCE.getType())))).m146486e(listM123530q3).m146484c());
    }

    private FormSectionSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
