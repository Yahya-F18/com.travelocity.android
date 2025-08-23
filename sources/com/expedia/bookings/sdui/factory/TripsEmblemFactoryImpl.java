package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIMark;
import com.expedia.bookings.data.sdui.SDUITripsBadge;
import com.expedia.bookings.data.sdui.SDUITripsEGDSBadge;
import com.expedia.bookings.data.sdui.SDUITripsEmblem;
import com.expedia.bookings.data.sdui.SDUIUri;
import com.expedia.bookings.sdui.TripsBadgeViewModel;
import com.expedia.bookings.sdui.TripsEGDSBadgeViewModel;
import com.expedia.bookings.sdui.TripsMarkViewModel;
import com.expedia.bookings.sdui.extensions.TripsSDUIExtensionsKt;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsEmblemFactory.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsEmblemFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsEmblemFactory;", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "resourceFinder", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;)V", "Lcom/expedia/bookings/data/sdui/SDUIMark;", "mark", "Lj23/d;", "createMark", "(Lcom/expedia/bookings/data/sdui/SDUIMark;)Lj23/d;", "Lcom/expedia/bookings/data/sdui/SDUITripsBadge;", "badge", "createBadge", "(Lcom/expedia/bookings/data/sdui/SDUITripsBadge;)Lj23/d;", "Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadge;", "createEGDSBadge", "(Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadge;)Lj23/d;", "Lcom/expedia/bookings/data/sdui/SDUITripsEmblem;", "emblem", "create", "(Lcom/expedia/bookings/data/sdui/SDUITripsEmblem;)Lj23/d;", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsEmblemFactoryImpl implements TripsEmblemFactory {
    public static final int $stable = 8;

    @NotNull
    private final ResourceFinder resourceFinder;

    public TripsEmblemFactoryImpl(@NotNull ResourceFinder resourceFinder) {
        Intrinsics.checkNotNullParameter(resourceFinder, "resourceFinder");
        this.resourceFinder = resourceFinder;
    }

    private final AbstractC36062d<?> createBadge(SDUITripsBadge badge) {
        return new AbstractC36062d.EGBadge(new TripsBadgeViewModel(TripsSDUIExtensionsKt.toBadge(badge, this.resourceFinder)));
    }

    private final AbstractC36062d<?> createEGDSBadge(SDUITripsEGDSBadge badge) {
        return new AbstractC36062d.EGDSBadge(new TripsEGDSBadgeViewModel(TripsSDUIExtensionsKt.toEGDSBadgeInfo(badge, this.resourceFinder)));
    }

    private final AbstractC36062d<?> createMark(SDUIMark mark) {
        DrawableResource urlHolder;
        Integer drawableResId = this.resourceFinder.getDrawableResId(mark.getToken());
        if (drawableResId != null) {
            urlHolder = new DrawableResource.ResIdHolder(drawableResId.intValue(), mark.getDescription(), true);
        } else if (mark.getUrl() != null) {
            SDUIUri.Http url = mark.getUrl();
            Intrinsics.m123812g(url);
            urlHolder = new DrawableResource.UrlHolder(url.getValue(), mark.getDescription(), false, 4, null);
        } else {
            urlHolder = null;
        }
        if (urlHolder != null) {
            return new AbstractC36062d.EGMark(new TripsMarkViewModel(urlHolder));
        }
        return null;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsEmblemFactory
    public AbstractC36062d<?> create(@NotNull SDUITripsEmblem emblem) {
        Intrinsics.checkNotNullParameter(emblem, "emblem");
        if (emblem instanceof SDUIMark) {
            return createMark((SDUIMark) emblem);
        }
        if (emblem instanceof SDUITripsBadge) {
            return createBadge((SDUITripsBadge) emblem);
        }
        if (emblem instanceof SDUITripsEGDSBadge) {
            return createEGDSBadge((SDUITripsEGDSBadge) emblem);
        }
        throw new NoWhenBranchMatchedException();
    }
}
