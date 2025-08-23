package com.expedia.flights.results.sponsoredContent;

import kotlin.Metadata;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.SponsoredContentTargetingInput;
import md0.wl3;
import z20.SponsoredContentDate;
import z20.SponsoredContentPlacement;

/* compiled from: SponsoredContentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lz20/w2$c;", "sponsoredContentContext", "Lma/w0;", "Lmd0/fm3;", "getSponsoredContentTargeting", "(Lz20/w2$c;)Lma/w0;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SponsoredContentViewModelImplKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC46506w0<SponsoredContentTargetingInput> getSponsoredContentTargeting(SponsoredContentPlacement.SponsoredContentContext sponsoredContentContext) {
        SponsoredContentPlacement.DateStart dateStart;
        SponsoredContentDate sponsoredContentDate;
        SponsoredContentPlacement.DateEnd dateEnd;
        SponsoredContentDate sponsoredContentDate2;
        if (sponsoredContentContext.getTargeting() == null) {
            return AbstractC46506w0.INSTANCE.m146517a();
        }
        SponsoredContentPlacement.Targeting targeting = sponsoredContentContext.getTargeting();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return companion.m146518b(new SponsoredContentTargetingInput(companion.m146519c(targeting != null ? targeting.getAdults() : null), null, companion.m146519c((targeting == null || (dateEnd = targeting.getDateEnd()) == null || (sponsoredContentDate2 = dateEnd.getSponsoredContentDate()) == null) ? null : new DateInput(sponsoredContentDate2.getDay(), sponsoredContentDate2.getMonth(), sponsoredContentDate2.getYear())), companion.m146519c((targeting == null || (dateStart = targeting.getDateStart()) == null || (sponsoredContentDate = dateStart.getSponsoredContentDate()) == null) ? null : new DateInput(sponsoredContentDate.getDay(), sponsoredContentDate.getMonth(), sponsoredContentDate.getYear())), companion.m146519c(targeting != null ? targeting.getDestination() : null), companion.m146519c(targeting != null ? targeting.getKids() : null), companion.m146519c(wl3.f205496h), companion.m146519c(targeting != null ? targeting.getOrigin() : null), 2, null));
    }
}
