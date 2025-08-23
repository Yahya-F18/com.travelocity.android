package cz1;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cz0.ErrorMessageButtonSelected;
import cz0.Event;
import cz0.Experience;
import ez0.C26121a;
import ez0.ErrorMessagePresented;
import j11.GetEstimateSelected;
import kb1.SearchLocationOpened;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kw0.ChangeSearchParamtersSelected;
import org.jetbrains.annotations.NotNull;
import r21.InfoIconSelected;
import sv0.CalendarClosed;
import sv0.Identifiers;
import tv0.CalendarDateSelected;
import tz2.InterfaceC74590v;
import vb1.SeeOptionsSelected;
import xv0.CalendarOpened;
import yc1.TripCostEstimatePresented;
import zc1.TripCostEstimatorPresented;

/* compiled from: TCETrackingHelper.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\b\u0010\u0005\u001a\u001b\u0010\t\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\u0005\u001a\u001b\u0010\n\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u0005\u001a\u001b\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\u0005\u001a\u001b\u0010\f\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\u0005\u001a\u001b\u0010\r\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\r\u0010\u0005\u001a\u001b\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000e\u0010\u0005\u001a\u001b\u0010\u000f\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000f\u0010\u0005\u001a\u001b\u0010\u0010\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0010\u0010\u0005¨\u0006\u0011"}, m122960d2 = {"Ltz2/v;", "", "payload", "", PhoneLaunchActivity.TAG, "(Ltz2/v;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "i", "g", "k", "d", "j", "e", "l", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cz1.b */
/* loaded from: classes18.dex */
public final class C21008b {
    /* renamed from: a */
    public static final void m61555a(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(new ErrorMessageButtonSelected(new Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), Experience.INSTANCE.m61551a("Travel Guides").m61550a()), str);
    }

    /* renamed from: b */
    public static final void m61556b(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(new ErrorMessagePresented(new ez0.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), ez0.Experience.INSTANCE.m77436a("Travel Guides").m77435a(), new C26121a[0]), str);
    }

    /* renamed from: c */
    public static final void m61557c(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(new TripCostEstimatePresented(new yc1.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), yc1.Experience.INSTANCE.m267834a("Travel Guides").m267833a()), str);
    }

    /* renamed from: d */
    public static final void m61558d(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(new GetEstimateSelected(new j11.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), j11.Experience.INSTANCE.m107603a("Travel Guides").m107602a()), str);
    }

    /* renamed from: e */
    public static final void m61559e(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(new InfoIconSelected(new r21.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), r21.Experience.INSTANCE.m198016a("Travel Guides").m198015a()), str);
    }

    /* renamed from: f */
    public static final void m61560f(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(new TripCostEstimatorPresented(new zc1.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), zc1.Experience.INSTANCE.m273385a("Travel Guides").m273384a()), str);
    }

    /* renamed from: g */
    public static final void m61561g(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(new CalendarClosed(new sv0.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new Identifiers(null, null, 3, null), sv0.Experience.INSTANCE.m217979a("Travel Guides").m217978a()), str);
    }

    /* renamed from: h */
    public static final void m61562h(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(new CalendarOpened(new xv0.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new xv0.Identifiers(null, null, 3, null), xv0.Experience.INSTANCE.m264387a("Travel Guides").m264386a()), str);
    }

    /* renamed from: i */
    public static final void m61563i(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(new CalendarDateSelected(new tv0.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new tv0.Identifiers(null, null, 3, null), tv0.Experience.INSTANCE.m233877a("Travel Guides").m233876a()), str);
    }

    /* renamed from: j */
    public static final void m61564j(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(new SeeOptionsSelected(new vb1.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), vb1.Experience.INSTANCE.m243273a("Travel Guides").m243272a()), str);
    }

    /* renamed from: k */
    public static final void m61565k(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(new ChangeSearchParamtersSelected(new kw0.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), kw0.Experience.INSTANCE.m133250a("Travel Guides").m133249a()), str);
    }

    /* renamed from: l */
    public static final void m61566l(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(new SearchLocationOpened(new kb1.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), kb1.Experience.INSTANCE.m116579a("Travel Guides").m116578a()), str);
    }
}
