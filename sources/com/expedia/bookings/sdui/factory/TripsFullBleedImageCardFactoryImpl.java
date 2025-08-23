package com.expedia.bookings.sdui.factory;

import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUILayoutTheme;
import com.expedia.bookings.data.sdui.SDUITripsEGDSBadge;
import com.expedia.bookings.data.sdui.trips.SDUIButton;
import com.expedia.bookings.data.sdui.trips.SDUIEnrichedSecondary;
import com.expedia.bookings.data.sdui.trips.SDUIFullBleedImageCard;
import com.expedia.bookings.sdui.EGClickListener;
import com.expedia.bookings.sdui.TripsFullBleedImageCardViewModel;
import com.expedia.bookings.sdui.TripsInviteButtonViewModel;
import com.expedia.bookings.sdui.extensions.TripsSDUIExtensionsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import e53.EnumC24123c;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n33.C53662d;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFullBleedImageCardFactory.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsFullBleedImageCardFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsFullBleedImageCardFactory;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "clickListenerFactory", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "iconFactory", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "resourceFinder", "<init>", "(Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUIFullBleedImageCard;", "card", "", "getContentDescription", "(Lcom/expedia/bookings/data/sdui/trips/SDUIFullBleedImageCard;)Ljava/lang/String;", "Lj23/d$e0;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUIFullBleedImageCard;)Lj23/d$e0;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsFullBleedImageCardFactoryImpl implements TripsFullBleedImageCardFactory {
    public static final int $stable = 8;

    @NotNull
    private final EGClickListenerFactory clickListenerFactory;

    @NotNull
    private final DrawableResIdHolderFactory iconFactory;

    @NotNull
    private final ResourceFinder resourceFinder;

    @NotNull
    private final StringSource stringSource;

    public TripsFullBleedImageCardFactoryImpl(@NotNull EGClickListenerFactory clickListenerFactory, @NotNull DrawableResIdHolderFactory iconFactory, @NotNull StringSource stringSource, @NotNull ResourceFinder resourceFinder) {
        Intrinsics.checkNotNullParameter(clickListenerFactory, "clickListenerFactory");
        Intrinsics.checkNotNullParameter(iconFactory, "iconFactory");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(resourceFinder, "resourceFinder");
        this.clickListenerFactory = clickListenerFactory;
        this.iconFactory = iconFactory;
        this.stringSource = stringSource;
        this.resourceFinder = resourceFinder;
    }

    private final String getContentDescription(SDUIFullBleedImageCard card) {
        String string;
        String contentDescription = card.getContentDescription();
        if (contentDescription == null || StringsKt.m130339n0(contentDescription)) {
            StringBuilder sb4 = new StringBuilder();
            String primary = card.getPrimary();
            if (primary != null && !StringsKt.m130339n0(primary)) {
                sb4.append(card.getPrimary() + ",");
            }
            String str = (String) CollectionsKt.firstOrNull(card.getSecondaries());
            if (str != null && !StringsKt.m130339n0(str)) {
                sb4.append(str);
            }
            for (SDUIIcon sDUIIcon : card.getIcons()) {
                sb4.append(TypeaheadConstants.DOT_VALUE);
                sb4.append(sDUIIcon.getDescription());
            }
            string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = card.getContentDescription();
        }
        return this.stringSource.template(C9671R.string.accessibility_cont_desc_role_button_TEMPLATE).put("button_label", String.valueOf(string)).format().toString();
    }

    @Override // com.expedia.bookings.sdui.factory.TripsFullBleedImageCardFactory
    @NotNull
    public AbstractC36062d.FullBleedImage create(@NotNull SDUIFullBleedImageCard card) {
        String strE0;
        ArrayList arrayList;
        ArrayList arrayList2;
        Intrinsics.checkNotNullParameter(card, "card");
        String primary = card.getPrimary();
        if (card.getSecondaries().isEmpty()) {
            strE0 = null;
        } else {
            List<String> secondaries = card.getSecondaries();
            String strLineSeparator = System.lineSeparator();
            Intrinsics.checkNotNullExpressionValue(strLineSeparator, "lineSeparator(...)");
            strE0 = CollectionsKt.m123302E0(secondaries, strLineSeparator, null, null, 0, null, null, 62, null);
        }
        boolean z14 = ((primary == null || StringsKt.m130339n0(primary)) && (strE0 == null || StringsKt.m130339n0(strE0)) && card.getIcons().isEmpty()) ? false : true;
        SDUIImage background = card.getBackground();
        DrawableResource urlHolder = background != null ? new DrawableResource.UrlHolder(background.getUrl(), null, false, 4, null) : C53662d.f214988a.m168277a();
        String primary2 = card.getPrimary();
        List<SDUIIcon> icons = card.getIcons();
        DrawableResIdHolderFactory drawableResIdHolderFactory = this.iconFactory;
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it = icons.iterator();
        while (it.hasNext()) {
            DrawableResource.ResIdHolder resIdHolderCreate = drawableResIdHolderFactory.create((SDUIIcon) it.next());
            if (resIdHolderCreate != null) {
                arrayList3.add(resIdHolderCreate);
            }
        }
        boolean z15 = card.getAction() != null;
        EGClickListener eGClickListenerCreate = this.clickListenerFactory.create(card.getAction());
        SDUIImpressionAnalytics impressionAnalytics = card.getImpressionAnalytics();
        String contentDescription = getContentDescription(card);
        boolean z16 = z14 || card.getAction() != null;
        List<SDUITripsEGDSBadge> badgeList = card.getBadgeList();
        if (badgeList != null) {
            List<SDUITripsEGDSBadge> list = badgeList;
            ArrayList arrayList4 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it4 = list.iterator();
            while (it4.hasNext()) {
                arrayList4.add(TripsSDUIExtensionsKt.toEGDSBadgeInfo((SDUITripsEGDSBadge) it4.next(), this.resourceFinder));
            }
            arrayList = arrayList4;
        } else {
            arrayList = null;
        }
        String tripsViewContentItemPrimary = card.getTripsViewContentItemPrimary();
        SDUIIcon timerIcon = card.getTimerIcon();
        DrawableResource.ResIdHolder resIdHolderCreate2 = timerIcon != null ? this.iconFactory.create(timerIcon) : null;
        SDUIButton inviteButton = card.getInviteButton();
        TripsInviteButtonViewModel tripsInviteButtonViewModel = inviteButton != null ? TripsSDUIExtensionsKt.toTripsInviteButtonViewModel(inviteButton, this.clickListenerFactory, this.iconFactory) : null;
        List<SDUIEnrichedSecondary> enrichedSecondaries = card.getEnrichedSecondaries();
        if (enrichedSecondaries != null) {
            List<SDUIEnrichedSecondary> list2 = enrichedSecondaries;
            arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it5 = list2.iterator();
            while (it5.hasNext()) {
                arrayList2.add(TripsSDUIExtensionsKt.toEGTripsGraphicTextViewModel((SDUIEnrichedSecondary) it5.next(), this.iconFactory));
                tripsInviteButtonViewModel = tripsInviteButtonViewModel;
            }
        } else {
            arrayList2 = null;
        }
        TripsInviteButtonViewModel tripsInviteButtonViewModel2 = tripsInviteButtonViewModel;
        SDUILayoutTheme layoutTheme = card.getLayoutTheme();
        EnumC24123c eGLayoutTheme = layoutTheme != null ? TripsSDUIExtensionsKt.toEGLayoutTheme(layoutTheme) : null;
        SDUILayoutTheme containerTheme = card.getContainerTheme();
        return new AbstractC36062d.FullBleedImage(new TripsFullBleedImageCardViewModel(urlHolder, primary2, strE0, arrayList3, z15, impressionAnalytics, z16, contentDescription, eGClickListenerCreate, arrayList, tripsViewContentItemPrimary, resIdHolderCreate2, tripsInviteButtonViewModel2, arrayList2, eGLayoutTheme, containerTheme != null ? TripsSDUIExtensionsKt.toEGLayoutTheme(containerTheme) : null));
    }
}
