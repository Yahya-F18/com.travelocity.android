package defpackage;

import bd1.AdditionalContext;
import bd1.Event;
import bd1.Experience;
import bd1.Identifiers;
import bd1.TripReviewModuleOpened;
import bd1.UserInterface;
import cd1.TripReviewModulePresented;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import dd1.TripReviewModuleSelected;
import ed1.Booking;
import ed1.EnumC24591e;
import ed1.TripReviewSheetClosed;
import fd1.EnumC26998e;
import fd1.TripReviewSheetOpened;
import gd1.EnumC29355e;
import gd1.TripReviewSheetPresented;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentTripReviewEventProvider.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcd1/d;", "b", "()Lcd1/d;", "", "cardIndex", "Lbd1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Lbd1/e;", "Ldd1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Ldd1/e;", "", "orderId", "Lfd1/f;", "e", "(Ljava/lang/String;)Lfd1/f;", "Led1/f;", "d", "(Ljava/lang/String;)Led1/f;", "Lgd1/f;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Lgd1/f;", "reviews_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h0 */
/* loaded from: classes2.dex */
public final class C31124h0 {
    @NotNull
    /* renamed from: a */
    public static final TripReviewModuleOpened m92803a(int i14) {
        return new TripReviewModuleOpened(new Event(null, null, null, null, "reviewCollection.App.Carousel", null, null, null, 239, null), Identifiers.INSTANCE.m27884a().m27883a(), new Experience("Home", null, 2, null), new AdditionalContext(new UserInterface(Integer.valueOf(i14))));
    }

    @NotNull
    /* renamed from: b */
    public static final TripReviewModulePresented m92804b() {
        return new TripReviewModulePresented.a(new cd1.Event(null, null, null, null, "reviewCollection.App.Carousel", null, null, null, 239, null), cd1.Identifiers.INSTANCE.m32348a().m32347a(), new cd1.Experience("Home", null, 2, null)).m32349a();
    }

    @NotNull
    /* renamed from: c */
    public static final TripReviewModuleSelected m92805c(int i14) {
        return new TripReviewModuleSelected(new dd1.Event(null, null, null, null, "reviewCollection.App.Carousel", null, null, null, 239, null), dd1.Identifiers.INSTANCE.m63523a().m63522a(), new dd1.Experience("Home", null, 2, null), new dd1.AdditionalContext(new dd1.UserInterface(Integer.valueOf(i14))));
    }

    @NotNull
    /* renamed from: d */
    public static final TripReviewSheetClosed m92806d(String str) {
        ed1.Event event = new ed1.Event(null, null, null, null, "reviewCollection.App.Carousel", null, null, null, 239, null);
        ed1.Identifiers identifiersM72655a = ed1.Identifiers.INSTANCE.m72656a().m72655a();
        ed1.Experience experience = new ed1.Experience("Home", null, 2, null);
        if (str == null) {
            str = "";
        }
        return new TripReviewSheetClosed(event, identifiersM72655a, experience, new Booking(str, EnumC24591e.f87645g));
    }

    @NotNull
    /* renamed from: e */
    public static final TripReviewSheetOpened m92807e(String str) {
        fd1.Event event = new fd1.Event(null, null, null, null, "reviewCollection.App.Carousel", null, null, null, 239, null);
        fd1.Identifiers identifiersM80115a = fd1.Identifiers.INSTANCE.m80116a().m80115a();
        fd1.Experience experience = new fd1.Experience("Home", null, 2, null);
        if (str == null) {
            str = "";
        }
        return new TripReviewSheetOpened(event, identifiersM80115a, experience, new fd1.Booking(str, EnumC26998e.f98957g));
    }

    @NotNull
    /* renamed from: f */
    public static final TripReviewSheetPresented m92808f(String str) {
        gd1.Event event = new gd1.Event(null, null, null, null, "reviewCollection.App.Carousel", null, null, null, 239, null);
        gd1.Identifiers identifiersM87266a = gd1.Identifiers.INSTANCE.m87267a().m87266a();
        gd1.Experience experience = new gd1.Experience("Home", null, 2, null);
        if (str == null) {
            str = "";
        }
        return new TripReviewSheetPresented(event, identifiersM87266a, experience, new gd1.Booking(str, EnumC29355e.f109549g));
    }
}
