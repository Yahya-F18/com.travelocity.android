package com.expedia.packages.common.udp.handler.flight;

import kotlin.Metadata;
import p415lq.FlightsDetailsAndFaresDialog;
import p714wr.FlightsDetailsAndFaresPresentation;

/* compiled from: ChangeFareInteractionHandler.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lwr/k6;", "Llq/p4;", "toDialogData", "(Lwr/k6;)Llq/p4;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ChangeFareInteractionHandlerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightsDetailsAndFaresDialog toDialogData(FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation) {
        return flightsDetailsAndFaresPresentation.getFlightsFaresWrapper().getFlightsDetailsAndFaresDialogSheet().getDialog().getFlightsDetailsAndFaresDialog();
    }
}
