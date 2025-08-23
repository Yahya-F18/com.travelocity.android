package sj0;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;

/* compiled from: Logger.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lsj0/a;", "", "<init>", "()V", "", GrowthMobileProviderImpl.MESSAGE, "tag", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)V", "logging_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sj0.a */
/* loaded from: classes17.dex */
public final class C68792a {

    /* renamed from: a */
    @NotNull
    public static final C68792a f275707a = new C68792a();

    @JvmStatic
    @JvmOverloads
    /* renamed from: a */
    public static final void m215006a(@NotNull String message, String tag) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (tag != null) {
            C78546a.INSTANCE.m246645k(tag);
        }
        C78546a.INSTANCE.mo246643i(message, new Object[0]);
    }

    /* renamed from: b */
    public static /* synthetic */ void m215007b(String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        m215006a(str, str2);
    }
}
