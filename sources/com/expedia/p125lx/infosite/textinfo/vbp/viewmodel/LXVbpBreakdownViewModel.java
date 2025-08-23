package com.expedia.p125lx.infosite.textinfo.vbp.viewmodel;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.ApiDateUtils;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.textinfo.vbp.VbpBreakdownInfo;
import com.expedia.p125lx.infosite.textinfo.vbp.VbpPriceBreakdownInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: LXVbpBreakdownViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R%\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00130\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R%\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\b0\b0\u00128\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R%\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\b0\b0\u00128\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R1\u0010\u001f\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u001e \u0014*\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d0\u001d0\u00128\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u0018¨\u0006!"}, m122960d2 = {"Lcom/expedia/lx/infosite/textinfo/vbp/viewmodel/LXVbpBreakdownViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "", "selectedTicket", "", "getFormattedTicketCount", "(I)Ljava/lang/String;", "perTicketPrice", "formattedTicketCount", "getPriceRowContDesc", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lvt3/b;", "Lcom/expedia/lx/infosite/textinfo/vbp/VbpBreakdownInfo;", "kotlin.jvm.PlatformType", "vbpBreakdownInfoStream", "Lvt3/b;", "getVbpBreakdownInfoStream", "()Lvt3/b;", "titleStream", "getTitleStream", "dateStream", "getDateStream", "", "Lcom/expedia/lx/infosite/textinfo/vbp/VbpPriceBreakdownInfo;", "priceBreakdownStream", "getPriceBreakdownStream", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXVbpBreakdownViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> dateStream;

    @NotNull
    private final C78332b<List<VbpPriceBreakdownInfo>> priceBreakdownStream;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78332b<String> titleStream;

    @NotNull
    private final C78332b<VbpBreakdownInfo> vbpBreakdownInfoStream;

    public LXVbpBreakdownViewModel(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
        C78332b<VbpBreakdownInfo> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.vbpBreakdownInfoStream = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.titleStream = c78332bM246056c2;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.dateStream = c78332bM246056c3;
        C78332b<List<VbpPriceBreakdownInfo>> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.priceBreakdownStream = c78332bM246056c4;
        c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.textinfo.vbp.viewmodel.LXVbpBreakdownViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(VbpBreakdownInfo vbpBreakdownInfo) {
                LXVbpBreakdownViewModel.this.getTitleStream().onNext(vbpBreakdownInfo.getTitle());
                LXVbpBreakdownViewModel.this.getPriceBreakdownStream().onNext(vbpBreakdownInfo.getPrices());
                DateTime dateTimeYyyyMMddHHmmssToDateTime = ApiDateUtils.yyyyMMddHHmmssToDateTime(vbpBreakdownInfo.getDate());
                C78332b<String> dateStream = LXVbpBreakdownViewModel.this.getDateStream();
                Intrinsics.m123812g(dateTimeYyyyMMddHHmmssToDateTime);
                dateStream.onNext(LocaleBasedDateFormatUtils.dateTimeToEEEdMMMM(dateTimeYyyyMMddHHmmssToDateTime));
            }
        });
    }

    @NotNull
    public final C78332b<String> getDateStream() {
        return this.dateStream;
    }

    @NotNull
    public final String getFormattedTicketCount(int selectedTicket) {
        return this.stringSource.template(C16007R.plurals.number_of_tickets_TEMPLATE, selectedTicket).arg(0, Integer.valueOf(selectedTicket)).format().toString();
    }

    @NotNull
    public final C78332b<List<VbpPriceBreakdownInfo>> getPriceBreakdownStream() {
        return this.priceBreakdownStream;
    }

    @NotNull
    public final String getPriceRowContDesc(@NotNull String perTicketPrice, @NotNull String formattedTicketCount) {
        Intrinsics.checkNotNullParameter(perTicketPrice, "perTicketPrice");
        Intrinsics.checkNotNullParameter(formattedTicketCount, "formattedTicketCount");
        return this.stringSource.template(C16007R.string.vbp_price_breakdown_per_traveler_TEMPLATE).put(AppsFlyerConstants.PRICE, perTicketPrice).put("ticket_count", formattedTicketCount).format().toString();
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final C78332b<String> getTitleStream() {
        return this.titleStream;
    }

    @NotNull
    public final C78332b<VbpBreakdownInfo> getVbpBreakdownInfoStream() {
        return this.vbpBreakdownInfoStream;
    }
}
