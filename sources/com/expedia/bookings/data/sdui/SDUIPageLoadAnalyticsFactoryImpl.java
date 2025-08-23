package com.expedia.bookings.data.sdui;

import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIPageLoadAnalyticsFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIPageLoadAnalyticsFactoryImpl;", "Lcom/expedia/bookings/data/sdui/SDUIPageLoadAnalyticsFactory;", "<init>", "()V", "getCreationTimestamp", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "", "", "(Ljava/util/Map;)Ljava/lang/Long;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUIPageLoadAnalyticsFactoryImpl implements SDUIPageLoadAnalyticsFactory {

    @NotNull
    public static final SDUIPageLoadAnalyticsFactoryImpl INSTANCE = new SDUIPageLoadAnalyticsFactoryImpl();

    private SDUIPageLoadAnalyticsFactoryImpl() {
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    @Override // com.expedia.bookings.data.sdui.SDUIPageLoadAnalyticsFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Long getCreationTimestamp(java.util.Map<java.lang.String, ? extends java.lang.Object> r4) {
        /*
            r3 = this;
            r3 = 0
            if (r4 == 0) goto La
            java.lang.String r0 = "analytics"
            java.lang.Object r4 = r4.get(r0)
            goto Lb
        La:
            r4 = r3
        Lb:
            boolean r0 = r4 instanceof java.util.List
            if (r0 == 0) goto L12
            java.util.List r4 = (java.util.List) r4
            goto L13
        L12:
            r4 = r3
        L13:
            if (r4 == 0) goto L3b
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L1b:
            boolean r0 = r4.hasNext()
            java.lang.String r1 = "creationTimestamp"
            if (r0 == 0) goto L31
            java.lang.Object r0 = r4.next()
            r2 = r0
            java.util.Map r2 = (java.util.Map) r2
            boolean r2 = r2.containsKey(r1)
            if (r2 == 0) goto L1b
            goto L32
        L31:
            r0 = r3
        L32:
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L3b
            java.lang.Object r4 = r0.get(r1)
            goto L3c
        L3b:
            r4 = r3
        L3c:
            boolean r0 = r4 instanceof java.lang.Long
            if (r0 == 0) goto L43
            java.lang.Long r4 = (java.lang.Long) r4
            return r4
        L43:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.data.sdui.SDUIPageLoadAnalyticsFactoryImpl.getCreationTimestamp(java.util.Map):java.lang.Long");
    }
}
