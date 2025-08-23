package at1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import zs1.InterfaceC88499a;

/* compiled from: ClickstreamEventTracker.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lat1/b;", "", "Ltz2/v;", "tracking", "Lat1/a;", "clickstreamEventFactory", "<init>", "(Ltz2/v;Lat1/a;)V", "Lzs1/a;", "analyticsEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzs1/a;)V", "Ltz2/v;", "b", "Lat1/a;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: at1.b */
/* loaded from: classes18.dex */
public final class C5389b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC5388a clickstreamEventFactory;

    public C5389b(@NotNull InterfaceC74590v tracking, @NotNull AbstractC5388a clickstreamEventFactory) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(clickstreamEventFactory, "clickstreamEventFactory");
        this.tracking = tracking;
        this.clickstreamEventFactory = clickstreamEventFactory;
    }

    /* renamed from: a */
    public void m25083a(InterfaceC88499a analyticsEvent) {
        Event eventMo25082a = analyticsEvent != null ? this.clickstreamEventFactory.mo25082a(analyticsEvent) : null;
        if (eventMo25082a != null) {
            InterfaceC74590v.a.m234668b(this.tracking, eventMo25082a, null, 2, null);
        }
    }
}
