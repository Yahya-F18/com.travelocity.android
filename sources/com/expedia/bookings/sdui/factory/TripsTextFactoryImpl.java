package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTextFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsTextFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsTextFactory;", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "resourceFinder", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUISlimCardSubText;", "tripsText", "Lj23/d$h1;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUISlimCardSubText;)Lj23/d$h1;", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsTextFactoryImpl implements TripsTextFactory {
    public static final int $stable = 8;

    @NotNull
    private final ResourceFinder resourceFinder;

    public TripsTextFactoryImpl(@NotNull ResourceFinder resourceFinder) {
        Intrinsics.checkNotNullParameter(resourceFinder, "resourceFinder");
        this.resourceFinder = resourceFinder;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x009b  */
    @Override // com.expedia.bookings.sdui.factory.TripsTextFactory
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public j23.AbstractC36062d.TripsText create(com.expedia.bookings.data.sdui.trips.SDUISlimCardSubText r11) {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L8
            java.lang.String r1 = r11.getHeader()
            goto L9
        L8:
            r1 = r0
        L9:
            if (r11 == 0) goto L10
            com.expedia.bookings.data.sdui.SDUIIcon r2 = r11.getIcon()
            goto L11
        L10:
            r2 = r0
        L11:
            r3 = 1
            java.lang.String r4 = ""
            if (r2 == 0) goto L41
            com.expedia.bookings.data.sdui.SDUIIcon r11 = r11.getIcon()
            com.expedia.bookings.androidcommon.utils.ResourceFinder r10 = r10.resourceFinder
            if (r11 == 0) goto L23
            java.lang.String r2 = r11.getId()
            goto L24
        L23:
            r2 = r0
        L24:
            if (r2 != 0) goto L27
            goto L28
        L27:
            r4 = r2
        L28:
            java.lang.Integer r10 = r10.getDrawableResId(r4)
            if (r10 == 0) goto L9b
            int r10 = r10.intValue()
            com.expedia.bookings.data.DrawableResource$ResIdHolder r2 = new com.expedia.bookings.data.DrawableResource$ResIdHolder
            if (r11 == 0) goto L3b
            java.lang.String r11 = r11.getDescription()
            goto L3c
        L3b:
            r11 = r0
        L3c:
            r2.<init>(r10, r11, r3)
            goto L9c
        L41:
            if (r11 == 0) goto L48
            com.expedia.bookings.data.sdui.SDUIMark r2 = r11.getMark()
            goto L49
        L48:
            r2 = r0
        L49:
            if (r2 == 0) goto L9b
            com.expedia.bookings.data.sdui.SDUIMark r11 = r11.getMark()
            com.expedia.bookings.androidcommon.utils.ResourceFinder r10 = r10.resourceFinder
            if (r11 == 0) goto L58
            java.lang.String r2 = r11.getToken()
            goto L59
        L58:
            r2 = r0
        L59:
            if (r2 != 0) goto L5c
            r2 = r4
        L5c:
            java.lang.Integer r10 = r10.getDrawableResId(r2)
            if (r10 == 0) goto L74
            int r10 = r10.intValue()
            com.expedia.bookings.data.DrawableResource$ResIdHolder r2 = new com.expedia.bookings.data.DrawableResource$ResIdHolder
            if (r11 == 0) goto L6f
            java.lang.String r11 = r11.getDescription()
            goto L70
        L6f:
            r11 = r0
        L70:
            r2.<init>(r10, r11, r3)
            goto L9c
        L74:
            r10 = r4
            com.expedia.bookings.data.DrawableResource$UrlHolder r4 = new com.expedia.bookings.data.DrawableResource$UrlHolder
            if (r11 == 0) goto L84
            com.expedia.bookings.data.sdui.SDUIUri$Http r2 = r11.getUrl()
            if (r2 == 0) goto L84
            java.lang.String r2 = r2.getValue()
            goto L85
        L84:
            r2 = r0
        L85:
            if (r2 != 0) goto L89
            r5 = r10
            goto L8a
        L89:
            r5 = r2
        L8a:
            if (r11 == 0) goto L92
            java.lang.String r10 = r11.getDescription()
            r6 = r10
            goto L93
        L92:
            r6 = r0
        L93:
            r8 = 4
            r9 = 0
            r7 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            r2 = r4
            goto L9c
        L9b:
            r2 = r0
        L9c:
            com.expedia.bookings.sdui.TripsTextViewModel r10 = new com.expedia.bookings.sdui.TripsTextViewModel
            r10.<init>(r1, r2, r0)
            j23.d$h1 r11 = new j23.d$h1
            r11.<init>(r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.factory.TripsTextFactoryImpl.create(com.expedia.bookings.data.sdui.trips.SDUISlimCardSubText):j23.d$h1");
    }
}
