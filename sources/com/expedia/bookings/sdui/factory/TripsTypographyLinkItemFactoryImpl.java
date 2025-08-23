package com.expedia.bookings.sdui.factory;

import b53.EnumC6044a;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.sdui.EGClickListener;
import com.expedia.bookings.sdui.TripsTypographyLinkViewModel;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTypographyLinkItemFactory.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsTypographyLinkItemFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsTypographyLinkItemFactory;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lb53/a;", "style", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "", "listPosition", "Lcom/expedia/bookings/sdui/EGClickListener;", "clickListener", "Lj23/d$o1;", "create", "(Ljava/lang/CharSequence;Lb53/a;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Ljava/lang/Integer;Lcom/expedia/bookings/sdui/EGClickListener;)Lj23/d$o1;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsTypographyLinkItemFactoryImpl implements TripsTypographyLinkItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    public TripsTypographyLinkItemFactoryImpl(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsTypographyLinkItemFactory
    @NotNull
    public AbstractC36062d.TypographyLink create(@NotNull CharSequence text, @NotNull EnumC6044a style, DrawableResource.ResIdHolder icon, Integer listPosition, @NotNull EGClickListener clickListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        return new AbstractC36062d.TypographyLink(new TripsTypographyLinkViewModel(style, text, this.stringSource.fetchWithPhrase(C9671R.string.accessibility_cont_desc_role_link_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("link_text", text))), icon, listPosition, clickListener));
    }
}
