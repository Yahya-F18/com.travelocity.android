package com.expedia.p148vm;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringTemplate;
import com.expedia.bookings.extensions.ObservableOld;
import com.expedia.bookings.utils.DateRangeUtils;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: BaseCheckoutOverviewViewModel.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R%\u0010\t\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR=\u0010\u000e\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007 \b*\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r0\r0\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR%\u0010\u0010\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0011\u0010\fR%\u0010\u0013\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00120\u00120\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0014\u0010\fR%\u0010\u0016\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R%\u0010\u001a\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00158\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R%\u0010\u001c\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00158\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R%\u0010\u001e\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00158\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R1\u0010!\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0007 \b*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010 0 0\u00158\u0006¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019R%\u0010#\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00120\u00120\u00158\u0006¢\u0006\f\n\u0004\b#\u0010\u0017\u001a\u0004\b$\u0010\u0019R%\u0010%\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00158\u0006¢\u0006\f\n\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\u0019R%\u0010'\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00158\u0006¢\u0006\f\n\u0004\b'\u0010\u0017\u001a\u0004\b(\u0010\u0019¨\u0006)"}, m122960d2 = {"Lcom/expedia/vm/BaseCheckoutOverviewViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lvt3/b;", "", "kotlin.jvm.PlatformType", "city", "Lvt3/b;", "getCity", "()Lvt3/b;", "Lkotlin/Pair;", "checkInAndCheckOutDate", "getCheckInAndCheckOutDate", "checkInWithoutCheckoutDate", "getCheckInWithoutCheckoutDate", "", "guests", "getGuests", "Lvt3/a;", "cityTitle", "Lvt3/a;", "getCityTitle", "()Lvt3/a;", "datesTitle", "getDatesTitle", "datesTitleContDesc", "getDatesTitleContDesc", "travelersTitle", "getTravelersTitle", "", "url", "getUrl", "placeHolderDrawable", "getPlaceHolderDrawable", "subTitleText", "getSubTitleText", "subTitleContDesc", "getSubTitleContDesc", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public class BaseCheckoutOverviewViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Pair<String, String>> checkInAndCheckOutDate;

    @NotNull
    private final C78332b<String> checkInWithoutCheckoutDate;

    @NotNull
    private final C78332b<String> city;

    @NotNull
    private final C78331a<String> cityTitle;

    @NotNull
    private final C78331a<String> datesTitle;

    @NotNull
    private final C78331a<String> datesTitleContDesc;

    @NotNull
    private final C78332b<Integer> guests;

    @NotNull
    private final C78331a<Integer> placeHolderDrawable;

    @NotNull
    private final C78331a<String> subTitleContDesc;

    @NotNull
    private final C78331a<String> subTitleText;

    @NotNull
    private final C78331a<String> travelersTitle;

    @NotNull
    private final C78331a<List<String>> url;

    public BaseCheckoutOverviewViewModel(@NotNull final StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.city = c78332bM246056c;
        C78332b<Pair<String, String>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.checkInAndCheckOutDate = c78332bM246056c2;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.checkInWithoutCheckoutDate = c78332bM246056c3;
        C78332b<Integer> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.guests = c78332bM246056c4;
        C78331a<String> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.cityTitle = c78331aM246046c;
        C78331a<String> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.datesTitle = c78331aM246046c2;
        C78331a<String> c78331aM246046c3 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c3, "create(...)");
        this.datesTitleContDesc = c78331aM246046c3;
        C78331a<String> c78331aM246046c4 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c4, "create(...)");
        this.travelersTitle = c78331aM246046c4;
        C78331a<List<String>> c78331aM246046c5 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c5, "create(...)");
        this.url = c78331aM246046c5;
        C78331a<Integer> c78331aM246046c6 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c6, "create(...)");
        this.placeHolderDrawable = c78331aM246046c6;
        C78331a<String> c78331aM246046c7 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c7, "create(...)");
        this.subTitleText = c78331aM246046c7;
        C78331a<String> c78331aM246046c8 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c8, "create(...)");
        this.subTitleContDesc = c78331aM246046c8;
        c78332bM246056c.subscribe(c78331aM246046c);
        c78332bM246056c2.subscribe(new InterfaceC88517g() { // from class: com.expedia.vm.BaseCheckoutOverviewViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<String, String> pair) {
                String strM122967a = pair.m122967a();
                String strM122968b = pair.m122968b();
                BaseCheckoutOverviewViewModel.this.getDatesTitle().onNext(DateRangeUtils.formatPackageDateRange(stringSource, strM122967a, strM122968b));
                BaseCheckoutOverviewViewModel.this.getDatesTitleContDesc().onNext(DateRangeUtils.formatPackageDateRangeContDesc(stringSource, strM122967a, strM122968b));
            }
        });
        c78332bM246056c3.subscribe(new InterfaceC88517g() { // from class: com.expedia.vm.BaseCheckoutOverviewViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                String strYyyyMMddStringToEEEMMMddyyyy = LocaleBasedDateFormatUtils.yyyyMMddStringToEEEMMMddyyyy(str);
                BaseCheckoutOverviewViewModel.this.getDatesTitle().onNext(strYyyyMMddStringToEEEMMMddyyyy);
                BaseCheckoutOverviewViewModel.this.getDatesTitleContDesc().onNext(strYyyyMMddStringToEEEMMMddyyyy);
            }
        });
        c78332bM246056c4.subscribe(new InterfaceC88517g() { // from class: com.expedia.vm.BaseCheckoutOverviewViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Integer num) {
                StringSource stringSource2 = stringSource;
                int i14 = C9869R.plurals.number_of_travelers_TEMPLATE;
                Intrinsics.m123812g(num);
                this.getTravelersTitle().onNext(stringSource2.fetchQuantityString(i14, num.intValue(), num));
            }
        });
        ObservableOld observableOld = ObservableOld.INSTANCE;
        observableOld.combineLatest(c78331aM246046c2, c78331aM246046c4, new Function2() { // from class: com.expedia.vm.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BaseCheckoutOverviewViewModel._init_$lambda$0(this.f55572d, stringSource, (String) obj, (String) obj2);
            }
        }).subscribe();
        observableOld.combineLatest(c78331aM246046c3, c78331aM246046c4, new Function2() { // from class: com.expedia.vm.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BaseCheckoutOverviewViewModel._init_$lambda$1(this.f55574d, stringSource, (String) obj, (String) obj2);
            }
        }).subscribe();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(BaseCheckoutOverviewViewModel baseCheckoutOverviewViewModel, StringSource stringSource, String str, String str2) {
        C78331a<String> c78331a = baseCheckoutOverviewViewModel.subTitleText;
        StringTemplate stringTemplateTemplate = stringSource.template(C9869R.string.flight_overview_toolbar_TEMPLATE);
        Intrinsics.m123812g(str);
        StringTemplate stringTemplatePut = stringTemplateTemplate.put("date", str);
        Intrinsics.m123812g(str2);
        c78331a.onNext(stringTemplatePut.put("guests", str2).format().toString());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(BaseCheckoutOverviewViewModel baseCheckoutOverviewViewModel, StringSource stringSource, String str, String str2) {
        C78331a<String> c78331a = baseCheckoutOverviewViewModel.subTitleContDesc;
        StringTemplate stringTemplateTemplate = stringSource.template(C9869R.string.flight_overview_toolbar_TEMPLATE);
        Intrinsics.m123812g(str);
        StringTemplate stringTemplatePut = stringTemplateTemplate.put("date", str);
        Intrinsics.m123812g(str2);
        c78331a.onNext(stringTemplatePut.put("guests", str2).format().toString());
        return Unit.f159932a;
    }

    @NotNull
    public final C78332b<Pair<String, String>> getCheckInAndCheckOutDate() {
        return this.checkInAndCheckOutDate;
    }

    @NotNull
    public final C78332b<String> getCheckInWithoutCheckoutDate() {
        return this.checkInWithoutCheckoutDate;
    }

    @NotNull
    public final C78332b<String> getCity() {
        return this.city;
    }

    @NotNull
    public final C78331a<String> getCityTitle() {
        return this.cityTitle;
    }

    @NotNull
    public final C78331a<String> getDatesTitle() {
        return this.datesTitle;
    }

    @NotNull
    public final C78331a<String> getDatesTitleContDesc() {
        return this.datesTitleContDesc;
    }

    @NotNull
    public final C78332b<Integer> getGuests() {
        return this.guests;
    }

    @NotNull
    public final C78331a<Integer> getPlaceHolderDrawable() {
        return this.placeHolderDrawable;
    }

    @NotNull
    public final C78331a<String> getSubTitleContDesc() {
        return this.subTitleContDesc;
    }

    @NotNull
    public final C78331a<String> getSubTitleText() {
        return this.subTitleText;
    }

    @NotNull
    public final C78331a<String> getTravelersTitle() {
        return this.travelersTitle;
    }

    @NotNull
    public final C78331a<List<String>> getUrl() {
        return this.url;
    }
}
