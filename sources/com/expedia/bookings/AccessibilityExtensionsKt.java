package com.expedia.bookings;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccessibilityExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\u001a0\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¨\u0006\u0007"}, m122960d2 = {"toContentDescription", "", "T", "", "transform", "Lkotlin/Function1;", "", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AccessibilityExtensionsKt {
    @NotNull
    public static final <T> String toContentDescription(Collection<? extends T> collection, Function1<? super T, ? extends CharSequence> function1) {
        String strE0;
        if (collection == null) {
            return "";
        }
        if (collection.isEmpty()) {
            collection = null;
        }
        return (collection == null || (strE0 = CollectionsKt.m123302E0(collection, null, null, TypeaheadConstants.DOT_VALUE, 0, null, function1, 27, null)) == null) ? "" : strE0;
    }

    public static /* synthetic */ String toContentDescription$default(Collection collection, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            function1 = null;
        }
        return toContentDescription(collection, function1);
    }
}
