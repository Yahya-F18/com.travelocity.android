package com.expedia.p148vm;

import android.content.Context;
import android.view.View;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringTemplate;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.utils.graphics.ArrowXDrawableUtil;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.bookings.widget.ExpandableCardView;
import com.expedia.hotels.C15181R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntProgression;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: CheckoutToolbarViewModel.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u00020\u00102\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u000bJ\u001b\u0010\u0015\u001a\u0004\u0018\u00010\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\u001b\u0010\u000bJ%\u0010\u001f\u001a\u00020\t2\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00062\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\"R%\u0010%\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\t0\t0#8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R%\u0010)\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\t0\t0#8\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R%\u0010+\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\t0\t0#8\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(R%\u0010-\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\u00100\u00100#8\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b.\u0010(R%\u0010/\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\u00100\u00100#8\u0006¢\u0006\f\n\u0004\b/\u0010&\u001a\u0004\b0\u0010(R%\u00101\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\u00100\u00100#8\u0006¢\u0006\f\n\u0004\b1\u0010&\u001a\u0004\b2\u0010(R%\u00104\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u000103030#8\u0006¢\u0006\f\n\u0004\b4\u0010&\u001a\u0004\b5\u0010(R%\u00107\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u000106060#8\u0006¢\u0006\f\n\u0004\b7\u0010&\u001a\u0004\b8\u0010(R%\u0010:\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u000109090#8\u0006¢\u0006\f\n\u0004\b:\u0010&\u001a\u0004\b;\u0010(R%\u0010<\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\t0\t0#8\u0006¢\u0006\f\n\u0004\b<\u0010&\u001a\u0004\b=\u0010(R%\u0010>\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\u00100\u00100#8\u0006¢\u0006\f\n\u0004\b>\u0010&\u001a\u0004\b?\u0010(R%\u0010@\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u000103030#8\u0006¢\u0006\f\n\u0004\b@\u0010&\u001a\u0004\bA\u0010(R1\u0010D\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u000203 $*\n\u0012\u0004\u0012\u000203\u0018\u00010C0C0B8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR%\u0010H\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u000103030#8\u0006¢\u0006\f\n\u0004\bH\u0010&\u001a\u0004\bI\u0010(R%\u0010K\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010J0J0#8\u0006¢\u0006\f\n\u0004\bK\u0010&\u001a\u0004\bL\u0010(R%\u0010M\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u000103030#8\u0006¢\u0006\f\n\u0004\bM\u0010&\u001a\u0004\bN\u0010(R\u0014\u0010P\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006R"}, m122960d2 = {"Lcom/expedia/vm/CheckoutToolbarViewModel;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "Lcom/expedia/bookings/data/SuggestionV4;", "regionNamesOptional", "", "getStartAndEndAirport", "(Ljava/util/List;)Ljava/lang/String;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "getNextAirport", "(Ljava/util/List;I)Ljava/lang/String;", "", "isContinuousTrip", "(Ljava/util/List;I)Z", "getFirstMDLegAirports", "regionName", "getAirportCode", "(Lcom/expedia/bookings/data/SuggestionV4;)Ljava/lang/String;", "", "menuButtonTitle", "onMenuItemClicked", "(Ljava/lang/CharSequence;)Z", "getFlightTitleForMD", "Lorg/joda/time/LocalDate;", "dates", "numTravelers", "getSubtitleForMD", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lvt3/b;", "kotlin.jvm.PlatformType", "toolbarTitle", "Lvt3/b;", "getToolbarTitle", "()Lvt3/b;", "toolbarSubtitle", "getToolbarSubtitle", "menuTitle", "getMenuTitle", "showDone", "getShowDone", "enableMenuItem", "getEnableMenuItem", "menuVisibility", "getMenuVisibility", "", "visibleMenuWithTitleDone", "getVisibleMenuWithTitleDone", "Landroid/view/View;", "currentFocus", "getCurrentFocus", "Lcom/expedia/bookings/utils/graphics/ArrowXDrawableUtil$ArrowDrawableType;", "toolbarNavIcon", "getToolbarNavIcon", "toolbarNavIconContentDesc", "getToolbarNavIconContentDesc", "showCenterContentVisibility", "getShowCenterContentVisibility", "nextClicked", "getNextClicked", "Lvt3/a;", "Lkotlin/Function0;", "doneClickedMethod", "Lvt3/a;", "getDoneClickedMethod", "()Lvt3/a;", "overflowClicked", "getOverflowClicked", "Lcom/expedia/bookings/widget/ExpandableCardView;", "expanded", "getExpanded", "closed", "getClosed", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class CheckoutToolbarViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> closed;

    @NotNull
    private final Context context;

    @NotNull
    private final C78332b<View> currentFocus;

    @NotNull
    private final C78331a<Function0<Unit>> doneClickedMethod;

    @NotNull
    private final C78332b<Boolean> enableMenuItem;

    @NotNull
    private final C78332b<ExpandableCardView> expanded;

    @NotNull
    private final C78332b<String> menuTitle;

    @NotNull
    private final C78332b<Boolean> menuVisibility;

    @NotNull
    private final C78332b<Unit> nextClicked;

    @NotNull
    private final C78332b<Unit> overflowClicked;

    @NotNull
    private final C78332b<Boolean> showCenterContentVisibility;

    @NotNull
    private final C78332b<Boolean> showDone;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78332b<ArrowXDrawableUtil.ArrowDrawableType> toolbarNavIcon;

    @NotNull
    private final C78332b<String> toolbarNavIconContentDesc;

    @NotNull
    private final C78332b<String> toolbarSubtitle;

    @NotNull
    private final C78332b<String> toolbarTitle;

    @NotNull
    private final C78332b<Unit> visibleMenuWithTitleDone;

    public CheckoutToolbarViewModel(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.toolbarTitle = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.toolbarSubtitle = c78332bM246056c2;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.menuTitle = c78332bM246056c3;
        C78332b<Boolean> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.showDone = c78332bM246056c4;
        C78332b<Boolean> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.enableMenuItem = c78332bM246056c5;
        C78332b<Boolean> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.menuVisibility = c78332bM246056c6;
        C78332b<Unit> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.visibleMenuWithTitleDone = c78332bM246056c7;
        C78332b<View> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.currentFocus = c78332bM246056c8;
        C78332b<ArrowXDrawableUtil.ArrowDrawableType> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.toolbarNavIcon = c78332bM246056c9;
        C78332b<String> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.toolbarNavIconContentDesc = c78332bM246056c10;
        C78332b<Boolean> c78332bM246056c11 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c11, "create(...)");
        this.showCenterContentVisibility = c78332bM246056c11;
        C78332b<Unit> c78332bM246056c12 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c12, "create(...)");
        this.nextClicked = c78332bM246056c12;
        C78331a<Function0<Unit>> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.doneClickedMethod = c78331aM246046c;
        C78332b<Unit> c78332bM246056c13 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c13, "create(...)");
        this.overflowClicked = c78332bM246056c13;
        C78332b<ExpandableCardView> c78332bM246056c14 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c14, "create(...)");
        this.expanded = c78332bM246056c14;
        C78332b<Unit> c78332bM246056c15 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c15, "create(...)");
        this.closed = c78332bM246056c15;
        this.stringSource = new StringProvider(context);
        c78332bM246056c14.map(new InterfaceC88525o() { // from class: com.expedia.vm.CheckoutToolbarViewModel.1
            @Override // zs3.InterfaceC88525o
            public final String apply(ExpandableCardView expandableCardView) {
                return expandableCardView.getMenuButtonTitle();
            }
        }).subscribe(c78332bM246056c3);
        c78332bM246056c4.subscribe(new InterfaceC88517g() { // from class: com.expedia.vm.CheckoutToolbarViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                CheckoutToolbarViewModel.this.getMenuTitle().onNext(CheckoutToolbarViewModel.this.getContext().getString(bool.booleanValue() ? C10001R.string.done : C9869R.string.next));
            }
        });
    }

    private final String getAirportCode(SuggestionV4 regionName) {
        SuggestionV4.HierarchyInfo hierarchyInfo;
        SuggestionV4.Airport airport;
        if (regionName == null || (hierarchyInfo = regionName.hierarchyInfo) == null || (airport = hierarchyInfo.airport) == null) {
            return null;
        }
        return airport.airportCode;
    }

    private final String getFirstMDLegAirports(List<? extends SuggestionV4> regionNamesOptional) {
        return getAirportCode(regionNamesOptional.get(0)) + " > " + getAirportCode(regionNamesOptional.get(1));
    }

    private final String getNextAirport(List<? extends SuggestionV4> regionNamesOptional, int index) {
        return " > " + getAirportCode(regionNamesOptional.get(index + 1));
    }

    private final String getStartAndEndAirport(List<? extends SuggestionV4> regionNamesOptional) {
        return getAirportCode(regionNamesOptional.get(0)) + " >> " + getAirportCode(regionNamesOptional.get(regionNamesOptional.size() - 1));
    }

    private final boolean isContinuousTrip(List<? extends SuggestionV4> regionNamesOptional, int index) {
        return Intrinsics.m123810e(getAirportCode(regionNamesOptional.get(index - 1)), getAirportCode(regionNamesOptional.get(index)));
    }

    @NotNull
    public final C78332b<Unit> getClosed() {
        return this.closed;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final C78332b<View> getCurrentFocus() {
        return this.currentFocus;
    }

    @NotNull
    public final C78331a<Function0<Unit>> getDoneClickedMethod() {
        return this.doneClickedMethod;
    }

    @NotNull
    public final C78332b<Boolean> getEnableMenuItem() {
        return this.enableMenuItem;
    }

    @NotNull
    public final C78332b<ExpandableCardView> getExpanded() {
        return this.expanded;
    }

    @NotNull
    public final String getFlightTitleForMD(@NotNull List<? extends SuggestionV4> regionNamesOptional) {
        Intrinsics.checkNotNullParameter(regionNamesOptional, "regionNamesOptional");
        String firstMDLegAirports = getFirstMDLegAirports(regionNamesOptional);
        IntProgression intProgressionM123964B = C41123b.m123964B(C41123b.m123966D(2, regionNamesOptional.size()), 2);
        int first = intProgressionM123964B.getFirst();
        int last = intProgressionM123964B.getLast();
        int step = intProgressionM123964B.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return firstMDLegAirports;
        }
        while (isContinuousTrip(regionNamesOptional, first)) {
            firstMDLegAirports = firstMDLegAirports + getNextAirport(regionNamesOptional, first);
            if (first == last) {
                return firstMDLegAirports;
            }
            first += step;
        }
        return getStartAndEndAirport(regionNamesOptional);
    }

    @NotNull
    public final C78332b<String> getMenuTitle() {
        return this.menuTitle;
    }

    @NotNull
    public final C78332b<Boolean> getMenuVisibility() {
        return this.menuVisibility;
    }

    @NotNull
    public final C78332b<Unit> getNextClicked() {
        return this.nextClicked;
    }

    @NotNull
    public final C78332b<Unit> getOverflowClicked() {
        return this.overflowClicked;
    }

    @NotNull
    public final C78332b<Boolean> getShowCenterContentVisibility() {
        return this.showCenterContentVisibility;
    }

    @NotNull
    public final C78332b<Boolean> getShowDone() {
        return this.showDone;
    }

    @NotNull
    public final String getSubtitleForMD(@NotNull List<LocalDate> dates, int numTravelers) {
        Intrinsics.checkNotNullParameter(dates, "dates");
        String strFetchQuantityString = this.stringSource.fetchQuantityString(C9869R.plurals.number_of_travelers_TEMPLATE, numTravelers, Integer.valueOf(numTravelers));
        StringTemplate stringTemplateTemplate = this.stringSource.template(C15181R.string.start_dash_end_date_range_with_guests_TEMPLATE);
        LocalDate localDate = dates.get(0);
        Intrinsics.m123812g(localDate);
        StringTemplate stringTemplatePut = stringTemplateTemplate.put("startdate", LocaleBasedDateFormatUtils.localDateTodMMM(localDate));
        LocalDate localDate2 = dates.get(1);
        Intrinsics.m123812g(localDate2);
        return stringTemplatePut.put("enddate", LocaleBasedDateFormatUtils.localDateTodMMM(localDate2)).put("guests", strFetchQuantityString).format().toString();
    }

    @NotNull
    public final C78332b<ArrowXDrawableUtil.ArrowDrawableType> getToolbarNavIcon() {
        return this.toolbarNavIcon;
    }

    @NotNull
    public final C78332b<String> getToolbarNavIconContentDesc() {
        return this.toolbarNavIconContentDesc;
    }

    @NotNull
    public final C78332b<String> getToolbarSubtitle() {
        return this.toolbarSubtitle;
    }

    @NotNull
    public final C78332b<String> getToolbarTitle() {
        return this.toolbarTitle;
    }

    @NotNull
    public final C78332b<Unit> getVisibleMenuWithTitleDone() {
        return this.visibleMenuWithTitleDone;
    }

    public final boolean onMenuItemClicked(@NotNull CharSequence menuButtonTitle) {
        Function0<Unit> function0M246049e;
        Intrinsics.checkNotNullParameter(menuButtonTitle, "menuButtonTitle");
        if (Intrinsics.m123810e(menuButtonTitle, this.context.getString(C9869R.string.next))) {
            this.nextClicked.onNext(Unit.f159932a);
            return true;
        }
        if ((!Intrinsics.m123810e(menuButtonTitle, this.context.getString(C10001R.string.done)) && !Intrinsics.m123810e(menuButtonTitle, this.context.getString(C9869R.string.coupon_apply_button)) && !Intrinsics.m123810e(menuButtonTitle, this.context.getString(C9869R.string.coupon_submit_button))) || (function0M246049e = this.doneClickedMethod.m246049e()) == null) {
            return true;
        }
        function0M246049e.invoke();
        return true;
    }
}
