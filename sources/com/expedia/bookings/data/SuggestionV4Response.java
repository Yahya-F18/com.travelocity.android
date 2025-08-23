package com.expedia.bookings.data;

import java.util.List;
import np3.InterfaceC55851c;

/* loaded from: classes4.dex */
public class SuggestionV4Response {

    @InterfaceC55851c("q")
    public String query;

    @InterfaceC55851c("rid")
    public String requestId;

    @InterfaceC55851c("rc")
    public ReturnCode returnCode;

    @InterfaceC55851c("sr")
    public List<SuggestionV4> suggestions;

    public enum ReturnCode {
        OK,
        ZERO_RESULTS,
        GOOGLE_AUTOCOMPLETE
    }
}
