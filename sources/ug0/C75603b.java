package ug0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import wg0.C79442a;
import wh0.C79469a;

/* compiled from: RequestExt.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lokhttp3/Request;", "", "generateUuid", "Lwh0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lokhttp3/Request;Z)Lwh0/a;", "dd-sdk-android-okhttp_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: ug0.b */
/* loaded from: classes17.dex */
public final class C75603b {
    @NotNull
    /* renamed from: a */
    public static final C79469a m236886a(@NotNull Request request, boolean z14) {
        Intrinsics.checkNotNullParameter(request, "<this>");
        UUID uuidRandomUUID = (UUID) request.tag(UUID.class);
        if (uuidRandomUUID == null) {
            uuidRandomUUID = z14 ? UUID.randomUUID() : null;
        }
        return new C79469a(C79442a.m250557a(request), uuidRandomUUID != null ? uuidRandomUUID.toString() : null);
    }
}
