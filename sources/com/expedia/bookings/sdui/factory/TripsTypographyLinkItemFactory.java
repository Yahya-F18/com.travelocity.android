package com.expedia.bookings.sdui.factory;

import b53.EnumC6044a;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.sdui.EGClickListener;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import j23.AbstractC36062d;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTypographyLinkItemFactory.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsTypographyLinkItemFactory;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lb53/a;", "style", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "", "listPosition", "Lcom/expedia/bookings/sdui/EGClickListener;", "clickListener", "Lj23/d$o1;", "create", "(Ljava/lang/CharSequence;Lb53/a;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Ljava/lang/Integer;Lcom/expedia/bookings/sdui/EGClickListener;)Lj23/d$o1;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsTypographyLinkItemFactory {

    /* compiled from: TripsTypographyLinkItemFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbstractC36062d.TypographyLink create$default(TripsTypographyLinkItemFactory tripsTypographyLinkItemFactory, CharSequence charSequence, EnumC6044a enumC6044a, DrawableResource.ResIdHolder resIdHolder, Integer num, EGClickListener eGClickListener, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
            }
            if ((i14 & 4) != 0) {
                resIdHolder = null;
            }
            if ((i14 & 8) != 0) {
                num = null;
            }
            return tripsTypographyLinkItemFactory.create(charSequence, enumC6044a, resIdHolder, num, eGClickListener);
        }
    }

    @NotNull
    AbstractC36062d.TypographyLink create(@NotNull CharSequence text, @NotNull EnumC6044a style, DrawableResource.ResIdHolder icon, Integer listPosition, @NotNull EGClickListener clickListener);
}
