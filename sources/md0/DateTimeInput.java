package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateTimeInput.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lmd0/oc0;", "", "", "day", "hour", "minute", "month", "second", "year", "<init>", "(IIIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.oc0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class DateTimeInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int day;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int hour;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int minute;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int month;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int second;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int year;

    public DateTimeInput(int i14, int i15, int i16, int i17, int i18, int i19) {
        this.day = i14;
        this.hour = i15;
        this.minute = i16;
        this.month = i17;
        this.second = i18;
        this.year = i19;
    }

    /* renamed from: a, reason: from getter */
    public final int getDay() {
        return this.day;
    }

    /* renamed from: b, reason: from getter */
    public final int getHour() {
        return this.hour;
    }

    /* renamed from: c, reason: from getter */
    public final int getMinute() {
        return this.minute;
    }

    /* renamed from: d, reason: from getter */
    public final int getMonth() {
        return this.month;
    }

    /* renamed from: e, reason: from getter */
    public final int getSecond() {
        return this.second;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateTimeInput)) {
            return false;
        }
        DateTimeInput dateTimeInput = (DateTimeInput) other;
        return this.day == dateTimeInput.day && this.hour == dateTimeInput.hour && this.minute == dateTimeInput.minute && this.month == dateTimeInput.month && this.second == dateTimeInput.second && this.year == dateTimeInput.year;
    }

    /* renamed from: f, reason: from getter */
    public final int getYear() {
        return this.year;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.day) * 31) + Integer.hashCode(this.hour)) * 31) + Integer.hashCode(this.minute)) * 31) + Integer.hashCode(this.month)) * 31) + Integer.hashCode(this.second)) * 31) + Integer.hashCode(this.year);
    }

    @NotNull
    public String toString() {
        return "DateTimeInput(day=" + this.day + ", hour=" + this.hour + ", minute=" + this.minute + ", month=" + this.month + ", second=" + this.second + ", year=" + this.year + ")";
    }
}
