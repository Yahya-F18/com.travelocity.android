package s03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CookieTimeHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ls03/b;", "", "<init>", "()V", "", "expiresAt", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "()J", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: s03.b */
/* loaded from: classes3.dex */
public final class C67010b {
    @NotNull
    /* renamed from: a */
    public final String m210069a(long expiresAt) {
        return String.valueOf((expiresAt - m210070b()) / 1000);
    }

    /* renamed from: b */
    public final long m210070b() {
        return System.currentTimeMillis();
    }

    @NotNull
    /* renamed from: c */
    public final String m210071c(long expiresAt) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        String str = simpleDateFormat.format(new Date(expiresAt));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
