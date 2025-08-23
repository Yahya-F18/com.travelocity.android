package gp2;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.C9454R;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import kotlin.C27808y1;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLocationContextWrapper.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0001\u0018\u0000 \u00152\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\nJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\nJ\u001d\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u0004\u0018\u00010\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lgp2/b;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "id", "", PhoneLaunchActivity.TAG, "(I)Ljava/lang/String;", "travelers", "g", ShareLogConstants.ROOMS, "e", "nights", "d", "startDate", "endDate", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "Landroid/content/Context;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gp2.b */
/* loaded from: classes2.dex */
public final class C30540b {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f114045c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* compiled from: SearchLocationContextWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lgp2/b$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lgp2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Lgp2/b;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gp2.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C30540b m91114a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (!(context instanceof Application)) {
                context = context.getApplicationContext();
            }
            Intrinsics.m123812g(context);
            return new C30540b(context, null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ C30540b(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    @NotNull
    /* renamed from: a */
    public final String m91107a(@NotNull String startDate, @NotNull String endDate) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        C27808y1 c27808y1 = new C27808y1();
        String string = this.context.getResources().getString(C9454R.string.search_suggestion_subtext_basic_TEMPL);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return c27808y1.m82910a(string, C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate)));
    }

    /* renamed from: b */
    public final String m91108b(String startDate, String endDate) throws Resources.NotFoundException {
        if ((startDate == null || startDate.length() == 0) && (endDate == null || endDate.length() == 0)) {
            return null;
        }
        if (startDate == null || startDate.length() == 0 || endDate == null || endDate.length() == 0) {
            return startDate == null ? endDate : startDate;
        }
        C27808y1 c27808y1 = new C27808y1();
        String string = this.context.getResources().getString(C9454R.string.date_range_description_TEMPL);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return c27808y1.m82910a(string, C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate)));
    }

    @NotNull
    /* renamed from: c */
    public final String m91109c() throws Resources.NotFoundException {
        String string = this.context.getResources().getString(C9454R.string.search_suggestion_title_recent_searches);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    /* renamed from: d */
    public final String m91110d(int nights) throws Resources.NotFoundException {
        String quantityString = this.context.getResources().getQuantityString(C9454R.plurals.number_of_nights_TEMPL, nights, Integer.valueOf(nights));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    @NotNull
    /* renamed from: e */
    public final String m91111e(int rooms) throws Resources.NotFoundException {
        String quantityString = this.context.getResources().getQuantityString(C9454R.plurals.number_of_rooms_TEMPL, rooms, Integer.valueOf(rooms));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    @NotNull
    /* renamed from: f */
    public final String m91112f(int id4) throws Resources.NotFoundException {
        String string = this.context.getResources().getString(id4);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    /* renamed from: g */
    public final String m91113g(int travelers) throws Resources.NotFoundException {
        String quantityString = this.context.getResources().getQuantityString(C9454R.plurals.number_of_travelers_TEMPL, travelers, Integer.valueOf(travelers));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public C30540b(Context context) {
        this.context = context;
    }
}
