package p307i2;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;

/* compiled from: LineBreak.android.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u000b\u001a'\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\b\u001a\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, m122960d2 = {"", "i1", "i2", "i3", "e", "(III)I", "mask", PhoneLaunchActivity.TAG, "(I)I", "g", "h", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: i2.g */
/* loaded from: classes.dex */
public final class C33516g {
    /* renamed from: e */
    public static final int m99484e(int i14, int i15, int i16) {
        return i14 | (i15 << 8) | (i16 << 16);
    }

    /* renamed from: f */
    public static final int m99485f(int i14) {
        return i14 & SuggestionResultType.REGION;
    }

    /* renamed from: g */
    public static final int m99486g(int i14) {
        return (i14 >> 8) & SuggestionResultType.REGION;
    }

    /* renamed from: h */
    public static final int m99487h(int i14) {
        return (i14 >> 16) & SuggestionResultType.REGION;
    }
}
