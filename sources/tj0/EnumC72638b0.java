package tj0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RumTrackable.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Ltj0/b0;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "getValue$metrics_release", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.b0 */
/* loaded from: classes17.dex */
public final class EnumC72638b0 {

    /* renamed from: e */
    public static final EnumC72638b0 f293340e = new EnumC72638b0("NATIVE", 0, "native");

    /* renamed from: f */
    public static final EnumC72638b0 f293341f = new EnumC72638b0("UNKNOWN", 1, "unknown");

    /* renamed from: g */
    public static final EnumC72638b0 f293342g = new EnumC72638b0("IMAGE", 2, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);

    /* renamed from: h */
    public static final EnumC72638b0 f293343h = new EnumC72638b0("JS", 3, "js");

    /* renamed from: i */
    public static final EnumC72638b0 f293344i = new EnumC72638b0("FONT", 4, "font");

    /* renamed from: j */
    public static final EnumC72638b0 f293345j = new EnumC72638b0("CSS", 5, "css");

    /* renamed from: k */
    public static final EnumC72638b0 f293346k = new EnumC72638b0("MEDIA", 6, "media");

    /* renamed from: l */
    public static final EnumC72638b0 f293347l = new EnumC72638b0("OTHER", 7, "other");

    /* renamed from: m */
    public static final /* synthetic */ EnumC72638b0[] f293348m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f293349n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC72638b0[] enumC72638b0ArrM228881a = m228881a();
        f293348m = enumC72638b0ArrM228881a;
        f293349n = EnumEntriesKt.m123683a(enumC72638b0ArrM228881a);
    }

    public EnumC72638b0(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC72638b0[] m228881a() {
        return new EnumC72638b0[]{f293340e, f293341f, f293342g, f293343h, f293344i, f293345j, f293346k, f293347l};
    }

    public static EnumC72638b0 valueOf(String str) {
        return (EnumC72638b0) Enum.valueOf(EnumC72638b0.class, str);
    }

    public static EnumC72638b0[] values() {
        return (EnumC72638b0[]) f293348m.clone();
    }
}
