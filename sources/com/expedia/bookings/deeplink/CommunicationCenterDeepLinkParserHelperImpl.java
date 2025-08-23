package com.expedia.bookings.deeplink;

import com.expedia.bookings.deeplink.CommunicationCenterDeepLink;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterDeepLinkParserHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLinkParserHelperImpl;", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLinkParserHelper;", "<init>", "()V", "isCommunicationCenterDeepLink", "", "url", "Lokhttp3/HttpUrl;", "parseFromHttpUrl", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CommunicationCenterDeepLinkParserHelperImpl implements CommunicationCenterDeepLinkParserHelper {
    @Override // com.expedia.bookings.deeplink.CommunicationCenterDeepLinkParserHelper
    public boolean isCommunicationCenterDeepLink(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return Constants.COMMUNICATION_CENTER_PATTERN.matcher(url.getUrl()).matches();
    }

    @Override // com.expedia.bookings.deeplink.CommunicationCenterDeepLinkParserHelper
    @NotNull
    public CommunicationCenterDeepLink parseFromHttpUrl(@NotNull HttpUrl url) {
        Object obj;
        CommunicationCenterDeepLink.Tab next;
        Intrinsics.checkNotNullParameter(url, "url");
        List<String> listPathSegments = url.pathSegments();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listPathSegments) {
            if (!StringsKt.m130339n0((CharSequence) obj2)) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.contains("create-chats")) {
            return new CommunicationCenterDeepLink((CommunicationCenterDeepLink.Tab) null, (String) null, (String) CollectionsKt.m123306I0(arrayList), CommunicationCenterDeepLink.NavigationType.CREATE_CONVERSATION, 3, (DefaultConstructorMarker) null);
        }
        Iterator<CommunicationCenterDeepLink.Tab> it = CommunicationCenterDeepLink.Tab.getEntries().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (arrayList.contains(next.getPath())) {
                break;
            }
        }
        CommunicationCenterDeepLink.Tab tab = next;
        Iterator it4 = arrayList.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next2 = it4.next();
            if (StringExtKt.isUUID$default((String) next2, false, 1, null)) {
                obj = next2;
                break;
            }
        }
        return new CommunicationCenterDeepLink(tab, (String) obj, (String) null, (CommunicationCenterDeepLink.NavigationType) null, 12, (DefaultConstructorMarker) null);
    }
}
