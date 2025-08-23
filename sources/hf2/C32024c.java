package hf2;

import ce3.DayRate;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import fe3.EnumC27055a;
import fe3.EnumC27056b;
import fe3.EnumC27057c;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.o12;
import org.jetbrains.annotations.NotNull;
import sy.PropertyCalendarRate;

/* compiled from: PropertyRateCalendarDay.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001\u000eB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010 \u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010%\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010*\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)¨\u0006+"}, m122960d2 = {"Lhf2/c;", "", "Ljava/time/LocalDate;", "date", "", "displayPrice", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Lmd0/o12;", "lodgingMessageTheme", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Lmd0/o12;)V", "Lce3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lce3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/time/LocalDate;", "e", "()Ljava/time/LocalDate;", "b", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "()Ljava/lang/String;", "d", "Lfe3/a;", "Lfe3/a;", "getBackgroundShape", "()Lfe3/a;", "backgroundShape", "Lfe3/b;", "Lfe3/b;", "getContentType", "()Lfe3/b;", "contentType", "Lfe3/c;", "Lfe3/c;", "h", "()Lfe3/c;", "theme", "", "g", "Z", "()Z", "roomIsUnavailable", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hf2.c */
/* loaded from: classes19.dex */
public final class C32024c {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f120344i = 8;

    /* renamed from: j */
    @NotNull
    public static final EnumC27055a f120345j = EnumC27055a.f99191e;

    /* renamed from: k */
    @NotNull
    public static final EnumC27056b f120346k = EnumC27056b.f99199f;

    /* renamed from: l */
    @NotNull
    public static final EnumC27057c f120347l = EnumC27057c.f99202d;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LocalDate date;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String displayPrice;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String accessibilityLabel;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EnumC27055a backgroundShape;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EnumC27056b contentType;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final EnumC27057c theme;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean roomIsUnavailable;

    /* compiled from: PropertyRateCalendarDay.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u00020\b*\u00020\u0004¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lhf2/c$a;", "", "<init>", "()V", "Lsy/me;", "Ljava/time/LocalDate;", "d", "(Lsy/me;)Ljava/time/LocalDate;", "Lhf2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsy/me;)Lhf2/c;", "Lfe3/a;", "DEFAULT_BACKGROUND_SHAPE", "Lfe3/a;", "b", "()Lfe3/a;", "Lfe3/b;", "DEFAULT_CONTENT_TYPE", "Lfe3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lfe3/b;", "", "UNAVAILABLE_ROOM_INDICATOR", "Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hf2.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C32024c m94827a(@NotNull PropertyCalendarRate propertyCalendarRate) {
            Intrinsics.checkNotNullParameter(propertyCalendarRate, "<this>");
            return new C32024c(m94830d(propertyCalendarRate), propertyCalendarRate.getDisplayPrice(), propertyCalendarRate.getAccessibilityLabel(), propertyCalendarRate.getTheme());
        }

        @NotNull
        /* renamed from: b */
        public final EnumC27055a m94828b() {
            return C32024c.f120345j;
        }

        @NotNull
        /* renamed from: c */
        public final EnumC27056b m94829c() {
            return C32024c.f120346k;
        }

        @NotNull
        /* renamed from: d */
        public final LocalDate m94830d(@NotNull PropertyCalendarRate propertyCalendarRate) {
            Intrinsics.checkNotNullParameter(propertyCalendarRate, "<this>");
            PropertyCalendarRate.Date date = propertyCalendarRate.getDate();
            LocalDate localDateOf = LocalDate.of(date.getYear(), date.getMonth(), date.getDay());
            Intrinsics.checkNotNullExpressionValue(localDateOf, "run(...)");
            return localDateOf;
        }

        public Companion() {
        }
    }

    public C32024c(@NotNull LocalDate date, @NotNull String displayPrice, @NotNull String accessibilityLabel, o12 o12Var) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(displayPrice, "displayPrice");
        Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
        this.date = date;
        this.displayPrice = displayPrice;
        this.accessibilityLabel = accessibilityLabel;
        this.backgroundShape = f120345j;
        this.contentType = f120346k;
        this.theme = C32023b.m94818a(o12Var, o12Var);
        this.roomIsUnavailable = Intrinsics.m123810e(displayPrice, "––");
    }

    @NotNull
    /* renamed from: c */
    public final DayRate m94821c() {
        String string = this.date.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new DayRate(string, this.displayPrice);
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getDisplayPrice() {
        return this.displayPrice;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getRoomIsUnavailable() {
        return this.roomIsUnavailable;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final EnumC27057c getTheme() {
        return this.theme;
    }
}
