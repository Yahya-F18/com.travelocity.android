package com.expedia.bookings.extensions;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: StringBuilderExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¨\u0006\u0007"}, m122960d2 = {"appendHtmlList", "Ljava/lang/StringBuilder;", "listItems", "", "", "appendHtmlListItem", "itemText", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class StringBuilderExtensionsKt {
    @NotNull
    public static final StringBuilder appendHtmlList(@NotNull StringBuilder sb4, @NotNull List<String> listItems) {
        Intrinsics.checkNotNullParameter(sb4, "<this>");
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        sb4.append("<ul>");
        Iterator<T> it = listItems.iterator();
        while (it.hasNext()) {
            appendHtmlListItem(sb4, (String) it.next());
        }
        sb4.append("</ul>");
        return sb4;
    }

    private static final StringBuilder appendHtmlListItem(StringBuilder sb4, String str) {
        sb4.append("<li>");
        sb4.append(str);
        sb4.append("</li>");
        return sb4;
    }
}
