package qg2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OptimizedDetailsTestTags.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lqg2/m;", "", "", "tag", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qg2.m */
/* loaded from: classes19.dex */
public final class EnumC62337m {

    /* renamed from: e */
    public static final EnumC62337m f248386e = new EnumC62337m("BottomBar", 0, "sticky_bottom_bar");

    /* renamed from: f */
    public static final EnumC62337m f248387f = new EnumC62337m("ContinueBtn", 1, "continue_btn");

    /* renamed from: g */
    public static final EnumC62337m f248388g = new EnumC62337m("PriceSummary", 2, "sticky_price_summary");

    /* renamed from: h */
    public static final /* synthetic */ EnumC62337m[] f248389h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f248390i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String tag;

    static {
        EnumC62337m[] enumC62337mArrM194253a = m194253a();
        f248389h = enumC62337mArrM194253a;
        f248390i = EnumEntriesKt.m123683a(enumC62337mArrM194253a);
    }

    public EnumC62337m(String str, int i14, String str2) {
        this.tag = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC62337m[] m194253a() {
        return new EnumC62337m[]{f248386e, f248387f, f248388g};
    }

    public static EnumC62337m valueOf(String str) {
        return (EnumC62337m) Enum.valueOf(EnumC62337m.class, str);
    }

    public static EnumC62337m[] values() {
        return (EnumC62337m[]) f248389h.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTag() {
        return this.tag;
    }
}
