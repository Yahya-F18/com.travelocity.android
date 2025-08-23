package com.expedia.bookings.engagement.home;

import com.expedia.bookings.androidcommon.uilistitem.SweepstakesBannerItem;
import kotlin.Metadata;
import l12.C42733d;
import p353jl.SweepstakesBannerQuery;

/* compiled from: SweepstakesItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/engagement/home/SweepstakesItemFactoryImpl;", "Lcom/expedia/bookings/engagement/home/SweepstakesItemFactory;", "<init>", "()V", "Ljl/c$d;", "data", "Lcom/expedia/bookings/androidcommon/uilistitem/SweepstakesBannerItem;", "createSweepstakesItem", "(Ljl/c$d;)Lcom/expedia/bookings/androidcommon/uilistitem/SweepstakesBannerItem;", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SweepstakesItemFactoryImpl implements SweepstakesItemFactory {
    public static final int $stable = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.bookings.engagement.home.SweepstakesItemFactory
    public SweepstakesBannerItem createSweepstakesItem(SweepstakesBannerQuery.Data data) {
        String str = null;
        Object[] objArr = 0;
        if (data != null) {
            return new SweepstakesBannerItem(str, C42733d.m134654a(data), 1, objArr == true ? 1 : 0);
        }
        return null;
    }
}
