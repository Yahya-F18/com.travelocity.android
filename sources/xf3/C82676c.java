package xf3;

import com.expedia.bookings.data.sdui.SDUIUri;
import com.expedia.bookings.data.sdui.SDUIUriFactoryImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import re.BookingServicingClientActionFragment;

/* compiled from: BookingServicingActionFactoryImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lke/p4;", "Lcom/expedia/bookings/data/sdui/SDUIUri;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lke/p4;)Lcom/expedia/bookings/data/sdui/SDUIUri;", "Lre/g3$b;", "", "b", "(Lre/g3$b;)Ljava/lang/String;", "common_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xf3.c */
/* loaded from: classes6.dex */
public final class C82676c {
    @NotNull
    /* renamed from: b */
    public static final String m261152b(@NotNull BookingServicingClientActionFragment.Deeplink deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "<this>");
        String str = null;
        String strM1 = (!StringsKt.m130301U(deeplink.getValue(), "tripViewId", false, 2, null) || StringsKt.m130301U(deeplink.getValue(), "folderId", false, 2, null)) ? null : StringsKt.m130338m1(StringsKt.m130322e1(deeplink.getValue(), "tripViewId=", null, 2, null), "&", null, 2, null);
        String value = deeplink.getValue();
        if (strM1 != null) {
            str = "&folderId=" + strM1;
        }
        if (str == null) {
            str = "";
        }
        return value + str;
    }

    /* renamed from: c */
    public static final SDUIUri m261153c(Uri uri) {
        return new SDUIUriFactoryImpl().create(uri);
    }
}
